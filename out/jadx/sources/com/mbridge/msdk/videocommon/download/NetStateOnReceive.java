package com.mbridge.msdk.videocommon.download;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;

/* JADX INFO: loaded from: classes7.dex */
public class NetStateOnReceive extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        try {
            if ("android.net.conn.CONNECTIVITY_CHANGE".equals(intent.getAction())) {
                NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
                if (activeNetworkInfo == null || !activeNetworkInfo.isAvailable()) {
                    C17521b.getInstance().m115950a(false);
                } else if (activeNetworkInfo.getType() == 1) {
                    C17521b.getInstance().m115957b(true);
                } else if (activeNetworkInfo.getType() == 0) {
                    C17521b.getInstance().m115948a();
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
