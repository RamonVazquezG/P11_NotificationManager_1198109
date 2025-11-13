package com.example.p11_notificationmanager_1198109;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class NotificationReceiver extends BroadcastReceiver {

    public NotificationReceiver() {
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        // call updateNotification() method to update the notification
        MainActivity mainActivity = new MainActivity();
        mainActivity.updateNotification();
    }
}