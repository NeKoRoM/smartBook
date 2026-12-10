package com.google.android.exoplayer2.audio;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public final class MpegAudioUtil {

    /* JADX INFO: renamed from: a */
    private static final String[] f74861a = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};

    /* JADX INFO: renamed from: b */
    private static final int[] f74862b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c */
    private static final int[] f74863c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d */
    private static final int[] f74864d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e */
    private static final int[] f74865e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f */
    private static final int[] f74866f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g */
    private static final int[] f74867g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: loaded from: classes.dex */
    public static final class Header {

        /* JADX INFO: renamed from: a */
        public int f74868a;

        /* JADX INFO: renamed from: b */
        public String f74869b;

        /* JADX INFO: renamed from: c */
        public int f74870c;

        /* JADX INFO: renamed from: d */
        public int f74871d;

        /* JADX INFO: renamed from: e */
        public int f74872e;

        /* JADX INFO: renamed from: f */
        public int f74873f;

        /* JADX INFO: renamed from: g */
        public int f74874g;

        /* JADX INFO: renamed from: a */
        public boolean m68944a(int i3) {
            int i4;
            int i5;
            int i6;
            int i7;
            if (!MpegAudioUtil.m68942l(i3) || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
                return false;
            }
            this.f74868a = i4;
            this.f74869b = MpegAudioUtil.f74861a[3 - i5];
            int i8 = MpegAudioUtil.f74862b[i7];
            this.f74871d = i8;
            if (i4 == 2) {
                this.f74871d = i8 / 2;
            } else if (i4 == 0) {
                this.f74871d = i8 / 4;
            }
            int i9 = (i3 >>> 9) & 1;
            this.f74874g = MpegAudioUtil.m68941k(i4, i5);
            if (i5 == 3) {
                int i10 = i4 == 3 ? MpegAudioUtil.f74863c[i6 - 1] : MpegAudioUtil.f74864d[i6 - 1];
                this.f74873f = i10;
                this.f74870c = (((i10 * 12) / this.f74871d) + i9) * 4;
            } else {
                if (i4 == 3) {
                    int i11 = i5 == 2 ? MpegAudioUtil.f74865e[i6 - 1] : MpegAudioUtil.f74866f[i6 - 1];
                    this.f74873f = i11;
                    this.f74870c = ((i11 * 144) / this.f74871d) + i9;
                } else {
                    int i12 = MpegAudioUtil.f74867g[i6 - 1];
                    this.f74873f = i12;
                    this.f74870c = (((i5 == 1 ? 72 : 144) * i12) / this.f74871d) + i9;
                }
            }
            this.f74872e = ((i3 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    /* JADX INFO: renamed from: j */
    public static int m68940j(int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (!m68942l(i3) || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
            return -1;
        }
        int i9 = f74862b[i7];
        if (i4 == 2) {
            i9 /= 2;
        } else if (i4 == 0) {
            i9 /= 4;
        }
        int i10 = (i3 >>> 9) & 1;
        if (i5 == 3) {
            return ((((i4 == 3 ? f74863c[i6 - 1] : f74864d[i6 - 1]) * 12) / i9) + i10) * 4;
        }
        if (i4 == 3) {
            i8 = i5 == 2 ? f74865e[i6 - 1] : f74866f[i6 - 1];
        } else {
            i8 = f74867g[i6 - 1];
        }
        if (i4 == 3) {
            return ((i8 * 144) / i9) + i10;
        }
        return (((i5 == 1 ? 72 : 144) * i8) / i9) + i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static int m68941k(int i3, int i4) {
        if (i4 == 1) {
            return i3 == 3 ? 1152 : 576;
        }
        if (i4 == 2) {
            return 1152;
        }
        if (i4 == 3) {
            return 384;
        }
        throw new IllegalArgumentException();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static boolean m68942l(int i3) {
        return (i3 & (-2097152)) == -2097152;
    }

    /* JADX INFO: renamed from: m */
    public static int m68943m(int i3) {
        int i4;
        int i5;
        if (!m68942l(i3) || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0) {
            return -1;
        }
        int i6 = (i3 >>> 12) & 15;
        int i7 = (i3 >>> 10) & 3;
        if (i6 == 0 || i6 == 15 || i7 == 3) {
            return -1;
        }
        return m68941k(i4, i5);
    }
}
