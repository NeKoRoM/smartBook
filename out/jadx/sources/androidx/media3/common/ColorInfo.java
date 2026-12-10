package androidx.media3.common;

import android.os.Bundle;
import androidx.media3.common.util.UnstableApi;
import androidx.media3.common.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@UnstableApi
public final class ColorInfo implements Bundleable {

    /* JADX INFO: renamed from: j */
    public static final ColorInfo f38842j = new Builder().m31800d(1).m31799c(2).m31801e(3).m31797a();

    /* JADX INFO: renamed from: k */
    public static final ColorInfo f38843k = new Builder().m31800d(1).m31799c(1).m31801e(2).m31797a();

    /* JADX INFO: renamed from: l */
    private static final String f38844l = Util.m33029t0(0);

    /* JADX INFO: renamed from: m */
    private static final String f38845m = Util.m33029t0(1);

    /* JADX INFO: renamed from: n */
    private static final String f38846n = Util.m33029t0(2);

    /* JADX INFO: renamed from: o */
    private static final String f38847o = Util.m33029t0(3);

    /* JADX INFO: renamed from: p */
    private static final String f38848p = Util.m33029t0(4);

    /* JADX INFO: renamed from: q */
    private static final String f38849q = Util.m33029t0(5);

    /* JADX INFO: renamed from: r */
    public static final Bundleable.Creator f38850r = new Bundleable.Creator() { // from class: androidx.media3.common.h
        @Override // androidx.media3.common.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return ColorInfo.m31790m(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f38851b;

    /* JADX INFO: renamed from: c */
    public final int f38852c;

    /* JADX INFO: renamed from: d */
    public final int f38853d;

    /* JADX INFO: renamed from: f */
    public final byte[] f38854f;

    /* JADX INFO: renamed from: g */
    public final int f38855g;

    /* JADX INFO: renamed from: h */
    public final int f38856h;

    /* JADX INFO: renamed from: i */
    private int f38857i;

    /* JADX INFO: loaded from: classes3.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f38858a;

        /* JADX INFO: renamed from: b */
        private int f38859b;

        /* JADX INFO: renamed from: c */
        private int f38860c;

        /* JADX INFO: renamed from: d */
        private byte[] f38861d;

        /* JADX INFO: renamed from: e */
        private int f38862e;

        /* JADX INFO: renamed from: f */
        private int f38863f;

        public Builder() {
            this.f38858a = -1;
            this.f38859b = -1;
            this.f38860c = -1;
            this.f38862e = -1;
            this.f38863f = -1;
        }

        private Builder(ColorInfo colorInfo) {
            this.f38858a = colorInfo.f38851b;
            this.f38859b = colorInfo.f38852c;
            this.f38860c = colorInfo.f38853d;
            this.f38861d = colorInfo.f38854f;
            this.f38862e = colorInfo.f38855g;
            this.f38863f = colorInfo.f38856h;
        }

        /* JADX INFO: renamed from: a */
        public ColorInfo m31797a() {
            return new ColorInfo(this.f38858a, this.f38859b, this.f38860c, this.f38861d, this.f38862e, this.f38863f);
        }

        /* JADX INFO: renamed from: b */
        public Builder m31798b(int i3) {
            this.f38863f = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m31799c(int i3) {
            this.f38859b = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m31800d(int i3) {
            this.f38858a = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m31801e(int i3) {
            this.f38860c = i3;
            return this;
        }

        /* JADX INFO: renamed from: f */
        public Builder m31802f(byte[] bArr) {
            this.f38861d = bArr;
            return this;
        }

        /* JADX INFO: renamed from: g */
        public Builder m31803g(int i3) {
            this.f38862e = i3;
            return this;
        }
    }

    public ColorInfo(int i3, int i4, int i5, byte[] bArr, int i6, int i7) {
        this.f38851b = i3;
        this.f38852c = i4;
        this.f38853d = i5;
        this.f38854f = bArr;
        this.f38855g = i6;
        this.f38856h = i7;
    }

    /* JADX INFO: renamed from: c */
    private static String m31783c(int i3) {
        if (i3 == -1) {
            return "NA";
        }
        return i3 + "bit Chroma";
    }

    /* JADX INFO: renamed from: d */
    private static String m31784d(int i3) {
        if (i3 == -1) {
            return "Unset color range";
        }
        if (i3 != 1) {
            return i3 != 2 ? "Undefined color range" : "Limited range";
        }
        return "Full range";
    }

    /* JADX INFO: renamed from: e */
    private static String m31785e(int i3) {
        if (i3 == -1) {
            return "Unset color space";
        }
        if (i3 == 6) {
            return "BT2020";
        }
        if (i3 != 1) {
            return i3 != 2 ? "Undefined color space" : "BT601";
        }
        return "BT709";
    }

    /* JADX INFO: renamed from: f */
    private static String m31786f(int i3) {
        if (i3 == -1) {
            return "Unset color transfer";
        }
        if (i3 == 10) {
            return "Gamma 2.2";
        }
        if (i3 == 1) {
            return "Linear";
        }
        if (i3 == 2) {
            return "sRGB";
        }
        if (i3 == 3) {
            return "SDR SMPTE 170M";
        }
        if (i3 != 6) {
            return i3 != 7 ? "Undefined color transfer" : "HLG";
        }
        return "ST2084 PQ";
    }

    /* JADX INFO: renamed from: i */
    public static boolean m31787i(ColorInfo colorInfo) {
        int i3;
        return colorInfo != null && ((i3 = colorInfo.f38853d) == 7 || i3 == 6);
    }

    /* JADX INFO: renamed from: k */
    public static int m31788k(int i3) {
        if (i3 == 1) {
            return 1;
        }
        if (i3 != 9) {
            return (i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* JADX INFO: renamed from: l */
    public static int m31789l(int i3) {
        if (i3 == 1) {
            return 3;
        }
        if (i3 == 4) {
            return 10;
        }
        if (i3 == 13) {
            return 2;
        }
        if (i3 == 16) {
            return 6;
        }
        if (i3 != 18) {
            return (i3 == 6 || i3 == 7) ? 3 : -1;
        }
        return 7;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ ColorInfo m31790m(Bundle bundle) {
        return new ColorInfo(bundle.getInt(f38844l, -1), bundle.getInt(f38845m, -1), bundle.getInt(f38846n, -1), bundle.getByteArray(f38847o), bundle.getInt(f38848p, -1), bundle.getInt(f38849q, -1));
    }

    /* JADX INFO: renamed from: n */
    private static String m31791n(int i3) {
        if (i3 == -1) {
            return "NA";
        }
        return i3 + "bit Luma";
    }

    /* JADX INFO: renamed from: b */
    public Builder m31792b() {
        return new Builder();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ColorInfo.class != obj.getClass()) {
            return false;
        }
        ColorInfo colorInfo = (ColorInfo) obj;
        return this.f38851b == colorInfo.f38851b && this.f38852c == colorInfo.f38852c && this.f38853d == colorInfo.f38853d && Arrays.equals(this.f38854f, colorInfo.f38854f) && this.f38855g == colorInfo.f38855g && this.f38856h == colorInfo.f38856h;
    }

    /* JADX INFO: renamed from: g */
    public boolean m31793g() {
        return (this.f38855g == -1 || this.f38856h == -1) ? false : true;
    }

    /* JADX INFO: renamed from: h */
    public boolean m31794h() {
        return (this.f38851b == -1 || this.f38852c == -1 || this.f38853d == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f38857i == 0) {
            this.f38857i = ((((((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f38851b) * 31) + this.f38852c) * 31) + this.f38853d) * 31) + Arrays.hashCode(this.f38854f)) * 31) + this.f38855g) * 31) + this.f38856h;
        }
        return this.f38857i;
    }

    /* JADX INFO: renamed from: j */
    public boolean m31795j() {
        return m31793g() || m31794h();
    }

    /* JADX INFO: renamed from: o */
    public String m31796o() {
        String str;
        String strM32927C = m31794h() ? Util.m32927C("%s/%s/%s", m31785e(this.f38851b), m31784d(this.f38852c), m31786f(this.f38853d)) : "NA/NA/NA";
        if (m31793g()) {
            str = this.f38855g + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + this.f38856h;
        } else {
            str = "NA/NA";
        }
        return strM32927C + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + str;
    }

    @Override // androidx.media3.common.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f38844l, this.f38851b);
        bundle.putInt(f38845m, this.f38852c);
        bundle.putInt(f38846n, this.f38853d);
        bundle.putByteArray(f38847o, this.f38854f);
        bundle.putInt(f38848p, this.f38855g);
        bundle.putInt(f38849q, this.f38856h);
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(m31785e(this.f38851b));
        sb.append(", ");
        sb.append(m31784d(this.f38852c));
        sb.append(", ");
        sb.append(m31786f(this.f38853d));
        sb.append(", ");
        sb.append(this.f38854f != null);
        sb.append(", ");
        sb.append(m31791n(this.f38855g));
        sb.append(", ");
        sb.append(m31783c(this.f38856h));
        sb.append(")");
        return sb.toString();
    }
}
