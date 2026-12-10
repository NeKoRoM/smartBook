package com.applovin.impl;

import android.adservices.AdServicesState;
import android.content.Context;
import com.applovin.sdk.AppLovinSdkUtils;

/* JADX INFO: renamed from: com.applovin.impl.wh */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC5243wh {
    /* JADX INFO: renamed from: a */
    public static boolean m53501a(Context context) {
        return AbstractC5340z3.m54345a("android.permission.ACCESS_ADSERVICES_AD_ID", context);
    }

    /* JADX INFO: renamed from: b */
    public static boolean m53502b(Context context) {
        return AbstractC5340z3.m54345a("android.permission.ACCESS_ADSERVICES_ATTRIBUTION", context);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m53503c(Context context) {
        return AbstractC5340z3.m54345a("android.permission.ACCESS_ADSERVICES_CUSTOM_AUDIENCE", context);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m53504d(Context context) {
        return AbstractC5340z3.m54345a("android.permission.ACCESS_ADSERVICES_TOPICS", context);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m53505e(Context context) {
        return m53506f(context) && AdServicesState.isAdServicesStateEnabled();
    }

    /* JADX INFO: renamed from: f */
    public static boolean m53506f(Context context) {
        return AbstractC5340z3.m54348c() && !AppLovinSdkUtils.isFireOS(context);
    }
}
