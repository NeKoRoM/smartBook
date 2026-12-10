package com.mbridge.msdk.mbbanner.common.util;

import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.mbbanner.common.p276b.InterfaceC16557b;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbanner.common.util.a */
/* JADX INFO: loaded from: classes6.dex */
public class C16574a {

    /* JADX INFO: renamed from: a */
    private static final String f123963a = "a";

    /* JADX INFO: renamed from: b */
    private final Handler f123964b = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c */
    private boolean f123965c;

    /* JADX INFO: renamed from: a */
    public final void m113406a(final InterfaceC16557b interfaceC16557b, final C16309b c16309b) {
        this.f123964b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.2
            @Override // java.lang.Runnable
            public final void run() {
                if (interfaceC16557b != null) {
                    c16309b.m111951a(C16574a.this.f123965c);
                    interfaceC16557b.mo113269a(c16309b);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m113407a(final InterfaceC16557b interfaceC16557b, final CampaignUnit campaignUnit, final String str) {
        C16489af.m112967b(f123963a, "postCampaignSuccess unitId=" + str);
        this.f123964b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.1
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC16557b interfaceC16557b2 = interfaceC16557b;
                if (interfaceC16557b2 != null) {
                    interfaceC16557b2.mo113271a(str, campaignUnit, C16574a.this.f123965c);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m113408a(final InterfaceC16557b interfaceC16557b, final String str, final int i3) {
        C16489af.m112967b(f123963a, "postResourceSuccess unitId=" + str);
        this.f123964b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.3
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC16557b interfaceC16557b2 = interfaceC16557b;
                if (interfaceC16557b2 != null) {
                    interfaceC16557b2.mo113270a(str, i3, C16574a.this.f123965c);
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m113409a(boolean z2) {
        this.f123965c = z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m113410b(final InterfaceC16557b interfaceC16557b, final C16309b c16309b) {
        C16489af.m112967b(f123963a, "postResourceFail unitId=" + c16309b);
        this.f123964b.post(new Runnable() { // from class: com.mbridge.msdk.mbbanner.common.util.a.4
            @Override // java.lang.Runnable
            public final void run() {
                if (interfaceC16557b != null) {
                    c16309b.m111951a(C16574a.this.f123965c);
                    interfaceC16557b.mo113272b(c16309b);
                }
            }
        });
    }
}
