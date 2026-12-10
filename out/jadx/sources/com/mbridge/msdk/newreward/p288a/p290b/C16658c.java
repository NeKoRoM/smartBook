package com.mbridge.msdk.newreward.p288a.p290b;

import android.os.SystemClock;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.p249c.C16308a;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.common.MBridgeTaskManager;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16687a;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16688b;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16692f;
import com.mbridge.msdk.newreward.function.p296c.p298b.C16695i;
import com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c;
import com.mbridge.msdk.newreward.function.p304f.C16779e;
import com.mbridge.msdk.newreward.p288a.C16673e;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.c */
/* JADX INFO: loaded from: classes11.dex */
public final class C16658c implements InterfaceC16656a {

    /* JADX INFO: renamed from: a */
    private final C16673e f124278a;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.c$a */
    /* JADX INFO: loaded from: classes8.dex */
    private static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C16686b f124279a;

        /* JADX INFO: renamed from: b */
        private final C16688b f124280b;

        /* JADX INFO: renamed from: c */
        private final boolean f124281c;

        /* JADX INFO: renamed from: d */
        private final int f124282d;

        /* JADX INFO: renamed from: e */
        private final InterfaceC16657b f124283e;

        /* JADX INFO: renamed from: f */
        private final String f124284f;

        public a(C16686b c16686b, C16688b c16688b, boolean z2, int i3, InterfaceC16657b interfaceC16657b, String str) {
            this.f124279a = c16686b;
            this.f124280b = c16688b;
            this.f124281c = z2;
            this.f124282d = i3;
            this.f124283e = interfaceC16657b;
            this.f124284f = str;
        }

