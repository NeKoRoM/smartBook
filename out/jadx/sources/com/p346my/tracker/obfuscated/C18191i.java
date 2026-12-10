package com.p346my.tracker.obfuscated;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.i */
/* JADX INFO: loaded from: classes4.dex */
final class C18191i {

    /* JADX INFO: renamed from: a */
    int f129878a = 1;

    /* JADX INFO: renamed from: b */
    int f129879b = -1;

    C18191i() {
    }

    /* JADX INFO: renamed from: a */
    public void m118607a(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            this.f129878a = 1;
            this.f129879b = -1;
            return;
        }
        int intExtra = intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
        int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
        this.f129878a = intentRegisterReceiver.getIntExtra("status", 1);
        if (intExtra < 0 || intExtra2 <= 0) {
            this.f129879b = -1;
        } else {
            this.f129879b = (intExtra * 100) / intExtra2;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m118608a(C18242s0 c18242s0, Context context) {
        c18242s0.m118970f(this.f129878a);
        int i3 = this.f129879b;
        if (i3 >= 0) {
            c18242s0.m118966e(i3);
        }
    }

    /* JADX INFO: renamed from: b */
    public void m118609b(Context context) {
    }
}
