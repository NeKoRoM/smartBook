package com.applovin.impl;

import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;

/* JADX INFO: renamed from: com.applovin.impl.sf */
/* JADX INFO: loaded from: classes12.dex */
public abstract class AbstractC5093sf {

    /* JADX INFO: renamed from: a */
    private static final String[] f58695a = {MimeTypes.AUDIO_MPEG_L1, MimeTypes.AUDIO_MPEG_L2, MimeTypes.AUDIO_MPEG};

    /* JADX INFO: renamed from: b */
    private static final int[] f58696b = {44100, 48000, 32000};

    /* JADX INFO: renamed from: c */
    private static final int[] f58697c = {32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000};

    /* JADX INFO: renamed from: d */
    private static final int[] f58698d = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000};

    /* JADX INFO: renamed from: e */
    private static final int[] f58699e = {32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000};

    /* JADX INFO: renamed from: f */
    private static final int[] f58700f = {32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000};

    /* JADX INFO: renamed from: g */
    private static final int[] f58701g = {8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};

    /* JADX INFO: renamed from: com.applovin.impl.sf$a */
    /* JADX INFO: loaded from: classes11.dex */
    public static final class a {

        /* JADX INFO: renamed from: a */
        public int f58702a;

        /* JADX INFO: renamed from: b */
        public String f58703b;

        /* JADX INFO: renamed from: c */
        public int f58704c;

        /* JADX INFO: renamed from: d */
        public int f58705d;

        /* JADX INFO: renamed from: e */
        public int f58706e;

        /* JADX INFO: renamed from: f */
        public int f58707f;

        /* JADX INFO: renamed from: g */
        public int f58708g;

        /* JADX INFO: renamed from: a */
        public boolean m52511a(int i3) {
            int i4;
            int i5;
            int i6;
            int i7;
            if (!AbstractC5093sf.m52504c(i3) || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
                return false;
            }
            this.f58702a = i4;
            this.f58703b = AbstractC5093sf.f58695a[3 - i5];
            int i8 = AbstractC5093sf.f58696b[i7];
            this.f58705d = i8;
            if (i4 == 2) {
                this.f58705d = i8 / 2;
            } else if (i4 == 0) {
                this.f58705d = i8 / 4;
            }
            int i9 = (i3 >>> 9) & 1;
            this.f58708g = AbstractC5093sf.m52502b(i4, i5);
            if (i5 == 3) {
                int i10 = i4 == 3 ? AbstractC5093sf.f58697c[i6 - 1] : AbstractC5093sf.f58698d[i6 - 1];
                this.f58707f = i10;
                this.f58704c = (((i10 * 12) / this.f58705d) + i9) * 4;
            } else {
                if (i4 == 3) {
                    int i11 = i5 == 2 ? AbstractC5093sf.f58699e[i6 - 1] : AbstractC5093sf.f58700f[i6 - 1];
                    this.f58707f = i11;
                    this.f58704c = ((i11 * 144) / this.f58705d) + i9;
                } else {
                    int i12 = AbstractC5093sf.f58701g[i6 - 1];
                    this.f58707f = i12;
                    this.f58704c = (((i5 == 1 ? 72 : 144) * i12) / this.f58705d) + i9;
                }
            }
            this.f58706e = ((i3 >> 6) & 3) == 3 ? 1 : 2;
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m52501b(int i3) {
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        if (!m52504c(i3) || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0 || (i6 = (i3 >>> 12) & 15) == 0 || i6 == 15 || (i7 = (i3 >>> 10) & 3) == 3) {
            return -1;
        }
        int i9 = f58696b[i7];
        if (i4 == 2) {
            i9 /= 2;
        } else if (i4 == 0) {
            i9 /= 4;
        }
        int i10 = (i3 >>> 9) & 1;
        if (i5 == 3) {
            return ((((i4 == 3 ? f58697c[i6 - 1] : f58698d[i6 - 1]) * 12) / i9) + i10) * 4;
        }
        if (i4 == 3) {
            i8 = i5 == 2 ? f58699e[i6 - 1] : f58700f[i6 - 1];
        } else {
            i8 = f58701g[i6 - 1];
        }
        if (i4 == 3) {
            return ((i8 * 144) / i9) + i10;
        }
        return (((i5 == 1 ? 72 : 144) * i8) / i9) + i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static int m52502b(int i3, int i4) {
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
    /* JADX INFO: renamed from: c */
    public static boolean m52504c(int i3) {
        return (i3 & (-2097152)) == -2097152;
    }

    /* JADX INFO: renamed from: d */
    public static int m52506d(int i3) {
        int i4;
        int i5;
        if (!m52504c(i3) || (i4 = (i3 >>> 19) & 3) == 1 || (i5 = (i3 >>> 17) & 3) == 0) {
            return -1;
        }
        int i6 = (i3 >>> 12) & 15;
        int i7 = (i3 >>> 10) & 3;
        if (i6 == 0 || i6 == 15 || i7 == 3) {
            return -1;
        }
        return m52502b(i4, i5);
    }
}