        /* JADX INFO: renamed from: a */
        private C16309b m113593a(int i3) {
            String strM113943d;
            boolean z2;
            String strM114658c = "load exception with no mCampaignRequestError";
            C16309b c16309bM111938a = null;
            int iM113935a = 0;
            int i4 = 880002;
            try {
                C16688b c16688b = this.f124280b;
                if (c16688b != null) {
                    String strM113945f = "";
                    if (c16688b.m113941c() == 9) {
                        iM113935a = this.f124280b.m113935a();
                        strM114658c = this.f124280b.m113939b();
                        i4 = this.f124280b.m113941c() == -1 ? 880017 : 880003;
                        z2 = true;
                        strM113945f = this.f124280b.m113945f();
                        strM113943d = "";
                    } else if (this.f124280b.m113941c() == 10) {
                        try {
                            strM114658c = this.f124280b.m113943d();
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
                        switch (this.f124280b.m113941c()) {
                            case 1:
                            case 3:
                            case 4:
                            case 5:
                            case 8:
                                break;
                            case 2:
                            case 7:
                                i4 = 880003;
                                break;
                            case 6:
                            default:
                                i4 = 880020;
                                break;
                        }
                        if (this.f124280b.m113944e() != null) {
                            int iM114657b = this.f124280b.m113944e().m114657b();
                            try {
                                strM114658c = this.f124280b.m113944e().m114658c();
                                iM113935a = iM114657b;
                                strM113943d = this.f124280b.m113943d();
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
                    c16309bM111938a.m111948a("can_retry", Boolean.valueOf(this.f124281c));
                    c16309bM111938a.m111948a("campaign_request_error_type", Integer.valueOf(i3));
                    c16309bM111938a.m111948a("campaign_request_error", this.f124280b);
                    c16309bM111938a.m111954b(z2);
                    if (!TextUtils.isEmpty(strM113945f)) {
                        c16309bM111938a.m111960e(strM113945f);
                    }
                    if (!TextUtils.isEmpty(strM113943d)) {
                        c16309bM111938a.m111962f(strM113943d);
                    }
                    c16309bM111938a.m111958d(this.f124284f);
                }
            } catch (Exception e5) {
                e = e5;
            }
            return c16309bM111938a == null ? C16308a.m111938a(iM113935a, i4, strM114658c) : c16309bM111938a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            InterfaceC16657b interfaceC16657b = this.f124283e;
            if (interfaceC16657b == null || this.f124280b == null) {
                return;
            }
            try {
                interfaceC16657b.reqFailed(m113593a(this.f124282d));
            } catch (Exception e3) {
                C16489af.m112968b("ReqCampaignService", "run: ", e3);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.c$b */
    /* JADX INFO: loaded from: classes10.dex */
    private static class b implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C16686b f124285a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC16657b f124286b;

        public b(C16686b c16686b, InterfaceC16657b interfaceC16657b) {
            this.f124285a = c16686b;
            this.f124286b = interfaceC16657b;
        }

        @Override // java.lang.Runnable
        public final void run() {
            C16686b c16686b;
            InterfaceC16657b interfaceC16657b = this.f124286b;
            if (interfaceC16657b == null || (c16686b = this.f124285a) == null) {
                return;
            }
            try {
                interfaceC16657b.reqSuccessful(c16686b);
            } catch (Exception e3) {
                C16489af.m112968b("ReqCampaignService", "run: ", e3);
            }
        }
    }

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.a.b.c$c */
    /* JADX INFO: loaded from: classes9.dex */
    private static class c implements InterfaceC16689c {

        /* JADX INFO: renamed from: a */
        private final InterfaceC16657b f124287a;

        public c(InterfaceC16657b interfaceC16657b) {
            this.f124287a = interfaceC16657b;
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c
        /* JADX INFO: renamed from: a */
        public final void mo113594a(C16686b c16686b, C16687a c16687a) {
            MBridgeTaskManager.commonExecute(new b(c16686b, this.f124287a));
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c
        /* JADX INFO: renamed from: a */
        public final void mo113595a(C16686b c16686b, C16687a c16687a, long j3, C16688b c16688b) {
            MBridgeTaskManager.commonExecute(new a(c16686b, c16688b, false, 405, this.f124287a, c16687a.m114777k()));
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c
        /* JADX INFO: renamed from: a */
        public final void mo113596a(C16686b c16686b, C16687a c16687a, C16688b c16688b) {
            MBridgeTaskManager.commonExecute(new a(c16686b, c16688b, false, 402, this.f124287a, c16687a.m114777k()));
        }

        @Override // com.mbridge.msdk.newreward.function.p296c.p298b.InterfaceC16689c
        /* JADX INFO: renamed from: b */
        public final void mo113597b(C16686b c16686b, C16687a c16687a, C16688b c16688b) {
            MBridgeTaskManager.commonExecute(new a(c16686b, c16688b, true, 401, this.f124287a, c16687a.m114777k()));
        }
    }

    public C16658c(C16673e c16673e) {
        this.f124278a = c16673e;
    }

    @Override // com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16656a
    /* JADX INFO: renamed from: a */
    public final void mo113592a(Object obj, InterfaceC16657b interfaceC16657b) throws IOException {
        int iM112597d;
        if (obj == null) {
            throw new IOException("ReqCampaignService doReq: params is null");
        }
        try {
            long jM113754p = this.f124278a.m113754p();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (jM113754p <= 0) {
                this.f124278a.m113719c(jElapsedRealtime);
                jM113754p = jElapsedRealtime;
            }
            C16779e c16779e = (C16779e) obj;
            int iM114188b = c16779e.m114188b();
            String strM114191c = c16779e.m114191c();
            String strM114194d = c16779e.m114194d();
            String strM114196e = c16779e.m114196e();
            long jM113671P = ((long) this.f124278a.m113671P()) - (jElapsedRealtime - jM113754p);
            Map<String, String> mapM114198f = c16779e.m114198f();
            C16695i c16695i = new C16695i(iM114188b, strM114191c, strM114194d, Math.max(jM113671P, 0L), strM114196e);
            c16695i.m113929a(mapM114198f);
            c16695i.m113931b(this.f124278a.m113662G());
            c16695i.m113924a((InterfaceC16689c) new c(interfaceC16657b));
            byte[] bArrM114782p = c16695i.m114782p();
            int length = bArrM114782p != null ? bArrM114782p.length : 0;
            c16695i.m113928a(C16436e.f123303h, String.valueOf(length));
            if (bArrM114782p != null && (iM112597d = C16431d.m112589f().m112597d()) > 0 && length > iM112597d) {
                c16695i.m114758a(1);
                c16695i.m113932b("Content-Type", "application/x-www-form-urlencoded");
            }
            C16692f.m113947a().m113950a((C16687a) c16695i);
        } catch (Exception e3) {
            throw new IOException(e3);
        }
    }
}
