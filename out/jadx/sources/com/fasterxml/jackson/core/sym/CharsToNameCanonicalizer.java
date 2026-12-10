package com.fasterxml.jackson.core.sym;

import androidx.compose.animation.core.AbstractC0565k;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.InternCache;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.BitSet;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes7.dex */
public final class CharsToNameCanonicalizer {

    /* JADX INFO: renamed from: a */
    protected final CharsToNameCanonicalizer f69877a;

    /* JADX INFO: renamed from: b */
    protected final AtomicReference f69878b;

    /* JADX INFO: renamed from: c */
    protected final int f69879c;

    /* JADX INFO: renamed from: d */
    protected final int f69880d;

    /* JADX INFO: renamed from: e */
    protected boolean f69881e;

    /* JADX INFO: renamed from: f */
    protected String[] f69882f;

    /* JADX INFO: renamed from: g */
    protected Bucket[] f69883g;

    /* JADX INFO: renamed from: h */
    protected int f69884h;

    /* JADX INFO: renamed from: i */
    protected int f69885i;

    /* JADX INFO: renamed from: j */
    protected int f69886j;

    /* JADX INFO: renamed from: k */
    protected int f69887k;

    /* JADX INFO: renamed from: l */
    protected boolean f69888l;

    /* JADX INFO: renamed from: m */
    protected BitSet f69889m;

    static final class Bucket {

        /* JADX INFO: renamed from: a */
        public final String f69890a;

        /* JADX INFO: renamed from: b */
        public final Bucket f69891b;

        /* JADX INFO: renamed from: c */
        public final int f69892c;

        public Bucket(String str, Bucket bucket) {
            this.f69890a = str;
            this.f69891b = bucket;
            this.f69892c = bucket != null ? 1 + bucket.f69892c : 1;
        }

        /* JADX INFO: renamed from: a */
        public String m62769a(char[] cArr, int i3, int i4) {
            if (this.f69890a.length() != i4) {
                return null;
            }
            int i5 = 0;
            while (this.f69890a.charAt(i5) == cArr[i3 + i5]) {
                i5++;
                if (i5 >= i4) {
                    return this.f69890a;
                }
            }
            return null;
        }
    }

    private static final class TableInfo {

        /* JADX INFO: renamed from: a */
        final int f69893a;

        /* JADX INFO: renamed from: b */
        final int f69894b;

        /* JADX INFO: renamed from: c */
        final String[] f69895c;

        /* JADX INFO: renamed from: d */
        final Bucket[] f69896d;

        public TableInfo(int i3, int i4, String[] strArr, Bucket[] bucketArr) {
            this.f69893a = i3;
            this.f69894b = i4;
            this.f69895c = strArr;
            this.f69896d = bucketArr;
        }

        public TableInfo(CharsToNameCanonicalizer charsToNameCanonicalizer) {
            this.f69893a = charsToNameCanonicalizer.f69884h;
            this.f69894b = charsToNameCanonicalizer.f69887k;
            this.f69895c = charsToNameCanonicalizer.f69882f;
            this.f69896d = charsToNameCanonicalizer.f69883g;
        }

        /* JADX INFO: renamed from: a */
        public static TableInfo m62770a(int i3) {
            return new TableInfo(0, 0, new String[i3], new Bucket[i3 >> 1]);
        }
    }

    private CharsToNameCanonicalizer(int i3) {
        this.f69877a = null;
        this.f69879c = i3;
        this.f69881e = true;
        this.f69880d = -1;
        this.f69888l = false;
        this.f69887k = 0;
        this.f69878b = new AtomicReference(TableInfo.m62770a(64));
    }

    private CharsToNameCanonicalizer(CharsToNameCanonicalizer charsToNameCanonicalizer, int i3, int i4, TableInfo tableInfo) {
        this.f69877a = charsToNameCanonicalizer;
        this.f69879c = i4;
        this.f69878b = null;
        this.f69880d = i3;
        this.f69881e = JsonFactory.Feature.CANONICALIZE_FIELD_NAMES.m61900d(i3);
        String[] strArr = tableInfo.f69895c;
        this.f69882f = strArr;
        this.f69883g = tableInfo.f69896d;
        this.f69884h = tableInfo.f69893a;
        this.f69887k = tableInfo.f69894b;
        int length = strArr.length;
        this.f69885i = m62754f(length);
        this.f69886j = length - 1;
        this.f69888l = true;
    }

