package com.json;

import android.annotation.SuppressLint;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.json.mediationsdk.logger.IronLog;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.s8 */
/* JADX INFO: loaded from: classes8.dex */
public class C14014s8 {

    /* JADX INFO: renamed from: a */
    public static final String f102962a = "NETWORK_TYPE_WIFI";

    /* JADX INFO: renamed from: b */
    public static final String f102963b = "NETWORK_TYPE_UNKNOWN";

    /* JADX INFO: renamed from: c */
    public static final String f102964c = "NETWORK_TYPE_GPRS";

    /* JADX INFO: renamed from: d */
    public static final String f102965d = "NETWORK_TYPE_EDGE";

    /* JADX INFO: renamed from: e */
    public static final String f102966e = "NETWORK_TYPE_UMTS";

    /* JADX INFO: renamed from: f */
    public static final String f102967f = "NETWORK_TYPE_CDMA";

    /* JADX INFO: renamed from: g */
    public static final String f102968g = "NETWORK_TYPE_EVDO_0";

    /* JADX INFO: renamed from: h */
    public static final String f102969h = "NETWORK_TYPE_EVDO_A";

    /* JADX INFO: renamed from: i */
    public static final String f102970i = "NETWORK_TYPE_1xRTT";

    /* JADX INFO: renamed from: j */
    public static final String f102971j = "NETWORK_TYPE_HSDPA";

    /* JADX INFO: renamed from: k */
    public static final String f102972k = "NETWORK_TYPE_HSUPA";

    /* JADX INFO: renamed from: l */
    public static final String f102973l = "NETWORK_TYPE_HSPA";

    /* JADX INFO: renamed from: m */
    public static final String f102974m = "NETWORK_TYPE_IDEN";

    /* JADX INFO: renamed from: n */
    public static final String f102975n = "NETWORK_TYPE_EVDO_B";

    /* JADX INFO: renamed from: o */
    public static final String f102976o = "NETWORK_TYPE_LTE";

    /* JADX INFO: renamed from: p */
    public static final String f102977p = "NETWORK_TYPE_EHRPD";

    /* JADX INFO: renamed from: q */
    public static final String f102978q = "NETWORK_TYPE_HSPAP";

    /* JADX INFO: renamed from: r */
    public static final String f102979r = "NETWORK_TYPE_GSM";

    /* JADX INFO: renamed from: s */
    public static final String f102980s = "NETWORK_TYPE_TD_SCDMA";

    /* JADX INFO: renamed from: t */
    public static final String f102981t = "NETWORK_TYPE_IWLAN";

    /* JADX INFO: renamed from: u */
    public static final String f102982u = "NETWORK_TYPE_LTE_CA";

    /* JADX INFO: renamed from: v */
    public static final String f102983v = "NETWORK_TYPE_NR";

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public static Network m97832a(Context context) {
        if (context == null) {
            return null;
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (Build.VERSION.SDK_INT >= 23 && connectivityManager != null) {
            try {
                return connectivityManager.getActiveNetwork();
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    private static String m97833a(int i3) {
        switch (i3) {
            case 1:
                return f102964c;
            case 2:
                return f102965d;
            case 3:
                return f102966e;
            case 4:
                return f102967f;
            case 5:
                return f102968g;
            case 6:
                return f102969h;
            case 7:
                return f102970i;
            case 8:
                return f102971j;
            case 9:
                return f102972k;
            case 10:
                return f102973l;
            case 11:
                return f102974m;
            case 12:
                return f102975n;
            case 13:
                return f102976o;
            case 14:
                return f102977p;
            case 15:
                return f102978q;
            case 16:
                return f102979r;
            case 17:
                return f102980s;
            case 18:
                return f102981t;
            case 19:
                return f102982u;
            case 20:
                return f102983v;
            default:
                return f102963b;
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public static String m97834a(Network network, Context context) {
        String strM97838c;
        if (context == null) {
            return "none";
        }
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (network == null || connectivityManager == null) {
            return "none";
        }
        try {
            NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(network);
            if (networkCapabilities == null) {
                return m97838c(context);
            }
            if (networkCapabilities.hasTransport(1)) {
                strM97838c = C13977r8.f102826b;
            } else {
                strM97838c = networkCapabilities.hasTransport(0) ? C13977r8.f102825a : m97838c(context);
            }
            return strM97838c;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return "none";
        }
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: a */
    public static JSONObject m97835a(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (context == null) {
            return new JSONObject();
        }
        JSONObject jSONObject = new JSONObject();
        if (Build.VERSION.SDK_INT >= 23 && network != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null) {
                    jSONObject.put("networkCapabilities", networkCapabilities.toString());
                    jSONObject.put("downloadSpeed", networkCapabilities.getLinkDownstreamBandwidthKbps());
                    jSONObject.put("uploadSpeed", networkCapabilities.getLinkUpstreamBandwidthKbps());
                    jSONObject.put(C14170v8.i.f104279v, m97840e(context));
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: b */
    public static String m97836b(Context context) {
        return Build.VERSION.SDK_INT >= 23 ? m97834a(m97832a(context), context) : m97838c(context);
    }

    @SuppressLint({"MissingPermission"})
    /* JADX INFO: renamed from: b */
    private static String m97837b(Context context, Network network) {
        NetworkCapabilities networkCapabilities;
        if (Build.VERSION.SDK_INT >= 23 && network != null && context != null) {
            try {
                ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
                if (connectivityManager == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) == null) {
                    return "";
                }
                if (networkCapabilities.hasTransport(1)) {
                    return C13977r8.f102826b;
                }
                if (networkCapabilities.hasTransport(0)) {
                    return C13977r8.f102831g;
                }
                if (networkCapabilities.hasTransport(4)) {
                    return "vpn";
                }
                if (networkCapabilities.hasTransport(3)) {
                    return C13977r8.f102829e;
                }
                if (networkCapabilities.hasTransport(5)) {
                    return C13977r8.f102832h;
                }
                if (networkCapabilities.hasTransport(6)) {
                    return C13977r8.f102833i;
                }
                if (networkCapabilities.hasTransport(2)) {
                    return C13977r8.f102828d;
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog.INTERNAL.error(e3.toString());
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: c */
    private static String m97838c(Context context) {
        String strM97691a = C13977r8.m97691a(context);
        return TextUtils.isEmpty(strM97691a) ? "none" : strM97691a;
    }

    /* JADX INFO: renamed from: d */
    public static String m97839d(Context context) {
        ConnectivityManager connectivityManager;
        NetworkCapabilities networkCapabilities;
        NetworkInfo activeNetworkInfo;
        if (context != null && (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) != null) {
            Network activeNetwork = Build.VERSION.SDK_INT >= 23 ? connectivityManager.getActiveNetwork() : null;
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return f102963b;
            }
            if (networkCapabilities.hasTransport(1)) {
                return f102962a;
            }
            if (networkCapabilities.hasTransport(0) && (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) != null) {
                return m97833a(activeNetworkInfo.getSubtype());
            }
        }
        return f102963b;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m97840e(Context context) {
        return m97837b(context, m97832a(context)).equals("vpn");
    }
}
