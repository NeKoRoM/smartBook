package com.applovin.impl;

import android.net.Uri;
import android.os.Bundle;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.applovin.impl.u */
/* JADX INFO: loaded from: classes10.dex */
public final class C5151u implements InterfaceC4781o2 {

    /* JADX INFO: renamed from: h */
    public static final C5151u f59315h = new C5151u(null, new a[0], 0, C16907C.TIME_UNSET, 0);

    /* JADX INFO: renamed from: i */
    private static final a f59316i = new a(0).m52753c(0);

    /* JADX INFO: renamed from: j */
    public static final InterfaceC4781o2.a f59317j = new InterfaceC4781o2.a() { // from class: com.applovin.impl.r60
        @Override // com.applovin.impl.InterfaceC4781o2.a
        /* JADX INFO: renamed from: a */
        public final InterfaceC4781o2 mo46319a(Bundle bundle) {
            return C5151u.m52738a(bundle);
        }
    };

    /* JADX INFO: renamed from: a */
    public final Object f59318a;

    /* JADX INFO: renamed from: b */
    public final int f59319b;

    /* JADX INFO: renamed from: c */
    public final long f59320c;

    /* JADX INFO: renamed from: d */
    public final long f59321d;

    /* JADX INFO: renamed from: f */
    public final int f59322f;

    /* JADX INFO: renamed from: g */
    private final a[] f59323g;

    /* JADX INFO: renamed from: com.applovin.impl.u$a */
    /* JADX INFO: loaded from: classes5.dex */
    public static final class a implements InterfaceC4781o2 {

        /* JADX INFO: renamed from: i */
        public static final InterfaceC4781o2.a f59324i = new InterfaceC4781o2.a() { // from class: com.applovin.impl.s60
            @Override // com.applovin.impl.InterfaceC4781o2.a
            /* JADX INFO: renamed from: a */
            public final InterfaceC4781o2 mo46319a(Bundle bundle) {
                return C5151u.a.m52745a(bundle);
            }
        };

        /* JADX INFO: renamed from: a */
        public final long f59325a;

        /* JADX INFO: renamed from: b */
        public final int f59326b;

        /* JADX INFO: renamed from: c */
        public final Uri[] f59327c;

        /* JADX INFO: renamed from: d */
        public final int[] f59328d;

        /* JADX INFO: renamed from: f */
        public final long[] f59329f;

        /* JADX INFO: renamed from: g */
        public final long f59330g;

        /* JADX INFO: renamed from: h */
        public final boolean f59331h;

