package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes.dex */
public final class ex0 {

    /* JADX INFO: renamed from: a */
    private static final String[] f152183a = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};

    /* JADX INFO: renamed from: b */
    private static final int[] f152184b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c */
    private static final int[] f152185c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d */
    private static final int[] f152186d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e */
    private static final int[] f152187e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f */
    private static final int[] f152188f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g */
    private static final int[] f152189g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ex0$a */
    /* JADX INFO: loaded from: classes10.dex */
    public static final class C21573a {

        /* JADX INFO: renamed from: a */
        public int f152190a;

        /* JADX INFO: renamed from: b */
        @Nullable
        public String f152191b;

        /* JADX INFO: renamed from: c */
        public int f152192c;

        /* JADX INFO: renamed from: d */
        public int f152193d;

        /* JADX INFO: renamed from: e */
        public int f152194e;

        /* JADX INFO: renamed from: f */
        public int f152195f;

        /* JADX INFO: renamed from: g */
        public int f152196g;

        /* JADX WARN: Code duplicated, block: B:30:0x005b  */
        /* JADX INFO: renamed from: a */
        public final boolean m136023a(int i3) {
            int i4;
            int i5;
            int i6;
            int i7;
            int i8;
            if ((i3 & (-2097152)) != -2097152 || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
                return false;
            }
            this.f152190a = i4;
            this.f152191b = ex0.f152183a[3 - i5];
            int i9 = ex0.f152184b[i7];
            this.f152193d = i9;
            if (i4 == 2) {
                this.f152193d = i9 / 2;
            } else if (i4 == 0) {
                this.f152193d = i9 / 4;
            }
            int i10 = (i3 >>> 9) & 1;
            if (i5 != 1) {
                if (i5 == 2) {
                    i8 = 1152;
                } else {
                    if (i5 != 3) {
                        throw new IllegalArgumentException();
                    }
                    i8 = 384;
                }
            } else if (i4 == 3) {
                i8 = 1152;
            } else {
                i8 = 576;
            }
            this.f152196g = i8;
            if (i5 == 3) {
                int i11 = i4 == 3 ? ex0.f152185c[i6 - 1] : ex0.f152186d[i6 - 1];
                this.f152195f = i11;
                this.f152192c = (((i11 * 12) / this.f152193d) + i10) * 4;
            } else {
                if (i4 == 3) {
                    int i12 = i5 == 2 ? ex0.f152187e[i6 - 1] : ex0.f152188f[i6 - 1];
                    this.f152195f = i12;
                    this.f152192c = ((i12 * 144) / this.f152193d) + i10;
                } else {
                    int i13 = ex0.f152189g[i6 - 1];
                    this.f152195f = i13;
                    this.f152192c = (((i5 == 1 ? 72 : 144) * i13) / this.f152193d) + i10;
                }
            }
            this.f152194e = ((i3 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m136014a(int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if ((i3 & (-2097152)) != -2097152 || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
            return -1;
        }
        int i9 = f152184b[i7];
        if (i4 == 2) {
            i9 /= 2;
        } else if (i4 == 0) {
            i9 /= 4;
        }
        int i10 = (i3 >>> 9) & 1;
        if (i5 == 3) {
            return ((((i4 == 3 ? f152185c[i6 - 1] : f152186d[i6 - 1]) * 12) / i9) + i10) * 4;
        }
        if (i4 == 3) {
            i8 = i5 == 2 ? f152187e[i6 - 1] : f152188f[i6 - 1];
        } else {
            i8 = f152189g[i6 - 1];
        }
        if (i4 == 3) {
            return ((i8 * 144) / i9) + i10;
        }
        return (((i5 == 1 ? 72 : 144) * i8) / i9) + i10;
    }

    /* JADX INFO: renamed from: b */
    public static int m136016b(int i3) {
        int i4;
        int i5;
        if ((i3 & (-2097152)) != -2097152 || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0) {
            return -1;
        }
        int i6 = (i3 >>> 12) & 15;
        int i7 = (i3 >>> 10) & 3;
        if (i6 != 0 && i6 != 15 && i7 != 3) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        return 384;
                    }
                    throw new IllegalArgumentException();
                }
            } else if (i4 != 3) {
                return 576;
            }
            return 1152;
        }
        return -1;
    }
}
