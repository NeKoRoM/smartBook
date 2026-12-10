package com.iab.omid.library.bytedance2.devicevolume;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: renamed from: com.iab.omid.library.bytedance2.devicevolume.d */
/* JADX INFO: loaded from: classes9.dex */
public final class C12679d extends ContentObserver {

    /* JADX INFO: renamed from: a */
    private final Context f94687a;

    /* JADX INFO: renamed from: b */
    private final AudioManager f94688b;

    /* JADX INFO: renamed from: c */
    private final C12676a f94689c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC12678c f94690d;

    /* JADX INFO: renamed from: e */
    private float f94691e;

    public C12679d(Handler handler, Context context, C12676a c12676a, InterfaceC12678c interfaceC12678c) {
        super(handler);
        this.f94687a = context;
        this.f94688b = (AudioManager) context.getSystemService("audio");
        this.f94689c = c12676a;
        this.f94690d = interfaceC12678c;
    }

    /* JADX INFO: renamed from: a */
    private float m89478a() {
        return this.f94689c.m89475a(this.f94688b.getStreamVolume(3), this.f94688b.getStreamMaxVolume(3));
    }

    /* JADX INFO: renamed from: a */
    private boolean m89479a(float f3) {
        return f3 != this.f94691e;
    }

    /* JADX INFO: renamed from: b */
    private void m89480b() {
        this.f94690d.mo89477a(this.f94691e);
    }

    /* JADX INFO: renamed from: c */
    public void m89481c() {
        this.f94691e = m89478a();
        m89480b();
        this.f94687a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* JADX INFO: renamed from: d */
    public void m89482d() {
        this.f94687a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z2) {
        super.onChange(z2);
        float fM89478a = m89478a();
        if (m89479a(fM89478a)) {
            this.f94691e = fM89478a;
            m89480b();
        }
    }
}
