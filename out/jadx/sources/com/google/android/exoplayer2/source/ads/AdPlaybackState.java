package com.google.android.exoplayer2.source.ads;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
@Deprecated
public final class AdPlaybackState implements Bundleable {

    /* JADX INFO: renamed from: i */
    public static final AdPlaybackState f77312i = new AdPlaybackState(null, new AdGroup[0], 0, C16907C.TIME_UNSET, 0);

    /* JADX INFO: renamed from: j */
    private static final AdGroup f77313j = new AdGroup(0).m71073k(0);

    /* JADX INFO: renamed from: k */
    private static final String f77314k = Util.m74051q0(1);

    /* JADX INFO: renamed from: l */
    private static final String f77315l = Util.m74051q0(2);

    /* JADX INFO: renamed from: m */
    private static final String f77316m = Util.m74051q0(3);

    /* JADX INFO: renamed from: n */
    private static final String f77317n = Util.m74051q0(4);

    /* JADX INFO: renamed from: o */
    public static final Bundleable.Creator f77318o = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.source.ads.a
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return AdPlaybackState.m71048c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final Object f77319b;

    /* JADX INFO: renamed from: c */
    public final int f77320c;

    /* JADX INFO: renamed from: d */
    public final long f77321d;

    /* JADX INFO: renamed from: f */
    public final long f77322f;

    /* JADX INFO: renamed from: g */
    public final int f77323g;

    /* JADX INFO: renamed from: h */
    private final AdGroup[] f77324h;

    /* JADX INFO: loaded from: classes2.dex */
    public static final class AdGroup implements Bundleable {

        /* JADX INFO: renamed from: k */
        private static final String f77325k = Util.m74051q0(0);

        /* JADX INFO: renamed from: l */
        private static final String f77326l = Util.m74051q0(1);

        /* JADX INFO: renamed from: m */
        private static final String f77327m = Util.m74051q0(2);

        /* JADX INFO: renamed from: n */
        private static final String f77328n = Util.m74051q0(3);

        /* JADX INFO: renamed from: o */
        private static final String f77329o = Util.m74051q0(4);

        /* JADX INFO: renamed from: p */
        private static final String f77330p = Util.m74051q0(5);

        /* JADX INFO: renamed from: q */
        private static final String f77331q = Util.m74051q0(6);

        /* JADX INFO: renamed from: r */
        private static final String f77332r = Util.m74051q0(7);

        /* JADX INFO: renamed from: s */
        public static final Bundleable.Creator f77333s = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.source.ads.b
            @Override // com.google.android.exoplayer2.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return AdPlaybackState.AdGroup.m71067e(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final long f77334b;

        /* JADX INFO: renamed from: c */
        public final int f77335c;

        /* JADX INFO: renamed from: d */
        public final int f77336d;

        /* JADX INFO: renamed from: f */
        public final Uri[] f77337f;

        /* JADX INFO: renamed from: g */
        public final int[] f77338g;

        /* JADX INFO: renamed from: h */
        public final long[] f77339h;

        /* JADX INFO: renamed from: i */
        public final long f77340i;

        /* JADX INFO: renamed from: j */
        public final boolean f77341j;

