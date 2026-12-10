package com.iab.omid.library.corpmailru.p203a;

import android.content.Context;
import android.database.ContentObserver;
import android.media.AudioManager;
import android.os.Handler;
import android.provider.Settings;

/* JADX INFO: renamed from: com.iab.omid.library.corpmailru.a.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C12722d extends ContentObserver {

    /* JADX INFO: renamed from: a */
    private final Context f94789a;

    /* JADX INFO: renamed from: b */
    private final AudioManager f94790b;

    /* JADX INFO: renamed from: c */
    private final C12719a f94791c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC12721c f94792d;

    /* JADX INFO: renamed from: e */
    private float f94793e;

    public C12722d(Handler handler, Context context, C12719a c12719a, InterfaceC12721c interfaceC12721c) {
        super(handler);
        this.f94789a = context;
        this.f94790b = (AudioManager) context.getSystemService("audio");
        this.f94791c = c12719a;
        this.f94792d = interfaceC12721c;
    }

    /* JADX INFO: renamed from: a */
    private boolean m89681a(float f3) {
        return f3 != this.f94793e;
    }

    /* JADX INFO: renamed from: c */
    private float m89682c() {
        return this.f94791c.m89678a(this.f94790b.getStreamVolume(3), this.f94790b.getStreamMaxVolume(3));
    }

    /* JADX INFO: renamed from: d */
    private void m89683d() {
        this.f94792d.mo89680a(this.f94793e);
    }

    /* JADX INFO: renamed from: a */
    public void m89684a() {
        this.f94793e = m89682c();
        m89683d();
        this.f94789a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, this);
    }

    /* JADX INFO: renamed from: b */
    public void m89685b() {
        this.f94789a.getContentResolver().unregisterContentObserver(this);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z2) {
        super.onChange(z2);
        float fM89682c = m89682c();
        if (m89681a(fM89682c)) {
            this.f94793e = fM89682c;
            m89683d();
        }
    }
}
