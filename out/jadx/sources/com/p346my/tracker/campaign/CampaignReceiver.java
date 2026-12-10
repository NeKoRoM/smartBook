package com.p346my.tracker.campaign;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.p346my.tracker.obfuscated.C18276z0;

/* JADX INFO: loaded from: classes7.dex */
public class CampaignReceiver extends BroadcastReceiver {
    /* JADX INFO: renamed from: a */
    static void m118420a(Context context, Intent intent) {
        Bundle extras;
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        String string = extras.getString("referrer");
        if (TextUtils.isEmpty(string)) {
            C18276z0.m119114a("CampaignReceiver: referrer is null or empty");
            return;
        }
        C18276z0.m119114a("CampaignReceiver: got referrer " + string);
        try {
            context.startService(new Intent(context, (Class<?>) CampaignService.class).putExtra("referrer", string));
        } catch (Throwable th) {
            C18276z0.m119118b("CampaignReceiver error: " + th.toString());
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        m118420a(context, intent);
    }
}
