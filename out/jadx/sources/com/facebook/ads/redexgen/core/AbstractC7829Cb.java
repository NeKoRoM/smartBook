package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.ApicFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.CommentFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.Id3Frame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.InternalFrame;
import com.facebook.ads.internal.exoplayer2.thirdparty.metadata.id3.TextInformationFrame;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import java.util.Arrays;
import okhttp3.internal.http.StatusLine;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Cb */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC7829Cb {
    public static byte[] A00;
    public static String[] A01 = {"MFKZRNfE5LKgelOl5YZG5lkN79pCMSOj", "7XRJ9n3VKsznrkMad32wBzGjTyZQuAWt", "DODzeSGoEcF4lIeSgHx85i0M3f36R", "UN4uEosLC7l1uEf6nFtlcbZtnvtJNTdL", "LZW51xhWog0mzOBaK8aIWH1fPTNnB2TH", "5kk0Roeus2oZhYogqtjwPTNstKQRY8en", "saBem6mzmwGkGuCiSgbsTgInQDD10eKq", "7uf5GFKBHSfhhBvQi0nrSYO7FNHs97Sp"};
    public static final int A02;
    public static final int A03;
    public static final int A04;
    public static final int A05;
    public static final int A06;
    public static final int A07;
    public static final int A08;
    public static final int A09;
    public static final int A0A;
    public static final int A0B;
    public static final int A0C;
    public static final int A0D;
    public static final int A0E;
    public static final int A0F;
    public static final int A0G;
    public static final int A0H;
    public static final int A0I;
    public static final int A0J;
    public static final int A0K;
    public static final int A0L;
    public static final int A0M;
    public static final int A0N;
    public static final int A0O;
    public static final int A0P;
    public static final int A0Q;
    public static final int A0R;
    public static final int A0S;
    public static final int A0T;
    public static final int A0U;
    public static final String[] A0V;

    public static String A09(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A00, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 64);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0A() {
        A00 = new byte[]{Ascii.SYN, Ascii.SYN, Ascii.SYN, Ascii.SYN, 103, 76, 45, 110, 108, 125, 104, 97, 97, 108, Utf8.REPLACEMENT_BYTE, 44, 42, 85, 119, 125, 112, 32, 2, 8, 5, 65, 43, 0, Ascii.ESC, Ascii.ESC, Ascii.SUB, 56, 50, Utf8.REPLACEMENT_BYTE, 123, Ascii.f52493VT, 46, 53, 48, 92, 126, 114, 104, 110, 105, 116, 126, 123, 86, 78, 95, 72, 84, 104, 85, 89, 81, 123, 86, 78, 95, 72, 84, 91, 78, 83, 76, 95, 82, 126, 113, 122, 118, 125, 103, Ascii.SYN, 57, 62, 58, 50, 65, 118, 97, 110, 116, 103, 97, 114, 100, 101, Ascii.f52482FF, 47, 34, 34, 47, 42, Ascii.f52482FF, 47, 61, 61, 96, 71, 67, 86, Ascii.f52481EM, 62, 57, 52, 57, 40, 3, Ascii.f52480CR, 74, 40, Ascii.f52493VT, 4, Ascii.f52490SO, 93, 115, 126, 124, 116, Utf8.REPLACEMENT_BYTE, 82, 122, 107, 126, 115, 98, 76, 85, 69, 71, 82, 65, 83, 83, 72, 102, Ascii.DEL, 111, 121, 72, 101, 101, 126, 115, 42, 72, 107, 121, 121, 36, Ascii.DC4, Ascii.f52489SI, Ascii.DC2, 54, 9, Ascii.SYN, 58, Ascii.CAN, Ascii.ESC, Ascii.CAN, Ascii.f52493VT, Ascii.f52483FS, Ascii.f52480CR, Ascii.ETB, 49, 56, 32, 61, 55, Ascii.f52492US, 52, 61, 49, 62, 57, 46, 124, 17, 41, 47, 53, Utf8.REPLACEMENT_BYTE, 85, 126, 119, 120, 101, 121, 120, 76, 103, 96, 125, 122, 124, 44, 7, Ascii.f52484GS, 6, Ascii.f52483FS, Ascii.ESC, 6, Ascii.f52490SO, 1, 79, 40, Ascii.f52490SO, 1, 8, Ascii.f52483FS, Ascii.ESC, Ascii.f52490SO, 79, 61, Ascii.f52490SO, Ascii.f52492US, 105, 66, 88, 67, 89, 94, 67, 75, 68, 10, 120, 75, 90, 115, 88, 66, 89, 67, 68, 89, 81, 94, Ascii.DLE, 98, 95, 83, 91, 37, 10, 7, Ascii.NAK, Ascii.NAK, Ascii.f52489SI, 5, 70, 52, 9, 5, Ascii.f52480CR, 32, Ascii.f52489SI, 2, Ascii.DLE, Ascii.DLE, 10, 0, 2, Ascii.f52489SI, 37, 10, 19, 4, Ascii.f52488RS, 49, 40, Utf8.REPLACEMENT_BYTE, 112, Ascii.NAK, 50, 40, 46, 56, 17, 61, Utf8.REPLACEMENT_BYTE, 55, 54, 43, 17, 61, 60, 38, 55, Utf8.REPLACEMENT_BYTE, 34, 61, 32, 51, 32, 43, 114, 17, 58, 32, 59, 33, 38, 59, 51, 60, 113, 93, 71, 92, 70, 64, 75, 103, 86, 75, 87, 87, 75, 82, 65, 86, 77, 123, 98, 122, Ascii.DLE, 53, 58, 55, 49, 88, 125, 114, Ascii.DEL, 121, 60, 84, 125, 112, 112, 90, Ascii.DEL, 108, 117, 105, Ascii.DEL, 104, 123, 83, 114, 118, 99, Ascii.DEL, 55, 90, 114, 99, 118, 123, 64, 109, 119, 103, 107, 60, 10, Ascii.f52484GS, Ascii.f52481EM, Ascii.NAK, 74, 124, 123, 99, 46, 40, 46, 76, 111, 125, 125, 54, 0, 7, Ascii.f52492US, 82, 33, Ascii.f52484GS, Ascii.f52488RS, Ascii.f52484GS, 50, 3, 19, 2, 59, Ascii.f52492US, Ascii.f52480CR, 7, 94, 50, Ascii.ETB, Ascii.f52480CR, 10, Ascii.ESC, Ascii.DLE, Ascii.ETB, Ascii.DLE, Ascii.f52481EM, 80, 121, 112, 118, 97, 103, 122, 123, 124, 118, 73, 120, 100, 98, 101, 111, 66, 114, 117, 104, 42, 79, 104, 114, 116, 98, 42, Ascii.SUB, Ascii.f52484GS, 0, 66, 59, 10, Ascii.f52482FF, 7, 1, 0, 4, 52, 51, 46, 37, 32, 47, 34, 36, 126, 89, 81, 84, 93, 92, Ascii.CAN, 76, 87, Ascii.CAN, 72, 89, 74, 75, 93, Ascii.CAN, 91, 87, 85, 85, 93, 86, 76, Ascii.CAN, 89, 76, 76, 74, 81, 90, 77, 76, 93, 2, Ascii.CAN, 8, 47, 39, 34, 43, 42, 110, 58, 33, 110, 62, 47, 60, 61, 43, 110, 45, 33, 56, 43, 60, 110, 47, 60, 58, 110, 47, 58, 58, 60, 39, 44, 59, 58, 43, 111, 72, 64, 69, 76, 77, 9, 93, 70, 9, 89, 72, 91, 90, 76, 9, 64, 71, 77, 76, 81, 6, 74, 70, 92, 71, 93, 9, 72, 93, 93, 91, 64, 75, 92, 93, 76, 19, 9, 64, 103, 111, 106, 99, 98, 38, 114, 105, 38, 118, 103, 116, 117, 99, 38, 117, 114, 103, 104, 98, 103, 116, 98, 38, 97, 99, 104, 116, 99, 38, 101, 105, 98, 99, 55, Ascii.DLE, Ascii.CAN, Ascii.f52484GS, Ascii.DC4, Ascii.NAK, 81, 5, Ascii.f52488RS, 81, 1, Ascii.DLE, 3, 2, Ascii.DC4, 81, 5, Ascii.DC4, 9, 5, 81, Ascii.DLE, 5, 5, 3, Ascii.CAN, 19, 4, 5, Ascii.DC4, 75, 81, 9, 46, 38, 35, 42, 43, 111, 59, 32, 111, Utf8.REPLACEMENT_BYTE, 46, 61, 60, 42, 111, 58, 38, 33, 59, 119, 111, 46, 59, 59, 61, 38, 45, 58, 59, 42, 111, 57, 46, 35, 58, 42, 113, 86, 94, 91, 82, 83, Ascii.ETB, 67, 88, Ascii.ETB, 71, 86, 69, 68, 82, Ascii.ETB, 66, 94, 89, 67, Ascii.f52489SI, Ascii.ETB, 86, 67, 67, 69, 94, 85, 66, 67, 82, Ascii.f52480CR, Ascii.ETB, 41, Ascii.f52490SO, Ascii.f52483FS, Ascii.ESC, 79, 41, Ascii.SUB, Ascii.f52483FS, 6, 0, 1, 32, 9, 10, Ascii.f52480CR, 99, 74, 73, 78, 8, 119, 74, 70, 78, 101, 76, 79, 72, 79, 76, 81, 70, 85, 97, 118, 118, 96, 103, 106, Ascii.DEL, 118, 119, 68, 95, 90, Utf8.REPLACEMENT_BYTE, Ascii.f52482FF, 10, Ascii.DLE, Ascii.SYN, Ascii.ETB, 112, 86, 90, 82, Ascii.DC4, 50, 61, 52, 32, 39, 50, 80, 120, 118, 90, 114, 110, 109, 120, 113, 120, 80, 75, 87, 86, 92, 32, 8, 19, Ascii.f52489SI, Ascii.f52490SO, 4, 71, 53, 8, 4, Ascii.f52482FF, 82, 103, 96, 123, 114, 112, Ascii.DEL, 86, 69, 83, Ascii.ETB, 101, 88, 84, 92, Ascii.f52489SI, 38, 53, 35, 36, 40, 53, 34, 105, 68, 64, 87, 88, 1, 108, 68, 85, 64, 77, 124, 93, 68, Ascii.f52481EM, 124, 91, 68, Ascii.ESC, 60, 38, 32, 54, 1, 60, 36, 38, 60, 59, 56, 37, 36, Utf8.REPLACEMENT_BYTE, 52, 34, 48, 53, 39, 56, 34, 62, 35, 40, 74, 87, 86, 77, 70, 80, 68, 66, 83, 79, 70, 80, 80, 86, 113, 123, 118, 122, Ascii.f52484GS, 58, 48, 33, 39, 32, 38, 61, 53, 56, Utf8.REPLACEMENT_BYTE, Ascii.CAN, 5, 2, 4, 3, Ascii.ESC, 19, Ascii.CAN, 2, Ascii.ETB, Ascii.SUB, 52, 19, Ascii.f52490SO, 9, Ascii.f52489SI, 8, Ascii.DLE, Ascii.CAN, 19, 9, Ascii.f52483FS, 17, 93, 45, Ascii.DC2, Ascii.f52480CR, 120, 95, 66, 69, 67, 68, 92, 84, 95, 69, 80, 93, 17, 99, 94, 82, 90, Utf8.REPLACEMENT_BYTE, Ascii.DC4, Ascii.f52489SI, Ascii.f52489SI, 100, 79, 84, 84, 5, 104, 91, 64, 69, Ascii.f52483FS, 38, 57, 38, 46, 17, 10, 3, 8, 1, 107, 70, 83, 78, 73, 79, 108, 46, 69, 106, 79, 103, 102, 107, 118, 99, 118, 107, 116, 103, 55, Ascii.f52492US, 8, Ascii.f52492US, Ascii.DC4, Ascii.f52484GS, Ascii.f52489SI, Ascii.f52492US, 6, 46, Utf8.REPLACEMENT_BYTE, 42, 47, 42, Utf8.REPLACEMENT_BYTE, 42, Ascii.f52488RS, Utf8.REPLACEMENT_BYTE, 34, 39, 48, Ascii.CAN, 9, Ascii.f52483FS, 17, 93, 101, 
        99, 121, 115, 113, 124, 99, 76, 89, 68, 66, 67, 76, 65, Ascii.f52480CR, 107, 66, 65, 70, 83, 124, 105, 116, 107, 120, 61, 92, 112, 120, 111, 116, 126, 124, 115, 50, Ascii.f52481EM, Ascii.ESC, Ascii.f52481EM, Ascii.f52490SO, Ascii.f52482FF, 9, Ascii.DC2, Ascii.ETB, 113, 90, 72, Ascii.f52492US, 126, 88, 90, 109, 70, 84, 3, 116, 66, 85, 70, 84, 117, 115, 105, Ascii.DEL, 119, 84, 92, 81, 93, 75, 5, 58, 47, 56, 43, 47, Ascii.DC4, 8, 5, Ascii.DC2, 103, 88, 91, 92, 86, 70, 121, 122, 101, 125, 54, 70, 99, 120, 125, 116, 75, 84, 91, 100, 123, 38, 77, 100, 103, 96, 56, 7, Ascii.CAN, 71, 46, Ascii.f52484GS, 6, 3, 96, 95, 66, 94, Ascii.DLE, 119, 66, 95, 95, 70, 85, 86, 105, 113, 99, 116, 38, 68, 103, 106, 106, 103, 98, 47, Ascii.f52480CR, Ascii.f52488RS, 17, Ascii.DC4, Ascii.f52482FF, 96, 66, 89, 93, 69, 67, 45, Ascii.f52489SI, Ascii.DC2, Ascii.SUB, Ascii.f52489SI, Ascii.CAN, Ascii.f52490SO, Ascii.f52490SO, Ascii.DC4, Ascii.f52493VT, Ascii.CAN, 93, 47, Ascii.DC2, Ascii.f52488RS, Ascii.SYN, 96, 67, 73, 83, 88, 81, 84, 85, 92, 89, 83, 106, 73, 67, 89, 82, 95, 94, 95, 86, 83, 89, Ascii.SUB, 104, 85, 89, 81, 64, 101, 126, 123, 126, 91, 64, 69, Ascii.f52490SO, 124, 65, 77, 69, 66, 54, 82, 42, Ascii.f52481EM, 8, 94, 109, 122, 105, 62, 9, Ascii.f52493VT, Ascii.f52493VT, Ascii.f52480CR, 9, 78, 121, 104, 110, 115, 56, Ascii.f52489SI, Ascii.f52483FS, 3, Ascii.f52483FS, Ascii.f52493VT, 6, 119, 77, 92, 81, 77, 72, 76, 70, 5, 118, 74, 80, 73, 100, 89, 85, 93, 79, 114, 126, 118, 61, 59, 61, 79, 114, 113, 113, 121, 75, 70, 89, 75, 1, 51, Utf8.REPLACEMENT_BYTE, 48, 51, 34, Ascii.DLE, 5, Ascii.CAN, 3, Ascii.DC4, 9, 50, 53, 45, 46, 47, 52, Utf8.REPLACEMENT_BYTE, 41, Ascii.f52488RS, 38, 44, 94, 102, 100, 125, 125, 104, 105, 45, 120, 99, 102, 99, 98, 122, 99, 45, 96, 104, 121, 108, 105, 108, 121, 108, 45, 104, 99, 121, Ascii.DEL, 116, 55, 45, 82, 109, 110, 118, 33, 75, 96, 108, 83, 108, 111, 119, 32, 82, 111, 99, 107, 123, 71, 70, 73, 92, 73, 108, 80, 74, 83, 71, 123, 97, 122, 112, 52, 87, 120, 125, 100, 39, Ascii.ESC, 1, Ascii.SUB, Ascii.DLE, 0, 6, Ascii.NAK, Ascii.ETB, Ascii.f52492US, 101, 89, 67, 66, 94, 83, 68, 88, Ascii.SYN, 100, 89, 85, 93, Ascii.SYN, 53, 36, 38, 32, 61, Ascii.f52488RS, Ascii.f52493VT, Ascii.f52493VT, Ascii.f52480CR, 6, 125, 89, 71, 64, 73, 19, 57, 45, 48, 40, 47, 46, 41, 35, 96, Ascii.DC2, 47, 35, 43, 8, 34, 54, 43, 51, 52, 53, 34, 97, 75, 92, 70, 90, 66, 93, 66, 60, 41, 36, 42, 108, 122, 104, 117, 98, 117, 123, 102, Ascii.SYN, 1, Ascii.f52480CR, Ascii.f52489SI, 102, 113, 125, 124, 55, 39, 49, 32, Ascii.DEL, 98, Ascii.DEL, Ascii.SUB, 54, 43, 54, 80, 102, 98, 119, 3, 62, 58, 47, 88, 96, 100, 123, 103, 35, 37, 52, 60, 57, 62, 34, 95, 110, 105, 117, 123, 77, 74, 86, 90, 73, 78, 82, 77, 3, 4, Ascii.CAN, 3, 98, 101, 101, 115, 99, 97, 100, Ascii.DEL, 120, 96, 99, 97, 100, Ascii.DEL, 120, 96, 100, 120, 101, 99, Ascii.f52490SO, 59, 52, 61, 53, Ascii.f52489SI, 62, 56, 51, 53, 52, 118, 71, 65, 74, 76, 77, Ascii.f52489SI, 107, 76, 70, 87, 81, 86, 80, 75, 67, 78, Ascii.f52483FS, 45, 58, 58, 39, 58, 60, 0, Ascii.SUB, 9, Ascii.ESC, 0, 72, 37, Ascii.f52480CR, Ascii.f52483FS, 9, 4, 101, 94, 65, 17, 5, 1, 2, 36, 55, Utf8.REPLACEMENT_BYTE, 58, 51, 36, 91, 125, 110, 97, 108, 106, 0, 38, 61, 54, 53, 56, 55, 17, 10, 19, 78, 43, Ascii.f52482FF, 19, Ascii.f52490SO, 8, Ascii.ETB, Ascii.f52489SI, 2, 57, 37, 50, 52, 56, 48, 57, 62, 45, 50, 51, 119, 52, 56, 33, 50, 37, 119, 54, 37, 35, 119, 49, 59, 54, 48, 36, 109, 119, Ascii.DEL, 70, 74, 72, 69, 47, Ascii.f52489SI, Ascii.f52483FS, Ascii.SUB, 36, 41, 39, 54, 56, 33, 55, 59, 57, 9, 5, Ascii.f52483FS, Ascii.CAN, 75, 88, 65, 68, 75, 78, 86, 124, 113, 107, 115, 89, 91, 80, 81, 88, 68, 83, 98, 119, 117, Ascii.f52493VT, Ascii.f52489SI, 3, 5, 7, 77, 8, Ascii.DC2, 7, 5, 74, 78, 66, 68, 70, Ascii.f52482FF, 83, 77, 68, 60, 41, 34, 43, 36, 40, 95, 72, 78, 95, 92, 90, 64, 73, 100, 120, 118, 118, 116, 104, 102, 107, 122, 102, 104, 123, 0, Ascii.f52483FS, Ascii.DLE, Ascii.f52483FS, Utf8.REPLACEMENT_BYTE, 35, 34, 33, 37, 57, 37, 56, 40, 49, 44, 51, 44, 55, 55, 89, 95, 70, 121, Ascii.DEL, 102, 99, 44, 46, 43, 48, 120, 99, 105, 74, 79, 73};
    }

    static {
        A0A();
        A0A = AbstractC8161IK.A08(A09(1691, 3, 5));
        A0B = AbstractC8161IK.A08(A09(1733, 3, InterfaceC13347c3.d.b.f99516g));
        A04 = AbstractC8161IK.A08(A09(1638, 3, 21));
        A0C = AbstractC8161IK.A08(A09(1652, 3, InterfaceC13347c3.d.b.f99518i));
        A03 = AbstractC8161IK.A08(A09(14, 3, 62));
        A07 = AbstractC8161IK.A08(A09(1730, 3, 24));
        A02 = AbstractC8161IK.A08(A09(1635, 3, 5));
        A05 = AbstractC8161IK.A08(A09(1641, 3, 20));
        A06 = AbstractC8161IK.A08(A09(1747, 3, 125));
        A09 = AbstractC8161IK.A08(A09(1688, 3, 16));
        A08 = AbstractC8161IK.A08(A09(1659, 3, WebSocketProtocol.PAYLOAD_SHORT));
        A0F = AbstractC8161IK.A08(A09(1644, 4, 42));
        A0I = AbstractC8161IK.A08(A09(1662, 4, 118));
        A0J = AbstractC8161IK.A08(A09(1666, 3, 69));
        A0G = AbstractC8161IK.A08(A09(1655, 4, 88));
        A0S = AbstractC8161IK.A08(A09(1736, 4, 77));
        A0R = AbstractC8161IK.A08(A09(1726, 4, 28));
        A0E = AbstractC8161IK.A08(A09(1648, 4, 104));
        A0D = AbstractC8161IK.A08(A09(1631, 4, 14));
        A0Q = AbstractC8161IK.A08(A09(1718, 4, 12));
        A0M = AbstractC8161IK.A08(A09(1706, 4, 71));
        A0O = AbstractC8161IK.A08(A09(1710, 4, 73));
        A0N = AbstractC8161IK.A08(A09(1702, 4, 87));
        A0P = AbstractC8161IK.A08(A09(1714, 4, 51));
        A0L = AbstractC8161IK.A08(A09(1698, 4, InterfaceC13347c3.d.b.f99517h));
        A0H = AbstractC8161IK.A08(A09(1694, 4, InterfaceC13347c3.d.b.f99518i));
        A0U = AbstractC8161IK.A08(A09(IronSourceConstants.errorCode_TEST_SUITE_DISABLED, 4, 22));
        A0T = AbstractC8161IK.A08(A09(1740, 4, 24));
        A0K = AbstractC8161IK.A08(A09(0, 4, 123));
        A0V = new String[]{A09(137, 5, 74), A09(246, 12, 38), A09(309, 7, IronSourceConstants.FIRST_INSTANCE_RESULT), A09(329, 5, 20), A09(363, 5, 68), A09(744, 4, 113), A09(791, 6, 85), A09(825, 7, 116), A09(930, 4, 53), A09(993, 5, 61), A09(IronSourceError.ERROR_RV_ALL_SMASHES_SESSION_CAPPED, 7, 127), A09(1062, 6, 120), A09(1073, 5, 32), A09(1093, 3, 100), A09(1203, 3, 80), A09(1206, 3, 56), A09(1213, 6, 44), A09(1244, 4, 118), A09(1518, 6, 27), A09(875, 10, 20), A09(57, 11, 122), A09(1284, 3, 13), A09(352, 11, 87), A09(1135, 6, 63), A09(1356, 10, 52), A09(437, 11, 47), A09(68, 7, 83), A09(1584, 8, 35), A09(1626, 5, 105), A09(934, 9, InterfaceC13347c3.d.b.f99517h), A09(748, 6, 57), A09(1572, 6, 79), A09(258, 9, 35), A09(885, 12, 54), A09(17, 4, 84), A09(832, 5, 19), A09(754, 4, 119), A09(1346, 10, 84), A09(768, 6, 93), A09(IronSourceError.ERROR_RV_EXPIRED_ADS, 5, 90), A09(47, 10, 122), A09(96, 4, 14), A09(1342, 4, 127), A09(1190, 4, 80), A09(1379, 5, 5), A09(963, 10, 66), A09(897, 16, 61), A09(913, 17, 113), A09(StatusLine.HTTP_MISDIRECTED_REQUEST, 6, 76), A09(774, 6, 127), A09(344, 8, 94), A09(1524, 17, 98), A09(411, 10, 85), A09(1096, 8, 75), A09(448, 9, 1), A09(368, 5, 56), A09(1366, 13, 118), A09(281, 6, 18), A09(325, 4, 78), A09(758, 7, 19), A09(1559, 6, 113), A09(219, 13, 106), A09(1104, 8, 40), A09(947, 6, 36), A09(1018, 15, 93), A09(159, 7, 57), A09(1049, 8, 99), A09(1163, 11, InterfaceC13347c3.d.b.f99519j), A09(IronSourceConstants.RV_INSTANCE_SHOW_CHANCE, 4, 76), A09(1275, 9, 26), A09(1565, 7, 22), A09(958, 5, 67), A09(1578, 6, 20), A09(30, 9, 27), A09(21, 9, 33), A09(1078, 5, 119), A09(1219, 5, 92), A09(998, 7, 80), A09(1248, 11, 93), A09(797, 9, 119), A09(714, 4, 38), A09(IronSourceError.ERROR_NT_INSTANCE_LOAD_EMPTY_SERVER_DATA, 9, 101), A09(1005, 13, InterfaceC13347c3.d.b.f99516g), A09(1390, 5, InterfaceC13347c3.d.b.f99517h), A09(IronSourceError.ERROR_NT_LOAD_WHILE_LONG_INITIATION, 11, 47), A09(104, 5, 27), A09(953, 5, InterfaceC13347c3.d.b.f99513d), A09(1224, 7, 42), A09(166, 6, 20), A09(128, 9, 96), A09(80, 10, 64), A09(780, 11, 39), A09(1147, 16, 61), A09(1174, 16, 122), A09(1395, 14, 0), A09(1327, 9, 64), A09(InterfaceC13347c3.d.b.f99516g, 8, 42), A09(PsExtractor.AUDIO_STREAM, 6, 79), A09(397, 14, 62), A09(39, 8, 93), A09(837, 6, 9), A09(1384, 6, 46), A09(185, 7, 86), A09(1068, 5, 10), A09(172, 13, 28), A09(1336, 6, 104), A09(1409, 8, 27), A09(142, 10, 74), A09(1141, 6, InterfaceC13347c3.d.b.f99519j), A09(IronSourceConstants.RV_CALLBACK_AVAILABILITY_FALSE, 11, InterfaceC13347c3.d.b.f99519j), A09(1269, 6, 49), A09(1319, 8, 65), A09(267, 4, 38), A09(1513, 5, 26), A09(1264, 5, 18), A09(727, 8, 99), A09(90, 6, 14), A09(1123, 12, 70), A09(1231, 13, 101), A09(735, 9, 83), A09(393, 4, 54), A09(1194, 9, InterfaceC13347c3.d.b.f99517h), A09(384, 9, 50), A09(5, 9, 77), A09(427, 10, 71), A09(334, 10, 92), A09(765, 3, 87), A09(373, 11, 78), A09(271, 10, 29), A09(806, 8, 7), A09(1541, 6, 8), A09(870, 5, 95), A09(152, 7, 38), A09(IronSourceError.ERROR_RV_LOAD_FAIL_DUE_TO_INIT, 9, 60), A09(1083, 10, 86), A09(100, 4, 98), A09(198, 21, 47), A09(814, 11, 97), A09(117, 11, 95), A09(316, 9, 100), A09(287, 22, 18), A09(232, 14, InterfaceC13347c3.d.b.f99519j), A09(973, 8, 58), A09(1259, 5, 106), A09(1547, 12, 40), A09(75, 5, 23), A09(943, 4, 22), A09(1417, 8, IronSourceConstants.FIRST_INSTANCE_RESULT)};
    }

    public static int A00(C8145I4 c8145i4) {
        c8145i4.A0Z(4);
        int iA08 = c8145i4.A08();
        int atomType = AbstractC7816CO.A0F;
        if (iA08 == atomType) {
            c8145i4.A0Z(8);
            int iA0E = c8145i4.A0E();
            if (A01[5].charAt(25) != 'K') {
                throw new RuntimeException();
            }
            A01[6] = "v3dratF8uS1bGgr8CKDg71frPtPmOQP2";
            return iA0E;
        }
        Log.w(A09(981, 12, 11), A09(633, 37, 15));
        return -1;
    }

    public static ApicFrame A01(C8145I4 c8145i4) {
        String mimeType;
        int iA08 = c8145i4.A08();
        int iA09 = c8145i4.A08();
        int i3 = AbstractC7816CO.A0F;
        String strA09 = A09(981, 12, 11);
        if (iA09 == i3) {
            int iA010 = c8145i4.A08();
            int atomType = A01[0].charAt(15);
            if (atomType != 108) {
                throw new RuntimeException();
            }
            A01[5] = "qGElklccUGYaCPiJcZ7Rg4NshKbeEBAR";
            int iA00 = AbstractC7816CO.A00(iA010);
            if (iA00 == 13) {
                int atomType2 = A01[7].charAt(20);
                if (atomType2 != 83) {
                    throw new RuntimeException();
                }
                A01[6] = "0c2lioblnouP1EUceYfeEOePY9KxVly9";
                mimeType = A09(1669, 10, 34);
            } else {
                mimeType = iA00 == 14 ? A09(1679, 9, 99) : null;
            }
            if (mimeType == null) {
                Log.w(strA09, A09(1596, 30, 23) + iA00);
                return null;
            }
            c8145i4.A0Z(4);
            int atomSize = iA08 - 16;
            byte[] bArr = new byte[atomSize];
            int atomSize2 = bArr.length;
            c8145i4.A0c(bArr, 0, atomSize2);
            return new ApicFrame(mimeType, null, 3, bArr);
        }
        Log.w(strA09, A09(492, 35, 14));
        return null;
    }

    public static CommentFrame A02(int i3, C8145I4 c8145i4) {
        int iA08 = c8145i4.A08();
        int atomType = c8145i4.A08();
        int atomSize = AbstractC7816CO.A0F;
        if (atomType == atomSize) {
            c8145i4.A0Z(8);
            int atomSize2 = iA08 - 16;
            String strA0R = c8145i4.A0R(atomSize2);
            return new CommentFrame(A09(1744, 3, 77), strA0R, strA0R);
        }
        Log.w(A09(981, 12, 11), A09(457, 35, 120) + AbstractC7816CO.A02(i3));
        return null;
    }

    public static Id3Frame A03(int i3, String str, C8145I4 c8145i4, boolean z2, boolean z3) {
        int iA00 = A00(c8145i4);
        if (z3) {
            iA00 = Math.min(1, iA00);
        }
        if (iA00 >= 0) {
            if (z2) {
                return new TextInformationFrame(str, null, Integer.toString(iA00));
            }
            return new CommentFrame(A09(1744, 3, 77), str, Integer.toString(iA00));
        }
        Log.w(A09(981, 12, 11), A09(670, 33, 119) + AbstractC7816CO.A02(i3));
        return null;
    }

    public static Id3Frame A04(C8145I4 c8145i4) {
        int position = c8145i4.A06();
        int shortType = c8145i4.A08() + position;
        int typeTopByte = c8145i4.A08();
        int position2 = typeTopByte >> 24;
        int endPosition = position2 & 255;
        try {
            if (endPosition == 169 || endPosition == 65533) {
                int endPosition2 = 16777215 & typeTopByte;
                int position3 = A04;
                if (endPosition2 == position3) {
                    CommentFrame commentFrameA02 = A02(typeTopByte, c8145i4);
                    c8145i4.A0Y(shortType);
                    return commentFrameA02;
                }
                int position4 = A0A;
                if (endPosition2 != position4) {
                    int position5 = A0B;
                    if (endPosition2 != position5) {
                        int position6 = A05;
                        if (endPosition2 != position6) {
                            int position7 = A06;
                            if (endPosition2 != position7) {
                                int position8 = A0C;
                                if (endPosition2 == position8) {
                                    TextInformationFrame textInformationFrameA07 = A07(typeTopByte, A09(1445, 4, 35), c8145i4);
                                    c8145i4.A0Y(shortType);
                                    return textInformationFrameA07;
                                }
                                int position9 = A03;
                                if (endPosition2 == position9) {
                                    TextInformationFrame textInformationFrameA08 = A07(typeTopByte, A09(1457, 4, IronSourceConstants.FIRST_INSTANCE_RESULT), c8145i4);
                                    c8145i4.A0Y(shortType);
                                    return textInformationFrameA08;
                                }
                                int position10 = A07;
                                if (endPosition2 == position10) {
                                    TextInformationFrame textInformationFrameA09 = A07(typeTopByte, A09(1493, 4, 118), c8145i4);
                                    c8145i4.A0Y(shortType);
                                    return textInformationFrameA09;
                                }
                                int position11 = A02;
                                if (endPosition2 == position11) {
                                    TextInformationFrame textInformationFrameA010 = A07(typeTopByte, A09(1425, 4, 40), c8145i4);
                                    c8145i4.A0Y(shortType);
                                    return textInformationFrameA010;
                                }
                                int position12 = A09;
                                if (endPosition2 == position12) {
                                    TextInformationFrame textInformationFrameA011 = A07(typeTopByte, A09(1592, 4, 27), c8145i4);
                                    c8145i4.A0Y(shortType);
                                    if (A01[0].charAt(15) == 108) {
                                        A01[6] = "eyrANlZcPMjIlGp3ctz43NSDdPrpVkXq";
                                        return textInformationFrameA011;
                                    }
                                    throw new RuntimeException();
                                }
                                int position13 = A08;
                                if (endPosition2 == position13) {
                                    TextInformationFrame textInformationFrameA012 = A07(typeTopByte, A09(1441, 4, IronSourceConstants.FIRST_INSTANCE_RESULT), c8145i4);
                                    c8145i4.A0Y(shortType);
                                    return textInformationFrameA012;
                                }
                                int position14 = A0J;
                                if (endPosition2 == position14) {
                                    TextInformationFrame textInformationFrameA013 = A07(typeTopByte, A09(1449, 4, 107), c8145i4);
                                    c8145i4.A0Y(shortType);
                                    return textInformationFrameA013;
                                }
                                String str = A09(1287, 32, 77) + AbstractC7816CO.A02(typeTopByte);
                                c8145i4.A0Y(shortType);
                                return null;
                            }
                        }
                        TextInformationFrame textInformationFrameA014 = A07(typeTopByte, A09(1437, 4, 2), c8145i4);
                        c8145i4.A0Y(shortType);
                        return textInformationFrameA014;
                    }
                }
                TextInformationFrame textInformationFrameA015 = A07(typeTopByte, A09(1453, 4, 34), c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA015;
            }
            int position15 = A0I;
            if (typeTopByte == position15) {
                TextInformationFrame textInformationFrameA016 = A08(c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA016;
            }
            int position16 = A0G;
            if (typeTopByte == position16) {
                TextInformationFrame textInformationFrameA06 = A06(typeTopByte, A09(1465, 4, 116), c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA06;
            }
            int position17 = A0S;
            if (typeTopByte == position17) {
                TextInformationFrame textInformationFrameA017 = A06(typeTopByte, A09(1469, 4, 55), c8145i4);
                c8145i4.A0Y(shortType);
                if (A01[5].charAt(25) != 75) {
                    A01[5] = "dEL4MrWRD0Kzey4hGoWDZqcvUKARoqwc";
                    return textInformationFrameA017;
                }
                A01[3] = "cOy0hASJa7X3hhl8ive1T2ECen89aHEG";
                return textInformationFrameA017;
            }
            int i3 = A0R;
            if (A01[3].charAt(23) == 48) {
                throw new RuntimeException();
            }
            A01[5] = "gKC5wBYBO5OKTL9rk0LJP6CrzKHysN1x";
            if (typeTopByte == i3) {
                Id3Frame id3FrameA03 = A03(typeTopByte, A09(1429, 4, 120), c8145i4, true, false);
                c8145i4.A0Y(shortType);
                return id3FrameA03;
            }
            if (typeTopByte == A0E) {
                Id3Frame id3FrameA04 = A03(typeTopByte, A09(1433, 4, 118), c8145i4, true, true);
                c8145i4.A0Y(shortType);
                return id3FrameA04;
            }
            if (typeTopByte == A0F) {
                ApicFrame apicFrameA01 = A01(c8145i4);
                c8145i4.A0Y(shortType);
                return apicFrameA01;
            }
            if (typeTopByte == A0D) {
                TextInformationFrame textInformationFrameA018 = A07(typeTopByte, A09(1461, 4, 42), c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA018;
            }
            if (typeTopByte == A0Q) {
                TextInformationFrame textInformationFrameA019 = A07(typeTopByte, A09(1489, 4, 23), c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA019;
            }
            if (typeTopByte == A0M) {
                TextInformationFrame textInformationFrameA020 = A07(typeTopByte, A09(1473, 4, 45), c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA020;
            }
            if (typeTopByte == A0O) {
                TextInformationFrame textInformationFrameA021 = A07(typeTopByte, A09(1477, 4, 122), c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA021;
            }
            if (typeTopByte == A0N) {
                TextInformationFrame textInformationFrameA022 = A07(typeTopByte, A09(1485, 4, 93), c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA022;
            }
            if (typeTopByte == A0P) {
                TextInformationFrame textInformationFrameA023 = A07(typeTopByte, A09(1481, 4, 89), c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA023;
            }
            if (typeTopByte == A0L) {
                Id3Frame id3FrameA05 = A03(typeTopByte, A09(843, 14, 49), c8145i4, false, false);
                c8145i4.A0Y(shortType);
                return id3FrameA05;
            }
            if (typeTopByte == A0H) {
                Id3Frame id3FrameA06 = A03(typeTopByte, A09(857, 13, 67), c8145i4, false, true);
                c8145i4.A0Y(shortType);
                return id3FrameA06;
            }
            int position18 = A0U;
            if (typeTopByte == position18) {
                TextInformationFrame textInformationFrameA024 = A07(typeTopByte, A09(1503, 10, 119), c8145i4);
                c8145i4.A0Y(shortType);
                return textInformationFrameA024;
            }
            int position19 = A0T;
            if (typeTopByte == position19) {
                TextInformationFrame textInformationFrameA025 = A07(typeTopByte, A09(1497, 6, 119), c8145i4);
                c8145i4.A0Y(shortType);
                if (A01[2].length() == 29) {
                    A01[7] = "PHa0inyi7GEpnSXSpoRXSebHTJ1KJs15";
                    return textInformationFrameA025;
                }
                throw new RuntimeException();
            }
            int position20 = A0K;
            if (typeTopByte == position20) {
                InternalFrame internalFrameA05 = A05(c8145i4, shortType);
                c8145i4.A0Y(shortType);
                return internalFrameA05;
            }
            String str2 = A09(1287, 32, 77) + AbstractC7816CO.A02(typeTopByte);
            c8145i4.A0Y(shortType);
            return null;
        } catch (Throwable th) {
            c8145i4.A0Y(shortType);
            throw th;
        }
    }

    public static InternalFrame A05(C8145I4 c8145i4, int i3) {
        String strA0R = null;
        String strA0R2 = null;
        int atomPosition = -1;
        int i4 = -1;
        while (c8145i4.A06() < i3) {
            int atomType = c8145i4.A06();
            int atomSize = c8145i4.A08();
            int iA08 = c8145i4.A08();
            c8145i4.A0Z(4);
            if (iA08 == AbstractC7816CO.A0e) {
                int atomSize2 = atomSize - 12;
                String name = A01[0];
                if (name.charAt(15) != 'l') {
                    throw new RuntimeException();
                }
                A01[6] = "HO4eaJrrMSu6AjdqNxy31Do5DdGYo5fB";
                strA0R = c8145i4.A0R(atomSize2);
            } else if (iA08 == AbstractC7816CO.A0o) {
                strA0R2 = c8145i4.A0R(atomSize - 12);
            } else {
                if (iA08 == AbstractC7816CO.A0F) {
                    atomPosition = atomType;
                    i4 = atomSize;
                }
                c8145i4.A0Z(atomSize - 12);
            }
        }
        if (strA0R == null || strA0R2 == null || atomPosition == -1) {
            return null;
        }
        c8145i4.A0Y(atomPosition);
        c8145i4.A0Z(16);
        String name2 = c8145i4.A0R(i4 - 16);
        return new InternalFrame(strA0R, strA0R2, name2);
    }

    public static TextInformationFrame A06(int i3, String str, C8145I4 c8145i4) {
        int iA08 = c8145i4.A08();
        int atomType = c8145i4.A08();
        int atomSize = AbstractC7816CO.A0F;
        if (atomType == atomSize && iA08 >= 22) {
            c8145i4.A0Z(10);
            int iA0I = c8145i4.A0I();
            if (iA0I > 0) {
                String str2 = A09(0, 0, 95) + iA0I;
                int count = c8145i4.A0I();
                if (count > 0) {
                    str2 = str2 + A09(4, 1, 8) + count;
                }
                return new TextInformationFrame(str, null, str2);
            }
        }
        Log.w(A09(981, 12, 11), A09(IronSourceError.ERROR_NON_EXISTENT_INSTANCE, 39, 105) + AbstractC7816CO.A02(i3));
        return null;
    }

    public static TextInformationFrame A07(int i3, String str, C8145I4 c8145i4) {
        int iA08 = c8145i4.A08();
        int atomType = c8145i4.A08();
        int atomSize = AbstractC7816CO.A0F;
        if (atomType == atomSize) {
            c8145i4.A0Z(8);
            int atomSize2 = iA08 - 16;
            return new TextInformationFrame(str, null, c8145i4.A0R(atomSize2));
        }
        Log.w(A09(981, 12, 11), A09(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, 32, 49) + AbstractC7816CO.A02(i3));
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0023  */
    public static TextInformationFrame A08(C8145I4 c8145i4) {
        String str;
        int iA00 = A00(c8145i4);
        if (iA00 > 0) {
            int genreCode = A0V.length;
            if (iA00 <= genreCode) {
                int genreCode2 = iA00 - 1;
                str = A0V[genreCode2];
            } else {
                str = null;
            }
        } else {
            str = null;
        }
        if (str != null) {
            return new TextInformationFrame(A09(1441, 4, IronSourceConstants.FIRST_INSTANCE_RESULT), null, str);
        }
        Log.w(A09(981, 12, 11), A09(566, 35, 70));
        return null;
    }
}
