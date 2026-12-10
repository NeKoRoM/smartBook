package com.mbridge.msdk.newreward.function.p303e;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p304f.AbstractC16775a;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.C16664i;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.d */
/* JADX INFO: loaded from: classes5.dex */
public final class C16772d {

    /* JADX INFO: renamed from: a */
    public List<Integer> f124903a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private C16686b f124904b;

    /* JADX INFO: renamed from: c */
    private C16686b f124905c;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.d$a */
    /* JADX INFO: loaded from: classes7.dex */
    private static final class a implements InterfaceC16657b {

        /* JADX INFO: renamed from: a */
        private C16673e f124906a;

        /* JADX INFO: renamed from: b */
        private C16772d f124907b;

        /* JADX INFO: renamed from: c */
        private InterfaceC16657b f124908c;

        /* JADX INFO: renamed from: d */
        private int f124909d;

        public a(C16673e c16673e, C16772d c16772d, InterfaceC16657b interfaceC16657b, int i3) {
            this.f124906a = c16673e;
            this.f124907b = c16772d;
            this.f124908c = interfaceC16657b;
            this.f124909d = i3;
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqFailed(C16309b c16309b) {
            InterfaceC16657b interfaceC16657b = this.f124908c;
            if (interfaceC16657b == null) {
                return;
            }
            try {
                interfaceC16657b.reqFailed(c16309b);
            } catch (Exception e3) {
                C16489af.m112968b("MoreOfferCampaignModel", "reqFailed: ", e3);
            }
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqSuccessful(Object obj) {
            try {
                C16686b c16686b = (C16686b) obj;
                c16686b.m113874b(this.f124906a.m113662G());
                int iM113672Q = (int) (((double) this.f124906a.m113672Q()) * 1.2d);
                c16686b.m113890f(iM113672Q);
                c16686b.m113893g(iM113672Q);
                c16686b.m113873b(Math.max(this.f124906a.m113675T(), c16686b.m113909p()));
                int i3 = this.f124909d;
                if (i3 == 1) {
                    this.f124907b.m114155a(c16686b);
                } else if (i3 == 2) {
                    this.f124907b.m114157b(c16686b);
                }
                if (!TextUtils.isEmpty(c16686b.m113903k())) {
                    MBridgeGlobalCommon.SESSION_ID = c16686b.m113903k();
                }
                InterfaceC16657b interfaceC16657b = this.f124908c;
                if (interfaceC16657b == null) {
                    return;
                }
                interfaceC16657b.reqSuccessful(obj);
            } catch (Exception e3) {
                C16489af.m112968b("MoreOfferCampaignModel", "reqSuccessful: ", e3);
                InterfaceC16657b interfaceC16657b2 = this.f124908c;
                if (interfaceC16657b2 != null) {
                    interfaceC16657b2.reqFailed(new C16309b(880020, e3.getMessage()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final C16686b m114153a() {
        return this.f124904b;
    }

    /* JADX INFO: renamed from: a */
    public final void m114154a(int i3, C16673e c16673e, CampaignEx campaignEx, AbstractC16775a abstractC16775a, InterfaceC16657b interfaceC16657b) {
        if (campaignEx == null) {
            if (interfaceC16657b != null) {
                interfaceC16657b.reqFailed(new C16309b(880020, "more_offer MainCampaign is null"));
                return;
            }
            return;
        }
        try {
            try {
                new C16664i(c16673e).mo113592a(abstractC16775a, new a(c16673e, this, interfaceC16657b, i3));
            } catch (IOException e3) {
                if (interfaceC16657b == null) {
                } else {
                    interfaceC16657b.reqFailed(new C16309b(880020, e3.getMessage()));
                }
            }
        } catch (Exception e4) {
            if (MBridgeConstans.DEBUG) {
                e4.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114155a(C16686b c16686b) {
        this.f124904b = c16686b;
    }

    /* JADX INFO: renamed from: b */
    public final C16686b m114156b() {
        return this.f124905c;
    }

    /* JADX INFO: renamed from: b */
    public final void m114157b(C16686b c16686b) {
        this.f124905c = c16686b;
    }
}
