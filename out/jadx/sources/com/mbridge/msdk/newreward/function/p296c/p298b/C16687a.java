package com.mbridge.msdk.newreward.function.p296c.p298b;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.newreward.function.common.MBridgeGlobalCommon;
import com.mbridge.msdk.newreward.function.common.VolleyErrorUtils;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.p288a.p291c.C16671a;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.tracker.network.AbstractC17144ad;
import com.mbridge.msdk.tracker.network.AbstractC17179u;
import com.mbridge.msdk.tracker.network.C17143ac;
import com.mbridge.msdk.tracker.network.C17149e;
import com.mbridge.msdk.tracker.network.C17162r;
import com.mbridge.msdk.tracker.network.C17164t;
import com.mbridge.msdk.tracker.network.C17181w;
import com.mbridge.msdk.tracker.network.C17183y;
import com.mbridge.msdk.tracker.network.InterfaceC17184z;
import com.mbridge.msdk.tracker.network.toolbox.C17170f;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.b.a */
/* JADX INFO: loaded from: classes6.dex */
public class C16687a extends AbstractC17179u<JSONObject> implements C17181w.a {

    /* JADX INFO: renamed from: a */
    protected C16686b f124529a;

    /* JADX INFO: renamed from: b */
    protected Context f124530b;

    /* JADX INFO: renamed from: c */
    protected int f124531c;

    /* JADX INFO: renamed from: d */
    protected String f124532d;

    /* JADX INFO: renamed from: e */
    protected String f124533e;

    /* JADX INFO: renamed from: f */
    protected String f124534f;

    /* JADX INFO: renamed from: g */
    private Map<String, String> f124535g;

    /* JADX INFO: renamed from: h */
    private InterfaceC16689c f124536h;

    /* JADX INFO: renamed from: i */
    private InterfaceC17184z f124537i;

    /* JADX INFO: renamed from: j */
    private long f124538j;

    /* JADX INFO: renamed from: k */
    private long f124539k;

    /* JADX INFO: renamed from: l */
    private String f124540l;

    /* JADX INFO: renamed from: m */
    private String f124541m;

    /* JADX INFO: renamed from: n */
    private String f124542n;

    /* JADX INFO: renamed from: o */
    private String f124543o;

    /* JADX INFO: renamed from: p */
    private Map<String, String> f124544p;

    /* JADX INFO: renamed from: q */
    private long f124545q;

    /* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.c.b.a$a */
    private static final class a implements C16671a.a {

        /* JADX INFO: renamed from: a */
        private final C16687a f124546a;

        /* JADX INFO: renamed from: b */
        private final C16686b f124547b;

        public a(C16687a c16687a, C16686b c16686b) {
            this.f124546a = c16687a;
            this.f124547b = c16686b;
        }

        @Override // com.mbridge.msdk.newreward.p288a.p291c.C16671a.a
        /* JADX INFO: renamed from: a */
        public final void mo113633a(String str, long j3) {
            C16489af.m112964a("BaseCampaignRequest", "onTimeout taskID = " + str + ", timeout = " + j3);
            C16687a.m113920a(this.f124546a, this.f124547b, j3);
        }
    }

