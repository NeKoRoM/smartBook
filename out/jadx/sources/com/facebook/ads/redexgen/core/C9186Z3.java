package com.facebook.ads.redexgen.core;

import android.media.AudioAttributes;
import android.media.AudioFormat;
import android.media.AudioTrack;
import android.os.ConditionVariable;
import android.os.SystemClock;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Z3 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9186Z3 implements InterfaceC7725At {
    public static boolean A0p;
    public static boolean A0q;
    public static byte[] A0r;
    public static String[] A0s = {"t4Cm734G1ZBoSBzvfJuYh", "Dmy7gQRb9w8", "l4mYs0AOLGPZCQ2ag", "2Zh3YzuvljTLmHNyZBM74", "UUZ6L1FPfPRElr6W9S6mi", "GbPTI", "DRH4d", "cvuwXH0lqzE"};
    public float A00;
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
    public int A0C;
    public int A0D;
    public long A0E;
    public long A0F;
    public long A0G;
    public long A0H;
    public long A0I;
    public long A0J;
    public long A0K;
    public long A0L;
    public AudioTrack A0M;
    public AudioTrack A0N;
    public C7672A2 A0O;
    public C7672A2 A0P;
    public C7704AY A0Q;
    public InterfaceC7723Ar A0R;
    public ByteBuffer A0S;
    public ByteBuffer A0T;
    public ByteBuffer A0U;
    public boolean A0V;
    public boolean A0W;
    public boolean A0X;
    public boolean A0Y;
    public boolean A0Z;
    public boolean A0a;
    public boolean A0b;
    public byte[] A0c;
    public InterfaceC7712Ag[] A0d;
    public ByteBuffer[] A0e;
    public final ConditionVariable A0f;
    public final C7705AZ A0g;
    public final C7731Az A0h;
    public final C9189Z6 A0i;
    public final InterfaceC7734B2 A0j;
    public final C9180Yx A0k;
    public final ArrayDeque<C7736B4> A0l;
    public final boolean A0m;
    public final InterfaceC7712Ag[] A0n;
    public final InterfaceC7712Ag[] A0o;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 10 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private AudioTrack A0F(int i3) {
        return new AudioTrack(3, 4000, 4, 2, 2, 0, i3);
    }

    public static String A0I(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0r, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 40);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0O() {
        A0r = new byte[]{76, 64, 7, Ascii.f52489SI, Ascii.DC4, 64, 5, 49, 32, 45, 43, Ascii.DLE, 54, 37, 39, 47, 73, 100, 126, 110, 98, 99, 121, 100, 99, 120, 100, 121, 116, 45, 105, 104, 121, 104, 110, 121, 104, 105, 45, 86, 104, 117, 125, 104, 110, 121, 104, 105, 45, 33, 57, 38, 43, 38, 46, 47, Ascii.CAN, Ascii.f52490SO, Ascii.CAN, 9, 9, Ascii.DC4, 19, Ascii.SUB, 93, Ascii.f52490SO, 9, Ascii.f52483FS, 17, 17, Ascii.CAN, Ascii.f52481EM, 93, Ascii.f52483FS, 8, Ascii.f52481EM, Ascii.DC4, Ascii.DC2, 93, 9, Ascii.f52489SI, Ascii.f52483FS, Ascii.f52488RS, Ascii.SYN, 47, Ascii.DC4, Ascii.f52492US, 2, 10, Ascii.f52492US, Ascii.f52481EM, Ascii.f52490SO, Ascii.f52492US, Ascii.f52488RS, 90, Ascii.ESC, Ascii.f52489SI, Ascii.f52488RS, 19, Ascii.NAK, 90, Ascii.f52492US, Ascii.DC4, Ascii.f52481EM, Ascii.NAK, Ascii.f52488RS, 19, Ascii.DC4, Ascii.f52484GS, 64, 90, 61, 6, Ascii.ESC, Ascii.f52484GS, Ascii.CAN, Ascii.CAN, 7, Ascii.SUB, Ascii.f52483FS, Ascii.f52480CR, Ascii.f52482FF, 72, Ascii.f52493VT, 0, 9, 6, 6, Ascii.f52480CR, 4, 72, Ascii.f52493VT, 7, Ascii.f52484GS, 6, Ascii.f52483FS, 82, 72, 98, Ascii.f52488RS, Ascii.ETB, Ascii.f52493VT, Ascii.f52482FF, Ascii.f52484GS, 10, 91, 72, 90, 72};
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01c4, code lost:
    
        if (r10.A08 != 6) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01c6, code lost:
    
        r10.A02 = com.mbridge.msdk.playercommon.exoplayer2.upstream.cache.CacheDataSink.DEFAULT_BUFFER_SIZE;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01ce, code lost:
    
        if (r10.A08 != 7) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01d0, code lost:
    
        r10.A02 = 49152;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01d6, code lost:
    
        r10.A02 = 294912;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0171, code lost:
    
        if (r14 != 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0173, code lost:
    
        r10.A02 = r14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0175, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0182, code lost:
    
        if (r14 != 0) goto L86;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0187, code lost:
    
        if (r10.A0X == false) goto L97;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0189, code lost:
    
        r2 = android.media.AudioTrack.getMinBufferSize(r13, r5, r10.A08);
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0190, code lost:
    
        if (r2 == (-2)) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0192, code lost:
    
        com.facebook.ads.redexgen.core.AbstractC8120Hf.A04(r4);
        r10.A02 = com.facebook.ads.redexgen.core.AbstractC8161IK.A06(r2 * 4, ((int) A07(250000)) * r10.A09, (int) java.lang.Math.max(r2, A07(750000) * ((long) r10.A09)));
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01ba, code lost:
    
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x01bf, code lost:
    
        if (r10.A08 == 5) goto L101;
     */
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 18 out of bounds for length 18
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A4l(int i3, int i4, int i5, int i6, int[] iArr, int i7, int i8) throws C7721Ap {
        int i9;
        boolean z2;
        int iA05;
        boolean zA4m = false;
        this.A06 = i5;
        this.A0X = AbstractC8161IK.A0c(i3);
        this.A0a = this.A0m && A9P(1073741824) && AbstractC8161IK.A0b(i3);
        if (this.A0X) {
            this.A0B = AbstractC8161IK.A05(i3, i4);
        }
        int iA7w = i3;
        boolean z3 = this.A0X && i3 != 4;
        this.A0V = z3 && !this.A0a;
        if (z3) {
            this.A0k.A00(i7, i8);
            this.A0i.A00(iArr);
            for (InterfaceC7712Ag interfaceC7712Ag : A0V()) {
                try {
                    zA4m |= interfaceC7712Ag.A4m(i5, i4, iA7w);
                    if (interfaceC7712Ag.A9L()) {
                        i4 = interfaceC7712Ag.A7v();
                        i5 = interfaceC7712Ag.A7x();
                        iA7w = interfaceC7712Ag.A7w();
                    }
                } catch (C7711Af e3) {
                    throw new C7721Ap(e3);
                }
            }
        }
        switch (i4) {
            case 1:
                i9 = 4;
                break;
            case 2:
                i9 = 12;
                break;
            case 3:
                i9 = 28;
                break;
            case 4:
                i9 = 204;
                break;
            case 5:
                i9 = 220;
                break;
            case 6:
                i9 = 252;
                break;
            case 7:
                i9 = 1276;
                break;
            case 8:
                i9 = AbstractC76469b.A01;
                break;
            default:
                throw new C7721Ap(A0I(InterfaceC13347c3.d.b.f99518i, 27, 64) + i4);
        }
        if (AbstractC8161IK.A02 <= 23 && A0I(139, 6, 80).equals(AbstractC8161IK.A03) && A0I(49, 6, 71).equals(AbstractC8161IK.A05)) {
            switch (i4) {
                case 3:
                case 5:
                    i9 = 252;
                    break;
                case 7:
                    i9 = AbstractC76469b.A01;
                    break;
            }
        }
        if (AbstractC8161IK.A02 > 25 || !A0I(145, 4, 21).equals(AbstractC8161IK.A03) || this.A0X) {
            z2 = true;
        } else {
            z2 = true;
            if (i4 == 1) {
                i9 = 12;
            }
        }
        if (!zA4m && A0U() && this.A08 == iA7w && this.A0A == i5 && this.A07 == i9) {
            return;
        }
        reset();
        this.A0Z = z3;
        this.A0A = i5;
        this.A07 = i9;
        this.A08 = iA7w;
        if (this.A0X) {
            int i10 = this.A08;
            String[] strArr = A0s;
            if (strArr[2].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[1] = "9YKTVCpZWk4";
            strArr2[7] = "EYNy9aE7j1F";
            iA05 = AbstractC8161IK.A05(i10, i4);
        } else {
            iA05 = -1;
        }
        this.A09 = iA05;
        String[] strArr3 = A0s;
        if (strArr3[3].length() != strArr3[4].length()) {
            String[] strArr4 = A0s;
            strArr4[1] = "N3tP4qzYzy6";
            strArr4[7] = "Nd4Agad9zFS";
        } else {
            String[] strArr5 = A0s;
            strArr5[2] = "EUcc0rQhStoAQ0tZQ";
            strArr5[0] = "FT6D3MKFXjDdBIgoRTe3w";
        }
    }

    static {
        A0O();
        A0p = false;
        A0q = false;
    }

    public C9186Z3(C7705AZ c7705az, InterfaceC7734B2 interfaceC7734B2, boolean z2) {
        this.A0g = c7705az;
        this.A0j = (InterfaceC7734B2) AbstractC8120Hf.A01(interfaceC7734B2);
        this.A0m = z2;
        this.A0f = new ConditionVariable(true);
        this.A0h = new C7731Az(new C9187Z4(this, null));
        this.A0i = new C9189Z6();
        this.A0k = new C9180Yx();
        ArrayList arrayList = new ArrayList();
        Collections.addAll(arrayList, new C9183Z0(), this.A0i, this.A0k);
        Collections.addAll(arrayList, interfaceC7734B2.A6S());
        this.A0o = (InterfaceC7712Ag[]) arrayList.toArray(new InterfaceC7712Ag[arrayList.size()]);
        this.A0n = new InterfaceC7712Ag[]{new C9185Z2()};
        this.A00 = 1.0f;
        this.A0D = 0;
        this.A0Q = C7704AY.A04;
        this.A01 = 0;
        this.A0P = C7672A2.A05;
        this.A04 = -1;
        this.A0d = new InterfaceC7712Ag[0];
        this.A0e = new ByteBuffer[0];
        this.A0l = new ArrayDeque<>();
    }

    public C9186Z3(C7705AZ c7705az, InterfaceC7712Ag[] interfaceC7712AgArr) {
        this(c7705az, interfaceC7712AgArr, false);
    }

    public C9186Z3(C7705AZ c7705az, InterfaceC7712Ag[] interfaceC7712AgArr, boolean z2) {
        this(c7705az, new C9188Z5(interfaceC7712AgArr), z2);
    }

    public static int A00(int i3, ByteBuffer byteBuffer) {
        if (i3 == 7 || i3 == 8) {
            return AbstractC7738B6.A00(byteBuffer);
        }
        if (i3 == 5) {
            return AbstractC7701AV.A00();
        }
        if (i3 == 6) {
            return AbstractC7701AV.A03(byteBuffer);
        }
        if (i3 == 14) {
            int iA02 = AbstractC7701AV.A02(byteBuffer);
            if (iA02 == -1) {
                return 0;
            }
            int syncframeOffset = AbstractC7701AV.A04(byteBuffer, iA02);
            return syncframeOffset * 16;
        }
        throw new IllegalStateException(A0I(84, 27, 82) + i3);
    }

    public static int A01(AudioTrack audioTrack, ByteBuffer byteBuffer, int i3) {
        return audioTrack.write(byteBuffer, i3, 1);
    }

    private int A02(AudioTrack audioTrack, ByteBuffer byteBuffer, int i3, long j3) {
        if (this.A0S == null) {
            this.A0S = ByteBuffer.allocate(16);
            this.A0S.order(ByteOrder.BIG_ENDIAN);
            this.A0S.putInt(1431633921);
        }
        if (this.A03 == 0) {
            this.A0S.putInt(4, i3);
            this.A0S.putLong(8, 1000 * j3);
            this.A0S.position(0);
            this.A03 = i3;
        }
        int result = this.A0S.remaining();
        if (result > 0) {
            int iWrite = audioTrack.write(this.A0S, result, 1);
            if (iWrite < 0) {
                this.A03 = 0;
                String[] strArr = A0s;
                String str = strArr[5];
                String str2 = strArr[6];
                int length = str.length();
                int avSyncHeaderBytesRemaining = str2.length();
                if (length != avSyncHeaderBytesRemaining) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0s;
                strArr2[2] = "wdvofg3jRCjWXCeFa";
                strArr2[0] = "UgNyGUdkLeiqvUWu5ibBo";
                return iWrite;
            }
            if (iWrite < result) {
                return 0;
            }
        }
        int iA01 = A01(audioTrack, byteBuffer, i3);
        if (iA01 < 0) {
            this.A03 = 0;
            return iA01;
        }
        int avSyncHeaderBytesRemaining2 = this.A03;
        this.A03 = avSyncHeaderBytesRemaining2 - iA01;
        return iA01;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A03() {
        if (!this.A0X) {
            return this.A0I;
        }
        long j3 = this.A0J;
        int i3 = this.A0B;
        String[] strArr = A0s;
        if (strArr[3].length() != strArr[4].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[3] = "MPJfaYuGd4augtfmCZOH8";
        strArr2[4] = "0BEM3uVvtYbq56GldupHk";
        return j3 / ((long) i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long A04() {
        return this.A0X ? this.A0L / ((long) this.A09) : this.A0K;
    }

    private long A05(long j3) {
        return A08(this.A0j.A8O()) + j3;
    }

    private long A06(long j3) {
        C7736B4 c7736b4Remove = null;
        while (!this.A0l.isEmpty()) {
            C7736B4 checkpoint = this.A0l.getFirst();
            if (j3 < checkpoint.A01) {
                break;
            }
            c7736b4Remove = this.A0l.remove();
        }
        if (c7736b4Remove != null) {
            this.A0P = c7736b4Remove.A02;
            this.A0G = c7736b4Remove.A01;
            this.A0F = c7736b4Remove.A00 - this.A0H;
        }
        if (this.A0P.A01 == 1.0f) {
            return (this.A0F + j3) - this.A0G;
        }
        if (this.A0l.isEmpty()) {
            return this.A0F + this.A0j.A7m(j3 - this.A0G);
        }
        return this.A0F + AbstractC8161IK.A0C(j3 - this.A0G, this.A0P.A01);
    }

    private long A07(long j3) {
        return (((long) this.A0A) * j3) / 1000000;
    }

    private long A08(long j3) {
        return (1000000 * j3) / ((long) this.A0A);
    }

    private long A09(long j3) {
        return (1000000 * j3) / ((long) this.A06);
    }

    private AudioTrack A0D() {
        AudioAttributes audioAttributesA00;
        int audioSessionId;
        if (this.A0b) {
            audioAttributesA00 = new AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
        } else {
            C7704AY c7704ay = this.A0Q;
            String[] strArr = A0s;
            if (strArr[2].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[3] = "goXRCtH77jRt5o2HiRu2K";
            strArr2[4] = "TssJQhAfwC6lhctx3HZdA";
            audioAttributesA00 = c7704ay.A00();
        }
        AudioFormat audioFormatBuild = new AudioFormat.Builder().setChannelMask(this.A07).setEncoding(this.A08).setSampleRate(this.A0A).build();
        if (this.A01 != 0) {
            audioSessionId = this.A01;
        } else {
            audioSessionId = 0;
        }
        return new AudioTrack(audioAttributesA00, audioFormatBuild, this.A02, 1, audioSessionId);
    }

    private AudioTrack A0E() throws C7722Aq {
        AudioTrack audioTrack;
        if (AbstractC8161IK.A02 >= 21) {
            audioTrack = A0D();
        } else {
            int iA03 = AbstractC8161IK.A03(this.A0Q.A03);
            int streamType = this.A01;
            if (streamType == 0) {
                audioTrack = new AudioTrack(iA03, this.A0A, this.A07, this.A08, this.A02, 1);
            } else {
                audioTrack = new AudioTrack(iA03, this.A0A, this.A07, this.A08, this.A02, 1, this.A01);
            }
        }
        int state = audioTrack.getState();
        if (state == 1) {
            return audioTrack;
        }
        try {
            audioTrack.release();
        } catch (Exception unused) {
        }
        throw new C7722Aq(state, this.A0A, this.A07, this.A02);
    }

    private void A0J() {
        for (int i3 = 0; i3 < i; i3++) {
            InterfaceC7712Ag interfaceC7712Ag = this.A0d[i3];
            interfaceC7712Ag.flush();
            this.A0e[i3] = interfaceC7712Ag.A7u();
        }
    }

    private void A0K() throws C7722Aq {
        C7672A2 c7672a2A3x;
        this.A0f.block();
        this.A0M = A0E();
        int audioSessionId = this.A0M.getAudioSessionId();
        if (A0p && AbstractC8161IK.A02 < 21) {
            if (this.A0N != null) {
                int audioSessionId2 = this.A0N.getAudioSessionId();
                if (audioSessionId != audioSessionId2) {
                    A0L();
                }
            }
            if (this.A0N == null) {
                this.A0N = A0F(audioSessionId);
            }
        }
        int audioSessionId3 = this.A01;
        if (audioSessionId3 != audioSessionId) {
            this.A01 = audioSessionId;
            if (this.A0R != null) {
                this.A0R.ABI(audioSessionId);
            }
        }
        if (this.A0V) {
            c7672a2A3x = this.A0j.A3x(this.A0P);
        } else {
            c7672a2A3x = C7672A2.A05;
        }
        this.A0P = c7672a2A3x;
        A0N();
        C7731Az c7731Az = this.A0h;
        AudioTrack audioTrack = this.A0M;
        int i3 = this.A08;
        int i4 = this.A09;
        int audioSessionId4 = this.A02;
        c7731Az.A0G(audioTrack, i3, i4, audioSessionId4);
        A0M();
    }

    private void A0L() {
        if (this.A0N == null) {
            return;
        }
        AudioTrack audioTrack = this.A0N;
        this.A0N = null;
        new C7733B1(this, audioTrack).start();
    }

    private void A0M() {
        if (!A0U()) {
            return;
        }
        if (AbstractC8161IK.A02 >= 21) {
            A0Q(this.A0M, this.A00);
        } else {
            A0R(this.A0M, this.A00);
        }
    }

    private void A0N() {
        ArrayList arrayList = new ArrayList();
        for (InterfaceC7712Ag interfaceC7712Ag : A0V()) {
            String[] strArr = A0s;
            if (strArr[5].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[3] = "vBclGACfTssbiJ4n8qhCW";
            strArr2[4] = "IqJQjehZlhuyKPOSbJGKP";
            if (interfaceC7712Ag.A9L()) {
                arrayList.add(interfaceC7712Ag);
            } else {
                interfaceC7712Ag.flush();
            }
        }
        int count = arrayList.size();
        this.A0d = (InterfaceC7712Ag[]) arrayList.toArray(new InterfaceC7712Ag[count]);
        this.A0e = new ByteBuffer[count];
        A0J();
    }

    private void A0P(long j3) throws C7724As {
        ByteBuffer input;
        int length = this.A0d.length;
        int i3 = length;
        while (i3 >= 0) {
            if (i3 > 0) {
                int count = i3 - 1;
                input = this.A0e[count];
            } else {
                input = this.A0T != null ? this.A0T : InterfaceC7712Ag.A00;
            }
            if (i3 == length) {
                A0S(input, j3);
            } else {
                InterfaceC7712Ag interfaceC7712Ag = this.A0d[i3];
                interfaceC7712Ag.AEi(input);
                ByteBuffer byteBufferA7u = interfaceC7712Ag.A7u();
                this.A0e[i3] = byteBufferA7u;
                if (byteBufferA7u.hasRemaining()) {
                    i3++;
                }
            }
            if (input.hasRemaining()) {
                return;
            } else {
                i3--;
            }
        }
    }

    public static void A0Q(AudioTrack audioTrack, float f3) {
        audioTrack.setVolume(f3);
    }

    public static void A0R(AudioTrack audioTrack, float f3) {
        audioTrack.setStereoVolume(f3, f3);
    }

    /* JADX WARN: Code duplicated, block: B:43:0x00a3  */
    private void A0S(ByteBuffer byteBuffer, long j3) throws C7724As {
        if (!byteBuffer.hasRemaining()) {
            return;
        }
        if (this.A0U != null) {
            AbstractC8120Hf.A03(this.A0U == byteBuffer);
        } else {
            this.A0U = byteBuffer;
            if (AbstractC8161IK.A02 < 21) {
                int iRemaining = byteBuffer.remaining();
                if (this.A0c != null) {
                    int bytesRemaining = this.A0c.length;
                    if (bytesRemaining < iRemaining) {
                        this.A0c = new byte[iRemaining];
                    }
                } else {
                    this.A0c = new byte[iRemaining];
                }
                int bytesToWrite = byteBuffer.position();
                byteBuffer.get(this.A0c, 0, iRemaining);
                byteBuffer.position(bytesToWrite);
                this.A0C = 0;
            }
        }
        int iRemaining2 = byteBuffer.remaining();
        int bytesWritten = 0;
        if (AbstractC8161IK.A02 < 21) {
            int iA0B = this.A0h.A0B(this.A0L);
            if (iA0B > 0) {
                bytesWritten = this.A0M.write(this.A0c, this.A0C, Math.min(iRemaining2, iA0B));
                if (bytesWritten > 0) {
                    this.A0C += bytesWritten;
                    byteBuffer.position(byteBuffer.position() + bytesWritten);
                }
            }
        } else if (!this.A0b) {
            bytesWritten = A01(this.A0M, byteBuffer, iRemaining2);
        } else {
            AbstractC8120Hf.A04(j3 != C16907C.TIME_UNSET);
            bytesWritten = A02(this.A0M, byteBuffer, iRemaining2, j3);
        }
        this.A0E = SystemClock.elapsedRealtime();
        if (bytesWritten >= 0) {
            if (this.A0X) {
                this.A0L += (long) bytesWritten;
            }
            if (bytesWritten == iRemaining2) {
                if (!this.A0X) {
                    this.A0K += (long) this.A05;
                }
                this.A0U = null;
                return;
            }
            return;
        }
        throw new C7724As(bytesWritten);
    }

    private boolean A0T() throws C7724As {
        boolean z2 = false;
        if (this.A04 == -1) {
            boolean audioProcessorNeedsEndOfStream = this.A0Z;
            this.A04 = audioProcessorNeedsEndOfStream ? 0 : this.A0d.length;
            z2 = true;
        }
        while (true) {
            int i3 = this.A04;
            int length = this.A0d.length;
            String[] strArr = A0s;
            if (strArr[5].length() != strArr[6].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[2] = "dPL4LqCPelyuF995w";
            strArr2[0] = "Xq2i67i3Xt4f88z4gHihD";
            if (i3 < length) {
                InterfaceC7712Ag audioProcessor = this.A0d[this.A04];
                if (z2) {
                    audioProcessor.AEh();
                }
                A0P(C16907C.TIME_UNSET);
                if (!audioProcessor.A9Q()) {
                    return false;
                }
                z2 = true;
                this.A04++;
            } else {
                if (this.A0U != null) {
                    A0S(this.A0U, C16907C.TIME_UNSET);
                    if (this.A0U != null) {
                        return false;
                    }
                }
                this.A04 = -1;
                return true;
            }
        }
    }

    private boolean A0U() {
        return this.A0M != null;
    }

    private InterfaceC7712Ag[] A0V() {
        if (this.A0a) {
            return this.A0n;
        }
        return this.A0o;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void A5V() {
        if (this.A0b) {
            this.A0b = false;
            this.A01 = 0;
            reset();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void A5s(int i3) {
        AbstractC8120Hf.A04(AbstractC8161IK.A02 >= 21);
        if (!this.A0b || this.A01 != i3) {
            this.A0b = true;
            this.A01 = i3;
            reset();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final long A72(boolean z2) {
        if (!A0U()) {
            return Long.MIN_VALUE;
        }
        int i3 = this.A0D;
        String[] strArr = A0s;
        if (strArr[2].length() == strArr[0].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0s;
        strArr2[2] = "qIZGNUBvwPES78nSd";
        strArr2[0] = "zLcsMXgFzMqXbvyn8iNvP";
        if (i3 == 0) {
            return Long.MIN_VALUE;
        }
        long jA0C = this.A0h.A0C(z2);
        long positionUs = A04();
        return this.A0H + A05(A06(Math.min(jA0C, A08(positionUs))));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final C7672A2 A85() {
        return this.A0P;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final boolean A8p(ByteBuffer byteBuffer, long j3) throws C7724As, C7722Aq {
        AbstractC8120Hf.A03(this.A0T == null || byteBuffer == this.A0T);
        if (!A0U()) {
            A0K();
            if (this.A0Y) {
                AEV();
            }
        }
        if (!this.A0h.A0L(A04())) {
            return false;
        }
        ByteBuffer byteBuffer2 = this.A0T;
        String strA0I = A0I(6, 10, 108);
        if (byteBuffer2 == null) {
            if (!byteBuffer.hasRemaining()) {
                return true;
            }
            if (!this.A0X && this.A05 == 0) {
                this.A05 = A00(this.A08, byteBuffer);
                if (this.A05 == 0) {
                    return true;
                }
            }
            if (this.A0O != null) {
                if (!A0T()) {
                    return false;
                }
                C7672A2 c7672a2 = this.A0O;
                this.A0O = null;
                this.A0l.add(new C7736B4(this.A0j.A3x(c7672a2), Math.max(0L, j3), A08(A04()), null));
                A0N();
            }
            if (this.A0D == 0) {
                this.A0H = Math.max(0L, j3);
                this.A0D = 1;
            } else {
                long expectedPresentationTimeUs = this.A0H + A09(A03());
                if (this.A0D == 1 && Math.abs(expectedPresentationTimeUs - j3) > 200000) {
                    Log.e(strA0I, A0I(16, 33, 37) + expectedPresentationTimeUs + A0I(0, 6, 72) + j3 + A0I(TsExtractor.TS_STREAM_TYPE_DTS, 1, 23));
                    this.A0D = 2;
                }
                if (this.A0D == 2) {
                    this.A0H += j3 - expectedPresentationTimeUs;
                    this.A0D = 1;
                    if (this.A0R != null) {
                        InterfaceC7723Ar interfaceC7723Ar = this.A0R;
                        String[] strArr = A0s;
                        if (strArr[3].length() != strArr[4].length()) {
                            throw new RuntimeException();
                        }
                        String[] strArr2 = A0s;
                        strArr2[2] = "GNfkWkIOSoa9yovb6";
                        strArr2[0] = "Q7LeOkpUea2dWONG5VwgU";
                        interfaceC7723Ar.AD9();
                    }
                }
            }
            if (this.A0X) {
                this.A0J += (long) byteBuffer.remaining();
            } else {
                this.A0I += (long) this.A05;
            }
            this.A0T = byteBuffer;
        }
        if (!this.A0Z) {
            A0S(this.A0T, j3);
        } else {
            A0P(j3);
        }
        if (!this.A0T.hasRemaining()) {
            this.A0T = null;
            return true;
        }
        if (this.A0h.A0K(A04())) {
            Log.w(strA0I, A0I(55, 29, 85));
            reset();
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void A8s() {
        if (this.A0D == 1) {
            this.A0D = 2;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final boolean A8y() {
        return A0U() && this.A0h.A0J(A04());
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final boolean A9P(int i3) {
        if (AbstractC8161IK.A0c(i3)) {
            return i3 != 4 || AbstractC8161IK.A02 >= 21;
        }
        if (this.A0g != null) {
            boolean zA04 = this.A0g.A04(i3);
            String[] strArr = A0s;
            if (strArr[2].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[2] = "CXIqBidM6dH7rAKwS";
            strArr2[0] = "lSgEtHU3xwjUl8rjmAKEf";
            if (zA04) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final boolean A9Q() {
        if (A0U()) {
            boolean z2 = this.A0W;
            String[] strArr = A0s;
            if (strArr[2].length() == strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[5] = "E9yrX";
            strArr2[6] = "x1eL6";
            if (!z2 || A8y()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void AEV() {
        this.A0Y = true;
        if (A0U()) {
            this.A0h.A0E();
            this.A0M.play();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void AEW() throws C7724As {
        if (!this.A0W && A0U() && A0T()) {
            this.A0h.A0F(A04());
            this.A0M.stop();
            this.A03 = 0;
            this.A0W = true;
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void AEy() {
        reset();
        A0L();
        for (InterfaceC7712Ag interfaceC7712Ag : this.A0o) {
            interfaceC7712Ag.reset();
        }
        for (InterfaceC7712Ag interfaceC7712Ag2 : this.A0n) {
            interfaceC7712Ag2.reset();
        }
        this.A01 = 0;
        this.A0Y = false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void AGI(C7704AY c7704ay) {
        if (this.A0Q.equals(c7704ay)) {
            return;
        }
        this.A0Q = c7704ay;
        if (this.A0b) {
            return;
        }
        reset();
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void AGU(InterfaceC7723Ar interfaceC7723Ar) {
        this.A0R = interfaceC7723Ar;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final C7672A2 AGa(C7672A2 c7672a2) {
        C7672A2 lastSetPlaybackParameters;
        if (A0U() && !this.A0V) {
            this.A0P = C7672A2.A05;
            return this.A0P;
        }
        if (this.A0O != null) {
            lastSetPlaybackParameters = this.A0O;
        } else if (!this.A0l.isEmpty()) {
            lastSetPlaybackParameters = this.A0l.getLast().A02;
        } else {
            lastSetPlaybackParameters = this.A0P;
        }
        if (!c7672a2.equals(lastSetPlaybackParameters)) {
            if (A0U()) {
                this.A0O = c7672a2;
            } else {
                C7672A2 lastSetPlaybackParameters2 = this.A0j.A3x(c7672a2);
                this.A0P = lastSetPlaybackParameters2;
            }
        }
        C7672A2 lastSetPlaybackParameters3 = this.A0P;
        return lastSetPlaybackParameters3;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void pause() {
        this.A0Y = false;
        if (A0U() && this.A0h.A0I()) {
            AudioTrack audioTrack = this.A0M;
            String[] strArr = A0s;
            if (strArr[1].length() != strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0s;
            strArr2[5] = "Aocfm";
            strArr2[6] = "G14Pt";
            audioTrack.pause();
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0071  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void reset() {
        if (A0U()) {
            this.A0J = 0L;
            this.A0I = 0L;
            this.A0L = 0L;
            this.A0K = 0L;
            this.A05 = 0;
            if (this.A0O != null) {
                this.A0P = this.A0O;
                String[] strArr = A0s;
                if (strArr[2].length() == strArr[0].length()) {
                    throw new RuntimeException();
                }
                String[] strArr2 = A0s;
                strArr2[2] = "ZTIDfQpd4HDVI6hTK";
                strArr2[0] = "cfHGChZk6uhr4DLomEqFb";
                this.A0O = null;
            } else if (!this.A0l.isEmpty()) {
                this.A0P = this.A0l.getLast().A02;
            }
            this.A0l.clear();
            this.A0F = 0L;
            this.A0G = 0L;
            String[] strArr3 = A0s;
            if (strArr3[5].length() != strArr3[6].length()) {
                this.A0T = null;
                this.A0U = null;
                A0J();
                this.A0W = false;
                this.A04 = -1;
                this.A0S = null;
                this.A03 = 0;
                this.A0D = 0;
                if (this.A0h.A0H()) {
                    this.A0M.pause();
                }
            } else {
                String[] strArr4 = A0s;
                strArr4[3] = "Yo69kelq6UGKf7OeAKyxx";
                strArr4[4] = "oDJXE0uB3cUDHD8ob32Qx";
                this.A0T = null;
                this.A0U = null;
                A0J();
                this.A0W = false;
                this.A04 = -1;
                this.A0S = null;
                this.A03 = 0;
                this.A0D = 0;
                if (this.A0h.A0H()) {
                    this.A0M.pause();
                }
            }
            AudioTrack audioTrack = this.A0M;
            this.A0M = null;
            this.A0h.A0D();
            this.A0f.close();
            new C7732B0(this, audioTrack).start();
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7725At
    public final void setVolume(float f3) {
        if (this.A00 != f3) {
            this.A00 = f3;
            A0M();
        }
    }
}
