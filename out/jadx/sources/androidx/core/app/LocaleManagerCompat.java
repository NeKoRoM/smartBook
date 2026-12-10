package androidx.core.app;

import android.app.LocaleManager;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.os.LocaleListCompat;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class LocaleManagerCompat {

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m26451a(Locale locale) {
            return locale.toLanguageTag();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static LocaleListCompat m26452a(Configuration configuration) {
            return LocaleListCompat.m27439c(configuration.getLocales().toLanguageTags());
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @RequiresApi
    static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static LocaleList m26453a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static LocaleList m26454b(Object obj) {
            return ((LocaleManager) obj).getSystemLocales();
        }
    }

    /* JADX INFO: renamed from: a */
    public static LocaleListCompat m26449a(Context context) {
        if (Build.VERSION.SDK_INT < 33) {
            return LocaleListCompat.m27439c(AppLocalesStorageHelper.m26403a(context));
        }
        Object objM26450b = m26450b(context);
        return objM26450b != null ? LocaleListCompat.m27441j(Api33Impl.m26453a(objM26450b)) : LocaleListCompat.m27440e();
    }

    /* JADX INFO: renamed from: b */
    private static Object m26450b(Context context) {
        return context.getSystemService(CommonUrlParts.LOCALE);
    }
}
