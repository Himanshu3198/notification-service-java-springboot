package com.himanshu.notification.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.Map;

public record NotificationRequestDTO(
        @JsonProperty("channelType")
        ChannelType channelType,
        @JsonProperty("templateType")
        TemplateType templateType,
        @JsonProperty("data")
        Map<String,Object> data
) {
}
