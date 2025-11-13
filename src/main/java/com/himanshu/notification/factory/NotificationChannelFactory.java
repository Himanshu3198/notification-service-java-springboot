package com.himanshu.notification.factory;

import com.himanshu.notification.channel.EmailNotificationChannelImpl;
import com.himanshu.notification.channel.NotificationChannel;
import com.himanshu.notification.model.ChannelType;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class NotificationChannelFactory {

    private  final Map<ChannelType, NotificationChannel> channelMap = new HashMap<>();

    public NotificationChannelFactory(List<NotificationChannel> channels){
           channels.forEach(channel->{
               if (channel instanceof EmailNotificationChannelImpl) channelMap.put(ChannelType.EMAIL,channel);
           });
    }

    public NotificationChannel getChannel(ChannelType channelType){
        return channelMap.get(channelType);
    }
}
