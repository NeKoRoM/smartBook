package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.firebase.crashlytics.internal.Logger;

/* JADX INFO: loaded from: classes2.dex */
class BatteryState {

    /* JADX INFO: renamed from: a */
    private final Float f89144a;

    /* JADX INFO: renamed from: b */
    private final boolean f89145b;

    private BatteryState(Float f3, boolean z2) {
        this.f89145b = z2;
        this.f89144a = f3;
    }

    /* JADX INFO: renamed from: a */
    public static BatteryState m82733a(Context context) {
        boolean zM82735e = false;
        Float fM82734d = null;
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                zM82735e = m82735e(intentRegisterReceiver);
                fM82734d = m82734d(intentRegisterReceiver);
            }
        } catch (IllegalStateException e3) {
            Logger.m82701f().m82705e("An error occurred getting battery state.", e3);
        }
        return new BatteryState(fM82734d, zM82735e);
    }

    /* JADX INFO: renamed from: d */
    private static Float m82734d(Intent intent) {
        int intExtra = intent.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1);
        int intExtra2 = intent.getIntExtra("scale", -1);
        if (intExtra == -1 || intExtra2 == -1) {
            return null;
        }
        return Float.valueOf(intExtra / intExtra2);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m82735e(Intent intent) {
        int intExtra = intent.getIntExtra("status", -1);
        if (intExtra == -1) {
            return false;
        }
        return intExtra == 2 || intExtra == 5;
    }

    /* JADX INFO: renamed from: b */
    public Float m82736b() {
        return this.f89144a;
    }

    /* JADX INFO: renamed from: c */
    public int m82737c() {
        Float f3;
        if (!this.f89145b || (f3 = this.f89144a) == null) {
            return 1;
        }
        return ((double) f3.floatValue()) < 0.99d ? 2 : 3;
    }
}
