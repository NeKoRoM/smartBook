package com.facebook.ads.redexgen.core;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.io.EOFException;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wt */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9055Wt implements InterfaceC8078Gz {
    public static byte[] A07;
    public static String[] A08 = {"IyNPMRe3Wq3129mSM2JJi0NNMuNXY8W9", "C94SuBGu", "p8v8XXVPXz4O90kPZAm39VV3npkMPwoF", "0JhHJN6IXOb6Rl6r4FoMpOTStQ2rHZcY", "4KvwhmNBIb78DyW3SVt3pB4MzWrcxbsc", "bfcMZdwzM", "6zjZIoJfL0coyOt5OBcRR6INW9DxFi9j", "1ahrRgqwtfgXyv4XYnMKvvM4rwUartmI"};
    public long A00;
    public AssetFileDescriptor A01;
    public Uri A02;
    public InputStream A03;
    public boolean A04;
    public final Resources A05;
    public final InterfaceC8100HL<? super C9055Wt> A06;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 100);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A07 = new byte[]{9, Ascii.f52483FS, 42, 38, 44, 41, Ascii.SUB, Ascii.f52483FS, -41, 32, Ascii.ESC, Ascii.f52483FS, 37, 43, 32, Ascii.f52484GS, 32, Ascii.f52483FS, 41, -41, 36, 44, 42, 43, -41, Ascii.f52481EM, Ascii.f52483FS, -41, Ascii.CAN, 37, -41, 32, 37, 43, Ascii.f52483FS, Ascii.f52488RS, Ascii.f52483FS, 41, -27, Ascii.CAN, Ascii.NAK, Ascii.f52482FF, -29, 48, 56, 54, 55, -29, 56, 54, 40, -29, 54, 38, 43, 40, 48, 40, -29, 53, 36, 58, 53, 40, 54, 50, 56, 53, 38, 40, -13, -30, -8, -13, -26, -12, -16, -10, -13, -28, -26};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final long AEE(C8082H3 c8082h3) throws C8099HK {
        try {
            this.A02 = c8082h3.A04;
            if (!TextUtils.equals(A00(70, 11, 29), this.A02.getScheme())) {
                throw new C8099HK(A00(39, 31, 95));
            }
            try {
                this.A01 = this.A05.openRawResourceFd(Integer.parseInt(this.A02.getLastPathSegment()));
                this.A03 = new FileInputStream(this.A01.getFileDescriptor());
                this.A03.skip(this.A01.getStartOffset());
                if (this.A03.skip(c8082h3.A03) < c8082h3.A03) {
                    throw new EOFException();
                }
                long j3 = c8082h3.A02;
                if (A08[7].charAt(18) != 'M') {
                    throw new RuntimeException();
                }
                A08[2] = "NeR0SJjHXwq6S99lykBHPSy65ApZKYsP";
                if (j3 != -1) {
                    this.A00 = c8082h3.A02;
                } else {
                    long length = this.A01.getLength();
                    this.A00 = length != -1 ? length - c8082h3.A03 : -1L;
                }
                this.A04 = true;
                if (this.A06 != null) {
                    this.A06.ADs(this, c8082h3);
                }
                long j4 = this.A00;
                if (A08[5].length() != 9) {
                    A08[5] = "brCRBkm5E";
                    return j4;
                }
                A08[1] = "jAn2ZAPLqPp6gMTdEbZr";
                return j4;
            } catch (NumberFormatException unused) {
                throw new C8099HK(A00(0, 39, 83));
            }
        } catch (IOException e3) {
            throw new C8099HK(e3);
        }
    }

    static {
        A01();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HL != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.TransferListener<? super com.facebook.ads.internal.exoplayer2.thirdparty.upstream.RawResourceDataSource> */
    public C9055Wt(Context context, InterfaceC8100HL<? super C9055Wt> interfaceC8100HL) {
        this.A05 = context.getResources();
        this.A06 = interfaceC8100HL;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final Uri A8c() {
        return this.A02;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x004b */
    /* JADX WARN: Bottom block not found for handler: all -> 0x00aa */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void close() throws C8099HK {
        this.A02 = null;
        try {
            try {
                if (this.A03 != null) {
                    this.A03.close();
                }
                this.A03 = null;
                try {
                    if (this.A01 != null) {
                        this.A01.close();
                    }
                    this.A01 = null;
                    if (this.A04) {
                        this.A04 = false;
                        if (this.A06 != null) {
                            InterfaceC8100HL<? super C9055Wt> interfaceC8100HL = this.A06;
                            if (A08[5].length() != 9) {
                                throw new RuntimeException();
                            }
                            A08[1] = "2MhjdMt8WeGViEW378NV";
                            interfaceC8100HL.ADr(this);
                        }
                    }
                } catch (IOException e3) {
                    throw new C8099HK(e3);
                }
            } catch (Throwable th) {
                this.A03 = null;
                try {
                    if (this.A01 != null) {
                        this.A01.close();
                    }
                    this.A01 = null;
                    if (this.A04) {
                        this.A04 = false;
                        if (this.A06 != null) {
                            this.A06.ADr(this);
                        }
                    }
                    throw th;
                } catch (IOException e4) {
                    throw new C8099HK(e4);
                }
            }
        } catch (IOException e5) {
            throw new C8099HK(e5);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8078Gz
    public final int read(byte[] bArr, int i3, int i4) throws IOException {
        if (i4 == 0) {
            String[] strArr = A08;
            if (strArr[4].charAt(20) != strArr[3].charAt(20)) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "YO0PXEoDNxNkeyj6J5zVBwlvhUUksa7C";
            strArr2[6] = "J54PJiBLJytnlOojbjnozVdd3pHXhFgw";
            return 0;
        }
        if (this.A00 == 0) {
            return -1;
        }
        try {
            if (this.A00 != -1) {
                i4 = (int) Math.min(this.A00, i4);
            }
            int i5 = this.A03.read(bArr, i3, i4);
            if (i5 == -1) {
                if (this.A00 == -1) {
                    return -1;
                }
                throw new C8099HK(new EOFException());
            }
            if (this.A00 != -1) {
                this.A00 -= (long) i5;
            }
            if (this.A06 != null) {
                this.A06.ABS(this, i5);
            }
            return i5;
        } catch (IOException e3) {
            throw new C8099HK(e3);
        }
    }
}
