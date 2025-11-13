package com.itteam.camo.service;

import com.itteam.camo.constants.Const;
import com.itteam.camo.constants.ConstMsgId;
import com.itteam.camo.entites.UserMessage;
import com.itteam.camo.exception.NoContentFoundException;
import com.itteam.camo.dto.UserMessageDTO;
import com.itteam.camo.repositories.UserMessageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class UserMessageService {

    private static final Logger LOG = LoggerFactory.getLogger(UserMessageService.class);
    private final UserMessageRepository userMessageRepository;
    private final UserContextService userContextService;

    public UserMessageService(UserMessageRepository userMessageRepository,
                          UserContextService userContextService) {
        this.userMessageRepository = userMessageRepository;
        this.userContextService = userContextService;
    }

    public String toString() {
        String result = "";
        Map<String, String> placeholders = userContextService.getPlaceholdersByUser();
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            result += "[" + entry.getKey() + "]:" + entry.getValue() + "; ";
        }
        return result;
    }

    public String getMessage(String code) {
        UserMessage k = userMessageRepository.findByCode(code);

        if (k == null || k.getMessage() == null) {
            LOG.warn("MessageServiceUtil::getMessage:NoMsgFound:id:{} {} {}", code, Const.TIMESTAMP, System.currentTimeMillis());
            k = userMessageRepository.findByCode(ConstMsgId.UNKNOWN_MESSAGE);
            if (k == null)
                return Const.NOT_FOUND;
        }
        String result = k.getMessage();
        Map<String, String> placeholders = userContextService.getPlaceholdersByUser();
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            result = result.replace("[" + entry.getKey() + "]", entry.getValue());
        }
        return result;
    }

    public String getMessage(String code, String oib) {
        UserMessage k = userMessageRepository.findByCode(code);

        if (k == null || k.getMessage() == null) {
            LOG.warn("MessageServiceUtil::getMessage:NoMsgFound:id:{} {} {}", code, Const.TIMESTAMP, System.currentTimeMillis());
            k = userMessageRepository.findByCode(ConstMsgId.UNKNOWN_MESSAGE);
            if (k == null)
                return Const.NOT_FOUND;
        }
        String result = k.getMessage();
        Map<String, String> placeholders = userContextService.getPlaceholdersByOib(oib);
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            result = result.replace("[" + entry.getKey() + "]", entry.getValue());
        }
        return result;
    }

    public List<String> getMessageListByCode(String code) {
        UserMessage k = userMessageRepository.findByCode(code);

        if (k == null || k.getMessage() == null) {
            LOG.warn("MessageService::getPorukaById:NoUserMsgFound:id:{} {} {}", code, Const.TIMESTAMP, System.currentTimeMillis());
            k = userMessageRepository.findByCode(ConstMsgId.UNKNOWN_MESSAGE);
            if (k == null)
                return Arrays.asList(Const.NOT_FOUND);
        }
        String result = k.getMessage();
        Map<String, String> placeholders = userContextService.getPlaceholdersByUser();
        for (Map.Entry<String, String> entry : placeholders.entrySet()) {
            result = result.replace("[" + entry.getKey() + "]", entry.getValue());
        }
        return Arrays.asList(result.split("/n"));
    }

    public List<UserMessageDTO> getMessagesByType(String type) {
        List<UserMessage> messages = userMessageRepository.findByTypeMessage(type);
        if (messages == null || messages.isEmpty()) {
            LOG.error("MessageService::getMessagesByType:FE messages not found {} {}", Const.TIMESTAMP, System.currentTimeMillis());
            throw new NoContentFoundException(Const.NO_CONTENT);
        }

        Map<String, String> placeholders = userContextService.getPlaceholdersByUser();

        return messages.stream()
                .map(poruka -> {
                    String tekst = poruka.getMessage();
                    for (Map.Entry<String, String> entry : placeholders.entrySet()) {
                        tekst = tekst.replace("[" + entry.getKey() + "]", entry.getValue());
                    }
                    return new UserMessageDTO(poruka.getCode(), tekst);
                }).toList();
    }
}