package com.iab.omid.library.applovin.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: renamed from: com.iab.omid.library.applovin.devicevolume.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C12631d extends ContentObserver {

    /* JADX INFO: renamed from: a */
    private final Context f94557a;

    /* JADX INFO: renamed from: b */
    private final AudioManager f94558b;

    /* JADX INFO: renamed from: c */
    private final C12628a f94559c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC12630c f94560d;

    /* JADX INFO: renamed from: e */
    private float f94561e;

    public C12631d(Handler handler, Context context, C12628a c12628a, InterfaceC12630c interfaceC12630c) {
        super(handler);
        this.f94557a = context;
        this.f94558b = (AudioManager) context.getSystemService("audio");
        this.f94559c = c12628a;
        this.f94560d = interfaceC12630c;
    }

    /* JADX INFO: renamed from: a */
    private float m89234a() {
        return this.f94559c.m89231a(this.f94558b.getStreamVolume(3), this.f94558b.getStreamMaxVolume(3));
    }

    /* JADX INFO: renamed from: a */
    private boolean m89235a(float f3) {
        return f3 != this.f94561e;
    }

    /* JADX INFO: renamed from: b */
    private void m89236b() {
        this.f94560d.mo89233a(this.f94561e);
    }

    /* JADX INFO: renamed from: c */
    public void m89237c() {
        this.f94561e = m89234a();
        m89236b();
        this.f94557a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* JADX INFO: renamed from: d */
    public void m89238d() {
        this.f94557a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z2) {
        super.onChange(z2);
        float fM89234a = m89234a();
        if (m89235a(fM89234a)) {
            this.f94561e = fM89234a;
            m89236b();
        }
    }
}
