package androidx.core.os;

import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import com.json.C14170v8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
final class LocaleListCompatWrapper implements LocaleListInterface {

    /* JADX INFO: renamed from: c */
    private static final Locale[] f35692c = new Locale[0];

    /* JADX INFO: renamed from: d */
    private static final Locale f35693d = new Locale("en", "XA");

    /* JADX INFO: renamed from: e */
    private static final Locale f35694e = new Locale("ar", "XB");

    /* JADX INFO: renamed from: f */
    private static final Locale f35695f = LocaleListCompat.m27438b("en-Latn");

    /* JADX INFO: renamed from: a */
    private final Locale[] f35696a;

    /* JADX INFO: renamed from: b */
    private final String f35697b;

    /* JADX INFO: loaded from: classes13.dex */
    @RequiresApi
    static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static String m27455a(Locale locale) {
            return locale.getScript();
        }
    }

    LocaleListCompatWrapper(Locale... localeArr) {
        if (localeArr.length == 0) {
            this.f35696a = f35692c;
            this.f35697b = "";
            return;
        }
        ArrayList arrayList = new ArrayList();
        HashSet hashSet = new HashSet();
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < localeArr.length; i3++) {
            Locale locale = localeArr[i3];
            if (locale == null) {
                throw new NullPointerException("list[" + i3 + "] is null");
            }
            if (!hashSet.contains(locale)) {
                Locale locale2 = (Locale) locale.clone();
                arrayList.add(locale2);
                m27453b(sb, locale2);
                if (i3 < localeArr.length - 1) {
                    sb.append(',');
                }
                hashSet.add(locale2);
            }
        }
        this.f35696a = (Locale[]) arrayList.toArray(new Locale[0]);
        this.f35697b = sb.toString();
    }

    /* JADX INFO: renamed from: b */
    static void m27453b(StringBuilder sb, Locale locale) {
        sb.append(locale.getLanguage());
        String country = locale.getCountry();
        if (country == null || country.isEmpty()) {
            return;
        }
        sb.append('-');
        sb.append(locale.getCountry());
    }

    @Override // androidx.core.os.LocaleListInterface
    /* JADX INFO: renamed from: a */
    public String mo27454a() {
        return this.f35697b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LocaleListCompatWrapper)) {
            return false;
        }
        Locale[] localeArr = ((LocaleListCompatWrapper) obj).f35696a;
        if (this.f35696a.length != localeArr.length) {
            return false;
        }
        int i3 = 0;
        while (true) {
            Locale[] localeArr2 = this.f35696a;
            if (i3 >= localeArr2.length) {
                return true;
            }
            if (!localeArr2[i3].equals(localeArr[i3])) {
                return false;
            }
            i3++;
        }
    }

    @Override // androidx.core.os.LocaleListInterface
    public Locale get(int i3) {
        if (i3 >= 0) {
            Locale[] localeArr = this.f35696a;
            if (i3 < localeArr.length) {
                return localeArr[i3];
            }
        }
        return null;
    }

    @Override // androidx.core.os.LocaleListInterface
    public Object getLocaleList() {
        return null;
    }

    public int hashCode() {
        int iHashCode = 1;
        for (Locale locale : this.f35696a) {
            iHashCode = (iHashCode * 31) + locale.hashCode();
        }
        return iHashCode;
    }

    @Override // androidx.core.os.LocaleListInterface
    public boolean isEmpty() {
        return this.f35696a.length == 0;
    }

    @Override // androidx.core.os.LocaleListInterface
    public int size() {
        return this.f35696a.length;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(C14170v8.i.f104246d);
        int i3 = 0;
        while (true) {
            Locale[] localeArr = this.f35696a;
            if (i3 >= localeArr.length) {
                sb.append(C14170v8.i.f104248e);
                return sb.toString();
            }
            sb.append(localeArr[i3]);
            if (i3 < this.f35696a.length - 1) {
                sb.append(',');
            }
            i3++;
        }
    }
}
