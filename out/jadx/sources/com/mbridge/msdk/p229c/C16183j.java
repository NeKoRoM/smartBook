package com.mbridge.msdk.p229c;

import android.content.Context;
import android.text.TextUtils;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.AbstractC16378b;
import com.mbridge.msdk.foundation.p246a.p247a.C16303a;
import com.mbridge.msdk.foundation.same.net.p262b.AbstractC16422a;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d;
import com.mbridge.msdk.foundation.same.net.p266f.C16434c;
import com.mbridge.msdk.foundation.same.net.p266f.C16436e;
import com.mbridge.msdk.foundation.same.report.C16465h;
import com.mbridge.msdk.foundation.same.report.p270d.C16456c;
import com.mbridge.msdk.foundation.same.report.p270d.C16457d;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16524v;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.p226a.C16160b;
import com.mbridge.msdk.p229c.p230a.C16171c;
import com.mbridge.msdk.p229c.p231b.C16174a;
import com.mbridge.msdk.p229c.p231b.C16175b;
import com.mbridge.msdk.playercommon.exoplayer2.source.chunk.ChunkedTrackBlacklistUtil;
import com.unity3d.services.core.network.model.HttpRequest;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.c.j */
/* JADX INFO: loaded from: classes8.dex */
public class C16183j {

