package com.iab.omid.library.mmadbridge.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: renamed from: com.iab.omid.library.mmadbridge.devicevolume.d */
/* JADX INFO: loaded from: classes9.dex */
public final class C12815d extends ContentObserver {

    /* JADX INFO: renamed from: a */
    private final Context f95050a;

    /* JADX INFO: renamed from: b */
    private final AudioManager f95051b;

    /* JADX INFO: renamed from: c */
    private final C12812a f95052c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC12814c f95053d;

    /* JADX INFO: renamed from: e */
    private float f95054e;

    public C12815d(Handler handler, Context context, C12812a c12812a, InterfaceC12814c interfaceC12814c) {
        super(handler);
        this.f95050a = context;
        this.f95051b = (AudioManager) context.getSystemService("audio");
        this.f95052c = c12812a;
        this.f95053d = interfaceC12814c;
    }

    /* JADX INFO: renamed from: a */
    private float m90154a() {
        return this.f95052c.m90151a(this.f95051b.getStreamVolume(3), this.f95051b.getStreamMaxVolume(3));
    }

    /* JADX INFO: renamed from: a */
    private boolean m90155a(float f3) {
        return f3 != this.f95054e;
    }

    /* JADX INFO: renamed from: b */
    private void m90156b() {
        this.f95053d.mo90153a(this.f95054e);
    }

    /* JADX INFO: renamed from: c */
    public void m90157c() {
        this.f95054e = m90154a();
        m90156b();
        this.f95050a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* JADX INFO: renamed from: d */
    public void m90158d() {
        this.f95050a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z2) {
        super.onChange(z2);
        float fM90154a = m90154a();
        if (m90155a(fM90154a)) {
            this.f95054e = fM90154a;
            m90156b();
        }
    }
}