    public C16687a(int i3, String str, String str2, String str3, long j3, String str4, String str5) {
        super(0, str4, 0, str5);
        this.f124530b = C16315c.m112030m().m111984c();
        this.f124531c = i3;
        this.f124532d = str;
        this.f124533e = str2;
        this.f124534f = str3;
        this.f124540l = UUID.randomUUID().toString();
        this.f124538j = SystemClock.elapsedRealtime();
        this.f124543o = str4;
        this.f124529a = new C16686b(this.f124531c, this.f124532d, this.f124533e, this.f124534f);
        m114760a((C17181w.a) this);
        m114769d(true);
        m114766c(true);
        this.f124545q = j3 <= 0 ? 30000L : j3;
        C16671a.m113630a().m113632a(this.f124540l, this.f124545q, new a(this, this.f124529a));
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m113920a(C16687a c16687a, C16686b c16686b, long j3) {
        InterfaceC16689c interfaceC16689c;
        if (c16687a == null || c16686b == null || (interfaceC16689c = c16687a.f124536h) == null) {
            return;
        }
        try {
            interfaceC16689c.mo113595a(c16686b, c16687a, j3, new C16688b(10, "v3 is timeout"));
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("BaseCampaignRequest", "onTimeout Exception: ", e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m113921a(C16687a c16687a, C16686b c16686b, C16688b c16688b) {
        InterfaceC16689c interfaceC16689c;
        if (c16687a == null || c16686b == null || (interfaceC16689c = c16687a.f124536h) == null) {
            return;
        }
        try {
            interfaceC16689c.mo113596a(c16686b, c16687a, c16688b);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("BaseCampaignRequest", "handlerOnFailedEvent Exception: ", e3);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final C17181w<JSONObject> mo113922a(C17162r c17162r) {
        if (c17162r != null) {
            try {
                byte[] bArr = c17162r.f125640b;
                if (bArr != null && bArr.length != 0) {
                    return C17181w.m114807a(new JSONObject(new String(bArr, StandardCharsets.UTF_8)), C17170f.m114737a(c17162r));
                }
            } catch (JSONException e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("BaseCampaignRequest", "parseNetworkResponse JSONException: ", e3);
                }
                return C17181w.m114806a(new C17164t(e3));
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b("BaseCampaignRequest", "parseNetworkResponse Exception: ", e4);
                }
                return C17181w.m114806a(new C17143ac(e4));
            }
        }
        return C17181w.m114806a(new C17183y());
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final Map<String, String> mo113923a() {
        if (this.f124535g == null) {
            this.f124535g = new HashMap();
        }
        return this.f124535g;
    }

    /* JADX INFO: renamed from: a */
    public final void m113924a(InterfaceC16689c interfaceC16689c) {
        this.f124536h = interfaceC16689c;
    }

    @Override // com.mbridge.msdk.tracker.network.C17181w.a
    /* JADX INFO: renamed from: a */
    public final void mo113925a(AbstractC17144ad abstractC17144ad) {
        InterfaceC16689c interfaceC16689c;
        C16671a.m113630a().m113631a(this.f124540l);
        if (MBridgeConstans.DEBUG) {
            C16489af.m112967b("BaseCampaignRequest", "onErrorResponse: " + abstractC17144ad.getMessage());
        }
        C16686b c16686b = this.f124529a;
        if (c16686b == null || (interfaceC16689c = this.f124536h) == null) {
            return;
        }
        try {
            interfaceC16689c.mo113597b(c16686b, this, VolleyErrorUtils.parseVolleyError(abstractC17144ad));
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("BaseCampaignRequest", "onError Exception: ", e3);
            }
        }
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: a */
    protected final /* synthetic */ void mo113926a(JSONObject jSONObject) {
        InterfaceC16689c interfaceC16689c;
        JSONObject jSONObject2 = jSONObject;
        if (MBridgeConstans.DEBUG) {
            C16489af.m112964a("BaseCampaignRequest", "deliverResponse: " + jSONObject2);
        }
        C16671a.m113630a().m113631a(this.f124540l);
        int iOptInt = jSONObject2.optInt("status");
        if (iOptInt == 1) {
            JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("data");
            if (jSONObjectOptJSONObject != null) {
                CampaignUnit campaignUnit = AbstractC16378b.parseCampaignUnit(jSONObjectOptJSONObject, this.f124541m);
                this.f124529a.m113869a(jSONObjectOptJSONObject);
                this.f124529a.m113891f(jSONObjectOptJSONObject.optString("c"));
                this.f124529a.m113888e(jSONObjectOptJSONObject.optString(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B));
                this.f124529a.m113884d(jSONObjectOptJSONObject.optString("a"));
                this.f124529a.m113882d(jSONObjectOptJSONObject.optInt("template"));
                this.f124529a.m113866a(System.currentTimeMillis());
                this.f124529a.m113880c(this.f124541m);
                this.f124529a.m113894g(jSONObjectOptJSONObject.optString(C16393a.f123072T));
                this.f124529a.m113878c(1);
                this.f124529a.m113886e(0);
                this.f124529a.m113867a(campaignUnit.getRequestId());
                this.f124529a.m113864a(campaignUnit.getEcppv());
                this.f124529a.m113899i(this.f124543o);
                this.f124529a.m113865a(campaignUnit.getSecondRequestIndex());
                this.f124529a.m113872b(campaignUnit.getSecondShowIndex());
                MBridgeGlobalCommon.handlerCampaigns(this.f124542n, this.f124529a, campaignUnit.getAds(), new ArrayList());
                C16686b c16686b = this.f124529a;
                if (c16686b != null && (interfaceC16689c = this.f124536h) != null) {
                    try {
                        interfaceC16689c.mo113594a(c16686b, this);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C16489af.m112968b("BaseCampaignRequest", "handlerOnSuccessEvent Exception: ", e3);
                        }
                    }
                }
            } else {
                m113921a(this, this.f124529a, new C16688b(7, "data is null"));
            }
        } else {
            C16688b c16688b = new C16688b(9);
            c16688b.m113938a(jSONObject2.optString(NotificationCompat.CATEGORY_MESSAGE, ""));
            c16688b.m113936a(iOptInt);
            c16688b.m113942c(jSONObject2.toString());
            m113921a(this, this.f124529a, c16688b);
        }
        this.f124539k = SystemClock.elapsedRealtime();
    }

    /* JADX INFO: renamed from: a */
    public final void m113927a(String str) {
        this.f124541m = str;
    }

    /* JADX INFO: renamed from: a */
    public final void m113928a(String str, String str2) {
        if (this.f124535g == null) {
            this.f124535g = new HashMap();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Map<String, String> map = this.f124535g;
        if (str2 == null) {
            str2 = "";
        }
        map.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public final void m113929a(Map<String, String> map) {
        if (this.f124535g == null) {
            this.f124535g = new HashMap();
        }
        if (map == null || map.size() == 0) {
            return;
        }
        this.f124535g.putAll(map);
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: b */
    public final InterfaceC17184z mo113930b() {
        if (this.f124537i == null) {
            this.f124537i = new C17149e(10000, this.f124545q, 5);
        }
        return this.f124537i;
    }

    /* JADX INFO: renamed from: b */
    public final void m113931b(String str) {
        m114768c("local_id", str);
        m114768c("ad_type", String.valueOf(this.f124531c));
        this.f124542n = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m113932b(String str, String str2) {
        if (this.f124544p == null) {
            this.f124544p = new HashMap();
        }
        this.f124544p.put(str, str2);
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: c */
    public final Map<String, String> mo113933c() {
        if (this.f124544p == null) {
            this.f124544p = new HashMap();
        }
        this.f124544p.put("Charset", C16907C.UTF8_NAME);
        return this.f124544p;
    }

    @Override // com.mbridge.msdk.tracker.network.AbstractC17179u
    /* JADX INFO: renamed from: d */
    public final boolean mo113934d() {
        return true;
    }
}
