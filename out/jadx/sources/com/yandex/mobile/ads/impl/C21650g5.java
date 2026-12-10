package com.yandex.mobile.ads.impl;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.CheckResult;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g5 */
/* JADX INFO: loaded from: classes10.dex */
public final class C21650g5 implements InterfaceC21614fk {

    /* JADX INFO: renamed from: h */
    public static final C21650g5 f152669h = new C21650g5(null, new a[0], 0, C16907C.TIME_UNSET, 0);

    /* JADX INFO: renamed from: i */
    private static final a f152670i = new a(0, -1, new int[0], new Uri[0], new long[0], 0, false).m136597a();

    /* JADX INFO: renamed from: j */
    public static final InterfaceC21614fk.a<C21650g5> f152671j = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.nk2
        @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
        public final InterfaceC21614fk fromBundle(Bundle bundle) {
            return C21650g5.m136591a(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    @Nullable
    public final Object f152672b;

    /* JADX INFO: renamed from: c */
    public final int f152673c;

    /* JADX INFO: renamed from: d */
    public final long f152674d;

    /* JADX INFO: renamed from: e */
    public final long f152675e;

    /* JADX INFO: renamed from: f */
    public final int f152676f;

    /* JADX INFO: renamed from: g */
    private final a[] f152677g;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.g5$a */
    /* JADX INFO: loaded from: classes8.dex */
    public static final class a implements InterfaceC21614fk {

        /* JADX INFO: renamed from: i */
        public static final InterfaceC21614fk.a<a> f152678i = new InterfaceC21614fk.a() { // from class: com.yandex.mobile.ads.impl.ok2
            @Override // com.yandex.mobile.ads.impl.InterfaceC21614fk.a
            public final InterfaceC21614fk fromBundle(Bundle bundle) {
                return C21650g5.a.m136594a(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final long f152679b;

        /* JADX INFO: renamed from: c */
        public final int f152680c;

        /* JADX INFO: renamed from: d */
        public final Uri[] f152681d;

        /* JADX INFO: renamed from: e */
        public final int[] f152682e;

        /* JADX INFO: renamed from: f */
        public final long[] f152683f;

        /* JADX INFO: renamed from: g */
        public final long f152684g;

        /* JADX INFO: renamed from: h */
        public final boolean f152685h;

        private a(long j3, int i3, int[] iArr, Uri[] uriArr, long[] jArr, long j4, boolean z2) {
            C21988le.m138531a(iArr.length == uriArr.length);
            this.f152679b = j3;
            this.f152680c = i3;
            this.f152682e = iArr;
            this.f152681d = uriArr;
            this.f152683f = jArr;
            this.f152684g = j4;
            this.f152685h = z2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static a m136594a(Bundle bundle) {
            long j3 = bundle.getLong(Integer.toString(0, 36));
            int i3 = bundle.getInt(Integer.toString(1, 36), -1);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(2, 36));
            int[] intArray = bundle.getIntArray(Integer.toString(3, 36));
            long[] longArray = bundle.getLongArray(Integer.toString(4, 36));
            return new a(j3, i3, intArray == null ? new int[0] : intArray, parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, bundle.getLong(Integer.toString(5, 36)), bundle.getBoolean(Integer.toString(6, 36)));
        }

        /* JADX INFO: renamed from: a */
        public final int m136596a(@IntRange int i3) {
            int i4;
            int i5 = i3 + 1;
            while (true) {
                int[] iArr = this.f152682e;
                if (i5 >= iArr.length || this.f152685h || (i4 = iArr[i5]) == 0 || i4 == 1) {
                    break;
                }
                i5++;
            }
            return i5;
        }

        @CheckResult
        /* JADX INFO: renamed from: a */
        public final a m136597a() {
            int[] iArr = this.f152682e;
            int length = iArr.length;
            int iMax = Math.max(0, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            long[] jArr = this.f152683f;
            int length2 = jArr.length;
            int iMax2 = Math.max(0, length2);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax2);
            Arrays.fill(jArrCopyOf, length2, iMax2, C16907C.TIME_UNSET);
            return new a(this.f152679b, 0, iArrCopyOf, (Uri[]) Arrays.copyOf(this.f152681d, 0), jArrCopyOf, this.f152684g, this.f152685h);
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f152679b == aVar.f152679b && this.f152680c == aVar.f152680c && Arrays.equals(this.f152681d, aVar.f152681d) && Arrays.equals(this.f152682e, aVar.f152682e) && Arrays.equals(this.f152683f, aVar.f152683f) && this.f152684g == aVar.f152684g && this.f152685h == aVar.f152685h;
        }

        public final int hashCode() {
            int i3 = this.f152680c * 31;
            long j3 = this.f152679b;
            int iHashCode = (Arrays.hashCode(this.f152683f) + ((Arrays.hashCode(this.f152682e) + ((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f152681d)) * 31)) * 31)) * 31;
            long j4 = this.f152684g;
            return ((iHashCode + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f152685h ? 1 : 0);
        }
    }

    private C21650g5(@Nullable Object obj, a[] aVarArr, long j3, long j4, int i3) {
        this.f152672b = obj;
        this.f152674d = j3;
        this.f152675e = j4;
        this.f152673c = aVarArr.length + i3;
        this.f152677g = aVarArr;
        this.f152676f = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static C21650g5 m136591a(Bundle bundle) {
        a[] aVarArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(Integer.toString(1, 36));
        if (parcelableArrayList == null) {
            aVarArr = new a[0];
        } else {
            a[] aVarArr2 = new a[parcelableArrayList.size()];
            for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                aVarArr2[i3] = (a) a.f152678i.fromBundle((Bundle) parcelableArrayList.get(i3));
            }
            aVarArr = aVarArr2;
        }
        return new C21650g5(null, aVarArr, bundle.getLong(Integer.toString(2, 36), 0L), bundle.getLong(Integer.toString(3, 36), C16907C.TIME_UNSET), bundle.getInt(Integer.toString(4, 36)));
    }

    /* JADX INFO: renamed from: a */
    public final a m136593a(@IntRange int i3) {
        int i4 = this.f152676f;
        return i3 < i4 ? f152670i : this.f152677g[i3 - i4];
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C21650g5.class != obj.getClass()) {
            return false;
        }
        C21650g5 c21650g5 = (C21650g5) obj;
        return u12.m141302a(this.f152672b, c21650g5.f152672b) && this.f152673c == c21650g5.f152673c && this.f152674d == c21650g5.f152674d && this.f152675e == c21650g5.f152675e && this.f152676f == c21650g5.f152676f && Arrays.equals(this.f152677g, c21650g5.f152677g);
    }

    public final int hashCode() {
        int i3 = this.f152673c * 31;
        Object obj = this.f152672b;
        return ((((((((i3 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f152674d)) * 31) + ((int) this.f152675e)) * 31) + this.f152676f) * 31) + Arrays.hashCode(this.f152677g);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("AdPlaybackState(adsId=");
        sb.append(this.f152672b);
        sb.append(", adResumePositionUs=");
        sb.append(this.f152674d);
        sb.append(", adGroups=[");
        for (int i3 = 0; i3 < this.f152677g.length; i3++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f152677g[i3].f152679b);
            sb.append(", ads=[");
            for (int i4 = 0; i4 < this.f152677g[i3].f152682e.length; i4++) {
                sb.append("ad(state=");
                int i5 = this.f152677g[i3].f152682e[i4];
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
                sb.append(this.f152677g[i3].f152683f[i4]);
                sb.append(')');
                if (i4 < this.f152677g[i3].f152682e.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i3 < this.f152677g.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
