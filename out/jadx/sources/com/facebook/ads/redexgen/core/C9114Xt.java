package com.facebook.ads.redexgen.core;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Xt */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9114Xt implements InterfaceC7789Bx {
    public static byte[] A0C;
    public static String[] A0D = {"ufcbpOhQhqfww", "8gjJwrnRxopXUt5RDr9dLAGWyYcJb", "RrpJOHcsb4Pm36IqzzuwB0Pwd2F", "CxEKAMRBe9nENfTzQqU3HZQRCQOPz", "jAhDY7r0a3RmtejP3i1VUzMRlFDw44q1", "N2iKKo93X7k9EaQngNkn4845L63", "a2luvlJkNDqKc6tsACEIqhpgDPphGsh0", "cjBBox4hJsENN3ORgD9lVAgfXCMAx7I4"};
    public static final InterfaceC7792C0 A0E;
    public static final long A0F;
    public static final long A0G;
    public static final long A0H;
    public int A00;
    public int A01;
    public InterfaceC7791Bz A02;
    public InterfaceC7872DI A03;
    public boolean A04;
    public final int A05;
    public final SparseArray<InterfaceC7872DI> A06;
    public final SparseBooleanArray A07;
    public final SparseIntArray A08;
    public final InterfaceC7870DG A09;
    public final C8145I4 A0A;
    public final List<C8157IG> A0B;

    public static String A0D(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A0C, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A0G() {
        A0C = new byte[]{101, 103, 81, 87, -127, -97, -84, -84, -83, -78, 94, -92, -89, -84, -94, 94, -79, -73, -84, -95, 94, -96, -73, -78, -93, 108, 94, -117, -83, -79, -78, 94, -86, -89, -87, -93, -86, -73, 94, -84, -83, -78, 94, -97, 94, -110, -80, -97, -84, -79, -82, -83, -80, -78, 94, -111, -78, -80, -93, -97, -85, 108, 105, 101, 103, 87, -48, -51, -34, -53};
    }

    static {
        A0G();
        A0E = new C9117Xw();
        A0F = AbstractC8161IK.A08(A0D(0, 4, 11));
        A0G = AbstractC8161IK.A08(A0D(62, 4, 11));
        A0H = AbstractC8161IK.A08(A0D(66, 4, InterfaceC13347c3.d.b.f99518i));
    }

    public C9114Xt() {
        this(0);
    }

    public C9114Xt(int i3) {
        this(1, i3);
    }

    public C9114Xt(int i3, int i4) {
        this(i3, new C8157IG(0L), new C9131YA(i4));
    }

    public C9114Xt(int i3, C8157IG c8157ig, InterfaceC7870DG interfaceC7870DG) {
        this.A09 = (InterfaceC7870DG) AbstractC8120Hf.A01(interfaceC7870DG);
        this.A05 = i3;
        if (i3 == 1 || i3 == 2) {
            this.A0B = Collections.singletonList(c8157ig);
        } else {
            this.A0B = new ArrayList();
            this.A0B.add(c8157ig);
        }
        this.A0A = new C8145I4(new byte[9400], 0);
        this.A07 = new SparseBooleanArray();
        this.A06 = new SparseArray<>();
        this.A08 = new SparseIntArray();
        A0F();
    }

    public static /* synthetic */ int A01(C9114Xt c9114Xt) {
        int i3 = c9114Xt.A01;
        c9114Xt.A01 = i3 + 1;
        return i3;
    }

    public static /* synthetic */ long A06() {
        long j3 = A0F;
        String[] strArr = A0D;
        if (strArr[3].length() != strArr[1].length()) {
            throw new RuntimeException();
        }
        String[] strArr2 = A0D;
        strArr2[5] = "Mvsf3JxSGosjXzwBkJPQGIwLB4q";
        strArr2[2] = "plT0rwNDmkTcKTqeWkJB2rosyoD";
        return j3;
    }

    private void A0F() {
        this.A07.clear();
        this.A06.clear();
        SparseArray<InterfaceC7872DI> sparseArrayA4z = this.A09.A4z();
        int size = sparseArrayA4z.size();
        for (int i3 = 0; i3 < size; i3++) {
            SparseArray<InterfaceC7872DI> sparseArray = this.A06;
            int initialPayloadReadersSize = sparseArrayA4z.keyAt(i3);
            sparseArray.put(initialPayloadReadersSize, sparseArrayA4z.valueAt(i3));
            int initialPayloadReadersSize2 = A0D[4].charAt(29);
            if (initialPayloadReadersSize2 != 52) {
                throw new RuntimeException();
            }
            String[] strArr = A0D;
            strArr[5] = "LIVsYOsH3dPANi1wlFOQjbxCQA0";
            strArr[2] = "j5LCk1ZVCLyx7AviJpanN8L4qxZ";
        }
        this.A06.put(0, new C9119Xy(new C9116Xv(this)));
        this.A03 = null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void A9D(InterfaceC7791Bz interfaceC7791Bz) {
        this.A02 = interfaceC7791Bz;
        interfaceC7791Bz.AG8(new C9171Yo(C16907C.TIME_UNSET));
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00da  */
    /* JADX WARN: Code duplicated, block: B:57:0x0111  */
    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final int AEk(InterfaceC7790By interfaceC7790By, C7796C4 c7796c4) throws InterruptedException, IOException {
        boolean z2;
        InterfaceC7872DI interfaceC7872DI;
        byte[] bArr = this.A0A.A00;
        if (9400 - this.A0A.A06() < 188) {
            int iA04 = this.A0A.A04();
            if (iA04 > 0) {
                System.arraycopy(bArr, this.A0A.A06(), bArr, 0, iA04);
            }
            this.A0A.A0b(bArr, iA04);
        }
        while (this.A0A.A04() < 188) {
            int iA07 = this.A0A.A07();
            int i3 = 9400 - iA07;
            if (A0D[0].length() == 16) {
                throw new RuntimeException();
            }
            A0D[4] = "1oj2MbBvlwZ6JQLLPcWPgTE4BOWCk41T";
            int i4 = interfaceC7790By.read(bArr, iA07, i3);
            if (i4 == -1) {
                return -1;
            }
            this.A0A.A0X(iA07 + i4);
        }
        int iA08 = this.A0A.A07();
        int limit = this.A0A.A06();
        while (limit < iA08 && bArr[limit] != 71) {
            limit++;
        }
        this.A0A.A0Y(limit);
        int searchStart = limit + 188;
        if (searchStart > iA08) {
            this.A00 += limit - limit;
            if (this.A05 != 2 || this.A00 <= 376) {
                return 0;
            }
            throw new C7670A0(A0D(4, 58, 37));
        }
        this.A00 = 0;
        int pid = this.A0A.A08();
        if ((8388608 & pid) != 0) {
            this.A0A.A0Y(searchStart);
            return 0;
        }
        int i5 = 4194304 & pid;
        String[] strArr = A0D;
        if (strArr[3].length() != strArr[1].length()) {
            String[] strArr2 = A0D;
            strArr2[6] = "oSlGQSBdab59ioUXQrMjR2UoDgRakuxX";
            strArr2[7] = "2NhJrSGQI0g1wS3zjq0KnyirHvzSHHoS";
            if (i5 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            String[] strArr3 = A0D;
            strArr3[5] = "IMKoiDvvCDDjTstg5y8jUH39vKJ";
            strArr3[2] = "dNVNz1d7KLdHR07hVoK1ajJHU4Y";
            if (i5 != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        int tsPacketHeader = (2096896 & pid) >> 8;
        boolean payloadUnitStartIndicator = (pid & 32) != 0;
        boolean payloadExists = (pid & 16) != 0;
        if (payloadExists) {
            interfaceC7872DI = this.A06.get(tsPacketHeader);
        } else {
            interfaceC7872DI = null;
        }
        if (interfaceC7872DI != null) {
            if (this.A05 != 2) {
                int previousCounter = pid & 15;
                int i6 = this.A08.get(tsPacketHeader, previousCounter - 1);
                this.A08.put(tsPacketHeader, previousCounter);
                if (i6 == previousCounter) {
                    this.A0A.A0Y(searchStart);
                    return 0;
                }
                if (previousCounter != ((i6 + 1) & 15)) {
                    interfaceC7872DI.AG6();
                }
            }
            if (payloadUnitStartIndicator) {
                this.A0A.A0Z(this.A0A.A0E());
            }
            this.A0A.A0X(searchStart);
            interfaceC7872DI.A4o(this.A0A, z2);
            this.A0A.A0X(iA08);
            this.A0A.A0Y(searchStart);
            return 0;
        }
        this.A0A.A0Y(searchStart);
        return 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final void AG7(long j3, long j4) {
        int size = this.A0B.size();
        for (int i3 = 0; i3 < size; i3++) {
            this.A0B.get(i3).A08();
        }
        this.A0A.A0V();
        this.A08.clear();
        A0F();
        this.A00 = 0;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC7789Bx
    public final boolean AGs(InterfaceC7790By interfaceC7790By) throws InterruptedException, IOException {
        byte[] bArr = this.A0A.A00;
        interfaceC7790By.AEO(bArr, 0, 940);
        for (int i3 = 0; i3 < 188; i3++) {
            int i4 = 0;
            while (true) {
                int j3 = A0D[4].charAt(29);
                if (j3 != 52) {
                    throw new RuntimeException();
                }
                A0D[4] = "eeZVGRLgQ6ycx1TKwzFGL5x5hafhS4uk";
                if (i4 == 5) {
                    interfaceC7790By.AGq(i3);
                    return true;
                }
                int j4 = bArr[(i4 * 188) + i3];
                if (j4 != 71) {
                    break;
                }
                i4++;
            }
        }
        return false;
    }
}
