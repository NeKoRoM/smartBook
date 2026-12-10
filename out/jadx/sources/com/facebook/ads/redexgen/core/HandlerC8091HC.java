package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.redexgen.core.InterfaceC8092HD;
import java.io.IOException;
import java.util.Arrays;
import okhttp3.internal.p420ws.WebSocketProtocol;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.HC */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class HandlerC8091HC<T extends InterfaceC8092HD> extends Handler implements Runnable {
    public static byte[] A0A;
    public static String[] A0B = {"jnbmIE2916PFpUTPOA8pGlKEXy6RHOsj", "9rhOhRNdxlxAg8zNXDvdXeOLZ3R", "9E94u0qc0K0USfGlf79CEW8gWN5Gt", "Qc5NHzHyAtQ93FWvZt19c61s8RDFcyv6", "ZqeOda301Fdz3JQ2hYEiJQV5PqrnYtOf", "ayOQ3imumLDr4CxNka1OeixDC9uOGZjB", "c8BnLV9KGCbGJHkN4eSXXrImznfnFd0b", "IX3a2OshrR8CckanHKp7BtIP31Kfs"};
    public int A00;
    public InterfaceC8090HB<T> A01;
    public IOException A02;
    public final int A03;
    public final long A04;
    public final T A05;
    public volatile Thread A06;
    public volatile boolean A07;
    public volatile boolean A08;
    public final /* synthetic */ C9057Wv A09;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0A, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 43);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A04() {
        A0A = new byte[]{105, 122, 54, 57, 38, 107, 78, 109, 99, 102, 86, 99, 113, 105, 8, 50, 51, 8, 33, 10, 34, 42, 40, 53, 62, 103, 34, 53, 53, 40, 53, 103, 43, 40, 38, 35, 46, 41, 32, 103, 52, 51, 53, 34, 38, 42, 100, 95, 84, 73, 65, 84, 82, 69, 84, 85, 17, 84, 67, 67, 94, 67, 17, 93, 94, 80, 85, 88, 95, 86, 17, 66, 69, 67, 84, 80, 92, 41, Ascii.DC2, Ascii.f52481EM, 4, Ascii.f52482FF, Ascii.f52481EM, Ascii.f52492US, 8, Ascii.f52481EM, Ascii.CAN, 92, Ascii.f52481EM, 4, Ascii.f52492US, Ascii.f52481EM, Ascii.f52482FF, 8, Ascii.NAK, 19, Ascii.DC2, 92, Ascii.DC4, Ascii.f52484GS, Ascii.DC2, Ascii.CAN, Ascii.DLE, Ascii.NAK, Ascii.DC2, Ascii.ESC, 92, Ascii.DLE, 19, Ascii.f52484GS, Ascii.CAN, 92, Ascii.f52492US, 19, 17, Ascii.f52482FF, Ascii.DLE, Ascii.f52481EM, 8, Ascii.f52481EM, Ascii.CAN, 46, Ascii.NAK, Ascii.f52488RS, 3, Ascii.f52493VT, Ascii.f52488RS, Ascii.CAN, Ascii.f52489SI, Ascii.f52488RS, Ascii.f52492US, 91, Ascii.f52488RS, 3, Ascii.CAN, Ascii.f52488RS, Ascii.f52493VT, Ascii.f52489SI, Ascii.DC2, Ascii.DC4, Ascii.NAK, 91, Ascii.ETB, Ascii.DC4, Ascii.SUB, Ascii.f52492US, Ascii.DC2, Ascii.NAK, Ascii.f52483FS, 91, 8, Ascii.f52489SI, 9, Ascii.f52488RS, Ascii.SUB, Ascii.SYN, 111, 108, 98, 103, 57, Utf8.REPLACEMENT_BYTE, 96, 111, 112, 61};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 13 out of bounds for length 10
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // android.os.Handler
    public final void handleMessage(Message message) throws Throwable {
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            if (this.A08) {
                return;
            }
            if (message.what == 0) {
                A02();
                return;
            }
            if (message.what == 4) {
                throw ((Error) message.obj);
            }
            A03();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j3 = jElapsedRealtime - this.A04;
            if (this.A07) {
                this.A01.ACQ(this.A05, jElapsedRealtime, j3, false);
                return;
            }
            switch (message.what) {
                case 1:
                    this.A01.ACQ(this.A05, jElapsedRealtime, j3, false);
                    return;
                case 2:
                    try {
                        this.A01.ACS(this.A05, jElapsedRealtime, j3);
                        return;
                    } catch (RuntimeException e3) {
                        Log.e(A01(6, 8, 41), A01(77, 44, 87), e3);
                        this.A09.A01 = new C8096HH(e3);
                        return;
                    }
                case 3:
                    this.A02 = (IOException) message.obj;
                    int iACT = this.A01.ACT(this.A05, jElapsedRealtime, j3, this.A02);
                    if (iACT == 3) {
                        this.A09.A01 = this.A02;
                        return;
                    } else {
                        if (iACT != 2) {
                            int i3 = 1;
                            if (iACT != 1) {
                                i3 = 1 + this.A00;
                            }
                            this.A00 = i3;
                            A06(A00());
                            return;
                        }
                        return;
                    }
                default:
                    return;
            }
            AbstractC8286KQ.A00(th, this);
        } catch (Throwable th) {
            AbstractC8286KQ.A00(th, this);
        }
    }

    static {
        A04();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HB != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$Callback<T extends com.facebook.ads.redexgen.X.HD> */
    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HC != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.HD> */
    public HandlerC8091HC(C9057Wv c9057Wv, Looper looper, T loadable, InterfaceC8090HB<T> interfaceC8090HB, int i3, long j3) {
        super(looper);
        this.A09 = c9057Wv;
        this.A05 = loadable;
        this.A01 = interfaceC8090HB;
        this.A03 = i3;
        this.A04 = j3;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HC != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.HD> */
    private long A00() {
        return Math.min((this.A00 - 1) * 1000, 5000);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HC != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.HD> */
    private void A02() {
        this.A02 = null;
        this.A09.A02.execute(this.A09.A00);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HC != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.HD> */
    private void A03() {
        this.A09.A00 = null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HC != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.HD> */
    public final void A05(int i3) throws IOException {
        if (this.A02 == null || this.A00 <= i3) {
        } else {
            throw this.A02;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HC != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.HD> */
    public final void A06(long j3) {
        AbstractC8120Hf.A04(this.A09.A00 == null);
        C9057Wv c9057Wv = this.A09;
        String[] strArr = A0B;
        if (strArr[5].charAt(15) != strArr[6].charAt(15)) {
            throw new RuntimeException();
        }
        A0B[1] = "zIFvZ9";
        c9057Wv.A00 = this;
        if (j3 > 0) {
            sendEmptyMessageDelayed(0, j3);
        } else {
            A02();
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HC != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.HD> */
    public final void A07(boolean z2) {
        this.A08 = z2;
        this.A02 = null;
        if (hasMessages(0)) {
            removeMessages(0);
            if (!z2) {
                sendEmptyMessage(1);
            }
        } else {
            this.A07 = true;
            this.A05.A4W();
            if (this.A06 != null) {
                Thread thread = this.A06;
                if (A0B[4].charAt(9) == 'w') {
                    throw new RuntimeException();
                }
                A0B[4] = "r4RNyVnork5imI2VujkZnwWbxz1Yztux";
                thread.interrupt();
            }
        }
        if (z2) {
            A03();
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            this.A01.ACQ(this.A05, jElapsedRealtime, jElapsedRealtime - this.A04, true);
            this.A01 = null;
        }
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.HC != com.facebook.ads.internal.exoplayer2.thirdparty.upstream.Loader$LoadTask<T extends com.facebook.ads.redexgen.X.HD> */
    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        String strA01 = A01(6, 8, 41);
        if (AbstractC8286KQ.A02(this)) {
            return;
        }
        try {
            try {
                try {
                    try {
                        try {
                            this.A06 = Thread.currentThread();
                            if (!this.A07) {
                                AbstractC8158IH.A02(A01(156, 10, 40) + this.A05.getClass().getSimpleName() + A01(0, 6, WebSocketProtocol.PAYLOAD_SHORT));
                                try {
                                    this.A05.A9o();
                                    AbstractC8158IH.A00();
                                } catch (Throwable th) {
                                    AbstractC8158IH.A00();
                                    throw th;
                                }
                            }
                            if (!this.A08) {
                                sendEmptyMessage(2);
                            }
                        } catch (IOException e3) {
                            if (!this.A08) {
                                obtainMessage(3, e3).sendToTarget();
                            }
                        }
                    } catch (OutOfMemoryError e4) {
                        Log.e(strA01, A01(14, 32, 108), e4);
                        if (!this.A08) {
                            obtainMessage(3, new C8096HH(e4)).sendToTarget();
                        }
                    }
                } catch (Exception e5) {
                    Log.e(strA01, A01(121, 35, 80), e5);
                    if (!this.A08) {
                        obtainMessage(3, new C8096HH(e5)).sendToTarget();
                    }
                }
            } catch (Error e6) {
                Log.e(strA01, A01(46, 31, 26), e6);
                if (!this.A08) {
                    obtainMessage(4, e6).sendToTarget();
                }
                throw e6;
            } catch (InterruptedException unused) {
                AbstractC8120Hf.A04(this.A07);
                if (!this.A08) {
                    sendEmptyMessage(2);
                }
            }
        } catch (Throwable th2) {
            AbstractC8286KQ.A00(th2, this);
        }
    }
}
