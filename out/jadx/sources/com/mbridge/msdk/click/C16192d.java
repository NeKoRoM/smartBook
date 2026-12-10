package com.mbridge.msdk.click;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.mbridge.msdk.click.entity.JumpLoaderResult;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p258e.C16413b;

/* JADX INFO: renamed from: com.mbridge.msdk.click.d */
/* JADX INFO: loaded from: classes3.dex */
public final class C16192d extends C16193e {

    /* JADX INFO: renamed from: d */
    private int f121983d;

    /* JADX INFO: renamed from: g */
    private C16413b f121986g;

    /* JADX INFO: renamed from: h */
    private C16204n f121987h;

    /* JADX INFO: renamed from: a */
    JumpLoaderResult f121980a = null;

    /* JADX INFO: renamed from: b */
    private int f121981b = 0;

    /* JADX INFO: renamed from: c */
    private String f121982c = null;

    /* JADX INFO: renamed from: e */
    private InterfaceC16196f f121984e = null;

    /* JADX INFO: renamed from: f */
    private boolean f121985f = true;

    /* JADX INFO: renamed from: i */
    private Handler f121988i = new Handler(Looper.getMainLooper());

    public C16192d(Context context) {
        this.f121986g = new C16413b(context);
        this.f121987h = new C16204n(context);
    }

    @Override // com.mbridge.msdk.click.C16193e
    /* JADX INFO: renamed from: a */
    public final void mo111612a() {
        this.f121985f = false;
    }

    /* JADX INFO: renamed from: a */
    public final void m111613a(String str, CampaignEx campaignEx, InterfaceC16196f interfaceC16196f) {
        this.f121982c = new String(campaignEx.getClickURL());
        this.f121984e = interfaceC16196f;
        this.f121980a = null;
        this.f121987h.m111690a(campaignEx.getClickURL(), interfaceC16196f, CampaignEx.CLICKMODE_ON.equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode()), campaignEx.getId(), str, campaignEx, true, false, C16186a.f121946j);
    }

    /* JADX INFO: renamed from: a */
    public final void m111614a(String str, CampaignEx campaignEx, InterfaceC16196f interfaceC16196f, String str2, boolean z2, boolean z3, int i3) {
        String id;
        boolean z4;
        this.f121982c = str2;
        this.f121984e = interfaceC16196f;
        this.f121980a = null;
        this.f121983d = i3;
        if (campaignEx != null) {
            boolean z5 = CampaignEx.CLICKMODE_ON.equals(campaignEx.getClick_mode()) || "6".equals(campaignEx.getClick_mode());
            id = campaignEx.getId();
            z4 = z5;
        } else {
            id = "";
            z4 = false;
        }
        this.f121987h.m111690a(str2, interfaceC16196f, z4, id, str, campaignEx, z2, z3, i3);
    }
}
