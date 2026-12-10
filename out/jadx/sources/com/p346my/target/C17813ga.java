package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.ga */
/* JADX INFO: loaded from: classes2.dex */
public class C17813ga {

    /* JADX INFO: renamed from: a */
    public final Context f128153a;

    /* JADX INFO: renamed from: b */
    public final C18018s f128154b;

    /* JADX INFO: renamed from: c */
    public final C17853j f128155c;

    /* JADX INFO: renamed from: d */
    public String f128156d;

    /* JADX INFO: renamed from: e */
    public boolean f128157e = true;

    /* JADX INFO: renamed from: f */
    public int f128158f = 1;

    public C17813ga(C18018s c18018s, C17853j c17853j, Context context) {
        this.f128154b = c18018s;
        this.f128155c = c17853j;
        this.f128153a = context;
    }

    /* JADX INFO: renamed from: a */
    public static C17813ga m116866a(C18018s c18018s, C17853j c17853j, Context context) {
        return new C17813ga(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: a */
    public C17724b8 m116867a(JSONObject jSONObject, String str, float f3) {
        C17724b8 c17724b8M116511a = C17724b8.m116511a(str);
        if (jSONObject.has("pvalue")) {
            float fOptDouble = (float) jSONObject.optDouble("pvalue", c17724b8M116511a.m116514d());
            if (fOptDouble >= 0.0f && fOptDouble <= 100.0f) {
                if (f3 > 0.0f) {
                    c17724b8M116511a.m116513b((fOptDouble * f3) / 100.0f);
                } else {
                    c17724b8M116511a.m116512a(fOptDouble);
                }
                return c17724b8M116511a;
            }
        }
        if (!jSONObject.has("value")) {
            return null;
        }
        float fOptDouble2 = (float) jSONObject.optDouble("value", c17724b8M116511a.m116515e());
        if (fOptDouble2 < 0.0f) {
            return null;
        }
        c17724b8M116511a.m116513b(fOptDouble2);
        return c17724b8M116511a;
    }

    /* JADX INFO: renamed from: a */
    public C17743ca mo116452a(JSONObject jSONObject, float f3) {
        C17743ca c17743caM116868a;
        String str;
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("url");
        if (!C17898la.m117277e(strOptString2)) {
            str = "failed to parse stat url: url is empty or broken";
        } else {
            if (!TextUtils.isEmpty(strOptString)) {
                strOptString.hashCode();
                switch (strOptString) {
                    case "orientation":
                        c17743caM116868a = m116868a(jSONObject, strOptString2);
                        break;
                    case "playheadViewabilityValue":
                        c17743caM116868a = m116873b(jSONObject, strOptString2, f3);
                        break;
                    case "playheadReachedValue":
                        c17743caM116868a = m116867a(jSONObject, strOptString2, f3);
                        break;
                    default:
                        c17743caM116868a = C17743ca.m116620a(strOptString, strOptString2);
                        break;
                }
                if (c17743caM116868a != null) {
                    c17743caM116868a.m116622a(jSONObject.optBoolean("needDecodeUrl", c17743caM116868a.m116624c()));
                }
                return c17743caM116868a;
            }
            str = "failed to parse stat: no type";
        }
        m116872a("Required field", str);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final C18043t7 m116868a(JSONObject jSONObject, String str) {
        if (jSONObject.has(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW)) {
            return C18043t7.m117969b(str, jSONObject.optString(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW));
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m116869a(int i3) {
        this.f128158f = i3;
    }

    /* JADX INFO: renamed from: a */
    public void m116870a(C17762da c17762da, JSONObject jSONObject, String str, float f3) {
        int length;
        C17743ca c17743caMo116452a;
        c17762da.m116686a(this.f128154b.m117852m(), f3);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("statistics");
        if (jSONArrayOptJSONArray != null && (length = jSONArrayOptJSONArray.length()) > 0) {
            this.f128156d = str;
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                if (jSONObjectOptJSONObject != null && (c17743caMo116452a = mo116452a(jSONObjectOptJSONObject, f3)) != null) {
                    c17762da.m116685a(c17743caMo116452a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public void m116871a(Boolean bool) {
        this.f128157e = bool.booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public void m116872a(String str, String str2) {
        if (this.f128157e) {
            String str3 = this.f128154b.f129082a;
            C17721b5 c17721b5M116496c = C17721b5.m116490a(str).m116498e(str2).m116491a(this.f128155c.getSlotId()).m116496c(this.f128156d);
            if (str3 == null) {
                str3 = this.f128154b.f129083b;
            }
            c17721b5M116496c.m116494b(str3).m116495b(this.f128153a);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C17743ca m116873b(JSONObject jSONObject, String str, float f3) {
        String str2;
        int i3;
        int iOptInt = jSONObject.optInt("viewablePercent", -1);
        if (iOptInt < 0 || iOptInt > 100) {
            str2 = "failed to parse viewabilityStat: invalid viewable percent value";
        } else {
            String strM116426a = AbstractC17699a5.m116426a(jSONObject, "target");
            if (TextUtils.isEmpty(strM116426a)) {
                i3 = this.f128158f;
            } else if ("video".equals(strM116426a)) {
                i3 = 2;
            } else if ("banner".equals(strM116426a)) {
                i3 = 1;
            } else {
                str2 = "unknown viewability stat target value: '" + strM116426a + "'";
            }
            if (jSONObject.has("ovv")) {
                C18059u7 c18059u7M118032a = C18059u7.m118032a(str, iOptInt, i3);
                c18059u7M118032a.m118035b(jSONObject.optBoolean("ovv", false));
                if (jSONObject.has("pvalue")) {
                    float fOptDouble = (float) jSONObject.optDouble("pvalue", c18059u7M118032a.m118036e());
                    if (fOptDouble >= 0.0f && fOptDouble <= 100.0f) {
                        if (f3 > 0.0f) {
                            c18059u7M118032a.m118034b((fOptDouble * f3) / 100.0f);
                        } else {
                            c18059u7M118032a.m118033a(fOptDouble);
                        }
                        return c18059u7M118032a;
                    }
                }
                if (jSONObject.has("value")) {
                    float fOptDouble2 = (float) jSONObject.optDouble("value", c18059u7M118032a.m118037f());
                    if (fOptDouble2 >= 0.0f) {
                        c18059u7M118032a.m118034b(fOptDouble2);
                        return c18059u7M118032a;
                    }
                }
            }
            float fOptDouble3 = (float) jSONObject.optDouble(IronSourceConstants.EVENTS_DURATION, -1.0d);
            if (fOptDouble3 >= 0.0f) {
                return C17700a6.m116427a(str, fOptDouble3, iOptInt, jSONObject.optBoolean("mrc", true), i3);
            }
            str2 = "failed to parse viewabilityStat: no ovv or wrong duration";
        }
        m116872a("Bad value", str2);
        return null;
    }
}
