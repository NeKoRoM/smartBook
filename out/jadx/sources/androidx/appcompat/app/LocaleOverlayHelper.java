package androidx.appcompat.app;

import androidx.annotation.RequiresApi;
import androidx.core.os.LocaleListCompat;
import java.util.LinkedHashSet;
import java.util.Locale;

/* JADX INFO: loaded from: classes9.dex */
@RequiresApi
final class LocaleOverlayHelper {
    /* JADX INFO: renamed from: a */
    private static LocaleListCompat m803a(LocaleListCompat localeListCompat, LocaleListCompat localeListCompat2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i3 = 0;
        while (i3 < localeListCompat.m27444g() + localeListCompat2.m27444g()) {
            Locale localeM27442d = i3 < localeListCompat.m27444g() ? localeListCompat.m27442d(i3) : localeListCompat2.m27442d(i3 - localeListCompat.m27444g());
            if (localeM27442d != null) {
                linkedHashSet.add(localeM27442d);
            }
            i3++;
        }
        return LocaleListCompat.m27437a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    /* JADX INFO: renamed from: b */
    static LocaleListCompat m804b(LocaleListCompat localeListCompat, LocaleListCompat localeListCompat2) {
        return (localeListCompat == null || localeListCompat.m27443f()) ? LocaleListCompat.m27440e() : m803a(localeListCompat, localeListCompat2);
    }
}
