package com.fasterxml.jackson.core.sym;

import androidx.compose.animation.core.AbstractC0565k;
import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes4.dex */
public final class ByteQuadsCanonicalizer {

    /* JADX INFO: renamed from: a */
    protected final ByteQuadsCanonicalizer f69855a;

    /* JADX INFO: renamed from: b */
    protected final AtomicReference f69856b;

    /* JADX INFO: renamed from: c */
    protected final int f69857c;

    /* JADX INFO: renamed from: d */
    protected final boolean f69858d;

    /* JADX INFO: renamed from: e */
    protected final boolean f69859e;

    /* JADX INFO: renamed from: f */
    protected int[] f69860f;

    /* JADX INFO: renamed from: g */
    protected int f69861g;

    /* JADX INFO: renamed from: h */
    protected int f69862h;

    /* JADX INFO: renamed from: i */
    protected int f69863i;

    /* JADX INFO: renamed from: j */
    protected int f69864j;

    /* JADX INFO: renamed from: k */
    protected int f69865k;

    /* JADX INFO: renamed from: l */
    protected String[] f69866l;

    /* JADX INFO: renamed from: m */
    protected int f69867m;

    /* JADX INFO: renamed from: n */
    protected int f69868n;

    /* JADX INFO: renamed from: o */
    protected boolean f69869o;

    private static final class TableInfo {

        /* JADX INFO: renamed from: a */
        public final int f69870a;

        /* JADX INFO: renamed from: b */
        public final int f69871b;

        /* JADX INFO: renamed from: c */
        public final int f69872c;

        /* JADX INFO: renamed from: d */
        public final int[] f69873d;

        /* JADX INFO: renamed from: e */
        public final String[] f69874e;

        /* JADX INFO: renamed from: f */
        public final int f69875f;

        /* JADX INFO: renamed from: g */
        public final int f69876g;

        public TableInfo(int i3, int i4, int i5, int[] iArr, String[] strArr, int i6, int i7) {
            this.f69870a = i3;
            this.f69871b = i4;
            this.f69872c = i5;
            this.f69873d = iArr;
            this.f69874e = strArr;
            this.f69875f = i6;
            this.f69876g = i7;
        }

        public TableInfo(ByteQuadsCanonicalizer byteQuadsCanonicalizer) {
            this.f69870a = byteQuadsCanonicalizer.f69861g;
            this.f69871b = byteQuadsCanonicalizer.f69865k;
            this.f69872c = byteQuadsCanonicalizer.f69864j;
            this.f69873d = byteQuadsCanonicalizer.f69860f;
            this.f69874e = byteQuadsCanonicalizer.f69866l;
            this.f69875f = byteQuadsCanonicalizer.f69867m;
            this.f69876g = byteQuadsCanonicalizer.f69868n;
        }

        /* JADX INFO: renamed from: a */
        public static TableInfo m62750a(int i3) {
            int i4 = i3 << 3;
            return new TableInfo(i3, 0, ByteQuadsCanonicalizer.m62718c(i3), new int[i4], new String[i3 << 1], i4 - i3, i4);
        }
    }

    private ByteQuadsCanonicalizer(int i3, int i4) {
        this.f69855a = null;
        this.f69865k = 0;
        this.f69869o = true;
        this.f69857c = i4;
        this.f69858d = false;
        this.f69859e = true;
        int i5 = 16;
        if (i3 < 16) {
            i3 = 16;
        } else if (((i3 - 1) & i3) != 0) {
            while (i5 < i3) {
                i5 += i5;
            }
            i3 = i5;
        }
        this.f69856b = new AtomicReference(TableInfo.m62750a(i3));
    }

    private ByteQuadsCanonicalizer(ByteQuadsCanonicalizer byteQuadsCanonicalizer, int i3, TableInfo tableInfo, boolean z2, boolean z3) {
        this.f69855a = byteQuadsCanonicalizer;
        this.f69857c = i3;
        this.f69858d = z2;
        this.f69859e = z3;
        this.f69856b = null;
        this.f69865k = tableInfo.f69871b;
        int i4 = tableInfo.f69870a;
        this.f69861g = i4;
        int i5 = i4 << 2;
        this.f69862h = i5;
        this.f69863i = i5 + (i5 >> 1);
        this.f69864j = tableInfo.f69872c;
        this.f69860f = tableInfo.f69873d;
        this.f69866l = tableInfo.f69874e;
        this.f69867m = tableInfo.f69875f;
        this.f69868n = tableInfo.f69876g;
        this.f69869o = true;
    }

