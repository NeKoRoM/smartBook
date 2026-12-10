package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.av */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9301av implements InterfaceC73464W {
    public static byte[] A07;
    public static String[] A08 = {"t5607oHfL2MNwmRFcsOr1jnyxzutumg5", "jNVCF7hNBx7qTlxJtSxtZf62y0YMH9ti", "vdh53KDEVDvYPF4U9zJ9CmemLfeqkfcW", "xmowDJGre", "ZTG0qcJaBRai17vkpDLZ7jbeFwjjrIPL", "kzc7Q54viT3CLivIFTQawvhHzc5bSJU6", "6m9Kb2lg4QS4P0ZcGJ2XwsRwfv4UyCAv", "gH"};
    public int A00;
    public InterfaceC72542z<C732449> A01;
    public final InterfaceC732348 A02;
    public final C73474X A03;
    public final ArrayList<C732449> A04;
    public final ArrayList<C732449> A05;
    public final boolean A06;

    public static String A01(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A07, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 10);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A02() {
        A07 = new byte[]{Ascii.ETB, Ascii.f52481EM, Ascii.DLE, 19, 2, Ascii.SUB, Ascii.f52489SI, Ascii.f52482FF, 2, 7};
    }

    static {
        A02();
    }

    public C9301av(InterfaceC732348 interfaceC732348) {
        this(interfaceC732348, false);
    }

    public C9301av(InterfaceC732348 interfaceC732348, boolean z2) {
        this.A01 = new C9313b9(30);
        this.A04 = new ArrayList<>();
        this.A05 = new ArrayList<>();
        this.A00 = 0;
        this.A02 = interfaceC732348;
        this.A06 = z2;
        this.A03 = new C73474X(this);
    }

    private final int A00(int i3, int i4) {
        int count = this.A05.size();
        if (i4 < count) {
            this.A05.get(i4);
            throw new NullPointerException(A01(0, 3, WebSocketProtocol.PAYLOAD_SHORT));
        }
        return i3;
    }

    private final void A03(List<C732449> list) {
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            list.get(i3);
            A0A(null);
        }
        list.clear();
        if (A08[1].charAt(29) != '9') {
            throw new RuntimeException();
        }
        A08[2] = "ayjYK9F9Z6sDhNCNS52R1Qcr5XRGx639";
    }

    public final int A04(int i3) {
        return A00(i3, 0);
    }

    public final int A05(int i3) {
        int size = this.A04.size();
        if (0 < size) {
            this.A04.get(0);
            throw new NullPointerException(A01(0, 3, WebSocketProtocol.PAYLOAD_SHORT));
        }
        return i3;
    }

    public final void A06() {
        int count = this.A05.size();
        if (0 < count) {
            InterfaceC732348 interfaceC732348 = this.A02;
            this.A05.get(0);
            String[] strArr = A08;
            String str = strArr[0];
            String str2 = strArr[4];
            int i3 = str.charAt(3);
            int count2 = str2.charAt(3);
            if (i3 != count2) {
                throw new RuntimeException();
            }
            String[] strArr2 = A08;
            strArr2[0] = "Yhl0jQrdp33aIQ4Nx5XRCxKVlJRMQ99k";
            strArr2[4] = "te80aWrb7iKuE4ta48s0tNKQ3kiAwVCD";
            interfaceC732348.ABl(null);
            throw null;
        }
        A03(this.A05);
        this.A00 = 0;
    }

    public final void A07() {
        A06();
        int count = this.A04.size();
        if (0 < count) {
            this.A04.get(0);
            throw new NullPointerException(A01(0, 3, WebSocketProtocol.PAYLOAD_SHORT));
        }
        A03(this.A04);
        this.A00 = 0;
    }

    public final void A08() {
        this.A03.A04(this.A04);
        int count = this.A04.size();
        if (0 < count) {
            this.A04.get(0);
            throw new NullPointerException(A01(0, 3, WebSocketProtocol.PAYLOAD_SHORT));
        }
        this.A04.clear();
    }

    public final void A09() {
        A03(this.A04);
        A03(this.A05);
        this.A00 = 0;
    }

    public final void A0A(C732449 c732449) {
        if (!this.A06) {
            throw new NullPointerException(A01(3, 7, 105));
        }
    }

    public final boolean A0B() {
        return this.A04.size() > 0;
    }

    public final boolean A0C() {
        return (this.A05.isEmpty() || this.A04.isEmpty()) ? false : true;
    }

    public final boolean A0D(int i3) {
        return (this.A00 & i3) != 0;
    }
}
