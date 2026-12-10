package org.apache.commons.lang3.time;

import java.text.Format;
import java.util.Arrays;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.apache.commons.lang3.LocaleUtils;
import org.apache.commons.lang3.Validate;

/* JADX INFO: loaded from: classes5.dex */
abstract class FormatCache<F extends Format> {

    /* JADX INFO: renamed from: b */
    private static final ConcurrentMap f185899b = new ConcurrentHashMap(7);

    /* JADX INFO: renamed from: a */
    private final ConcurrentMap f185900a = new ConcurrentHashMap(7);

    /* JADX INFO: loaded from: classes3.dex */
    private static final class ArrayKey {

        /* JADX INFO: renamed from: a */
        private final Object[] f185901a;

        /* JADX INFO: renamed from: b */
        private final int f185902b;

        ArrayKey(Object... objArr) {
            this.f185901a = objArr;
            this.f185902b = m163583a(objArr);
        }

        /* JADX INFO: renamed from: a */
        private static int m163583a(Object[] objArr) {
            return 31 + Arrays.hashCode(objArr);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && ArrayKey.class == obj.getClass()) {
                return Arrays.deepEquals(this.f185901a, ((ArrayKey) obj).f185901a);
            }
            return false;
        }

        public int hashCode() {
            return this.f185902b;
        }
    }

    FormatCache() {
    }

    /* JADX INFO: renamed from: a */
    protected abstract Format mo163522a(String str, TimeZone timeZone, Locale locale);

    /* JADX INFO: renamed from: b */
    public Format m163582b(String str, TimeZone timeZone, Locale locale) {
        Validate.m163128p(str, "pattern", new Object[0]);
        if (timeZone == null) {
            timeZone = TimeZone.getDefault();
        }
        Locale localeM163077a = LocaleUtils.m163077a(locale);
        ArrayKey arrayKey = new ArrayKey(str, timeZone, localeM163077a);
        Format format = (Format) this.f185900a.get(arrayKey);
        if (format != null) {
            return format;
        }
        Format formatMo163522a = mo163522a(str, timeZone, localeM163077a);
        Format format2 = (Format) this.f185900a.putIfAbsent(arrayKey, formatMo163522a);
        return format2 != null ? format2 : formatMo163522a;
    }
}
