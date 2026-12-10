package com.facebook.ads.redexgen.core;

import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wo */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9050Wo implements InterfaceC8077Gy {
    public static byte[] A06;
    public static String[] A07 = {"P1QEQSrukY5M5xBERBA96AXfGMpQRJsf", "fyJkILoJ8zO6ExXw4Z", "h2ZhnadmQQVtt", "59wO2YFrHM8LuMJd73h58a1kzdTPZKrY", "SxndWhWbDDrPbMOefSLNszxc26nlxYdY", "LBwvzUorbHEknhZCWQOabtM6HtCL0aoO", "5lhqhPHQff1TfuPnwPh7puTUvGoJGhr7", "0PrGAAoyZelcinCG058YNP9pZpCUk744"};
    public final int A00;
    public final InterfaceC8075Gw A01;
    public final InterfaceC8077Gy A02;
    public final InterfaceC8077Gy A03;
    public final InterfaceC8104HP A04;
    public final InterfaceC8106HR A05;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A06, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            if (A07[0].charAt(6) == 'X') {
                throw new RuntimeException();
            }
            String[] strArr = A07;
            strArr[5] = "vVmF6SpGATWHz9jZKAi0g6CZ8G1CuqUy";
            strArr[3] = "NGHYjAXI4l3csZ1DR9QZwhsoB2pnzImG";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 61);
            i6++;
        }
    }

    public static void A02() {
        A06 = new byte[]{83, 66, 85, 81, 68, 85, 116, 81, 68, 81, 99, 89, 94, 91};
    }

    static {
        A02();
    }

    public C9050Wo(InterfaceC8104HP interfaceC8104HP, InterfaceC8077Gy interfaceC8077Gy, InterfaceC8077Gy interfaceC8077Gy2, InterfaceC8075Gw interfaceC8075Gw, int i3, InterfaceC8106HR interfaceC8106HR) {
        this.A04 = interfaceC8104HP;
        this.A03 = interfaceC8077Gy;
        this.A02 = interfaceC8077Gy2;
        this.A01 = interfaceC8075Gw;
        this.A00 = i3;
        this.A05 = interfaceC8106HR;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // com.facebook.ads.redexgen.core.InterfaceC8077Gy
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final C9051Wp A4t() {
        InterfaceC8104HP interfaceC8104HP = this.A04;
        InterfaceC8078Gz interfaceC8078GzA4t = this.A03.A4t();
        InterfaceC8078Gz interfaceC8078GzA4t2 = this.A02.A4t();
        if (0 != 0) {
            throw new NullPointerException(A01(0, 14, 13));
        }
        return new C9051Wp(interfaceC8104HP, interfaceC8078GzA4t, interfaceC8078GzA4t2, null, this.A00, null);
    }
}
