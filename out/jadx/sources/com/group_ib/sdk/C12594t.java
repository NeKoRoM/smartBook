package com.group_ib.sdk;

import android.util.Base64;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.zip.CRC32;
import okio.Segment;
import okio.Utf8;

/* JADX INFO: renamed from: com.group_ib.sdk.t */
/* JADX INFO: loaded from: classes11.dex */
public final class C12594t {

    /* JADX INFO: renamed from: a */
    public static final String f94425a = C12508a0.m88981b(1);

    /* JADX INFO: renamed from: b */
    public static final String f94426b = C12508a0.m88981b(2);

    /* JADX INFO: renamed from: c */
    public static final int[] f94427c = {113, 11, 53, 101, 47, 23, 41, InterfaceC13347c3.d.b.f99513d, 19, 37, 29, 73, InterfaceC13347c3.d.b.f99516g, 97, 89, 71, 59, 107, 31, 79, 83, 43, 13, 17, 61, 67};

    /* JADX INFO: renamed from: d */
    public static final int[] f94428d = {1009, 131, 1699, 1283, 587, 967, 929, 271, 773, 1811, 1373, 1319, 809, 971, 1249, 1361, 1697, 593, 367, 1879, 1667, 523, 1789, 1523, 557, 1049};

    /* JADX INFO: renamed from: e */
    public static final int[] f94429e = {7127, 15313, 3203, 9181, 16927, 42169, 48079, 49853, 23417, 30851, 21401, 28793, 17449, 16067, 38281, 33637, 44711, 7853, 16657, 46831, 19913, 1987, 47111, 51449, 27767, 17747};

    /* JADX INFO: renamed from: f */
    public static final int[] f94430f = {4643, 2129, 1399, 719, 787, 881, 7879, 499, 4721, 3187, 3203, 7333, 3527, 7451, 5399, 1733, 3583, 3863, 661, 4591, 257, 7717, 3877, 7691, 4597, 6701};

    /* JADX INFO: renamed from: g */
    public static final int[] f94431g = {397, 137, 1009, 181, 881, 379, 107, 919, 229, 1019, 809, 359, 17, 409, 179, 13, 37, 431, 199, 257, 929, 197, 859, PglCryptUtils.COMPRESS_FAILED, 127, 29};

    /* JADX INFO: renamed from: a */
    public static String m89149a(String str) {
        int i3;
        int i4;
        int iCodePointAt;
        int iCodePointAt2;
        int i5;
        if (str == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder(str.length());
            int i6 = 0;
            int i7 = 0;
            while (i6 < str.length()) {
                int iCodePointAt3 = str.codePointAt(i6);
                if (iCodePointAt3 >= 8) {
                    if (iCodePointAt3 < 128) {
                        i5 = (((iCodePointAt3 - 8) + f94427c[i7 % 26]) % 120) + 8;
                    } else {
                        if (iCodePointAt3 < 2048) {
                            i3 = (((iCodePointAt3 - 128) + f94428d[i7 % 26]) % 1920) + 128;
                            i4 = (i3 >> 6) | PsExtractor.AUDIO_STREAM;
                        } else if (iCodePointAt3 < 55296) {
                            i3 = (((iCodePointAt3 - C13781a.f101803n) + f94429e[i7 % 26]) % 53248) + C13781a.f101803n;
                            sb.appendCodePoint((i3 >> 12) | 224);
                            i4 = ((i3 >> 6) & 63) | 128;
                        } else {
                            if (iCodePointAt3 < 56320) {
                                int i8 = i6 + 1;
                                if (i8 >= str.length() || (iCodePointAt2 = str.codePointAt(i8)) < 56320 || iCodePointAt2 >= 57344) {
                                }
                            } else if (iCodePointAt3 < 57344) {
                                if (i6 != 0 && (iCodePointAt = str.codePointAt(i6 - 1)) >= 55296 && iCodePointAt < 56320) {
                                    int i9 = iCodePointAt3 - Utf8.LOG_SURROGATE_HEADER;
                                    int[] iArr = f94431g;
                                    i3 = (((((i9 + iArr[i7 % 26]) % 1024) + Utf8.LOG_SURROGATE_HEADER) & 1023) | ((((((iCodePointAt - 55296) + iArr[(i7 - 1) % 26]) % 1024) + 55296) & 1023) << 10)) + 65536;
                                    sb.appendCodePoint((i3 >> 18) | PsExtractor.VIDEO_STREAM_MASK);
                                    sb.appendCodePoint(((i3 >> 12) & 63) | 128);
                                    i4 = ((i3 >> 6) & 63) | 128;
                                }
                            } else if (iCodePointAt3 >= 57344) {
                                i3 = (((iCodePointAt3 - 57344) + f94430f[i7 % 26]) % Segment.SIZE) + 57344;
                                sb.appendCodePoint((i3 >> 12) | 224);
                                i4 = ((i3 >> 6) & 63) | 128;
                            }
                            i6++;
                            i7++;
                        }
                        sb.appendCodePoint(i4);
                        i5 = (i3 & 63) | 128;
                    }
                    sb.appendCodePoint(i5);
                    i6++;
                    i7++;
                }
                i7--;
                i6++;
                i7++;
            }
            String string = sb.toString();
            CRC32 crc32 = new CRC32();
            crc32.update(string.getBytes("ISO-8859-1"));
            long value = crc32.getValue();
            return Base64.encodeToString(f94426b.getBytes(), 2) + Base64.encodeToString(string.getBytes("ISO-8859-1"), 2) + Base64.encodeToString(new byte[]{(byte) ((value >> 24) & 255), (byte) ((value >> 16) & 255), (byte) ((value >> 8) & 255), (byte) (value & 255)}, 2);
        } catch (Exception e3) {
            C12572n1.m89095i(f94425a, "failed to mangle pkt", e3);
            return null;
        }
    }
}
