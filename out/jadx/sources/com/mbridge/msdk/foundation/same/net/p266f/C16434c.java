package com.mbridge.msdk.foundation.same.net.p266f;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.AbstractC16312b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p252db.p253a.C16323b;
import com.mbridge.msdk.foundation.same.C16393a;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.net.C16418Aa;
import com.mbridge.msdk.foundation.same.net.C16419a;
import com.mbridge.msdk.foundation.same.net.C16425d;
import com.mbridge.msdk.foundation.same.net.C16427e;
import com.mbridge.msdk.foundation.same.net.InterfaceC16421b;
import com.mbridge.msdk.foundation.same.net.p265e.C16430c;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.report.C16445b;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.out.CustomInfoManager;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.p229c.C16168a;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16184k;
import com.mbridge.msdk.p244e.C16299b;
import com.mbridge.msdk.tracker.network.AbstractC17153i;
import com.mbridge.msdk.tracker.network.C17154j;
import com.mbridge.msdk.tracker.network.C17156l;
import com.mbridge.msdk.tracker.network.C17157m;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.f.c */
/* JADX INFO: loaded from: classes5.dex */
public class C16434c {
    private static final String TAG = "c";
    protected Context mContext;

    public C16434c(Context context) {
        if (context == null) {
            this.mContext = C16315c.m112030m().m111984c();
        } else {
            this.mContext = context.getApplicationContext();
        }
    }

