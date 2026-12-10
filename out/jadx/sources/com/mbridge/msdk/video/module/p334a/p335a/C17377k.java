package com.mbridge.msdk.video.module.p334a.p335a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.click.C16185a;
import com.mbridge.msdk.click.p232a.C16186a;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.entity.C16380d;
import com.mbridge.msdk.foundation.entity.C16382f;
import com.mbridge.msdk.foundation.entity.C16390n;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16324b;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16331i;
import com.mbridge.msdk.foundation.p252db.C16332j;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.C16464g;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16499ap;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.mbridge.msdk.video.module.p336b.C17383b;
import com.mbridge.msdk.videocommon.download.C17520a;
import com.mbridge.msdk.videocommon.p339a.C17510a;
import com.mbridge.msdk.videocommon.p340b.C17513c;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.video.module.a.a.k */
/* JADX INFO: loaded from: classes12.dex */
public class C17377k extends C17372f {

    /* JADX INFO: renamed from: a */
    protected boolean f126635a;

    /* JADX INFO: renamed from: b */
    protected CampaignEx f126636b;

    /* JADX INFO: renamed from: c */
    protected List<CampaignEx> f126637c;

    /* JADX INFO: renamed from: d */
    protected boolean f126638d;

    /* JADX INFO: renamed from: e */
    protected C17520a f126639e;

    /* JADX INFO: renamed from: f */
    protected C17513c f126640f;

    /* JADX INFO: renamed from: g */
    protected String f126641g;

    /* JADX INFO: renamed from: h */
    protected String f126642h;

    /* JADX INFO: renamed from: i */
    protected InterfaceC17366a f126643i;

    /* JADX INFO: renamed from: j */
    protected int f126644j;

    /* JADX INFO: renamed from: k */
    private boolean f126645k = false;

    /* JADX INFO: renamed from: l */
    private boolean f126646l = false;

    /* JADX INFO: renamed from: m */
    private boolean f126647m = false;

    public C17377k(CampaignEx campaignEx, C17520a c17520a, C17513c c17513c, String str, String str2, InterfaceC17366a interfaceC17366a, int i3, boolean z2) {
        this.f126638d = false;
        this.f126643i = new C17372f();
        this.f126644j = 1;
        if (!z2 && campaignEx != null && C16499ap.m113096b(str2) && c17520a != null && interfaceC17366a != null) {
            this.f126636b = campaignEx;
            this.f126642h = str;
            this.f126641g = str2;
            this.f126639e = c17520a;
            this.f126640f = c17513c;
            this.f126643i = interfaceC17366a;
            this.f126635a = true;
            this.f126644j = i3;
            this.f126638d = false;
            return;
        }
        if (!z2 || campaignEx == null || !C16499ap.m113096b(str2) || interfaceC17366a == null) {
            return;
        }
        this.f126636b = campaignEx;
        this.f126642h = str;
        this.f126641g = str2;
        this.f126639e = c17520a;
        this.f126640f = c17513c;
        this.f126643i = interfaceC17366a;
        this.f126635a = true;
        this.f126644j = i3;
        this.f126638d = true;
    }

    /* JADX INFO: renamed from: a */
    public final void m115481a() {
        if (!this.f126635a || this.f126636b == null) {
            return;
        }
        C16390n c16390n = new C16390n("2000061", this.f126636b.getId(), this.f126636b.getRequestId(), this.f126636b.getRequestIdNotice(), this.f126641g, C16485ab.m112914m(C16315c.m112030m().m111984c()));
        c16390n.m112428d(this.f126636b.isMraid() ? C16390n.f123011a : C16390n.f123012b);
        C16464g.m112799b(c16390n, C16315c.m112030m().m111984c(), this.f126641g);
    }

    /* JADX INFO: renamed from: a */
    public final void m115482a(int i3) {
        if (this.f126636b != null) {
            if (i3 == 1 || i3 == 2) {
                C17383b.m115503a(C16315c.m112030m().m111984c(), this.f126636b, i3, this.f126644j);
            }
        }
    }

