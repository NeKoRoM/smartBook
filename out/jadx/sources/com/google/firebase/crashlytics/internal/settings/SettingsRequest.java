package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.InstallIdProvider;

/* JADX INFO: loaded from: classes8.dex */
class SettingsRequest {

    /* JADX INFO: renamed from: a */
    public final String f89907a;

    /* JADX INFO: renamed from: b */
    public final String f89908b;

    /* JADX INFO: renamed from: c */
    public final String f89909c;

    /* JADX INFO: renamed from: d */
    public final String f89910d;

    /* JADX INFO: renamed from: e */
    public final InstallIdProvider f89911e;

    /* JADX INFO: renamed from: f */
    public final String f89912f;

    /* JADX INFO: renamed from: g */
    public final String f89913g;

    /* JADX INFO: renamed from: h */
    public final String f89914h;

    /* JADX INFO: renamed from: i */
    public final int f89915i;

    public SettingsRequest(String str, String str2, String str3, String str4, InstallIdProvider installIdProvider, String str5, String str6, String str7, int i3) {
        this.f89907a = str;
        this.f89908b = str2;
        this.f89909c = str3;
        this.f89910d = str4;
        this.f89911e = installIdProvider;
        this.f89912f = str5;
        this.f89913g = str6;
        this.f89914h = str7;
        this.f89915i = i3;
    }
}
