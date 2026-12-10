package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.el */
/* JADX INFO: loaded from: classes6.dex */
final class C21556el {

    /* JADX INFO: renamed from: a */
    public final int f152007a;

    /* JADX INFO: renamed from: b */
    public final String f152008b;

    /* JADX INFO: renamed from: c */
    private final TreeSet<ur1> f152009c = new TreeSet<>();

    /* JADX INFO: renamed from: d */
    private final ArrayList<a> f152010d = new ArrayList<>();

    /* JADX INFO: renamed from: e */
    private C22789xw f152011e;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.el$a */
    /* JADX INFO: loaded from: classes4.dex */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final long f152012a;

        /* JADX INFO: renamed from: b */
        public final long f152013b;

        public a(long j3, long j4) {
            this.f152012a = j3;
            this.f152013b = j4;
        }
    }

    public C21556el(int i3, String str, C22789xw c22789xw) {
        this.f152007a = i3;
        this.f152008b = str;
        this.f152011e = c22789xw;
    }

    /* JADX INFO: renamed from: a */
    public final long m135859a(long j3, long j4) {
        if (j3 < 0) {
            throw new IllegalArgumentException();
        }
        if (j4 < 0) {
            throw new IllegalArgumentException();
        }
        ur1 ur1VarM135866b = m135866b(j3, j4);
        if (!ur1VarM135866b.f149986e) {
            long j5 = ur1VarM135866b.f149985d;
            return -Math.min(j5 != -1 ? j5 : Long.MAX_VALUE, j4);
        }
        long j6 = j3 + j4;
        long j7 = j6 >= 0 ? j6 : Long.MAX_VALUE;
        long jMax = ur1VarM135866b.f149984c + ur1VarM135866b.f149985d;
        if (jMax < j7) {
            for (ur1 ur1Var : this.f152009c.tailSet(ur1VarM135866b, false)) {
                long j8 = ur1Var.f149984c;
                if (j8 > jMax) {
                    break;
                }
                jMax = Math.max(jMax, j8 + ur1Var.f149985d);
                if (jMax >= j7) {
                    break;
                }
            }
        }
        return Math.min(jMax - j3, j4);
    }

    /* JADX INFO: renamed from: a */
    public final ur1 m135860a(ur1 ur1Var, long j3, boolean z2) {
        if (!this.f152009c.remove(ur1Var)) {
            throw new IllegalStateException();
        }
        File file = ur1Var.f149987f;
        file.getClass();
        if (z2) {
            File parentFile = file.getParentFile();
            parentFile.getClass();
            long j4 = ur1Var.f149984c;
            int i3 = this.f152007a;
            int i4 = ur1.f159562k;
            File file2 = new File(parentFile, i3 + "." + j4 + "." + j3 + ".v3.exo");
            if (file.renameTo(file2)) {
                file = file2;
            } else {
                oo0.m139506d("CachedContent", "Failed to rename " + file + " to " + file2);
            }
        }
        ur1 ur1VarM141757a = ur1Var.m141757a(file, j3);
        this.f152009c.add(ur1VarM141757a);
        return ur1VarM141757a;
    }

    /* JADX INFO: renamed from: a */
    public final C22789xw m135861a() {
        return this.f152011e;
    }

    /* JADX INFO: renamed from: a */
    public final void m135862a(long j3) {
        for (int i3 = 0; i3 < this.f152010d.size(); i3++) {
            if (this.f152010d.get(i3).f152012a == j3) {
                this.f152010d.remove(i3);
                return;
            }
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public final void m135863a(ur1 ur1Var) {
        this.f152009c.add(ur1Var);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m135864a(C21281al c21281al) {
        if (!this.f152009c.remove(c21281al)) {
            return false;
        }
        File file = c21281al.f149987f;
        if (file == null) {
            return true;
        }
        file.delete();
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m135865a(C22456sp c22456sp) {
        C22789xw c22789xw = this.f152011e;
        C22789xw c22789xwM142875a = c22789xw.m142875a(c22456sp);
        this.f152011e = c22789xwM142875a;
        return !c22789xwM142875a.equals(c22789xw);
    }

    /* JADX INFO: renamed from: b */
    public final ur1 m135866b(long j3, long j4) {
        ur1 ur1VarM141755a = ur1.m141755a(this.f152008b, j3);
        ur1 ur1VarFloor = this.f152009c.floor(ur1VarM141755a);
        if (ur1VarFloor != null && ur1VarFloor.f149984c + ur1VarFloor.f149985d > j3) {
            return ur1VarFloor;
        }
        ur1 ur1VarCeiling = this.f152009c.ceiling(ur1VarM141755a);
        if (ur1VarCeiling != null) {
            long j5 = ur1VarCeiling.f149984c - j3;
            j4 = j4 == -1 ? j5 : Math.min(j5, j4);
        }
        return ur1.m141756a(this.f152008b, j3, j4);
    }

    /* JADX INFO: renamed from: b */
    public final TreeSet<ur1> m135867b() {
        return this.f152009c;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m135868c() {
        return this.f152009c.isEmpty();
    }

    /* JADX INFO: renamed from: c */
    public final boolean m135869c(long j3, long j4) {
        for (int i3 = 0; i3 < this.f152010d.size(); i3++) {
            a aVar = this.f152010d.get(i3);
            long j5 = aVar.f152013b;
            if (j5 == -1) {
                if (j3 >= aVar.f152012a) {
                    return true;
                }
            } else if (j4 == -1) {
                continue;
            } else {
                long j6 = aVar.f152012a;
                if (j6 <= j3 && j3 + j4 <= j6 + j5) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m135870d() {
        return this.f152010d.isEmpty();
    }

    /* JADX INFO: renamed from: d */
    public final boolean m135871d(long j3, long j4) {
        for (int i3 = 0; i3 < this.f152010d.size(); i3++) {
            a aVar = this.f152010d.get(i3);
            long j5 = aVar.f152012a;
            if (j5 <= j3) {
                long j6 = aVar.f152013b;
                if (j6 == -1 || j5 + j6 > j3) {
                    return false;
                }
            } else {
                if (j4 == -1 || j3 + j4 > j5) {
                    return false;
                }
            }
        }
        this.f152010d.add(new a(j3, j4));
        return true;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21556el.class != obj.getClass()) {
            return false;
        }
        C21556el c21556el = (C21556el) obj;
        return this.f152007a == c21556el.f152007a && this.f152008b.equals(c21556el.f152008b) && this.f152009c.equals(c21556el.f152009c) && this.f152011e.equals(c21556el.f152011e);
    }

    public final int hashCode() {
        return this.f152011e.hashCode() + C22159o3.m139341a(this.f152008b, this.f152007a * 31, 31);
    }
}
