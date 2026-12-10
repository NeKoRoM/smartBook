package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.media.MediaCodec;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import android.view.Surface;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto;
import java.nio.ByteBuffer;
import java.util.Arrays;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.3G */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C72703G extends AbstractC74856m implements InterfaceC8136Hv {
    public static byte[] A0E;
    public static String[] A0F = {"L3tWfB", "F", "EhmjBoqWglyFdQALN75wPmPOVrs4sx1V", "uULe", "m", "RQeZ6095wSpXx7VlLYK0RIZgP3RCEpJD", "T11R5eeuDEJdKCYsxGC1ZLgakYf", "g49TrngkoNyO86UN189kQplFANk"};
    public int A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public long A05;
    public MediaFormat A06;
    public boolean A07;
    public boolean A08;
    public boolean A09;
    public boolean A0A;
    public final Context A0B;
    public final C7719An A0C;
    public final InterfaceC7725At A0D;

    public static String A04(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0E, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 65);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        A0E = new byte[]{47, 45, 56, 78, 51, 37, 35, 78, 1, 1, 3, 78, 4, 5, 3, 55, 53, 32, 86, Ascii.f52492US, Ascii.ETB, Ascii.ETB, Ascii.f52492US, Ascii.DC4, Ascii.f52484GS, 86, 10, Ascii.f52481EM, Ascii.f52489SI, 86, Ascii.f52483FS, Ascii.f52484GS, Ascii.ESC, Ascii.ETB, Ascii.f52483FS, Ascii.f52484GS, 10, 53, 58, 48, 38, 59, 61, 48, 122, 39, 59, 50, 32, 35, 53, 38, 49, 122, 56, 49, 53, 58, 54, 53, 55, Utf8.REPLACEMENT_BYTE, 117, 97, 112, 125, 123, 59, 102, 117, 99, Ascii.f52480CR, 6, Ascii.f52489SI, 0, 0, Ascii.f52493VT, 2, 67, Ascii.f52480CR, 1, Ascii.ESC, 0, Ascii.SUB, Ascii.f52490SO, 3, Ascii.DC4, 9, 10, Ascii.DC2, 3, 102, 107, 124, 97, Ascii.DEL, 98, 122, 107, 84, 88, 65, Ascii.DC4, 80, 87, 73, 76, 77, Ascii.DC4, 74, 80, 67, 92, 5, 1, 5, Ascii.f52480CR, 51, 49, 42, 44, 49, 42, 55, 58, 36, 54, 58, 39, 59, 50, 122, 37, 54, 35, 50, Ascii.f52488RS, Ascii.f52482FF, 0, Ascii.f52488RS, Ascii.CAN, 3, 10, 98, 125, 106, 119, 126, 116, 108, 125};
    }

    static {
        A06();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bh != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C72703G(Context context, InterfaceC7881DR interfaceC7881DR, InterfaceC7773Bh<FrameworkMediaCrypto> interfaceC7773Bh, boolean z2, Handler handler, InterfaceC7720Ao interfaceC7720Ao, C7705AZ c7705az, InterfaceC7712Ag... interfaceC7712AgArr) {
        this(context, interfaceC7881DR, interfaceC7773Bh, z2, handler, interfaceC7720Ao, new C9186Z3(c7705az, interfaceC7712AgArr));
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bh != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    public C72703G(Context context, InterfaceC7881DR interfaceC7881DR, InterfaceC7773Bh<FrameworkMediaCrypto> interfaceC7773Bh, boolean z2, Handler handler, InterfaceC7720Ao interfaceC7720Ao, InterfaceC7725At interfaceC7725At) {
        super(1, interfaceC7881DR, interfaceC7773Bh, z2);
        this.A0B = context.getApplicationContext();
        this.A0D = interfaceC7725At;
        this.A0C = new C7719An(handler, interfaceC7720Ao);
        interfaceC7725At.AGU(new C9184Z1(this));
    }

    private int A00(C7875DL c7875dl, Format format) {
        PackageManager packageManager;
        if (AbstractC8161IK.A02 < 24 && A04(15, 22, 57).equals(c7875dl.A02)) {
            boolean z2 = true;
            if (AbstractC8161IK.A02 == 23 && (packageManager = this.A0B.getPackageManager()) != null) {
                boolean needsRawDecoderWorkaround = packageManager.hasSystemFeature(A04(37, 25, 21));
                if (needsRawDecoderWorkaround) {
                    z2 = false;
                }
            }
            if (z2) {
                return -1;
            }
        }
        int i3 = format.A09;
        if (A0F[4].length() == 17) {
            throw new RuntimeException();
        }
        A0F[2] = "fXqyV5kw6OT7Wtv8kj4AmKP3XzDFjN9J";
        return i3;
    }

    private final int A01(C7875DL c7875dl, Format format, Format[] formatArr) {
        int maxInputSize = A00(c7875dl, format);
        return maxInputSize;
    }

    private final MediaFormat A02(Format format, String str, int i3) {
        MediaFormat mediaFormat = new MediaFormat();
        mediaFormat.setString(A04(113, 4, 41), str);
        mediaFormat.setInteger(A04(71, 13, 47), format.A05);
        mediaFormat.setInteger(A04(125, 11, 22), format.A0C);
        AbstractC7887DX.A06(mediaFormat, format.A0P);
        AbstractC7887DX.A04(mediaFormat, A04(99, 14, 120), i3);
        if (AbstractC8161IK.A02 >= 23) {
            mediaFormat.setInteger(A04(117, 8, 2), 0);
        }
        return mediaFormat;
    }

    private void A05() {
        long jA72 = this.A0D.A72(A9Q());
        if (jA72 != Long.MIN_VALUE) {
            if (!this.A08) {
                long newCurrentPositionUs = this.A05;
                jA72 = Math.max(newCurrentPositionUs, jA72);
            }
            this.A05 = jA72;
            this.A08 = false;
        }
    }

    public static boolean A08(String str) {
        if (AbstractC8161IK.A02 < 24 && A04(0, 15, 33).equals(str)) {
            if (A04(136, 7, 44).equals(AbstractC8161IK.A05) && (AbstractC8161IK.A03.startsWith(A04(143, 8, 89)) || AbstractC8161IK.A03.startsWith(A04(84, 7, 39)) || AbstractC8161IK.A03.startsWith(A04(91, 8, 79)))) {
                return true;
            }
        }
        return false;
    }

    private final boolean A09(String str) {
        int iA00 = AbstractC8138Hx.A00(str);
        return iA00 != 0 && this.A0D.A9P(iA00);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m, com.facebook.ads.redexgen.core.AbstractC7937Ee
    public final void A13() {
        super.A13();
        this.A0D.AEV();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m, com.facebook.ads.redexgen.core.AbstractC7937Ee
    public final void A14() {
        A05();
        this.A0D.pause();
        super.A14();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m, com.facebook.ads.redexgen.core.AbstractC7937Ee
    public final void A15() {
        try {
            this.A0D.AEy();
            try {
                super.A15();
            } finally {
                this.A0U.A00();
                this.A0C.A04(this.A0U);
            }
        } catch (Throwable th) {
            try {
                super.A15();
                throw th;
            } finally {
                this.A0U.A00();
                this.A0C.A04(this.A0U);
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m, com.facebook.ads.redexgen.core.AbstractC7937Ee
    public final void A16(long j3, boolean z2) throws C76529h {
        super.A16(j3, z2);
        this.A0D.reset();
        this.A05 = j3;
        this.A07 = true;
        this.A08 = true;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m, com.facebook.ads.redexgen.core.AbstractC7937Ee
    public final void A17(boolean z2) throws C76529h {
        super.A17(z2);
        this.A0C.A05(this.A0U);
        int i3 = A12().A00;
        if (i3 != 0) {
            this.A0D.A5s(i3);
        } else {
            this.A0D.A5V();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final int A1B(MediaCodec mediaCodec, C7875DL c7875dl, Format format, Format format2) {
        return 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Bh != com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmSessionManager<com.facebook.ads.internal.exoplayer2.thirdparty.drm.FrameworkMediaCrypto> */
    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final int A1C(InterfaceC7881DR interfaceC7881DR, InterfaceC7773Bh<FrameworkMediaCrypto> interfaceC7773Bh, Format format) throws C7884DU {
        String str = format.A0O;
        boolean z2 = false;
        if (!AbstractC8138Hx.A09(str)) {
            return 0;
        }
        int i3 = AbstractC8161IK.A02 >= 21 ? 32 : 0;
        boolean zA0y = AbstractC7937Ee.A0y(interfaceC7773Bh, format.A0H);
        int i4 = 4;
        if (zA0y && A09(str) && interfaceC7881DR.A80() != null) {
            return i3 | 8 | 4;
        }
        String mimeType = A04(62, 9, 85);
        if ((mimeType.equals(str) && !this.A0D.A9P(format.A0A)) || !this.A0D.A9P(2)) {
            return 1;
        }
        boolean supportsFormatDrm = false;
        DrmInitData drmInitData = format.A0H;
        if (drmInitData != null) {
            for (int tunnelingSupport = 0; tunnelingSupport < drmInitData.A01; tunnelingSupport++) {
                supportsFormatDrm |= drmInitData.A01(tunnelingSupport).A03;
            }
        }
        C7875DL c7875dlA7A = interfaceC7881DR.A7A(str, supportsFormatDrm);
        if (c7875dlA7A == null) {
            return (!supportsFormatDrm || interfaceC7881DR.A7A(str, false) == null) ? 1 : 2;
        }
        if (!zA0y) {
            return 2;
        }
        if (AbstractC8161IK.A02 < 21 || ((format.A0C == -1 || c7875dlA7A.A0G(format.A0C)) && (format.A05 == -1 || c7875dlA7A.A0F(format.A05)))) {
            z2 = true;
        }
        if (!z2) {
            i4 = 3;
        }
        return i3 | 8 | i4;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final C7875DL A1F(InterfaceC7881DR interfaceC7881DR, Format format, boolean z2) throws C7884DU {
        if (A09(format.A0O)) {
            C7875DL c7875dlA80 = interfaceC7881DR.A80();
            if (A0F[4].length() == 17) {
                throw new RuntimeException();
            }
            A0F[5] = "METof3tp25mzHZV7OR2UQ1qqc32h0eLf";
            if (c7875dlA80 != null) {
                return c7875dlA80;
            }
        }
        C7875DL passthroughDecoderInfo = super.A1F(interfaceC7881DR, format, z2);
        return passthroughDecoderInfo;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final void A1I() throws C76529h {
        try {
            this.A0D.AEW();
        } catch (C7724As e3) {
            throw C76529h.A01(e3, A0z());
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0051  */
    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final void A1L(MediaCodec mediaCodec, MediaFormat mediaFormat) throws C76529h {
        int i3;
        int[] iArr;
        if (this.A06 != null) {
            i3 = AbstractC8138Hx.A00(this.A06.getString(A04(113, 4, 41)));
            mediaFormat = this.A06;
        } else {
            i3 = this.A04;
        }
        int integer = mediaFormat.getInteger(A04(71, 13, 47));
        int integer2 = mediaFormat.getInteger(A04(125, 11, 22));
        if (this.A09 && integer == 6) {
            int encoding = this.A00;
            if (encoding < 6) {
                int encoding2 = this.A00;
                iArr = new int[encoding2];
                for (int i4 = 0; i4 < encoding; i4++) {
                    iArr[i4] = i4;
                }
            } else {
                iArr = null;
            }
        } else {
            iArr = null;
        }
        try {
            this.A0D.A4l(i3, integer, integer2, 0, iArr, this.A02, this.A03);
        } catch (C7721Ap e3) {
            int encoding3 = A0z();
            throw C76529h.A01(e3, encoding3);
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final void A1M(Format format) throws C76529h {
        int i3;
        super.A1M(format);
        this.A0C.A03(format);
        if (A04(62, 9, 85).equals(format.A0O)) {
            i3 = format.A0A;
        } else {
            i3 = 2;
        }
        this.A04 = i3;
        this.A00 = format.A05;
        this.A02 = format.A06;
        this.A03 = format.A07;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final void A1N(C9179Yw c9179Yw) {
        if (!this.A07 || c9179Yw.A03()) {
            return;
        }
        if (Math.abs(c9179Yw.A00 - this.A05) > 500000) {
            this.A05 = c9179Yw.A00;
        }
        if (A0F[2].charAt(22) != 'P') {
            throw new RuntimeException();
        }
        String[] strArr = A0F;
        strArr[6] = "FWwhG0BBvDuToIoVEugJsm3ERbG";
        strArr[7] = "3ppC0HmXHA3R3HDH3tVsAea2i0b";
        this.A07 = false;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final void A1O(C7875DL c7875dl, MediaCodec mediaCodec, Format format, MediaCrypto mediaCrypto) {
        this.A01 = A01(c7875dl, format, A1A());
        this.A09 = A08(c7875dl.A02);
        this.A0A = c7875dl.A04;
        MediaFormat mediaFormatA02 = A02(format, c7875dl.A01 == null ? A04(62, 9, 85) : c7875dl.A01, this.A01);
        mediaCodec.configure(mediaFormatA02, (Surface) null, mediaCrypto, 0);
        if (this.A0A) {
            this.A06 = mediaFormatA02;
            MediaFormat mediaFormat = this.A06;
            String strA04 = A04(113, 4, 41);
            String codecMimeType = format.A0O;
            mediaFormat.setString(strA04, codecMimeType);
            return;
        }
        this.A06 = null;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final void A1P(String str, long j3, long j4) {
        this.A0C.A06(str, j3, j4);
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m
    public final boolean A1Q(long j3, long j4, MediaCodec mediaCodec, ByteBuffer byteBuffer, int i3, int i4, long j5, boolean z2) throws Exception {
        if (this.A0A && (i4 & 2) != 0) {
            mediaCodec.releaseOutputBuffer(i3, false);
            return true;
        }
        if (z2) {
            mediaCodec.releaseOutputBuffer(i3, false);
            this.A0U.A08++;
            this.A0D.A8s();
            return true;
        }
        try {
            if (!this.A0D.A8p(byteBuffer, j5)) {
                return false;
            }
            mediaCodec.releaseOutputBuffer(i3, false);
            this.A0U.A06++;
            return true;
        } catch (C7722Aq | C7724As e3) {
            throw C76529h.A01(e3, A0z());
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee, com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final InterfaceC8136Hv A7l() {
        return this;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8136Hv
    public final C7672A2 A85() {
        return this.A0D.A85();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8136Hv
    public final long A88() {
        if (A8P() == 2) {
            A05();
        }
        return this.A05;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC7937Ee, com.facebook.ads.redexgen.core.InterfaceC7682AC
    public final void A8t(int i3, Object obj) throws C76529h {
        switch (i3) {
            case 2:
                this.A0D.setVolume(((Float) obj).floatValue());
                break;
            case 3:
                this.A0D.AGI((C7704AY) obj);
                break;
            default:
                super.A8t(i3, obj);
                break;
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m, com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final boolean A9Q() {
        return super.A9Q() && this.A0D.A9Q();
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC74856m, com.facebook.ads.redexgen.core.InterfaceC9193ZA
    public final boolean A9b() {
        if (!this.A0D.A8y()) {
            boolean zA9b = super.A9b();
            if (A0F[2].charAt(22) != 'P') {
                throw new RuntimeException();
            }
            A0F[4] = "YoWTwZwJQMw1hShhdJ";
            if (!zA9b) {
                return false;
            }
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8136Hv
    public final C7672A2 AGa(C7672A2 c7672a2) {
        return this.A0D.AGa(c7672a2);
    }
}