    /* JADX INFO: renamed from: C */
    private void m62713C(TableInfo tableInfo) {
        int i3 = tableInfo.f69871b;
        TableInfo tableInfo2 = (TableInfo) this.f69856b.get();
        if (i3 == tableInfo2.f69871b) {
            return;
        }
        if (i3 > 6000) {
            tableInfo = TableInfo.m62750a(64);
        }
        AbstractC0565k.m3758a(this.f69856b, tableInfo2, tableInfo);
    }

    /* JADX INFO: renamed from: D */
    private void m62714D(boolean z2) {
        this.f69865k = 0;
        this.f69867m = m62726l();
        this.f69868n = this.f69861g << 3;
        if (z2) {
            Arrays.fill(this.f69860f, 0);
            Arrays.fill(this.f69866l, (Object) null);
        }
    }

    /* JADX INFO: renamed from: F */
    private void m62715F() {
        this.f69869o = false;
        int[] iArr = this.f69860f;
        String[] strArr = this.f69866l;
        int i3 = this.f69861g;
        int i4 = this.f69865k;
        int i5 = i3 + i3;
        int i6 = this.f69867m;
        if (i5 > 65536) {
            m62714D(true);
            return;
        }
        this.f69860f = new int[iArr.length + (i3 << 3)];
        this.f69861g = i5;
        int i7 = i5 << 2;
        this.f69862h = i7;
        this.f69863i = i7 + (i7 >> 1);
        this.f69864j = m62718c(i5);
        this.f69866l = new String[strArr.length << 1];
        m62714D(false);
        int[] iArr2 = new int[16];
        int i8 = 0;
        for (int i9 = 0; i9 < i6; i9 += 4) {
            int i10 = iArr[i9 + 3];
            if (i10 != 0) {
                i8++;
                String str = strArr[i9 >> 2];
                if (i10 == 1) {
                    iArr2[0] = iArr[i9];
                    m62741p(str, iArr2, 1);
                } else if (i10 == 2) {
                    iArr2[0] = iArr[i9];
                    iArr2[1] = iArr[i9 + 1];
                    m62741p(str, iArr2, 2);
                } else if (i10 != 3) {
                    if (i10 > iArr2.length) {
                        iArr2 = new int[i10];
                    }
                    System.arraycopy(iArr, iArr[i9 + 1], iArr2, 0, i10);
                    m62741p(str, iArr2, i10);
                } else {
                    iArr2[0] = iArr[i9];
                    iArr2[1] = iArr[i9 + 1];
                    iArr2[2] = iArr[i9 + 2];
                    m62741p(str, iArr2, 3);
                }
            }
        }
        if (i8 == i4) {
            return;
        }
        throw new IllegalStateException("Failed rehash(): old count=" + i4 + ", copyCount=" + i8);
    }

    /* JADX INFO: renamed from: a */
    private int m62716a(int[] iArr, int i3) {
        int i4 = this.f69868n;
        int i5 = i4 + i3;
        int[] iArr2 = this.f69860f;
        if (i5 > iArr2.length) {
            this.f69860f = Arrays.copyOf(this.f69860f, this.f69860f.length + Math.max(i5 - iArr2.length, Math.min(4096, this.f69861g)));
        }
        System.arraycopy(iArr, 0, this.f69860f, i4, i3);
        this.f69868n += i3;
        return i4;
    }

    /* JADX INFO: renamed from: b */
    private final int m62717b(int i3) {
        return (i3 & (this.f69861g - 1)) << 2;
    }

    /* JADX INFO: renamed from: c */
    static int m62718c(int i3) {
        int i4 = i3 >> 2;
        if (i4 < 64) {
            return 4;
        }
        if (i4 <= 256) {
            return 5;
        }
        return i4 <= 1024 ? 6 : 7;
    }

    /* JADX INFO: renamed from: d */
    private boolean m62719d() {
        if (this.f69865k <= (this.f69861g >> 1)) {
            return false;
        }
        int iM62726l = (this.f69867m - m62726l()) >> 2;
        int i3 = this.f69865k;
        return iM62726l > ((i3 + 1) >> 7) || ((double) i3) > ((double) this.f69861g) * 0.8d;
    }

