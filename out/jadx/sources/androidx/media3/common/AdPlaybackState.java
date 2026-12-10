package androidx.media3.common;

import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.media3.common.util.Assertions;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: loaded from: classes10.dex */
@UnstableApi
public final class AdPlaybackState implements Bundleable {

    /* JADX INFO: renamed from: i */
    public static final AdPlaybackState f38783i = new AdPlaybackState(null, new AdGroup[0], 0, C16907C.TIME_UNSET, 0);

    /* JADX INFO: renamed from: j */
    private static final AdGroup f38784j = new AdGroup(0).m31758k(0);

    /* JADX INFO: renamed from: k */
    private static final String f38785k = Util.m33029t0(1);

    /* JADX INFO: renamed from: l */
    private static final String f38786l = Util.m33029t0(2);

    /* JADX INFO: renamed from: m */
    private static final String f38787m = Util.m33029t0(3);

    /* JADX INFO: renamed from: n */
    private static final String f38788n = Util.m33029t0(4);

    /* JADX INFO: renamed from: o */
    public static final Bundleable.Creator f38789o = new Bundleable.Creator() { // from class: androidx.media3.common.a
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return AdPlaybackState.m31733c(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final Object f38790b;

    /* JADX INFO: renamed from: c */
    public final int f38791c;

    /* JADX INFO: renamed from: d */
    public final long f38792d;

    /* JADX INFO: renamed from: f */
    public final long f38793f;

    /* JADX INFO: renamed from: g */
    public final int f38794g;

    /* JADX INFO: renamed from: h */
    private final AdGroup[] f38795h;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class AdGroup implements Bundleable {

        /* JADX INFO: renamed from: k */
        private static final String f38796k = Util.m33029t0(0);

        /* JADX INFO: renamed from: l */
        private static final String f38797l = Util.m33029t0(1);

        /* JADX INFO: renamed from: m */
        private static final String f38798m = Util.m33029t0(2);

        /* JADX INFO: renamed from: n */
        private static final String f38799n = Util.m33029t0(3);

        /* JADX INFO: renamed from: o */
        private static final String f38800o = Util.m33029t0(4);

        /* JADX INFO: renamed from: p */
        private static final String f38801p = Util.m33029t0(5);

        /* JADX INFO: renamed from: q */
        private static final String f38802q = Util.m33029t0(6);

        /* JADX INFO: renamed from: r */
        private static final String f38803r = Util.m33029t0(7);

        /* JADX INFO: renamed from: s */
        public static final Bundleable.Creator f38804s = new Bundleable.Creator() { // from class: androidx.media3.common.b
            @Override // androidx.media3.common.Bundleable.Creator
            public final Bundleable fromBundle(Bundle bundle) {
                return AdPlaybackState.AdGroup.m31752e(bundle);
            }
        };

        /* JADX INFO: renamed from: b */
        public final long f38805b;

        /* JADX INFO: renamed from: c */
        public final int f38806c;

        /* JADX INFO: renamed from: d */
        public final int f38807d;

        /* JADX INFO: renamed from: f */
        public final Uri[] f38808f;

        /* JADX INFO: renamed from: g */
        public final int[] f38809g;

        /* JADX INFO: renamed from: h */
        public final long[] f38810h;

        /* JADX INFO: renamed from: i */
        public final long f38811i;

        /* JADX INFO: renamed from: j */
        public final boolean f38812j;

        public AdGroup(long j3) {
            this(j3, -1, -1, new int[0], new Uri[0], new long[0], 0L, false);
        }

        private AdGroup(long j3, int i3, int i4, int[] iArr, Uri[] uriArr, long[] jArr, long j4, boolean z2) {
            Assertions.m32640a(iArr.length == uriArr.length);
            this.f38805b = j3;
            this.f38806c = i3;
            this.f38807d = i4;
            this.f38809g = iArr;
            this.f38808f = uriArr;
            this.f38810h = jArr;
            this.f38811i = j4;
            this.f38812j = z2;
        }

        /* JADX INFO: renamed from: c */
        private static long[] m31750c(long[] jArr, int i3) {
            int length = jArr.length;
            int iMax = Math.max(i3, length);
            long[] jArrCopyOf = Arrays.copyOf(jArr, iMax);
            Arrays.fill(jArrCopyOf, length, iMax, C16907C.TIME_UNSET);
            return jArrCopyOf;
        }

        /* JADX INFO: renamed from: d */
        private static int[] m31751d(int[] iArr, int i3) {
            int length = iArr.length;
            int iMax = Math.max(i3, length);
            int[] iArrCopyOf = Arrays.copyOf(iArr, iMax);
            Arrays.fill(iArrCopyOf, length, iMax, 0);
            return iArrCopyOf;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static AdGroup m31752e(Bundle bundle) {
            long j3 = bundle.getLong(f38796k);
            int i3 = bundle.getInt(f38797l);
            int i4 = bundle.getInt(f38803r);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(f38798m);
            int[] intArray = bundle.getIntArray(f38799n);
            long[] longArray = bundle.getLongArray(f38800o);
            long j4 = bundle.getLong(f38801p);
            boolean z2 = bundle.getBoolean(f38802q);
            if (intArray == null) {
                intArray = new int[0];
            }
            return new AdGroup(j3, i3, i4, intArray, parcelableArrayList == null ? new Uri[0] : (Uri[]) parcelableArrayList.toArray(new Uri[0]), longArray == null ? new long[0] : longArray, j4, z2);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public boolean m31753i() {
            return this.f38812j && this.f38805b == Long.MIN_VALUE && this.f38806c == -1;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || AdGroup.class != obj.getClass()) {
                return false;
            }
            AdGroup adGroup = (AdGroup) obj;
            return this.f38805b == adGroup.f38805b && this.f38806c == adGroup.f38806c && this.f38807d == adGroup.f38807d && Arrays.equals(this.f38808f, adGroup.f38808f) && Arrays.equals(this.f38809g, adGroup.f38809g) && Arrays.equals(this.f38810h, adGroup.f38810h) && this.f38811i == adGroup.f38811i && this.f38812j == adGroup.f38812j;
        }

        /* JADX INFO: renamed from: f */
        public int m31754f() {
            return m31755g(-1);
        }

        /* JADX INFO: renamed from: g */
        public int m31755g(int i3) {
            int i4;
            int i5 = i3 + 1;
            while (true) {
                int[] iArr = this.f38809g;
                if (i5 >= iArr.length || this.f38812j || (i4 = iArr[i5]) == 0 || i4 == 1) {
                    break;
                }
                i5++;
            }
            return i5;
        }

        /* JADX INFO: renamed from: h */
        public boolean m31756h() {
            if (this.f38806c == -1) {
                return true;
            }
            for (int i3 = 0; i3 < this.f38806c; i3++) {
                int i4 = this.f38809g[i3];
                if (i4 == 0 || i4 == 1) {
                    return true;
                }
            }
            return false;
        }

        public int hashCode() {
            int i3 = ((this.f38806c * 31) + this.f38807d) * 31;
            long j3 = this.f38805b;
            int iHashCode = (((((((i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + Arrays.hashCode(this.f38808f)) * 31) + Arrays.hashCode(this.f38809g)) * 31) + Arrays.hashCode(this.f38810h)) * 31;
            long j4 = this.f38811i;
            return ((iHashCode + ((int) (j4 ^ (j4 >>> 32)))) * 31) + (this.f38812j ? 1 : 0);
        }

        /* JADX INFO: renamed from: j */
        public boolean m31757j() {
            return this.f38806c == -1 || m31754f() < this.f38806c;
        }

        /* JADX INFO: renamed from: k */
        public AdGroup m31758k(int i3) {
            int[] iArrM31751d = m31751d(this.f38809g, i3);
            long[] jArrM31750c = m31750c(this.f38810h, i3);
            return new AdGroup(this.f38805b, i3, this.f38807d, iArrM31751d, (Uri[]) Arrays.copyOf(this.f38808f, i3), jArrM31750c, this.f38811i, this.f38812j);
        }

        /* JADX INFO: renamed from: l */
        public AdGroup m31759l(long[] jArr) {
            int length = jArr.length;
            Uri[] uriArr = this.f38808f;
            if (length < uriArr.length) {
                jArr = m31750c(jArr, uriArr.length);
            } else if (this.f38806c != -1 && jArr.length > uriArr.length) {
                jArr = Arrays.copyOf(jArr, uriArr.length);
            }
            return new AdGroup(this.f38805b, this.f38806c, this.f38807d, this.f38809g, this.f38808f, jArr, this.f38811i, this.f38812j);
        }

        /* JADX INFO: renamed from: m */
        public AdGroup m31760m(int i3, int i4) {
            int i5 = this.f38806c;
            Assertions.m32640a(i5 == -1 || i4 < i5);
            int[] iArrM31751d = m31751d(this.f38809g, i4 + 1);
            int i6 = iArrM31751d[i4];
            Assertions.m32640a(i6 == 0 || i6 == 1 || i6 == i3);
            long[] jArrM31750c = this.f38810h;
            if (jArrM31750c.length != iArrM31751d.length) {
                jArrM31750c = m31750c(jArrM31750c, iArrM31751d.length);
            }
            long[] jArr = jArrM31750c;
            Uri[] uriArr = this.f38808f;
            if (uriArr.length != iArrM31751d.length) {
                uriArr = (Uri[]) Arrays.copyOf(uriArr, iArrM31751d.length);
            }
            Uri[] uriArr2 = uriArr;
            iArrM31751d[i4] = i3;
            return new AdGroup(this.f38805b, this.f38806c, this.f38807d, iArrM31751d, uriArr2, jArr, this.f38811i, this.f38812j);
        }

        /* JADX INFO: renamed from: n */
        public AdGroup m31761n() {
            if (this.f38806c == -1) {
                return new AdGroup(this.f38805b, 0, this.f38807d, new int[0], new Uri[0], new long[0], this.f38811i, this.f38812j);
            }
            int[] iArr = this.f38809g;
            int length = iArr.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length);
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = iArrCopyOf[i3];
                if (i4 == 1 || i4 == 0) {
                    iArrCopyOf[i3] = 2;
                }
            }
            return new AdGroup(this.f38805b, length, this.f38807d, iArrCopyOf, this.f38808f, this.f38810h, this.f38811i, this.f38812j);
        }

        @Override // androidx.media3.common.Bundleable
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putLong(f38796k, this.f38805b);
            bundle.putInt(f38797l, this.f38806c);
            bundle.putInt(f38803r, this.f38807d);
            bundle.putParcelableArrayList(f38798m, new ArrayList<>(Arrays.asList(this.f38808f)));
            bundle.putIntArray(f38799n, this.f38809g);
            bundle.putLongArray(f38800o, this.f38810h);
            bundle.putLong(f38801p, this.f38811i);
            bundle.putBoolean(f38802q, this.f38812j);
            return bundle;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AdState {
    }

    public AdPlaybackState(Object obj, long... jArr) {
        this(obj, m31732b(jArr), 0L, C16907C.TIME_UNSET, 0);
    }

    private AdPlaybackState(Object obj, AdGroup[] adGroupArr, long j3, long j4, int i3) {
        this.f38790b = obj;
        this.f38792d = j3;
        this.f38793f = j4;
        this.f38791c = adGroupArr.length + i3;
        this.f38795h = adGroupArr;
        this.f38794g = i3;
    }

    /* JADX INFO: renamed from: b */
    private static AdGroup[] m31732b(long[] jArr) {
        int length = jArr.length;
        AdGroup[] adGroupArr = new AdGroup[length];
        for (int i3 = 0; i3 < length; i3++) {
            adGroupArr[i3] = new AdGroup(jArr[i3]);
        }
        return adGroupArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static AdPlaybackState m31733c(Bundle bundle) {
        AdGroup[] adGroupArr;
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f38785k);
        if (parcelableArrayList == null) {
            adGroupArr = new AdGroup[0];
        } else {
            AdGroup[] adGroupArr2 = new AdGroup[parcelableArrayList.size()];
            for (int i3 = 0; i3 < parcelableArrayList.size(); i3++) {
                adGroupArr2[i3] = (AdGroup) AdGroup.f38804s.fromBundle((Bundle) parcelableArrayList.get(i3));
            }
            adGroupArr = adGroupArr2;
        }
        String str = f38786l;
        AdPlaybackState adPlaybackState = f38783i;
        return new AdPlaybackState(null, adGroupArr, bundle.getLong(str, adPlaybackState.f38792d), bundle.getLong(f38787m, adPlaybackState.f38793f), bundle.getInt(f38788n, adPlaybackState.f38794g));
    }

    /* JADX INFO: renamed from: i */
    private boolean m31734i(long j3, long j4, int i3) {
        if (j3 == Long.MIN_VALUE) {
            return false;
        }
        AdGroup adGroupM31735d = m31735d(i3);
        long j5 = adGroupM31735d.f38805b;
        if (j5 == Long.MIN_VALUE) {
            return j4 == C16907C.TIME_UNSET || (adGroupM31735d.f38812j && adGroupM31735d.f38806c == -1) || j3 < j4;
        }
        return j3 < j5;
    }

    /* JADX INFO: renamed from: d */
    public AdGroup m31735d(int i3) {
        int i4 = this.f38794g;
        return i3 < i4 ? f38784j : this.f38795h[i3 - i4];
    }

    /* JADX INFO: renamed from: e */
    public int m31736e(long j3, long j4) {
        if (j3 == Long.MIN_VALUE) {
            return -1;
        }
        if (j4 != C16907C.TIME_UNSET && j3 >= j4) {
            return -1;
        }
        int i3 = this.f38794g;
        while (i3 < this.f38791c && ((m31735d(i3).f38805b != Long.MIN_VALUE && m31735d(i3).f38805b <= j3) || !m31735d(i3).m31757j())) {
            i3++;
        }
        if (i3 < this.f38791c) {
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
        return Util.m32981c(this.f38790b, adPlaybackState.f38790b) && this.f38791c == adPlaybackState.f38791c && this.f38792d == adPlaybackState.f38792d && this.f38793f == adPlaybackState.f38793f && this.f38794g == adPlaybackState.f38794g && Arrays.equals(this.f38795h, adPlaybackState.f38795h);
    }

    /* JADX INFO: renamed from: f */
    public int m31737f(long j3, long j4) {
        int i3 = this.f38791c - 1;
        int i4 = i3 - (m31739h(i3) ? 1 : 0);
        while (i4 >= 0 && m31734i(j3, j4, i4)) {
            i4--;
        }
        if (i4 < 0 || !m31735d(i4).m31756h()) {
            return -1;
        }
        return i4;
    }

    /* JADX INFO: renamed from: g */
    public boolean m31738g(int i3, int i4) {
        AdGroup adGroupM31735d;
        int i5;
        return i3 < this.f38791c && (i5 = (adGroupM31735d = m31735d(i3)).f38806c) != -1 && i4 < i5 && adGroupM31735d.f38809g[i4] == 4;
    }

    /* JADX INFO: renamed from: h */
    public boolean m31739h(int i3) {
        return i3 == this.f38791c - 1 && m31735d(i3).m31753i();
    }

    public int hashCode() {
        int i3 = this.f38791c * 31;
        Object obj = this.f38790b;
        return ((((((((i3 + (obj == null ? 0 : obj.hashCode())) * 31) + ((int) this.f38792d)) * 31) + ((int) this.f38793f)) * 31) + this.f38794g) * 31) + Arrays.hashCode(this.f38795h);
    }

    /* JADX INFO: renamed from: j */
    public AdPlaybackState m31740j(int i3, int i4) {
        Assertions.m32640a(i4 > 0);
        int i5 = i3 - this.f38794g;
        AdGroup[] adGroupArr = this.f38795h;
        if (adGroupArr[i5].f38806c == i4) {
            return this;
        }
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m32946L0(adGroupArr, adGroupArr.length);
        adGroupArr2[i5] = this.f38795h[i5].m31758k(i4);
        return new AdPlaybackState(this.f38790b, adGroupArr2, this.f38792d, this.f38793f, this.f38794g);
    }

    /* JADX INFO: renamed from: k */
    public AdPlaybackState m31741k(long[][] jArr) {
        Assertions.m32646g(this.f38794g == 0);
        AdGroup[] adGroupArr = this.f38795h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m32946L0(adGroupArr, adGroupArr.length);
        for (int i3 = 0; i3 < this.f38791c; i3++) {
            adGroupArr2[i3] = adGroupArr2[i3].m31759l(jArr[i3]);
        }
        return new AdPlaybackState(this.f38790b, adGroupArr2, this.f38792d, this.f38793f, this.f38794g);
    }

    /* JADX INFO: renamed from: l */
    public AdPlaybackState m31742l(int i3, int i4) {
        int i5 = i3 - this.f38794g;
        AdGroup[] adGroupArr = this.f38795h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m32946L0(adGroupArr, adGroupArr.length);
        adGroupArr2[i5] = adGroupArr2[i5].m31760m(4, i4);
        return new AdPlaybackState(this.f38790b, adGroupArr2, this.f38792d, this.f38793f, this.f38794g);
    }

    /* JADX INFO: renamed from: m */
    public AdPlaybackState m31743m(long j3) {
        return this.f38792d == j3 ? this : new AdPlaybackState(this.f38790b, this.f38795h, j3, this.f38793f, this.f38794g);
    }

    /* JADX INFO: renamed from: n */
    public AdPlaybackState m31744n(long j3) {
        return this.f38793f == j3 ? this : new AdPlaybackState(this.f38790b, this.f38795h, this.f38792d, j3, this.f38794g);
    }

    /* JADX INFO: renamed from: o */
    public AdPlaybackState m31745o(int i3, int i4) {
        int i5 = i3 - this.f38794g;
        AdGroup[] adGroupArr = this.f38795h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m32946L0(adGroupArr, adGroupArr.length);
        adGroupArr2[i5] = adGroupArr2[i5].m31760m(3, i4);
        return new AdPlaybackState(this.f38790b, adGroupArr2, this.f38792d, this.f38793f, this.f38794g);
    }

    /* JADX INFO: renamed from: p */
    public AdPlaybackState m31746p(int i3, int i4) {
        int i5 = i3 - this.f38794g;
        AdGroup[] adGroupArr = this.f38795h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m32946L0(adGroupArr, adGroupArr.length);
        adGroupArr2[i5] = adGroupArr2[i5].m31760m(2, i4);
        return new AdPlaybackState(this.f38790b, adGroupArr2, this.f38792d, this.f38793f, this.f38794g);
    }

    /* JADX INFO: renamed from: q */
    public AdPlaybackState m31747q(int i3) {
        int i4 = i3 - this.f38794g;
        AdGroup[] adGroupArr = this.f38795h;
        AdGroup[] adGroupArr2 = (AdGroup[]) Util.m32946L0(adGroupArr, adGroupArr.length);
        adGroupArr2[i4] = adGroupArr2[i4].m31761n();
        return new AdPlaybackState(this.f38790b, adGroupArr2, this.f38792d, this.f38793f, this.f38794g);
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (AdGroup adGroup : this.f38795h) {
            arrayList.add(adGroup.toBundle());
        }
        if (!arrayList.isEmpty()) {
            bundle.putParcelableArrayList(f38785k, arrayList);
        }
        long j3 = this.f38792d;
        AdPlaybackState adPlaybackState = f38783i;
        if (j3 != adPlaybackState.f38792d) {
            bundle.putLong(f38786l, j3);
        }
        long j4 = this.f38793f;
        if (j4 != adPlaybackState.f38793f) {
            bundle.putLong(f38787m, j4);
        }
        int i3 = this.f38794g;
        if (i3 != adPlaybackState.f38794g) {
            bundle.putInt(f38788n, i3);
        }
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("AdPlaybackState(adsId=");
        sb.append(this.f38790b);
        sb.append(", adResumePositionUs=");
        sb.append(this.f38792d);
        sb.append(", adGroups=[");
        for (int i3 = 0; i3 < this.f38795h.length; i3++) {
            sb.append("adGroup(timeUs=");
            sb.append(this.f38795h[i3].f38805b);
            sb.append(", ads=[");
            for (int i4 = 0; i4 < this.f38795h[i3].f38809g.length; i4++) {
                sb.append("ad(state=");
                int i5 = this.f38795h[i3].f38809g[i4];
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
                sb.append(this.f38795h[i3].f38810h[i4]);
                sb.append(')');
                if (i4 < this.f38795h[i3].f38809g.length - 1) {
                    sb.append(", ");
                }
            }
            sb.append("])");
            if (i3 < this.f38795h.length - 1) {
                sb.append(", ");
            }
        }
        sb.append("])");
        return sb.toString();
    }
}
