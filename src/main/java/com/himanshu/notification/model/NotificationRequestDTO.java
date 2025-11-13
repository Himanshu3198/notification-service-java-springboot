package com.himanshu.notification.model;

import java.util.List;
import java.util.Map;

public record NotificationRequestDTO(

        ChannelType channelType,
        TemplateType templateType,
        List<String> recipients,
        Map<String,Object> data

) {
}
