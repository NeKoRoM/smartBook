package com.p346my.target;

import android.content.Context;
import android.text.TextUtils;
import com.json.mediationsdk.utils.IronSourceConstants;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.my.target.a9 */
/* JADX INFO: loaded from: classes4.dex */
public class C17703a9 extends C17813ga {
    public C17703a9(C18018s c18018s, C17853j c17853j, Context context) {
        super(c18018s, c17853j, context);
    }

    /* JADX INFO: renamed from: b */
    public static C17703a9 m116451b(C18018s c18018s, C17853j c17853j, Context context) {
        return new C17703a9(c18018s, c17853j, context);
    }

    @Override // com.p346my.target.C17813ga
    /* JADX INFO: renamed from: a */
    public C17743ca mo116452a(JSONObject jSONObject, float f3) {
        String strOptString = jSONObject.optString("type");
        String strOptString2 = jSONObject.optString("url");
        if (TextUtils.isEmpty(strOptString) || TextUtils.isEmpty(strOptString2)) {
            m116872a("Required field", "failed to parse stat: no type or url");
            return null;
        }
        strOptString.hashCode();
        switch (strOptString) {
            case "playheadTimerValue":
                return m116453b(jSONObject, strOptString2);
            case "playheadViewabilityValue":
                return m116454c(jSONObject, strOptString2);
            case "playheadReachedValue":
                C17724b8 c17724b8M116867a = super.m116867a(jSONObject, strOptString2, f3);
                if (c17724b8M116867a == null || c17724b8M116867a.m116515e() < 0.0f) {
                    return null;
                }
                return c17724b8M116867a;
            default:
                return super.mo116452a(jSONObject, f3);
        }
    }

    /* JADX INFO: renamed from: b */
    public final C17743ca m116453b(JSONObject jSONObject, String str) {
        if (!str.contains("[CONTENTPLAYHEAD]")) {
            m116872a("Required field", "failed to parse researchTimerStat: no [CONTENTPLAYHEAD] macros");
            return null;
        }
        int iOptInt = jSONObject.optInt("startTimer", 0);
        int iOptInt2 = jSONObject.optInt("endTimer", 0);
        if (iOptInt < 0) {
            m116872a("Bad value", "failed to parse researchTimerStat: wrong start timer " + iOptInt);
            return null;
        }
        if (iOptInt2 < 0) {
            m116872a("Bad value", "failed to parse researchTimerStat: wrong end timer " + iOptInt);
            return null;
        }
        if (iOptInt2 == 0 || iOptInt < iOptInt2) {
            C17725b9 c17725b9M116516a = C17725b9.m116516a(str);
            c17725b9M116516a.m116518b(jSONObject.optInt("rate", 1));
            c17725b9M116516a.m116519c(iOptInt);
            c17725b9M116516a.m116517a(iOptInt2);
            return c17725b9M116516a;
        }
        m116872a("Bad value", "failed to parse researchTimerStat: start timer (" + iOptInt + ") cannot be less than end timer (" + iOptInt + ")");
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final C17743ca m116454c(JSONObject jSONObject, String str) {
        String string;
        StringBuilder sb;
        String str2;
        int iOptInt = jSONObject.optInt("viewablePercent", -1);
        if (iOptInt < 0 || iOptInt > 100) {
            string = "failed to parse viewabilityStat: invalid viewable percent value";
        } else {
            int iOptInt2 = jSONObject.optInt(IronSourceConstants.EVENTS_DURATION, -1);
            if (iOptInt2 < 0) {
                return null;
            }
            int iOptInt3 = jSONObject.optInt("startTimer", 0);
            int iOptInt4 = jSONObject.optInt("endTimer", 0);
            if (iOptInt3 < 0) {
                sb = new StringBuilder();
                str2 = "failed to parse viewabilityStat: wrong start timer ";
            } else {
                if (iOptInt4 < 0) {
                    sb = new StringBuilder();
                    str2 = "failed to parse viewabilityStat: wrong end timer ";
                } else {
                    if (iOptInt4 == 0 || iOptInt3 < iOptInt4) {
                        C17742c9 c17742c9M116615a = C17742c9.m116615a(str, iOptInt2, iOptInt, jSONObject.optBoolean("mrc", true));
                        c17742c9M116615a.m116617b(iOptInt3);
                        c17742c9M116615a.m116616a(iOptInt4);
                        return c17742c9M116615a;
                    }
                    sb = new StringBuilder();
                    sb.append("failed to parse viewabilityStat: start timer (");
                    sb.append(iOptInt3);
                    sb.append(") cannot be less than end timer (");
                    sb.append(iOptInt4);
                    sb.append(")");
                }
                string = sb.toString();
            }
            sb.append(str2);
            sb.append(iOptInt3);
            string = sb.toString();
        }
        m116872a("Bad value", string);
        return null;
    }
}
