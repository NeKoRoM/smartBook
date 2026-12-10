package io.appmetrica.analytics.impl;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.AndroidUtils;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import java.util.Locale;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.Yd */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC23922Yd {

    /* JADX INFO: renamed from: a */
    public static final SafePackageManager f164209a = new SafePackageManager();

    /* JADX INFO: renamed from: b */
    public static final C23802Td f164210b = new C23802Td();

    /* JADX INFO: renamed from: c */
    public static final C23826Ud f164211c = new C23826Ud();

    /* JADX INFO: renamed from: d */
    public static final C23850Vd f164212d = new C23850Vd(2);

    /* JADX INFO: renamed from: a */
    public static EnumC23898Xd m144786a(ConnectivityManager connectivityManager) {
        NetworkInfo networkInfo;
        EnumC23898Xd enumC23898Xd = EnumC23898Xd.UNDEFINED;
        Network activeNetwork = connectivityManager.getActiveNetwork();
        if (!AndroidUtils.isApiAchieved(29) ? activeNetwork != null && ((networkInfo = connectivityManager.getNetworkInfo(activeNetwork)) == null || networkInfo.isConnected()) : activeNetwork != null) {
            return EnumC23898Xd.OFFLINE;
        }
        NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork);
        if (networkCapabilities == null) {
            return enumC23898Xd;
        }
        for (Integer num : f164211c.f165471a.keySet()) {
            if (networkCapabilities.hasTransport(num.intValue())) {
                return (EnumC23898Xd) f164211c.m145616a(num);
            }
        }
        return enumC23898Xd;
    }

    /* JADX INFO: renamed from: a */
    public static String m144787a(Locale locale) {
        String language = locale.getLanguage();
        String country = locale.getCountry();
        StringBuilder sb = new StringBuilder(language);
        String script = locale.getScript();
        if (!TextUtils.isEmpty(script)) {
            sb.append('-');
            sb.append(script);
        }
        if (!TextUtils.isEmpty(country)) {
            sb.append('_');
            sb.append(country);
        }
        return sb.toString();
    }
}