    /* JADX INFO: renamed from: e */
    private int m62720e(int i3) {
        int iM62717b = m62717b(i3);
        int[] iArr = this.f69860f;
        if (iArr[iM62717b + 3] == 0) {
            return iM62717b;
        }
        if (m62719d()) {
            return m62725k(i3);
        }
        int i4 = this.f69862h + ((iM62717b >> 3) << 2);
        if (iArr[i4 + 3] == 0) {
            return i4;
        }
        int i5 = this.f69863i;
        int i6 = this.f69864j;
        int i7 = i5 + ((iM62717b >> (i6 + 2)) << i6);
        int i8 = (1 << i6) + i7;
        while (i7 < i8) {
            if (iArr[i7 + 3] == 0) {
                return i7;
            }
            i7 += 4;
        }
        int i9 = this.f69867m;
        int i10 = i9 + 4;
        this.f69867m = i10;
        if (i10 < (this.f69861g << 3)) {
            return i9;
        }
        if (this.f69859e) {
            m62740j();
        }
        return m62725k(i3);
    }

    /* JADX INFO: renamed from: f */
    private String m62721f(int i3, int i4) {
        int i5 = this.f69863i;
        int i6 = this.f69864j;
        int i7 = i5 + ((i3 >> (i6 + 2)) << i6);
        int[] iArr = this.f69860f;
        int i8 = (1 << i6) + i7;
        while (i7 < i8) {
            int i9 = iArr[i7 + 3];
            if (i4 == iArr[i7] && 1 == i9) {
                return this.f69866l[i7 >> 2];
            }
            if (i9 == 0) {
                return null;
            }
            i7 += 4;
        }
        for (int iM62726l = m62726l(); iM62726l < this.f69867m; iM62726l += 4) {
            if (i4 == iArr[iM62726l] && 1 == iArr[iM62726l + 3]) {
                return this.f69866l[iM62726l >> 2];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private String m62722g(int i3, int i4, int i5) {
        int i6 = this.f69863i;
        int i7 = this.f69864j;
        int i8 = i6 + ((i3 >> (i7 + 2)) << i7);
        int[] iArr = this.f69860f;
        int i9 = (1 << i7) + i8;
        while (i8 < i9) {
            int i10 = iArr[i8 + 3];
            if (i4 == iArr[i8] && i5 == iArr[i8 + 1] && 2 == i10) {
                return this.f69866l[i8 >> 2];
            }
            if (i10 == 0) {
                return null;
            }
            i8 += 4;
        }
        for (int iM62726l = m62726l(); iM62726l < this.f69867m; iM62726l += 4) {
            if (i4 == iArr[iM62726l] && i5 == iArr[iM62726l + 1] && 2 == iArr[iM62726l + 3]) {
                return this.f69866l[iM62726l >> 2];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: h */
    private String m62723h(int i3, int i4, int i5, int i6) {
        int i7 = this.f69863i;
        int i8 = this.f69864j;
        int i9 = i7 + ((i3 >> (i8 + 2)) << i8);
        int[] iArr = this.f69860f;
        int i10 = (1 << i8) + i9;
        while (i9 < i10) {
            int i11 = iArr[i9 + 3];
            if (i4 == iArr[i9] && i5 == iArr[i9 + 1] && i6 == iArr[i9 + 2] && 3 == i11) {
                return this.f69866l[i9 >> 2];
            }
            if (i11 == 0) {
                return null;
            }
            i9 += 4;
        }
        for (int iM62726l = m62726l(); iM62726l < this.f69867m; iM62726l += 4) {
            if (i4 == iArr[iM62726l] && i5 == iArr[iM62726l + 1] && i6 == iArr[iM62726l + 2] && 3 == iArr[iM62726l + 3]) {
                return this.f69866l[iM62726l >> 2];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private String m62724i(int i3, int i4, int[] iArr, int i5) {
        int i6 = this.f69863i;
        int i7 = this.f69864j;
        int i8 = i6 + ((i3 >> (i7 + 2)) << i7);
        int[] iArr2 = this.f69860f;
        int i9 = (1 << i7) + i8;
        while (i8 < i9) {
            int i10 = iArr2[i8 + 3];
            if (i4 == iArr2[i8] && i5 == i10 && m62727m(iArr, i5, iArr2[i8 + 1])) {
                return this.f69866l[i8 >> 2];
            }
            if (i10 == 0) {
                return null;
            }
            i8 += 4;
        }
        for (int iM62726l = m62726l(); iM62726l < this.f69867m; iM62726l += 4) {
            if (i4 == iArr2[iM62726l] && i5 == iArr2[iM62726l + 3] && m62727m(iArr, i5, iArr2[iM62726l + 1])) {
                return this.f69866l[iM62726l >> 2];
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: k */
    private int m62725k(int i3) {
        m62715F();
        int iM62717b = m62717b(i3);
        int[] iArr = this.f69860f;
        if (iArr[iM62717b + 3] == 0) {
            return iM62717b;
        }
        int i4 = this.f69862h + ((iM62717b >> 3) << 2);
        if (iArr[i4 + 3] == 0) {
            return i4;
        }
        int i5 = this.f69863i;
        int i6 = this.f69864j;
        int i7 = i5 + ((iM62717b >> (i6 + 2)) << i6);
        int i8 = (1 << i6) + i7;
        while (i7 < i8) {
            if (iArr[i7 + 3] == 0) {
                return i7;
            }
            i7 += 4;
        }
        int i9 = this.f69867m;
        this.f69867m = i9 + 4;
        return i9;
    }

    /* JADX INFO: renamed from: l */
    private final int m62726l() {
        int i3 = this.f69861g;
        return (i3 << 3) - i3;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0023 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:0x0024  */
    /* JADX WARN: Code duplicated, block: B:18:0x0031 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:19:0x0032  */
    /* JADX WARN: Code duplicated, block: B:23:0x003f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0040  */
    /* JADX WARN: Code duplicated, block: B:28:0x004d A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x004e  */
    /* JADX WARN: Code duplicated, block: B:31:0x0058 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:32:0x0059  */
    /* JADX WARN: Code duplicated, block: B:34:0x0063 A[ADDED_TO_REGION, RETURN] */
    /* JADX WARN: Code duplicated, block: B:35:0x0064  */
    /* JADX INFO: renamed from: m */
    private boolean m62727m(int[] iArr, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr2 = this.f69860f;
        switch (i3) {
            case 4:
                i5 = 0;
                i9 = i5 + 1;
                i10 = i4 + 1;
                if (iArr[i5] != iArr2[i4]) {
                    return false;
                }
                i11 = i5 + 2;
                i12 = i4 + 2;
                if (iArr[i9] != iArr2[i10]) {
                    return false;
                }
                return iArr[i11] != iArr2[i12] && iArr[i5 + 3] == iArr2[i4 + 3];
            case 5:
                i6 = 0;
                i5 = i6 + 1;
                i13 = i4 + 1;
                if (iArr[i6] != iArr2[i4]) {
                    return false;
                }
                i4 = i13;
                i9 = i5 + 1;
                i10 = i4 + 1;
                if (iArr[i5] != iArr2[i4]) {
                    return false;
                }
                i11 = i5 + 2;
                i12 = i4 + 2;
                if (iArr[i9] != iArr2[i10]) {
                    return false;
                }
                if (iArr[i11] != iArr2[i12]) {
                    return false;
                }
            case 6:
                i7 = 0;
                i6 = i7 + 1;
                i14 = i4 + 1;
                if (iArr[i7] != iArr2[i4]) {
                    return false;
                }
                i4 = i14;
                i5 = i6 + 1;
                i13 = i4 + 1;
                if (iArr[i6] != iArr2[i4]) {
                    return false;
                }
                i4 = i13;
                i9 = i5 + 1;
                i10 = i4 + 1;
                if (iArr[i5] != iArr2[i4]) {
                    return false;
                }
                i11 = i5 + 2;
                i12 = i4 + 2;
                if (iArr[i9] != iArr2[i10]) {
                    return false;
                }
                if (iArr[i11] != iArr2[i12]) {
                    return false;
                }
            case 7:
                i8 = 0;
                i7 = i8 + 1;
                i15 = i4 + 1;
                if (iArr[i8] != iArr2[i4]) {
                    return false;
                }
                i4 = i15;
                i6 = i7 + 1;
                i14 = i4 + 1;
                if (iArr[i7] != iArr2[i4]) {
                    return false;
                }
                i4 = i14;
                i5 = i6 + 1;
                i13 = i4 + 1;
                if (iArr[i6] != iArr2[i4]) {
                    return false;
                }
                i4 = i13;
                i9 = i5 + 1;
                i10 = i4 + 1;
                if (iArr[i5] != iArr2[i4]) {
                    return false;
                }
                i11 = i5 + 2;
                i12 = i4 + 2;
                if (iArr[i9] != iArr2[i10]) {
                    return false;
                }
                if (iArr[i11] != iArr2[i12]) {
                    return false;
                }
            case 8:
                int i16 = i4 + 1;
                if (iArr[0] != iArr2[i4]) {
                    return false;
                }
                i4 = i16;
                i8 = 1;
                i7 = i8 + 1;
                i15 = i4 + 1;
                if (iArr[i8] != iArr2[i4]) {
                    return false;
                }
                i4 = i15;
                i6 = i7 + 1;
                i14 = i4 + 1;
                if (iArr[i7] != iArr2[i4]) {
                    return false;
                }
                i4 = i14;
                i5 = i6 + 1;
                i13 = i4 + 1;
                if (iArr[i6] != iArr2[i4]) {
                    return false;
                }
                i4 = i13;
                i9 = i5 + 1;
                i10 = i4 + 1;
                if (iArr[i5] != iArr2[i4]) {
                    return false;
                }
                i11 = i5 + 2;
                i12 = i4 + 2;
                if (iArr[i9] != iArr2[i10]) {
                    return false;
                }
                if (iArr[i11] != iArr2[i12]) {
                    return false;
                }
            default:
                return m62728n(iArr, i3, i4);
        }
    }

    /* JADX INFO: renamed from: n */
    private boolean m62728n(int[] iArr, int i3, int i4) {
        int i5 = 0;
        while (true) {
            int i6 = i5 + 1;
            int i7 = i4 + 1;
            if (iArr[i5] != this.f69860f[i4]) {
                return false;
            }
            if (i6 >= i3) {
                return true;
            }
            i5 = i6;
            i4 = i7;
        }
    }

    /* JADX INFO: renamed from: o */
    private void m62729o() {
        if (this.f69869o) {
            if (this.f69855a == null) {
                if (this.f69865k != 0) {
                    throw new IllegalStateException("Cannot add names to Placeholder symbol table");
                }
                throw new IllegalStateException("Cannot add names to Root symbol table");
            }
            int[] iArr = this.f69860f;
            this.f69860f = Arrays.copyOf(iArr, iArr.length);
            String[] strArr = this.f69866l;
            this.f69866l = (String[]) Arrays.copyOf(strArr, strArr.length);
            this.f69869o = false;
        }
    }

    /* JADX INFO: renamed from: u */
    public static ByteQuadsCanonicalizer m62730u() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        return m62731v((((int) jCurrentTimeMillis) + ((int) (jCurrentTimeMillis >>> 32))) | 1);
    }

    /* JADX INFO: renamed from: v */
    protected static ByteQuadsCanonicalizer m62731v(int i3) {
        return new ByteQuadsCanonicalizer(64, i3);
    }

    /* JADX INFO: renamed from: A */
    public ByteQuadsCanonicalizer m62732A(int i3) {
        return new ByteQuadsCanonicalizer(this, this.f69857c, (TableInfo) this.f69856b.get(), JsonFactory.Feature.INTERN_FIELD_NAMES.m61900d(i3), JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.m61900d(i3));
    }

    /* JADX INFO: renamed from: B */
    public boolean m62733B() {
        return !this.f69869o;
    }

    /* JADX INFO: renamed from: E */
    public int m62734E() {
        int i3 = this.f69862h;
        int i4 = 0;
        for (int i5 = 3; i5 < i3; i5 += 4) {
            if (this.f69860f[i5] != 0) {
                i4++;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: G */
    public void m62735G() {
        if (this.f69855a == null || !m62733B()) {
            return;
        }
        this.f69855a.m62713C(new TableInfo(this));
        this.f69869o = true;
    }

    /* JADX INFO: renamed from: H */
    public int m62736H() {
        int i3 = this.f69863i;
        int i4 = 0;
        for (int i5 = this.f69862h + 3; i5 < i3; i5 += 4) {
            if (this.f69860f[i5] != 0) {
                i4++;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: I */
    public int m62737I() {
        return (this.f69867m - m62726l()) >> 2;
    }

    /* JADX INFO: renamed from: J */
    public int m62738J() {
        int i3 = this.f69863i + 3;
        int i4 = this.f69861g + i3;
        int i5 = 0;
        while (i3 < i4) {
            if (this.f69860f[i3] != 0) {
                i5++;
            }
            i3 += 4;
        }
        return i5;
    }

    /* JADX INFO: renamed from: K */
    public int m62739K() {
        int i3 = this.f69861g << 3;
        int i4 = 0;
        for (int i5 = 3; i5 < i3; i5 += 4) {
            if (this.f69860f[i5] != 0) {
                i4++;
            }
        }
        return i4;
    }

    /* JADX INFO: renamed from: j */
    protected void m62740j() {
        if (this.f69861g <= 1024) {
            return;
        }
        throw new IllegalStateException("Spill-over slots in symbol table with " + this.f69865k + " entries, hash area of " + this.f69861g + " slots is now full (all " + (this.f69861g >> 3) + " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`");
    }

    /* JADX INFO: renamed from: p */
    public String m62741p(String str, int[] iArr, int i3) {
        int iM62720e;
        m62729o();
        if (this.f69858d) {
            str = InternCache.f69942c.m62805a(str);
        }
        if (i3 == 1) {
            iM62720e = m62720e(m62742q(iArr[0]));
            int[] iArr2 = this.f69860f;
            iArr2[iM62720e] = iArr[0];
            iArr2[iM62720e + 3] = 1;
        } else if (i3 == 2) {
            iM62720e = m62720e(m62743r(iArr[0], iArr[1]));
            int[] iArr3 = this.f69860f;
            iArr3[iM62720e] = iArr[0];
            iArr3[iM62720e + 1] = iArr[1];
            iArr3[iM62720e + 3] = 2;
        } else if (i3 != 3) {
            int iM62745t = m62745t(iArr, i3);
            iM62720e = m62720e(iM62745t);
            this.f69860f[iM62720e] = iM62745t;
            int iM62716a = m62716a(iArr, i3);
            int[] iArr4 = this.f69860f;
            iArr4[iM62720e + 1] = iM62716a;
            iArr4[iM62720e + 3] = i3;
        } else {
            int iM62720e2 = m62720e(m62744s(iArr[0], iArr[1], iArr[2]));
            int[] iArr5 = this.f69860f;
            iArr5[iM62720e2] = iArr[0];
            iArr5[iM62720e2 + 1] = iArr[1];
            iArr5[iM62720e2 + 2] = iArr[2];
            iArr5[iM62720e2 + 3] = 3;
            iM62720e = iM62720e2;
        }
        this.f69866l[iM62720e >> 2] = str;
        this.f69865k++;
        return str;
    }

    /* JADX INFO: renamed from: q */
    public int m62742q(int i3) {
        int i4 = i3 ^ this.f69857c;
        int i5 = i4 + (i4 >>> 16);
        int i6 = i5 ^ (i5 << 3);
        return i6 + (i6 >>> 12);
    }

    /* JADX INFO: renamed from: r */
    public int m62743r(int i3, int i4) {
        int i5 = i3 + (i3 >>> 15);
        int i6 = ((i5 ^ (i5 >>> 9)) + (i4 * 33)) ^ this.f69857c;
        int i7 = i6 + (i6 >>> 16);
        int i8 = i7 ^ (i7 >>> 4);
        return i8 + (i8 << 3);
    }

    /* JADX INFO: renamed from: s */
    public int m62744s(int i3, int i4, int i5) {
        int i6 = i3 ^ this.f69857c;
        int i7 = (((i6 + (i6 >>> 9)) * 31) + i4) * 33;
        int i8 = (i7 + (i7 >>> 15)) ^ i5;
        int i9 = i8 + (i8 >>> 4);
        int i10 = i9 + (i9 >>> 15);
        return i10 ^ (i10 << 9);
    }

    /* JADX INFO: renamed from: t */
    public int m62745t(int[] iArr, int i3) {
        if (i3 < 4) {
            throw new IllegalArgumentException();
        }
        int i4 = iArr[0] ^ this.f69857c;
        int i5 = i4 + (i4 >>> 9) + iArr[1];
        int i6 = ((i5 + (i5 >>> 15)) * 33) ^ iArr[2];
        int i7 = i6 + (i6 >>> 4);
        for (int i8 = 3; i8 < i3; i8++) {
            int i9 = iArr[i8];
            i7 += i9 ^ (i9 >> 21);
        }
        int i10 = i7 * 65599;
        int i11 = i10 + (i10 >>> 19);
        return (i11 << 5) ^ i11;
    }

    public String toString() {
        int iM62734E = m62734E();
        int iM62736H = m62736H();
        int iM62738J = m62738J();
        int iM62737I = m62737I();
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", ByteQuadsCanonicalizer.class.getName(), Integer.valueOf(this.f69865k), Integer.valueOf(this.f69861g), Integer.valueOf(iM62734E), Integer.valueOf(iM62736H), Integer.valueOf(iM62738J), Integer.valueOf(iM62737I), Integer.valueOf(iM62734E + iM62736H + iM62738J + iM62737I), Integer.valueOf(m62739K()));
    }

    /* JADX INFO: renamed from: w */
    public String m62746w(int i3) {
        int iM62717b = m62717b(m62742q(i3));
        int[] iArr = this.f69860f;
        int i4 = iArr[iM62717b + 3];
        if (i4 == 1) {
            if (iArr[iM62717b] == i3) {
                return this.f69866l[iM62717b >> 2];
            }
        } else if (i4 == 0) {
            return null;
        }
        int i5 = this.f69862h + ((iM62717b >> 3) << 2);
        int i6 = iArr[i5 + 3];
        if (i6 == 1) {
            if (iArr[i5] == i3) {
                return this.f69866l[i5 >> 2];
            }
        } else if (i6 == 0) {
            return null;
        }
        return m62721f(iM62717b, i3);
    }

    /* JADX INFO: renamed from: x */
    public String m62747x(int i3, int i4) {
        int iM62717b = m62717b(m62743r(i3, i4));
        int[] iArr = this.f69860f;
        int i5 = iArr[iM62717b + 3];
        if (i5 == 2) {
            if (i3 == iArr[iM62717b] && i4 == iArr[iM62717b + 1]) {
                return this.f69866l[iM62717b >> 2];
            }
        } else if (i5 == 0) {
            return null;
        }
        int i6 = this.f69862h + ((iM62717b >> 3) << 2);
        int i7 = iArr[i6 + 3];
        if (i7 == 2) {
            if (i3 == iArr[i6] && i4 == iArr[i6 + 1]) {
                return this.f69866l[i6 >> 2];
            }
        } else if (i7 == 0) {
            return null;
        }
        return m62722g(iM62717b, i3, i4);
    }

    /* JADX INFO: renamed from: y */
    public String m62748y(int i3, int i4, int i5) {
        int iM62717b = m62717b(m62744s(i3, i4, i5));
        int[] iArr = this.f69860f;
        int i6 = iArr[iM62717b + 3];
        if (i6 == 3) {
            if (i3 == iArr[iM62717b] && iArr[iM62717b + 1] == i4 && iArr[iM62717b + 2] == i5) {
                return this.f69866l[iM62717b >> 2];
            }
        } else if (i6 == 0) {
            return null;
        }
        int i7 = this.f69862h + ((iM62717b >> 3) << 2);
        int i8 = iArr[i7 + 3];
        if (i8 == 3) {
            if (i3 == iArr[i7] && iArr[i7 + 1] == i4 && iArr[i7 + 2] == i5) {
                return this.f69866l[i7 >> 2];
            }
        } else if (i8 == 0) {
            return null;
        }
        return m62723h(iM62717b, i3, i4, i5);
    }

    /* JADX INFO: renamed from: z */
    public String m62749z(int[] iArr, int i3) {
        if (i3 < 4) {
            if (i3 == 1) {
                return m62746w(iArr[0]);
            }
            if (i3 != 2) {
                return i3 != 3 ? "" : m62748y(iArr[0], iArr[1], iArr[2]);
            }
            return m62747x(iArr[0], iArr[1]);
        }
        int iM62745t = m62745t(iArr, i3);
        int iM62717b = m62717b(iM62745t);
        int[] iArr2 = this.f69860f;
        int i4 = iArr2[iM62717b + 3];
        if (iM62745t == iArr2[iM62717b] && i4 == i3 && m62727m(iArr, i3, iArr2[iM62717b + 1])) {
            return this.f69866l[iM62717b >> 2];
        }
        if (i4 == 0) {
            return null;
        }
        int i5 = this.f69862h + ((iM62717b >> 3) << 2);
        return (iM62745t == iArr2[i5] && iArr2[i5 + 3] == i3 && m62727m(iArr, i3, iArr2[i5 + 1])) ? this.f69866l[i5 >> 2] : m62724i(iM62717b, iM62745t, iArr, i3);
    }
}
