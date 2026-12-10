package com.apm.insight.p034l;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.telephony.TelephonyManager;
import com.apm.insight.p033k.C3957e;
import com.json.C13977r8;

/* JADX INFO: renamed from: com.apm.insight.l.o */
/* JADX INFO: loaded from: classes12.dex */
public final class C3980o {

    /* JADX INFO: renamed from: com.apm.insight.l.o$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f52265a;

        static {
            int[] iArr = new int[C3957e.b.values().length];
            f52265a = iArr;
            try {
                iArr[C3957e.b.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f52265a[C3957e.b.MOBILE_2G.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f52265a[C3957e.b.MOBILE_3G.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f52265a[C3957e.b.MOBILE_4G.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f52265a[C3957e.b.MOBILE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f52265a[C3957e.b.MOBILE_5G.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m45037a(Context context) {
        return m45038a(m45040c(context));
    }

    /* JADX INFO: renamed from: a */
    public static String m45038a(C3957e.b bVar) {
        try {
            switch (AnonymousClass1.f52265a[bVar.ordinal()]) {
                case 1:
                    return C13977r8.f102826b;
                case 2:
                    return "2g";
                case 3:
                    return C13977r8.f102825a;
                case 4:
                    return "4g";
                case 5:
                    return "mobile";
                case 6:
                    return "5g";
                default:
                    return "";
            }
        } catch (Exception unused) {
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m45039b(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isAvailable()) ? false : true;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: c */
    private static C3957e.b m45040c(Context context) {
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null) {
                return C3957e.b.NONE;
            }
            NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
            if (activeNetworkInfo != null && activeNetworkInfo.isAvailable()) {
                int type = activeNetworkInfo.getType();
                if (1 == type) {
                    return C3957e.b.WIFI;
                }
                if (type != 0) {
                    return C3957e.b.MOBILE;
                }
                int networkType = ((TelephonyManager) context.getSystemService("phone")).getNetworkType();
                if (networkType != 3) {
                    if (networkType == 20) {
                        return C3957e.b.MOBILE_5G;
                    }
                    if (networkType != 5 && networkType != 6) {
                        switch (networkType) {
                            case 8:
                            case 9:
                            case 10:
                                break;
                            default:
                                switch (networkType) {
                                    case 12:
                                    case 14:
                                    case 15:
                                        break;
                                    case 13:
                                        return C3957e.b.MOBILE_4G;
                                    default:
                                        return C3957e.b.MOBILE;
                                }
                                break;
                        }
                    }
                }
                return C3957e.b.MOBILE_3G;
            }
            return C3957e.b.NONE;
        } catch (Throwable unused) {
            return C3957e.b.MOBILE;
        }
    }
}
