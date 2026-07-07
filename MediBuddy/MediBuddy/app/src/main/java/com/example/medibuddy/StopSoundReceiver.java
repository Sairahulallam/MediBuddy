package com.example.medibuddy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class StopSoundReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context context, Intent intent) {
        if (AlarmReceiver.mediaPlayer != null) {
            AlarmReceiver.mediaPlayer.stop();
            AlarmReceiver.mediaPlayer.release();
            AlarmReceiver.mediaPlayer = null;
        }
    }
}