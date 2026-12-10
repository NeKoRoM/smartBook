package com.yandex.mobile.ads.impl;

import android.util.SparseArray;
import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tb */
/* JADX INFO: loaded from: classes7.dex */
public interface InterfaceC22492tb {

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tb$a */
    /* JADX INFO: loaded from: classes9.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public final long f158713a;

        /* JADX INFO: renamed from: b */
        public final cy1 f158714b;

        /* JADX INFO: renamed from: c */
        public final int f158715c;

        /* JADX INFO: renamed from: d */
        @Nullable
        public final ds0.C21498b f158716d;

        /* JADX INFO: renamed from: e */
        public final long f158717e;

        /* JADX INFO: renamed from: f */
        public final cy1 f158718f;

        /* JADX INFO: renamed from: g */
        public final int f158719g;

        /* JADX INFO: renamed from: h */
        @Nullable
        public final ds0.C21498b f158720h;

        /* JADX INFO: renamed from: i */
        public final long f158721i;

        /* JADX INFO: renamed from: j */
        public final long f158722j;

        public a(long j3, cy1 cy1Var, int i3, @Nullable ds0.C21498b c21498b, long j4, cy1 cy1Var2, int i4, @Nullable ds0.C21498b c21498b2, long j5, long j6) {
            this.f158713a = j3;
            this.f158714b = cy1Var;
            this.f158715c = i3;
            this.f158716d = c21498b;
            this.f158717e = j4;
            this.f158718f = cy1Var2;
            this.f158719g = i4;
            this.f158720h = c21498b2;
            this.f158721i = j5;
            this.f158722j = j6;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f158713a == aVar.f158713a && this.f158715c == aVar.f158715c && this.f158717e == aVar.f158717e && this.f158719g == aVar.f158719g && this.f158721i == aVar.f158721i && this.f158722j == aVar.f158722j && e81.m135727a(this.f158714b, aVar.f158714b) && e81.m135727a(this.f158716d, aVar.f158716d) && e81.m135727a(this.f158718f, aVar.f158718f) && e81.m135727a(this.f158720h, aVar.f158720h);
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{Long.valueOf(this.f158713a), this.f158714b, Integer.valueOf(this.f158715c), this.f158716d, Long.valueOf(this.f158717e), this.f158718f, Integer.valueOf(this.f158719g), this.f158720h, Long.valueOf(this.f158721i), Long.valueOf(this.f158722j)});
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.tb$b */
    /* JADX INFO: loaded from: classes14.dex */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final c80 f158723a;

        /* JADX INFO: renamed from: b */
        private final SparseArray<a> f158724b;

        public b(c80 c80Var, SparseArray<a> sparseArray) {
            this.f158723a = c80Var;
            SparseArray<a> sparseArray2 = new SparseArray<>(c80Var.m134739a());
            for (int i3 = 0; i3 < c80Var.m134739a(); i3++) {
                int iM134741b = c80Var.m134741b(i3);
                sparseArray2.append(iM134741b, (a) C21988le.m138527a(sparseArray.get(iM134741b)));
            }
            this.f158724b = sparseArray2;
        }

        /* JADX INFO: renamed from: a */
        public final int m141035a() {
            return this.f158723a.m134739a();
        }

        /* JADX INFO: renamed from: a */
        public final boolean m141036a(int i3) {
            return this.f158723a.m134740a(i3);
        }

        /* JADX INFO: renamed from: b */
        public final int m141037b(int i3) {
            return this.f158723a.m134741b(i3);
        }

        /* JADX INFO: renamed from: c */
        public final a m141038c(int i3) {
            a aVar = this.f158724b.get(i3);
            aVar.getClass();
            return aVar;
        }
    }
}
