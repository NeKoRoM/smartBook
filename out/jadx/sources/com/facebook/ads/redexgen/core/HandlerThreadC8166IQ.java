package com.facebook.ads.redexgen.core;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.Log;
import com.facebook.ads.internal.exoplayer2.thirdparty.video.DummySurface;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.IQ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class HandlerThreadC8166IQ extends HandlerThread implements Handler.Callback {
    public static byte[] A05;
    public static String[] A06 = {"fjb62vMryiJBq6nlv0XecN4Miby9R", "URoeDihEfhk6EaAX", "MuB6m1Bx59DgjR9J", "2MJ6dS3EV8t7lzjHOstp9BZeWuWbqqlU", "ewPhRFK9mfGcTpXOBIuRZRib", "zGQ6fmAkazLgXk", "ErVdPKTj7", "wcOr5xxV0KUOSKDMt9ZYsxWBIWNUj"};
    public Handler A00;
    public RunnableC8130Hp A01;
    public DummySurface A02;
    public Error A03;
    public RuntimeException A04;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 38);
            if (A06[4].length() != 24) {
                throw new RuntimeException();
            }
            A06[3] = "h25Y0rjbMuR2ypWA7lRpstXE2gsMGFZh";
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A05 = new byte[]{-55, -6, -14, -14, -2, -40, -6, -9, -21, -26, -24, -22, -111, -84, -76, -73, -80, -81, 107, -65, -70, 107, -76, -71, -76, -65, -76, -84, -73, -76, -59, -80, 107, -81, -64, -72, -72, -60, 107, -66, -64, -67, -79, -84, -82, -80, -93, -66, -58, -55, -62, -63, 125, -47, -52, 125, -49, -62, -55, -62, -66, -48, -62, 125, -63, -46, -54, -54, -42, 125, -48, -46, -49, -61, -66, -64, -62, -88, -71, -79, -79, -67, -105, -71, -74, -86, -91, -89, -87};
    }

    static {
        A02();
    }

    public HandlerThreadC8166IQ() {
        super(A00(77, 12, 30));
    }

    private void A01() {
        AbstractC8120Hf.A01(this.A01);
        this.A01.A08();
    }

    private void A03(int i3) {
        AbstractC8120Hf.A01(this.A01);
        this.A01.A09(i3);
        this.A02 = new DummySurface(this, this.A01.A07(), i3 != 0);
    }

    public final DummySurface A04(int i3) {
        start();
        this.A00 = new Handler(getLooper(), this);
        this.A01 = new RunnableC8130Hp(this.A00);
        boolean z2 = false;
        synchronized (this) {
            this.A00.obtainMessage(1, i3, 0).sendToTarget();
            while (this.A02 == null && this.A04 == null && this.A03 == null) {
                try {
                    wait();
                } catch (InterruptedException unused) {
                    z2 = true;
                }
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        if (this.A04 == null) {
            if (this.A03 == null) {
                return (DummySurface) AbstractC8120Hf.A01(this.A02);
            }
            throw this.A03;
        }
        throw this.A04;
    }

    public final void A05() {
        AbstractC8120Hf.A01(this.A00);
        this.A00.sendEmptyMessage(2);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x007f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            switch (message.what) {
                case 1:
                    try {
                        A03(message.arg1);
                        synchronized (this) {
                            notify();
                            break;
                        }
                    } catch (Error e3) {
                        Log.e(A00(0, 12, 95), A00(12, 34, 37), e3);
                        this.A03 = e3;
                        synchronized (this) {
                            notify();
                        }
                    } catch (RuntimeException e4) {
                        Log.e(A00(0, 12, 95), A00(12, 34, 37), e4);
                        this.A04 = e4;
                        synchronized (this) {
                            notify();
                            break;
                        }
                    }
                    return true;
                case 2:
                    try {
                        A01();
                        break;
                    } catch (Throwable th) {
                        try {
                            Log.e(A00(0, 12, 95), A00(46, 31, 55), th);
                        } finally {
                            quit();
                        }
                        break;
                    }
                    return true;
                default:
                    return true;
            }
        } catch (Throwable th2) {
            synchronized (this) {
                notify();
                throw th2;
            }
        }
        synchronized (this) {
            notify();
            throw th2;
        }
    }
}