    private String asUrlParams(Map<String, String> map) {
        if (map != null && map.size() != 0) {
            StringBuilder sb = new StringBuilder();
            try {
                for (String str : map.keySet()) {
                    if (!TextUtils.isEmpty(str)) {
                        String str2 = map.get(str);
                        if (TextUtils.isEmpty(str2)) {
                            str2 = "";
                        }
                        sb.append(C14170v8.i.f104244c);
                        sb.append(str);
                        sb.append(C14170v8.i.f104242b);
                        sb.append(str2);
                    }
                }
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    C16489af.m112967b(TAG, e3.getMessage());
                }
                sb = null;
            }
            if (sb != null && sb.length() > 0) {
                return sb.toString();
            }
        }
        return null;
    }

    private static AbstractC17153i<?> createRequest(int i3, int i4, String str, InterfaceC16421b interfaceC16421b, String str2, long j3) {
        if (i3 == 0) {
            return new C17156l(i4, str, str2, j3, new C16440i(interfaceC16421b));
        }
        if (i3 != 1) {
            return null;
        }
        return new C17154j(i4, str, str2, j3, new C16440i(interfaceC16421b));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:102:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x005e  */
    /* JADX WARN: Code duplicated, block: B:22:0x0070  */
    /* JADX WARN: Code duplicated, block: B:27:0x0089 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:37:0x00b0 A[Catch: Exception -> 0x00dc, TRY_ENTER, TryCatch #1 {Exception -> 0x00dc, blocks: (B:37:0x00b0, B:39:0x00b6, B:43:0x00c1, B:52:0x00e6, B:55:0x0103), top: B:95:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:39:0x00b6 A[Catch: Exception -> 0x00dc, TryCatch #1 {Exception -> 0x00dc, blocks: (B:37:0x00b0, B:39:0x00b6, B:43:0x00c1, B:52:0x00e6, B:55:0x0103), top: B:95:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:47:0x00de A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:54:0x0101 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:55:0x0103 A[Catch: Exception -> 0x00dc, TRY_LEAVE, TryCatch #1 {Exception -> 0x00dc, blocks: (B:37:0x00b0, B:39:0x00b6, B:43:0x00c1, B:52:0x00e6, B:55:0x0103), top: B:95:0x00ae }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0123  */
    /* JADX WARN: Code duplicated, block: B:60:0x012f  */
    /* JADX WARN: Code duplicated, block: B:68:0x0168  */
    /* JADX WARN: Code duplicated, block: B:70:0x0174 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0176  */
    /* JADX WARN: Code duplicated, block: B:72:0x018f  */
    /* JADX WARN: Code duplicated, block: B:75:0x019a  */
    /* JADX WARN: Code duplicated, block: B:80:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:81:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:85:0x01d3  */
    /* JADX WARN: Code duplicated, block: B:89:0x01ec  */
    /* JADX WARN: Instruction removed from duplicated block: B:71:0x0176, please report this as an issue */
    private void post(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, boolean z2, boolean z3, String str2, long j3) {
        C16436e c16436e2;
        C16436e c16436e3;
        String str3;
        JSONArray jSONArrayM112117b;
        String str4;
        C16180g c16180gM111490b;
        C16168a c16168aM111373q;
        AbstractC17153i<?> abstractC17153iCreateRequest;
        String str5;
        C16180g c16180gM111490b2;
        int iM111293aB;
        String strM111375r;
        String str6;
        int iM111277Q;
        if (c16436e == null) {
            try {
                c16436e2 = new C16436e();
            } catch (Exception e3) {
                e = e3;
                c16436e2 = c16436e;
                C16489af.m112964a(TAG, e.getMessage());
                c16436e3 = c16436e2;
                C16489af.m112969c(TAG, "post url = " + str);
                if (str.contains(C16431d.m112589f().f123270c)) {
                    c16180gM111490b2 = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                    if (c16180gM111490b2 != null) {
                        iM111277Q = c16180gM111490b2.m111277Q();
                        try {
                            str6 = c16436e3.m112601a().get("data");
                            if (!z3) {
                                try {
                                    if (!C16445b.m112633a(c16180gM111490b2, str6)) {
                                        return;
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    e.printStackTrace();
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                            str6 = "";
                        }
                        strM111375r = c16180gM111490b2.m111375r();
                        iM111293aB = c16180gM111490b2.m111293aB();
                        c16436e3.m112603a("a_stid", c16180gM111490b2.m111340d());
                    } else {
                        iM111293aB = 0;
                        strM111375r = "UNKNOWN";
                        str6 = "";
                        iM111277Q = 1;
                    }
                    c16436e3.m112603a("country_code", strM111375r);
                    try {
                        if (iM111277Q == 2) {
                            if (!TextUtils.isEmpty(str6)) {
                                return;
                            }
                            if (C16445b.m112633a(c16180gM111490b2, str6)) {
                                if (iM111293aB != 1) {
                                }
                                C16427e.m112570a().m112573a(C16431d.m112589f().f123276i, C16431d.m112589f().f123280m, c16436e3.toString(), false, interfaceC16421b);
                                return;
                            } else if (z3) {
                                if (iM111293aB != 1) {
                                    return;
                                }
                                C16427e.m112570a().m112573a(C16431d.m112589f().f123276i, C16431d.m112589f().f123280m, c16436e3.toString(), false, interfaceC16421b);
                                return;
                            }
                        } else if (iM111277Q == 1) {
                            C16427e.m112570a().m112573a(C16431d.m112589f().f123276i, C16431d.m112589f().f123280m, c16436e3.toString(), false, interfaceC16421b);
                            return;
                        }
                    } catch (Exception e6) {
                        e6.printStackTrace();
                    }
                } else {
                    if (str.contains(C16431d.m112589f().f123274g)) {
                        if (str.contains(C16431d.m112589f().f123250O)) {
                            if (c16436e3 != null) {
                                str3 = str + "?" + c16436e3.toString();
                            } else {
                                str3 = str;
                            }
                            jSONArrayM112117b = C16323b.m112112a().m112117b();
                            if (jSONArrayM112117b != null) {
                                String string = jSONArrayM112117b.toString();
                                c16436e3 = new C16436e();
                                c16436e3.m112603a(C16436e.f123303h, string);
                            }
                            str4 = str3;
                        }
                        abstractC17153iCreateRequest = createRequest(i3, 1, str4, interfaceC16421b, str2, j3);
                        if (abstractC17153iCreateRequest != null) {
                            if (c16436e3 != null) {
                                str5 = c16436e3.m112601a().get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                                if (TextUtils.isEmpty(str5)) {
                                    str5 = "";
                                }
                                abstractC17153iCreateRequest.m114768c("local_id", str5);
                                String str7 = c16436e3.m112601a().get("ad_type");
                                abstractC17153iCreateRequest.m114768c("ad_type", TextUtils.isEmpty(str7) ? "" : str7);
                                abstractC17153iCreateRequest.m114675a(c16436e3.m112601a());
                            }
                            abstractC17153iCreateRequest.m114676a(canTrack());
                            abstractC17153iCreateRequest.m114674a("Content-Type", "application/x-www-form-urlencoded");
                            C17157m.m114680a().m114681b().m114801a(abstractC17153iCreateRequest);
                        }
                    }
                    c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                    if (c16180gM111490b != null) {
                        C16427e.m112570a().m112573a(C16431d.m112589f().f123278k, C16431d.m112589f().f123282o, c16436e3.toString(), false, interfaceC16421b);
                        return;
                    }
                }
                str4 = str;
                abstractC17153iCreateRequest = createRequest(i3, 1, str4, interfaceC16421b, str2, j3);
                if (abstractC17153iCreateRequest != null) {
                    if (c16436e3 != null) {
                        str5 = c16436e3.m112601a().get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                        if (TextUtils.isEmpty(str5)) {
                            str5 = "";
                        }
                        abstractC17153iCreateRequest.m114768c("local_id", str5);
                        String str8 = c16436e3.m112601a().get("ad_type");
                        abstractC17153iCreateRequest.m114768c("ad_type", TextUtils.isEmpty(str8) ? "" : str8);
                        abstractC17153iCreateRequest.m114675a(c16436e3.m112601a());
                    }
                    abstractC17153iCreateRequest.m114676a(canTrack());
                    abstractC17153iCreateRequest.m114674a("Content-Type", "application/x-www-form-urlencoded");
                    C17157m.m114680a().m114681b().m114801a(abstractC17153iCreateRequest);
                }
            }
        } else {
            c16436e2 = c16436e;
        }
        try {
            addExtraParams(str, c16436e2);
            C16437f.m112613f(c16436e2);
            C16425d c16425dM112583a = C16430c.m112581a().m112583a(c16436e2);
            if (c16425dM112583a != null && interfaceC16421b != null) {
                interfaceC16421b.onSuccess(c16425dM112583a);
                return;
            }
        } catch (Exception e7) {
            e = e7;
            C16489af.m112964a(TAG, e.getMessage());
        }
        c16436e3 = c16436e2;
        C16489af.m112969c(TAG, "post url = " + str);
        if (str.contains(C16431d.m112589f().f123270c)) {
            c16180gM111490b2 = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b2 != null) {
                iM111277Q = c16180gM111490b2.m111277Q();
                str6 = c16436e3.m112601a().get("data");
                if (!z3) {
                    if (!C16445b.m112633a(c16180gM111490b2, str6)) {
                        return;
                    }
                }
                strM111375r = c16180gM111490b2.m111375r();
                iM111293aB = c16180gM111490b2.m111293aB();
                c16436e3.m112603a("a_stid", c16180gM111490b2.m111340d());
            } else {
                iM111293aB = 0;
                strM111375r = "UNKNOWN";
                str6 = "";
                iM111277Q = 1;
            }
            c16436e3.m112603a("country_code", strM111375r);
            if (iM111277Q == 2) {
                if (!TextUtils.isEmpty(str6)) {
                    return;
                }
                if (C16445b.m112633a(c16180gM111490b2, str6)) {
                    if (iM111293aB != 1 || iM111293aB == 3) {
                        C16427e.m112570a().m112573a(C16431d.m112589f().f123276i, C16431d.m112589f().f123280m, c16436e3.toString(), false, interfaceC16421b);
                        return;
                    }
                } else if (z3) {
                    if (iM111293aB != 1 && iM111293aB != 3) {
                        return;
                    }
                    C16427e.m112570a().m112573a(C16431d.m112589f().f123276i, C16431d.m112589f().f123280m, c16436e3.toString(), false, interfaceC16421b);
                    return;
                }
            } else if (iM111277Q == 1) {
                C16427e.m112570a().m112573a(C16431d.m112589f().f123276i, C16431d.m112589f().f123280m, c16436e3.toString(), false, interfaceC16421b);
                return;
            }
        } else {
            if (str.contains(C16431d.m112589f().f123274g)) {
                if (str.contains(C16431d.m112589f().f123250O)) {
                    if (c16436e3 != null) {
                        str3 = str + "?" + c16436e3.toString();
                    } else {
                        str3 = str;
                    }
                    jSONArrayM112117b = C16323b.m112112a().m112117b();
                    if (jSONArrayM112117b != null) {
                        String string2 = jSONArrayM112117b.toString();
                        c16436e3 = new C16436e();
                        c16436e3.m112603a(C16436e.f123303h, string2);
                    }
                    str4 = str3;
                }
                abstractC17153iCreateRequest = createRequest(i3, 1, str4, interfaceC16421b, str2, j3);
                if (abstractC17153iCreateRequest != null) {
                    if (c16436e3 != null && c16436e3.m112601a() != null) {
                        str5 = c16436e3.m112601a().get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                        if (TextUtils.isEmpty(str5)) {
                            str5 = "";
                        }
                        abstractC17153iCreateRequest.m114768c("local_id", str5);
                        String str9 = c16436e3.m112601a().get("ad_type");
                        abstractC17153iCreateRequest.m114768c("ad_type", TextUtils.isEmpty(str9) ? "" : str9);
                        abstractC17153iCreateRequest.m114675a(c16436e3.m112601a());
                    }
                    abstractC17153iCreateRequest.m114676a(canTrack());
                    abstractC17153iCreateRequest.m114674a("Content-Type", "application/x-www-form-urlencoded");
                    C17157m.m114680a().m114681b().m114801a(abstractC17153iCreateRequest);
                }
            }
            c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b != null && (c16168aM111373q = c16180gM111490b.m111373q()) != null && c16168aM111373q.m111256h() == 1) {
                C16427e.m112570a().m112573a(C16431d.m112589f().f123278k, C16431d.m112589f().f123282o, c16436e3.toString(), false, interfaceC16421b);
                return;
            }
        }
        str4 = str;
        abstractC17153iCreateRequest = createRequest(i3, 1, str4, interfaceC16421b, str2, j3);
        if (abstractC17153iCreateRequest != null) {
            if (c16436e3 != null) {
                str5 = c16436e3.m112601a().get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                if (TextUtils.isEmpty(str5)) {
                    str5 = "";
                }
                abstractC17153iCreateRequest.m114768c("local_id", str5);
                String str10 = c16436e3.m112601a().get("ad_type");
                abstractC17153iCreateRequest.m114768c("ad_type", TextUtils.isEmpty(str10) ? "" : str10);
                abstractC17153iCreateRequest.m114675a(c16436e3.m112601a());
            }
            abstractC17153iCreateRequest.m114676a(canTrack());
            abstractC17153iCreateRequest.m114674a("Content-Type", "application/x-www-form-urlencoded");
            C17157m.m114680a().m114681b().m114801a(abstractC17153iCreateRequest);
        }
    }

    public void addExtraParams(String str, C16436e c16436e) {
        if (c16436e == null) {
            C16489af.m112967b(TAG, "addExtraParams error, params is null,frame work error");
            return;
        }
        String strM112559a = C16418Aa.m112559a();
        if (strM112559a == null) {
            strM112559a = "";
        }
        c16436e.m112603a("channel", strM112559a);
        c16436e.m112603a("band_width", C16419a.m112564a().m112565b() + "");
        c16436e.m112603a("open", C16393a.f123071S);
        if (C16299b.m111872a() && !TextUtils.isEmpty(str) && str.contains("setting")) {
            String strM112560b = C16418Aa.m112560b();
            if (!TextUtils.isEmpty(strM112560b)) {
                c16436e.m112603a("keyword", strM112560b);
            }
        }
        String str2 = c16436e.m112601a().get(MBridgeConstans.PROPERTIES_UNIT_ID);
        if (str2 != null) {
            String customInfoByUnitId = CustomInfoManager.getInstance().getCustomInfoByUnitId(str2, str);
            if (!TextUtils.isEmpty(customInfoByUnitId)) {
                c16436e.m112603a("ch_info", customInfoByUnitId);
            }
            C16184k c16184kM111494d = C16181h.m111482a().m111494d(C16315c.m112030m().m111997k(), str2);
            if (c16184kM111494d != null && !TextUtils.isEmpty(c16184kM111494d.m111420a())) {
                c16436e.m112603a("u_stid", c16184kM111494d.m111420a());
            }
        }
        if (!AbstractC16312b.m112004a()) {
            c16436e.m112603a("dev_source", "2");
        }
        if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
            c16436e.m112603a("re_domain", "1");
        }
    }

    protected boolean canTrack() {
        return true;
    }

    public void choiceV3OrV5BySetting(int i3, C16436e c16436e, InterfaceC16421b interfaceC16421b, String str, long j3) {
        C16436e c16436e2;
        C16180g c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
        int iM111322as = TextUtils.isEmpty(str) ? c16180gM111485a.m111322as() : c16180gM111485a.m111269I();
        String strM112591a = C16431d.m112589f().m112591a(str, iM111322as);
        if (iM111322as < 2) {
            postV5(i3, strM112591a, c16436e, interfaceC16421b, "campaign", j3);
            return;
        }
        if (iM111322as % 2 == 0) {
            c16436e2 = c16436e == null ? new C16436e() : c16436e;
            JSONArray jSONArrayM112117b = C16323b.m112112a().m112117b();
            if (jSONArrayM112117b != null) {
                String string = jSONArrayM112117b.toString();
                int iM112597d = C16431d.m112589f().m112597d();
                if (iM112597d > 0 && string.length() > iM112597d) {
                    post(i3, strM112591a, c16436e2, interfaceC16421b, "campaign", j3);
                    return;
                }
                c16436e2.m112603a(C16436e.f123303h, string);
            }
        } else {
            c16436e2 = c16436e;
        }
        getLoadOrSetting(i3, strM112591a, c16436e2, interfaceC16421b, "campaign", j3);
    }

    public void get(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, String str2, long j3) {
        get(i3, str, c16436e, interfaceC16421b, false, false, str2, j3);
    }

    /* JADX WARN: Code duplicated, block: B:52:0x018f  */
    /* JADX WARN: Code duplicated, block: B:54:0x0195  */
    /* JADX WARN: Code duplicated, block: B:56:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:60:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:72:? A[RETURN, SYNTHETIC] */
    public void get(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, boolean z2, boolean z3, String str2, long j3) {
        C16436e c16436e2;
        C16436e c16436e3;
        String str3;
        C16180g c16180gM111485a;
        AbstractC17153i<?> abstractC17153iCreateRequest;
        String str4;
        if (c16436e == null) {
            try {
                c16436e2 = new C16436e();
            } catch (Exception e3) {
                e = e3;
                c16436e2 = c16436e;
                C16489af.m112964a(TAG, e.getMessage());
                c16436e3 = c16436e2;
                if (str.contains(C16431d.m112589f().f123275h)) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("uri", C16431d.m112589f().f123279l + Uri.parse(str).getPath());
                            jSONObject.put("data", c16436e3.m112604b());
                        } catch (Throwable th) {
                            C16489af.m112967b(TAG, th.getMessage());
                        }
                        C16427e.m112570a().m112573a(C16431d.m112589f().f123279l, C16431d.m112589f().f123283p, jSONObject.toString(), true, interfaceC16421b);
                        return;
                    } catch (Throwable th2) {
                        C16489af.m112967b(TAG, th2.getMessage());
                    }
                }
                str3 = str + "?" + c16436e3.toString();
                c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
                if (str3.length() < c16180gM111485a.m111319ap()) {
                }
                if (str3.length() < c16180gM111485a.m111278R()) {
                }
                abstractC17153iCreateRequest = createRequest(i3, 0, str, interfaceC16421b, str2, j3);
                if (abstractC17153iCreateRequest != null) {
                    if (c16436e3.m112601a() != null) {
                        str4 = c16436e3.m112601a().get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                        if (TextUtils.isEmpty(str4)) {
                            str4 = "";
                        }
                        abstractC17153iCreateRequest.m114768c("local_id", str4);
                        String str5 = c16436e3.m112601a().get("ad_type");
                        abstractC17153iCreateRequest.m114768c("ad_type", TextUtils.isEmpty(str5) ? "" : str5);
                        abstractC17153iCreateRequest.m114675a(c16436e3.m112601a());
                    }
                    abstractC17153iCreateRequest.m114676a(canTrack());
                    C17157m.m114680a().m114681b().m114801a(abstractC17153iCreateRequest);
                }
            }
        } else {
            c16436e2 = c16436e;
        }
        try {
            addExtraParams(str, c16436e2);
            C16437f.m112613f(c16436e2);
            String str6 = c16436e2.m112601a().get("sign");
            if (TextUtils.isEmpty(str6)) {
                str6 = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            c16436e2.m112603a("ts", jCurrentTimeMillis + "");
            if (C16299b.m111872a()) {
                c16436e2.m112603a("st", SameMD5.getMD5(str6 + jCurrentTimeMillis));
            } else {
                c16436e2.m112603a("st", SameMD5.getMD5(jCurrentTimeMillis + str6));
            }
            C16425d c16425dM112583a = C16430c.m112581a().m112583a(c16436e2);
            if (c16425dM112583a != null && interfaceC16421b != null) {
                interfaceC16421b.onSuccess(c16425dM112583a);
                return;
            }
        } catch (Exception e4) {
            e = e4;
            C16489af.m112964a(TAG, e.getMessage());
        }
        c16436e3 = c16436e2;
        if (str.contains(C16431d.m112589f().f123275h) && C16431d.m112589f().f123285r) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("uri", C16431d.m112589f().f123279l + Uri.parse(str).getPath());
            jSONObject2.put("data", c16436e3.m112604b());
            C16427e.m112570a().m112573a(C16431d.m112589f().f123279l, C16431d.m112589f().f123283p, jSONObject2.toString(), true, interfaceC16421b);
            return;
        }
        str3 = str + "?" + c16436e3.toString();
        c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
        if (str3.length() < c16180gM111485a.m111319ap() && str3.contains(C16431d.m112589f().f123275h)) {
            post(i3, str, c16436e3, interfaceC16421b, z3, false, str2, j3);
            return;
        }
        if (str3.length() < c16180gM111485a.m111278R() && z2) {
            post(i3, str, c16436e3, interfaceC16421b, z3, false, str2, j3);
            return;
        }
        abstractC17153iCreateRequest = createRequest(i3, 0, str, interfaceC16421b, str2, j3);
        if (abstractC17153iCreateRequest != null) {
            if (c16436e3.m112601a() != null) {
                str4 = c16436e3.m112601a().get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
                if (TextUtils.isEmpty(str4)) {
                    str4 = "";
                }
                abstractC17153iCreateRequest.m114768c("local_id", str4);
                String str7 = c16436e3.m112601a().get("ad_type");
                abstractC17153iCreateRequest.m114768c("ad_type", TextUtils.isEmpty(str7) ? "" : str7);
                abstractC17153iCreateRequest.m114675a(c16436e3.m112601a());
            }
            abstractC17153iCreateRequest.m114676a(canTrack());
            C17157m.m114680a().m114681b().m114801a(abstractC17153iCreateRequest);
        }
    }

    public void get(int i3, String str, Map<String, String> map, InterfaceC16421b interfaceC16421b, String str2, long j3) {
        if (map == null) {
            map = new HashMap<>();
        }
        map.put("app_id", C16315c.m112030m().m111997k());
        map.put("sdk_version", MBConfiguration.SDK_VERSION);
        map.put(C12918ad.f95385A, "1");
        String strAsUrlParams = asUrlParams(map);
        if (!TextUtils.isEmpty(strAsUrlParams)) {
            str = str + "?" + strAsUrlParams;
        }
        String str3 = str;
        if (MBridgeConstans.DEBUG) {
            C16489af.m112964a("AppletsModel", "get wx scheme url = " + str3);
        }
        AbstractC17153i<?> abstractC17153iCreateRequest = createRequest(i3, 0, str3, interfaceC16421b, str2, j3);
        if (abstractC17153iCreateRequest != null) {
            String str4 = map.get(CampaignEx.JSON_KEY_LOCAL_REQUEST_ID);
            if (TextUtils.isEmpty(str4)) {
                str4 = "";
            }
            abstractC17153iCreateRequest.m114768c("local_id", str4);
            String str5 = map.get("ad_type");
            abstractC17153iCreateRequest.m114768c("ad_type", TextUtils.isEmpty(str5) ? "" : str5);
            abstractC17153iCreateRequest.m114675a(map);
            abstractC17153iCreateRequest.m114676a(canTrack());
            C17157m.m114680a().m114681b().m114801a(abstractC17153iCreateRequest);
        }
    }

    public void getCampaign(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, long j3) {
        C16436e c16436e2;
        try {
            C16180g c16180gM111485a = C16181h.m111482a().m111485a(C16315c.m112030m().m111997k());
            int iM111322as = TextUtils.isEmpty(str) ? c16180gM111485a.m111322as() : c16180gM111485a.m111269I();
            String strM112591a = C16431d.m112589f().m112591a(str, iM111322as);
            if (iM111322as < 2) {
                postV5(i3, strM112591a, c16436e, interfaceC16421b, true, "campaign", j3);
                return;
            }
            if (iM111322as % 2 == 0) {
                c16436e2 = c16436e == null ? new C16436e() : c16436e;
                JSONArray jSONArrayM112117b = C16323b.m112112a().m112117b();
                if (jSONArrayM112117b != null) {
                    String string = jSONArrayM112117b.toString();
                    int iM112597d = C16431d.m112589f().m112597d();
                    if (iM112597d > 0 && string.length() > iM112597d) {
                        post(i3, strM112591a, c16436e2, interfaceC16421b, true, false, "campaign", j3);
                        return;
                    }
                    c16436e2.m112603a(C16436e.f123303h, string);
                }
            } else {
                c16436e2 = c16436e;
            }
            get(i3, strM112591a, c16436e2, interfaceC16421b, true, true, "campaign", j3);
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112967b(TAG, e3.getMessage());
            }
        }
    }

    public void getLoadOrSetting(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, String str2, long j3) {
        getLoadOrSetting(i3, str, c16436e, interfaceC16421b, true, str2, j3);
    }

    public void getLoadOrSetting(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, boolean z2, String str2, long j3) {
        get(i3, str, c16436e, interfaceC16421b, z2, false, str2, j3);
    }

    public void post(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, String str2, long j3) {
        post(i3, str, c16436e, interfaceC16421b, false, false, str2, j3);
    }

    public void postFocusReport(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, String str2, long j3) {
        post(i3, str, c16436e, interfaceC16421b, false, true, str2, j3);
    }

    public void postV5(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, String str2, long j3) {
        String str3 = c16436e.m112601a().get("sign");
        if (TextUtils.isEmpty(str3)) {
            str3 = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c16436e.m112603a("ts", jCurrentTimeMillis + "");
        c16436e.m112603a("st", SameMD5.getMD5(jCurrentTimeMillis + str3));
        post(i3, str, c16436e, interfaceC16421b, false, false, str2, j3);
    }

    public void postV5(int i3, String str, C16436e c16436e, InterfaceC16421b interfaceC16421b, boolean z2, String str2, long j3) {
        String str3 = c16436e.m112601a().get("sign");
        if (str3 == null) {
            str3 = "";
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        c16436e.m112603a("ts", jCurrentTimeMillis + "");
        c16436e.m112603a("st", SameMD5.getMD5(jCurrentTimeMillis + str3));
        post(i3, str, c16436e, interfaceC16421b, z2, false, str2, j3);
    }
}
