package androidx.emoji2.text.flatbuffer;

import com.applovin.exoplayer2.common.base.Ascii;

/* JADX INFO: loaded from: classes7.dex */
public abstract class Utf8 {

    /* JADX INFO: renamed from: a */
    private static Utf8 f37463a;

    /* JADX INFO: loaded from: classes4.dex */
    static class DecodeUtil {
        /* JADX INFO: renamed from: a */
        static void m30626a(byte b3, byte b4, byte b5, byte b6, char[] cArr, int i3) {
            if (m30631f(b4) || (((b3 << Ascii.f52483FS) + (b4 + 112)) >> 30) != 0 || m30631f(b5) || m30631f(b6)) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            int iM30636k = ((b3 & 7) << 18) | (m30636k(b4) << 12) | (m30636k(b5) << 6) | m30636k(b6);
            cArr[i3] = m30630e(iM30636k);
            cArr[i3 + 1] = m30635j(iM30636k);
        }

        /* JADX INFO: renamed from: b */
        static void m30627b(byte b3, char[] cArr, int i3) {
            cArr[i3] = (char) b3;
        }

        /* JADX INFO: renamed from: c */
        static void m30628c(byte b3, byte b4, byte b5, char[] cArr, int i3) {
            if (m30631f(b4) || ((b3 == -32 && b4 < -96) || ((b3 == -19 && b4 >= -96) || m30631f(b5)))) {
                throw new IllegalArgumentException("Invalid UTF-8");
            }
            cArr[i3] = (char) (((b3 & Ascii.f52489SI) << 12) | (m30636k(b4) << 6) | m30636k(b5));
        }

        /* JADX INFO: renamed from: d */
        static void m30629d(byte b3, byte b4, char[] cArr, int i3) {
            if (b3 < -62) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            }
            if (m30631f(b4)) {
                throw new IllegalArgumentException("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            }
            cArr[i3] = (char) (((b3 & Ascii.f52492US) << 6) | m30636k(b4));
        }

        /* JADX INFO: renamed from: e */
        private static char m30630e(int i3) {
            return (char) ((i3 >>> 10) + okio.Utf8.HIGH_SURROGATE_HEADER);
        }

        /* JADX INFO: renamed from: f */
        private static boolean m30631f(byte b3) {
            return b3 > -65;
        }

        /* JADX INFO: renamed from: g */
        static boolean m30632g(byte b3) {
            return b3 >= 0;
        }

        /* JADX INFO: renamed from: h */
        static boolean m30633h(byte b3) {
            return b3 < -16;
        }

        /* JADX INFO: renamed from: i */
        static boolean m30634i(byte b3) {
            return b3 < -32;
        }

        /* JADX INFO: renamed from: j */
        private static char m30635j(int i3) {
            return (char) ((i3 & 1023) + okio.Utf8.LOG_SURROGATE_HEADER);
        }

        /* JADX INFO: renamed from: k */
        private static int m30636k(byte b3) {
            return b3 & okio.Utf8.REPLACEMENT_BYTE;
        }
    }

    static class UnpairedSurrogateException extends IllegalArgumentException {
    }

    /* JADX INFO: renamed from: a */
    public static Utf8 m30625a() {
        if (f37463a == null) {
            f37463a = new Utf8Safe();
        }
        return f37463a;
    }
}