    @Override // com.mbridge.msdk.video.module.p334a.p335a.C17372f, com.mbridge.msdk.video.module.p334a.InterfaceC17366a
    /* JADX INFO: renamed from: a */
    public void mo115024a(int i3, Object obj) {
        super.mo115024a(i3, obj);
        this.f126643i.mo115024a(i3, obj);
    }

    /* JADX INFO: renamed from: a */
    public final void m115483a(int i3, String str) {
        if (this.f126636b != null) {
            C16464g.m112801c(new C16390n("2000062", this.f126636b.getId(), this.f126636b.getRequestId(), this.f126636b.getRequestIdNotice(), this.f126641g, C16485ab.m112914m(C16315c.m112030m().m111984c()), i3, str), C16315c.m112030m().m111984c(), this.f126641g);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115484a(CampaignEx campaignEx) {
        this.f126636b = campaignEx;
    }

    /* JADX INFO: renamed from: a */
    protected final void m115485a(String str) {
        try {
            if (this.f126636b != null) {
                C16458e c16458e = new C16458e();
                c16458e.m112758a("url", this.f126636b.getVideoUrlEncode());
                c16458e.m112758a("reason", str);
                String noticeUrl = this.f126636b.getNoticeUrl();
                String clickURL = this.f126636b.getClickURL();
                if (!TextUtils.isEmpty(noticeUrl)) {
                    c16458e.m112758a("offer_url", noticeUrl);
                } else if (!TextUtils.isEmpty(clickURL)) {
                    c16458e.m112758a("offer_url", clickURL);
                }
                C16457d.m112733a().m112742a("2000021", this.f126636b, c16458e);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115486a(List<CampaignEx> list) {
        this.f126637c = list;
    }

    /* JADX INFO: renamed from: b */
    public final void m115487b() {
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.1
            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C17377k c17377k = C17377k.this;
                    if (!c17377k.f126635a || c17377k.f126636b == null || !C16499ap.m113096b(c17377k.f126641g) || C16315c.m112030m().m111984c() == null) {
                        return;
                    }
                    C16331i c16331iM112197a = C16331i.m112197a(C16329g.m112189a(C16315c.m112030m().m111984c()));
                    C16382f c16382f = new C16382f();
                    c16382f.m112307a(System.currentTimeMillis());
                    c16382f.m112310b(C17377k.this.f126641g);
                    c16382f.m112308a(C17377k.this.f126636b.getId());
                    c16331iM112197a.m112199a(c16382f);
                } catch (Throwable th) {
                    C16489af.m112968b("NotifyListener", th.getMessage(), th);
                }
            }
        };
        C16316d.m112031a();
        C16416a.m112553b().execute(runnable);
    }

    /* JADX INFO: renamed from: b */
    public final void m115488b(int i3) {
        CampaignEx campaignEx = this.f126636b;
        if (campaignEx != null) {
            String noticeUrl = campaignEx.getNoticeUrl();
            if (TextUtils.isEmpty(noticeUrl)) {
                return;
            }
            if (i3 == 1 || i3 == 2) {
                if (!noticeUrl.contains("endscreen_type")) {
                    StringBuilder sb = new StringBuilder(noticeUrl);
                    if (noticeUrl.contains("?")) {
                        sb.append("&endscreen_type=");
                        sb.append(i3);
                    } else {
                        sb.append("?endscreen_type=");
                        sb.append(i3);
                    }
                    noticeUrl = sb.toString();
                } else if (i3 == 2) {
                    if (noticeUrl.contains("endscreen_type=1")) {
                        noticeUrl = noticeUrl.replace("endscreen_type=1", "endscreen_type=2");
                    }
                } else if (noticeUrl.contains("endscreen_type=2")) {
                    noticeUrl = noticeUrl.replace("endscreen_type=2", "endscreen_type=1");
                }
                this.f126636b.setNoticeUrl(noticeUrl);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    protected final void m115489b(String str) {
        List<CampaignEx> list;
        if (this.f126636b == null || (list = this.f126637c) == null || list.size() == 0 || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("camp_position")) {
                this.f126636b = this.f126637c.get(jSONObject.getInt("camp_position"));
            }
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("NotifyListener", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m115490c() {
        try {
            Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.2
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C17377k c17377k = C17377k.this;
                        if (c17377k.f126635a && c17377k.f126636b != null && C16499ap.m113096b(c17377k.f126641g)) {
                            C17510a c17510aM115721a = C17510a.m115721a();
                            C17377k c17377k2 = C17377k.this;
                            c17510aM115721a.m115729a(c17377k2.f126636b, c17377k2.f126641g);
                        }
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            e3.printStackTrace();
                        }
                    }
                    try {
                        C17510a c17510aM115721a2 = C17510a.m115721a();
                        C17377k c17377k3 = C17377k.this;
                        c17510aM115721a2.m115741c(c17377k3.f126642h, c17377k3.f126636b.getAdType());
                    } catch (Exception e4) {
                        if (MBridgeConstans.DEBUG) {
                            e4.printStackTrace();
                        }
                    } catch (Throwable th) {
                        C16489af.m112964a("NotifyListener", th.getMessage());
                    }
                }
            };
            C16316d.m112031a();
            C16416a.m112553b().execute(runnable);
        } catch (Throwable th) {
            C16489af.m112968b("NotifyListener", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: d */
    protected final void m115491d() {
        C17520a c17520a = this.f126639e;
        if (c17520a != null) {
            c17520a.m115930f(true);
        }
    }

    /* JADX INFO: renamed from: e */
    protected final void m115492e() {
        CampaignEx campaignEx;
        Map<String, Long> map;
        String str;
        try {
            CampaignEx campaignEx2 = this.f126636b;
            if (campaignEx2 != null && campaignEx2.isDynamicView() && this.f126638d && !this.f126636b.isCampaignIsFiltered()) {
                this.f126646l = true;
                return;
            }
            if (!this.f126635a || (campaignEx = this.f126636b) == null || TextUtils.isEmpty(campaignEx.getOnlyImpressionURL()) || (map = C16395b.f123116k) == null || map.containsKey(this.f126636b.getOnlyImpressionURL()) || this.f126646l) {
                return;
            }
            C16395b.f123116k.put(this.f126636b.getOnlyImpressionURL(), Long.valueOf(System.currentTimeMillis()));
            String onlyImpressionURL = this.f126636b.getOnlyImpressionURL();
            if (this.f126636b.getSpareOfferFlag() == 1) {
                str = onlyImpressionURL + "&to=1&cbt=" + this.f126636b.getCbt() + "&tmorl=" + this.f126644j;
            } else {
                str = onlyImpressionURL + "&to=0&cbt=" + this.f126636b.getCbt() + "&tmorl=" + this.f126644j;
            }
            String str2 = str;
            if (!this.f126638d || this.f126636b.isCampaignIsFiltered()) {
                C16185a.m111528a(C16315c.m112030m().m111984c(), this.f126636b, this.f126641g, str2, false, true, C16186a.f121944h);
                m115490c();
            }
            this.f126646l = true;
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    protected final void m115493f() {
        try {
            if (!this.f126635a || this.f126645k || TextUtils.isEmpty(this.f126636b.getImpressionURL())) {
                return;
            }
            this.f126645k = true;
            if (this.f126636b.isBidCampaign() && this.f126636b != null) {
                try {
                    HashMap map = new HashMap();
                    List<C16380d> listM112123a = C16324b.m112119a(C16315c.m112030m().m111984c()).m112123a(this.f126636b.getCampaignUnitId(), this.f126636b.getRequestId());
                    if (listM112123a != null && listM112123a.size() > 0 && listM112123a.get(0) != null) {
                        if (listM112123a.get(0).m112281c() == 1) {
                            map.put("encrypt_p=", "encrypt_p=" + listM112123a.get(0).m112278b());
                            map.put("irlfa=", "irlfa=1");
                            for (Map.Entry entry : map.entrySet()) {
                                String str = (String) entry.getKey();
                                String str2 = (String) entry.getValue();
                                CampaignEx campaignEx = this.f126636b;
                                campaignEx.setImpressionURL(campaignEx.getImpressionURL().replaceAll(str, str2));
                                CampaignEx campaignEx2 = this.f126636b;
                                campaignEx2.setOnlyImpressionURL(campaignEx2.getOnlyImpressionURL().replaceAll(str, str2));
                            }
                        }
                        C16489af.m112964a("BidReplaceCampignDao", "removeReplace count " + C16324b.m112119a(C16315c.m112030m().m111984c()).m112121a(this.f126636b.getRequestId()));
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            String impressionURL = this.f126636b.getImpressionURL();
            C16185a.m111528a(C16315c.m112030m().m111984c(), this.f126636b, this.f126641g, this.f126636b.getSpareOfferFlag() == 1 ? impressionURL + "&to=1&cbt=" + this.f126636b.getCbt() + "&tmorl=" + this.f126644j : impressionURL + "&to=0&cbt=" + this.f126636b.getCbt() + "&tmorl=" + this.f126644j, false, true, C16186a.f121943g);
            C17383b.m115502a(C16315c.m112030m().m111984c(), this.f126636b);
            new Thread(new Runnable() { // from class: com.mbridge.msdk.video.module.a.a.k.3
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C16332j.m112201a(C16329g.m112189a(C16315c.m112030m().m111984c())).m112205a(C17377k.this.f126636b.getId());
                    } catch (Throwable th) {
                        C16489af.m112968b("NotifyListener", th.getMessage(), th);
                    }
                }
            }).start();
            if (!this.f126635a || C16395b.f123115j == null || TextUtils.isEmpty(this.f126636b.getId())) {
                return;
            }
            C16395b.m112477a(this.f126641g, this.f126636b, "reward");
        } catch (Throwable th) {
            C16489af.m112968b("NotifyListener", th.getMessage(), th);
        }
    }

    /* JADX INFO: renamed from: g */
    protected final void m115494g() {
        CampaignEx campaignEx;
        List<String> pv_urls;
        try {
            if (!this.f126635a || this.f126647m || (campaignEx = this.f126636b) == null) {
                return;
            }
            this.f126647m = true;
            if ((campaignEx.isDynamicView() && this.f126638d && !this.f126636b.isCampaignIsFiltered()) || (pv_urls = this.f126636b.getPv_urls()) == null || pv_urls.size() <= 0) {
                return;
            }
            Iterator<String> it = pv_urls.iterator();
            while (it.hasNext()) {
                C16185a.m111527a(C16315c.m112030m().m111984c(), this.f126636b, this.f126641g, it.next(), false, true);
            }
        } catch (Throwable th) {
            C16489af.m112967b("NotifyListener", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: h */
    protected final void m115495h() {
        CampaignEx campaignEx = this.f126636b;
        if (campaignEx == null || TextUtils.isEmpty(campaignEx.getCampaignUnitId()) || this.f126636b.getNativeVideoTracking() == null || this.f126636b.getNativeVideoTracking().m112373o() == null) {
            return;
        }
        Context contextM111984c = C16315c.m112030m().m111984c();
        CampaignEx campaignEx2 = this.f126636b;
        C16185a.m111529a(contextM111984c, campaignEx2, campaignEx2.getCampaignUnitId(), this.f126636b.getNativeVideoTracking().m112373o(), false, false);
    }
}
