package com.iab.omid.library.unity3d.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: renamed from: com.iab.omid.library.unity3d.devicevolume.d */
/* JADX INFO: loaded from: classes7.dex */
public final class C12864d extends ContentObserver {

    /* JADX INFO: renamed from: a */
    private final Context f95186a;

    /* JADX INFO: renamed from: b */
    private final AudioManager f95187b;

    /* JADX INFO: renamed from: c */
    private final C12861a f95188c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC12863c f95189d;

    /* JADX INFO: renamed from: e */
    private float f95190e;

    public C12864d(Handler handler, Context context, C12861a c12861a, InterfaceC12863c interfaceC12863c) {
        super(handler);
        this.f95186a = context;
        this.f95187b = (AudioManager) context.getSystemService("audio");
        this.f95188c = c12861a;
        this.f95189d = interfaceC12863c;
    }

    /* JADX INFO: renamed from: a */
    private float m90410a() {
        return this.f95188c.m90407a(this.f95187b.getStreamVolume(3), this.f95187b.getStreamMaxVolume(3));
    }

    /* JADX INFO: renamed from: a */
    private boolean m90411a(float f3) {
        return f3 != this.f95190e;
    }

    /* JADX INFO: renamed from: b */
    private void m90412b() {
        this.f95189d.mo90409a(this.f95190e);
    }

    /* JADX INFO: renamed from: c */
    public void m90413c() {
        this.f95190e = m90410a();
        m90412b();
        this.f95186a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* JADX INFO: renamed from: d */
    public void m90414d() {
        this.f95186a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z2) {
        super.onChange(z2);
        float fM90410a = m90410a();
        if (m90411a(fM90410a)) {
            this.f95190e = fM90410a;
            m90412b();
        }
    }
}