    /* JADX INFO: renamed from: a */
    private String m62751a(char[] cArr, int i3, int i4, int i5, int i6) {
        if (this.f69888l) {
            m62755i();
            this.f69888l = false;
        } else if (this.f69884h >= this.f69885i) {
            m62759q();
            i6 = m62760d(m62763h(cArr, i3, i4));
        }
        String str = new String(cArr, i3, i4);
        if (JsonFactory.Feature.INTERN_FIELD_NAMES.m61900d(this.f69880d)) {
            str = InternCache.f69942c.m62805a(str);
        }
        this.f69884h++;
        String[] strArr = this.f69882f;
        if (strArr[i6] == null) {
            strArr[i6] = str;
        } else {
            int i7 = i6 >> 1;
            Bucket bucket = new Bucket(str, this.f69883g[i7]);
            int i8 = bucket.f69892c;
            if (i8 > 150) {
                m62753c(i7, bucket, i6);
            } else {
                this.f69883g[i7] = bucket;
                this.f69887k = Math.max(i8, this.f69887k);
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    private String m62752b(char[] cArr, int i3, int i4, Bucket bucket) {
        while (bucket != null) {
            String strM62769a = bucket.m62769a(cArr, i3, i4);
            if (strM62769a != null) {
                return strM62769a;
            }
            bucket = bucket.f69891b;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    private void m62753c(int i3, Bucket bucket, int i4) {
        BitSet bitSet = this.f69889m;
        if (bitSet == null) {
            BitSet bitSet2 = new BitSet();
            this.f69889m = bitSet2;
            bitSet2.set(i3);
        } else if (bitSet.get(i3)) {
            if (JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.m61900d(this.f69880d)) {
                m62761e(IronSourceConstants.REWARDED_VIDEO_DAILY_CAPPED);
            }
            this.f69881e = false;
        } else {
            this.f69889m.set(i3);
        }
        this.f69882f[i4] = bucket.f69890a;
        this.f69883g[i3] = null;
        this.f69884h -= bucket.f69892c;
        this.f69887k = -1;
    }

    /* JADX INFO: renamed from: f */
    private static int m62754f(int i3) {
        return i3 - (i3 >> 2);
    }

    /* JADX INFO: renamed from: i */
    private void m62755i() {
        String[] strArr = this.f69882f;
        this.f69882f = (String[]) Arrays.copyOf(strArr, strArr.length);
        Bucket[] bucketArr = this.f69883g;
        this.f69883g = (Bucket[]) Arrays.copyOf(bucketArr, bucketArr.length);
    }

    /* JADX INFO: renamed from: j */
    public static CharsToNameCanonicalizer m62756j() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return m62757k((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    /* JADX INFO: renamed from: k */
    protected static CharsToNameCanonicalizer m62757k(int i3) {
        return new CharsToNameCanonicalizer(i3);
    }

    /* JADX INFO: renamed from: p */
    private void m62758p(TableInfo tableInfo) {
        int i3 = tableInfo.f69893a;
        TableInfo tableInfo2 = (TableInfo) this.f69878b.get();
        if (i3 == tableInfo2.f69893a) {
            return;
        }
        if (i3 > 12000) {
            tableInfo = TableInfo.m62770a(64);
        }
        AbstractC0565k.m3758a(this.f69878b, tableInfo2, tableInfo);
    }

    /* JADX INFO: renamed from: q */
    private void m62759q() {
        String[] strArr = this.f69882f;
        int length = strArr.length;
        int i3 = length + length;
        if (i3 > 65536) {
            this.f69884h = 0;
            this.f69881e = false;
            this.f69882f = new String[64];
            this.f69883g = new Bucket[32];
            this.f69886j = 63;
            this.f69888l = false;
            return;
        }
        Bucket[] bucketArr = this.f69883g;
        this.f69882f = new String[i3];
        this.f69883g = new Bucket[i3 >> 1];
        this.f69886j = i3 - 1;
        this.f69885i = m62754f(i3);
        int i4 = 0;
        int iMax = 0;
        for (String str : strArr) {
            if (str != null) {
                i4++;
                int iM62760d = m62760d(m62762g(str));
                String[] strArr2 = this.f69882f;
                if (strArr2[iM62760d] == null) {
                    strArr2[iM62760d] = str;
                } else {
                    int i5 = iM62760d >> 1;
                    Bucket bucket = new Bucket(str, this.f69883g[i5]);
                    this.f69883g[i5] = bucket;
                    iMax = Math.max(iMax, bucket.f69892c);
                }
            }
        }
        int i6 = length >> 1;
        for (int i7 = 0; i7 < i6; i7++) {
            for (Bucket bucket2 = bucketArr[i7]; bucket2 != null; bucket2 = bucket2.f69891b) {
                i4++;
                String str2 = bucket2.f69890a;
                int iM62760d2 = m62760d(m62762g(str2));
                String[] strArr3 = this.f69882f;
                if (strArr3[iM62760d2] == null) {
                    strArr3[iM62760d2] = str2;
                } else {
                    int i8 = iM62760d2 >> 1;
                    Bucket bucket3 = new Bucket(str2, this.f69883g[i8]);
                    this.f69883g[i8] = bucket3;
                    iMax = Math.max(iMax, bucket3.f69892c);
                }
            }
        }
        this.f69887k = iMax;
        this.f69889m = null;
        if (i4 != this.f69884h) {
            throw new IllegalStateException(String.format("Internal error on SymbolTable.rehash(): had %d entries; now have %d", Integer.valueOf(this.f69884h), Integer.valueOf(i4)));
        }
    }

    /* JADX INFO: renamed from: d */
    public int m62760d(int i3) {
        int i4 = i3 + (i3 >>> 15);
        int i5 = i4 ^ (i4 << 7);
        return (i5 + (i5 >>> 3)) & this.f69886j;
    }

    /* JADX INFO: renamed from: e */
    protected void m62761e(int i3) {
        throw new IllegalStateException("Longest collision chain in symbol table (of size " + this.f69884h + ") now exceeds maximum, " + i3 + " -- suspect a DoS attack based on hash collisions");
    }

    /* JADX INFO: renamed from: g */
    public int m62762g(String str) {
        int length = str.length();
        int iCharAt = this.f69879c;
        for (int i3 = 0; i3 < length; i3++) {
            iCharAt = (iCharAt * 33) + str.charAt(i3);
        }
        if (iCharAt == 0) {
            return 1;
        }
        return iCharAt;
    }

    /* JADX INFO: renamed from: h */
    public int m62763h(char[] cArr, int i3, int i4) {
        int i5 = this.f69879c;
        int i6 = i4 + i3;
        while (i3 < i6) {
            i5 = (i5 * 33) + cArr[i3];
            i3++;
        }
        if (i5 == 0) {
            return 1;
        }
        return i5;
    }

    /* JADX INFO: renamed from: l */
    public String m62764l(char[] cArr, int i3, int i4, int i5) {
        if (i4 < 1) {
            return "";
        }
        if (!this.f69881e) {
            return new String(cArr, i3, i4);
        }
        int iM62760d = m62760d(i5);
        String str = this.f69882f[iM62760d];
        if (str != null) {
            if (str.length() == i4) {
                int i6 = 0;
                while (str.charAt(i6) == cArr[i3 + i6]) {
                    i6++;
                    if (i6 == i4) {
                        return str;
                    }
                }
            }
            Bucket bucket = this.f69883g[iM62760d >> 1];
            if (bucket != null) {
                String strM62769a = bucket.m62769a(cArr, i3, i4);
                if (strM62769a != null) {
                    return strM62769a;
                }
                String strM62752b = m62752b(cArr, i3, i4, bucket.f69891b);
                if (strM62752b != null) {
                    return strM62752b;
                }
            }
        }
        return m62751a(cArr, i3, i4, i5, iM62760d);
    }

    /* JADX INFO: renamed from: m */
    public int m62765m() {
        return this.f69879c;
    }

    /* JADX INFO: renamed from: n */
    public CharsToNameCanonicalizer m62766n(int i3) {
        return new CharsToNameCanonicalizer(this, i3, this.f69879c, (TableInfo) this.f69878b.get());
    }

    /* JADX INFO: renamed from: o */
    public boolean m62767o() {
        return !this.f69888l;
    }

    /* JADX INFO: renamed from: r */
    public void m62768r() {
        CharsToNameCanonicalizer charsToNameCanonicalizer;
        if (m62767o() && (charsToNameCanonicalizer = this.f69877a) != null && this.f69881e) {
            charsToNameCanonicalizer.m62758p(new TableInfo(this));
            this.f69888l = true;
        }
    }
}
