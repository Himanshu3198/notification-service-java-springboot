package com.himanshu.notification.channel;

import com.himanshu.notification.model.NotificationRequestDTO;

public interface NotificationChannel {

    void sendNotification(NotificationRequestDTO notificationRequestDTO);
}
