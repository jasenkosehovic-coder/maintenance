package com.itteam.camo.util;

import com.itteam.camo.dto.UserMessageDTO;
import com.itteam.camo.service.UserMessageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MessageUtil {

    private static UserMessageService userMessageService;

    @Autowired
    MessageUtil(UserMessageService userMessageServiceUtil) {
        MessageUtil.userMessageService = userMessageServiceUtil;
    }

    public static List<String> getMsgListBySifPoruke(String sifPoruke) {
        return userMessageService.getMessageListByCode(sifPoruke);
    }

    public static String getMessage(String sifPoruke) {
        return userMessageService.getMessage(sifPoruke);
    }

    public static String toStringUtil() {
        return userMessageService.toString();
    }

    public static List<UserMessageDTO> getMessagesByType(String type) {
        return userMessageService.getMessagesByType(type);
    }
}
