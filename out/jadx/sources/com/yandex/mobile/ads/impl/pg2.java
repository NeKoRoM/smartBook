package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: loaded from: classes6.dex */
public final class pg2 extends ContentObserver {

    /* JADX INFO: renamed from: a */
    private final Context f156722a;

    /* JADX INFO: renamed from: b */
    private final AudioManager f156723b;

    /* JADX INFO: renamed from: c */
    private final yf2 f156724c;

    /* JADX INFO: renamed from: d */
    private final lg2 f156725d;

    /* JADX INFO: renamed from: e */
    private float f156726e;

    public pg2(Handler handler, Context context, yf2 yf2Var, lg2 lg2Var) {
        super(handler);
        this.f156722a = context;
        this.f156723b = (AudioManager) context.getSystemService("audio");
        this.f156724c = yf2Var;
        this.f156725d = lg2Var;
    }

    /* JADX INFO: renamed from: c */
    private float m139799c() {
        int streamVolume = this.f156723b.getStreamVolume(3);
        int streamMaxVolume = this.f156723b.getStreamMaxVolume(3);
        this.f156724c.getClass();
        if (streamMaxVolume <= 0 || streamVolume <= 0) {
            return 0.0f;
        }
        float f3 = streamVolume / streamMaxVolume;
        if (f3 > 1.0f) {
            return 1.0f;
        }
        return f3;
    }

    /* JADX INFO: renamed from: a */
    public final void m139800a() {
        float fM139799c = m139799c();
        this.f156726e = fM139799c;
        ((xg2) this.f156725d).m142772a(fM139799c);
        this.f156722a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* JADX INFO: renamed from: b */
    public final void m139801b() {
        this.f156722a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z2) {
        super.onChange(z2);
        float fM139799c = m139799c();
        if (fM139799c != this.f156726e) {
            this.f156726e = fM139799c;
            ((xg2) this.f156725d).m142772a(fM139799c);
        }
    }
}
