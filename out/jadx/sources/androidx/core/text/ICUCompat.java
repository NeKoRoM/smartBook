package androidx.core.text;

import android.icu.util.ULocale;
import android.os.Build;
import android.util.Log;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes8.dex */
public final class ICUCompat {

    /* JADX INFO: renamed from: a */
    private static Method f35790a;

    /* JADX INFO: loaded from: classes14.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m27581a(Locale locale) {
            return locale.getScript();
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static ULocale m27582a(Object obj) {
            return ULocale.addLikelySubtags((ULocale) obj);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static ULocale m27583b(Locale locale) {
            return ULocale.forLocale(locale);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static String m27584c(Object obj) {
            return ((ULocale) obj).getScript();
        }
    }

    static {
        if (Build.VERSION.SDK_INT < 24) {
            try {
                f35790a = Class.forName("libcore.icu.ICU").getMethod("addLikelySubtags", Locale.class);
            } catch (Exception e3) {
                throw new IllegalStateException(e3);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m27580a(Locale locale) {
        if (Build.VERSION.SDK_INT >= 24) {
            return Api24Impl.m27584c(Api24Impl.m27582a(Api24Impl.m27583b(locale)));
        }
        try {
            return Api21Impl.m27581a((Locale) f35790a.invoke(null, locale));
        } catch (IllegalAccessException e3) {
            Log.w("ICUCompat", e3);
            return Api21Impl.m27581a(locale);
        } catch (InvocationTargetException e4) {
            Log.w("ICUCompat", e4);
            return Api21Impl.m27581a(locale);
        }
    }
}
