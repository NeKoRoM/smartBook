package com.mbridge.msdk.newreward.p288a.p290b;

import android.os.SystemClock;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16687a;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16688b;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16692f;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16693g;
import com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c;
import com.mbridge.msdk.newreward.function.p304f.C16776b;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.i */
/* JADX INFO: loaded from: classes11.dex */
public final class C16664i implements InterfaceC16656a {

    /* JADX INFO: renamed from: a */
    private final C16673e f124317a;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.i$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static class a implements InterfaceC16689c {

        /* JADX INFO: renamed from: a */
        private final InterfaceC16657b f124318a;

        public a(InterfaceC16657b interfaceC16657b) {
            this.f124318a = interfaceC16657b;
        }

        /* JADX INFO: renamed from: a */
        private C16309b m113615a(C16688b c16688b, int i3, String str) {
            String strM113943d;
            boolean z2;
            C16309b c16309bM111938a = null;
            int iM113935a = 0;
            int i4 = 880002;
            String strM114658c = "load exception with no mCampaignRequestError";
            if (c16688b != null) {
                try {
                    String strM113945f = "";
                    if (c16688b.m113941c() == 9) {
                        iM113935a = c16688b.m113935a();
                        strM114658c = c16688b.m113939b();
                        i4 = c16688b.m113941c() == -1 ? 880017 : 880003;
                        z2 = true;
                        strM113945f = c16688b.m113945f();
                        strM113943d = "";
                    } else if (c16688b.m113941c() == 10) {
                        try {
                            strM114658c = c16688b.m113943d();
                            strM113943d = "";
                            iM113935a = 880023;
                            i4 = 880023;
                            z2 = false;
                        } catch (Exception e3) {
                            e = e3;
                            iM113935a = 880023;
                            e.printStackTrace();
                        }
                    } else {
                        switch (c16688b.m113941c()) {
                            case 0:
                            case 5:
                                i4 = 880020;
                                break;
                            case 6:
                            case 7:
                                i4 = 880003;
                                break;
                        }
                        if (c16688b.m113944e() != null) {
                            int iM114657b = c16688b.m113944e().m114657b();
                            try {
                                strM114658c = c16688b.m113944e().m114658c();
                                iM113935a = iM114657b;
                                strM113943d = c16688b.m113943d();
                            } catch (Exception e4) {
                                e = e4;
                                iM113935a = iM114657b;
                                e.printStackTrace();
                            }
                        } else {
                            strM113943d = "";
                        }
                        z2 = false;
                    }
                    c16309bM111938a = C16308a.m111938a(iM113935a, i4, strM114658c);
                    c16309bM111938a.m111948a("campaign_request_error_type", Integer.valueOf(i3));
                    c16309bM111938a.m111948a("campaign_request_error", c16688b);
                    c16309bM111938a.m111954b(z2);
                    if (!TextUtils.isEmpty(strM113945f)) {
                        c16309bM111938a.m111960e(strM113945f);
                    }
                    if (!TextUtils.isEmpty(strM113943d)) {
                        c16309bM111938a.m111962f(strM113943d);
                    }
                    c16309bM111938a.m111958d(str);
                } catch (Exception e5) {
                    e = e5;
                }
            }
            return c16309bM111938a == null ? C16308a.m111938a(iM113935a, i4, strM114658c) : c16309bM111938a;
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c
        /* JADX INFO: renamed from: a */
        public final void mo113594a(C16686b c16686b, C16687a c16687a) {
            InterfaceC16657b interfaceC16657b = this.f124318a;
            if (interfaceC16657b != null) {
                interfaceC16657b.reqSuccessful(c16686b);
            }
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c
        /* JADX INFO: renamed from: a */
        public final void mo113595a(C16686b c16686b, C16687a c16687a, long j3, C16688b c16688b) {
            if (this.f124318a != null) {
                this.f124318a.reqFailed(m113615a(c16688b, 405, c16687a.m114777k()));
            }
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c
        /* JADX INFO: renamed from: a */
        public final void mo113596a(C16686b c16686b, C16687a c16687a, C16688b c16688b) {
            if (this.f124318a != null) {
                this.f124318a.reqFailed(m113615a(c16688b, 402, c16687a.m114777k()));
            }
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c
        /* JADX INFO: renamed from: b */
        public final void mo113597b(C16686b c16686b, C16687a c16687a, C16688b c16688b) {
            if (this.f124318a != null) {
                this.f124318a.reqFailed(m113615a(c16688b, 401, c16687a.m114777k()));
            }
        }
    }

    public C16664i(C16673e c16673e) {
        this.f124317a = c16673e;
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16656a
    /* JADX INFO: renamed from: a */
    public final void mo113592a(Object obj, InterfaceC16657b interfaceC16657b) throws IOException {
        String str;
        int iM112597d;
        List<CampaignEx> listM114133a;
        if (obj == null) {
            if (interfaceC16657b != null) {
                interfaceC16657b.reqFailed(new C16309b(880001, "ReqMoreOfferService doReq: params is null"));
                return;
            }
            return;
        }
        try {
            long jM113754p = this.f124317a.m113754p();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jM113754p <= 0) {
                this.f124317a.m113719c(jElapsedRealtime);
                jM113754p = jElapsedRealtime;
            }
            int iM113738h = this.f124317a.m113738h();
            String strM113658C = this.f124317a.m113658C();
            String strM113663H = this.f124317a.m113663H();
            long jM113671P = ((long) this.f124317a.m113671P()) - (jElapsedRealtime - jM113754p);
            Map<String, String> mapM114174b = ((C16776b) obj).m114174b();
            if (mapM114174b != null && !mapM114174b.isEmpty()) {
                String str2 = C16431d.m112589f().f123248M;
                if (this.f124317a.m113659D() != null && (listM114133a = this.f124317a.m113659D().m114133a()) != null && !listM114133a.isEmpty()) {
                    try {
                        JSONObject jSONObject = new JSONObject(listM114133a.get(0).getReq_ext_data());
                        String strOptString = jSONObject.optString("mof_domain");
                        if (!TextUtils.isEmpty(strOptString)) {
                            str2 = strOptString + "/openapi/ad/v3";
                        }
                        String strOptString2 = jSONObject.optString("parent_id");
                        if (!TextUtils.isEmpty(strOptString2)) {
                            mapM114174b.put("mof_parent_id", strOptString2);
                        }
                        String strOptString3 = jSONObject.optString("oneId");
                        if (!TextUtils.isEmpty(strOptString3)) {
                            mapM114174b.put("oneId", strOptString3);
                        }
                        String strOptString4 = jSONObject.optString("mcd");
                        if (!TextUtils.isEmpty(strOptString4)) {
                            mapM114174b.put("mcd", strOptString4);
                        }
                    } catch (Exception unused) {
                        str = C16431d.m112589f().f123248M;
                    }
                }
                str = str2;
                C16693g c16693g = new C16693g(iM113738h, strM113658C, strM113663H, Math.max(jM113671P, 0L), str);
                c16693g.m113929a(mapM114174b);
                c16693g.m113924a((InterfaceC16689c) new a(interfaceC16657b));
                byte[] bArrM114782p = c16693g.m114782p();
                int length = bArrM114782p != null ? bArrM114782p.length : 0;
                c16693g.m113928a(C16436e.f123303h, String.valueOf(length));
                if (bArrM114782p != null && (iM112597d = C16431d.m112589f().m112597d()) > 0 && length > iM112597d) {
                    c16693g.m114758a(1);
                    c16693g.m113932b("Content-Type", "application/x-www-form-urlencoded");
                }
                C16692f.m113947a().m113950a((C16687a) c16693g);
                return;
            }
            interfaceC16657b.reqFailed(new C16309b(880001, "ReqMoreOfferService doReq: MoreOfferReqParameters is null"));
        } catch (Exception e3) {
            if (interfaceC16657b != null) {
                interfaceC16657b.reqFailed(new C16309b(880001, "ReqMoreOfferService doReq: parse " + e3.getMessage()));
            }
        }
    }
}
