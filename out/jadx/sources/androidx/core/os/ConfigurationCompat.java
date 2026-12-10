package androidx.core.os;

import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;

/* JADX INFO: loaded from: classes14.dex */
public final class ConfigurationCompat {

    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static LocaleList m27429a(Configuration configuration) {
            return configuration.getLocales();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m27430b(@NonNull Configuration configuration, @NonNull LocaleListCompat localeListCompat) {
            configuration.setLocales((LocaleList) localeListCompat.m27446i());
        }
    }

    /* JADX INFO: renamed from: a */
    public static LocaleListCompat m27427a(Configuration configuration) {
        return Build.VERSION.SDK_INT >= 24 ? LocaleListCompat.m27441j(Api24Impl.m27429a(configuration)) : LocaleListCompat.m27437a(configuration.locale);
    }

    /* JADX INFO: renamed from: b */
    public static void m27428b(Configuration configuration, LocaleListCompat localeListCompat) {
        if (Build.VERSION.SDK_INT >= 24) {
            Api24Impl.m27430b(configuration, localeListCompat);
        } else {
            if (localeListCompat.m27443f()) {
                return;
            }
            configuration.setLocale(localeListCompat.m27442d(0));
        }
    }
}
