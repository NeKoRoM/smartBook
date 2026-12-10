package com.json;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.utils.IronSourceStorageUtils;
import com.json.sdk.utils.Logger;
import com.json.sdk.utils.SDKUtils;
import java.util.Locale;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.ka */
/* JADX INFO: loaded from: classes6.dex */
public class C13656ka {

    /* JADX INFO: renamed from: a */
    private static final String f100947a = "ka";

    /* JADX INFO: renamed from: a */
    public static JSONObject m95676a(Context context) {
        SDKUtils.loadGoogleAdvertiserInfo(context);
        String advertiserId = SDKUtils.getAdvertiserId();
        String limitAdTracking = SDKUtils.getLimitAdTracking();
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(advertiserId)) {
                Logger.m98226i(f100947a, "add AID");
                jSONObject.put("deviceIds" + C14170v8.i.f104246d + C14170v8.i.f104226L + C14170v8.i.f104248e, SDKUtils.encodeString(advertiserId));
            }
            if (!TextUtils.isEmpty(limitAdTracking)) {
                Logger.m98226i(f100947a, "add LAT");
                jSONObject.put(C14170v8.i.f104227M, Boolean.parseBoolean(limitAdTracking));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a */
    private static void m95677a(Context context, JSONObject jSONObject) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        try {
            if (m95680a(C14170v8.i.f104265m0)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104265m0), interfaceC13358ceMo94422f.mo93921c(context));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m95678a(JSONObject jSONObject) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        try {
            m95679a(jSONObject, C14170v8.i.f104222H, String.valueOf(interfaceC13358ceMo94422f.mo93922d()));
            m95679a(jSONObject, C14170v8.i.f104223I, String.valueOf(interfaceC13358ceMo94422f.mo93934j()));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private static void m95679a(JSONObject jSONObject, String str, String str2) {
        try {
            if (TextUtils.isEmpty(str2)) {
                return;
            }
            jSONObject.put(str, SDKUtils.encodeString(str2));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: a */
    private static boolean m95680a(String str) {
        return SDKUtils.getControllerConfigAsJSONObject().optBoolean(str);
    }

    /* JADX INFO: renamed from: b */
    public static JSONObject m95681b(Context context) {
        JSONObject jSONObject = new JSONObject();
        m95678a(jSONObject);
        m95687d(context, jSONObject);
        m95686c(jSONObject);
        m95682b(context, jSONObject);
        m95690g(context, jSONObject);
        m95688e(context, jSONObject);
        m95683b(jSONObject);
        m95689f(context, jSONObject);
        m95685c(context, jSONObject);
        m95677a(context, jSONObject);
        m95691h(context, jSONObject);
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    private static void m95682b(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104239Y), C13439el.m94407N().mo94422f().mo93957w(context));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private static void m95683b(JSONObject jSONObject) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        try {
            if (m95680a(C14170v8.i.f104257i0)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104257i0), interfaceC13358ceMo94422f.mo93920c());
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m95684c(Context context) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        C13693la c13693laM95850b = C13693la.m95850b(context);
        JSONObject jSONObject = new JSONObject();
        try {
            String strM95856d = c13693laM95850b.m95856d();
            if (strM95856d != null) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104260k), SDKUtils.encodeString(strM95856d));
            }
            String strM95855c = c13693laM95850b.m95855c();
            if (strM95855c != null) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104262l), SDKUtils.encodeString(strM95855c));
            }
            String strM95857e = c13693laM95850b.m95857e();
            if (strM95857e != null) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104264m), SDKUtils.encodeString(strM95857e));
            }
            String strM95858f = c13693laM95850b.m95858f();
            if (strM95858f != null) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104266n), strM95858f.replaceAll("[^0-9/.]", ""));
            }
            String strM95858f2 = c13693laM95850b.m95858f();
            if (strM95858f2 != null) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104268o), SDKUtils.encodeString(strM95858f2));
            }
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104270p), String.valueOf(c13693laM95850b.m95853a()));
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104272q), SDKUtils.encodeString(SDKUtils.getSDKVersion()));
            if (c13693laM95850b.m95854b() != null && c13693laM95850b.m95854b().length() > 0) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104274r), SDKUtils.encodeString(c13693laM95850b.m95854b()));
            }
            String language = context.getResources().getConfiguration().locale.getLanguage();
            if (!TextUtils.isEmpty(language)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104281x), SDKUtils.encodeString(language.toUpperCase(Locale.getDefault())));
            }
            if (m95680a(C14170v8.i.f104259j0)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104259j0), SDKUtils.encodeString(String.valueOf(interfaceC13358ceMo94422f.mo93931h(context))));
            }
            String strM98626g = C14165v3.m98626g(context);
            if (!TextUtils.isEmpty(strM98626g)) {
                jSONObject.put(SDKUtils.encodeString("bundleId"), SDKUtils.encodeString(strM98626g));
            }
            String strValueOf = String.valueOf(interfaceC13358ceMo94422f.mo93930h());
            if (!TextUtils.isEmpty(strValueOf)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104225K), SDKUtils.encodeString(strValueOf));
            }
            String strValueOf2 = String.valueOf(interfaceC13358ceMo94422f.mo93927f());
            if (!TextUtils.isEmpty(strValueOf2)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104229O), SDKUtils.encodeString(strValueOf2));
            }
            jSONObject.put(SDKUtils.encodeString("gpi"), C14148un.m98542d(context));
            jSONObject.put("mcc", C13977r8.m97692b(context));
            jSONObject.put("mnc", C13977r8.m97693c(context));
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104233S), C13977r8.m97696f(context));
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104232R), SDKUtils.encodeString(C13977r8.m97697g(context)));
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104236V), C14165v3.m98625f(context));
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104238X), C14165v3.m98622d(context));
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104237W), SDKUtils.encodeString(C14165v3.m98618b(context)));
            jSONObject.put(SDKUtils.encodeString("stid"), C14148un.m98541c(context));
            String strM98624e = C14165v3.m98624e(context);
            if (!TextUtils.isEmpty(strM98624e)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104245c0), SDKUtils.encodeString(strM98624e));
            }
            jSONObject.put(C14170v8.i.f104247d0, SDKUtils.encodeString(String.valueOf(interfaceC13358ceMo94422f.mo93932i())));
            jSONObject.put(C14170v8.i.f104249e0, SDKUtils.encodeString(String.valueOf(interfaceC13358ceMo94422f.mo93946p())));
            String strMo93943n = interfaceC13358ceMo94422f.mo93943n(context);
            if (!TextUtils.isEmpty(strMo93943n)) {
                jSONObject.put("icc", strMo93943n);
            }
            String strMo93918b = interfaceC13358ceMo94422f.mo93918b();
            if (!TextUtils.isEmpty(strMo93918b)) {
                jSONObject.put("tz", SDKUtils.encodeString(strMo93918b));
            }
            jSONObject.put("uxt", IronSourceStorageUtils.isUxt());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: c */
    private static void m95685c(Context context, JSONObject jSONObject) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        try {
            if (m95680a(C14170v8.i.f104263l0)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104263l0), interfaceC13358ceMo94422f.mo93938l(context));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: c */
    private static void m95686c(JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104282y), SDKUtils.encodeString(String.valueOf(C13439el.m94407N().mo94422f().mo93942n())));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m95687d(Context context, JSONObject jSONObject) {
        try {
            String strM97836b = C14014s8.m97836b(context);
            String strM97839d = C14014s8.m97839d(context);
            if (!TextUtils.isEmpty(strM97839d)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104278u), SDKUtils.encodeString(strM97839d));
            }
            if (!TextUtils.isEmpty(strM97836b) && !strM97836b.equals("none")) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104277t), SDKUtils.encodeString(strM97836b));
            }
            if (Build.VERSION.SDK_INT >= 23) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104279v), C14014s8.m97840e(context));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m95688e(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104230P), C13693la.m95850b(context).m95852a(context));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m95689f(Context context, JSONObject jSONObject) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        try {
            if (m95680a(C14170v8.i.f104261k0)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104261k0), interfaceC13358ceMo94422f.mo93909G(context));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m95690g(Context context, JSONObject jSONObject) {
        try {
            jSONObject.put(SDKUtils.encodeString(C12918ad.f95400H0), C13439el.m94407N().mo94422f().mo93949q(context));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: h */
    private static void m95691h(Context context, JSONObject jSONObject) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        try {
            if (m95680a(C14170v8.i.f104267n0)) {
                jSONObject.put(SDKUtils.encodeString(C14170v8.i.f104267n0), interfaceC13358ceMo94422f.mo93923d(context));
            }
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }
}
