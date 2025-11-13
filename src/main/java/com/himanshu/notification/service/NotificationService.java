package com.himanshu.notification.service;

import com.himanshu.notification.channel.NotificationChannel;
import com.himanshu.notification.factory.NotificationChannelFactory;
import com.himanshu.notification.model.NotificationRequestDTO;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    private final NotificationChannelFactory channelFactory;

    public NotificationService(NotificationChannelFactory channelFactory){
        this.channelFactory = channelFactory;
 }

    public void sendNotification(NotificationRequestDTO request){
        NotificationChannel channel = channelFactory.getChannel(request.channelType());
        channel.sendNotification(request);
    }
}
