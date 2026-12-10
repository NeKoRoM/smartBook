package com.facebook.ads.redexgen.core;

import android.os.ConditionVariable;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.exoplayer2.thirdparty.offline.DownloadAction;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.EL */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C7927EL {
    public static byte[] A0F;
    public static String[] A0G = {"otHTb9LvI8ybF6vrVoO1rTrPCp306O74", "Rx1vO7hG8Az7i2Yj5pT4De7fyKew8lrJ", "xjFXtX9mXqBQEfJw2y9yGwIvt6nkyUB", "C8lHiEVGsA1InycY308zMITezDqlCJlt", "8V8H42NkZamtdcgQEkzyKv1AlHm2P2", "xa3iAkfTrkxPXtVHKDgHiLu9rp62G8cA", "MIua6DThmQIF1vqzpVDjqirjX1nsx6C7", "GEPWk2OCqdzdo4xY0bozaqI"};
    public int A00;
    public boolean A01;
    public boolean A02;
    public boolean A03;
    public final int A04;
    public final int A05;
    public final Handler A06;
    public final Handler A07;
    public final HandlerThread A08;
    public final C7915E1 A09;
    public final C7929EQ A0A;
    public final ArrayList<RunnableC7925EI> A0B;
    public final ArrayList<RunnableC7925EI> A0C;
    public final CopyOnWriteArraySet<InterfaceC7922EE> A0D;
    public final DownloadAction.Deserializer[] A0E;

    public static String A05(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0F, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            byte b3 = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 99);
            String[] strArr = A0G;
            if (strArr[4].length() == strArr[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A0G;
            strArr2[4] = "YsGjonOW8fRp2ADpBQb8BIeWFn3N4H";
            strArr2[7] = "cgMIGSsvrovKZppoEzUMmRP";
            bArrCopyOfRange[i6] = b3;
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0C() {
        A0F = new byte[]{70, 5, 10, 7, Ascii.NAK, Ascii.f52490SO, 3, Ascii.NAK, 70, 17, Ascii.f52489SI, Ascii.DC2, Ascii.f52490SO, 70, 108, 118, 124, 73, Ascii.f52484GS, 81, 88, 92, 78, 73, Ascii.f52484GS, 82, 83, 88, Ascii.f52484GS, 121, 88, 78, 88, 79, 84, 92, 81, 84, 71, 88, 79, Ascii.f52484GS, 84, 78, Ascii.f52484GS, 79, 88, 76, 72, 84, 79, 88, 89, 19, 86, 125, 101, 124, 126, 125, 115, 118, 95, 115, 124, 115, 117, 119, 96, 50, 116, 123, 126, 119, 50, 123, 61, 125, 5, 48, 34, 58, 113, 56, 34, 113, 48, 53, 53, 52, 53, 34, Ascii.ETB, 5, Ascii.f52484GS, 86, 5, 2, Ascii.ETB, 2, 19, 86, Ascii.f52492US, 5, 86, Ascii.NAK, Ascii.f52488RS, Ascii.ETB, Ascii.CAN, 17, 19, Ascii.DC2};
    }

    static {
        A0C();
    }

    public C7927EL(C7929EQ c7929eq, int i3, int i4, File file, DownloadAction.Deserializer... deserializerArr) {
        AbstractC8120Hf.A05(deserializerArr.length > 0, A05(16, 38, 94));
        this.A0A = c7929eq;
        this.A04 = i3;
        this.A05 = i4;
        this.A09 = new C7915E1(file);
        this.A0E = deserializerArr;
        this.A01 = true;
        this.A0C = new ArrayList<>();
        this.A0B = new ArrayList<>();
        Looper looperMyLooper = Looper.myLooper();
        this.A07 = new Handler(looperMyLooper == null ? Looper.getMainLooper() : looperMyLooper);
        this.A08 = new HandlerThread(A05(54, 24, 113));
        this.A08.start();
        this.A06 = new Handler(this.A08.getLooper());
        this.A0D = new CopyOnWriteArraySet<>();
        A08();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public RunnableC7925EI A02(DownloadAction downloadAction) {
        int i3 = this.A00;
        this.A00 = i3 + 1;
        RunnableC7925EI runnableC7925EI = new RunnableC7925EI(i3, this, downloadAction, this.A05, null);
        this.A0C.add(runnableC7925EI);
        A0K(A05(78, 13, 50), runnableC7925EI);
        return runnableC7925EI;
    }

    private void A08() {
        this.A06.post(new RunnableC7920EC(this));
    }

    private void A09() {
        if (!A0S()) {
            return;
        }
        Iterator<InterfaceC7922EE> it = this.A0D.iterator();
        while (it.hasNext()) {
            it.next().AC7(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x0035  */
    /* JADX WARN: Code duplicated, block: B:25:0x0078 A[PHI: r3
      0x0078: PHI (r3v3 com.facebook.ads.redexgen.X.EI) = (r3v2 com.facebook.ads.redexgen.X.EI), (r3v5 com.facebook.ads.redexgen.X.EI) binds: [B:23:0x0075, B:20:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:33:0x009b  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x00af  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00de  */
    /* JADX WARN: Code duplicated, block: B:44:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:55:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x005c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00da A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x00cf A[SYNTHETIC] */
    public void A0A() {
        boolean z2;
        RunnableC7925EI runnableC7925EI;
        DownloadAction downloadAction;
        boolean isRemoveAction;
        boolean z3;
        String[] strArr;
        int i3;
        RunnableC7925EI runnableC7925EI2;
        boolean skipDownloadActions;
        boolean skipDownloadActions2;
        if (!this.A02 || this.A03) {
            return;
        }
        if (this.A01) {
            z2 = true;
        } else {
            int size = this.A0B.size();
            int i4 = this.A04;
            String[] strArr2 = A0G;
            if (strArr2[4].length() == strArr2[7].length()) {
                throw new RuntimeException();
            }
            String[] strArr3 = A0G;
            strArr3[0] = "pyCuQ7D83WDNAmOGOSxjDMR9sphT9yhX";
            strArr3[5] = "NeAqTcJwMWXNuqtxGSQmWfxFfpcNJ4wG";
            if (size == i4) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        for (int i5 = 0; i5 < this.A0C.size(); i5++) {
            ArrayList<RunnableC7925EI> arrayList = this.A0C;
            if (A0G[6].charAt(8) != 'm') {
                runnableC7925EI = arrayList.get(i5);
                boolean skipDownloadActions3 = runnableC7925EI.A0G();
                if (skipDownloadActions3) {
                    downloadAction = runnableC7925EI.A04;
                    isRemoveAction = downloadAction.A03;
                    if (!isRemoveAction || !z2) {
                        z3 = true;
                        strArr = A0G;
                        if (strArr[0].charAt(25) != strArr[5].charAt(25)) {
                            i3 = 0;
                        } else {
                            A0G[2] = "ETbkiSgllba5roJ057l04";
                            i3 = 0;
                        }
                        while (i3 < i5) {
                            runnableC7925EI2 = this.A0C.get(i3);
                            skipDownloadActions = runnableC7925EI2.A04.A09(downloadAction);
                            if (skipDownloadActions) {
                                if (!isRemoveAction) {
                                    skipDownloadActions2 = runnableC7925EI2.A04.A03;
                                    if (skipDownloadActions2) {
                                        z3 = false;
                                        z2 = true;
                                        break;
                                    }
                                } else {
                                    z3 = false;
                                    String str = runnableC7925EI + A05(0, 14, 5) + runnableC7925EI2;
                                    runnableC7925EI2.A08();
                                }
                            }
                            i3++;
                        }
                        if (z3) {
                            runnableC7925EI.A0A();
                            if (!isRemoveAction) {
                                this.A0B.add(runnableC7925EI);
                                if (this.A0B.size() == this.A04) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                    }
                }
            } else {
                String[] strArr4 = A0G;
                strArr4[3] = "uSFDohDf4AZFSqDTIqdIXN7GK83rv1TA";
                strArr4[1] = "PnW2R0X33A4ZX5IMwZJiE9vO4lAP96mt";
                runnableC7925EI = arrayList.get(i5);
                boolean skipDownloadActions4 = runnableC7925EI.A0G();
                if (skipDownloadActions4) {
                    downloadAction = runnableC7925EI.A04;
                    isRemoveAction = downloadAction.A03;
                    if (!isRemoveAction) {
                        z3 = true;
                        strArr = A0G;
                        if (strArr[0].charAt(25) != strArr[5].charAt(25)) {
                            i3 = 0;
                        } else {
                            A0G[2] = "ETbkiSgllba5roJ057l04";
                            i3 = 0;
                        }
                        while (i3 < i5) {
                            runnableC7925EI2 = this.A0C.get(i3);
                            skipDownloadActions = runnableC7925EI2.A04.A09(downloadAction);
                            if (skipDownloadActions) {
                                if (!isRemoveAction) {
                                    skipDownloadActions2 = runnableC7925EI2.A04.A03;
                                    if (skipDownloadActions2) {
                                        z3 = false;
                                        z2 = true;
                                        break;
                                    }
                                } else {
                                    z3 = false;
                                    String str2 = runnableC7925EI + A05(0, 14, 5) + runnableC7925EI2;
                                    runnableC7925EI2.A08();
                                }
                            }
                            i3++;
                        }
                        if (z3) {
                            runnableC7925EI.A0A();
                            if (!isRemoveAction) {
                                this.A0B.add(runnableC7925EI);
                                if (this.A0B.size() == this.A04) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                    } else {
                        z3 = true;
                        strArr = A0G;
                        if (strArr[0].charAt(25) != strArr[5].charAt(25)) {
                            i3 = 0;
                        } else {
                            A0G[2] = "ETbkiSgllba5roJ057l04";
                            i3 = 0;
                        }
                        while (i3 < i5) {
                            runnableC7925EI2 = this.A0C.get(i3);
                            skipDownloadActions = runnableC7925EI2.A04.A09(downloadAction);
                            if (skipDownloadActions) {
                                if (!isRemoveAction) {
                                    skipDownloadActions2 = runnableC7925EI2.A04.A03;
                                    if (skipDownloadActions2) {
                                        z3 = false;
                                        z2 = true;
                                        break;
                                    }
                                } else {
                                    z3 = false;
                                    String str3 = runnableC7925EI + A05(0, 14, 5) + runnableC7925EI2;
                                    runnableC7925EI2.A08();
                                }
                            }
                            i3++;
                        }
                        if (z3) {
                            runnableC7925EI.A0A();
                            if (!isRemoveAction) {
                                this.A0B.add(runnableC7925EI);
                                if (this.A0B.size() == this.A04) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0B() {
        if (this.A03) {
            return;
        }
        DownloadAction[] downloadActionArr = new DownloadAction[this.A0C.size()];
        for (int i3 = 0; i3 < this.A0C.size(); i3++) {
            downloadActionArr[i3] = this.A0C.get(i3).A04;
        }
        this.A06.post(new RunnableC7921ED(this, downloadActionArr));
    }

    private final void A0D() {
        if (this.A03) {
            return;
        }
        this.A03 = true;
        if (A0G[2].length() == 27) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[0] = "kr6gKh0rssOkehhghCFLcVwB9pZxiZaT";
        strArr[5] = "rfZkRg3bvMesL7GazOt2jRzrapFwd57m";
        for (int i3 = 0; i3 < this.A0C.size(); i3++) {
            this.A0C.get(i3).A0B();
        }
        ConditionVariable conditionVariable = new ConditionVariable();
        this.A06.post(new RunnableC7918EA(this, conditionVariable));
        conditionVariable.block();
        this.A08.quit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0E(RunnableC7925EI runnableC7925EI) {
        A0K(A05(91, 21, 21), runnableC7925EI);
        C7926EK c7926ekA0M = runnableC7925EI.A0M();
        Iterator<InterfaceC7922EE> it = this.A0D.iterator();
        while (it.hasNext()) {
            it.next().ADl(this, c7926ekA0M);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0F(RunnableC7925EI runnableC7925EI) {
        if (this.A03) {
            return;
        }
        boolean zA0N = runnableC7925EI.A0N();
        if (A0G[2].length() == 27) {
            throw new RuntimeException();
        }
        String[] strArr = A0G;
        strArr[3] = "37NPLrajbAjLzkLuMj2xLkQATtgOEqIn";
        strArr[1] = "qsbydxnKXALymqP4MnHEOj9tIKxnSORB";
        boolean stopped = !zA0N;
        if (stopped) {
            this.A0B.remove(runnableC7925EI);
        }
        A0E(runnableC7925EI);
        if (runnableC7925EI.A0O()) {
            this.A0C.remove(runnableC7925EI);
            A0B();
        }
        if (stopped) {
            A0A();
            A09();
        }
    }

    public static void A0K(String str, RunnableC7925EI runnableC7925EI) {
        String str2 = str + A05(14, 2, 53) + runnableC7925EI;
    }

    public final int A0P(DownloadAction downloadAction) {
        AbstractC8120Hf.A04(!this.A03);
        RunnableC7925EI runnableC7925EIA02 = A02(downloadAction);
        if (this.A02) {
            A0B();
            A0A();
            if (runnableC7925EIA02.A06 == 0) {
                A0E(runnableC7925EIA02);
            }
        }
        return runnableC7925EIA02.A02;
    }

    public final void A0Q() {
        AbstractC8120Hf.A04(!this.A03);
        if (this.A01) {
            this.A01 = false;
            A0A();
        }
    }

    public final void A0R(InterfaceC7922EE interfaceC7922EE) {
        this.A0D.add(interfaceC7922EE);
    }

    public final boolean A0S() {
        AbstractC8120Hf.A04(!this.A03);
        if (!this.A02) {
            return false;
        }
        int i3 = 0;
        while (true) {
            ArrayList<RunnableC7925EI> arrayList = this.A0C;
            if (A0G[2].length() == 27) {
                throw new RuntimeException();
            }
            A0G[2] = "lfjS8VPE";
            int i4 = arrayList.size();
            if (i3 >= i4) {
                return true;
            }
            if (this.A0C.get(i3).A0N()) {
                return false;
            }
            i3++;
        }
    }

    public final C7926EK[] A0T() {
        AbstractC8120Hf.A04(!this.A03);
        C7926EK[] c7926ekArr = new C7926EK[this.A0C.size()];
        for (int i3 = 0; i3 < c7926ekArr.length; i3++) {
            c7926ekArr[i3] = this.A0C.get(i3).A0M();
        }
        return c7926ekArr;
    }
}
