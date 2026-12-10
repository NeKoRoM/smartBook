package com.iab.omid.library.ironsrc.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: renamed from: com.iab.omid.library.ironsrc.devicevolume.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C12767d extends ContentObserver {

    /* JADX INFO: renamed from: a */
    private final Context f94926a;

    /* JADX INFO: renamed from: b */
    private final AudioManager f94927b;

    /* JADX INFO: renamed from: c */
    private final C12764a f94928c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC12766c f94929d;

    /* JADX INFO: renamed from: e */
    private float f94930e;

    public C12767d(Handler handler, Context context, C12764a c12764a, InterfaceC12766c interfaceC12766c) {
        super(handler);
        this.f94926a = context;
        this.f94927b = (AudioManager) context.getSystemService("audio");
        this.f94928c = c12764a;
        this.f94929d = interfaceC12766c;
    }

    /* JADX INFO: renamed from: a */
    private float m89922a() {
        return this.f94928c.m89919a(this.f94927b.getStreamVolume(3), this.f94927b.getStreamMaxVolume(3));
    }

    /* JADX INFO: renamed from: a */
    private boolean m89923a(float f3) {
        return f3 != this.f94930e;
    }

    /* JADX INFO: renamed from: b */
    private void m89924b() {
        this.f94929d.mo89921a(this.f94930e);
    }

    /* JADX INFO: renamed from: c */
    public void m89925c() {
        this.f94930e = m89922a();
        m89924b();
        this.f94926a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* JADX INFO: renamed from: d */
    public void m89926d() {
        this.f94926a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z2) {
        super.onChange(z2);
        float fM89922a = m89922a();
        if (m89923a(fM89922a)) {
            this.f94930e = fM89922a;
            m89924b();
        }
    }
}
