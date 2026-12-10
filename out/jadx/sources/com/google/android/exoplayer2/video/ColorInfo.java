package com.google.android.exoplayer2.video;

import android.os.Bundle;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Util;
import com.json.mediationsdk.logger.IronSourceError;
import java.util.Arrays;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
public final class ColorInfo implements Bundleable {

    /* JADX INFO: renamed from: h */
    public static final ColorInfo f80655h = new ColorInfo(1, 2, 3, null);

    /* JADX INFO: renamed from: i */
    public static final ColorInfo f80656i = new Builder().m74104c(1).m74103b(1).m74105d(2).m74102a();

    /* JADX INFO: renamed from: j */
    private static final String f80657j = Util.m74051q0(0);

    /* JADX INFO: renamed from: k */
    private static final String f80658k = Util.m74051q0(1);

    /* JADX INFO: renamed from: l */
    private static final String f80659l = Util.m74051q0(2);

    /* JADX INFO: renamed from: m */
    private static final String f80660m = Util.m74051q0(3);

    /* JADX INFO: renamed from: n */
    public static final Bundleable.Creator f80661n = new Bundleable.Creator() { // from class: com.google.android.exoplayer2.video.a
        @Override // com.google.android.exoplayer2.Bundleable.Creator
        public final Bundleable fromBundle(Bundle bundle) {
            return ColorInfo.m74098j(bundle);
        }
    };

    /* JADX INFO: renamed from: b */
    public final int f80662b;

    /* JADX INFO: renamed from: c */
    public final int f80663c;

    /* JADX INFO: renamed from: d */
    public final int f80664d;

    /* JADX INFO: renamed from: f */
    public final byte[] f80665f;

    /* JADX INFO: renamed from: g */
    private int f80666g;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private int f80667a;

        /* JADX INFO: renamed from: b */
        private int f80668b;

        /* JADX INFO: renamed from: c */
        private int f80669c;

        /* JADX INFO: renamed from: d */
        private byte[] f80670d;

        public Builder() {
            this.f80667a = -1;
            this.f80668b = -1;
            this.f80669c = -1;
        }

        private Builder(ColorInfo colorInfo) {
            this.f80667a = colorInfo.f80662b;
            this.f80668b = colorInfo.f80663c;
            this.f80669c = colorInfo.f80664d;
            this.f80670d = colorInfo.f80665f;
        }

        /* JADX INFO: renamed from: a */
        public ColorInfo m74102a() {
            return new ColorInfo(this.f80667a, this.f80668b, this.f80669c, this.f80670d);
        }

        /* JADX INFO: renamed from: b */
        public Builder m74103b(int i3) {
            this.f80668b = i3;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m74104c(int i3) {
            this.f80667a = i3;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m74105d(int i3) {
            this.f80669c = i3;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m74106e(byte[] bArr) {
            this.f80670d = bArr;
            return this;
        }
    }

    public ColorInfo(int i3, int i4, int i5, byte[] bArr) {
        this.f80662b = i3;
        this.f80663c = i4;
        this.f80664d = i5;
        this.f80665f = bArr;
    }

    /* JADX INFO: renamed from: c */
    private static String m74092c(int i3) {
        if (i3 == -1) {
            return "Unset color range";
        }
        if (i3 != 1) {
            return i3 != 2 ? "Undefined color range" : "Limited range";
        }
        return "Full range";
    }

    /* JADX INFO: renamed from: d */
    private static String m74093d(int i3) {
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

    /* JADX INFO: renamed from: e */
    private static String m74094e(int i3) {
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

    /* JADX INFO: renamed from: f */
    public static boolean m74095f(ColorInfo colorInfo) {
        int i3;
        return colorInfo != null && ((i3 = colorInfo.f80664d) == 7 || i3 == 6);
    }

    /* JADX INFO: renamed from: h */
    public static int m74096h(int i3) {
        if (i3 == 1) {
            return 1;
        }
        if (i3 != 9) {
            return (i3 == 4 || i3 == 5 || i3 == 6 || i3 == 7) ? 2 : -1;
        }
        return 6;
    }

    /* JADX INFO: renamed from: i */
    public static int m74097i(int i3) {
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
    /* JADX INFO: renamed from: j */
    public static /* synthetic */ ColorInfo m74098j(Bundle bundle) {
        return new ColorInfo(bundle.getInt(f80657j, -1), bundle.getInt(f80658k, -1), bundle.getInt(f80659l, -1), bundle.getByteArray(f80660m));
    }

    /* JADX INFO: renamed from: b */
    public Builder m74099b() {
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
        return this.f80662b == colorInfo.f80662b && this.f80663c == colorInfo.f80663c && this.f80664d == colorInfo.f80664d && Arrays.equals(this.f80665f, colorInfo.f80665f);
    }

    /* JADX INFO: renamed from: g */
    public boolean m74100g() {
        return (this.f80662b == -1 || this.f80663c == -1 || this.f80664d == -1) ? false : true;
    }

    public int hashCode() {
        if (this.f80666g == 0) {
            this.f80666g = ((((((IronSourceError.ERROR_NON_EXISTENT_INSTANCE + this.f80662b) * 31) + this.f80663c) * 31) + this.f80664d) * 31) + Arrays.hashCode(this.f80665f);
        }
        return this.f80666g;
    }

    /* JADX INFO: renamed from: k */
    public String m74101k() {
        return !m74100g() ? "NA" : Util.m73963D("%s/%s/%s", m74093d(this.f80662b), m74092c(this.f80663c), m74094e(this.f80664d));
    }

    @Override // com.google.android.exoplayer2.Bundleable
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(f80657j, this.f80662b);
        bundle.putInt(f80658k, this.f80663c);
        bundle.putInt(f80659l, this.f80664d);
        bundle.putByteArray(f80660m, this.f80665f);
        return bundle;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("ColorInfo(");
        sb.append(m74093d(this.f80662b));
        sb.append(", ");
        sb.append(m74092c(this.f80663c));
        sb.append(", ");
        sb.append(m74094e(this.f80664d));
        sb.append(", ");
        sb.append(this.f80665f != null);
        sb.append(")");
        return sb.toString();
    }
}