        public AdGroup(long j3) {
            this(j3, -1, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        private AdGroup(long j3, int i3, int i4, int[] iArr, Uri[] uriArr, long[] jArr, long j4, boolean z2) {
            Assertions.m73582a(iArr.length == uriArr.length);
            this.f77334b = j3;
            this.f77335c = i3;
            this.f77336d = i4;
            this.f77338g = iArr;
            this.f77337f = uriArr;
            this.f77339h = jArr;
            this.f77340i = j4;
            this.f77341j = z2;
        }

        /* JADX INFO: renamed from: c */
        private static long[] m71065c(long[] jArr, int i3) {
            int length = jArr.length;
            int iMax = Math.max(i3, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, C16907C.TIME_UNSET);
            return jArrCopyOf;
        }

        /* JADX INFO: renamed from: d */
        private static int[] m71066d(int[] iArr, int i3) {
            int length = iArr.length;
            int iMax = Math.max(i3, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static AdGroup m71067e(Bundle bundle) {
            long j3 = bundle.getLong(f77325k);
            int i3 = bundle.getInt(f77326l);
            int i4 = bundle.getInt(f77332r);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f77327m);
            int[] intArray = bundle.getIntArray(f77328n);
            long[] longArray = bundle.getLongArray(f77329o);
            long j4 = bundle.getLong(f77330p);
            boolean z2 = bundle.getBoolean(f77331q);
            if (intArray == null) {
                intArray = new int[0];
            }
            return new AdGroup(j3, i3, i4, intArray, parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, j4, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public boolean m71068i() {
            return this.f77341j && this.f77334b == Long.MIN_VALUE && this.f77335c == -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || AdGroup.class != obj.getClass()) {
                return false;
            }
            AdGroup adGroup = (AdGroup) obj;
            return this.f77334b == adGroup.f77334b && this.f77335c == adGroup.f77335c && this.f77336d == adGroup.f77336d && Arrays.equals(this.f77337f, adGroup.f77337f) && Arrays.equals(this.f77338g, adGroup.f77338g) && Arrays.equals(this.f77339h, adGroup.f77339h) && this.f77340i == adGroup.f77340i && this.f77341j == adGroup.f77341j;
        }

        /* JADX INFO: renamed from: f */
        public int m71069f() {
            return m71070g(-1);
        }

        /* JADX INFO: renamed from: g */
        public int m71070g(int i3) {
            int i4;
            int i5 = i3 + 1;
            while (true) {
                int[] iArr = this.f77338g;
                if (i5 >= iArr.length || this.f77341j || (i4 = iArr[i5]) == 0 || i4 == 1) {
                    break;
                }
                i5++;
            }
            return i5;
        }

        /* JADX INFO: renamed from: h */
        public boolean m71071h() {
            if (this.f77335c == -1) {
                return true;
            }
            for (int i3 = 0; i3 < this.f77335c; i3++) {
                int i4 = this.f77338g[i3];
                if (i4 == 0 || i4 == 1) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i3 = ((this.f77335c * 31) + this.f77336d) * 31;
            long j3 = this.f77334b;
            int iHashCode = (((((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f77337f)) * 31) + Arrays.hashCode(this.f77338g)) * 31) + Arrays.hashCode(this.f77339h)) * 31;
            long j4 = this.f77340i;
            return ((iHashCode + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f77341j ? 1 : 0);
        }

        /* JADX INFO: renamed from: j */
        public boolean m71072j() {
            return this.f77335c == -1 || m71069f() < this.f77335c;
        }

        /* JADX INFO: renamed from: k */
        public AdGroup m71073k(int i3) {
            int[] iArrM71066d = m71066d(this.f77338g, i3);
            long[] jArrM71065c = m71065c(this.f77339h, i3);
            return new AdGroup(this.f77334b, i3, this.f77336d, iArrM71066d, (Uri[]) Arrays.copyOf(this.f77337f, i3), jArrM71065c, this.f77340i, this.f77341j);
        }

        /* JADX INFO: renamed from: l */
        public AdGroup m71074l(long[] jArr) {
            int length = jArr.length;
            Uri[] uriArr = this.f77337f;
            if (length < uriArr.length) {
                jArr = m71065c(jArr, uriArr.length);
            } else if (this.f77335c != -1 && jArr.length > uriArr.length) {
                jArr = Arrays.copyOf(jArr, uriArr.length);
            }
            return new AdGroup(this.f77334b, this.f77335c, this.f77336d, this.f77338g, this.f77337f, jArr, this.f77340i, this.f77341j);
        }

        /* JADX INFO: renamed from: m */
        public AdGroup m71075m(int i3, int i4) {
            int i5 = this.f77335c;
            Assertions.m73582a(i5 == -1 || i4 < i5);
            int[] iArrM71066d = m71066d(this.f77338g, i4 + 1);
            int i6 = iArrM71066d[i4];
            Assertions.m73582a(i6 == 0 || i6 == 1 || i6 == i3);
            long[] jArrM71065c = this.f77339h;
            if (jArrM71065c.length != iArrM71066d.length) {
                jArrM71065c = m71065c(jArrM71065c, iArrM71066d.length);
            }
            long[] jArr = jArrM71065c;
            Uri[] uriArr = this.f77337f;
            if (uriArr.length != iArrM71066d.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, iArrM71066d.length);
            }
            Uri[] uriArr2 = uriArr;
            iArrM71066d[i4] = i3;
            return new AdGroup(this.f77334b, this.f77335c, this.f77336d, iArrM71066d, uriArr2, jArr, this.f77340i, this.f77341j);
        }

        /* JADX INFO: renamed from: n */
        public AdGroup m71076n() {
            if (this.f77335c == -1) {
                return new AdGroup(this.f77334b, 0, this.f77336d, new int[0], new Uri[0], new long[0], this.f77340i, this.f77341j);
            }
            int[] iArr = this.f77338g;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = iArrCopyOf[i3];
                if (i4 == 1 || i4 == 0) {
                    iArrCopyOf[i3] = 2;
                }
            }
            return new AdGroup(this.f77334b, length, this.f77336d, iArrCopyOf, this.f77337f, this.f77339h, this.f77340i, this.f77341j);
        }

        @Override // com.google.android.exoplayer2.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(f77325k, this.f77334b);
            bundle.putInt(f77326l, this.f77335c);
            bundle.putInt(f77332r, this.f77336d);
            bundle.putParcelableArrayList(f77327m, new ArrayList<>(Arrays.asList(this.f77337f)));
            bundle.putIntArray(f77328n, this.f77338g);
            bundle.putLongArray(f77329o, this.f77339h);
            bundle.putLong(f77330p, this.f77340i);
            bundle.putBoolean(f77331q, this.f77341j);
            return bundle;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdState {
    }

    public AdPlaybackState(Object obj, long... jArr) {
        this(obj, m71047b(jArr), 0L, C16907C.TIME_UNSET, 0);
    }

    private AdPlaybackState(Object obj, AdGroup[] adGroupArr, long j3, long j4, int i3) {
        this.f77319b = obj;
        this.f77321d = j3;
        this.f77322f = j4;
        this.f77320c = adGroupArr.length + i3;
        this.f77324h = adGroupArr;
        this.f77323g = i3;
    }

    /* JADX INFO: renamed from: b */
    private static AdGroup[] m71047b(long[] jArr) {
        int length = jArr.length;
        AdGroup[] adGroupArr = new AdGroup[length];
        for (int i3 = 0; i3 < length; i3++) {
            adGroupArr[i3] = new AdGroup(jArr[i3]);
        }
        return adGroupArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static AdPlaybackState m71048c(Bundle bundle) {
        AdGroup[] adGroupArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f77314k);
        if (parcelableArrayList == null) {
            adGroupArr = new AdGroup[0];
        } else {
            AdGroup[] adGroupArr2 = new AdGroup[parcelableArrayList.size()];
            for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                adGroupArr2[i3] = (AdGroup) AdGroup.f77333s.fromBundle((Bundle) parcelableArrayList.get(i3));
            }
            adGroupArr = adGroupArr2;
        }
        String str = f77315l;
        AdPlaybackState adPlaybackState = f77312i;
        return new AdPlaybackState(null, adGroupArr, bundle.getLong(str, adPlaybackState.f77321d), bundle.getLong(f77316m, adPlaybackState.f77322f), bundle.getInt(f77317n, adPlaybackState.f77323g));
    }

    /* JADX INFO: renamed from: i */
    private boolean m71049i(long j3, long j4, int i3) {
        if (j3 == Long.MIN_VALUE) {
            return false;
        }
        AdGroup adGroupM71050d = m71050d(i3);
        long j5 = adGroupM71050d.f77334b;
        if (j5 == Long.MIN_VALUE) {
            return j4 == C16907C.TIME_UNSET || (adGroupM71050d.f77341j && adGroupM71050d.f77335c == -1) || j3 < j4;
        }
        return j3 < j5;
    }

    /* JADX INFO: renamed from: d */
    public AdGroup m71050d(int i3) {
        int i4 = this.f77323g;
        return i3 < i4 ? f77313j : this.f77324h[i3 - i4];
    }

    /* JADX INFO: renamed from: e */
    public int m71051e(long j3, long j4) {
        if (j3 == Long.MIN_VALUE) {
            return -1;
        }
        if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
            return -1;
        }
        int i3 = this.f77323g;
        while (i3 < this.f77320c && ((m71050d(i3).f77334b != Long.MIN_VALUE && m71050d(i3).f77334b <= j3) || !m71050d(i3).m71072j())) {
            i3++;
        }
        if (i3 < this.f77320c) {
            return i3;
        }
        return -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || AdPlaybackState.class != obj.getClass()) {
            return false;
        }
        AdPlaybackState adPlaybackState = (AdPlaybackState) obj;
        return Util.m74015c(this.f77319b, adPlaybackState.f77319b) && this.f77320c == adPlaybackState.f77320c && this.f77321d == adPlaybackState.f77321d && this.f77322f == adPlaybackState.f77322f && this.f77323g == adPlaybackState.f77323g && Arrays.equals(this.f77324h, adPlaybackState.f77324h);
    }

