package com.himanshu.notification.factory;

import com.himanshu.notification.channel.EmailNotificationChannelImpl;
import com.himanshu.notification.channel.NotificationChannel;
import com.himanshu.notification.model.ChannelType;
import org.springframework.stereotype.Component;

import java.util.EnumMap;
import java.util.Map;

@Component
public class NotificationChannelFactory {

    private final Map<ChannelType, NotificationChannel> channelMap = new EnumMap<>(ChannelType.class);

    public NotificationChannelFactory(EmailNotificationChannelImpl emailChannel) {
        channelMap.put(ChannelType.EMAIL, emailChannel);
    }

    public NotificationChannel getChannel(ChannelType channelType) {
        return channelMap.get(channelType);
    }
}
