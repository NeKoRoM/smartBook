package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class AacUtil {

    /* JADX INFO: renamed from: a */
    private static final int[] f74577a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b */
    private static final int[] f74578b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    /* JADX INFO: loaded from: classes8.dex */
    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AacAudioObjectType {
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Config {

        /* JADX INFO: renamed from: a */
        public final int f74579a;

        /* JADX INFO: renamed from: b */
        public final int f74580b;

        /* JADX INFO: renamed from: c */
        public final String f74581c;

        private Config(int i3, int i4, String str) {
            this.f74579a = i3;
            this.f74580b = i4;
            this.f74581c = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m68642a(int i3, int i4) {
        int i5 = 0;
        int i6 = 0;
        int i7 = -1;
        while (true) {
            int[] iArr = f74577a;
            if (i6 >= iArr.length) {
                break;
            }
            if (i3 == iArr[i6]) {
                i7 = i6;
            }
            i6++;
        }
        int i8 = -1;
        while (true) {
            int[] iArr2 = f74578b;
            if (i5 >= iArr2.length) {
                break;
            }
            if (i4 == iArr2[i5]) {
                i8 = i5;
            }
            i5++;
        }
        if (i3 != -1 && i8 != -1) {
            return m68643b(2, i7, i8);
        }
        throw new IllegalArgumentException("Invalid sample rate or number of channels: " + i3 + ", " + i4);
    }

    /* JADX INFO: renamed from: b */
    public static byte[] m68643b(int i3, int i4, int i5) {
        return new byte[]{(byte) (((i3 << 3) & 248) | ((i4 >> 1) & 7)), (byte) (((i4 << 7) & 128) | ((i5 << 3) & 120))};
    }

    /* JADX INFO: renamed from: c */
    private static int m68644c(ParsableBitArray parsableBitArray) {
        int iM73817h = parsableBitArray.m73817h(5);
        return iM73817h == 31 ? parsableBitArray.m73817h(6) + 32 : iM73817h;
    }

    /* JADX INFO: renamed from: d */
    private static int m68645d(ParsableBitArray parsableBitArray) throws ParserException {
        int iM73817h = parsableBitArray.m73817h(4);
        if (iM73817h == 15) {
            if (parsableBitArray.m73811b() >= 24) {
                return parsableBitArray.m73817h(24);
            }
            throw ParserException.m67974a("AAC header insufficient data", null);
        }
        if (iM73817h < 13) {
            return f74577a[iM73817h];
        }
        throw ParserException.m67974a("AAC header wrong Sampling Frequency Index", null);
    }

    /* JADX INFO: renamed from: e */
    public static Config m68646e(ParsableBitArray parsableBitArray, boolean z2) throws ParserException {
        int iM68644c = m68644c(parsableBitArray);
        int iM68645d = m68645d(parsableBitArray);
        int iM73817h = parsableBitArray.m73817h(4);
        String str = "mp4a.40." + iM68644c;
        if (iM68644c == 5 || iM68644c == 29) {
            iM68645d = m68645d(parsableBitArray);
            iM68644c = m68644c(parsableBitArray);
            if (iM68644c == 22) {
                iM73817h = parsableBitArray.m73817h(4);
            }
        }
        if (z2) {
            if (iM68644c != 1 && iM68644c != 2 && iM68644c != 3 && iM68644c != 4 && iM68644c != 6 && iM68644c != 7 && iM68644c != 17) {
                switch (iM68644c) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.m67978e("Unsupported audio object type: " + iM68644c);
                }
            }
            m68648g(parsableBitArray, iM68644c, iM73817h);
            switch (iM68644c) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM73817h2 = parsableBitArray.m73817h(2);
                    if (iM73817h2 == 2 || iM73817h2 == 3) {
                        throw ParserException.m67978e("Unsupported epConfig: " + iM73817h2);
                    }
                    break;
            }
        }
        int i3 = f74578b[iM73817h];
        if (i3 != -1) {
            return new Config(iM68645d, i3, str);
        }
        throw ParserException.m67974a(null, null);
    }

    /* JADX INFO: renamed from: f */
    public static Config m68647f(byte[] bArr) {
        return m68646e(new ParsableBitArray(bArr), false);
    }

    /* JADX INFO: renamed from: g */
    private static void m68648g(ParsableBitArray parsableBitArray, int i3, int i4) {
        if (parsableBitArray.m73816g()) {
            Log.m73742i("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (parsableBitArray.m73816g()) {
            parsableBitArray.m73827r(14);
        }
        boolean zM73816g = parsableBitArray.m73816g();
        if (i4 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i3 == 6 || i3 == 20) {
            parsableBitArray.m73827r(3);
        }
        if (zM73816g) {
            if (i3 == 22) {
                parsableBitArray.m73827r(16);
            }
            if (i3 == 17 || i3 == 19 || i3 == 20 || i3 == 23) {
                parsableBitArray.m73827r(3);
            }
            parsableBitArray.m73827r(1);
        }
    }
}
