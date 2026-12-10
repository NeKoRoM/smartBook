package org.apache.commons.lang3.text;

import java.util.Arrays;
import org.apache.commons.lang3.ArraySorter;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class StrMatcher {

    /* JADX INFO: renamed from: a */
    private static final StrMatcher f185733a = new CharMatcher(',');

    /* JADX INFO: renamed from: b */
    private static final StrMatcher f185734b = new CharMatcher('\t');

    /* JADX INFO: renamed from: c */
    private static final StrMatcher f185735c = new CharMatcher(' ');

    /* JADX INFO: renamed from: d */
    private static final StrMatcher f185736d = new CharSetMatcher(" \t\n\r\f".toCharArray());

    /* JADX INFO: renamed from: e */
    private static final StrMatcher f185737e = new TrimMatcher();

    /* JADX INFO: renamed from: f */
    private static final StrMatcher f185738f = new CharMatcher('\'');

    /* JADX INFO: renamed from: g */
    private static final StrMatcher f185739g = new CharMatcher('\"');

    /* JADX INFO: renamed from: h */
    private static final StrMatcher f185740h = new CharSetMatcher("'\"".toCharArray());

    /* JADX INFO: renamed from: i */
    private static final StrMatcher f185741i = new NoMatcher();

    /* JADX INFO: loaded from: classes14.dex */
    static final class CharMatcher extends StrMatcher {

        /* JADX INFO: renamed from: j */
        private final char f185742j;

        CharMatcher(char c3) {
            this.f185742j = c3;
        }

        @Override // org.apache.commons.lang3.text.StrMatcher
        /* JADX INFO: renamed from: d */
        public int mo163461d(char[] cArr, int i3, int i4, int i5) {
            return this.f185742j == cArr[i3] ? 1 : 0;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    static final class CharSetMatcher extends StrMatcher {

        /* JADX INFO: renamed from: j */
        private final char[] f185743j;

        CharSetMatcher(char[] cArr) {
            this.f185743j = ArraySorter.m163007a((char[]) cArr.clone());
        }

        @Override // org.apache.commons.lang3.text.StrMatcher
        /* JADX INFO: renamed from: d */
        public int mo163461d(char[] cArr, int i3, int i4, int i5) {
            return Arrays.binarySearch(this.f185743j, cArr[i3]) >= 0 ? 1 : 0;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class NoMatcher extends StrMatcher {
        NoMatcher() {
        }

        @Override // org.apache.commons.lang3.text.StrMatcher
        /* JADX INFO: renamed from: d */
        public int mo163461d(char[] cArr, int i3, int i4, int i5) {
            return 0;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    static final class StringMatcher extends StrMatcher {

        /* JADX INFO: renamed from: j */
        private final char[] f185744j;

        StringMatcher(String str) {
            this.f185744j = str.toCharArray();
        }

        @Override // org.apache.commons.lang3.text.StrMatcher
        /* JADX INFO: renamed from: d */
        public int mo163461d(char[] cArr, int i3, int i4, int i5) {
            int length = this.f185744j.length;
            if (i3 + length > i5) {
                return 0;
            }
            int i6 = 0;
            while (true) {
                char[] cArr2 = this.f185744j;
                if (i6 >= cArr2.length) {
                    return length;
                }
                if (cArr2[i6] != cArr[i3]) {
                    return 0;
                }
                i6++;
                i3++;
            }
        }

        public String toString() {
            return super.toString() + ' ' + Arrays.toString(this.f185744j);
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    static final class TrimMatcher extends StrMatcher {
        TrimMatcher() {
        }

        @Override // org.apache.commons.lang3.text.StrMatcher
        /* JADX INFO: renamed from: d */
        public int mo163461d(char[] cArr, int i3, int i4, int i5) {
            return cArr[i3] <= ' ' ? 1 : 0;
        }
    }

    protected StrMatcher() {
    }

    /* JADX INFO: renamed from: a */
    public static StrMatcher m163453a() {
        return f185733a;
    }

    /* JADX INFO: renamed from: b */
    public static StrMatcher m163454b() {
        return f185739g;
    }

    /* JADX INFO: renamed from: e */
    public static StrMatcher m163455e() {
        return f185741i;
    }

    /* JADX INFO: renamed from: f */
    public static StrMatcher m163456f() {
        return f185736d;
    }

    /* JADX INFO: renamed from: g */
    public static StrMatcher m163457g(String str) {
        return StringUtils.m163097g(str) ? f185741i : new StringMatcher(str);
    }

    /* JADX INFO: renamed from: h */
    public static StrMatcher m163458h() {
        return f185734b;
    }

    /* JADX INFO: renamed from: i */
    public static StrMatcher m163459i() {
        return f185737e;
    }

    /* JADX INFO: renamed from: c */
    public int m163460c(char[] cArr, int i3) {
        return mo163461d(cArr, i3, 0, cArr.length);
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo163461d(char[] cArr, int i3, int i4, int i5);
}
