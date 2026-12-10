package com.mbridge.msdk.mbbid.common.p281a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.mbbanner.common.util.BannerUtils;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbbid.common.p282b.C16581a;
import com.mbridge.msdk.mbbid.common.p283c.C16584a;
import com.mbridge.msdk.mbbid.out.BidListennning;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.mbridge.msdk.p244e.C16299b;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.mbridge.msdk.mbbid.common.a.b */
/* JADX INFO: loaded from: classes12.dex */
public final class C16579b {

    /* JADX INFO: renamed from: a */
    private String f123985a;

    /* JADX INFO: renamed from: b */
    private String f123986b;

    /* JADX INFO: renamed from: c */
    private String f123987c;

    /* JADX INFO: renamed from: e */
    private BidListennning f123989e;

    /* JADX INFO: renamed from: f */
    private BidResponsedEx f123990f;

    /* JADX INFO: renamed from: g */
    private int f123991g;

    /* JADX INFO: renamed from: i */
    private long f123993i;

    /* JADX INFO: renamed from: j */
    private long f123994j;

    /* JADX INFO: renamed from: k */
    private boolean f123995k;

    /* JADX INFO: renamed from: l */
    private int f123996l;

    /* JADX INFO: renamed from: h */
    private boolean f123992h = false;

    /* JADX INFO: renamed from: d */
    private Context f123988d = C16315c.m112030m().m111984c();

    public C16579b(String str, String str2, String str3) {
        this.f123985a = str;
        this.f123986b = str2;
        this.f123987c = str3;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113414a(C16579b c16579b, BidResponsed bidResponsed) {
        BidListennning bidListennning = c16579b.f123989e;
        if (bidListennning != null) {
            bidListennning.onSuccessed(bidResponsed);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m113416a(String str) {
        BidListennning bidListennning = this.f123989e;
        if (bidListennning != null) {
            bidListennning.onFailed(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m113419a(int i3) {
        this.f123996l = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113420a(long j3) {
        this.f123993i = j3;
    }

    /* JADX INFO: renamed from: a */
    public final void m113421a(BidListennning bidListennning) {
        this.f123989e = bidListennning;
    }

    /* JADX INFO: renamed from: a */
    public final void m113422a(boolean z2) {
        this.f123995k = z2;
    }

    /* JADX INFO: renamed from: b */
    public final void m113423b(int i3) {
        this.f123991g = i3;
    }

    /* JADX INFO: renamed from: b */
    public final void m113424b(long j3) {
        this.f123994j = j3;
    }

    /* JADX INFO: renamed from: b */
    public final void m113425b(boolean z2) {
        try {
            if (this.f123992h) {
                m113416a("current unit is biding");
                return;
            }
            this.f123992h = true;
            if (this.f123988d == null) {
                m113416a("context is null");
            }
            C16581a c16581a = new C16581a(this.f123988d);
            C16436e c16436e = new C16436e();
            String strM111997k = C16315c.m112030m().m111997k();
            c16436e.m112603a("app_id", strM111997k);
            c16436e.m112603a("sign", SameMD5.getMD5(strM111997k + C16315c.m112030m().m111980b()));
            c16436e.m112603a(MBridgeConstans.PROPERTIES_UNIT_ID, this.f123986b);
            if (TextUtils.isEmpty(this.f123985a)) {
                this.f123985a = "";
            }
            c16436e.m112603a("placement_id", this.f123985a);
            if (C16299b.m111872a()) {
                c16436e.m112603a("install_ids", "");
            }
            c16436e.m112603a("bid_floor", this.f123987c);
            c16436e.m112603a(C16436e.f123300e, C16494ak.m113024a(this.f123988d, this.f123986b));
            c16436e.m112603a(C16436e.f123299d, C16395b.m112475a(this.f123986b, ""));
            String str = "1";
            c16436e.m112603a("req_type", this.f123995k ? "1" : "2");
            c16436e.m112603a("orientation", C16485ab.m112927s(this.f123988d) + "");
            int i3 = this.f123991g;
            if (i3 == 296) {
                if (this.f123993i <= 0 || this.f123994j <= 0) {
                    m113416a("bid required param is missing or error");
                    return;
                }
                c16436e.m112603a(AbstractC16378b.JSON_KEY_UNIT_SIZE, this.f123994j + "x" + this.f123993i);
                try {
                    int i4 = BannerUtils.f123962a;
                    Method method = BannerUtils.class.getMethod("getCloseIds", String.class);
                    if (method.invoke(null, this.f123986b) instanceof String) {
                        c16436e.m112603a("close_id", method.invoke(null, this.f123986b).toString());
                    }
                } catch (Exception unused) {
                    m113416a("banner module is miss");
                    return;
                }
            } else if (i3 == 297) {
                if (this.f123993i <= 0 || this.f123994j <= 0) {
                    m113416a("ad display area is too small");
                    return;
                }
                c16436e.m112603a(AbstractC16378b.JSON_KEY_UNIT_SIZE, this.f123994j + "x" + this.f123993i);
                StringBuilder sb = new StringBuilder();
                sb.append(this.f123996l);
                sb.append("");
                c16436e.m112603a("orientation", sb.toString());
            } else if (i3 != 298) {
                if (!z2) {
                    str = "0";
                }
                c16436e.m112603a("rw_plus", str);
            } else {
                if (this.f123993i <= 0 || this.f123994j <= 0) {
                    m113416a("bid required param is missing or error");
                    return;
                }
                c16436e.m112603a(AbstractC16378b.JSON_KEY_UNIT_SIZE, this.f123994j + "x" + this.f123993i);
            }
            final String md5 = SameMD5.getMD5(C16494ak.m113061d());
            c16436e.m112603a(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID, md5);
            AbstractC16578a abstractC16578a = new AbstractC16578a(this.f123985a, this.f123986b) { // from class: com.mbridge.msdk.mbbid.common.a.b.1
                @Override // com.mbridge.msdk.mbbid.common.p282b.AbstractC16582b
                /* JADX INFO: renamed from: a */
                public final void mo113426a(int i5, String str2) {
                    C16579b.this.f123992h = false;
                    C16584a.m113435a(C16579b.this.f123988d, C16579b.this.f123986b, str2, md5);
                    C16579b.this.m113416a(str2);
                }

                @Override // com.mbridge.msdk.mbbid.common.p282b.AbstractC16582b
                /* JADX INFO: renamed from: a */
                public final void mo113427a(BidResponsedEx bidResponsedEx) {
                    C16579b.this.f123992h = false;
                    C16579b.this.f123990f = bidResponsedEx;
                    C16584a.m113436a(C16579b.this.f123988d, C16579b.this.f123986b, bidResponsedEx.getBidId(), md5, bidResponsedEx.getBidToken());
                    C16579b.m113414a(C16579b.this, (BidResponsed) bidResponsedEx);
                }
            };
            abstractC16578a.setUnitId(this.f123986b);
            abstractC16578a.setPlacementId(this.f123985a);
            c16581a.get(1, C16431d.m112589f().m112592a(false, ""), c16436e, abstractC16578a, "bid_request", 30000L);
        } catch (Throwable th) {
            m113416a(th.getMessage());
        }
    }
}
