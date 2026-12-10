package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.util.Arrays;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.HW */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8111HW {
    public static byte[] A05;
    public static String[] A06 = {"2revu11PJC5JJW9Wa0yU7IMUA1J5NejP", "fJ5JOQQqtdBcbj27U0gmUjzU2HCLlz0g", "ET0kkCf4ARvl2PzoyLeVITbW2fplMVfR", "GxObTRUuHNyvHf6tkdVAqKD8xwa6jlLn", "B7q0fr4uC5I7vD4MQhzL4Z47zRUcP8kJ", "568trPd6mwfCGSMgqCQm2IVOVBWhAbWi", "EbkNl16qbhIMOqvfmLsDQ8wggfaUXum1", "SV9S1jJDj189NNWmtagkrr9CNMxjn3Dk"};
    public boolean A01;
    public final int A02;
    public final String A03;
    public C9048Wm A00 = C9048Wm.A04;
    public final TreeSet<C9046Wk> A04 = new TreeSet<>();

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A05, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A06[3].charAt(30) == 'V') {
                throw new RuntimeException();
            }
            A06[6] = "S0u5zKZmiQfdscAZx2bCvjbBnL2oTB1W";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 28);
            i6++;
        }
    }

    public static void A02() {
        A05 = new byte[]{120, 62, 57, 49, 52, 61, 60, 118, 117, 33, 58, 117, 64, 119, 124, 115, Ascii.DEL, 123, 124, 117, 50, 125, 116, 50};
    }

    static {
        A02();
    }

    public C8111HW(int i3, String str) {
        this.A02 = i3;
        this.A03 = str;
    }

    public static C8111HW A00(int i3, DataInputStream dataInputStream) throws IOException {
        C8111HW c8111hw = new C8111HW(dataInputStream.readInt(), dataInputStream.readUTF());
        if (i3 < 2) {
            long j3 = dataInputStream.readLong();
            C8116Hb c8116Hb = new C8116Hb();
            AbstractC8115Ha.A05(c8116Hb, j3);
            c8111hw.A0F(c8116Hb);
        } else {
            c8111hw.A00 = C9048Wm.A00(dataInputStream);
        }
        return c8111hw;
    }

    public final int A03(int i3) {
        int result = this.A02;
        int i4 = result * 31;
        int result2 = this.A03.hashCode();
        int result3 = i4 + result2;
        if (i3 < 2) {
            long jA00 = AbstractC8115Ha.A00(this.A00);
            return (result3 * 31) + ((int) ((jA00 >>> 32) ^ jA00));
        }
        return (result3 * 31) + this.A00.hashCode();
    }

    public final long A04(long j3, long j4) {
        C9046Wk c9046WkA06 = A06(j3);
        if (c9046WkA06.A01()) {
            return -Math.min(c9046WkA06.A02() ? Long.MAX_VALUE : c9046WkA06.A01, j4);
        }
        long j5 = j3 + j4;
        long queryEndPosition = c9046WkA06.A02 + c9046WkA06.A01;
        if (queryEndPosition < j5) {
            for (C9046Wk c9046Wk : this.A04.tailSet(c9046WkA06, false)) {
                String[] strArr = A06;
                if (strArr[2].charAt(8) == strArr[1].charAt(8)) {
                    throw new RuntimeException();
                }
                A06[7] = "b0ZaIIxnoqImZ25xzDHzhq2wNwo0sHmR";
                long currentEndPosition = c9046Wk.A02;
                if (currentEndPosition > queryEndPosition) {
                    break;
                }
                long currentEndPosition2 = c9046Wk.A02;
                queryEndPosition = Math.max(queryEndPosition, currentEndPosition2 + c9046Wk.A01);
                if (queryEndPosition >= j5) {
                    break;
                }
            }
        }
        return Math.min(queryEndPosition - j3, j4);
    }

    public final C9048Wm A05() {
        return this.A00;
    }

    public final C9046Wk A06(long j3) {
        C9046Wk c9046WkA01 = C9046Wk.A01(this.A03, j3);
        C9046Wk c9046WkFloor = this.A04.floor(c9046WkA01);
        if (c9046WkFloor != null && c9046WkFloor.A02 + c9046WkFloor.A01 > j3) {
            return c9046WkFloor;
        }
        C9046Wk lookupSpan = this.A04.ceiling(c9046WkA01);
        if (lookupSpan == null) {
            return C9046Wk.A02(this.A03, j3);
        }
        return C9046Wk.A03(this.A03, j3, lookupSpan.A02 - j3);
    }

    public final C9046Wk A07(C9046Wk c9046Wk) throws C8102HN {
        AbstractC8120Hf.A04(this.A04.remove(c9046Wk));
        C9046Wk c9046WkA08 = c9046Wk.A08(this.A02);
        if (c9046Wk.A03.renameTo(c9046WkA08.A03)) {
            this.A04.add(c9046WkA08);
            return c9046WkA08;
        }
        throw new C8102HN(A01(12, 12, 14) + c9046Wk.A03 + A01(8, 4, 73) + c9046WkA08.A03 + A01(0, 8, 68));
    }

    public final TreeSet<C9046Wk> A08() {
        return this.A04;
    }

    public final void A09(C9046Wk c9046Wk) {
        this.A04.add(c9046Wk);
    }

    public final void A0A(DataOutputStream dataOutputStream) throws IOException {
        dataOutputStream.writeInt(this.A02);
        dataOutputStream.writeUTF(this.A03);
        this.A00.A09(dataOutputStream);
    }

    public final void A0B(boolean z2) {
        this.A01 = z2;
    }

    public final boolean A0C() {
        return this.A04.isEmpty();
    }

    public final boolean A0D() {
        return this.A01;
    }

    public final boolean A0E(C8108HT c8108ht) {
        if (this.A04.remove(c8108ht)) {
            c8108ht.A03.delete();
            return true;
        }
        return false;
    }

    public final boolean A0F(C8116Hb c8116Hb) {
        C9048Wm c9048Wm = this.A00;
        C9048Wm oldMetadata = this.A00;
        this.A00 = oldMetadata.A08(c8116Hb);
        C9048Wm oldMetadata2 = this.A00;
        return !oldMetadata2.equals(c9048Wm);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C8111HW c8111hw = (C8111HW) obj;
        if (this.A02 == c8111hw.A02 && this.A03.equals(c8111hw.A03)) {
            TreeSet<C9046Wk> treeSet = this.A04;
            String[] strArr = A06;
            if (strArr[5].charAt(21) != strArr[0].charAt(21)) {
                throw new RuntimeException();
            }
            A06[4] = "6WixUlfTKGOdvAUaxQ2Z5ifCzkckXFCZ";
            if (treeSet.equals(c8111hw.A04) && this.A00.equals(c8111hw.A00)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int result = A03(Integer.MAX_VALUE);
        int i3 = result * 31;
        int result2 = this.A04.hashCode();
        return i3 + result2;
    }
}
