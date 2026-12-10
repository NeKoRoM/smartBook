package com.mbridge.msdk.newreward.function.p303e;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.C16383g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.C16402c;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeError;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.common.MBridgeSharedPreferenceModel;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16685a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p302d.C16768c;
import com.mbridge.msdk.newreward.function.p304f.AbstractC16775a;
import com.mbridge.msdk.newreward.p288a.C16673e;
import com.mbridge.msdk.newreward.p288a.p290b.C16658c;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.videocommon.p342d.C17517a;
import com.mbridge.msdk.videocommon.p342d.C17519c;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.a */
/* JADX INFO: loaded from: classes14.dex */
public final class C16769a {

    /* JADX INFO: renamed from: a */
    private C16686b f124871a;

    /* JADX INFO: renamed from: b */
    private C16673e f124872b;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.e.a$a */
    /* JADX INFO: loaded from: classes.dex */
    private static final class a implements InterfaceC16657b {

        /* JADX INFO: renamed from: a */
        private final C16673e f124874a;

        /* JADX INFO: renamed from: b */
        private final C16769a f124875b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC16657b f124876c;

        public a(C16673e c16673e, C16769a c16769a, InterfaceC16657b interfaceC16657b) {
            this.f124874a = c16673e;
            this.f124875b = c16769a;
            this.f124876c = interfaceC16657b;
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqFailed(C16309b c16309b) {
            InterfaceC16657b interfaceC16657b = this.f124876c;
            if (interfaceC16657b == null) {
                return;
            }
            try {
                interfaceC16657b.reqFailed(c16309b);
            } catch (Exception e3) {
                C16489af.m112968b("CampaignModel", "reqFailed: ", e3);
            }
        }

        @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b
        public final void reqSuccessful(Object obj) {
            try {
                C16686b c16686b = (C16686b) obj;
                c16686b.m113874b(this.f124874a.m113662G());
                int iM113672Q = (int) (((double) this.f124874a.m113672Q()) * 1.2d);
                c16686b.m113890f(iM113672Q);
                c16686b.m113893g(iM113672Q);
                c16686b.m113873b(Math.max(this.f124874a.m113675T(), c16686b.m113909p()));
                if (c16686b.m113871b() == 0) {
                    this.f124875b.m114135a(c16686b);
                    C16768c.m114128a().m114130b().m114120a(c16686b);
                }
                if (!TextUtils.isEmpty(c16686b.m113903k())) {
                    MBridgeGlobalCommon.SESSION_ID = c16686b.m113903k();
                }
                MBridgeSharedPreferenceModel.getInstance().putInteger(String.format(MBridgeCommon.SharedPreference.KEY_VCN, c16686b.m113885e()), c16686b.m113857F());
                InterfaceC16657b interfaceC16657b = this.f124876c;
                if (interfaceC16657b == null) {
                    return;
                }
                interfaceC16657b.reqSuccessful(obj);
            } catch (Exception e3) {
                C16489af.m112968b("CampaignModel", "reqSuccessful: ", e3);
                InterfaceC16657b interfaceC16657b2 = this.f124876c;
                if (interfaceC16657b2 != null) {
                    interfaceC16657b2.reqFailed(new C16309b(880020, e3.getMessage()));
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m114131a(C16332j c16332j, CampaignEx campaignEx) {
        if (c16332j == null || c16332j.m112206b(campaignEx.getId())) {
            return;
        }
        C16383g c16383g = new C16383g();
        c16383g.m112316a(campaignEx.getId());
        c16383g.m112318b(campaignEx.getFca());
        c16383g.m112320c(campaignEx.getFcb());
        c16383g.m112314a(0);
        c16383g.m112322d(0);
        c16383g.m112315a(System.currentTimeMillis());
        c16332j.m112204a(c16383g);
    }

    /* JADX INFO: renamed from: a */
    private boolean m114132a(C16685a c16685a) {
        CampaignEx campaignExM113847h;
        if (c16685a != null && (campaignExM113847h = c16685a.m113847h()) != null) {
            try {
                if (campaignExM113847h.getPlayable_ads_without_video() == 2) {
                    return true;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public final List<CampaignEx> m114133a() {
        C16686b c16686b = this.f124871a;
        if (c16686b == null) {
            return null;
        }
        return c16686b.m113856E();
    }

    /* JADX INFO: renamed from: a */
    public final void m114134a(C16673e c16673e, AbstractC16775a abstractC16775a, InterfaceC16657b interfaceC16657b) {
        this.f124872b = c16673e;
        try {
            new C16658c(c16673e).mo113592a(abstractC16775a, new a(c16673e, this, interfaceC16657b));
        } catch (IOException e3) {
            if (interfaceC16657b != null) {
                interfaceC16657b.reqFailed(new C16309b(880020, e3.getMessage()));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m114135a(C16686b c16686b) {
        this.f124871a = c16686b;
    }

    /* JADX INFO: renamed from: a */
    public final void m114136a(C16686b c16686b, boolean z2) throws MBridgeError {
        boolean z3;
        if (c16686b == null || c16686b.m113914u() == null) {
            throw new MBridgeError(880003, "Need show campaign list is NULL!");
        }
        for (C16685a c16685a : c16686b.m113914u()) {
            CampaignEx campaignExM113847h = c16685a.m113847h();
            if (campaignExM113847h != null && campaignExM113847h.getOfferType() != 99) {
                if (m114132a(c16685a)) {
                    z3 = (C16499ap.m113095a(campaignExM113847h.getendcard_url()) && TextUtils.isEmpty(campaignExM113847h.getMraid())) ? false : true;
                    if (c16685a.m113845f() == null && c16685a.m113844e() == null) {
                        throw new MBridgeError(880003, "playable offer endcard or mraid is null");
                    }
                } else {
                    z3 = !C16499ap.m113095a(campaignExM113847h.getVideoUrlEncode());
                    if (c16685a.m113843d() == null) {
                        throw new MBridgeError(880003, "No video campaign");
                    }
                }
                if (z3) {
                    Context contextM111984c = C16315c.m112030m().m111984c();
                    if (C16299b.m111872a() && C16494ak.m113057c(campaignExM113847h)) {
                        campaignExM113847h.setRtinsType(C16494ak.m113056c(contextM111984c, campaignExM113847h.getPackageName()) ? 1 : 2);
                    }
                    try {
                        C16673e c16673e = this.f124872b;
                        String str = "";
                        if (c16673e != null && c16673e.m113659D() != null && this.f124872b.m113659D().f124871a != null) {
                            str = this.f124872b.m113659D().f124871a.m113863a() + "";
                        }
                        C16456c c16456cM112736a = C16457d.m112733a().m112736a(campaignExM113847h.getLocalRequestId(), str);
                        if (c16456cM112736a == null) {
                            c16456cM112736a = new C16456c();
                            c16456cM112736a.m112698c(campaignExM113847h.getLocalRequestId());
                            c16456cM112736a.m112692b(campaignExM113847h.getAdType());
                            c16456cM112736a.m112702d(campaignExM113847h.getCampaignUnitId());
                            c16456cM112736a.m112716i(campaignExM113847h.isBidCampaign() ? "1" : "0");
                        }
                        c16456cM112736a.m112684a(campaignExM113847h);
                        C16673e c16673e2 = this.f124872b;
                        if (c16673e2 != null && c16673e2.m113764x() != null) {
                            C17517a c17517aM114169a = this.f124872b.m113764x().m114169a();
                            if (c17517aM114169a != null) {
                                c16456cM112736a.m112714h(c17517aM114169a.m115765b());
                                c16456cM112736a.m112709f(c17517aM114169a.m115768c());
                            }
                            C17519c c17519cM114171b = this.f124872b.m113764x().m114171b();
                            if (c17519cM114171b != null) {
                                c16456cM112736a.m112712g(c17519cM114171b.m115844l());
                                c16456cM112736a.m112726n(c17519cM114171b.m115842k());
                            }
                        }
                        C16402c.m112511a(campaignExM113847h, C16315c.m112030m().m111984c(), c16456cM112736a, new C16402c.a() { // from class: com.mbridge.msdk.newreward.function.e.a.1
                            @Override // com.mbridge.msdk.foundation.same.C16402c.a
                            /* JADX INFO: renamed from: a */
                            public final void mo112514a(String str2, C16456c c16456c) {
                                C16457d.m112733a().m112743a(str2, c16456c);
                            }
                        });
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                    }
                    if (z2) {
                        continue;
                    } else {
                        if (C16402c.m112513b(contextM111984c, campaignExM113847h) == 0) {
                            c16685a.m113840b(true);
                            C16494ak.m113037a(c16686b.m113885e(), campaignExM113847h, C16393a.f123100x);
                            this.f124872b.m113697a(campaignExM113847h.getId());
                            throw new MBridgeError(880021, "APP ALREADY INSTALLED");
                        }
                        if (C16402c.m112513b(contextM111984c, campaignExM113847h) == 1) {
                            c16685a.m113840b(false);
                            if (c16686b.m113863a() > 0) {
                                C16494ak.m113037a(c16686b.m113885e(), campaignExM113847h, C16393a.f123100x);
                                this.f124872b.m113697a(campaignExM113847h.getId());
                                throw new MBridgeError(880021, "FILTER BUT CALLBACK SUCCEED");
                            }
                        } else if (C16402c.m112513b(contextM111984c, campaignExM113847h) == 2) {
                            c16685a.m113840b(false);
                            C16494ak.m113037a(c16686b.m113885e(), campaignExM113847h, C16393a.f123100x);
                            throw new MBridgeError(880003, "campaign is exception");
                        }
                    }
                } else {
                    continue;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final C16686b m114137b() {
        return this.f124871a;
    }

    /* JADX INFO: renamed from: b */
    public final void m114138b(C16686b c16686b) {
        if (c16686b == null || c16686b.m113914u() == null) {
            return;
        }
        Context contextM111984c = C16315c.m112030m().m111984c();
        C16332j c16332jM112201a = C16332j.m112201a(C16329g.m112189a(contextM111984c));
        Iterator<C16685a> it = c16686b.m113914u().iterator();
        while (it.hasNext()) {
            CampaignEx campaignExM113847h = it.next().m113847h();
            if (campaignExM113847h != null) {
                if (!C16299b.m111872a()) {
                    m114131a(c16332jM112201a, campaignExM113847h);
                } else if (!C16494ak.m113056c(contextM111984c, campaignExM113847h.getPackageName())) {
                    m114131a(c16332jM112201a, campaignExM113847h);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final boolean m114139c() {
        C16686b c16686b = this.f124871a;
        return c16686b != null && c16686b.m113919z();
    }
}
