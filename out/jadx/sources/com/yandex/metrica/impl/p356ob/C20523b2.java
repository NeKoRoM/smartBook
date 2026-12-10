package com.yandex.metrica.impl.p356ob;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Point;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.metrica.EnumC19811e;
import java.util.Locale;

/* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b2 */
/* JADX INFO: loaded from: classes8.dex */
public final class C20523b2 {

    /* JADX INFO: renamed from: a */
    private static final C20416Wn f147036a = new C20416Wn();

    /* JADX INFO: renamed from: b */
    private static final C19991Fm<Integer, d> f147037b;

    /* JADX INFO: renamed from: c */
    @TargetApi(23)
    private static final C19991Fm<Integer, d> f147038c;

    /* JADX INFO: renamed from: d */
    private static final C19991Fm<d, Integer> f147039d;

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b2$a */
    class a extends C19991Fm<Integer, d> {
        a(d dVar) {
            super(dVar);
            m130321a(1, d.WIFI);
            m130321a(0, d.CELL);
            m130321a(7, d.BLUETOOTH);
            m130321a(9, d.ETHERNET);
            m130321a(4, d.MOBILE_DUN);
            m130321a(5, d.MOBILE_HIPRI);
            m130321a(2, d.MOBILE_MMS);
            m130321a(3, d.MOBILE_SUPL);
            m130321a(6, d.WIMAX);
            if (C20345U2.m131417a(21)) {
                m130321a(17, d.VPN);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b2$b */
    class b extends C19991Fm<Integer, d> {
        b(d dVar) {
            super(dVar);
            m130321a(1, d.WIFI);
            m130321a(0, d.CELL);
            m130321a(3, d.ETHERNET);
            m130321a(2, d.BLUETOOTH);
            m130321a(4, d.VPN);
            if (C20345U2.m131417a(27)) {
                m130321a(6, d.LOWPAN);
            }
            if (C20345U2.m131417a(26)) {
                m130321a(5, d.WIFI_AWARE);
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b2$c */
    /* JADX INFO: loaded from: classes9.dex */
    class c extends C19991Fm<d, Integer> {
        c(Integer num) {
            super(num);
            m130321a(d.CELL, 0);
            m130321a(d.WIFI, 1);
            m130321a(d.BLUETOOTH, 3);
            m130321a(d.ETHERNET, 4);
            m130321a(d.MOBILE_DUN, 5);
            m130321a(d.MOBILE_HIPRI, 6);
            m130321a(d.MOBILE_MMS, 7);
            m130321a(d.MOBILE_SUPL, 8);
            m130321a(d.VPN, 9);
            m130321a(d.WIMAX, 10);
            m130321a(d.LOWPAN, 11);
            m130321a(d.WIFI_AWARE, 12);
        }
    }

    /* JADX INFO: renamed from: com.yandex.metrica.impl.ob.b2$d */
    /* JADX INFO: loaded from: classes2.dex */
    public enum d {
        WIFI,
        CELL,
        ETHERNET,
        BLUETOOTH,
        VPN,
        LOWPAN,
        WIFI_AWARE,
        MOBILE_DUN,
        MOBILE_HIPRI,
        MOBILE_MMS,
        MOBILE_SUPL,
        WIMAX,
        OFFLINE,
        UNDEFINED
    }

    static {
        d dVar = d.UNDEFINED;
        f147037b = new a(dVar);
        f147038c = new b(dVar);
        f147039d = new c(2);
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static EnumC19811e m131837a(@NonNull Context context, @NonNull Point point) {
        float f3;
        try {
            f3 = context.getResources().getDisplayMetrics().density;
        } catch (Throwable unused) {
            f3 = 0.0f;
        }
        if (f3 == 0.0f) {
            return EnumC19811e.PHONE;
        }
        float f4 = point.x;
        float f5 = point.y;
        float fMin = Math.min(f4 / f3, f5 / f3);
        float f6 = f3 * 160.0f;
        float f7 = f4 / f6;
        float f8 = f5 / f6;
        double dSqrt = Math.sqrt((f7 * f7) + (f8 * f8));
        if (dSqrt < 15.0d || f147036a.m131578a(context, "android.hardware.touchscreen")) {
            return (dSqrt >= 7.0d || fMin >= 600.0f) ? EnumC19811e.TABLET : EnumC19811e.PHONE;
        }
        return EnumC19811e.TV;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static d m131838a(@NonNull Context context) {
        d dVarM131839a;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        d dVar = d.UNDEFINED;
        if (connectivityManager != null) {
            try {
                dVarM131839a = C20345U2.m131417a(23) ? m131839a(connectivityManager) : m131843b(connectivityManager);
            } catch (Throwable unused) {
                dVarM131839a = null;
            }
        } else {
            dVarM131839a = null;
        }
        return dVarM131839a == null ? dVar : dVarM131839a;
    }

    /* JADX INFO: renamed from: a */
    static d m131839a(ConnectivityManager connectivityManager) {
        d dVar = d.UNDEFINED;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (m131841a(connectivityManager, activeNetwork)) {
            return d.OFFLINE;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return dVar;
        }
        for (Integer num : f147038c.m130320a()) {
            if (networkCapabilities.hasTransport(num.intValue())) {
                return f147038c.m130319a(num);
            }
        }
        return dVar;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public static String m131840a(@NonNull Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        StringBuilder sb = new StringBuilder(language);
        if (C20345U2.m131417a(21)) {
            String script = locale.getScript();
            if (!TextUtils.isEmpty(script)) {
                sb.append('-');
                sb.append(script);
            }
        }
        if (!TextUtils.isEmpty(country)) {
            sb.append('_');
            sb.append(country);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    private static boolean m131841a(@NonNull ConnectivityManager connectivityManager, @Nullable Network network) {
        NetworkInfo networkInfo;
        if (C20345U2.m131417a(29)) {
            return network == null;
        }
        return network == null || !((networkInfo = connectivityManager.getNetworkInfo(network)) == null || networkInfo.isConnected());
    }

    /* JADX INFO: renamed from: b */
    public static int m131842b(@NonNull Context context) {
        return f147039d.m130319a(m131838a(context)).intValue();
    }

    /* JADX INFO: renamed from: b */
    static d m131843b(ConnectivityManager connectivityManager) {
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        return (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) ? d.OFFLINE : f147037b.m130319a(Integer.valueOf(activeNetworkInfo.getType()));
    }
}
