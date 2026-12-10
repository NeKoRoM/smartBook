package com.google.android.play.core.appupdate;

import android.app.PendingIntent;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class AppUpdateInfo {

    /* JADX INFO: renamed from: a */
    private final String f85508a;

    /* JADX INFO: renamed from: b */
    private final int f85509b;

    /* JADX INFO: renamed from: c */
    private final int f85510c;

    /* JADX INFO: renamed from: d */
    private final int f85511d;

    /* JADX INFO: renamed from: e */
    private final Integer f85512e;

    /* JADX INFO: renamed from: f */
    private final int f85513f;

    /* JADX INFO: renamed from: g */
    private final long f85514g;

    /* JADX INFO: renamed from: h */
    private final long f85515h;

    /* JADX INFO: renamed from: i */
    private final long f85516i;

    /* JADX INFO: renamed from: j */
    private final long f85517j;

    /* JADX INFO: renamed from: k */
    private final PendingIntent f85518k;

    /* JADX INFO: renamed from: l */
    private final PendingIntent f85519l;

    /* JADX INFO: renamed from: m */
    private final PendingIntent f85520m;

    /* JADX INFO: renamed from: n */
    private final PendingIntent f85521n;

    /* JADX INFO: renamed from: o */
    private final Map f85522o;

    /* JADX INFO: renamed from: p */
    private boolean f85523p = false;

    private AppUpdateInfo(String str, int i3, int i4, int i5, Integer num, int i6, long j3, long j4, long j5, long j6, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        this.f85508a = str;
        this.f85509b = i3;
        this.f85510c = i4;
        this.f85511d = i5;
        this.f85512e = num;
        this.f85513f = i6;
        this.f85514g = j3;
        this.f85515h = j4;
        this.f85516i = j5;
        this.f85517j = j6;
        this.f85518k = pendingIntent;
        this.f85519l = pendingIntent2;
        this.f85520m = pendingIntent3;
        this.f85521n = pendingIntent4;
        this.f85522o = map;
    }

    /* JADX INFO: renamed from: g */
    public static AppUpdateInfo m78903g(String str, int i3, int i4, int i5, Integer num, int i6, long j3, long j4, long j5, long j6, PendingIntent pendingIntent, PendingIntent pendingIntent2, PendingIntent pendingIntent3, PendingIntent pendingIntent4, Map map) {
        return new AppUpdateInfo(str, i3, i4, i5, num, i6, j3, j4, j5, j6, pendingIntent, pendingIntent2, pendingIntent3, pendingIntent4, map);
    }

    /* JADX INFO: renamed from: j */
    private final boolean m78904j(AppUpdateOptions appUpdateOptions) {
        return appUpdateOptions.mo78920a() && this.f85516i <= this.f85517j;
    }

    /* JADX INFO: renamed from: a */
    public Integer m78905a() {
        return this.f85512e;
    }

    /* JADX INFO: renamed from: b */
    public int m78906b() {
        return this.f85511d;
    }

    /* JADX INFO: renamed from: c */
    public boolean m78907c(int i3) {
        return m78910f(AppUpdateOptions.m78918c(i3)) != null;
    }

    /* JADX INFO: renamed from: d */
    public boolean m78908d(AppUpdateOptions appUpdateOptions) {
        return m78910f(appUpdateOptions) != null;
    }

    /* JADX INFO: renamed from: e */
    public int m78909e() {
        return this.f85510c;
    }

    /* JADX INFO: renamed from: f */
    final PendingIntent m78910f(AppUpdateOptions appUpdateOptions) {
        if (appUpdateOptions.mo78921b() == 0) {
            PendingIntent pendingIntent = this.f85519l;
            if (pendingIntent != null) {
                return pendingIntent;
            }
            if (m78904j(appUpdateOptions)) {
                return this.f85521n;
            }
            return null;
        }
        if (appUpdateOptions.mo78921b() == 1) {
            PendingIntent pendingIntent2 = this.f85518k;
            if (pendingIntent2 != null) {
                return pendingIntent2;
            }
            if (m78904j(appUpdateOptions)) {
                return this.f85520m;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    final void m78911h() {
        this.f85523p = true;
    }

    /* JADX INFO: renamed from: i */
    final boolean m78912i() {
        return this.f85523p;
    }
}
