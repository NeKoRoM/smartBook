package com.facebook.ads.redexgen.core;

import android.util.SparseArray;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.drm.DrmInitData;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C14244x8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import com.unity3d.mediation.LevelPlayAdError;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yc */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9159Yc implements InterfaceC7789Bx {
    public static byte[] A0p;
    public static String[] A0q = {"rxtglFl1g0Um93LlgG73fPdHkECfhKTJ", "156rIhkjT5ca6mPiErNt0KfDlMTC", "do9WW65ZTIOUPfb1TmF4h6vlquEuLjy3", "QV7gmxZ9dxFMEmtOO1dnCHFrQrj32J64", "QDdPnTaHPqSIAhGd7OJ", "0MPgRfIRGG9Z3GM5iK3KXo10VaKBAgiN", "eMES0qt6ZhGX5hbnTa3YivJZAsKhiDVN", "cMd8ydiemrnpAsn7XU3xyG8InpRYLS"};
    public static final InterfaceC7792C0 A0r;
    public static final UUID A0s;
    public static final byte[] A0t;
    public static final byte[] A0u;
    public static final byte[] A0v;
    public static final byte[] A0w;
    public static final byte[] A0x;
    public byte A00;
    public int A01;
    public int A02;
    public int A03;
    public int A04;
    public int A05;
    public int A06;
    public int A07;
    public int A08;
    public int A09;
    public int A0A;
    public int A0B;
    public long A0C;
    public long A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public long A0M;
    public InterfaceC7791Bz A0N;
    public C7811CJ A0O;
    public C8135Hu A0P;
    public C8135Hu A0Q;
    public ByteBuffer A0R;
    public boolean A0S;
    public boolean A0T;
    public boolean A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public int[] A0b;
    public final SparseArray<C7811CJ> A0c;
    public final InterfaceC7807CF A0d;
    public final C7814CM A0e;
    public final C8145I4 A0f;
    public final C8145I4 A0g;
    public final C8145I4 A0h;
    public final C8145I4 A0i;
    public final C8145I4 A0j;
    public final C8145I4 A0k;
    public final C8145I4 A0l;
    public final C8145I4 A0m;
    public final C8145I4 A0n;
    public final boolean A0o;

    public static String A03(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0p, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 97);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A06() {
        String[] strArr = A0q;
        if (strArr[5].charAt(3) != strArr[0].charAt(3)) {
            throw new RuntimeException();
        }
        A0q[7] = "VtyRGyix4nImbLWXcmGsSmYiZpiT2B";
        A0p = new byte[]{-91, -13, -12, -7, -91, -8, -6, -11, -11, -12, -9, -7, -22, -23, -121, -110, -109, -58, -100, -121, -110, -108, -58, -100, -121, -110, -108, -58, -100, -121, -110, -108, -58, -94, -83, -81, -31, -73, -94, -83, -81, -31, -73, -94, -83, -81, -31, -87, -94, -83, -80, -31, -17, -13, 1, 1, 19, 34, 34, Ascii.ETB, Ascii.f52483FS, Ascii.NAK, 33, -15, Ascii.ETB, Ascii.f52488RS, Ascii.SYN, 19, 32, -5, Ascii.f52484GS, Ascii.DC2, 19, -50, -6, Ascii.CAN, -6, -6, -4, -42, -12, -42, -40, -56, -61, -31, -58, -42, -43, -60, -30, -57, -41, -42, -78, -56, -37, -45, -43, -56, -42, -42, -78, -48, -75, -59, -60, -96, -67, -64, -60, -60, -67, -74, -60, -60, -1, Ascii.f52484GS, 3, -1, 1, -15, -45, -15, -40, -34, -45, -43, -53, -23, -41, -38, -49, -47, -71, -42, -68, -11, 19, 1, 4, -7, -5, -29, 0, -25, 32, 62, 44, 50, Ascii.f52490SO, 32, 34, 44, -66, -36, -52, -51, -46, -48, -22, 8, -7, -20, -10, -40, -14, -9, -3, -40, -11, -14, -3, Ascii.SYN, 52, 41, 39, 42, Ascii.SUB, Ascii.f52484GS, Ascii.f52481EM, -64, -34, -43, -50, -47, -63, -56, -46, -74, -44, -31, -102, -25, -109, -26, -42, -44, -33, -40, -109, -25, -36, -32, -40, -42, -30, -41, -40, -109, -29, -27, -36, -30, -27, -109, -25, -30, -109, -25, -36, -32, -40, -42, -30, -41, -40, -58, -42, -44, -33, -40, -109, -43, -40, -36, -31, -38, -109, -26, -40, -25, -95, -45, -1, -3, -14, -7, -2, -7, -2, -9, -80, -11, -2, -13, 2, 9, 0, 4, -7, -1, -2, -80, -15, -2, -12, -80, -13, -1, -3, 0, 2, -11, 3, 3, -7, -1, -2, -80, -7, 3, -80, -2, -1, 4, -80, 3, 5, 0, 0, -1, 2, 4, -11, -12, -27, 17, Ascii.DLE, Ascii.SYN, 7, Ascii.DLE, Ascii.SYN, -27, 17, Ascii.f52489SI, Ascii.DC2, -29, Ascii.f52490SO, 9, 17, -62, -9, 35, 34, 40, Ascii.f52481EM, 34, 40, -7, 34, Ascii.ETB, -11, 32, Ascii.ESC, 35, -44, -21, Ascii.ETB, Ascii.SYN, Ascii.f52483FS, Ascii.f52480CR, Ascii.SYN, Ascii.f52483FS, -19, Ascii.SYN, Ascii.f52493VT, Ascii.ETB, Ascii.f52482FF, 17, Ascii.SYN, Ascii.f52489SI, -9, Ascii.SUB, Ascii.f52482FF, Ascii.f52480CR, Ascii.SUB, -56, -50, -6, -7, -1, -16, -7, -1, -48, -7, -18, -6, -17, -12, -7, -14, -34, -18, -6, -5, -16, -85, -88, -45, -57, -72, -35, -44, -55, -124, -49, -6, -18, -33, 4, -5, -16, -35, -16, -20, -17, -31, -16, -3, -2, -12, -6, -7, -85, -51, -54, -43, -44, -88, -12, -23, -21, -15, -10, -17, -88, -5, -23, -11, -8, -12, -19, -88, -5, -15, 2, -19, -88, -9, -3, -4, -88, -9, -18, -88, -6, -23, -10, -17, -19, -74, -40, -43, -32, -33, -27, -8, -12, -9, -23, -8, 5, 6, -4, 2, 1, -77, -17, Ascii.CAN, Ascii.f52480CR, Ascii.f52483FS, 35, Ascii.SUB, Ascii.f52488RS, Ascii.f52489SI, Ascii.f52490SO, -54, -2, Ascii.f52483FS, Ascii.f52493VT, Ascii.f52480CR, Ascii.NAK, -54, Ascii.DLE, Ascii.f52481EM, Ascii.f52492US, Ascii.CAN, Ascii.f52490SO, -54, Ascii.f52482FF, Ascii.f52492US, Ascii.f52488RS, -54, -19, Ascii.f52481EM, Ascii.CAN, Ascii.f52488RS, Ascii.f52489SI, Ascii.CAN, Ascii.f52488RS, -17, Ascii.CAN, Ascii.f52480CR, -11, Ascii.f52489SI, 35, -13, -18, -54, 33, Ascii.f52493VT, Ascii.f52484GS, -54, Ascii.CAN, Ascii.f52481EM, Ascii.f52488RS, -54, Ascii.DLE, Ascii.f52481EM, Ascii.f52492US, Ascii.CAN, Ascii.f52490SO, 6, 57, 53, 38, 47, 52, 42, 48, 47, -31, 35, 42, 53, -31, 42, 52, -31, 52, 38, 53, -31, 42, 47, -31, 52, 42, 40, 47, 34, 45, -31, 35, 58, 53, 38, -57, -16, -13, -18, -30, -11, -69, -95, -44, -11, -30, -13, -11, -83, -95, -58, -17, -27, -83, -95, -45, -26, -30, -27, -48, -13, -27, -26, -13, -83, -95, -51, -30, -6, -26, -13, -83, -95, -44, -11, -6, -19, -26, -83, -95, -49, -30, -18, -26, -83, -95, -50, -30, -13, -24, -22, -17, -51, -83, -95, -50, -30, -13, -24, -22, -17, -45, -83, -95, -50, -30, -13, -24, -22, -17, -41, -83, -95, -58, -25, -25, -26, -28, -11, -83, -95, -43, -26, -7, -11, -13, 8, 10, Ascii.DLE, Ascii.NAK, Ascii.f52490SO, -57, Ascii.SYN, Ascii.NAK, 19, 32, -57, Ascii.SUB, Ascii.f52483FS, Ascii.ETB, Ascii.ETB, Ascii.SYN, Ascii.f52481EM, Ascii.ESC, Ascii.f52482FF, Ascii.f52493VT, -57, Ascii.DLE, Ascii.NAK, -57, -6, Ascii.DLE, Ascii.DC4, Ascii.ETB, 19, Ascii.f52482FF, -23, 19, Ascii.SYN, 10, Ascii.DC2, Ascii.SUB, -43, -13, 7, Ascii.DC4, 10, 7, Ascii.SUB, Ascii.NAK, Ascii.CAN, Ascii.f52492US, -58, Ascii.f52493VT, Ascii.DC2, Ascii.f52493VT, 19, Ascii.f52493VT, Ascii.DC4, Ascii.SUB, -58, -7, Ascii.f52493VT, Ascii.f52493VT, 17, -17, -22, -58, Ascii.NAK, Ascii.CAN, -58, -7, Ascii.f52493VT, Ascii.f52493VT, 17, -10, Ascii.NAK, Ascii.f52481EM, Ascii.f52489SI, Ascii.SUB, Ascii.f52489SI, Ascii.NAK, Ascii.DC4, -58, Ascii.DC4, Ascii.NAK, Ascii.SUB, -58, Ascii.f52482FF, Ascii.NAK, Ascii.ESC, Ascii.DC4, 10, -47, -7, -16, -8, -19, -12, -16, -23, -92, -41, -23, -21, -15, -23, -14, -8, -92, -23, -16, -23, -15, -23, -14, -8, -9, -92, -14, -13, -8, -92, -9, -7, -12, -12, -13, -10, -8, -23, -24, -52, -19, -98, -12, -33, -22, -25, -30, -98, -14, -16, -33, -31, -23, -15, -98, -11, -29, -16, -29, -98, -28, -19, -13, -20, -30, 1, 34, -45, 41, Ascii.DC4, Ascii.f52492US, Ascii.f52483FS, Ascii.ETB, -45, 41, Ascii.DC4, 37, Ascii.f52483FS, 33, 39, -45, Ascii.f52492US, Ascii.CAN, 33, Ascii.SUB, 39, Ascii.ESC, -45, 32, Ascii.DC4, 38, Ascii.f52488RS, -45, Ascii.f52481EM, 34, 40, 33, Ascii.ETB, Ascii.f52482FF, Ascii.CAN, -3, Ascii.f52489SI, -5, Ascii.f52482FF, Ascii.f52490SO, -5, Ascii.DC2, Ascii.f52488RS, 7, 3, Ascii.f52482FF, Ascii.NAK, -18, Ascii.f52489SI, 6, Ascii.DC2, Ascii.f52480CR, Ascii.f52481EM, Ascii.f52490SO, -1, Ascii.DC2, Ascii.f52490SO, -23, -5, Ascii.f52480CR, Ascii.f52480CR, Ascii.f52484GS, 41, Ascii.f52488RS, Ascii.f52489SI, 34, Ascii.f52488RS, -7, Ascii.f52492US, Ascii.f52488RS, Ascii.DLE, 2, -39, -27, -36, -43, -56, -39, -37, -56, -11, Ascii.f52490SO, 5, Ascii.CAN, Ascii.DLE, 5, 3, Ascii.DC4, 5, 4, -64, 9, 4, -38, -64, -9, Ascii.DLE, 7, Ascii.SUB, Ascii.DC2, 7, 5, Ascii.SYN, 7, 6, -62, Ascii.f52490SO, 3, 5, Ascii.f52493VT, Ascii.DLE, 9, -62, Ascii.CAN, 3, Ascii.f52490SO, Ascii.ETB, 7, -36, -62, 51, 60, 42, 45, 34, 36, Ascii.f52489SI, 39, 48, Ascii.f52488RS, 33, Ascii.SYN, Ascii.CAN, 5, 0, Ascii.SUB, 36, 32, 0, Ascii.DC2, 33, 6, Ascii.f52489SI, -3, 0, -11, -9, -28, -33, -7, 3, -1, -33, -15, 3, 0, -69, -60, -78, -75, -86, -84, -103, -108, -82, -72, -76, -108, -90, -69, -88, 34, 43, Ascii.f52481EM, Ascii.f52483FS, 17, 19, 0, -5, Ascii.NAK, Ascii.f52492US, Ascii.ESC, -5, Ascii.f52492US, Ascii.f52483FS, -3, 6, -12, -9, -20, -18, -17, -42, -16, -6, -10, -42, -17, -20, -3, -22, -16, -7, -25, -19, -55, -16, -32, -15, -55, -32, -23, -17, -20, -35, -35, -26, -17, 
        -28, -40, -43, -33, -30, -47, -21, -12, -21, -27, -51, 54, Utf8.REPLACEMENT_BYTE, 54, 48, Ascii.f52481EM, 70, 58, 77, 75, 72, 76, 68, 58, 37, Ascii.CAN, 19, Ascii.DC4, Ascii.f52488RS, -34, 38, Ascii.DC4, 17, Ascii.f52483FS, 80, 62, 59, 70};
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02ff  */
    /* JADX WARN: Code duplicated, block: B:108:0x0320  */
    /* JADX WARN: Code duplicated, block: B:38:0x010a  */
    /* JADX WARN: Code duplicated, block: B:40:0x010e  */
    /* JADX WARN: Code duplicated, block: B:42:0x011e  */
    /* JADX WARN: Code duplicated, block: B:47:0x016c  */
    /* JADX WARN: Code duplicated, block: B:51:0x0182  */
    /* JADX WARN: Code duplicated, block: B:53:0x018d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0198  */
    /* JADX WARN: Code duplicated, block: B:64:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:66:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:68:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:69:0x0201  */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0091, code lost:
    
        if ((r11.A0k.A00[0] & 128) != 128) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0093, code lost:
    
        r11.A00 = r11.A0k.A00[0];
        r11.A0X = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01b2, code lost:
    
        if ((r11.A0k.A00[0] & 128) != 128) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x021d, code lost:
    
        throw new com.facebook.ads.redexgen.core.C7670A0(A03(com.bytedance.sdk.component.pglcrypt.PglCryptUtils.BASE64_FAILED, 35, 96));
     */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 15 out of bounds for length 15
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private void A08(InterfaceC7790By interfaceC7790By, C7811CJ c7811cj, int i3) throws InterruptedException, IOException {
        boolean z2;
        int i4;
        int iA0H;
        int i5;
        int i6;
        ByteBuffer byteBuffer;
        int i7;
        C8145I4 c8145i4;
        if (A03(843, 11, 105).equals(c7811cj.A0Y)) {
            A09(interfaceC7790By, A0w, i3);
            return;
        }
        if (A03(833, 10, 89).equals(c7811cj.A0Y)) {
            A09(interfaceC7790By, A0u, i3);
            return;
        }
        InterfaceC7801C9 interfaceC7801C9 = c7811cj.A0W;
        if (!this.A0S) {
            if (c7811cj.A0c) {
                this.A01 &= -1073741825;
                boolean z3 = this.A0X;
                String[] strArr = A0q;
                if (strArr[4].length() != strArr[1].length()) {
                    A0q[7] = "w2kfPmHe3lM5ITuiAgWXTb0Z1PYvpP";
                    if (!z3) {
                        interfaceC7790By.readFully(this.A0k.A00, 0, 1);
                        int i8 = this.A07 + 1;
                        String[] strArr2 = A0q;
                        if (strArr2[4].length() != strArr2[1].length()) {
                            A0q[3] = "RdPXUMUKsZO7TyAQwEqXlEp3UjXv71g4";
                            this.A07 = i8;
                        } else {
                            this.A07 = i8;
                        }
                    }
                    if ((this.A00 & 1) == 1) {
                        boolean z4 = (this.A00 & 2) == 2;
                        this.A01 |= 1073741824;
                        if (!this.A0T) {
                            interfaceC7790By.readFully(this.A0f.A00, 0, 8);
                            this.A07 += 8;
                            this.A0T = true;
                            this.A0k.A00[0] = (byte) ((z4 ? 128 : 0) | 8);
                            this.A0k.A0Y(0);
                            interfaceC7801C9.AFv(this.A0k, 1);
                            this.A08++;
                            this.A0f.A0Y(0);
                            interfaceC7801C9.AFv(this.A0f, 8);
                            int i9 = this.A08;
                            if (A0q[3].charAt(1) != 'J') {
                                String[] strArr3 = A0q;
                                strArr3[2] = "egekVBDNjwy6KHk3To1PJp7zHj1M58zH";
                                strArr3[6] = "Rod7ROx6FEIW3lDSTPptzr2clJY8baMO";
                                this.A08 = i9 + 8;
                                if (z4) {
                                    if (!this.A0U) {
                                        c8145i4 = this.A0k;
                                        if (A0q[3].charAt(1) != 'J') {
                                            String[] strArr4 = A0q;
                                            strArr4[2] = "YBfqsyAjIQPcgTdqT13K1G4cewdmD78z";
                                            strArr4[6] = "0sOepeKnl36tOJggTvUL8semqA7J9RPI";
                                            interfaceC7790By.readFully(c8145i4.A00, 0, 1);
                                            this.A07++;
                                            this.A0k.A0Y(0);
                                            this.A0A = this.A0k.A0E();
                                            this.A0U = true;
                                        }
                                    }
                                    int i10 = this.A0A * 4;
                                    this.A0k.A0W(i10);
                                    interfaceC7790By.readFully(this.A0k.A00, 0, i10);
                                    this.A07 += i10;
                                    short s2 = (short) ((this.A0A / 2) + 1);
                                    i4 = (s2 * 6) + 2;
                                    if (this.A0R != null || this.A0R.capacity() < i4) {
                                        this.A0R = ByteBuffer.allocate(i4);
                                    }
                                    this.A0R.position(0);
                                    this.A0R.putShort(s2);
                                    iA0H = 0;
                                    for (i5 = 0; i5 < this.A0A; i5++) {
                                        i7 = iA0H;
                                        iA0H = this.A0k.A0H();
                                        if (i5 % 2 == 0) {
                                            this.A0R.putShort((short) (iA0H - i7));
                                        } else {
                                            this.A0R.putInt(iA0H - i7);
                                        }
                                    }
                                    i6 = (i3 - this.A07) - iA0H;
                                    if (this.A0A % 2 == 1) {
                                        byteBuffer = this.A0R;
                                        if (A0q[3].charAt(1) != 'J') {
                                            A0q[3] = "kfXg12OioK0hjDSelFEy9V55gOjCcb34";
                                            byteBuffer.putInt(i6);
                                        } else {
                                            String[] strArr5 = A0q;
                                            strArr5[4] = "yDpkG8vb2XfFcx4XTCy";
                                            strArr5[1] = "c0YP1PzKjWXaH1DeD1M5DWrNtY5V";
                                            byteBuffer.putInt(i6);
                                        }
                                    } else {
                                        this.A0R.putShort((short) i6);
                                        this.A0R.putInt(0);
                                    }
                                    this.A0g.A0b(this.A0R.array(), i4);
                                    interfaceC7801C9.AFv(this.A0g, i4);
                                    this.A08 += i4;
                                }
                            }
                        } else if (z4) {
                            if (!this.A0U) {
                                c8145i4 = this.A0k;
                                if (A0q[3].charAt(1) != 'J') {
                                    String[] strArr6 = A0q;
                                    strArr6[2] = "YBfqsyAjIQPcgTdqT13K1G4cewdmD78z";
                                    strArr6[6] = "0sOepeKnl36tOJggTvUL8semqA7J9RPI";
                                    interfaceC7790By.readFully(c8145i4.A00, 0, 1);
                                    this.A07++;
                                    this.A0k.A0Y(0);
                                    this.A0A = this.A0k.A0E();
                                    this.A0U = true;
                                }
                            }
                            int i11 = this.A0A * 4;
                            this.A0k.A0W(i11);
                            interfaceC7790By.readFully(this.A0k.A00, 0, i11);
                            this.A07 += i11;
                            short s3 = (short) ((this.A0A / 2) + 1);
                            i4 = (s3 * 6) + 2;
                            if (this.A0R != null) {
                                this.A0R = ByteBuffer.allocate(i4);
                            } else {
                                this.A0R = ByteBuffer.allocate(i4);
                            }
                            this.A0R.position(0);
                            this.A0R.putShort(s3);
                            iA0H = 0;
                            while (i5 < this.A0A) {
                                i7 = iA0H;
                                iA0H = this.A0k.A0H();
                                if (i5 % 2 == 0) {
                                    this.A0R.putShort((short) (iA0H - i7));
                                } else {
                                    this.A0R.putInt(iA0H - i7);
                                }
                            }
                            i6 = (i3 - this.A07) - iA0H;
                            if (this.A0A % 2 == 1) {
                                byteBuffer = this.A0R;
                                if (A0q[3].charAt(1) != 'J') {
                                    A0q[3] = "kfXg12OioK0hjDSelFEy9V55gOjCcb34";
                                    byteBuffer.putInt(i6);
                                } else {
                                    String[] strArr7 = A0q;
                                    strArr7[4] = "yDpkG8vb2XfFcx4XTCy";
                                    strArr7[1] = "c0YP1PzKjWXaH1DeD1M5DWrNtY5V";
                                    byteBuffer.putInt(i6);
                                }
                            } else {
                                this.A0R.putShort((short) i6);
                                this.A0R.putInt(0);
                            }
                            this.A0g.A0b(this.A0R.array(), i4);
                            interfaceC7801C9.AFv(this.A0g, i4);
                            this.A08 += i4;
                        }
                    }
                    this.A0S = true;
                }
                throw new RuntimeException();
            }
            if (c7811cj.A0f != null) {
                C8145I4 c8145i5 = this.A0j;
                byte[] bArr = c7811cj.A0f;
                byte[] bArr2 = c7811cj.A0f;
                String[] strArr8 = A0q;
                if (strArr8[5].charAt(3) == strArr8[0].charAt(3)) {
                    A0q[7] = "xMGmFyw9deXvF8JCLVlyimc8uFtOm0";
                    c8145i5.A0b(bArr, bArr2.length);
                }
                throw new RuntimeException();
            }
            this.A0S = true;
        }
        int iA07 = i3 + this.A0j.A07();
        if (A03(938, 15, 4).equals(c7811cj.A0Y) || A03(967, 16, 70).equals(c7811cj.A0Y)) {
            byte[] bArr3 = this.A0h.A00;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i12 = c7811cj.A0M;
            int i13 = 4 - c7811cj.A0M;
            while (this.A07 < iA07) {
                if (this.A09 == 0) {
                    A0A(interfaceC7790By, bArr3, i13, i12);
                    this.A0h.A0Y(0);
                    if (A0q[7].length() != 30) {
                        throw new RuntimeException();
                    }
                    String[] strArr9 = A0q;
                    strArr9[2] = "r7rQPzLmtnzbZfDaT4qVCto0YidT5MSa";
                    strArr9[6] = "skvo7CHoM9lLyHX4TkoB8l2xfezul64L";
                    this.A09 = this.A0h.A0H();
                    this.A0i.A0Y(0);
                    interfaceC7801C9.AFv(this.A0i, 4);
                    this.A08 += 4;
                } else {
                    this.A09 -= A00(interfaceC7790By, interfaceC7801C9, this.A09);
                }
            }
        } else {
            if (c7811cj.A0X != null) {
                int iA08 = this.A0j.A07();
                String[] strArr10 = A0q;
                if (strArr10[5].charAt(3) == strArr10[0].charAt(3)) {
                    A0q[7] = "NTWnixobIA9UVjfcvv4OHXfPyMDPo0";
                    if (iA08 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                } else if (iA08 == 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                AbstractC8120Hf.A04(z2);
                c7811cj.A0X.A01(interfaceC7790By, this.A01, iA07);
            }
            while (this.A07 < iA07) {
                A00(interfaceC7790By, interfaceC7801C9, iA07 - this.A07);
            }
        }
        if (A03(181, 8, 30).equals(c7811cj.A0Y)) {
            this.A0n.A0Y(0);
            interfaceC7801C9.AFv(this.A0n, 4);
            this.A08 += 4;
        }
    }

    static {
        A06();
        A0r = new C9161Ye();
        A0w = new byte[]{49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
        A0x = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        A0t = AbstractC8161IK.A0i(A03(539, 90, 32));
        A0u = new byte[]{68, 105, 97, 108, 111, 103, 117, 101, 58, 32, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 58, 48, 48, 58, 48, 48, 58, 48, 48, 44};
        A0v = new byte[]{32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
        A0s = new UUID(72057594037932032L, -9223371306706625679L);
    }

    public C9159Yc() {
        this(0);
    }

    public C9159Yc(int i3) {
        this(new C9162Yf(), i3);
    }

    public C9159Yc(InterfaceC7807CF interfaceC7807CF, int i3) {
        this.A0K = -1L;
        this.A0M = C16907C.TIME_UNSET;
        this.A0G = C16907C.TIME_UNSET;
        this.A0H = C16907C.TIME_UNSET;
        this.A0F = -1L;
        this.A0J = -1L;
        this.A0E = C16907C.TIME_UNSET;
        this.A0d = interfaceC7807CF;
        this.A0d.A9E(new C9160Yd(this, null));
        this.A0o = (i3 & 1) == 0;
        this.A0e = new C7814CM();
        this.A0c = new SparseArray<>();
        this.A0k = new C8145I4(4);
        this.A0n = new C8145I4(ByteBuffer.allocate(4).putInt(-1).array());
        this.A0l = new C8145I4(4);
        this.A0i = new C8145I4(AbstractC8141I0.A03);
        this.A0h = new C8145I4(4);
        this.A0j = new C8145I4();
        this.A0m = new C8145I4();
        this.A0f = new C8145I4(8);
        this.A0g = new C8145I4();
    }

    private int A00(InterfaceC7790By interfaceC7790By, InterfaceC7801C9 interfaceC7801C9, int i3) throws InterruptedException, IOException {
        int bytesRead;
        int strippedBytesLeft = this.A0j.A04();
        if (strippedBytesLeft > 0) {
            bytesRead = Math.min(i3, strippedBytesLeft);
            interfaceC7801C9.AFv(this.A0j, bytesRead);
        } else {
            bytesRead = interfaceC7801C9.AFu(interfaceC7790By, i3, false);
        }
        this.A07 += bytesRead;
        this.A08 += bytesRead;
        return bytesRead;
    }

    private long A01(long j3) throws C7670A0 {
        if (this.A0M != C16907C.TIME_UNSET) {
            return AbstractC8161IK.A0F(j3, this.A0M, 1000L);
        }
        throw new C7670A0(A03(PsExtractor.PRIVATE_STREAM_1, 54, 18));
    }

    private InterfaceC7798C6 A02() {
        if (this.A0K == -1 || this.A0H == C16907C.TIME_UNSET || this.A0Q == null || this.A0Q.A02() == 0 || this.A0P == null || this.A0P.A02() != this.A0Q.A02()) {
            this.A0Q = null;
            this.A0P = null;
            return new C9171Yo(this.A0H);
        }
        int iA02 = this.A0Q.A02();
        int[] iArr = new int[iA02];
        long[] jArr = new long[iA02];
        long[] timesUs = new long[iA02];
        long[] jArr2 = new long[iA02];
        for (int i3 = 0; i3 < iA02; i3++) {
            jArr2[i3] = this.A0Q.A03(i3);
            jArr[i3] = this.A0K + this.A0P.A03(i3);
        }
        for (int i4 = 0; i4 < cuePointsSize; i4++) {
            int cuePointsSize = i4 + 1;
            iArr[i4] = (int) (jArr[cuePointsSize] - jArr[i4]);
            int cuePointsSize2 = i4 + 1;
            timesUs[i4] = jArr2[cuePointsSize2] - jArr2[i4];
        }
        int cuePointsSize3 = iA02 - 1;
        iArr[iA02 - 1] = (int) ((this.A0K + this.A0L) - jArr[cuePointsSize3]);
        timesUs[iA02 - 1] = this.A0H - jArr2[iA02 - 1];
        this.A0Q = null;
        this.A0P = null;
        return new C9176Yt(iArr, jArr, timesUs, jArr2);
    }

    private void A05() {
        this.A07 = 0;
        this.A08 = 0;
        this.A09 = 0;
        this.A0S = false;
        this.A0X = false;
        this.A0U = false;
        this.A0A = 0;
        this.A00 = (byte) 0;
        this.A0T = false;
        this.A0j.A0V();
    }

    private void A07(InterfaceC7790By interfaceC7790By, int i3) throws InterruptedException, IOException {
        if (this.A0k.A07() >= i3) {
            return;
        }
        if (this.A0k.A05() < i3) {
            C8145I4 c8145i4 = this.A0k;
            C8145I4 c8145i5 = this.A0k;
            String[] strArr = A0q;
            if (strArr[4].length() == strArr[1].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0q;
            strArr2[4] = "rT72M2ede8MzF7iNlXS";
            strArr2[1] = "ZGqx0ngevM9RicVUzOfV30c6jBNW";
            c8145i4.A0b(Arrays.copyOf(c8145i5.A00, Math.max(this.A0k.A00.length * 2, i3)), this.A0k.A07());
        }
        interfaceC7790By.readFully(this.A0k.A00, this.A0k.A07(), i3 - this.A0k.A07());
        this.A0k.A0X(i3);
    }

    private void A09(InterfaceC7790By interfaceC7790By, byte[] bArr, int i3) throws InterruptedException, IOException {
        int length = bArr.length + i3;
        int sizeWithPrefix = this.A0m.A05();
        if (sizeWithPrefix < length) {
            int sizeWithPrefix2 = length + i3;
            this.A0m.A00 = Arrays.copyOf(bArr, sizeWithPrefix2);
        } else {
            System.arraycopy(bArr, 0, this.A0m.A00, 0, bArr.length);
        }
        byte[] bArr2 = this.A0m.A00;
        int sizeWithPrefix3 = bArr.length;
        interfaceC7790By.readFully(bArr2, sizeWithPrefix3, i3);
        this.A0m.A0W(length);
    }

    private void A0A(InterfaceC7790By interfaceC7790By, byte[] bArr, int i3, int i4) throws InterruptedException, IOException {
        int iMin = Math.min(i4, this.A0j.A04());
        int pendingStrippedBytes = i4 - iMin;
        interfaceC7790By.readFully(bArr, i3 + iMin, pendingStrippedBytes);
        if (iMin > 0) {
            this.A0j.A0c(bArr, i3, iMin);
        }
        int pendingStrippedBytes2 = this.A07;
        this.A07 = pendingStrippedBytes2 + i4;
    }

    private void A0B(C7811CJ c7811cj, long j3) {
        if (c7811cj.A0X != null) {
            c7811cj.A0X.A03(c7811cj, j3);
        } else {
            if (A03(843, 11, 105).equals(c7811cj.A0Y)) {
                A0C(c7811cj, A03(33, 19, 28), 19, 1000L, A0x);
            } else if (A03(833, 10, 89).equals(c7811cj.A0Y)) {
                A0C(c7811cj, A03(14, 19, 1), 21, 10000L, A0v);
            }
            c7811cj.A0W.AFw(j3, this.A01, this.A08, 0, c7811cj.A0V);
        }
        this.A0V = true;
        A05();
    }

    private void A0C(C7811CJ c7811cj, String str, int i3, long j3, byte[] bArr) {
        A0D(this.A0m.A00, this.A0C, str, i3, j3, bArr);
        c7811cj.A0W.AFv(this.A0m, this.A0m.A07());
        this.A08 += this.A0m.A07();
    }

    public static void A0D(byte[] bArr, long j3, String str, int i3, long j4, byte[] bArr2) {
        byte[] timeCodeData;
        if (j3 == C16907C.TIME_UNSET) {
            timeCodeData = bArr2;
        } else {
            int i4 = (int) (j3 / 3600000000L);
            long j5 = j3 - (((long) (i4 * 3600)) * 1000000);
            int i5 = (int) (j5 / 60000000);
            int minutes = i5 * 60;
            long j6 = j5 - (((long) minutes) * 1000000);
            int lastValue = (int) (j6 / 1000000);
            int minutes2 = (int) ((j6 - (((long) lastValue) * 1000000)) / j4);
            timeCodeData = AbstractC8161IK.A0i(String.format(Locale.US, str, Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(lastValue), Integer.valueOf(minutes2)));
        }
        System.arraycopy(timeCodeData, 0, bArr, i3, bArr2.length);
    }

    private boolean A0E(C7796C4 c7796c4, long j3) {
        if (this.A0Y) {
            this.A0J = j3;
            c7796c4.A00 = this.A0F;
            this.A0Y = false;
            String[] strArr = A0q;
            if (strArr[5].charAt(3) != strArr[0].charAt(3)) {
                throw new RuntimeException();
            }
            A0q[3] = "3sMiiyikeABHc79KuFbt5PifQhbEMiPL";
            return true;
        }
        if (!this.A0a || this.A0J == -1) {
            return false;
        }
        c7796c4.A00 = this.A0J;
        this.A0J = -1L;
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:32:0x0102  */
    /* JADX WARN: Code duplicated, block: B:34:0x0111  */
    /* JADX WARN: Code duplicated, block: B:56:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:58:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:60:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:64:0x0201  */
    /* JADX WARN: Code duplicated, block: B:66:0x021b  */
    /* JADX WARN: Code duplicated, block: B:68:0x022b  */
    /* JADX WARN: Code duplicated, block: B:73:0x023f  */
    /* JADX WARN: Code duplicated, block: B:76:0x024e  */
    /* JADX WARN: Code duplicated, block: B:79:0x0266  */
    public static boolean A0F(String str) {
        String[] strArr;
        if (!A03(1006, 5, 52).equals(str) && !A03(1011, 5, 127).equals(str) && !A03(902, 7, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES).equals(str) && !A03(953, 14, 107).equals(str)) {
            String strA03 = A03(923, 15, 79);
            if (A0q[3].charAt(1) == 'J') {
                throw new RuntimeException();
            }
            A0q[7] = "GL4c1uFVryft0C0RqMAB4Zff6k4fBx";
            if (!strA03.equals(str) && !A03(909, 14, InterfaceC13347c3.d.b.INSTANCE_DESTROYED).equals(str) && !A03(938, 15, 4).equals(str) && !A03(967, 16, 70).equals(str) && !A03(983, 15, 57).equals(str) && !A03(998, 8, 47).equals(str)) {
                String[] strArr2 = A0q;
                if (strArr2[2].charAt(16) != strArr2[6].charAt(16)) {
                    if (!A03(154, 6, 28).equals(str)) {
                        strArr = A0q;
                        if (strArr[4].length() != strArr[1].length()) {
                            String[] strArr3 = A0q;
                            strArr3[2] = "7cKpE7xR7J3Aq7pNTLEDFNkVH25Zgbua";
                            strArr3[6] = "8CcZX4JJYq12yj73T9598uB0Y3yvkFOz";
                            if (!A03(181, 8, 30).equals(str)) {
                                if (!A03(74, 5, 88).equals(str) && !A03(128, 9, 41).equals(str) && !A03(137, 9, 83).equals(str) && !A03(79, 5, 52).equals(str) && !A03(116, 6, 93).equals(str) && !A03(173, 8, 116).equals(str) && !A03(84, 5, 33).equals(str) && !A03(89, 13, 34).equals(str) && !A03(102, 14, 16).equals(str) && !A03(122, 6, 49).equals(str) && !A03(146, 8, WebSocketProtocol.PAYLOAD_SHORT).equals(str)) {
                                    if (A0q[7].length() != 30) {
                                        A0q[7] = "hCOrDW1Xt9EUQRBJh4lIFcdmIau3uO";
                                        if (!A03(160, 13, 72).equals(str)) {
                                            if (!A03(843, 11, 105).equals(str) && !A03(833, 10, 89).equals(str)) {
                                                if (A0q[3].charAt(1) != 'J') {
                                                    String[] strArr4 = A0q;
                                                    strArr4[2] = "2Y1KYLFk3QhgHC6kTmmXwzPMLyCgOOml";
                                                    strArr4[6] = "5mhsWfLPzlfy0mrjTbURgRjZHxOWOUq3";
                                                    if (!A03(854, 8, 37).equals(str)) {
                                                        if (A03(823, 10, 94).equals(str) && !A03(815, 8, 88).equals(str)) {
                                                            return false;
                                                        }
                                                    }
                                                } else if (!A03(854, 8, 37).equals(str)) {
                                                    if (A03(823, 10, 94).equals(str)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        String[] strArr5 = A0q;
                                        strArr5[2] = "g5yfSR3lkhXiJ6bMTwygRkv9DkY9Awd9";
                                        strArr5[6] = "Ux785EUFU4U6vpERTZn7VKH4gfY9IFZT";
                                        if (!A03(160, 13, 72).equals(str)) {
                                            if (!A03(843, 11, 105).equals(str)) {
                                                if (A0q[3].charAt(1) != 'J') {
                                                    String[] strArr6 = A0q;
                                                    strArr6[2] = "2Y1KYLFk3QhgHC6kTmmXwzPMLyCgOOml";
                                                    strArr6[6] = "5mhsWfLPzlfy0mrjTbURgRjZHxOWOUq3";
                                                    if (!A03(854, 8, 37).equals(str)) {
                                                        if (A03(823, 10, 94).equals(str)) {
                                                        }
                                                    }
                                                } else if (!A03(854, 8, 37).equals(str)) {
                                                    if (A03(823, 10, 94).equals(str)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            A0q[3] = "57SEv8zsmKegk4FairLq34Nwn3RXRdHM";
                            if (!A03(181, 8, 25).equals(str)) {
                                if (!A03(74, 5, 88).equals(str)) {
                                    if (A0q[7].length() != 30) {
                                        A0q[7] = "hCOrDW1Xt9EUQRBJh4lIFcdmIau3uO";
                                        if (!A03(160, 13, 72).equals(str)) {
                                            if (!A03(843, 11, 105).equals(str)) {
                                                if (A0q[3].charAt(1) != 'J') {
                                                    String[] strArr7 = A0q;
                                                    strArr7[2] = "2Y1KYLFk3QhgHC6kTmmXwzPMLyCgOOml";
                                                    strArr7[6] = "5mhsWfLPzlfy0mrjTbURgRjZHxOWOUq3";
                                                    if (!A03(854, 8, 37).equals(str)) {
                                                        if (A03(823, 10, 94).equals(str)) {
                                                        }
                                                    }
                                                } else if (!A03(854, 8, 37).equals(str)) {
                                                    if (A03(823, 10, 94).equals(str)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        String[] strArr8 = A0q;
                                        strArr8[2] = "g5yfSR3lkhXiJ6bMTwygRkv9DkY9Awd9";
                                        strArr8[6] = "Ux785EUFU4U6vpERTZn7VKH4gfY9IFZT";
                                        if (!A03(160, 13, 72).equals(str)) {
                                            if (!A03(843, 11, 105).equals(str)) {
                                                if (A0q[3].charAt(1) != 'J') {
                                                    String[] strArr9 = A0q;
                                                    strArr9[2] = "2Y1KYLFk3QhgHC6kTmmXwzPMLyCgOOml";
                                                    strArr9[6] = "5mhsWfLPzlfy0mrjTbURgRjZHxOWOUq3";
                                                    if (!A03(854, 8, 37).equals(str)) {
                                                        if (A03(823, 10, 94).equals(str)) {
                                                        }
                                                    }
                                                } else if (!A03(854, 8, 37).equals(str)) {
                                                    if (A03(823, 10, 94).equals(str)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                } else {
                    A0q[7] = "K2qczMKmwV73mbRHKzDlVhU6QdsMH0";
                    if (!A03(154, 6, 28).equals(str)) {
                        strArr = A0q;
                        if (strArr[4].length() != strArr[1].length()) {
                            String[] strArr10 = A0q;
                            strArr10[2] = "7cKpE7xR7J3Aq7pNTLEDFNkVH25Zgbua";
                            strArr10[6] = "8CcZX4JJYq12yj73T9598uB0Y3yvkFOz";
                            if (!A03(181, 8, 30).equals(str)) {
                                if (!A03(74, 5, 88).equals(str)) {
                                    if (A0q[7].length() != 30) {
                                        A0q[7] = "hCOrDW1Xt9EUQRBJh4lIFcdmIau3uO";
                                        if (!A03(160, 13, 72).equals(str)) {
                                            if (!A03(843, 11, 105).equals(str)) {
                                                if (A0q[3].charAt(1) != 'J') {
                                                    String[] strArr11 = A0q;
                                                    strArr11[2] = "2Y1KYLFk3QhgHC6kTmmXwzPMLyCgOOml";
                                                    strArr11[6] = "5mhsWfLPzlfy0mrjTbURgRjZHxOWOUq3";
                                                    if (!A03(854, 8, 37).equals(str)) {
                                                        if (A03(823, 10, 94).equals(str)) {
                                                        }
                                                    }
                                                } else if (!A03(854, 8, 37).equals(str)) {
                                                    if (A03(823, 10, 94).equals(str)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        String[] strArr12 = A0q;
                                        strArr12[2] = "g5yfSR3lkhXiJ6bMTwygRkv9DkY9Awd9";
                                        strArr12[6] = "Ux785EUFU4U6vpERTZn7VKH4gfY9IFZT";
                                        if (!A03(160, 13, 72).equals(str)) {
                                            if (!A03(843, 11, 105).equals(str)) {
                                                if (A0q[3].charAt(1) != 'J') {
                                                    String[] strArr13 = A0q;
                                                    strArr13[2] = "2Y1KYLFk3QhgHC6kTmmXwzPMLyCgOOml";
                                                    strArr13[6] = "5mhsWfLPzlfy0mrjTbURgRjZHxOWOUq3";
                                                    if (!A03(854, 8, 37).equals(str)) {
                                                        if (A03(823, 10, 94).equals(str)) {
                                                        }
                                                    }
                                                } else if (!A03(854, 8, 37).equals(str)) {
                                                    if (A03(823, 10, 94).equals(str)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        } else {
                            A0q[3] = "57SEv8zsmKegk4FairLq34Nwn3RXRdHM";
                            if (!A03(181, 8, 25).equals(str)) {
                                if (!A03(74, 5, 88).equals(str)) {
                                    if (A0q[7].length() != 30) {
                                        A0q[7] = "hCOrDW1Xt9EUQRBJh4lIFcdmIau3uO";
                                        if (!A03(160, 13, 72).equals(str)) {
                                            if (!A03(843, 11, 105).equals(str)) {
                                                if (A0q[3].charAt(1) != 'J') {
                                                    String[] strArr14 = A0q;
                                                    strArr14[2] = "2Y1KYLFk3QhgHC6kTmmXwzPMLyCgOOml";
                                                    strArr14[6] = "5mhsWfLPzlfy0mrjTbURgRjZHxOWOUq3";
                                                    if (!A03(854, 8, 37).equals(str)) {
                                                        if (A03(823, 10, 94).equals(str)) {
                                                        }
                                                    }
                                                } else if (!A03(854, 8, 37).equals(str)) {
                                                    if (A03(823, 10, 94).equals(str)) {
                                                    }
                                                }
                                            }
                                        }
                                    } else {
                                        String[] strArr15 = A0q;
                                        strArr15[2] = "g5yfSR3lkhXiJ6bMTwygRkv9DkY9Awd9";
                                        strArr15[6] = "Ux785EUFU4U6vpERTZn7VKH4gfY9IFZT";
                                        if (!A03(160, 13, 72).equals(str)) {
                                            if (!A03(843, 11, 105).equals(str)) {
                                                if (A0q[3].charAt(1) != 'J') {
                                                    String[] strArr16 = A0q;
                                                    strArr16[2] = "2Y1KYLFk3QhgHC6kTmmXwzPMLyCgOOml";
                                                    strArr16[6] = "5mhsWfLPzlfy0mrjTbURgRjZHxOWOUq3";
                                                    if (!A03(854, 8, 37).equals(str)) {
                                                        if (A03(823, 10, 94).equals(str)) {
                                                        }
                                                    }
                                                } else if (!A03(854, 8, 37).equals(str)) {
                                                    if (A03(823, 10, 94).equals(str)) {
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return true;
    }

    public static int[] A0H(int[] iArr, int i3) {
        if (iArr == null) {
            return new int[i3];
        }
        int length = iArr.length;
        String[] strArr = A0q;
        if (strArr[4].length() == strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0q;
        strArr2[2] = "KGTULEZOhECvdgncTg0P5sR2NlniOyva";
        strArr2[6] = "LglDNYTdNlWs2NlpTSjFbJOzEAAFHyKn";
        if (length >= i3) {
            return iArr;
        }
        return new int[Math.max(iArr.length * 2, i3)];
    }

    public final void A0I(int i3) throws C7670A0 {
        switch (i3) {
            case 160:
                if (this.A04 != 2) {
                    return;
                }
                if (!this.A0W) {
                    this.A01 = 1 | this.A01;
                }
                A0B(this.A0c.get(this.A05), this.A0D);
                this.A04 = 0;
                return;
            case 174:
                if (A0F(this.A0O.A0Y)) {
                    this.A0O.A09(this.A0N, this.A0O.A0N);
                    this.A0c.put(this.A0O.A0N, this.A0O);
                }
                this.A0O = null;
                return;
            case 19899:
                if (this.A0B != -1 && this.A0I != -1) {
                    if (this.A0B != 475249515) {
                        return;
                    }
                    this.A0F = this.A0I;
                    return;
                }
                throw new C7670A0(A03(667, 50, 69));
            case 25152:
                if (!this.A0O.A0c) {
                    return;
                }
                if (this.A0O.A0V != null) {
                    this.A0O.A0U = new DrmInitData(new DrmInitData.SchemeData(AbstractC76469b.A05, A03(1024, 10, 78), this.A0O.A0V.A03));
                    return;
                }
                throw new C7670A0(A03(449, 55, 73));
            case 28032:
                if (!this.A0O.A0c || this.A0O.A0f == null) {
                    return;
                } else {
                    throw new C7670A0(A03(243, 53, 47));
                }
            case 357149030:
                if (this.A0M == C16907C.TIME_UNSET) {
                    this.A0M = 1000000L;
                }
                if (this.A0G == C16907C.TIME_UNSET) {
                    return;
                }
                this.A0H = A01(this.A0G);
                return;
            case 374648427:
                if (this.A0c.size() != 0) {
                    this.A0N.A5u();
                    return;
                }
                throw new C7670A0(A03(756, 26, 29));
            case 475249515:
                if (this.A0a) {
                    return;
                }
                this.A0N.AG8(A02());
                this.A0a = true;
                return;
            default:
                return;
        }
    }

    public final void A0J(int i3, double d3) {
        switch (i3) {
            case 181:
                this.A0O.A0O = (int) d3;
                break;
            case 17545:
                this.A0G = (long) d3;
                break;
            case 21969:
                this.A0O.A06 = (float) d3;
                break;
            case 21970:
                this.A0O.A07 = (float) d3;
                break;
            case 21971:
                this.A0O.A04 = (float) d3;
                break;
            case 21972:
                this.A0O.A05 = (float) d3;
                break;
            case 21973:
                this.A0O.A02 = (float) d3;
                break;
            case 21974:
                this.A0O.A03 = (float) d3;
                break;
            case 21975:
                this.A0O.A08 = (float) d3;
                break;
            case 21976:
                this.A0O.A09 = (float) d3;
                break;
            case 21977:
                this.A0O.A00 = (float) d3;
                break;
            case 21978:
                this.A0O.A01 = (float) d3;
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:109:0x0381  */
    /* JADX WARN: Code duplicated, block: B:133:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:134:0x0316 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x031c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x02c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x028d  */
    /* JADX WARN: Code duplicated, block: B:79:0x029b  */
    /* JADX WARN: Code duplicated, block: B:81:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:83:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:86:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:87:0x02d7  */
    public final void A0K(int i3, int lacing, InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        String[] strArr;
        int sampleIndex;
        int i4;
        boolean z2;
        int i5 = 0;
        int sampleIndex2 = 1;
        switch (i3) {
            case 161:
            case 163:
                if (this.A04 == 0) {
                    this.A05 = (int) this.A0e.A05(interfaceC7790By, false, true, 8);
                    this.A06 = this.A0e.A04();
                    this.A0C = C16907C.TIME_UNSET;
                    this.A04 = 1;
                    this.A0k.A0V();
                }
                C7811CJ c7811cj = this.A0c.get(this.A05);
                if (c7811cj == null) {
                    interfaceC7790By.AGq(lacing - this.A06);
                    this.A04 = 0;
                    return;
                }
                int i6 = this.A04;
                if (A0q[3].charAt(1) != 'J') {
                    String[] strArr2 = A0q;
                    strArr2[2] = "M8C3xfNgC7BEln7mT97Vuf0ErLxvQOKJ";
                    strArr2[6] = "TAtiqtuXAaJIrhLkTfPGbjwesQZeRf5r";
                    if (i6 == 1) {
                        A07(interfaceC7790By, 3);
                        int i7 = (this.A0k.A00[2] & 6) >> 1;
                        if (i7 == 0) {
                            this.A02 = 1;
                            this.A0b = A0H(this.A0b, 1);
                            this.A0b[0] = (lacing - this.A06) - 3;
                        } else if (i3 == 163) {
                            A07(interfaceC7790By, 4);
                            this.A02 = (this.A0k.A00[3] & 255) + 1;
                            this.A0b = A0H(this.A0b, this.A02);
                            if (i7 == 2) {
                                Arrays.fill(this.A0b, 0, this.A02, ((lacing - this.A06) - 4) / this.A02);
                            } else if (i7 != 1) {
                                if (i7 == 3) {
                                    int i8 = 0;
                                    int i9 = 4;
                                    int i10 = 0;
                                    while (true) {
                                        int i11 = this.A02 - sampleIndex2;
                                        String[] strArr3 = A0q;
                                        if (strArr3[4].length() == strArr3[1].length()) {
                                            throw new RuntimeException();
                                        }
                                        String[] strArr4 = A0q;
                                        strArr4[4] = "MQfWXGVG2KH52nZfmLE";
                                        strArr4[1] = "qeuRrtIg6ODYL4r1KEbQwHddDicF";
                                        if (i10 < i11) {
                                            this.A0b[i10] = i5;
                                            i9++;
                                            A07(interfaceC7790By, i9);
                                            if (this.A0k.A00[i9 - 1] != 0) {
                                                long j3 = 0;
                                                int i12 = 0;
                                                while (i12 < 8) {
                                                    int sampleIndex3 = sampleIndex2 << (7 - i12);
                                                    if ((this.A0k.A00[i9 - 1] & sampleIndex3) != 0) {
                                                        int i13 = i9 - 1;
                                                        i9 += i12;
                                                        A07(interfaceC7790By, i9);
                                                        int i14 = i13 + 1;
                                                        j3 = this.A0k.A00[i13] & 255 & (sampleIndex3 ^ (-1));
                                                        while (i14 < i9) {
                                                            int sampleIndex4 = i14 + 1;
                                                            j3 = (j3 << 8) | ((long) (this.A0k.A00[i14] & 255));
                                                            i14 = sampleIndex4;
                                                        }
                                                        if (i10 > 0) {
                                                            j3 -= (1 << ((i12 * 7) + 6)) - 1;
                                                        }
                                                        strArr = A0q;
                                                        if (strArr[2].charAt(16) != strArr[6].charAt(16)) {
                                                            String[] strArr5 = A0q;
                                                            strArr5[5] = "TvDgZIf9DA1SeorJXp0mfcls0ZdzUlz1";
                                                            strArr5[0] = "UbWgMjA05fRq1K8xl0ZmRkK7hQjnDzF1";
                                                            if (j3 >= -2147483648L) {
                                                                if (A0q[3].charAt(1) != 'J') {
                                                                    throw new RuntimeException();
                                                                }
                                                                String[] strArr6 = A0q;
                                                                strArr6[2] = "RdR8QrOy5TYsbF6bT9KDaIfUqENOfCsY";
                                                                strArr6[6] = "OykVGwHphLwsaZDZTyeZeGBzLv9hBUjA";
                                                                if (j3 <= 2147483647L) {
                                                                    sampleIndex = (int) j3;
                                                                    int[] iArr = this.A0b;
                                                                    if (i10 == 0) {
                                                                        sampleIndex += this.A0b[i10 - 1];
                                                                    }
                                                                    iArr[i10] = sampleIndex;
                                                                    i8 += this.A0b[i10];
                                                                    i10++;
                                                                    i5 = 0;
                                                                    sampleIndex2 = 1;
                                                                }
                                                            }
                                                        } else {
                                                            A0q[7] = "9rDRbhLgdj9JuYz7wQFdnMzx1GQn6n";
                                                            if (j3 >= -2147483648L) {
                                                                if (A0q[3].charAt(1) != 'J') {
                                                                    throw new RuntimeException();
                                                                }
                                                                String[] strArr7 = A0q;
                                                                strArr7[2] = "RdR8QrOy5TYsbF6bT9KDaIfUqENOfCsY";
                                                                strArr7[6] = "OykVGwHphLwsaZDZTyeZeGBzLv9hBUjA";
                                                                if (j3 <= 2147483647L) {
                                                                    sampleIndex = (int) j3;
                                                                    int[] iArr2 = this.A0b;
                                                                    if (i10 == 0) {
                                                                        sampleIndex += this.A0b[i10 - 1];
                                                                    }
                                                                    iArr2[i10] = sampleIndex;
                                                                    i8 += this.A0b[i10];
                                                                    i10++;
                                                                    i5 = 0;
                                                                    sampleIndex2 = 1;
                                                                }
                                                            }
                                                        }
                                                        throw new C7670A0(A03(396, 37, 39));
                                                    }
                                                    i12++;
                                                    sampleIndex2 = 1;
                                                }
                                                strArr = A0q;
                                                if (strArr[2].charAt(16) != strArr[6].charAt(16)) {
                                                    String[] strArr8 = A0q;
                                                    strArr8[5] = "TvDgZIf9DA1SeorJXp0mfcls0ZdzUlz1";
                                                    strArr8[0] = "UbWgMjA05fRq1K8xl0ZmRkK7hQjnDzF1";
                                                    if (j3 >= -2147483648L) {
                                                        if (A0q[3].charAt(1) != 'J') {
                                                            throw new RuntimeException();
                                                        }
                                                        String[] strArr9 = A0q;
                                                        strArr9[2] = "RdR8QrOy5TYsbF6bT9KDaIfUqENOfCsY";
                                                        strArr9[6] = "OykVGwHphLwsaZDZTyeZeGBzLv9hBUjA";
                                                        if (j3 <= 2147483647L) {
                                                            sampleIndex = (int) j3;
                                                            int[] iArr3 = this.A0b;
                                                            if (i10 == 0) {
                                                                sampleIndex += this.A0b[i10 - 1];
                                                            }
                                                            iArr3[i10] = sampleIndex;
                                                            i8 += this.A0b[i10];
                                                            i10++;
                                                            i5 = 0;
                                                            sampleIndex2 = 1;
                                                        }
                                                    }
                                                } else {
                                                    A0q[7] = "9rDRbhLgdj9JuYz7wQFdnMzx1GQn6n";
                                                    if (j3 >= -2147483648L) {
                                                        if (A0q[3].charAt(1) != 'J') {
                                                            throw new RuntimeException();
                                                        }
                                                        String[] strArr10 = A0q;
                                                        strArr10[2] = "RdR8QrOy5TYsbF6bT9KDaIfUqENOfCsY";
                                                        strArr10[6] = "OykVGwHphLwsaZDZTyeZeGBzLv9hBUjA";
                                                        if (j3 <= 2147483647L) {
                                                            sampleIndex = (int) j3;
                                                            int[] iArr4 = this.A0b;
                                                            if (i10 == 0) {
                                                                sampleIndex += this.A0b[i10 - 1];
                                                            }
                                                            iArr4[i10] = sampleIndex;
                                                            i8 += this.A0b[i10];
                                                            i10++;
                                                            i5 = 0;
                                                            sampleIndex2 = 1;
                                                        }
                                                    }
                                                }
                                                throw new C7670A0(A03(396, 37, 39));
                                            }
                                            throw new C7670A0(A03(782, 33, 82));
                                        }
                                        int[] iArr5 = this.A0b;
                                        int i15 = this.A02 - 1;
                                        int lacing2 = (lacing - this.A06) - i9;
                                        String[] strArr11 = A0q;
                                        if (strArr11[5].charAt(3) == strArr11[0].charAt(3)) {
                                            String[] strArr12 = A0q;
                                            strArr12[5] = "oIKgVgnUIz37d8pGe3wSnmhGfIVOz94k";
                                            strArr12[0] = "yVugaSbmWBfkDrjvTkcEi0wv2ti8RFPs";
                                            iArr5[i15] = lacing2 - i8;
                                        }
                                    }
                                } else {
                                    throw new C7670A0(A03(877, 25, 65) + i7);
                                }
                            } else {
                                int byteValue = 0;
                                int i16 = 4;
                                for (int i17 = 0; i17 < this.A02 - 1; i17++) {
                                    this.A0b[i17] = 0;
                                    do {
                                        i16++;
                                        A07(interfaceC7790By, i16);
                                        i4 = this.A0k.A00[i16 - 1] & 255;
                                        int[] iArr6 = this.A0b;
                                        iArr6[i17] = iArr6[i17] + i4;
                                    } while (i4 == 255);
                                    int[] iArr7 = this.A0b;
                                    if (A0q[7].length() != 30) {
                                        throw new RuntimeException();
                                    }
                                    A0q[7] = "dX5RLaDk9a8QoBSZoba0Fx5WU6iQDF";
                                    byteValue += iArr7[i17];
                                }
                                this.A0b[this.A02 - 1] = ((lacing - this.A06) - i16) - byteValue;
                            }
                        } else {
                            throw new C7670A0(A03(LevelPlayAdError.ERROR_CODE_LOAD_WHILE_SHOW, 38, 70));
                        }
                        this.A0D = this.A0E + A01((this.A0k.A00[0] << 8) | (this.A0k.A00[1] & 255));
                        boolean z3 = (this.A0k.A00[2] & 8) == 8;
                        if (c7811cj.A0Q == 2) {
                            z2 = true;
                        } else {
                            if (i3 == 163) {
                                byte[] bArr = this.A0k.A00;
                                String[] strArr13 = A0q;
                                if (strArr13[2].charAt(16) != strArr13[6].charAt(16)) {
                                    throw new RuntimeException();
                                }
                                A0q[7] = "mTJD45wEFWeykLuF1tHcpapHce5gGu";
                                if ((bArr[2] & 128) == 128) {
                                    z2 = true;
                                }
                            }
                            z2 = false;
                        }
                        this.A01 = (z2 ? 1 : 0) | (z3 ? Integer.MIN_VALUE : 0);
                        this.A04 = 2;
                        this.A03 = 0;
                    }
                    if (i3 == 163) {
                        while (this.A03 < this.A02) {
                            A08(interfaceC7790By, c7811cj, this.A0b[this.A03]);
                            A0B(c7811cj, this.A0D + ((long) ((this.A03 * c7811cj.A0F) / 1000)));
                            this.A03++;
                        }
                        this.A04 = 0;
                        return;
                    }
                    A08(interfaceC7790By, c7811cj, this.A0b[0]);
                    return;
                }
                throw new RuntimeException();
            case 16981:
                this.A0O.A0f = new byte[lacing];
                interfaceC7790By.readFully(this.A0O.A0f, 0, lacing);
                return;
            case 18402:
                byte[] bArr2 = new byte[lacing];
                interfaceC7790By.readFully(bArr2, 0, lacing);
                this.A0O.A0V = new C7800C8(1, bArr2, 0, 0);
                return;
            case 21419:
                C8145I4 c8145i4 = this.A0l;
                String[] strArr14 = A0q;
                if (strArr14[5].charAt(3) == strArr14[0].charAt(3)) {
                    A0q[3] = "VNV5ZjCLoHGO91ld0HAXM6ewiX5wkEXL";
                    Arrays.fill(c8145i4.A00, (byte) 0);
                    interfaceC7790By.readFully(this.A0l.A00, 4 - lacing, lacing);
                    this.A0l.A0Y(0);
                    this.A0B = (int) this.A0l.A0M();
                    return;
                }
                break;
            case 25506:
                this.A0O.A0d = new byte[lacing];
                interfaceC7790By.readFully(this.A0O.A0d, 0, lacing);
                return;
            case 30322:
                this.A0O.A0e = new byte[lacing];
                interfaceC7790By.readFully(this.A0O.A0e, 0, lacing);
                return;
            default:
                throw new C7670A0(A03(862, 15, 63) + i3);
        }
        throw new RuntimeException();
    }

    public final void A0L(int i3, long j3) throws C7670A0 {
        String strA03 = A03(0, 14, 36);
        switch (i3) {
            case 131:
                this.A0O.A0Q = (int) j3;
                return;
            case 136:
                this.A0O.A0Z = j3 == 1;
                return;
            case 155:
                this.A0C = A01(j3);
                return;
            case 159:
                C7811CJ c7811cj = this.A0O;
                String[] strArr = A0q;
                if (strArr[4].length() != strArr[1].length()) {
                    String[] strArr2 = A0q;
                    strArr2[5] = "i9uguL91zJnK2yVYCyHqAB59vxZFjl2P";
                    strArr2[0] = "fGsgm4Hoe7bESI0hQ7ztbHh2GgFDcRlr";
                    c7811cj.A0B = (int) j3;
                    return;
                }
                break;
            case 176:
                C7811CJ c7811cj2 = this.A0O;
                int i4 = (int) j3;
                String[] strArr3 = A0q;
                if (strArr3[2].charAt(16) == strArr3[6].charAt(16)) {
                    String[] strArr4 = A0q;
                    strArr4[4] = "W80lq1iXH9TjQZFEMfH";
                    strArr4[1] = "1TwlxhYaNWr6kTom4YkUw4A2VhQH";
                    c7811cj2.A0R = i4;
                    return;
                }
                break;
            case 179:
                this.A0Q.A04(A01(j3));
                return;
            case 186:
                this.A0O.A0J = (int) j3;
                return;
            case 215:
                this.A0O.A0N = (int) j3;
                return;
            case 231:
                long jA01 = A01(j3);
                String[] strArr5 = A0q;
                if (strArr5[5].charAt(3) != strArr5[0].charAt(3)) {
                    A0q[3] = "01bhmw6SIf50qa1UvEULm1xpTobjuZdK";
                    this.A0E = jA01;
                    return;
                } else {
                    String[] strArr6 = A0q;
                    strArr6[5] = "zc5gYpUx9kUe1cbXfien411w3j0Oc62D";
                    strArr6[0] = "7oEgI3j4aZ7oW1BIigIE5Jd90ipFBRir";
                    this.A0E = jA01;
                    return;
                }
            case 241:
                if (this.A0Z) {
                    return;
                }
                this.A0P.A04(j3);
                this.A0Z = true;
                return;
            case 251:
                this.A0W = true;
                return;
            case 16980:
                if (j3 == 3) {
                    return;
                } else {
                    throw new C7670A0(A03(296, 16, 65) + j3 + strA03);
                }
            case 17029:
                if (j3 >= 1 && j3 <= 2) {
                    return;
                } else {
                    throw new C7670A0(A03(377, 19, 42) + j3 + strA03);
                }
            case 17143:
                if (j3 == 1) {
                    return;
                } else {
                    throw new C7670A0(A03(433, 16, 50) + j3 + strA03);
                }
            case 18401:
                if (j3 == 5) {
                    return;
                } else {
                    throw new C7670A0(A03(312, 15, 83) + j3 + strA03);
                }
            case 18408:
                String[] strArr7 = A0q;
                if (strArr7[4].length() != strArr7[1].length()) {
                    A0q[3] = "Wv4RFKmG8mcGFxh8unEsyyCM2rxpQxvN";
                    if (j3 == 1) {
                        return;
                    }
                } else if (j3 == 1) {
                    return;
                }
                throw new C7670A0(A03(52, 22, 77) + j3 + strA03);
            case 20529:
                if (j3 == 0) {
                    return;
                } else {
                    throw new C7670A0(A03(327, 21, 71) + j3 + strA03);
                }
            case 20530:
                if (j3 == 1) {
                    return;
                } else {
                    throw new C7670A0(A03(348, 21, 42) + j3 + strA03);
                }
            case 21420:
                this.A0I = this.A0K + j3;
                return;
            case 21432:
                int layout = (int) j3;
                switch (layout) {
                    case 0:
                        this.A0O.A0P = 0;
                        return;
                    case 1:
                        this.A0O.A0P = 2;
                        return;
                    case 3:
                        this.A0O.A0P = 1;
                        return;
                    case 15:
                        this.A0O.A0P = 3;
                        return;
                    default:
                        return;
                }
            case 21680:
                this.A0O.A0I = (int) j3;
                return;
            case 21682:
                this.A0O.A0H = (int) j3;
                return;
            case 21690:
                this.A0O.A0G = (int) j3;
                return;
            case 21930:
                this.A0O.A0a = j3 == 1;
                return;
            case 21945:
                switch ((int) j3) {
                    case 1:
                        this.A0O.A0C = 2;
                        return;
                    case 2:
                        this.A0O.A0C = 1;
                        return;
                    default:
                        return;
                }
            case 21946:
                switch ((int) j3) {
                    case 1:
                    case 6:
                    case 7:
                        C7811CJ c7811cj3 = this.A0O;
                        if (A0q[7].length() == 30) {
                            A0q[3] = "o21GLcMPNJMcED1O2vXu5w77jIlJ8guS";
                            c7811cj3.A0E = 3;
                            return;
                        }
                        break;
                    case 16:
                        C7811CJ c7811cj4 = this.A0O;
                        if (A0q[7].length() != 30) {
                            A0q[7] = "mXidLWW1i3yrNrPwlFzzUTQJav29FK";
                            c7811cj4.A0E = 6;
                            return;
                        } else {
                            A0q[7] = "3moLrrg0xEs1nAkmqBQAqsfn8DUGij";
                            c7811cj4.A0E = 6;
                            return;
                        }
                    case 18:
                        this.A0O.A0E = 7;
                        return;
                    default:
                        return;
                }
                break;
            case 21947:
                this.A0O.A0b = true;
                switch ((int) j3) {
                    case 1:
                        C7811CJ c7811cj5 = this.A0O;
                        String[] strArr8 = A0q;
                        if (strArr8[4].length() != strArr8[1].length()) {
                            A0q[7] = "vpjfNkBO6dSnn0S8dhvELD276wtN1F";
                            c7811cj5.A0D = 1;
                            return;
                        } else {
                            A0q[7] = "pQF6ELdXf0Obpj4fRq0XGpi3v3f9Nm";
                            c7811cj5.A0D = 1;
                            return;
                        }
                    case 2:
                    case 3:
                    case 8:
                    default:
                        return;
                    case 4:
                    case 5:
                    case 6:
                    case 7:
                        C7811CJ c7811cj6 = this.A0O;
                        if (A0q[7].length() == 30) {
                            A0q[3] = "JSeo3PWHalgHTbM2IhwBsXhqeEuSwt71";
                            c7811cj6.A0D = 2;
                            return;
                        }
                        break;
                    case 9:
                        this.A0O.A0D = 6;
                        return;
                }
                break;
            case 21948:
                this.A0O.A0K = (int) j3;
                return;
            case 21949:
                this.A0O.A0L = (int) j3;
                return;
            case 22186:
                this.A0O.A0S = j3;
                return;
            case 22203:
                this.A0O.A0T = j3;
                return;
            case 25188:
                this.A0O.A0A = (int) j3;
                return;
            case 2352003:
                this.A0O.A0F = (int) j3;
                return;
            case 2807729:
                this.A0M = j3;
                return;
            default:
                return;
        }
        throw new RuntimeException();
    }

    public final void A0M(int i3, long j3, long j4) throws C7670A0 {
        switch (i3) {
            case 160:
                this.A0W = false;
                return;
            case 174:
                this.A0O = new C7811CJ(null);
                return;
            case 187:
                this.A0Z = false;
                return;
            case 19899:
                this.A0B = -1;
                this.A0I = -1L;
                return;
            case 20533:
                this.A0O.A0c = true;
                return;
            case 21968:
                this.A0O.A0b = true;
                return;
            case 25152:
            default:
                return;
            case 408125543:
                if (this.A0K == -1 || this.A0K == j3) {
                    this.A0K = j3;
                    this.A0L = j4;
                    return;
                }
                throw new C7670A0(A03(717, 39, 35));
            case 475249515:
                this.A0Q = new C8135Hu();
                this.A0P = new C8135Hu();
                return;
            case 524531317:
                if (this.A0a) {
                    return;
                }
                if (this.A0o && this.A0F != -1) {
                    this.A0Y = true;
                    return;
                } else {
                    this.A0N.AG8(new C9171Yo(this.A0H));
                    this.A0a = true;
                    return;
                }
        }
    }

    public final void A0N(int i3, String str) throws C7670A0 {
        switch (i3) {
            case TsExtractor.TS_STREAM_TYPE_SPLICE_INFO /* 134 */:
                this.A0O.A0Y = str;
                return;
            case 17026:
                if (A03(IronSourceError.ERROR_RV_LOAD_UNEXPECTED_CALLBACK, 4, 120).equals(str) || A03(C14244x8.f104567l, 8, 120).equals(str)) {
                    return;
                } else {
                    throw new C7670A0(A03(369, 8, 3) + str + A03(0, 14, 36));
                }
            case 2274716:
                this.A0O.A0g = str;
                return;
            default:
                return;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A0N = interfaceC7791Bz;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        this.A0V = false;
        boolean zAEm = true;
        while (zAEm && !this.A0V) {
            zAEm = this.A0d.AEm(interfaceC7790By);
            if (zAEm && A0E(c7796c4, interfaceC7790By.A86())) {
                if (A0q[3].charAt(1) == 'J') {
                    throw new RuntimeException();
                }
                String[] strArr = A0q;
                strArr[2] = "se170HPsCtciHjkeTQyW7DT5ObsxAmwx";
                strArr[6] = "URe0kLdIOILeikJhTJE89Pmrza1tWgxy";
                return 1;
            }
        }
        if (zAEm) {
            return 0;
        }
        int i3 = 0;
        while (true) {
            SparseArray<C7811CJ> sparseArray = this.A0c;
            String[] strArr2 = A0q;
            String str = strArr2[4];
            String str2 = strArr2[1];
            int length = str.length();
            int i4 = str2.length();
            if (length == i4) {
                throw new RuntimeException();
            }
            String[] strArr3 = A0q;
            strArr3[2] = "BBxvBeLNC3LYTmo5ThGzIX5hnTuY03sZ";
            strArr3[6] = "mExXYWe8H7ZKtLInTkLjkcCrXDoIOUkG";
            int i5 = sparseArray.size();
            if (i3 < i5) {
                this.A0c.valueAt(i3).A07();
                i3++;
            } else {
                return -1;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        this.A0E = C16907C.TIME_UNSET;
        this.A04 = 0;
        this.A0d.reset();
        this.A0e.A06();
        A05();
        for (int i3 = 0; i3 < i; i3++) {
            this.A0c.valueAt(i3).A08();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        return new C7813CL().A01(interfaceC7790By);
    }
}
