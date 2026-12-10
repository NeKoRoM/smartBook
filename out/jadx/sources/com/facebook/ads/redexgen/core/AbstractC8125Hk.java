package com.facebook.ads.redexgen.core;

import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.newreward.player.view.floatview.FloatWebTemplateView;
import com.p346my.target.common.models.IAdLoadingError;
import com.unity3d.mediation.LevelPlayAdError;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hk */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8125Hk {
    public static byte[] A00;
    public static String[] A01 = {"QaRNxGLOob9K4H7fRMkquel3h50VelkQ", "azTCGchk6", "mHgnG6dnf2MGZd5DpY3Fvtm9G", "tzEaWGaEvJza45cGoZVKtnbcUrArONKc", "oHJkPKeSQUNkwlTgdbaOwJQEOAFT8Z3w", "LswLHEYKeGvbNlCvRjNUSVWZKRT8D0Zx", "T5MrOQzei7G0RtN59lzfKQqgq2SafeDq", "ucBpJzW1cVnftjPi059PqZMmOpUXxZKe"};
    public static final Map<String, Integer> A02;
    public static final Pattern A03;
    public static final Pattern A04;
    public static final Pattern A05;

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A01;
            if (strArr[3].charAt(30) != strArr[7].charAt(30)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A01;
            strArr2[3] = "S3cqE9iPcF9hTGsbBg8LQ82o0ngu41Kq";
            strArr2[7] = "xg2fMgkDGF8jjQwJ6jhRkufT7C75CxKJ";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ WebSocketProtocol.PAYLOAD_SHORT);
            i6++;
        }
    }

    public static void A06() {
        A00 = new byte[]{57, 64, 108, 121, 124, 66, 54, 54, 66, 122, 101, 47, 50, 45, 99, 55, 50, 54, 66, 122, 101, 47, 50, 45, 99, 55, 50, 54, 66, 122, 101, 47, 50, 45, 99, 55, 66, 55, 58, 55, Ascii.ESC, Ascii.f52490SO, Ascii.f52493VT, 8, 53, 65, 65, 53, Ascii.f52480CR, Ascii.DC2, 88, 69, 90, Ascii.DC4, 64, 69, 65, 53, Ascii.f52480CR, Ascii.DC2, 88, 69, 90, Ascii.DC4, 64, 69, 65, 53, Ascii.f52480CR, Ascii.DC2, 88, 69, 90, Ascii.DC4, 64, 69, 65, 53, Ascii.f52480CR, 67, 53, 71, 86, 53, Ascii.f52480CR, 67, 86, 64, 53, 64, 77, 52, Ascii.CAN, Ascii.f52480CR, 8, Ascii.f52493VT, 54, 66, 66, 54, Ascii.f52490SO, 17, 91, 70, 89, Ascii.ETB, 67, 70, 66, 54, Ascii.f52490SO, 17, 91, 70, 89, Ascii.ETB, 67, 70, 66, 54, Ascii.f52490SO, 17, 91, 70, 89, Ascii.ETB, 67, 70, 66, 54, Ascii.f52490SO, 17, 91, 70, 89, Ascii.ETB, 67, 54, 67, 78, 116, 121, 124, 118, 112, 119, 121, 96, 112, 58, 53, 47, 50, 42, 46, 62, 44, 51, 50, 47, 62, 0, Ascii.DLE, Ascii.DC4, 0, 58, 42, 46, 58, 54, 58, 41, 50, 53, 62, 44, 55, 56, Utf8.REPLACEMENT_BYTE, 40, 45, 42, 38, 40, 42, Ascii.CAN, 19, 9, Ascii.f52493VT, Ascii.f52489SI, Ascii.f52492US, 71, 73, 68, 70, 78, 88, 86, 91, 84, 89, 82, 95, 94, 91, 86, 87, 85, 84, 94, Ascii.ETB, Ascii.f52481EM, 0, Ascii.DLE, 65, 79, 86, 70, 85, 74, 76, 79, 70, 87, 6, Ascii.SYN, Ascii.f52493VT, 19, 10, 98, 117, 114, 108, 121, 119, 111, 111, 100, 73, 75, 78, 79, 94, 72, 70, 95, 79, 95, 84, 93, 78, 72, 78, 89, 73, 79, 89, 101, 110, 105, 101, 105, 106, 103, 114, 99, 52, 56, 37, 54, 59, 68, 72, 85, 73, 65, 75, 72, 80, 66, 85, 69, 75, 82, 66, 125, 113, 108, 112, 109, 119, 114, 117, 89, 72, 83, 87, 73, 85, 84, Ascii.DC4, Ascii.f52490SO, Ascii.SYN, Ascii.f52481EM, 81, 84, 71, 94, 87, 89, 64, 80, Ascii.f52483FS, Ascii.f52481EM, 10, 19, Ascii.ESC, 1, Ascii.f52481EM, Ascii.SYN, 74, 79, 92, 69, 73, 65, 66, 74, 75, 64, 92, 65, 74, 0, 5, Ascii.SYN, Ascii.f52489SI, 3, Ascii.SYN, 5, Ascii.f52484GS, 62, 59, 40, 49, 61, 40, Utf8.REPLACEMENT_BYTE, Utf8.REPLACEMENT_BYTE, 52, 1, 4, Ascii.ETB, Ascii.f52490SO, 2, Ascii.ETB, 0, Ascii.f52483FS, Ascii.f52480CR, 8, Ascii.ESC, 2, 2, 1, 8, 2, 0, 97, 100, 119, 110, 104, 100, 98, 96, 107, 113, 100, 10, Ascii.f52489SI, Ascii.f52483FS, 5, 1, 2, 7, Ascii.CAN, Ascii.f52493VT, 9, Ascii.f52483FS, Ascii.f52493VT, Ascii.f52493VT, 0, 79, 74, 89, 64, 68, 89, 74, 69, 76, 78, 66, 71, 84, 77, 73, 84, 69, 78, 79, 66, 104, 109, 126, 103, 126, 105, 104, Ascii.DEL, 122, 105, 112, 104, 122, 119, 118, 116, 117, 83, 86, 69, 92, 68, 82, 86, 80, 69, 82, 82, 89, 78, 75, 88, 65, 89, 70, 75, 94, 79, 72, 70, 95, 79, Ascii.f52488RS, Ascii.ESC, 8, 17, 9, Ascii.SYN, Ascii.ESC, Ascii.f52490SO, Ascii.f52492US, Ascii.f52484GS, 8, Ascii.ESC, 3, 75, 78, 93, 68, 92, 67, 78, 91, 74, 72, 93, 74, 86, Ascii.f52484GS, Ascii.CAN, Ascii.f52493VT, Ascii.DC2, Ascii.f52480CR, Ascii.f52482FF, Ascii.f52493VT, 8, Ascii.f52482FF, Ascii.SYN, Ascii.DLE, 10, Ascii.f52483FS, 115, 118, 101, 124, 97, 126, 120, 123, 114, 99, 65, 64, 64, 85, 85, 76, 75, 78, 52, 53, 53, 32, 35, 59, 41, 50, 60, 37, 53, 116, 121, 125, 119, 98, 113, 105, 46, 35, 39, 45, 56, 47, 51, 98, 105, 98, 97, 99, 116, 100, 106, 115, 99, 48, Utf8.REPLACEMENT_BYTE, 36, 51, 52, 36, Utf8.REPLACEMENT_BYTE, 53, 61, 119, 125, 126, 99, 112, 125, 102, 121, 120, 101, 116, 91, 82, 79, 88, 78, 73, 90, 79, 88, 88, 83, 51, 32, 54, 61, 38, 60, 52, Ascii.f52483FS, Ascii.SUB, Ascii.DC2, Ascii.NAK, 8, Ascii.f52481EM, Ascii.DC4, 9, Ascii.DC4, 89, 86, 81, 77, 74, 73, 86, 87, 74, 91, 70, 78, 77, 69, 113, 121, 122, 114, 115, 120, 100, 121, 114, 54, 35, 48, 40, 119, 98, 117, 117, 126, 67, 86, 65, 65, 74, 93, 65, 72, 72, 75, 83, 107, 126, 105, 117, 71, 64, 65, 74, 86, 75, 74, 88, 69, 66, 89, 93, 68, 67, 70, 57, 62, 52, 57, 49, 62, 34, 53, 52, Ascii.f52490SO, 9, 3, Ascii.f52490SO, 0, 8, 67, 92, 69, 88, 83, 61, 62, 55, 61, Utf8.REPLACEMENT_BYTE, Ascii.f52490SO, 3, Ascii.DC4, 7, Ascii.f52482FF, 6, 7, Ascii.DLE, 72, 69, 82, 65, 74, 64, 65, 86, 70, 72, 81, 87, 76, Ascii.f52482FF, 1, Ascii.ETB, Ascii.f52490SO, 7, Ascii.DC2, 5, 5, Ascii.f52490SO, 44, 37, 45, 47, 46, 35, 40, 41, 38, 38, 47, 46, 5, 0, Ascii.f52490SO, 1, Ascii.f52484GS, Ascii.f52493VT, 5, Ascii.f52483FS, Ascii.f52482FF, 124, 121, 119, 120, 100, 115, Ascii.DEL, 98, 113, 124, 40, 45, 35, 44, 48, 39, 61, 37, 42, 61, 56, 54, 57, 37, 54, 62, 61, 53, 52, Utf8.REPLACEMENT_BYTE, 35, 62, 53, 40, 52, 61, 61, 62, 38, Ascii.f52489SI, 10, 4, Ascii.f52493VT, Ascii.ETB, 4, 17, 2, Ascii.SUB, 56, 61, 51, 60, 32, 51, 38, 49, 49, 58, 117, 112, 126, 113, 109, 126, 107, 124, 96, 35, 38, 40, 39, 59, Utf8.REPLACEMENT_BYTE, 38, 33, 36, 54, 51, 61, 50, 46, 41, 59, 54, 55, 53, 52, 10, Ascii.f52489SI, 1, Ascii.f52490SO, Ascii.DC2, Ascii.NAK, 3, 7, 1, Ascii.DC4, 3, 3, 8, 40, 45, 35, 44, 48, 55, 47, 61, 38, 40, 49, 33, 65, 68, 74, 69, 89, 94, 65, 76, 89, 72, 74, 95, 76, 84, 72, 77, 67, 76, 80, 87, 72, 69, 80, 65, 67, 86, 65, 93, Ascii.f52483FS, Ascii.f52481EM, Ascii.ETB, Ascii.CAN, 4, 3, 4, Ascii.NAK, Ascii.NAK, Ascii.f52483FS, Ascii.DC2, Ascii.f52483FS, 5, Ascii.NAK, 10, Ascii.f52489SI, 1, Ascii.f52490SO, Ascii.DC2, Ascii.f52492US, 3, 10, 10, 9, 17, 88, 93, 89, 81, Ascii.f52484GS, Ascii.CAN, Ascii.f52483FS, Ascii.DC4, Ascii.SYN, 3, Ascii.DC4, Ascii.DC4, Ascii.f52492US, Ascii.f52489SI, 10, Ascii.f52480CR, 6, Ascii.f52480CR, 45, 33, 39, 37, 46, 52, 33, Ascii.ESC, Ascii.ETB, 4, Ascii.f52481EM, Ascii.f52481EM, Ascii.CAN, 112, 120, 121, 116, 104, 112, 124, 108, 104, 124, 112, 124, 111, 116, 115, 120, 80, 88, 89, 84, 72, 80, 95, 81, 72, 88, 41, 33, 32, 45, 49, 41, 43, 54, 39, 44, 45, 32, 69, 77, 76, 65, 93, 69, 88, 93, 90, 88, 68, 77, 118, 126, Ascii.DEL, 114, 110, 118, 104, 126, 122, 124, 105, 126, 126, 117, Ascii.f52490SO, 6, 7, 10, Ascii.SYN, Ascii.f52490SO, Ascii.DLE, Ascii.f52489SI, 2, 
        Ascii.ETB, 6, 1, Ascii.f52489SI, Ascii.SYN, 6, 86, 94, 95, 82, 78, 86, 72, 75, 73, 82, 85, 92, 92, 73, 94, 94, 85, 5, Ascii.f52480CR, Ascii.f52482FF, 1, Ascii.f52484GS, 5, Ascii.f52483FS, Ascii.f52484GS, Ascii.SUB, Ascii.f52481EM, Ascii.f52484GS, 7, 1, Ascii.ESC, Ascii.f52480CR, 102, 110, 111, 98, 126, 102, 125, 98, 100, 103, 110, Ascii.DEL, 121, 110, 111, 67, 71, 74, 64, 71, 73, 70, 90, 76, 66, 91, 75, 73, 77, 74, 80, 71, 86, 65, 69, 73, 110, 106, 112, 119, 122, 113, 108, 112, 102, 123, 121, 117, 117, 119, 101, Ascii.DEL, 120, 124, 115, 100, 115, 120, 125, 101, 122, 123, 102, 119, 87, 88, 79, 64, 1, 2, 10, 2, Ascii.f52489SI, Ascii.f52480CR, Ascii.f52493VT, 81, 82, 87, 72, 91, 10, 9, Ascii.f52482FF, 19, 0, 1, Ascii.ETB, 4, 7, 38, 59, 40, 39, 46, 44, 6, Ascii.ESC, 8, 7, Ascii.f52490SO, Ascii.f52482FF, Ascii.ESC, Ascii.f52482FF, Ascii.f52480CR, Ascii.DC4, 9, Ascii.CAN, 19, Ascii.DC2, Ascii.f52492US, 7, Ascii.SYN, Ascii.ESC, Ascii.DC2, Ascii.DLE, Ascii.CAN, Ascii.ESC, 19, Ascii.DC2, Ascii.f52481EM, 5, Ascii.CAN, 19, 97, 112, 125, 116, 118, 99, 116, 116, Ascii.DEL, 51, 34, 47, 38, 55, 54, 49, 50, 54, 44, 42, 48, 38, 103, 118, 123, 114, 97, 126, 120, 123, 114, 99, 101, 114, 115, Ascii.SUB, Ascii.f52493VT, Ascii.SUB, Ascii.f52493VT, 19, Ascii.f52493VT, Ascii.f52484GS, 2, 3, Ascii.SUB, 84, 65, 69, 71, 76, 84, 81, 66, 66, 122, 111, 120, Ascii.DEL, 36, 61, 58, Utf8.REPLACEMENT_BYTE, 122, 102, Ascii.DEL, 103, Ascii.f52482FF, 19, Ascii.f52493VT, Ascii.CAN, Ascii.f52481EM, Ascii.f52490SO, Ascii.f52488RS, Ascii.DLE, 9, Ascii.f52481EM, 82, 87, 80, 82, 78, 71, 40, Utf8.REPLACEMENT_BYTE, 56, Utf8.REPLACEMENT_BYTE, 57, 57, 59, 42, 47, 40, 42, 54, Utf8.REPLACEMENT_BYTE, 37, 50, 51, 36, 49, 52, 1, Ascii.DC4, 17, Ascii.DC2, 56, 37, 57, 51, 40, 56, 37, 61, 36, Ascii.DC4, 9, Ascii.f52492US, 7, 10, 4, 10, 19, 3, 58, 40, 45, 45, 37, 44, 43, 59, 38, 62, 39, 51, 33, 44, 45, 47, 46, 112, 98, 109, 103, 122, 97, 113, 108, 116, 109, 3, Ascii.NAK, 17, Ascii.ETB, 2, Ascii.NAK, Ascii.NAK, Ascii.f52488RS, 41, Utf8.REPLACEMENT_BYTE, 59, 41, 50, Utf8.REPLACEMENT_BYTE, 54, 54, 45, 55, 59, 48, 48, Utf8.REPLACEMENT_BYTE, Ascii.f52484GS, 7, 2, Ascii.CAN, Ascii.f52493VT, Ascii.f52483FS, 41, 49, 35, 56, 54, 47, Utf8.REPLACEMENT_BYTE, 67, 92, 81, 68, 85, 82, 92, 69, 85, 116, 107, 102, 115, 98, 96, 117, 102, 126, Ascii.f52488RS, 1, Ascii.f52482FF, Ascii.f52481EM, 8, 10, Ascii.f52492US, 8, Ascii.DC4, 112, 109, 108, 116, 105, 106, 104, 115, 116, 125, 125, 104, Ascii.DEL, Ascii.DEL, 116, 73, 78, 95, 95, 86, 88, 86, 79, 95, 79, 90, 85, 108, 125, 121, 116, 90, 70, 71, 93, 90, 66, 75, 56, 35, 33, 45, 56, 35, 105, 111, 124, 115, 110, 109, 124, 111, 120, 115, 105, Ascii.NAK, Ascii.DC4, 19, Ascii.DLE, Ascii.DC4, Ascii.f52490SO, 8, Ascii.DC2, 4, 92, 67, 69, 70, 79, 94, 62, 33, 44, 40, 61, 56, 39, 38, 59, 42, 108, 115, 114, 111, 126, 104, 118, 116, 112, 126, 33, 61, 52, 52, 55, 47, Ascii.f52481EM, 5, Ascii.f52482FF, Ascii.f52482FF, Ascii.f52489SI, Ascii.ETB, 7, Ascii.DC2, 5, 5, Ascii.f52490SO};
    }

    static {
        A06();
        A05 = Pattern.compile(A05(1, 38, 96));
        A04 = Pattern.compile(A05(91, 49, 20));
        A03 = Pattern.compile(A05(39, 52, 23));
        A02 = new HashMap();
        A02.put(A05(IronSourceConstants.USING_CACHE_FOR_INIT_EVENT, 9, 107), -984833);
        A02.put(A05(149, 12, 37), -332841);
        A02.put(A05(161, 4, 31), -16711681);
        A02.put(A05(165, 10, 37), -8388652);
        A02.put(A05(175, 5, 51), -983041);
        A02.put(A05(180, 5, 49), -657956);
        A02.put(A05(185, 6, 4), -6972);
        A02.put(A05(191, 5, 91), -16777216);
        A02.put(A05(196, 14, 68), -5171);
        A02.put(A05(210, 4, 11), -16776961);
        A02.put(A05(214, 10, 93), -7722014);
        A02.put(A05(224, 5, 26), -5952982);
        A02.put(A05(229, 9, WebSocketProtocol.PAYLOAD_SHORT), -2180985);
        A02.put(A05(238, 9, 84), -10510688);
        A02.put(A05(247, 10, 66), -8388864);
        A02.put(A05(257, 9, 120), -2987746);
        A02.put(A05(266, 5, 41), -32944);
        A02.put(A05(271, 14, 89), -10185235);
        A02.put(A05(285, 8, 96), -1828);
        A02.put(A05(293, 7, 68), -2354116);
        A02.put(A05(300, 4, 9), -16711681);
        A02.put(A05(304, 8, 75), -16777077);
        A02.put(A05(312, 8, 6), -16741493);
        A02.put(A05(320, 13, 80), -4684277);
        A02.put(A05(333, 8, 26), -5658199);
        A02.put(A05(341, 9, 36), -16751616);
        A02.put(A05(350, 8, 27), -5658199);
        A02.put(A05(358, 9, 23), -4343957);
        A02.put(A05(367, 11, 123), -7667573);
        A02.put(A05(378, 14, 16), -11179217);
        A02.put(A05(392, 10, 85), -29696);
        A02.put(A05(402, 10, 88), -6737204);
        A02.put(A05(TTAdConstant.IMAGE_URL_CODE, 7, IronSourceConstants.FIRST_INSTANCE_RESULT), -7667712);
        A02.put(A05(419, 10, 101), -1468806);
        A02.put(A05(429, 12, 73), -7357297);
        A02.put(A05(441, 13, 84), -12042869);
        A02.put(A05(454, 13, 4), -13676721);
        A02.put(A05(467, 13, 81), -13676721);
        A02.put(A05(480, 13, 7), -16724271);
        A02.put(A05(493, 10, 105), -7077677);
        A02.put(A05(PglCryptUtils.COMPRESS_FAILED, 8, 91), -60269);
        A02.put(A05(511, 11, 46), -16728065);
        A02.put(A05(522, 7, InterfaceC13347c3.d.b.f99517h), -9868951);
        A02.put(A05(529, 7, 52), -9868951);
        A02.put(A05(536, 10, 120), -14774017);
        A02.put(A05(FloatWebTemplateView.FLOAT_EXPAND_VIEW, 9, 40), -5103070);
        A02.put(A05(555, 11, InterfaceC13347c3.d.b.f99518i), -1296);
        A02.put(A05(566, 11, 67), -14513374);
        A02.put(A05(577, 7, 43), -65281);
        A02.put(A05(584, 9, 5), -2302756);
        A02.put(A05(593, 10, 64), -460545);
        A02.put(A05(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION, 4, 95), -10496);
        A02.put(A05(IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT, 9, 104), -2448096);
        A02.put(A05(IronSourceError.ERROR_BN_UNSUPPORTED_SIZE, 4, 47), -8355712);
        A02.put(A05(IronSourceError.ERROR_DO_BN_LOAD_DURING_SHOW, 5, InterfaceC13347c3.d.b.f99517h), -16744448);
        A02.put(A05(LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, 11, 90), -5374161);
        A02.put(A05(636, 4, IronSourceConstants.FIRST_INSTANCE_RESULT), -8355712);
        A02.put(A05(640, 8, 81), -983056);
        A02.put(A05(648, 7, 83), -38476);
        A02.put(A05(655, 9, 46), -3318692);
        A02.put(A05(664, 6, 25), -11861886);
        A02.put(A05(670, 5, 84), -16);
        A02.put(A05(675, 5, 40), -989556);
        A02.put(A05(680, 8, 28), -1644806);
        A02.put(A05(688, 13, 90), -3851);
        A02.put(A05(IronSourceError.ERROR_NT_LOAD_AFTER_LONG_INITIATION, 9, 30), -8586240);
        A02.put(A05(710, 12, 62), -1331);
        A02.put(A05(722, 9, 23), -5383962);
        A02.put(A05(731, 10, InterfaceC13347c3.d.b.f99517h), -1015680);
        A02.put(A05(741, 9, 58), -2031617);
        A02.put(A05(750, 20, 47), -329006);
        A02.put(A05(770, 9, 29), -2894893);
        A02.put(A05(779, 10, 42), -7278960);
        A02.put(A05(789, 9, InterfaceC13347c3.d.b.f99513d), -2894893);
        A02.put(A05(798, 9, 49), -18751);
        A02.put(A05(807, 11, 36), -24454);
        A02.put(A05(818, 13, 24), -14634326);
        A02.put(A05(831, 12, 58), -7876870);
        A02.put(A05(843, 14, 83), -8943463);
        A02.put(A05(857, 14, 90), -8943463);
        A02.put(A05(871, 14, 14), -5192482);
        A02.put(A05(885, 11, 24), -32);
        A02.put(A05(896, 4, 74), -16711936);
        A02.put(A05(900, 9, 15), -13447886);
        A02.put(A05(909, 5, 29), -331546);
        A02.put(A05(914, 7, 62), -65281);
        A02.put(A05(921, 6, 8), -8388608);
        A02.put(A05(927, 16, 99), -10039894);
        A02.put(A05(943, 10, 67), -16777011);
        A02.put(A05(953, 12, 58), -4565549);
        A02.put(A05(965, 12, 86), -7114533);
        A02.put(A05(977, 14, 101), -12799119);
        A02.put(A05(991, 15, 29), -8689426);
        A02.put(A05(1006, 17, 69), -16713062);
        A02.put(A05(1023, 15, 22), -12004916);
        A02.put(A05(IronSourceError.ERROR_RV_SHOW_EXCEPTION, 15, 117), -3730043);
        A02.put(A05(1053, 12, 80), -15132304);
        A02.put(A05(1065, 9, 90), -655366);
        A02.put(A05(1074, 9, 125), -6943);
        A02.put(A05(1083, 8, 104), -6987);
        A02.put(A05(1091, 11, 108), -8531);
        A02.put(A05(IronSourceConstants.RV_API_HAS_AVAILABILITY_FALSE, 4, 71), -16777088);
        A02.put(A05(1106, 7, 16), -133658);
        A02.put(A05(IronSourceConstants.RV_CALLBACK_SHOW_FAILED, 5, 64), -8355840);
        A02.put(A05(1118, 9, 27), -9728477);
        A02.put(A05(1127, 6, 55), -23296);
        A02.put(A05(1133, 9, 23), -47872);
        A02.put(A05(1142, 6, 5), -2461482);
        A02.put(A05(1148, 13, 9), -1120086);
        A02.put(A05(1161, 9, InterfaceC13347c3.d.b.f99518i), -6751336);
        A02.put(A05(1170, 13, 61), -5247250);
        A02.put(A05(1183, 13, 105), -2396013);
        A02.put(A05(1196, 10, 20), -4139);
        A02.put(A05(1206, 9, 90), -9543);
        A02.put(A05(1215, 4, 116), -3308225);
        A02.put(A05(1219, 4, 42), -16181);
        A02.put(A05(1223, 4, 116), -2252579);
        A02.put(A05(1227, 10, 2), -5185306);
        A02.put(A05(1237, 6, 92), -8388480);
        A02.put(A05(1243, 13, 36), -10079335);
        A02.put(A05(1256, 3, 41), -65536);
        A02.put(A05(1266, 9, 52), -4419697);
        A02.put(A05(1275, 9, 24), -12490271);
        A02.put(A05(1284, 11, 55), -7650029);
        A02.put(A05(1295, 6, 62), -360334);
        A02.put(A05(1301, 10, 125), -744352);
        A02.put(A05(IronSourceConstants.RV_AUCTION_RESPONSE_WATERFALL, 8, 14), -13726889);
        A02.put(A05(1319, 8, 36), -2578);
        A02.put(A05(1327, 6, 32), -6270419);
        A02.put(A05(1333, 6, 16), -4144960);
        A02.put(A05(1339, 7, 36), -7876885);
        A02.put(A05(1346, 9, 78), -9807155);
        A02.put(A05(1355, 9, 121), -9404272);
        A02.put(A05(1364, 9, 19), -9404272);
        A02.put(A05(1373, 4, 125), -1286);
        A02.put(A05(1377, 11, 100), -16711809);
        A02.put(A05(1388, 9, 68), -12156236);
        A02.put(A05(1397, 3, 69), -2968436);
        A02.put(A05(IronSourceConstants.RV_CAP_PLACEMENT, 4, 102), -16744320);
        A02.put(A05(IAdLoadingError.LoadErrorType.NOT_FOUND, 7, 80), -2572328);
        A02.put(A05(1411, 6, 50), -40121);
        A02.put(A05(1417, 11, 99), 0);
        A02.put(A05(1428, 9, 31), -12525360);
        A02.put(A05(1437, 6, 84), -1146130);
        A02.put(A05(1443, 5, 55), -663885);
        A02.put(A05(1448, 5, 49), -1);
        A02.put(A05(1453, 10, 101), -657931);
        A02.put(A05(1463, 6, 38), -256);
        A02.put(A05(1469, 11, 30), -6632142);
    }

    public static int A00(int i3, int i4, int i5) {
        return A01(255, i3, i4, i5);
    }

    public static int A01(int i3, int i4, int i5, int i6) {
        return (i3 << 24) | (i4 << 16) | (i5 << 8) | i6;
    }

    public static int A02(String str) {
        return A04(str, true);
    }

    public static int A03(String str) {
        return A04(str, false);
    }

    public static int A04(String str, boolean z2) {
        int i3;
        AbstractC8120Hf.A03(!TextUtils.isEmpty(str));
        String strReplace = str.replace(A05(0, 1, InterfaceC13347c3.d.b.f99513d), A05(0, 0, 32));
        if (strReplace.charAt(0) == '#') {
            int i4 = (int) Long.parseLong(strReplace.substring(1), 16);
            if (strReplace.length() == 7) {
                return (-16777216) | i4;
            }
            if (strReplace.length() == 9) {
                return ((i4 & 255) << 24) | (i4 >>> 8);
            }
            throw new IllegalArgumentException();
        }
        if (strReplace.startsWith(A05(1262, 4, 13))) {
            Matcher matcher = (z2 ? A03 : A04).matcher(strReplace);
            if (matcher.matches()) {
                if (z2) {
                    i3 = (int) (Float.parseFloat(matcher.group(4)) * 255.0f);
                } else {
                    i3 = Integer.parseInt(matcher.group(4), 10);
                }
                return A01(i3, Integer.parseInt(matcher.group(1), 10), Integer.parseInt(matcher.group(2), 10), Integer.parseInt(matcher.group(3), 10));
            }
        } else if (strReplace.startsWith(A05(1259, 3, 40))) {
            Matcher matcher2 = A05.matcher(strReplace);
            if (matcher2.matches()) {
                return A00(Integer.parseInt(matcher2.group(1), 10), Integer.parseInt(matcher2.group(2), 10), Integer.parseInt(matcher2.group(3), 10));
            }
        } else {
            Integer color = A02.get(AbstractC8161IK.A0M(strReplace));
            if (color != null) {
                return color.intValue();
            }
        }
        throw new IllegalArgumentException();
    }
}
