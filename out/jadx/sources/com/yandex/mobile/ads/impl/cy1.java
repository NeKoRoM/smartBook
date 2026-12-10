package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.RemoteException;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
public abstract class cy1 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: b */
    public static final cy1 f151184b = new C21438a();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cy1$a */
    /* JADX INFO: loaded from: classes3.dex */
    final class C21438a extends cy1 {
        C21438a() {
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final int mo135125a() {
            return 0;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final int mo135128a(Object obj) {
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final C21439b mo135133a(int i3, C21439b c21439b, boolean z2) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final C21441d mo135135a(int i3, C21441d c21441d, long j3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final Object mo135136a(int i3) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: b */
        public final int mo135137b() {
            return 0;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cy1$b */
    /* JADX INFO: loaded from: classes4.dex */
    public static final class C21439b implements InterfaceC21614fk {

        /* JADX INFO: renamed from: i */
        public static final InterfaceC21614fk.a<C21439b> f151185i = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.ij2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return cy1.C21439b.m135141a(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        @Nullable
        public Object f151186b;

        /* JADX INFO: renamed from: c */
        @Nullable
        public Object f151187c;

        /* JADX INFO: renamed from: d */
        public int f151188d;

        /* JADX INFO: renamed from: e */
        public long f151189e;

        /* JADX INFO: renamed from: f */
        public long f151190f;

        /* JADX INFO: renamed from: g */
        public boolean f151191g;

        /* JADX INFO: renamed from: h */
        private C21650g5 f151192h = C21650g5.f152669h;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C21439b m135141a(Bundle bundle) {
            int i3 = bundle.getInt(Integer.toString(0, 36), 0);
            long j3 = bundle.getLong(Integer.toString(1, 36), C16907C.TIME_UNSET);
            long j4 = bundle.getLong(Integer.toString(2, 36), 0L);
            boolean z2 = bundle.getBoolean(Integer.toString(3, 36));
            Bundle bundle2 = bundle.getBundle(Integer.toString(4, 36));
            C21650g5 c21650g5 = bundle2 != null ? (C21650g5) C21650g5.f152671j.fromBundle(bundle2) : C21650g5.f152669h;
            C21439b c21439b = new C21439b();
            c21439b.m135148a(null, null, i3, j3, j4, c21650g5, z2);
            return c21439b;
        }

        /* JADX INFO: renamed from: a */
        public final int m135144a() {
            return this.f151192h.f152673c;
        }

        /* JADX INFO: renamed from: a */
        public final int m135145a(int i3) {
            return this.f151192h.m136593a(i3).f152680c;
        }

        /* JADX INFO: renamed from: a */
        public final int m135146a(long j3) {
            C21650g5 c21650g5 = this.f151192h;
            long j4 = this.f151189e;
            c21650g5.getClass();
            if (j3 == Long.MIN_VALUE) {
                return -1;
            }
            if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
                return -1;
            }
            int i3 = c21650g5.f152676f;
            while (i3 < c21650g5.f152673c) {
                if (c21650g5.m136593a(i3).f152679b == Long.MIN_VALUE || c21650g5.m136593a(i3).f152679b > j3) {
                    C21650g5.a aVarM136593a = c21650g5.m136593a(i3);
                    if (aVarM136593a.f152680c == -1 || aVarM136593a.m136596a(-1) < aVarM136593a.f152680c) {
                        break;
                    }
                }
                i3++;
            }
            if (i3 < c21650g5.f152673c) {
                return i3;
            }
            return -1;
        }

        /* JADX INFO: renamed from: a */
        public final long m135147a(int i3, int i4) {
            C21650g5.a aVarM136593a = this.f151192h.m136593a(i3);
            return aVarM136593a.f152680c != -1 ? aVarM136593a.f152683f[i4] : C16907C.TIME_UNSET;
        }

        /* JADX INFO: renamed from: a */
        public final C21439b m135148a(@Nullable Object obj, @Nullable Object obj2, int i3, long j3, long j4, C21650g5 c21650g5, boolean z2) {
            this.f151186b = obj;
            this.f151187c = obj2;
            this.f151188d = i3;
            this.f151189e = j3;
            this.f151190f = j4;
            this.f151192h = c21650g5;
            this.f151191g = z2;
            return this;
        }

        /* JADX INFO: renamed from: b */
        public final int m135149b(int i3, int i4) {
            C21650g5.a aVarM136593a = this.f151192h.m136593a(i3);
            if (aVarM136593a.f152680c != -1) {
                return aVarM136593a.f152682e[i4];
            }
            return 0;
        }

        /* JADX INFO: renamed from: b */
        public final int m135150b(long j3) {
            C21650g5 c21650g5 = this.f151192h;
            long j4 = this.f151189e;
            int i3 = c21650g5.f152673c - 1;
            while (i3 >= 0 && j3 != Long.MIN_VALUE) {
                long j5 = c21650g5.m136593a(i3).f152679b;
                if (j5 != Long.MIN_VALUE) {
                    if (j3 >= j5) {
                        break;
                    }
                    i3--;
                } else {
                    if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
                        break;
                    }
                    i3--;
                }
            }
            if (i3 >= 0) {
                C21650g5.a aVarM136593a = c21650g5.m136593a(i3);
                if (aVarM136593a.f152680c == -1) {
                    return i3;
                }
                for (int i4 = 0; i4 < aVarM136593a.f152680c; i4++) {
                    int i5 = aVarM136593a.f152682e[i4];
                    if (i5 == 0 || i5 == 1) {
                        return i3;
                    }
                }
            }
            return -1;
        }

        /* JADX INFO: renamed from: b */
        public final long m135151b() {
            return this.f151192h.f152674d;
        }

        /* JADX INFO: renamed from: b */
        public final long m135152b(int i3) {
            return this.f151192h.m136593a(i3).f152679b;
        }

        /* JADX INFO: renamed from: c */
        public final int m135153c(int i3, int i4) {
            return this.f151192h.m136593a(i3).m136596a(i4);
        }

        /* JADX INFO: renamed from: c */
        public final long m135154c() {
            return this.f151190f;
        }

        /* JADX INFO: renamed from: c */
        public final long m135155c(int i3) {
            return this.f151192h.m136593a(i3).f152684g;
        }

        /* JADX INFO: renamed from: d */
        public final int m135156d() {
            return this.f151192h.f152676f;
        }

        /* JADX INFO: renamed from: d */
        public final int m135157d(int i3) {
            return this.f151192h.m136593a(i3).m136596a(-1);
        }

        /* JADX INFO: renamed from: e */
        public final boolean m135158e(int i3) {
            boolean z2;
            C21650g5.a aVarM136593a = this.f151192h.m136593a(i3);
            if (aVarM136593a.f152680c == -1) {
                z2 = true;
                break;
            }
            z2 = false;
            for (int i4 = 0; i4 < aVarM136593a.f152680c; i4++) {
                int i5 = aVarM136593a.f152682e[i4];
                if (i5 == 0 || i5 == 1) {
                    z2 = true;
                    break;
                }
            }
            return !z2;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C21439b.class.equals(obj.getClass())) {
                return false;
            }
            C21439b c21439b = (C21439b) obj;
            return u12.m141302a(this.f151186b, c21439b.f151186b) && u12.m141302a(this.f151187c, c21439b.f151187c) && this.f151188d == c21439b.f151188d && this.f151189e == c21439b.f151189e && this.f151190f == c21439b.f151190f && this.f151191g == c21439b.f151191g && u12.m141302a(this.f151192h, c21439b.f151192h);
        }

        /* JADX INFO: renamed from: f */
        public final boolean m135159f(int i3) {
            return this.f151192h.m136593a(i3).f152685h;
        }

        public final int hashCode() {
            Object obj = this.f151186b;
            int iHashCode = ((obj == null ? 0 : obj.hashCode()) + 217) * 31;
            Object obj2 = this.f151187c;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f151188d) * 31;
            long j3 = this.f151189e;
            int i3 = (iHashCode2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f151190f;
            return this.f151192h.hashCode() + ((((i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f151191g ? 1 : 0)) * 31);
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cy1$c */
    /* JADX INFO: loaded from: classes6.dex */
    public static final class C21440c extends cy1 {

        /* JADX INFO: renamed from: c */
        private final yf0<C21441d> f151193c;

        /* JADX INFO: renamed from: d */
        private final yf0<C21439b> f151194d;

        /* JADX INFO: renamed from: e */
        private final int[] f151195e;

        /* JADX INFO: renamed from: f */
        private final int[] f151196f;

        public C21440c(yf0<C21441d> yf0Var, yf0<C21439b> yf0Var2, int[] iArr) {
            C21988le.m138531a(yf0Var.size() == iArr.length);
            this.f151193c = yf0Var;
            this.f151194d = yf0Var2;
            this.f151195e = iArr;
            this.f151196f = new int[iArr.length];
            for (int i3 = 0; i3 < iArr.length; i3++) {
                this.f151196f[iArr[i3]] = i3;
            }
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final int mo135125a() {
            return this.f151194d.size();
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final int mo135126a(int i3, int i4, boolean z2) {
            if (i4 == 1) {
                return i3;
            }
            if (i3 != mo135139b(z2)) {
                return z2 ? this.f151195e[this.f151196f[i3] + 1] : i3 + 1;
            }
            if (i4 == 2) {
                return mo135129a(z2);
            }
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final int mo135128a(Object obj) {
            throw new UnsupportedOperationException();
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final int mo135129a(boolean z2) {
            if (m135140c()) {
                return -1;
            }
            if (z2) {
                return this.f151195e[0];
            }
            return 0;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final C21439b mo135133a(int i3, C21439b c21439b, boolean z2) {
            C21439b c21439b2 = this.f151194d.get(i3);
            c21439b.m135148a(c21439b2.f151186b, c21439b2.f151187c, c21439b2.f151188d, c21439b2.f151189e, c21439b2.f151190f, c21439b2.f151192h, c21439b2.f151191g);
            return c21439b;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final C21441d mo135135a(int i3, C21441d c21441d, long j3) {
            C21441d c21441d2 = this.f151193c.get(i3);
            c21441d.m135162a(c21441d2.f151201b, c21441d2.f151203d, c21441d2.f151204e, c21441d2.f151205f, c21441d2.f151206g, c21441d2.f151207h, c21441d2.f151208i, c21441d2.f151209j, c21441d2.f151211l, c21441d2.f151213n, c21441d2.f151214o, c21441d2.f151215p, c21441d2.f151216q, c21441d2.f151217r);
            c21441d.f151212m = c21441d2.f151212m;
            return c21441d;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: a */
        public final Object mo135136a(int i3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: b */
        public final int mo135137b() {
            return this.f151193c.size();
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: b */
        public final int mo135138b(int i3, int i4, boolean z2) {
            if (i4 == 1) {
                return i3;
            }
            if (i3 != mo135129a(z2)) {
                return z2 ? this.f151195e[this.f151196f[i3] - 1] : i3 - 1;
            }
            if (i4 == 2) {
                return mo135139b(z2);
            }
            return -1;
        }

        @Override // com.yandex.mobile.ads.impl.cy1
        /* JADX INFO: renamed from: b */
        public final int mo135139b(boolean z2) {
            if (m135140c()) {
                return -1;
            }
            return z2 ? this.f151195e[this.f151193c.size() - 1] : this.f151193c.size() - 1;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.cy1$d */
    /* JADX INFO: loaded from: classes13.dex */
    public static final class C21441d implements InterfaceC21614fk {

        /* JADX INFO: renamed from: s */
        public static final Object f151197s = new Object();

        /* JADX INFO: renamed from: t */
        private static final Object f151198t = new Object();

        /* JADX INFO: renamed from: u */
        private static final rr0 f151199u = new rr0.C22395a().m140451b("com.monetization.ads.exoplayer2.Timeline").m140447a(Uri.EMPTY).m140450a();

        /* JADX INFO: renamed from: v */
        public static final InterfaceC21614fk.a<C21441d> f151200v = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.jj2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return cy1.C21441d.m135160a(bundle);
            }
        };

        /* JADX INFO: renamed from: c */
        @Nullable
        @Deprecated
        public Object f151202c;

        /* JADX INFO: renamed from: e */
        @Nullable
        public Object f151204e;

        /* JADX INFO: renamed from: f */
        public long f151205f;

        /* JADX INFO: renamed from: g */
        public long f151206g;

        /* JADX INFO: renamed from: h */
        public long f151207h;

        /* JADX INFO: renamed from: i */
        public boolean f151208i;

        /* JADX INFO: renamed from: j */
        public boolean f151209j;

        /* JADX INFO: renamed from: k */
        @Deprecated
        public boolean f151210k;

        /* JADX INFO: renamed from: l */
        @Nullable
        public rr0.C22399e f151211l;

        /* JADX INFO: renamed from: m */
        public boolean f151212m;

        /* JADX INFO: renamed from: n */
        public long f151213n;

        /* JADX INFO: renamed from: o */
        public long f151214o;

        /* JADX INFO: renamed from: p */
        public int f151215p;

        /* JADX INFO: renamed from: q */
        public int f151216q;

        /* JADX INFO: renamed from: r */
        public long f151217r;

        /* JADX INFO: renamed from: b */
        public Object f151201b = f151197s;

        /* JADX INFO: renamed from: d */
        public rr0 f151203d = f151199u;

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static C21441d m135160a(Bundle bundle) {
            Bundle bundle2 = bundle.getBundle(Integer.toString(1, 36));
            rr0 rr0Var = bundle2 != null ? (rr0) rr0.f157881h.fromBundle(bundle2) : null;
            long j3 = bundle.getLong(Integer.toString(2, 36), C16907C.TIME_UNSET);
            long j4 = bundle.getLong(Integer.toString(3, 36), C16907C.TIME_UNSET);
            long j5 = bundle.getLong(Integer.toString(4, 36), C16907C.TIME_UNSET);
            boolean z2 = bundle.getBoolean(Integer.toString(5, 36), false);
            boolean z3 = bundle.getBoolean(Integer.toString(6, 36), false);
            Bundle bundle3 = bundle.getBundle(Integer.toString(7, 36));
            rr0.C22399e c22399e = bundle3 != null ? (rr0.C22399e) rr0.C22399e.f157920h.fromBundle(bundle3) : null;
            boolean z4 = bundle.getBoolean(Integer.toString(8, 36), false);
            long j6 = bundle.getLong(Integer.toString(9, 36), 0L);
            long j7 = bundle.getLong(Integer.toString(10, 36), C16907C.TIME_UNSET);
            int i3 = bundle.getInt(Integer.toString(11, 36), 0);
            int i4 = bundle.getInt(Integer.toString(12, 36), 0);
            long j8 = bundle.getLong(Integer.toString(13, 36), 0L);
            C21441d c21441d = new C21441d();
            c21441d.m135162a(f151198t, rr0Var, null, j3, j4, j5, z2, z3, c22399e, j6, j7, i3, i4, j8);
            c21441d.f151212m = z4;
            return c21441d;
        }

        /* JADX INFO: renamed from: a */
        public final C21441d m135162a(Object obj, @Nullable rr0 rr0Var, @Nullable Object obj2, long j3, long j4, long j5, boolean z2, boolean z3, @Nullable rr0.C22399e c22399e, long j6, long j7, int i3, int i4, long j8) {
            rr0.C22401g c22401g;
            this.f151201b = obj;
            this.f151203d = rr0Var != null ? rr0Var : f151199u;
            this.f151202c = (rr0Var == null || (c22401g = rr0Var.f157883c) == null) ? null : c22401g.f157937g;
            this.f151204e = obj2;
            this.f151205f = j3;
            this.f151206g = j4;
            this.f151207h = j5;
            this.f151208i = z2;
            this.f151209j = z3;
            this.f151210k = c22399e != null;
            this.f151211l = c22399e;
            this.f151213n = j6;
            this.f151214o = j7;
            this.f151215p = i3;
            this.f151216q = i4;
            this.f151217r = j8;
            this.f151212m = false;
            return this;
        }

        /* JADX INFO: renamed from: a */
        public final boolean m135163a() {
            boolean z2 = this.f151210k;
            rr0.C22399e c22399e = this.f151211l;
            if (z2 == (c22399e != null)) {
                return c22399e != null;
            }
            throw new IllegalStateException();
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !C21441d.class.equals(obj.getClass())) {
                return false;
            }
            C21441d c21441d = (C21441d) obj;
            return u12.m141302a(this.f151201b, c21441d.f151201b) && u12.m141302a(this.f151203d, c21441d.f151203d) && u12.m141302a(this.f151204e, c21441d.f151204e) && u12.m141302a(this.f151211l, c21441d.f151211l) && this.f151205f == c21441d.f151205f && this.f151206g == c21441d.f151206g && this.f151207h == c21441d.f151207h && this.f151208i == c21441d.f151208i && this.f151209j == c21441d.f151209j && this.f151212m == c21441d.f151212m && this.f151213n == c21441d.f151213n && this.f151214o == c21441d.f151214o && this.f151215p == c21441d.f151215p && this.f151216q == c21441d.f151216q && this.f151217r == c21441d.f151217r;
        }

        public final int hashCode() {
            int iHashCode = (this.f151203d.hashCode() + ((this.f151201b.hashCode() + 217) * 31)) * 31;
            Object obj = this.f151204e;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            rr0.C22399e c22399e = this.f151211l;
            int iHashCode3 = (iHashCode2 + (c22399e != null ? c22399e.hashCode() : 0)) * 31;
            long j3 = this.f151205f;
            int i3 = (iHashCode3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f151206g;
            int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            long j5 = this.f151207h;
            int i5 = (((((((i4 + ((int) (j5 ^ (j5 >>> 32)))) * 31) + (this.f151208i ? 1 : 0)) * 31) + (this.f151209j ? 1 : 0)) * 31) + (this.f151212m ? 1 : 0)) * 31;
            long j6 = this.f151213n;
            int i6 = (i5 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
            long j7 = this.f151214o;
            int i7 = (((((i6 + ((int) (j7 ^ (j7 >>> 32)))) * 31) + this.f151215p) * 31) + this.f151216q) * 31;
            long j8 = this.f151217r;
            return i7 + ((int) (j8 ^ (j8 >>> 32)));
        }
    }

    static {
        new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.hj2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return cy1.m135122a(bundle);
            }
        };
    }

    protected cy1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static cy1 m135122a(Bundle bundle) {
        yf0 yf0VarM135123a = m135123a(C21441d.f151200v, C21552ek.m135834a(bundle, Integer.toString(0, 36)));
        yf0 yf0VarM135123a2 = m135123a(C21439b.f151185i, C21552ek.m135834a(bundle, Integer.toString(1, 36)));
        int[] intArray = bundle.getIntArray(Integer.toString(2, 36));
        if (intArray == null) {
            int size = yf0VarM135123a.size();
            int[] iArr = new int[size];
            for (int i3 = 0; i3 < size; i3++) {
                iArr[i3] = i3;
            }
            intArray = iArr;
        }
        return new C21440c(yf0VarM135123a, yf0VarM135123a2, intArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    private static <T extends InterfaceC21614fk> yf0<T> m135123a(InterfaceC21614fk.a<T> aVar, @Nullable IBinder iBinder) {
        int i3;
        if (iBinder == null) {
            return yf0.m143224h();
        }
        yf0.C22831a c22831a = new yf0.C22831a();
        int i4 = BinderC21485dk.f151584a;
        int i5 = yf0.f161414d;
        yf0.C22831a c22831a2 = new yf0.C22831a();
        int i6 = 1;
        int i7 = 0;
        while (i6 != 0) {
            Parcel parcelObtain = Parcel.obtain();
            Parcel parcelObtain2 = Parcel.obtain();
            try {
                parcelObtain.writeInt(i7);
                try {
                    iBinder.transact(1, parcelObtain, parcelObtain2, 0);
                    while (true) {
                        i3 = parcelObtain2.readInt();
                        if (i3 == 1) {
                            Bundle bundle = parcelObtain2.readBundle();
                            bundle.getClass();
                            c22831a2.m142412b(bundle);
                            i7++;
                        }
                    }
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                    i6 = i3;
                } catch (RemoteException e3) {
                    throw new RuntimeException(e3);
                }
            } catch (Throwable th) {
                parcelObtain2.recycle();
                parcelObtain.recycle();
                throw th;
            }
        }
        yf0 yf0VarM143227a = c22831a2.m143227a();
        for (int i8 = 0; i8 < yf0VarM143227a.size(); i8++) {
            c22831a.m142412b(aVar.fromBundle((Bundle) yf0VarM143227a.get(i8)));
        }
        return c22831a.m143227a();
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo135125a();

    /* JADX INFO: renamed from: a */
    public int mo135126a(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == mo135139b(z2)) {
                return -1;
            }
            return i3 + 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == mo135139b(z2) ? mo135129a(z2) : i3 + 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: a */
    public final int m135127a(int i3, C21439b c21439b, C21441d c21441d, int i4, boolean z2) {
        int i5 = mo135133a(i3, c21439b, false).f151188d;
        if (mo135135a(i5, c21441d, 0L).f151216q != i3) {
            return i3 + 1;
        }
        int iMo135126a = mo135126a(i5, i4, z2);
        if (iMo135126a == -1) {
            return -1;
        }
        return mo135135a(iMo135126a, c21441d, 0L).f151215p;
    }

    /* JADX INFO: renamed from: a */
    public abstract int mo135128a(Object obj);

    /* JADX INFO: renamed from: a */
    public int mo135129a(boolean z2) {
        return m135140c() ? -1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final Pair<Object, Long> m135130a(C21441d c21441d, C21439b c21439b, int i3, long j3) {
        Pair<Object, Long> pairM135131a = m135131a(c21441d, c21439b, i3, j3, 0L);
        pairM135131a.getClass();
        return pairM135131a;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final Pair<Object, Long> m135131a(C21441d c21441d, C21439b c21439b, int i3, long j3, long j4) {
        C21988le.m138529a(i3, mo135137b());
        mo135135a(i3, c21441d, j4);
        if (j3 == C16907C.TIME_UNSET) {
            j3 = c21441d.f151213n;
            if (j3 == C16907C.TIME_UNSET) {
                return null;
            }
        }
        int i4 = c21441d.f151215p;
        mo135133a(i4, c21439b, false);
        while (i4 < c21441d.f151216q && c21439b.f151190f != j3) {
            int i5 = i4 + 1;
            if (mo135133a(i5, c21439b, false).f151190f > j3) {
                break;
            }
            i4 = i5;
        }
        mo135133a(i4, c21439b, true);
        long jMin = j3 - c21439b.f151190f;
        long j5 = c21439b.f151189e;
        if (j5 != C16907C.TIME_UNSET) {
            jMin = Math.min(jMin, j5 - 1);
        }
        long jMax = Math.max(0L, jMin);
        Object obj = c21439b.f151187c;
        obj.getClass();
        return Pair.create(obj, Long.valueOf(jMax));
    }

    /* JADX INFO: renamed from: a */
    public final C21439b m135132a(int i3, C21439b c21439b) {
        return mo135133a(i3, c21439b, false);
    }

    /* JADX INFO: renamed from: a */
    public abstract C21439b mo135133a(int i3, C21439b c21439b, boolean z2);

    /* JADX INFO: renamed from: a */
    public C21439b mo135134a(Object obj, C21439b c21439b) {
        return mo135133a(mo135128a(obj), c21439b, true);
    }

    /* JADX INFO: renamed from: a */
    public abstract C21441d mo135135a(int i3, C21441d c21441d, long j3);

    /* JADX INFO: renamed from: a */
    public abstract Object mo135136a(int i3);

    /* JADX INFO: renamed from: b */
    public abstract int mo135137b();

    /* JADX INFO: renamed from: b */
    public int mo135138b(int i3, int i4, boolean z2) {
        if (i4 == 0) {
            if (i3 == mo135129a(z2)) {
                return -1;
            }
            return i3 - 1;
        }
        if (i4 == 1) {
            return i3;
        }
        if (i4 == 2) {
            return i3 == mo135129a(z2) ? mo135139b(z2) : i3 - 1;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: b */
    public int mo135139b(boolean z2) {
        if (m135140c()) {
            return -1;
        }
        return mo135137b() - 1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m135140c() {
        return mo135137b() == 0;
    }

    public final boolean equals(@Nullable Object obj) {
        int iMo135139b;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cy1)) {
            return false;
        }
        cy1 cy1Var = (cy1) obj;
        if (cy1Var.mo135137b() != mo135137b() || cy1Var.mo135125a() != mo135125a()) {
            return false;
        }
        C21441d c21441d = new C21441d();
        C21439b c21439b = new C21439b();
        C21441d c21441d2 = new C21441d();
        C21439b c21439b2 = new C21439b();
        for (int i3 = 0; i3 < mo135137b(); i3++) {
            if (!mo135135a(i3, c21441d, 0L).equals(cy1Var.mo135135a(i3, c21441d2, 0L))) {
                return false;
            }
        }
        for (int i4 = 0; i4 < mo135125a(); i4++) {
            if (!mo135133a(i4, c21439b, true).equals(cy1Var.mo135133a(i4, c21439b2, true))) {
                return false;
            }
        }
        int iMo135129a = mo135129a(true);
        if (iMo135129a != cy1Var.mo135129a(true) || (iMo135139b = mo135139b(true)) != cy1Var.mo135139b(true)) {
            return false;
        }
        while (iMo135129a != iMo135139b) {
            int iMo135126a = mo135126a(iMo135129a, 0, true);
            if (iMo135126a != cy1Var.mo135126a(iMo135129a, 0, true)) {
                return false;
            }
            iMo135129a = iMo135126a;
        }
        return true;
    }

    public final int hashCode() {
        C21441d c21441d = new C21441d();
        C21439b c21439b = new C21439b();
        int iMo135137b = mo135137b() + 217;
        for (int i3 = 0; i3 < mo135137b(); i3++) {
            iMo135137b = (iMo135137b * 31) + mo135135a(i3, c21441d, 0L).hashCode();
        }
        int iMo135125a = mo135125a() + (iMo135137b * 31);
        for (int i4 = 0; i4 < mo135125a(); i4++) {
            iMo135125a = (iMo135125a * 31) + mo135133a(i4, c21439b, true).hashCode();
        }
        int iMo135129a = mo135129a(true);
        while (iMo135129a != -1) {
            iMo135125a = (iMo135125a * 31) + iMo135129a;
            iMo135129a = mo135126a(iMo135129a, 0, true);
        }
        return iMo135125a;
    }
}
