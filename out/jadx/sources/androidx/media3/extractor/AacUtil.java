package androidx.media3.extractor;

import androidx.media3.common.ParserException;
import androidx.media3.common.util.Log;
import androidx.media3.common.util.ParsableBitArray;
import androidx.media3.common.util.UnstableApi;
import com.google.android.gms.safetynet.SafetyNetStatusCodes;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class AacUtil {

    /* JADX INFO: renamed from: a */
    private static final int[] f43922a = {96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, SafetyNetStatusCodes.SAFE_BROWSING_UNSUPPORTED_THREAT_TYPES, 11025, 8000, 7350};

    /* JADX INFO: renamed from: b */
    private static final int[] f43923b = {0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};

    @Target({ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface AacAudioObjectType {
    }

    public static final class Config {

        /* JADX INFO: renamed from: a */
        public final int f43924a;

        /* JADX INFO: renamed from: b */
        public final int f43925b;

        /* JADX INFO: renamed from: c */
        public final String f43926c;

        private Config(int i3, int i4, String str) {
            this.f43924a = i3;
            this.f43925b = i4;
            this.f43926c = str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m37159a(int i3, int i4, int i5) {
        return new byte[]{(byte) (((i3 << 3) & 248) | ((i4 >> 1) & 7)), (byte) (((i4 << 7) & 128) | ((i5 << 3) & 120))};
    }

    /* JADX INFO: renamed from: b */
    private static int m37160b(ParsableBitArray parsableBitArray) {
        int iM32816h = parsableBitArray.m32816h(5);
        return iM32816h == 31 ? parsableBitArray.m32816h(6) + 32 : iM32816h;
    }

    /* JADX INFO: renamed from: c */
    private static int m37161c(ParsableBitArray parsableBitArray) throws ParserException {
        int iM32816h = parsableBitArray.m32816h(4);
        if (iM32816h == 15) {
            if (parsableBitArray.m32810b() >= 24) {
                return parsableBitArray.m32816h(24);
            }
            throw ParserException.m32133a("AAC header insufficient data", null);
        }
        if (iM32816h < 13) {
            return f43922a[iM32816h];
        }
        throw ParserException.m32133a("AAC header wrong Sampling Frequency Index", null);
    }

    /* JADX INFO: renamed from: d */
    public static Config m37162d(ParsableBitArray parsableBitArray, boolean z2) throws ParserException {
        int iM37160b = m37160b(parsableBitArray);
        int iM37161c = m37161c(parsableBitArray);
        int iM32816h = parsableBitArray.m32816h(4);
        String str = "mp4a.40." + iM37160b;
        if (iM37160b == 5 || iM37160b == 29) {
            iM37161c = m37161c(parsableBitArray);
            iM37160b = m37160b(parsableBitArray);
            if (iM37160b == 22) {
                iM32816h = parsableBitArray.m32816h(4);
            }
        }
        if (z2) {
            if (iM37160b != 1 && iM37160b != 2 && iM37160b != 3 && iM37160b != 4 && iM37160b != 6 && iM37160b != 7 && iM37160b != 17) {
                switch (iM37160b) {
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                        break;
                    default:
                        throw ParserException.m32136d("Unsupported audio object type: " + iM37160b);
                }
            }
            m37164f(parsableBitArray, iM37160b, iM32816h);
            switch (iM37160b) {
                case 17:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                    int iM32816h2 = parsableBitArray.m32816h(2);
                    if (iM32816h2 == 2 || iM32816h2 == 3) {
                        throw ParserException.m32136d("Unsupported epConfig: " + iM32816h2);
                    }
                    break;
            }
        }
        int i3 = f43923b[iM32816h];
        if (i3 != -1) {
            return new Config(iM37161c, i3, str);
        }
        throw ParserException.m32133a(null, null);
    }

    /* JADX INFO: renamed from: e */
    public static Config m37163e(byte[] bArr) {
        return m37162d(new ParsableBitArray(bArr), false);
    }

    /* JADX INFO: renamed from: f */
    private static void m37164f(ParsableBitArray parsableBitArray, int i3, int i4) {
        if (parsableBitArray.m32815g()) {
            Log.m32767i("AacUtil", "Unexpected frameLengthFlag = 1");
        }
        if (parsableBitArray.m32815g()) {
            parsableBitArray.m32826r(14);
        }
        boolean zM32815g = parsableBitArray.m32815g();
        if (i4 == 0) {
            throw new UnsupportedOperationException();
        }
        if (i3 == 6 || i3 == 20) {
            parsableBitArray.m32826r(3);
        }
        if (zM32815g) {
            if (i3 == 22) {
                parsableBitArray.m32826r(16);
            }
            if (i3 == 17 || i3 == 19 || i3 == 20 || i3 == 23) {
                parsableBitArray.m32826r(3);
            }
            parsableBitArray.m32826r(1);
        }
    }
}