    /* JADX INFO: renamed from: a */
    private static final String f121891a = "j";

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public void m111505a(int i3, int i4, String str) {
        String strM111511b;
        try {
            C16456c c16456c = new C16456c();
            C16458e c16458e = new C16458e();
            c16458e.m112758a(C14170v8.h.f104159W, "2000112");
            c16458e.m112758a("st_net", Integer.valueOf(C16431d.m112589f().f123286s));
            c16458e.m112758a("result", Integer.valueOf(i3));
            c16458e.m112758a("type", Integer.valueOf(i4));
            if (i4 == 0) {
                strM111511b = m111511b();
            } else {
                strM111511b = C16431d.m112589f().f123285r ? C16431d.m112589f().f123243H : C16431d.m112589f().f123242G;
            }
            c16458e.m112758a("url", strM111511b);
            c16458e.m112758a("reason", str);
            c16456c.m112686a("2000112", c16458e);
            C16457d.m112733a().m112743a("2000112", c16456c);
        } catch (Throwable th) {
            C16489af.m112967b(f121891a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    private void m111506a(Context context, String str, String str2, String str3, AbstractC16435d abstractC16435d) {
        if (context == null) {
            return;
        }
        C16436e c16436e = new C16436e();
        c16436e.m112603a("app_id", str);
        c16436e.m112603a("sign", SameMD5.getMD5(str + str2));
        try {
            String strM111328ay = C16181h.m111482a().m111485a(str).m111328ay();
            if (TextUtils.isEmpty(strM111328ay)) {
                strM111328ay = "";
            }
            c16436e.m112603a("vtag", strM111328ay);
        } catch (Throwable th) {
            C16489af.m112967b(f121891a, th.getMessage());
        }
        if (C16431d.m112589f().f123284q) {
            c16436e.m112603a("st_net", C16431d.m112589f().f123286s + "");
        }
        c16436e.m112603a("only_p_info", str3);
        C16171c c16171c = new C16171c(context);
        String str4 = C16431d.m112589f().f123242G;
        try {
            if (C16431d.m112589f().f123285r && C16431d.m112589f().f123284q && C16431d.m112589f().f123289v < C16431d.m112589f().f123290w.size()) {
                String str5 = C16431d.m112589f().f123290w.get(C16431d.m112589f().f123289v);
                if (!TextUtils.isEmpty(str5) && (str5.startsWith("http") || str5.startsWith(HttpRequest.DEFAULT_SCHEME))) {
                    str4 = str5 + "/setting";
                }
            }
        } catch (Throwable th2) {
            C16489af.m112967b(f121891a, th2.getMessage());
        }
        c16171c.get(1, str4, c16436e, abstractC16435d, "setting", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111507a(C16183j c16183j) {
        try {
            new C16465h(C16315c.m112030m().m111984c()).m112804a();
        } catch (Throwable th) {
            C16489af.m112967b(f121891a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m111509a(C16183j c16183j, Context context, String str) {
        C16180g c16180gM111490b;
        C16181h c16181hM111482a = C16181h.m111482a();
        if (c16181hM111482a != null && (c16180gM111490b = c16181hM111482a.m111490b(str)) != null) {
            MBridgeConstans.OMID_JS_SERVICE_URL = c16180gM111490b.m111284X();
            MBridgeConstans.OMID_JS_H5_URL = c16180gM111490b.m111283W();
        }
        C16160b.m111220a(context);
        C16160b.m111223b(context);
    }

    /* JADX INFO: renamed from: b */
    private String m111511b() {
        String str = C16431d.m112589f().f123285r ? C16431d.m112589f().f123243H : C16431d.m112589f().f123242G;
        try {
            if (!C16431d.m112589f().f123285r || !C16431d.m112589f().f123284q || C16431d.m112589f().f123289v >= C16431d.m112589f().f123290w.size()) {
                return str;
            }
            String str2 = C16431d.m112589f().f123290w.get(C16431d.m112589f().f123289v);
            if (TextUtils.isEmpty(str2)) {
                return str;
            }
            if (!str2.startsWith("http") && !str2.startsWith(HttpRequest.DEFAULT_SCHEME)) {
                return str;
            }
            return str2 + "/setting";
        } catch (Throwable th) {
            C16489af.m112967b(f121891a, th.getMessage());
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public void m111512c(final Context context, final String str, final String str2) {
        if (C16431d.m112589f().m112594a()) {
            m111515b(context, str, str2);
            return;
        }
        try {
            if (C16431d.m112589f().f123284q) {
                return;
            }
            C16431d.m112589f().f123284q = true;
            if (System.currentTimeMillis() >= C16303a.m111877a().m111883b("mkey_spare_host_ts").longValue() + 86400000) {
                String strM111880a = C16303a.m111877a().m111880a("mkey_spare_host");
                if (!TextUtils.isEmpty(strM111880a)) {
                    for (String str3 : strM111880a.split("\n")) {
                        if (!TextUtils.isEmpty(str3.trim()) && !C16431d.m112589f().f123287t.contains(str3.trim())) {
                            C16431d.m112589f().f123287t.add(str3.trim());
                            C16431d.m112589f().f123290w.add(str3.trim());
                        }
                    }
                    m111512c(context, str, str2);
                    return;
                }
            }
            new C16434c(context.getApplicationContext()).get(0, C16431d.m112589f().f123269b, new C16436e(), new AbstractC16422a() { // from class: com.mbridge.msdk.c.j.3
                @Override // com.mbridge.msdk.foundation.same.net.p262b.AbstractC16422a
                /* JADX INFO: renamed from: a */
                public final void mo111227a(String str4) {
                    C16431d.m112589f().f123284q = false;
                    C16489af.m112964a(C16183j.f121891a, "fetch CNDSettingHost failed, errorCode = " + str4);
                }

                @Override // com.mbridge.msdk.foundation.same.net.p262b.AbstractC16422a
                /* JADX INFO: renamed from: b */
                public final void mo111228b(String str4) {
                    C16489af.m112964a(C16183j.f121891a, "fetch CNDSettingHost success, content = " + str4);
                    if (TextUtils.isEmpty(str4)) {
                        return;
                    }
                    C16303a.m111877a().m111881a("mkey_spare_host_ts", System.currentTimeMillis());
                    C16303a.m111877a().m111882a("mkey_spare_host", str4);
                    for (String str5 : str4.split("\n")) {
                        if (!TextUtils.isEmpty(str5.trim()) && !C16431d.m112589f().f123287t.contains(str5.trim())) {
                            C16431d.m112589f().f123287t.add(str5.trim());
                            C16431d.m112589f().f123290w.add(str5.trim());
                        }
                    }
                    C16183j.this.m111512c(context, str, str2);
                }
            }, "setting", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
        } catch (Throwable th) {
            C16431d.m112589f().f123284q = false;
            C16489af.m112967b(f121891a, th.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m111513a(Context context, String str, String str2) {
        m111506a(context, str, str2, "1", new AbstractC16435d() { // from class: com.mbridge.msdk.c.j.1
            @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
            /* JADX INFO: renamed from: a */
            public final void mo111516a(String str3) {
            }

            @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
            /* JADX INFO: renamed from: a */
            public final void mo111517a(JSONObject jSONObject) {
                if (jSONObject == null || !jSONObject.has(AbstractC16378b.JSON_KEY_C_I)) {
                    return;
                }
                try {
                    C16524v.m113174a().m113175a(jSONObject.getString(AbstractC16378b.JSON_KEY_C_I));
                } catch (Exception e3) {
                    C16489af.m112967b(C16183j.f121891a, e3.getMessage());
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public final void m111514a(Context context, final String str, String str2, final String str3) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            str = C16315c.m112030m().m111997k();
            str2 = C16315c.m112030m().m111980b();
        }
        if (C16181h.m111482a().m111497e(str3, str) && C16181h.m111482a().m111489a(str, 2, str3)) {
            C16436e c16436e = new C16436e();
            String str4 = C14170v8.i.f104246d + str3 + C14170v8.i.f104248e;
            c16436e.m112603a("unit_ids", str4);
            c16436e.m112603a("app_id", str);
            c16436e.m112603a("sign", SameMD5.getMD5(str + str2));
            try {
                String strM111460t = C16181h.m111482a().m111492c(str, str4).m111460t();
                if (TextUtils.isEmpty(strM111460t)) {
                    strM111460t = "";
                }
                c16436e.m112603a("vtag", strM111460t);
            } catch (Throwable th) {
                C16489af.m112967b(f121891a, th.getMessage());
            }
            AbstractC16435d abstractC16435d = new AbstractC16435d() { // from class: com.mbridge.msdk.c.j.4
                @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
                /* JADX INFO: renamed from: a */
                public final void mo111516a(String str5) {
                    C16183j.this.m111505a(2, 1, "");
                }

                @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
                /* JADX INFO: renamed from: a */
                public final void mo111517a(JSONObject jSONObject) {
                    try {
                        if (C16494ak.m113040a(jSONObject)) {
                            String strOptString = jSONObject.optString("vtag", "");
                            String strOptString2 = jSONObject.optString("rid", "");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("unitSetting");
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(0);
                                if (jSONObject.optInt("vtag_status", 0) == 1) {
                                    C16181h.m111482a();
                                    String strM111880a = C16303a.m111877a().m111880a(str + "_" + str3);
                                    if (!TextUtils.isEmpty(strM111880a)) {
                                        try {
                                            jSONObjectOptJSONObject = C16181h.m111482a().m111487a(new JSONObject(strM111880a), jSONObjectOptJSONObject);
                                        } catch (Exception e3) {
                                            e3.printStackTrace();
                                        }
                                    }
                                }
                                jSONObjectOptJSONObject.put("current_time", System.currentTimeMillis());
                                jSONObjectOptJSONObject.put("vtag", strOptString);
                                jSONObjectOptJSONObject.put("rid", strOptString2);
                                C16181h.m111482a().m111488a(str, str3, jSONObjectOptJSONObject.toString());
                            }
                        } else {
                            C16181h.m111482a().m111502h(str, str3);
                        }
                        C16183j.this.m111505a(1, 1, "");
                    } catch (Exception e4) {
                        C16489af.m112967b(C16183j.f121891a, e4.getMessage());
                    }
                }
            };
            abstractC16435d.setUnitId(str3);
            new C16171c(context).get(1, C16431d.m112589f().f123242G, c16436e, abstractC16435d, "setting", ChunkedTrackBlacklistUtil.DEFAULT_TRACK_BLACKLIST_MS);
            m111505a(3, 1, "");
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m111515b(final Context context, final String str, final String str2) {
        if (context == null) {
            return;
        }
        m111506a(context, str, str2, "0", new AbstractC16435d() { // from class: com.mbridge.msdk.c.j.2
            @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
            /* JADX INFO: renamed from: a */
            public final void mo111516a(String str3) {
                try {
                    C16183j.this.m111505a(2, 0, str3);
                } catch (Throwable th) {
                    C16489af.m112967b(C16183j.f121891a, th.getMessage());
                }
                if (C16431d.m112589f().f123285r) {
                    C16431d.m112589f().f123289v++;
                } else {
                    C16431d.m112589f().f123288u++;
                }
                C16183j.this.m111512c(context, str, str2);
                C16183j.m111507a(C16183j.this);
                C16489af.m112967b(C16183j.f121891a, "get app setting error" + str3);
            }

            @Override // com.mbridge.msdk.foundation.same.net.p266f.AbstractC16435d
            /* JADX INFO: renamed from: a */
            public final void mo111517a(JSONObject jSONObject) {
                try {
                    C16183j.this.m111505a(1, 0, "");
                } catch (Throwable th) {
                    C16489af.m112967b(C16183j.f121891a, th.getMessage());
                }
                try {
                    if (C16494ak.m113040a(jSONObject)) {
                        if (jSONObject.optInt("vtag_status", 0) == 1) {
                            String strM111500g = C16181h.m111482a().m111500g(str);
                            if (!TextUtils.isEmpty(strM111500g)) {
                                try {
                                    jSONObject = C16181h.m111482a().m111487a(new JSONObject(strM111500g), jSONObject);
                                } catch (Exception e3) {
                                    C16489af.m112967b(C16183j.f121891a, e3.getMessage());
                                }
                            }
                        }
                        jSONObject.put("current_time", System.currentTimeMillis());
                        if (C16431d.m112589f().f123285r) {
                            if (TextUtils.isEmpty(jSONObject.optString("hst_st_t"))) {
                                jSONObject.put("hst_st_t", C16431d.m112589f().f123279l);
                            }
                        } else if (TextUtils.isEmpty(jSONObject.optString("hst_st"))) {
                            jSONObject.put("hst_st", C16431d.m112589f().f123275h);
                        }
                        C16181h.m111482a().m111501g(str, jSONObject.toString());
                        C16431d.m112589f().m112598e();
                        try {
                            if (!TextUtils.isEmpty(jSONObject.optString("mraid_js"))) {
                                C16174a.m111405a().m111409a(context, jSONObject.optString("mraid_js"));
                            }
                        } catch (Exception e4) {
                            C16489af.m112967b(C16183j.f121891a, e4.getMessage());
                        }
                        if (!TextUtils.isEmpty(jSONObject.optString("web_env_url"))) {
                            C16175b.m111411a().m111417a(context, jSONObject.optString("web_env_url"));
                        }
                        C16183j.m111509a(C16183j.this, context, str);
                    } else {
                        C16181h.m111482a().m111498f(str);
                    }
                    C16183j.m111507a(C16183j.this);
                } catch (Exception e5) {
                    C16489af.m112967b(C16183j.f121891a, e5.getMessage());
                }
            }
        });
        m111505a(3, 0, "");
    }
}
