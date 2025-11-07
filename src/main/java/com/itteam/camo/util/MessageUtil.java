package com.itteam.camo.util;

import com.itteam.camo.model.UserMessageDTO;
import com.itteam.camo.service.MessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageUtil {

    private static MessageService messageService;

    @Autowired
    MessageUtil(MessageService messageServiceUtil) {
        MessageUtil.messageService = messageServiceUtil;
    }

    public static List<String> getMsgListBySifPoruke(String sifPoruke) {
        return messageService.getMsgListBySifPoruke(sifPoruke);
    }

    public static String getMessage(String sifPoruke) {
        return messageService.getMessage(sifPoruke);
    }

    public static String toStringUtil() {
        return messageService.toString();
    }

    public static List<UserMessageDTO> getMessagesByType(String type) {
        return messageService.getMessagesByType(type);
    }
}
