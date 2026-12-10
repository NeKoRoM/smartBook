package com.mbridge.msdk.video.p315bt.module.p318b;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17518b;
import com.mbridge.msdk.videocommon.p342d.C17519c;

/* JADX INFO: renamed from: com.mbridge.msdk.video.bt.module.b.d */
/* JADX INFO: loaded from: classes12.dex */
public final class C17242d extends C17240b {

    /* JADX INFO: renamed from: a */
    private InterfaceC17246h f126018a;

    /* JADX INFO: renamed from: d */
    private C17519c f126019d;

    /* JADX INFO: renamed from: e */
    private String f126020e;

    /* JADX INFO: renamed from: f */
    private String f126021f;

    /* JADX INFO: renamed from: g */
    private boolean f126022g;

    /* JADX INFO: renamed from: h */
    private Context f126023h;

    /* JADX INFO: renamed from: i */
    private boolean f126024i = false;

    /* JADX INFO: renamed from: j */
    private boolean f126025j = false;

    /* JADX INFO: renamed from: k */
    private boolean f126026k = false;

    /* JADX WARN: Code duplicated, block: B:10:0x0042  */
    public C17242d(Context context, boolean z2, C17519c c17519c, CampaignEx campaignEx, InterfaceC17246h interfaceC17246h, String str, String str2) {
        long jM111307ad;
        this.f126018a = interfaceC17246h;
        this.f126019d = c17519c;
        this.f126020e = str2;
        this.f126021f = str;
        this.f126022g = z2;
        this.f126023h = context;
        try {
            String strM111997k = C16315c.m112030m().m111997k();
            if (TextUtils.isEmpty(strM111997k)) {
                jM111307ad = 0;
            } else {
                C16180g c16180gM111490b = C16181h.m111482a().m111490b(strM111997k);
                if (c16180gM111490b == null) {
                    C16181h.m111482a();
                    c16180gM111490b = C16182i.m111503a();
                }
                if (c16180gM111490b != null) {
                    jM111307ad = c16180gM111490b.m111307ad() * 1000;
                } else {
                    jM111307ad = 0;
                }
            }
            C17517a c17517aM115791b = C17518b.m115780a().m115791b();
            long jM115774f = c17517aM115791b != null ? c17517aM115791b.m115774f() : 0L;
            if (campaignEx != null) {
                if (!campaignEx.isSpareOffer(jM115774f, jM111307ad)) {
                    campaignEx.setSpareOfferFlag(0);
                    campaignEx.setCbt(0);
                    return;
                }
                campaignEx.setSpareOfferFlag(1);
                if (c17519c.m115870y() == 1) {
                    campaignEx.setCbt(1);
                } else {
                    campaignEx.setCbt(0);
                }
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114083a(C16456c c16456c) {
        super.mo114083a(c16456c);
        InterfaceC17246h interfaceC17246h = this.f126018a;
        if (interfaceC17246h == null || this.f126024i) {
            return;
        }
        this.f126024i = true;
        this.f126014b = true;
        interfaceC17246h.mo114083a(c16456c);
        this.f126018a.mo114082a(2, this.f126021f, this.f126020e);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114084a(C16456c c16456c, String str) {
        super.mo114084a(c16456c, str);
        InterfaceC17246h interfaceC17246h = this.f126018a;
        if (interfaceC17246h == null || this.f126025j) {
            return;
        }
        this.f126025j = true;
        this.f126015c = true;
        interfaceC17246h.mo114084a(c16456c, str);
        this.f126018a.mo114082a(4, this.f126021f, this.f126020e);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114085a(C16456c c16456c, boolean z2, C17513c c17513c) {
        super.mo114085a(c16456c, z2, c17513c);
        InterfaceC17246h interfaceC17246h = this.f126018a;
        if (interfaceC17246h == null || this.f126026k) {
            return;
        }
        this.f126026k = true;
        interfaceC17246h.mo114082a(7, this.f126021f, this.f126020e);
        this.f126018a.mo114085a(c16456c, z2, c17513c);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114086a(String str, String str2) {
        super.mo114086a(str, str2);
        InterfaceC17246h interfaceC17246h = this.f126018a;
        if (interfaceC17246h != null) {
            interfaceC17246h.mo114086a(str, str2);
            this.f126018a.mo114082a(5, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114087a(boolean z2, int i3) {
        super.mo114087a(z2, i3);
        InterfaceC17246h interfaceC17246h = this.f126018a;
        if (interfaceC17246h == null || this.f126026k) {
            return;
        }
        interfaceC17246h.mo114087a(z2, i3);
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: a */
    public final void mo114088a(boolean z2, String str, String str2) {
        super.mo114088a(z2, str, str2);
        InterfaceC17246h interfaceC17246h = this.f126018a;
        if (interfaceC17246h != null) {
            interfaceC17246h.mo114088a(z2, str, str2);
        }
    }

    @Override // com.mbridge.msdk.video.p315bt.module.p318b.C17240b, com.mbridge.msdk.video.p315bt.module.p318b.InterfaceC17246h
    /* JADX INFO: renamed from: b */
    public final void mo114089b(String str, String str2) {
        super.mo114089b(str, str2);
        InterfaceC17246h interfaceC17246h = this.f126018a;
        if (interfaceC17246h != null) {
            interfaceC17246h.mo114089b(str, str2);
            this.f126018a.mo114082a(6, str, str2);
        }
    }
}
