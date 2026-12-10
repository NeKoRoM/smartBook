package androidx.core.os;

import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.DoNotInline;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.core.text.ICUCompat;
import com.json.C14170v8;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.Locale;

/* JADX INFO: loaded from: classes14.dex */
public final class LocaleListCompat {

    /* JADX INFO: renamed from: b */
    private static final LocaleListCompat f35689b = m27437a(new Locale[0]);

    /* JADX INFO: renamed from: a */
    private final LocaleListInterface f35690a;

    /* JADX INFO: loaded from: classes12.dex */
    @RequiresApi
    static class Api21Impl {

        /* JADX INFO: renamed from: a */
        private static final Locale[] f35691a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        @DoNotInline
        /* JADX INFO: renamed from: a */
        static Locale m27447a(String str) {
            return Locale.forLanguageTag(str);
        }

        /* JADX INFO: renamed from: b */
        private static boolean m27448b(Locale locale) {
            for (Locale locale2 : f35691a) {
                if (locale2.equals(locale)) {
                    return true;
                }
            }
            return false;
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static boolean m27449c(@NonNull Locale locale, @NonNull Locale locale2) {
            if (locale.equals(locale2)) {
                return true;
            }
            if (!locale.getLanguage().equals(locale2.getLanguage()) || m27448b(locale) || m27448b(locale2)) {
                return false;
            }
            String strM27580a = ICUCompat.m27580a(locale);
            if (!strM27580a.isEmpty()) {
                return strM27580a.equals(ICUCompat.m27580a(locale2));
            }
            String country = locale.getCountry();
            return country.isEmpty() || country.equals(locale2.getCountry());
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static LocaleList m27450a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static LocaleList m27451b() {
            return LocaleList.getAdjustedDefault();
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static LocaleList m27452c() {
            return LocaleList.getDefault();
        }
    }

    private LocaleListCompat(LocaleListInterface localeListInterface) {
        this.f35690a = localeListInterface;
    }

    /* JADX INFO: renamed from: a */
    public static LocaleListCompat m27437a(Locale... localeArr) {
        return Build.VERSION.SDK_INT >= 24 ? m27441j(Api24Impl.m27450a(localeArr)) : new LocaleListCompat(new LocaleListCompatWrapper(localeArr));
    }

    /* JADX INFO: renamed from: b */
    static Locale m27438b(String str) {
        if (str.contains("-")) {
            String[] strArrSplit = str.split("-", -1);
            if (strArrSplit.length > 2) {
                return new Locale(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
            }
            if (strArrSplit.length > 1) {
                return new Locale(strArrSplit[0], strArrSplit[1]);
            }
            if (strArrSplit.length == 1) {
                return new Locale(strArrSplit[0]);
            }
        } else {
            if (!str.contains("_")) {
                return new Locale(str);
            }
            String[] strArrSplit2 = str.split("_", -1);
            if (strArrSplit2.length > 2) {
                return new Locale(strArrSplit2[0], strArrSplit2[1], strArrSplit2[2]);
            }
            if (strArrSplit2.length > 1) {
                return new Locale(strArrSplit2[0], strArrSplit2[1]);
            }
            if (strArrSplit2.length == 1) {
                return new Locale(strArrSplit2[0]);
            }
        }
        throw new IllegalArgumentException("Can not parse language tag: [" + str + C14170v8.i.f104248e);
    }

    /* JADX INFO: renamed from: c */
    public static LocaleListCompat m27439c(String str) {
        if (str == null || str.isEmpty()) {
            return m27440e();
        }
        String[] strArrSplit = str.split(StringUtils.COMMA, -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i3 = 0; i3 < length; i3++) {
            localeArr[i3] = Api21Impl.m27447a(strArrSplit[i3]);
        }
        return m27437a(localeArr);
    }

    /* JADX INFO: renamed from: e */
    public static LocaleListCompat m27440e() {
        return f35689b;
    }

    /* JADX INFO: renamed from: j */
    public static LocaleListCompat m27441j(LocaleList localeList) {
        return new LocaleListCompat(new LocaleListPlatformWrapper(localeList));
    }

    /* JADX INFO: renamed from: d */
    public Locale m27442d(int i3) {
        return this.f35690a.get(i3);
    }

    public boolean equals(Object obj) {
        return (obj instanceof LocaleListCompat) && this.f35690a.equals(((LocaleListCompat) obj).f35690a);
    }

    /* JADX INFO: renamed from: f */
    public boolean m27443f() {
        return this.f35690a.isEmpty();
    }

    /* JADX INFO: renamed from: g */
    public int m27444g() {
        return this.f35690a.size();
    }

    /* JADX INFO: renamed from: h */
    public String m27445h() {
        return this.f35690a.mo27454a();
    }

    public int hashCode() {
        return this.f35690a.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public Object m27446i() {
        return this.f35690a.getLocaleList();
    }

    public String toString() {
        return this.f35690a.toString();
    }
}
