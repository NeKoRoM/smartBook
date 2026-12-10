package com.facebook.ads.redexgen.core;

import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.unity3d.mediation.LevelPlayAdError;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.6m */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC74856m extends AbstractC7937Ee {
    public static byte[] A0d;
    public static String[] A0e = {"Ge6L00ZjjOeYHDl50zGOOqrmdGovIqOu", "cZwDGWYiz", "7CqInds9V1jaFSNLfCM07V3", "b7rrbxwR0Y2sYL3PAoER7xvxvxjYzaQU", "wmBwCsiUZd1Ya1BvurlHvY1RuH3FyZYs", "2ZpOIbX2LW06otFhCB4sq8DtxFPNNyvf", "JjLmntNee2XyXIifQDqG0Yu", "8KAQonnGP"};
    public static final byte[] A0f;
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaCodec A06;
    public Format A07;
    public InterfaceC7772Bg<FrameworkMediaCrypto> A08;
    public InterfaceC7772Bg<FrameworkMediaCrypto> A09;
    public C7875DL A0A;
    public ByteBuffer A0B;
    public boolean A0C;
    public boolean A0D;
    public boolean A0E;
    public boolean A0F;
    public boolean A0G;
    public boolean A0H;
    public boolean A0I;
    public boolean A0J;
    public boolean A0K;
    public boolean A0L;
    public boolean A0M;
    public boolean A0N;
    public boolean A0O;
    public boolean A0P;
    public boolean A0Q;
    public boolean A0R;
    public ByteBuffer[] A0S;
    public ByteBuffer[] A0T;
    public C7749BH A0U;
    public final MediaCodec.BufferInfo A0V;
    public final C76649u A0W;
    public final C9179Yw A0X;
    public final C9179Yw A0Y;
    public final InterfaceC7773Bh<FrameworkMediaCrypto> A0Z;
    public final InterfaceC7881DR A0a;
    public final List<Long> A0b;
    public final boolean A0c;

    public static String A0Z(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0d, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 62);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0j() {
        A0d = new byte[]{-60, -72, -6, Ascii.f52480CR, Ascii.f52482FF, -72, 6, 7, -72, Ascii.f52493VT, -3, -5, Ascii.f52480CR, 10, -3, -72, -4, -3, -5, 7, -4, -3, 10, -72, -7, Ascii.f52490SO, -7, 1, 4, -7, -6, 4, -3, -58, -72, -20, 10, 17, 1, 6, -1, -72, Ascii.f52482FF, 7, -72, 8, 10, 7, -5, -3, -3, -4, -72, Ascii.f52489SI, 1, Ascii.f52482FF, 0, -72, -90, -117, -117, -117, -117, -117, -116, -111, -110, -113, -115, -98, -117, -117, -99, -97, -100, -115, -112, -108, -117, -117, -117, -117, -117, -117, -116, -111, -109, -98, -96, -117, -95, -116, -114, -115, -117, -117, -117, -117, -117, -117, -116, -111, -112, -109, -109, -109, -113, -117, -97, -98, -96, -110, -116, -116, -109, -100, -117, -117, -117, -115, -95, -99, -95, -116, -98, -114, -116, -98, -114, -115, -110, -112, -97, -110, -109, -44, -39, -25, -26, -23, Ascii.NAK, 9, 34, Ascii.ETB, Ascii.SYN, -70, -24, -29, -106, -23, -37, -23, -23, -33, -27, -28, -106, -24, -37, -25, -21, -33, -24, -37, -23, -106, -23, -37, -39, -21, -24, -37, -106, -38, -37, -39, -27, -38, -37, -24, -106, -36, -27, -24, -106, -12, Ascii.f52482FF, Ascii.f52493VT, Ascii.DLE, 8, -57, Ascii.f52481EM, Ascii.f52482FF, Ascii.CAN, Ascii.f52483FS, Ascii.DLE, Ascii.f52481EM, Ascii.f52482FF, Ascii.SUB, -57, 8, -57, -21, Ascii.f52481EM, Ascii.DC4, -6, Ascii.f52482FF, Ascii.SUB, Ascii.SUB, Ascii.DLE, Ascii.SYN, Ascii.NAK, -12, 8, Ascii.NAK, 8, Ascii.f52490SO, Ascii.f52482FF, Ascii.f52481EM, -66, -42, -43, -38, -46, -76, -32, -43, -42, -44, -61, -42, -33, -43, -42, -29, -42, -29, -50, -52, -41, -83, -60, -9, -8, -19, -18, -14, -83, -32, -11, -30, -83, -29, -28, -30, -103, -105, -94, 120, -113, -62, -61, -72, -71, -67, 120, -85, -64, -83, 120, -82, -81, -83, 120, -67, -81, -83, -65, -68, -81, Ascii.f52482FF, 10, Ascii.NAK, -21, 10, 17, 8, -21, -2, Ascii.DC2, 1, 6, Ascii.f52482FF, -21, 1, 2, 0, Ascii.f52482FF, 1, 2, Ascii.f52489SI, -21, 10, Ascii.f52480CR, -16, -42, -44, -33, -75, -44, -37, -46, -75, -35, -48, -53, -52, -42, -75, -53, -52, -54, -42, -53, -52, -39, -75, -56, -35, -54, 2, 0, Ascii.f52493VT, -31, 1, 41, Ascii.f52483FS, Ascii.ETB, Ascii.f52483FS, Ascii.DC4, -31, Ascii.ESC, -27, -23, -25, -31, Ascii.ETB, Ascii.CAN, Ascii.SYN, 34, Ascii.ETB, Ascii.CAN, -35, -37, -26, -68, -36, 4, -9, -14, -9, -17, -68, -10, -64, -60, -62, -68, -14, -13, -15, -3, -14, -13, -68, 1, -13, -15, 3, 0, -13, -28, -30, -19, -61, -24, -38, -40, -61, -10, Ascii.f52493VT, -8, -61, -7, -6, -8, -66, -68, -57, -99, -62, -76, -78, -99, -48, -27, -46, -99, -45, -44, -46, -99, -30, -44, -46, -28, -31, -44, 3, 1, Ascii.f52482FF, -30, Ascii.NAK, 32, 32, 43, Ascii.f52484GS, 34, 34, Ascii.f52481EM, 38, -30, 42, Ascii.f52484GS, Ascii.CAN, Ascii.f52481EM, 35, -30, Ascii.CAN, Ascii.f52481EM, Ascii.ETB, 35, Ascii.CAN, Ascii.f52481EM, 38, -30, Ascii.NAK, 42, Ascii.ETB, -72, -74, -63, -105, -54, -42, -43, -40, -48, -46, -52, -105, -54, -33, -52, -105, -51, -50, -52, -40, -51, -50, -37, -105, -54, -32, -50, -36, -40, -42, -50, -17, -19, -8, -50, 1, Ascii.f52480CR, Ascii.f52482FF, Ascii.f52489SI, 7, 9, 3, -50, 1, Ascii.SYN, 3, -50, 4, 5, 3, Ascii.f52489SI, 4, 5, Ascii.DC2, -50, 1, Ascii.ETB, 5, 19, Ascii.f52489SI, Ascii.f52480CR, 5, -50, 19, 5, 3, Ascii.NAK, Ascii.DC2, 5, -60, -62, -51, -93, -36, -28, -28, -36, -31, -38, -93, -42, -42, -40, -93, -39, -38, -40, -28, -39, -38, -25, -44, -46, -35, -77, -20, -12, -12, -20, -15, -22, -77, -5, -12, -9, -25, -18, -8, -77, -23, -22, -24, -12, -23, -22, -9, -56, -58, -47, -89, -21, -28, -89, -17, -30, -35, -34, -24, -40, -35, -34, -36, -24, -35, -34, -21, -89, -38, -17, -36, -9, -15, -47, -27, -39, -43, -44, -12, -18, -50, -30, -42, -45, -47, -53, -59, -91, -65, -80, -88, -88, -34, -40, -72, -43, -62, -69, -69, -95, -101, 123, -94, -125, -122, -125, -65, -63, -49, -45, -57, -48, -61, -79, -61, -47, -47, -57, -51, -52, -61, -56, -63, -50, -50, -59, -52, -115, -61, -49, -43, -50, -44, Ascii.f52480CR, Ascii.f52481EM, Ascii.CAN, Ascii.DLE, 19, 17, Ascii.f52492US, Ascii.f52483FS, Ascii.f52489SI, -19, Ascii.f52481EM, Ascii.f52490SO, Ascii.f52489SI, Ascii.f52480CR, Ascii.f52488RS, 45, 32, Ascii.f52483FS, 47, 32, -2, 42, Ascii.f52492US, 32, Ascii.f52488RS, -11, -86, -72, -89, -81, -76, -121, -76, -86, -116, -85, -85, -86, -72, -66, -63, -57, -64, -74, -73, -60, -82, -76, -73, -67, -74, -84, -83, -70, -89, -76, -68, -83, -65, -67, -52, -91, -67, -68, -63, -71, -101, -54, -47, -56, -52, -57, -41, -43, -28, -61, -28, -47, -28, -43, -42, -31, -34, -28, -33, -44, -31, -41, -47, -95, -97, -97, -97, -10, -13, -9, -11, -10, 2, 9, -4, 3, -4, -8, 10, -4, -22, -4, 10, 10, 0, 6, 5, -60, -59, -78, -61, -59, -108, -64, -75, -74, -76, Ascii.f52492US, Ascii.DC4, Ascii.ETB, Ascii.f52482FF, Ascii.ESC, Ascii.DC4, Ascii.f52482FF, -54, -68, -73, -57, -69};
    }

    public abstract int A1B(MediaCodec mediaCodec, C7875DL c7875dl, Format format, Format format2);

    public abstract int A1C(InterfaceC7881DR interfaceC7881DR, InterfaceC7773Bh<FrameworkMediaCrypto> interfaceC7773Bh, Format format) throws C7884DU;

    public abstract void A1L(MediaCodec mediaCodec, MediaFormat mediaFormat) throws C76529h;

    public abstract void A1N(C9179Yw c9179Yw);

    public abstract void A1O(C7875DL c7875dl, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) throws C7884DU;

    public abstract void A1P(String str, long j3, long j4);

    public abstract boolean A1Q(long j3, long j4, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i3, int i4, long j5, boolean z2) throws C76529h;

    static {
        A0j();
        A0f = AbstractC8161IK.A0h(A0Z(59, 76, 29));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bh != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public AbstractC74856m(int i3, InterfaceC7881DR interfaceC7881DR, InterfaceC7773Bh<FrameworkMediaCrypto> interfaceC7773Bh, boolean z2) {
        super(i3);
        AbstractC8120Hf.A04(AbstractC8161IK.A02 >= 16);
        this.A0a = (InterfaceC7881DR) AbstractC8120Hf.A01(interfaceC7881DR);
        this.A0Z = interfaceC7773Bh;
        this.A0c = z2;
        this.A0X = new C9179Yw(0);
        this.A0Y = C9179Yw.A02();
        this.A0W = new C76649u();
        this.A0b = new ArrayList();
        this.A0V = new MediaCodec.BufferInfo();
        this.A01 = 0;
        this.A02 = 0;
    }

    private int A0W(String str) {
        if (AbstractC8161IK.A02 <= 25 && A0Z(255, 25, 12).equals(str) && (AbstractC8161IK.A06.startsWith(A0Z(IronSourceError.ERROR_BN_BANNER_CONTAINER_IS_NULL, 7, 16)) || AbstractC8161IK.A06.startsWith(A0Z(589, 7, 102)) || AbstractC8161IK.A06.startsWith(A0Z(596, 7, 99)) || AbstractC8161IK.A06.startsWith(A0Z(610, 7, 77)))) {
            return 2;
        }
        if (AbstractC8161IK.A02 < 24) {
            if (A0Z(330, 22, 117).equals(str) || A0Z(352, 29, 80).equals(str)) {
                if (!A0Z(689, 8, 20).equals(AbstractC8161IK.A03)) {
                    if (!A0Z(697, 12, 10).equals(AbstractC8161IK.A03)) {
                        if (A0Z(731, 7, 49).equals(AbstractC8161IK.A03)) {
                            return 1;
                        }
                        String str2 = AbstractC8161IK.A03;
                        String[] strArr = A0e;
                        if (strArr[6].length() != strArr[2].length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0e;
                        strArr2[3] = "43oznx1K6tCWccJtXh9NlXjZt23I2ujy";
                        strArr2[5] = "jAN4QtnmbEUtPK1QH8WvPT0xHUSBcaS7";
                        if (A0Z(774, 7, InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR).equals(str2)) {
                            return 1;
                        }
                        return 0;
                    }
                    return 1;
                }
                return 1;
            }
            return 0;
        }
        return 0;
    }

    private final long A0X() {
        return 0L;
    }

    public static MediaCodec.CryptoInfo A0Y(C9179Yw c9179Yw, int i3) {
        MediaCodec.CryptoInfo cryptoInfoA02 = c9179Yw.A02.A02();
        if (i3 == 0) {
            return cryptoInfoA02;
        }
        if (cryptoInfoA02.numBytesOfClearData == null) {
            int[] iArr = new int[1];
            String[] strArr = A0e;
            if (strArr[1].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0e;
            strArr2[3] = "onz7wliqp2XHHKkpQRZifpXAce3CX6Fj";
            strArr2[5] = "Cbb9E5A8AJ3RRtQIFMKO1cbLALBvOm0W";
            cryptoInfoA02.numBytesOfClearData = iArr;
        }
        int[] iArr2 = cryptoInfoA02.numBytesOfClearData;
        String[] strArr3 = A0e;
        if (strArr3[0].charAt(11) != strArr3[4].charAt(11)) {
            String[] strArr4 = A0e;
            strArr4[0] = "V8kNlZfFrOKYWg4XKudgCI5cCGlMDu3O";
            strArr4[4] = "pHzAarahmuxYCg6YLY7OHuu6gmd0r2pS";
            iArr2[0] = iArr2[0] + i3;
            return cryptoInfoA02;
        }
        String[] strArr5 = A0e;
        strArr5[3] = "bMCkxjPsyY31VLvavBARR2r8FlYARPlk";
        strArr5[5] = "GfpaQbDO32ffC6mv5qdHc7m8OEvdxJfK";
        iArr2[0] = iArr2[0] + i3;
        return cryptoInfoA02;
    }

    private ByteBuffer A0a(int i3) {
        if (AbstractC8161IK.A02 >= 21) {
            return this.A06.getInputBuffer(i3);
        }
        return this.A0S[i3];
    }

    private ByteBuffer A0b(int i3) {
        if (AbstractC8161IK.A02 >= 21) {
            return this.A06.getOutputBuffer(i3);
        }
        ByteBuffer byteBuffer = this.A0T[i3];
        String[] strArr = A0e;
        if (strArr[1].length() != strArr[7].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0e;
        strArr2[6] = "Q1Mn8yvPCAsyenBcYQo9bc0";
        strArr2[2] = "s1CLkHC4BsHt65fSKCGpIac";
        return byteBuffer;
    }

    private void A0c() {
        if (AbstractC8161IK.A02 < 21) {
            this.A0S = this.A06.getInputBuffers();
            this.A0T = this.A06.getOutputBuffers();
        }
    }

    private void A0d() throws C76529h {
        if (this.A02 == 2) {
            A1H();
            A1J();
        } else {
            this.A0N = true;
            A1I();
        }
    }

    private void A0e() {
        if (AbstractC8161IK.A02 < 21) {
            this.A0T = this.A06.getOutputBuffers();
        }
    }

    private void A0f() throws C76529h {
        MediaFormat outputFormat = this.A06.getOutputFormat();
        if (this.A00 != 0 && outputFormat.getInteger(A0Z(781, 5, 21)) == 32 && outputFormat.getInteger(A0Z(744, 6, 80)) == 32) {
            this.A0O = true;
            return;
        }
        boolean z2 = this.A0I;
        String[] strArr = A0e;
        if (strArr[0].charAt(11) != strArr[4].charAt(11)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0e;
        strArr2[3] = "V1ANh4pRI8qXsXATmIh4DpaxZ3qun5MS";
        strArr2[5] = "hhvMepvRH7Mwz24exxX4ZNsDPU6bsVl4";
        if (z2) {
            outputFormat.setInteger(A0Z(638, 13, 34), 1);
        }
        A1L(this.A06, outputFormat);
    }

    private void A0g() {
        if (AbstractC8161IK.A02 < 21) {
            this.A0S = null;
            this.A0T = null;
        }
    }

    private void A0h() {
        this.A03 = -1;
        this.A0X.A01 = null;
    }

    private void A0i() {
        this.A04 = -1;
        this.A0B = null;
    }

    private void A0k(C7877DN c7877dn) throws C76529h {
        throw C76529h.A01(c7877dn, A0z());
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0221  */
    /* JADX WARN: Code duplicated, block: B:103:0x0230  */
    /* JADX WARN: Code duplicated, block: B:106:0x023e A[Catch: CryptoException -> 0x0283, TryCatch #1 {CryptoException -> 0x0283, blocks: (B:104:0x0232, B:106:0x023e, B:107:0x0247, B:109:0x0253, B:111:0x0274, B:110:0x0263), top: B:118:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:109:0x0253 A[Catch: CryptoException -> 0x0283, TryCatch #1 {CryptoException -> 0x0283, blocks: (B:104:0x0232, B:106:0x023e, B:107:0x0247, B:109:0x0253, B:111:0x0274, B:110:0x0263), top: B:118:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0263 A[Catch: CryptoException -> 0x0283, TryCatch #1 {CryptoException -> 0x0283, blocks: (B:104:0x0232, B:106:0x023e, B:107:0x0247, B:109:0x0253, B:111:0x0274, B:110:0x0263), top: B:118:0x0232 }] */
    /* JADX WARN: Code duplicated, block: B:21:0x005b  */
    /* JADX WARN: Code duplicated, block: B:25:0x0062  */
    /* JADX WARN: Code duplicated, block: B:26:0x0074  */
    /* JADX WARN: Code duplicated, block: B:28:0x008a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0098  */
    /* JADX WARN: Code duplicated, block: B:32:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c0 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:38:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:43:0x00d0 A[LOOP:0: B:41:0x00c6->B:43:0x00d0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:46:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:53:0x010d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0115  */
    /* JADX WARN: Code duplicated, block: B:57:0x0119  */
    /* JADX WARN: Code duplicated, block: B:60:0x0136  */
    /* JADX WARN: Code duplicated, block: B:64:0x0148  */
    /* JADX WARN: Code duplicated, block: B:67:0x0157  */
    /* JADX WARN: Code duplicated, block: B:69:0x015b  */
    /* JADX WARN: Code duplicated, block: B:71:0x0175  */
    /* JADX WARN: Code duplicated, block: B:73:0x0183  */
    /* JADX WARN: Code duplicated, block: B:75:0x018c  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:89:0x01da  */
    /* JADX WARN: Code duplicated, block: B:91:0x01e8 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:92:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:94:0x01ff  */
    /* JADX WARN: Code duplicated, block: B:96:0x020d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:97:0x020f  */
    /* JADX WARN: Code duplicated, block: B:99:0x0220 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0142, code lost:
    
        if (r6 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0144, code lost:
    
        A0d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0147, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0154, code lost:
    
        if (r6 == false) goto L62;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0191, code lost:
    
        if (r13.A0G == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0194, code lost:
    
        r13.A0K = true;
        r13.A06.queueInputBuffer(r13.A03, 0, 0, 0, 4);
        A0h();
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01a5, code lost:
    
        return false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01a6, code lost:
    
        r1 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x01af, code lost:
    
        throw com.facebook.ads.redexgen.core.C76529h.A01(r1, A0z());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean A0l() throws C76529h {
        boolean z2;
        String[] strArr;
        int iPosition;
        int iA11;
        int result;
        boolean zA0A;
        boolean z3;
        String[] strArr2;
        boolean z4;
        String[] strArr3;
        long j3;
        boolean bufferEncrypted;
        boolean zA05;
        String[] strArr4;
        String[] strArr5;
        if (this.A06 == null || this.A02 == 2 || this.A0M) {
            return false;
        }
        if (this.A03 < 0) {
            MediaCodec mediaCodec = this.A06;
            String[] strArr6 = A0e;
            if (strArr6[1].length() == strArr6[7].length()) {
                String[] strArr7 = A0e;
                strArr7[3] = "tqhLMzq7Gk8kIFWvQYp4SVi1xGG4cQVy";
                strArr7[5] = "ggYw3mZ1weZn9cIb2Gfzrb9GN9hzw5oe";
                this.A03 = mediaCodec.dequeueInputBuffer(0L);
                if (this.A03 < 0) {
                    return false;
                }
                this.A0X.A01 = A0a(this.A03);
                this.A0X.A07();
                if (this.A02 == 1) {
                    if (!this.A0G) {
                        this.A0K = true;
                        this.A06.queueInputBuffer(this.A03, 0, 0, 0L, 4);
                        A0h();
                    }
                    this.A02 = 2;
                    return false;
                }
                z2 = this.A0C;
                strArr = A0e;
                if (strArr[3].charAt(27) != strArr[5].charAt(27)) {
                    String[] strArr8 = A0e;
                    strArr8[0] = "blFNRAsfOtIYU5LjDQdz6ZyO7UcUl7zH";
                    strArr8[4] = "BgWl55dyGPcYdCpEELUA80dyaOop4pPh";
                    if (z2) {
                        this.A0C = false;
                        this.A0X.A01.put(A0f);
                        this.A06.queueInputBuffer(this.A03, 0, A0f.length, 0L, 0);
                        A0h();
                        this.A0J = true;
                        return true;
                    }
                    iPosition = 0;
                    if (this.A0R) {
                        iA11 = -4;
                    } else {
                        if (this.A01 == 1) {
                            for (result = 0; result < this.A07.A0P.size(); result++) {
                                this.A0X.A01.put(this.A07.A0P.get(result));
                            }
                            this.A01 = 2;
                        }
                        iPosition = this.A0X.A01.position();
                        iA11 = A11(this.A0W, this.A0X, false);
                    }
                    if (iA11 == -3) {
                        return false;
                    }
                    if (iA11 == -5) {
                        if (this.A01 == 2) {
                            this.A0X.A07();
                            this.A01 = 1;
                        }
                        A1M(this.A0W.A00);
                        return true;
                    }
                    if (this.A0X.A04()) {
                        if (this.A01 == 2) {
                            this.A0X.A07();
                            this.A01 = 1;
                        }
                        this.A0M = true;
                        boolean z5 = this.A0J;
                        strArr5 = A0e;
                        if (strArr5[6].length() != strArr5[2].length()) {
                            String[] strArr9 = A0e;
                            strArr9[3] = "C1ZAohqWm8cIO5WPihLYWGGRleuYz6Cd";
                            strArr9[5] = "RjXK9f2Zla7A3gu5iKY2tAMeR9xrDr0d";
                        } else {
                            String[] strArr10 = A0e;
                            strArr10[6] = "uRTXylqosmkEoqXspM2R7A2";
                            strArr10[2] = "lrp8dscfZo5nm7o9TX0HPun";
                        }
                    } else {
                        if (this.A0Q) {
                            zA05 = this.A0X.A05();
                            strArr4 = A0e;
                            if (strArr4[3].charAt(27) != strArr4[5].charAt(27)) {
                                String[] strArr11 = A0e;
                                strArr11[3] = "FnSeCRjgzCsuIYxjvRheoIljQsjeiySf";
                                strArr11[5] = "AnHjIvJP4o6vl1O98aVAE3jABRwNDRpA";
                                if (!zA05) {
                                    this.A0X.A07();
                                    if (this.A01 == 2) {
                                        this.A01 = 1;
                                    }
                                    return true;
                                }
                            }
                        }
                        this.A0Q = false;
                        zA0A = this.A0X.A0A();
                        boolean bufferEncrypted2 = A0v(zA0A);
                        this.A0R = bufferEncrypted2;
                        z3 = this.A0R;
                        strArr2 = A0e;
                        if (strArr2[0].charAt(11) != strArr2[4].charAt(11)) {
                            throw new RuntimeException();
                        }
                        String[] strArr12 = A0e;
                        strArr12[0] = "wTV9pqb3h0MYlEKbKpom8CyZJZKquGvc";
                        strArr12[4] = "PbxrTb4JoKTYKdR9QCAlM70M7M9Mdqas";
                        if (z3) {
                            return false;
                        }
                        z4 = this.A0D;
                        strArr3 = A0e;
                        if (strArr3[0].charAt(11) != strArr3[4].charAt(11)) {
                            String[] strArr13 = A0e;
                            strArr13[6] = "PTDz9WccjROCxER5t1ySeXx";
                            strArr13[2] = "ZzjmMuESXdr8ldCnWqS9k1D";
                            if (z4) {
                                if (!zA0A) {
                                    AbstractC8141I0.A0A(this.A0X.A01);
                                    if (this.A0X.A01.position() == 0) {
                                        return true;
                                    }
                                    this.A0D = false;
                                }
                            }
                        } else {
                            String[] strArr14 = A0e;
                            strArr14[1] = "R0IYoDBNu";
                            strArr14[7] = "CxxeNPWZ6";
                            if (z4) {
                                if (!zA0A) {
                                    AbstractC8141I0.A0A(this.A0X.A01);
                                    if (this.A0X.A01.position() == 0) {
                                        return true;
                                    }
                                    this.A0D = false;
                                }
                            }
                        }
                        try {
                            j3 = this.A0X.A00;
                            bufferEncrypted = this.A0X.A03();
                            if (bufferEncrypted) {
                                this.A0b.add(Long.valueOf(j3));
                            }
                            this.A0X.A08();
                            A1N(this.A0X);
                            if (zA0A) {
                                this.A06.queueInputBuffer(this.A03, 0, this.A0X.A01.limit(), j3, 0);
                            } else {
                                this.A06.queueSecureInputBuffer(this.A03, 0, A0Y(this.A0X, iPosition), j3, 0);
                            }
                            A0h();
                            this.A0J = true;
                            this.A01 = 0;
                            this.A0U.A04++;
                            return true;
                        } catch (MediaCodec.CryptoException e3) {
                            throw C76529h.A01(e3, A0z());
                        }
                    }
                }
            }
        } else {
            if (this.A02 == 1) {
                if (!this.A0G) {
                    this.A0K = true;
                    this.A06.queueInputBuffer(this.A03, 0, 0, 0L, 4);
                    A0h();
                }
                this.A02 = 2;
                return false;
            }
            z2 = this.A0C;
            strArr = A0e;
            if (strArr[3].charAt(27) != strArr[5].charAt(27)) {
                String[] strArr15 = A0e;
                strArr15[0] = "blFNRAsfOtIYU5LjDQdz6ZyO7UcUl7zH";
                strArr15[4] = "BgWl55dyGPcYdCpEELUA80dyaOop4pPh";
                if (z2) {
                    this.A0C = false;
                    this.A0X.A01.put(A0f);
                    this.A06.queueInputBuffer(this.A03, 0, A0f.length, 0L, 0);
                    A0h();
                    this.A0J = true;
                    return true;
                }
                iPosition = 0;
                if (this.A0R) {
                    iA11 = -4;
                } else {
                    if (this.A01 == 1) {
                        while (result < this.A07.A0P.size()) {
                            this.A0X.A01.put(this.A07.A0P.get(result));
                        }
                        this.A01 = 2;
                    }
                    iPosition = this.A0X.A01.position();
                    iA11 = A11(this.A0W, this.A0X, false);
                }
                if (iA11 == -3) {
                    return false;
                }
                if (iA11 == -5) {
                    if (this.A01 == 2) {
                        this.A0X.A07();
                        this.A01 = 1;
                    }
                    A1M(this.A0W.A00);
                    return true;
                }
                if (this.A0X.A04()) {
                    if (this.A01 == 2) {
                        this.A0X.A07();
                        this.A01 = 1;
                    }
                    this.A0M = true;
                    boolean z6 = this.A0J;
                    strArr5 = A0e;
                    if (strArr5[6].length() != strArr5[2].length()) {
                        String[] strArr16 = A0e;
                        strArr16[3] = "C1ZAohqWm8cIO5WPihLYWGGRleuYz6Cd";
                        strArr16[5] = "RjXK9f2Zla7A3gu5iKY2tAMeR9xrDr0d";
                    } else {
                        String[] strArr17 = A0e;
                        strArr17[6] = "uRTXylqosmkEoqXspM2R7A2";
                        strArr17[2] = "lrp8dscfZo5nm7o9TX0HPun";
                    }
                } else {
                    if (this.A0Q) {
                        zA05 = this.A0X.A05();
                        strArr4 = A0e;
                        if (strArr4[3].charAt(27) != strArr4[5].charAt(27)) {
                            String[] strArr18 = A0e;
                            strArr18[3] = "FnSeCRjgzCsuIYxjvRheoIljQsjeiySf";
                            strArr18[5] = "AnHjIvJP4o6vl1O98aVAE3jABRwNDRpA";
                            if (!zA05) {
                                this.A0X.A07();
                                if (this.A01 == 2) {
                                    this.A01 = 1;
                                }
                                return true;
                            }
                        }
                    }
                    this.A0Q = false;
                    zA0A = this.A0X.A0A();
                    boolean bufferEncrypted3 = A0v(zA0A);
                    this.A0R = bufferEncrypted3;
                    z3 = this.A0R;
                    strArr2 = A0e;
                    if (strArr2[0].charAt(11) != strArr2[4].charAt(11)) {
                        throw new RuntimeException();
                    }
                    String[] strArr19 = A0e;
                    strArr19[0] = "wTV9pqb3h0MYlEKbKpom8CyZJZKquGvc";
                    strArr19[4] = "PbxrTb4JoKTYKdR9QCAlM70M7M9Mdqas";
                    if (z3) {
                        return false;
                    }
                    z4 = this.A0D;
                    strArr3 = A0e;
                    if (strArr3[0].charAt(11) != strArr3[4].charAt(11)) {
                        String[] strArr110 = A0e;
                        strArr110[6] = "PTDz9WccjROCxER5t1ySeXx";
                        strArr110[2] = "ZzjmMuESXdr8ldCnWqS9k1D";
                        if (z4) {
                            if (!zA0A) {
                                AbstractC8141I0.A0A(this.A0X.A01);
                                if (this.A0X.A01.position() == 0) {
                                    return true;
                                }
                                this.A0D = false;
                            }
                        }
                    } else {
                        String[] strArr111 = A0e;
                        strArr111[1] = "R0IYoDBNu";
                        strArr111[7] = "CxxeNPWZ6";
                        if (z4) {
                            if (!zA0A) {
                                AbstractC8141I0.A0A(this.A0X.A01);
                                if (this.A0X.A01.position() == 0) {
                                    return true;
                                }
                                this.A0D = false;
                            }
                        }
                    }
                    j3 = this.A0X.A00;
                    bufferEncrypted = this.A0X.A03();
                    if (bufferEncrypted) {
                        this.A0b.add(Long.valueOf(j3));
                    }
                    this.A0X.A08();
                    A1N(this.A0X);
                    if (zA0A) {
                        this.A06.queueInputBuffer(this.A03, 0, this.A0X.A01.limit(), j3, 0);
                    } else {
                        this.A06.queueSecureInputBuffer(this.A03, 0, A0Y(this.A0X, iPosition), j3, 0);
                    }
                    A0h();
                    this.A0J = true;
                    this.A01 = 0;
                    this.A0U.A04++;
                    return true;
                }
            }
        }
        throw new RuntimeException();
    }

    private boolean A0m() {
        return this.A04 >= 0;
    }

    private boolean A0n(long j3) {
        int size = this.A0b.size();
        for (int i3 = 0; i3 < size; i3++) {
            if (this.A0b.get(i3).longValue() == j3) {
                this.A0b.remove(i3);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:68:0x015d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0177  */
    private boolean A0o(long j3, long j4) throws C76529h {
        boolean processedOutputBuffer;
        boolean processedOutputBuffer2;
        int iDequeueOutputBuffer;
        if (!A0m()) {
            if (this.A0F && this.A0K) {
                try {
                    iDequeueOutputBuffer = this.A06.dequeueOutputBuffer(this.A0V, A0X());
                } catch (IllegalStateException unused) {
                    A0d();
                    String[] strArr = A0e;
                    if (strArr[6].length() != strArr[2].length()) {
                        throw new RuntimeException();
                    }
                    String[] strArr2 = A0e;
                    strArr2[0] = "C47NeXUtfeeYUWYXixZLIJFJDRvYW48T";
                    strArr2[4] = "LdGtXXDgZcSYCfjGeBe8u5ZV2ts8VuEV";
                    if (this.A0N) {
                        A1H();
                    }
                    return false;
                }
            } else {
                iDequeueOutputBuffer = this.A06.dequeueOutputBuffer(this.A0V, A0X());
            }
            if (iDequeueOutputBuffer < 0) {
                String[] strArr3 = A0e;
                String str = strArr3[1];
                String str2 = strArr3[7];
                int length = str.length();
                int outputIndex = str2.length();
                if (length != outputIndex) {
                    throw new RuntimeException();
                }
                String[] strArr4 = A0e;
                strArr4[3] = "VcSTnmxgSgrW5IXoHE7n6IMkNmiiiJxM";
                strArr4[5] = "mtHXmDzWH9F9ftXOegB4WmerXjQVZKcR";
                if (iDequeueOutputBuffer == -2) {
                    A0f();
                    return true;
                }
                if (iDequeueOutputBuffer == -3) {
                    A0e();
                    return true;
                }
                if (this.A0G && (this.A0M || this.A02 == 2)) {
                    A0d();
                }
                return false;
            }
            if (this.A0O) {
                this.A0O = false;
                this.A06.releaseOutputBuffer(iDequeueOutputBuffer, false);
                return true;
            }
            int outputIndex2 = this.A0V.size;
            if (outputIndex2 == 0) {
                int outputIndex3 = this.A0V.flags;
                if ((outputIndex3 & 4) != 0) {
                    A0d();
                    return false;
                }
            }
            this.A04 = iDequeueOutputBuffer;
            this.A0B = A0b(iDequeueOutputBuffer);
            if (this.A0B != null) {
                ByteBuffer byteBuffer = this.A0B;
                int outputIndex4 = this.A0V.offset;
                byteBuffer.position(outputIndex4);
                ByteBuffer byteBuffer2 = this.A0B;
                int i3 = this.A0V.offset;
                int outputIndex5 = this.A0V.size;
                byteBuffer2.limit(i3 + outputIndex5);
            }
            this.A0P = A0n(this.A0V.presentationTimeUs);
        }
        if (this.A0F && this.A0K) {
            try {
                processedOutputBuffer = A1Q(j3, j4, this.A06, this.A0B, this.A04, this.A0V.flags, this.A0V.presentationTimeUs, this.A0P);
            } catch (IllegalStateException unused2) {
                A0d();
                if (this.A0N) {
                    A1H();
                }
                return false;
            }
        } else {
            processedOutputBuffer = A1Q(j3, j4, this.A06, this.A0B, this.A04, this.A0V.flags, this.A0V.presentationTimeUs, this.A0P);
        }
        if (processedOutputBuffer) {
            A1K(this.A0V.presentationTimeUs);
            MediaCodec.BufferInfo bufferInfo = this.A0V;
            String[] strArr5 = A0e;
            if (strArr5[1].length() == strArr5[7].length()) {
                String[] strArr6 = A0e;
                strArr6[0] = "ufUlc5ue4I6YskufwI4llIUBwuiRH74w";
                strArr6[4] = "howAl2gcIocYdaAItHqwPW4O8gQJhjfW";
                if ((bufferInfo.flags & 4) != 0) {
                    processedOutputBuffer2 = true;
                } else {
                    processedOutputBuffer2 = false;
                }
            } else if ((bufferInfo.flags & 4) != 0) {
                processedOutputBuffer2 = true;
            } else {
                processedOutputBuffer2 = false;
            }
            A0i();
            if (!processedOutputBuffer2) {
                return true;
            }
            A0d();
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0048  */
    /* JADX WARN: Code duplicated, block: B:12:0x0059  */
    /* JADX WARN: Code duplicated, block: B:14:0x006a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0080  */
    /* JADX WARN: Code duplicated, block: B:20:0x0090 A[DONT_INVERT] */
    public static boolean A0p(C7875DL c7875dl) {
        String str;
        String name;
        String strA0Z;
        String name2;
        boolean z2;
        String[] strArr;
        String str2 = c7875dl.A02;
        if (AbstractC8161IK.A02 <= 17) {
            String name3 = A0Z(565, 24, 59);
            if (!name3.equals(str2)) {
                String strA0Z2 = A0Z(418, 31, 118);
                String[] strArr2 = A0e;
                if (strArr2[3].charAt(27) == strArr2[5].charAt(27)) {
                    throw new RuntimeException();
                }
                String[] strArr3 = A0e;
                strArr3[1] = "T6E03jzw5";
                strArr3[7] = "yprIxAfnT";
                if (!strA0Z2.equals(str2)) {
                    str = AbstractC8161IK.A05;
                    name = A0Z(139, 6, 106);
                    if (name.equals(str)) {
                        strA0Z = A0Z(TsExtractor.TS_STREAM_TYPE_E_AC3, 4, 85);
                        name2 = AbstractC8161IK.A06;
                        if (strA0Z.equals(name2)) {
                            z2 = c7875dl.A05;
                            strArr = A0e;
                            if (strArr[3].charAt(27) != strArr[5].charAt(27)) {
                                String[] strArr4 = A0e;
                                strArr4[3] = "BJGPxEdVUzMLNtirl91eFhgnBGweQDs4";
                                strArr4[5] = "zlX9yGsKra4NhbpSqGzMUztPzbxTVPIW";
                                if (z2) {
                                }
                            } else if (z2) {
                            }
                        }
                    }
                    return false;
                }
            }
        } else {
            str = AbstractC8161IK.A05;
            name = A0Z(139, 6, 106);
            if (name.equals(str)) {
                strA0Z = A0Z(TsExtractor.TS_STREAM_TYPE_E_AC3, 4, 85);
                name2 = AbstractC8161IK.A06;
                if (strA0Z.equals(name2)) {
                    z2 = c7875dl.A05;
                    strArr = A0e;
                    if (strArr[3].charAt(27) != strArr[5].charAt(27)) {
                        String[] strArr5 = A0e;
                        strArr5[3] = "BJGPxEdVUzMLNtirl91eFhgnBGweQDs4";
                        strArr5[5] = "zlX9yGsKra4NhbpSqGzMUztPzbxTVPIW";
                        if (z2) {
                        }
                    } else if (z2) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    public static boolean A0q(String str) {
        if (AbstractC8161IK.A02 > 23 || !A0Z(540, 25, 71).equals(str)) {
            int i3 = AbstractC8161IK.A02;
            String[] strArr = A0e;
            if (strArr[3].charAt(27) == strArr[5].charAt(27)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0e;
            strArr2[6] = "9RImieNhPQC6RsB3uCQpNzq";
            strArr2[2] = "LbY4QmV7JG8OGYeLFRPqX8R";
            if (i3 <= 19) {
                if (!A0Z(738, 6, 49).equals(AbstractC8161IK.A03) || (!A0Z(449, 31, 43).equals(str) && !A0Z(480, 38, 98).equals(str))) {
                }
            }
            return false;
        }
        return true;
    }

    public static boolean A0r(String str) {
        return AbstractC8161IK.A02 == 21 && A0Z(518, 22, 55).equals(str);
    }

    public static boolean A0s(String str) {
        return AbstractC8161IK.A02 < 18 || (AbstractC8161IK.A02 == 18 && (A0Z(381, 15, 87).equals(str) || A0Z(396, 22, 49).equals(str))) || (AbstractC8161IK.A02 == 19 && AbstractC8161IK.A06.startsWith(A0Z(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION, 7, 58)) && (A0Z(237, 18, 65).equals(str) || A0Z(255, 25, 12).equals(str)));
    }

    public static boolean A0t(String str, Format format) {
        if (AbstractC8161IK.A02 < 21 && format.A0P.isEmpty()) {
            boolean zEquals = A0Z(305, 25, 73).equals(str);
            String[] strArr = A0e;
            if (strArr[3].charAt(27) == strArr[5].charAt(27)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0e;
            strArr2[6] = "MfUpXDWwlgjpIzkQpGQ69jh";
            strArr2[2] = "6M28L7pIoNUbygZ8mQEy8q1";
            if (zEquals) {
                return true;
            }
        }
        return false;
    }

    public static boolean A0u(String str, Format format) {
        return AbstractC8161IK.A02 <= 18 && format.A05 == 1 && A0Z(280, 25, 127).equals(str);
    }

    private boolean A0v(boolean z2) throws C76529h {
        if (0 == 0 || (!z2 && this.A0c)) {
            return false;
        }
        throw new NullPointerException(A0Z(723, 8, 50));
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee
    public void A13() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee
    public void A14() {
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee
    public void A15() {
        this.A07 = null;
        try {
            A1H();
            if (0 != 0) {
                try {
                    throw new NullPointerException(A0Z(750, 14, 89));
                } catch (Throwable th) {
                    if (0 != 0 && 0 != 0) {
                        try {
                            throw new NullPointerException(A0Z(750, 14, 89));
                        } catch (Throwable th2) {
                            this.A08 = null;
                            this.A09 = null;
                            throw th2;
                        }
                    }
                    this.A08 = null;
                    this.A09 = null;
                    throw th;
                }
            }
            if (0 != 0 && 0 != 0) {
                try {
                    throw new NullPointerException(A0Z(750, 14, 89));
                } catch (Throwable th3) {
                    this.A08 = null;
                    this.A09 = null;
                    throw th3;
                }
            }
            this.A08 = null;
            String[] strArr = A0e;
            if (strArr[1].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0e;
            strArr2[6] = "grBGXm61Y9KpFOsllqLilTu";
            strArr2[2] = "sgN5ocMNWUzsZlDnPC4yFnx";
            this.A09 = null;
        } catch (Throwable th4) {
            if (0 != 0) {
                try {
                    throw new NullPointerException(A0Z(750, 14, 89));
                } catch (Throwable th5) {
                    if (0 != 0 && 0 != 0) {
                        try {
                            throw new NullPointerException(A0Z(750, 14, 89));
                        } catch (Throwable th6) {
                            this.A08 = null;
                            this.A09 = null;
                            throw th6;
                        }
                    }
                    this.A08 = null;
                    this.A09 = null;
                    throw th5;
                }
            }
            if (0 != 0 && 0 != 0) {
                try {
                    throw new NullPointerException(A0Z(750, 14, 89));
                } catch (Throwable th7) {
                    this.A08 = null;
                    this.A09 = null;
                    throw th7;
                }
            }
            this.A08 = null;
            this.A09 = null;
            throw th4;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee
    public void A16(long j3, boolean z2) throws C76529h {
        this.A0M = false;
        this.A0N = false;
        if (this.A06 != null) {
            A1G();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee
    public void A17(boolean z2) throws C76529h {
        this.A0U = new C7749BH();
    }

    public final MediaCodec A1D() {
        return this.A06;
    }

    public final C7875DL A1E() {
        return this.A0A;
    }

    public C7875DL A1F(InterfaceC7881DR interfaceC7881DR, Format format, boolean z2) throws C7884DU {
        return interfaceC7881DR.A7A(format.A0O, z2);
    }

    public void A1G() throws C76529h {
        this.A05 = C16907C.TIME_UNSET;
        A0h();
        A0i();
        this.A0Q = true;
        this.A0R = false;
        this.A0P = false;
        this.A0b.clear();
        this.A0C = false;
        this.A0O = false;
        if (this.A0H) {
            A1H();
            A1J();
        } else {
            boolean z2 = this.A0E;
            String[] strArr = A0e;
            if (strArr[1].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0e;
            strArr2[3] = "AcAf7FDebpG1tI2m1dN3Mb3j6Ch0chZ8";
            strArr2[5] = "r6t4NoBnkCgbgPTEJXdySK25KRKv5vPZ";
            if ((z2 && this.A0K) || this.A02 != 0) {
                A1H();
                A1J();
            } else {
                this.A06.flush();
                this.A0J = false;
            }
        }
        if (this.A0L && this.A07 != null) {
            this.A01 = 1;
        }
    }

    public void A1H() {
        this.A05 = C16907C.TIME_UNSET;
        A0h();
        A0i();
        this.A0R = false;
        this.A0P = false;
        this.A0b.clear();
        A0g();
        this.A0A = null;
        this.A0L = false;
        this.A0J = false;
        this.A0D = false;
        this.A0H = false;
        this.A00 = 0;
        this.A0G = false;
        this.A0E = false;
        this.A0I = false;
        this.A0C = false;
        this.A0O = false;
        this.A0K = false;
        this.A01 = 0;
        this.A02 = 0;
        if (this.A06 != null) {
            this.A0U.A01++;
            try {
                this.A06.stop();
                try {
                    this.A06.release();
                    this.A06 = null;
                    if (0 != 0) {
                        String[] strArr = A0e;
                        if (strArr[6].length() != strArr[2].length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0e;
                        strArr2[0] = "0w4YqF15pbfYhi8hBAmOHeRcKTIYDC15";
                        strArr2[4] = "pbmkRjY64OMYpYUCMjYZppA8YisD1A9o";
                        if (0 != 0) {
                            try {
                                throw new NullPointerException(A0Z(750, 14, 89));
                            } catch (Throwable th) {
                                this.A08 = null;
                                throw th;
                            }
                        }
                    }
                } catch (Throwable th2) {
                    this.A06 = null;
                    if (0 != 0 && 0 != 0) {
                        try {
                            throw new NullPointerException(A0Z(750, 14, 89));
                        } catch (Throwable th3) {
                            this.A08 = null;
                            throw th3;
                        }
                    }
                    throw th2;
                }
            } catch (Throwable th4) {
                try {
                    this.A06.release();
                    this.A06 = null;
                    if (0 != 0 && 0 != 0) {
                        try {
                            throw new NullPointerException(A0Z(750, 14, 89));
                        } catch (Throwable th5) {
                            this.A08 = null;
                            throw th5;
                        }
                    }
                    throw th4;
                } catch (Throwable th6) {
                    this.A06 = null;
                    if (0 != 0 && 0 != 0) {
                        try {
                            throw new NullPointerException(A0Z(750, 14, 89));
                        } catch (Throwable th7) {
                            this.A08 = null;
                            throw th7;
                        }
                    }
                    throw th6;
                }
            }
        }
    }

    public void A1I() throws C76529h {
    }

    /* JADX WARN: Code duplicated, block: B:27:0x009e A[Catch: DU -> 0x0116, TRY_LEAVE, TryCatch #1 {DU -> 0x0116, blocks: (B:22:0x007f, B:25:0x008f, B:27:0x009e), top: B:58:0x007f }] */
    /* JADX WARN: Code duplicated, block: B:30:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:58:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final void A1J() throws C76529h {
        long jElapsedRealtime;
        if (this.A06 == null) {
            Format format = this.A07;
            String[] strArr = A0e;
            if (strArr[0].charAt(11) == strArr[4].charAt(11)) {
                String[] strArr2 = A0e;
                strArr2[3] = "bUGgWBSznQkBKSqt9qRvphJYsOp2SSuW";
                strArr2[5] = "pE9OhEIelFRk0p3jLA8Fl3FHDqSHIuWZ";
                if (format == null) {
                    return;
                }
                this.A08 = null;
                String str = this.A07.A0O;
                if (0 != 0) {
                    throw new NullPointerException(A0Z(709, 14, 26));
                }
                C7875DL c7875dl = this.A0A;
                String[] strArr3 = A0e;
                if (strArr3[0].charAt(11) != strArr3[4].charAt(11)) {
                    String[] strArr4 = A0e;
                    strArr4[1] = "iDJoTEcXh";
                    strArr4[7] = "7yzsCOtv6";
                    if (c7875dl == null) {
                        try {
                            this.A0A = A1F(this.A0a, this.A07, false);
                            if (this.A0A == null && 0 != 0) {
                                this.A0A = A1F(this.A0a, this.A07, false);
                                if (this.A0A != null) {
                                    String strA0Z = A0Z(219, 18, 51);
                                    StringBuilder sb = new StringBuilder();
                                    String mimeType = A0Z(145, 40, 56);
                                    StringBuilder sbAppend = sb.append(mimeType).append(str);
                                    String mimeType2 = A0Z(0, 58, 90);
                                    StringBuilder sbAppend2 = sbAppend.append(mimeType2);
                                    String mimeType3 = this.A0A.A02;
                                    StringBuilder sbAppend3 = sbAppend2.append(mimeType3);
                                    String mimeType4 = A0Z(58, 1, 58);
                                    Log.w(strA0Z, sbAppend3.append(mimeType4).toString());
                                }
                            }
                            if (this.A0A == null) {
                                A0k(new C7877DN(this.A07, (Throwable) null, false, -49999));
                                throw null;
                            }
                        } catch (C7884DU e3) {
                            A0k(new C7877DN(this.A07, (Throwable) e3, false, -49998));
                            throw null;
                        }
                    }
                } else {
                    String[] strArr5 = A0e;
                    strArr5[3] = "8yfSRRU54X3X1T5EMVUqSUKIlkqUBArx";
                    strArr5[5] = "VNDhHeg50CeXxatj1m86TNnuwUj9BuQb";
                    if (c7875dl == null) {
                        this.A0A = A1F(this.A0a, this.A07, false);
                        if (this.A0A == null) {
                            this.A0A = A1F(this.A0a, this.A07, false);
                            if (this.A0A != null) {
                                String strA0Z2 = A0Z(219, 18, 51);
                                StringBuilder sb2 = new StringBuilder();
                                String mimeType5 = A0Z(145, 40, 56);
                                StringBuilder sbAppend4 = sb2.append(mimeType5).append(str);
                                String mimeType6 = A0Z(0, 58, 90);
                                StringBuilder sbAppend5 = sbAppend4.append(mimeType6);
                                String mimeType7 = this.A0A.A02;
                                StringBuilder sbAppend6 = sbAppend5.append(mimeType7);
                                String mimeType8 = A0Z(58, 1, 58);
                                Log.w(strA0Z2, sbAppend6.append(mimeType8).toString());
                            }
                        }
                        if (this.A0A == null) {
                            A0k(new C7877DN(this.A07, (Throwable) null, false, -49999));
                            throw null;
                        }
                    }
                }
                boolean zA1R = A1R(this.A0A);
                String[] strArr6 = A0e;
                String str2 = strArr6[6];
                String mimeType9 = strArr6[2];
                if (str2.length() == mimeType9.length()) {
                    String[] strArr7 = A0e;
                    strArr7[1] = "T0kOg2K1f";
                    strArr7[7] = "P8Drvnvfp";
                    if (!zA1R) {
                        return;
                    }
                    String str3 = this.A0A.A02;
                    this.A00 = A0W(str3);
                    this.A0D = A0t(str3, this.A07);
                    this.A0H = A0s(str3);
                    this.A0G = A0p(this.A0A);
                    this.A0E = A0q(str3);
                    this.A0F = A0r(str3);
                    this.A0I = A0u(str3, this.A07);
                    try {
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                        StringBuilder sb3 = new StringBuilder();
                        String mimeType10 = A0Z(665, 12, 125);
                        AbstractC8158IH.A02(sb3.append(mimeType10).append(str3).toString());
                        this.A06 = MediaCodec.createByCodecName(str3);
                        AbstractC8158IH.A00();
                        String mimeType11 = A0Z(651, 14, 108);
                        AbstractC8158IH.A02(mimeType11);
                        A1O(this.A0A, this.A06, this.A07, null);
                        AbstractC8158IH.A00();
                        String mimeType12 = A0Z(764, 10, 19);
                        AbstractC8158IH.A02(mimeType12);
                        this.A06.start();
                        AbstractC8158IH.A00();
                        long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                        A1P(str3, jElapsedRealtime3, jElapsedRealtime3 - jElapsedRealtime2);
                        A0c();
                        if (A8P() == 2) {
                            jElapsedRealtime = SystemClock.elapsedRealtime() + 1000;
                        } else {
                            jElapsedRealtime = C16907C.TIME_UNSET;
                        }
                        this.A05 = jElapsedRealtime;
                        A0h();
                        A0i();
                        String[] strArr8 = A0e;
                        String str4 = strArr8[6];
                        String mimeType13 = strArr8[2];
                        if (str4.length() != mimeType13.length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr9 = A0e;
                        strArr9[6] = "lPLsFaGBdunuftytlmVmE5U";
                        strArr9[2] = "1oPCWqlNg5GTRHTUlg1n75L";
                        this.A0Q = true;
                        this.A0U.A00++;
                        return;
                    } catch (Exception e4) {
                        A0k(new C7877DN(this.A07, (Throwable) e4, false, str3));
                        throw null;
                    }
                }
            }
            throw new RuntimeException();
        }
    }

    public void A1K(long j3) {
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    public void A1M(Format format) throws C76529h {
        DrmInitData drmInitData;
        boolean z2;
        Format format2 = this.A07;
        this.A07 = format;
        Format oldFormat = this.A07;
        DrmInitData drmInitData2 = oldFormat.A0H;
        if (format2 == null) {
            drmInitData = null;
        } else {
            drmInitData = format2.A0H;
        }
        if (!AbstractC8161IK.A0g(drmInitData2, drmInitData)) {
            Format oldFormat2 = this.A07;
            if (oldFormat2.A0H != null) {
                if (0 != 0) {
                    Looper.myLooper();
                    throw new NullPointerException(A0Z(LevelPlayAdError.ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED, 14, 32));
                }
                throw C76529h.A01(new IllegalStateException(A0Z(185, 34, 105)), A0z());
            }
            this.A09 = null;
        }
        boolean z3 = false;
        if (0 == 0) {
            MediaCodec mediaCodec = this.A06;
            String[] strArr = A0e;
            if (strArr[0].charAt(11) == strArr[4].charAt(11)) {
                String[] strArr2 = A0e;
                strArr2[1] = "PyaEaLonZ";
                strArr2[7] = "QvQAspLXO";
                if (mediaCodec != null) {
                    MediaCodec mediaCodec2 = this.A06;
                    C7875DL c7875dl = this.A0A;
                    Format oldFormat3 = this.A07;
                    switch (A1B(mediaCodec2, c7875dl, format2, oldFormat3)) {
                        case 0:
                            break;
                        case 1:
                            z3 = true;
                            break;
                        case 2:
                        default:
                            throw new IllegalStateException();
                        case 3:
                            z3 = true;
                            this.A0L = true;
                            this.A01 = 1;
                            if (this.A00 != 2) {
                                if (this.A00 == 1) {
                                    Format oldFormat4 = this.A07;
                                    if (oldFormat4.A0F == format2.A0F) {
                                        Format oldFormat5 = this.A07;
                                        z2 = oldFormat5.A08 == format2.A08;
                                    }
                                }
                            }
                            this.A0C = z2;
                            break;
                    }
                }
            } else {
                throw new RuntimeException();
            }
        }
        if (!z3) {
            if (this.A0J) {
                this.A02 = 1;
            } else {
                A1H();
                A1J();
            }
        }
    }

    public boolean A1R(C7875DL c7875dl) {
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public boolean A9Q() {
        return this.A0N;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public boolean A9b() {
        return (this.A07 == null || this.A0R || (!A19() && !A0m() && (this.A05 == C16907C.TIME_UNSET || SystemClock.elapsedRealtime() >= this.A05))) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0062, code lost:
    
        if (r0 == (-5)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0064, code lost:
    
        A1M(r6.A0W.A00);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x008e, code lost:
    
        if (r0 == (-5)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d5, code lost:
    
        if (r0 != (-4)) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d7, code lost:
    
        com.facebook.ads.redexgen.core.AbstractC8120Hf.A04(r6.A0Y.A04());
        r6.A0M = true;
        A0d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00e5, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e6, code lost:
    
        return;
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC9193ZA
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void AFe(long j3, long j4) throws C76529h {
        int result;
        if (this.A0N) {
            A1I();
            return;
        }
        Format format = this.A07;
        String[] strArr = A0e;
        if (strArr[0].charAt(11) != strArr[4].charAt(11)) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0e;
        strArr2[0] = "UGwTrAi0nsGY68u9HqfK8PAJCkvHRv1E";
        strArr2[4] = "F0xlQ2xYxM0Y9K9HN1S0lEKiOWAC93ey";
        if (format == null) {
            this.A0Y.A07();
            String[] strArr3 = A0e;
            if (strArr3[3].charAt(27) != strArr3[5].charAt(27)) {
                String[] strArr4 = A0e;
                strArr4[1] = "aZhvvzNyr";
                strArr4[7] = "X3dNF4Olv";
                result = A11(this.A0W, this.A0Y, true);
            } else {
                result = A11(this.A0W, this.A0Y, true);
            }
        }
        A1J();
        if (this.A06 != null) {
            AbstractC8158IH.A02(A0Z(677, 12, 8));
            while (A0o(j3, j4)) {
            }
            while (A0l()) {
            }
            AbstractC8158IH.A00();
        } else {
            this.A0U.A07 += A10(j3);
            this.A0Y.A07();
            int result2 = A11(this.A0W, this.A0Y, false);
            if (result2 == -5) {
                A1M(this.A0W.A00);
            } else if (result2 == -4) {
                AbstractC8120Hf.A04(this.A0Y.A04());
                this.A0M = true;
                A0d();
            }
        }
        this.A0U.A00();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7685AF
    public final int AH6(Format format) throws C76529h {
        try {
            return A1C(this.A0a, null, format);
        } catch (C7884DU e3) {
            throw C76529h.A01(e3, A0z());
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee, com.facebook.ads.redexgen.core.InterfaceC7685AF
    public final int AH8() {
        return 8;
    }
}
