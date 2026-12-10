package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.text.TextUtils;
import com.json.C12918ad;
import com.json.C13293am;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.C16316d;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C16313c;
import com.mbridge.msdk.foundation.entity.C16388l;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16334l;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16508f;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import java.io.File;
import java.net.URLEncoder;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.h */
/* JADX INFO: loaded from: classes7.dex */
public class C16465h {

    /* JADX INFO: renamed from: a */
    public static final String f123432a = "h";

    /* JADX INFO: renamed from: b */
    private final Context f123433b;

    public C16465h(Context context) {
        this.f123433b = context.getApplicationContext();
    }

    public C16465h(Context context, int i3) {
        this.f123433b = context;
    }

    /* JADX INFO: renamed from: a */
    public final void m112804a() {
        try {
            if (C16466i.m112830a()) {
                String strM111997k = C16315c.m112030m().m111997k();
                C16180g c16180gM111490b = C16181h.m111482a().m111490b(strM111997k);
                if (c16180gM111490b == null) {
                    C16181h.m111482a();
                    c16180gM111490b = C16182i.m111503a();
                }
                String strM113135c = C16508f.m113135c();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(C14170v8.h.f104159W, "2000053");
                jSONObject.put("Appid", strM111997k);
                jSONObject.put("uptips2", c16180gM111490b.m111324au());
                jSONObject.put("info_status", C16313c.m112025j().m112021h());
                jSONObject.put("iseu", c16180gM111490b.m111273M());
                if (!TextUtils.isEmpty(strM113135c)) {
                    jSONObject.put(C12918ad.f95392D0, strM113135c);
                }
                jSONObject.put("GDPR_area", c16180gM111490b.m111299aH());
                jSONObject.put("GDPR_consent", C16313c.m112025j().m112020g());
                C16457d.m112733a().m112748a(jSONObject);
                C16466i.m112831b();
            }
        } catch (Throwable th) {
            C16489af.m112967b(f123432a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112805a(int i3, int i4, String str, String str2, String str3) {
        Context context = this.f123433b;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, "2000058");
            jSONObject.put("appid", C16315c.m112030m().m111997k());
            jSONObject.put("dl_type", String.valueOf(i3));
            jSONObject.put("dl_link_type", String.valueOf(i4));
            jSONObject.put("rid", str);
            jSONObject.put("rid_n", str2);
            jSONObject.put(BidResponsedEx.KEY_CID, str3);
            jSONObject.put("tgt_v", C16485ab.m112931u(context));
            jSONObject.put("app_v_n", C16485ab.m112923q(context));
            jSONObject.put("app_v_c", C16485ab.m112925r(context));
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b("ReportControllerDiff", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112806a(C16388l c16388l) {
    }

    /* JADX INFO: renamed from: a */
    public final void m112807a(final C16388l c16388l, final Boolean bool) {
        if (c16388l != null) {
            if (c16388l.m112396b().equals(C13293am.f99294a)) {
                C16457d.m112733a().m112755c(c16388l.m112393a());
                C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.h.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            if (C16465h.this.f123433b != null && c16388l != null) {
                                C16334l.m112212a(C16329g.m112189a(C16465h.this.f123433b)).m112215a(c16388l.m112398d());
                                if (!bool.booleanValue() || C16334l.m112212a(C16329g.m112189a(C16465h.this.f123433b)).m112218b() <= 20) {
                                    return;
                                }
                                C16316d.m112031a().m112040b();
                            }
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112968b(C16465h.f123432a, "reportNetError", e3);
                            }
                        }
                    }
                });
            } else if (c16388l.m112396b().equals(C13293am.f99295b)) {
                C16457d.m112733a().m112755c(c16388l.m112393a());
                C16416a.m112556e().execute(new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.h.2
                    @Override // java.lang.Runnable
                    public final void run() {
                        if (C16465h.this.f123433b == null || c16388l == null) {
                            return;
                        }
                        try {
                            C16334l.m112212a(C16329g.m112189a(C16465h.this.f123433b)).m112217a(c16388l.m112393a(), c16388l.m112398d(), c16388l.m112397c());
                            if (!bool.booleanValue() || C16334l.m112212a(C16329g.m112189a(C16465h.this.f123433b)).m112214a() <= 0) {
                                return;
                            }
                            C16316d.m112031a().m112040b();
                        } catch (Exception e3) {
                            if (MBridgeConstans.DEBUG) {
                                C16489af.m112968b(C16465h.f123432a, "reportNetError", e3);
                            }
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112808a(String str, File file) {
        C16457d.m112733a().m112755c(str);
        if (file != null) {
            try {
                file.delete();
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112968b(f123432a, "reportException", e3);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112809a(String str, String str2, String str3, String str4, String str5) {
        try {
            int iM112914m = C16485ab.m112914m(this.f123433b);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(C14170v8.h.f104159W, URLEncoder.encode("2000071", C13832nb.f102272N));
            jSONObject.put("rid", URLEncoder.encode(str, C13832nb.f102272N));
            jSONObject.put("rid_n", URLEncoder.encode(str2, C13832nb.f102272N));
            jSONObject.put(BidResponsedEx.KEY_CID, URLEncoder.encode(str3, C13832nb.f102272N));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str4, C13832nb.f102272N));
            jSONObject.put("reason", URLEncoder.encode(str5, C13832nb.f102272N));
            jSONObject.put("network_type", URLEncoder.encode(String.valueOf(iM112914m), C13832nb.f102272N));
            jSONObject.put("result", URLEncoder.encode("0", C13832nb.f102272N));
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Exception e3) {
            C16489af.m112967b(f123432a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112810a(String str, String str2, String str3, String str4, String str5, boolean z2) {
        try {
            JSONObject jSONObject = new JSONObject();
            if (z2) {
                jSONObject.put(CampaignEx.JSON_KEY_HB, 1);
            }
            jSONObject.put(C14170v8.h.f104159W, URLEncoder.encode("2000065", C13832nb.f102272N));
            jSONObject.put("rid", URLEncoder.encode(str, C13832nb.f102272N));
            jSONObject.put("rid_n", URLEncoder.encode(str2, C13832nb.f102272N));
            jSONObject.put(BidResponsedEx.KEY_CID, URLEncoder.encode(str3, C13832nb.f102272N));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str4, C13832nb.f102272N));
            jSONObject.put(CampaignEx.JSON_KEY_CLICK_URL, URLEncoder.encode(str5, C13832nb.f102272N));
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Exception e3) {
            C16489af.m112967b(f123432a, e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m112811b(String str, String str2, String str3, String str4, String str5, boolean z2) {
        try {
            if (TextUtils.isEmpty(str5)) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            if (z2) {
                jSONObject.put(CampaignEx.JSON_KEY_HB, 1);
            }
            jSONObject.put(C14170v8.h.f104159W, URLEncoder.encode("2000066", C13832nb.f102272N));
            jSONObject.put("rid", URLEncoder.encode(str, C13832nb.f102272N));
            jSONObject.put("rid_n", URLEncoder.encode(str2, C13832nb.f102272N));
            jSONObject.put(BidResponsedEx.KEY_CID, URLEncoder.encode(str3, C13832nb.f102272N));
            jSONObject.put(MBridgeConstans.PROPERTIES_UNIT_ID, URLEncoder.encode(str4, C13832nb.f102272N));
            jSONObject.put("err_method", str5);
            C16457d.m112733a().m112748a(jSONObject);
        } catch (Exception e3) {
            C16489af.m112967b(f123432a, e3.getMessage());
        }
    }
}