    /* JADX INFO: renamed from: f */
    public int m71052f(long j3, long j4) {
        int i3 = this.f77320c - 1;
        int i4 = i3 - (m71054h(i3) ? 1 : 0);
        while (i4 >= 0 && m71049i(j3, j4, i4)) {
            i4--;
        }
        if (i4 < 0 || !m71050d(i4).m71071h()) {
            return -1;
        }
        return i4;
    }

    /* JADX INFO: renamed from: g */
    public boolean m71053g(int i3, int i4) {
        AdGroup adGroupM71050d;
        int i5;
        return i3 < this.f77320c && (i5 = (adGroupM71050d = m71050d(i3)).f77335c) != -1 && i4 < i5 && adGroupM71050d.f77338g[i4] == 4;
    }

    /* JADX INFO: renamed from: h */
    public boolean m71054h(int i3) {
        return i3 == this.f77320c - 1 && m71050d(i3).m71068i();
    }

    public int hashCode() {
        int i3 = this.f77320c * 31;
        Object obj = this.f77319b;
        return ((((((((i3 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f77321d)) * 31) + ((int) this.f77322f)) * 31) + this.f77323g) * 31) + Arrays.hashCode(this.f77324h);
    }

    /* JADX INFO: renamed from: j */
    public AdPlaybackState m71055j(int i3, int i4) {
        Assertions.m73582a(i4 > 0);
        int i5 = i3 - this.f77323g;
        AdGroup[] adGroupArr = this.f77324h;
        if (adGroupArr[i5].f77335c == i4) {
            return this;
        }
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m73970G0(adGroupArr, adGroupArr.length);
        adGroupArr2[i5] = this.f77324h[i5].m71073k(i4);
        return new AdPlaybackState(this.f77319b, adGroupArr2, this.f77321d, this.f77322f, this.f77323g);
    }

    /* JADX INFO: renamed from: k */
    public AdPlaybackState m71056k(long[][] jArr) {
        Assertions.m73588g(this.f77323g == 0);
        AdGroup[] adGroupArr = this.f77324h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m73970G0(adGroupArr, adGroupArr.length);
        for (int i3 = 0; i3 < this.f77320c; i3++) {
            adGroupArr2[i3] = adGroupArr2[i3].m71074l(jArr[i3]);
        }
        return new AdPlaybackState(this.f77319b, adGroupArr2, this.f77321d, this.f77322f, this.f77323g);
    }

    /* JADX INFO: renamed from: l */
    public AdPlaybackState m71057l(int i3, int i4) {
        int i5 = i3 - this.f77323g;
        AdGroup[] adGroupArr = this.f77324h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m73970G0(adGroupArr, adGroupArr.length);
        adGroupArr2[i5] = adGroupArr2[i5].m71075m(4, i4);
        return new AdPlaybackState(this.f77319b, adGroupArr2, this.f77321d, this.f77322f, this.f77323g);
    }

    /* JADX INFO: renamed from: m */
    public AdPlaybackState m71058m(long j3) {
        return this.f77321d == j3 ? this : new AdPlaybackState(this.f77319b, this.f77324h, j3, this.f77322f, this.f77323g);
    }

    /* JADX INFO: renamed from: n */
    public AdPlaybackState m71059n(long j3) {
        return this.f77322f == j3 ? this : new AdPlaybackState(this.f77319b, this.f77324h, this.f77321d, j3, this.f77323g);
    }

    /* JADX INFO: renamed from: o */
    public AdPlaybackState m71060o(int i3, int i4) {
        int i5 = i3 - this.f77323g;
        AdGroup[] adGroupArr = this.f77324h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m73970G0(adGroupArr, adGroupArr.length);
        adGroupArr2[i5] = adGroupArr2[i5].m71075m(3, i4);
        return new AdPlaybackState(this.f77319b, adGroupArr2, this.f77321d, this.f77322f, this.f77323g);
    }

    /* JADX INFO: renamed from: p */
    public AdPlaybackState m71061p(int i3, int i4) {
        int i5 = i3 - this.f77323g;
        AdGroup[] adGroupArr = this.f77324h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m73970G0(adGroupArr, adGroupArr.length);
        adGroupArr2[i5] = adGroupArr2[i5].m71075m(2, i4);
        return new AdPlaybackState(this.f77319b, adGroupArr2, this.f77321d, this.f77322f, this.f77323g);
    }

    /* JADX INFO: renamed from: q */
    public AdPlaybackState m71062q(int i3) {
        int i4 = i3 - this.f77323g;
        AdGroup[] adGroupArr = this.f77324h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m73970G0(adGroupArr, adGroupArr.length);
        adGroupArr2[i4] = adGroupArr2[i4].m71076n();
        return new AdPlaybackState(this.f77319b, adGroupArr2, this.f77321d, this.f77322f, this.f77323g);
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (AdGroup adGroup : this.f77324h) {
            arrayList.add(adGroup.toBundle());
        }
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArrayList(f77314k, arrayList);
        }
        long j3 = this.f77321d;
        AdPlaybackState adPlaybackState = f77312i;
        if (j3 != adPlaybackState.f77321d) {
            bundle.putLong(f77315l, j3);
        }
        long j4 = this.f77322f;
        if (j4 != adPlaybackState.f77322f) {
            bundle.putLong(f77316m, j4);
        }
        int i3 = this.f77323g;
        if (i3 != adPlaybackState.f77323g) {
            bundle.putInt(f77317n, i3);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f77319b);
        sb.append(", adResumePositionUs=");
        sb.append(this.f77321d);
        sb.append(", adGroups=[");
        for (int i3 = 0; i3 < this.f77324h.length; i3++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f77324h[i3].f77334b);
            sb.append(", ads=[");
            for (int i4 = 0; i4 < this.f77324h[i3].f77338g.length; i4++) {
                sb.append("ad(state=");
                int i5 = this.f77324h[i3].f77338g[i4];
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
                sb.append(this.f77324h[i3].f77339h[i4]);
                sb.append(')');
                if (i4 < this.f77324h[i3].f77338g.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i3 < this.f77324h.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