        public a(long j3) {
            this(j3, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        private a(long j3, int i3, int[] iArr, Uri[] uriArr, long[] jArr, long j4, boolean z2) {
            AbstractC4198b1.m46366a(iArr.length == uriArr.length);
            this.f59325a = j3;
            this.f59326b = i3;
            this.f59328d = iArr;
            this.f59327c = uriArr;
            this.f59329f = jArr;
            this.f59330g = j4;
            this.f59331h = z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static a m52745a(Bundle bundle) {
            long j3 = bundle.getLong(m52749b(0));
            int i3 = bundle.getInt(m52749b(1), -1);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(m52749b(2));
            int[] intArray = bundle.getIntArray(m52749b(3));
            long[] longArray = bundle.getLongArray(m52749b(4));
            long j4 = bundle.getLong(m52749b(5));
            boolean z2 = bundle.getBoolean(m52749b(6));
            if (intArray == null) {
                intArray = new int[0];
            }
            return new a(j3, i3, intArray, parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, j4, z2);
        }

        /* JADX INFO: renamed from: a */
        private static int[] m52746a(int[] iArr, int i3) {
            int length = iArr.length;
            int iMax = Math.max(i3, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: renamed from: a */
        private static long[] m52747a(long[] jArr, int i3) {
            int length = jArr.length;
            int iMax = Math.max(i3, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, C16907C.TIME_UNSET);
            return jArrCopyOf;
        }

        /* JADX INFO: renamed from: b */
        private static String m52749b(int i3) {
            return Integer.toString(i3, 36);
        }

        /* JADX INFO: renamed from: a */
        public int m52750a() {
            return m52751a(-1);
        }

        /* JADX INFO: renamed from: a */
        public int m52751a(int i3) {
            int i4;
            int i5 = i3 + 1;
            while (true) {
                int[] iArr = this.f59328d;
                if (i5 >= iArr.length || this.f59331h || (i4 = iArr[i5]) == 0 || i4 == 1) {
                    break;
                }
                i5++;
            }
            return i5;
        }

        /* JADX INFO: renamed from: b */
        public boolean m52752b() {
            if (this.f59326b == -1) {
                return true;
            }
            for (int i3 = 0; i3 < this.f59326b; i3++) {
                int i4 = this.f59328d[i3];
                if (i4 == 0 || i4 == 1) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: c */
        public a m52753c(int i3) {
            int[] iArrM52746a = m52746a(this.f59328d, i3);
            long[] jArrM52747a = m52747a(this.f59329f, i3);
            return new a(this.f59325a, i3, iArrM52746a, (Uri[]) Arrays.copyOf(this.f59327c, i3), jArrM52747a, this.f59330g, this.f59331h);
        }

        /* JADX INFO: renamed from: c */
        public boolean m52754c() {
            return this.f59326b == -1 || m52750a() < this.f59326b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f59325a == aVar.f59325a && this.f59326b == aVar.f59326b && Arrays.equals(this.f59327c, aVar.f59327c) && Arrays.equals(this.f59328d, aVar.f59328d) && Arrays.equals(this.f59329f, aVar.f59329f) && this.f59330g == aVar.f59330g && this.f59331h == aVar.f59331h;
        }

        public int hashCode() {
            int i3 = this.f59326b * 31;
            long j3 = this.f59325a;
            int iHashCode = (((((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f59327c)) * 31) + Arrays.hashCode(this.f59328d)) * 31) + Arrays.hashCode(this.f59329f)) * 31;
            long j4 = this.f59330g;
            return ((iHashCode + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f59331h ? 1 : 0);
        }
    }

    private C5151u(Object obj, a[] aVarArr, long j3, long j4, int i3) {
        this.f59318a = obj;
        this.f59320c = j3;
        this.f59321d = j4;
        this.f59319b = aVarArr.length + i3;
        this.f59323g = aVarArr;
        this.f59322f = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C5151u m52738a(Bundle bundle) {
        a[] aVarArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(m52741b(1));
        if (parcelableArrayList == null) {
            aVarArr = new a[0];
        } else {
            a[] aVarArr2 = new a[parcelableArrayList.size()];
            for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                aVarArr2[i3] = (a) a.f59324i.mo46319a((Bundle) parcelableArrayList.get(i3));
            }
            aVarArr = aVarArr2;
        }
        return new C5151u(null, aVarArr, bundle.getLong(m52741b(2), 0L), bundle.getLong(m52741b(3), C16907C.TIME_UNSET), bundle.getInt(m52741b(4)));
    }

    /* JADX INFO: renamed from: a */
    private boolean m52739a(long j3, long j4, int i3) {
        if (j3 == Long.MIN_VALUE) {
            return false;
        }
        long j5 = m52743a(i3).f59325a;
        if (j5 == Long.MIN_VALUE) {
            return j4 == C16907C.TIME_UNSET || j3 < j4;
        }
        return j3 < j5;
    }

    /* JADX INFO: renamed from: b */
    private static String m52741b(int i3) {
        return Integer.toString(i3, 36);
    }

    /* JADX INFO: renamed from: a */
    public int m52742a(long j3, long j4) {
        if (j3 == Long.MIN_VALUE) {
            return -1;
        }
        if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
            return -1;
        }
        int i3 = this.f59322f;
        while (i3 < this.f59319b && ((m52743a(i3).f59325a != Long.MIN_VALUE && m52743a(i3).f59325a <= j3) || !m52743a(i3).m52754c())) {
            i3++;
        }
        if (i3 < this.f59319b) {
            return i3;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public a m52743a(int i3) {
        int i4 = this.f59322f;
        return i3 < i4 ? f59316i : this.f59323g[i3 - i4];
    }

    /* JADX INFO: renamed from: b */
    public int m52744b(long j3, long j4) {
        int i3 = this.f59319b - 1;
        while (i3 >= 0 && m52739a(j3, j4, i3)) {
            i3--;
        }
        if (i3 < 0 || !m52743a(i3).m52752b()) {
            return -1;
        }
        return i3;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C5151u.class != obj.getClass()) {
            return false;
        }
        C5151u c5151u = (C5151u) obj;
        return AbstractC5288xp.m53949a(this.f59318a, c5151u.f59318a) && this.f59319b == c5151u.f59319b && this.f59320c == c5151u.f59320c && this.f59321d == c5151u.f59321d && this.f59322f == c5151u.f59322f && Arrays.equals(this.f59323g, c5151u.f59323g);
    }

    public int hashCode() {
        int i3 = this.f59319b * 31;
        Object obj = this.f59318a;
        return ((((((((i3 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f59320c)) * 31) + ((int) this.f59321d)) * 31) + this.f59322f) * 31) + Arrays.hashCode(this.f59323g);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f59318a);
        sb.append(", adResumePositionUs=");
        sb.append(this.f59320c);
        sb.append(", adGroups=[");
        for (int i3 = 0; i3 < this.f59323g.length; i3++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f59323g[i3].f59325a);
            sb.append(", ads=[");
            for (int i4 = 0; i4 < this.f59323g[i3].f59328d.length; i4++) {
                sb.append("ad(state=");
                int i5 = this.f59323g[i3].f59328d[i4];
                if (i5 == 0) {
                    sb.append('_');
                } else if (i5 == 1) {
                    sb.append('R');
                } else if (i5 == 2) {
                    sb.append('S');
                } else if (i5 == 3) {
                    sb.append('P');
                } else if (i5 != 4) {
                    sb.append('?');
                } else {
                    sb.append('!');
                }
                sb.append(", durationUs=");
                sb.append(this.f59323g[i3].f59329f[i4]);
                sb.append(')');
                if (i4 < this.f59323g[i3].f59328d.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i3 < this.f59323g.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
