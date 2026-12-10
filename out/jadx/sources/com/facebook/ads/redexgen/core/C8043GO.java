package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.util.Log;
import com.applovin.exoplayer2.common.base.Ascii;
import com.facebook.ads.internal.protocol.AdPlacementType;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GO */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8043GO extends AbstractC8931Us {
    public static byte[] A02;
    public static String[] A03 = {"dvnbyrX9L5Wlup6c2JnWkpTYBAz3QIun", "ITj", "KqeTcLSx6Zay5vtxcnHqZ", "bGeXa7nDz1byFpBCq22utpLnb", "UYph9iPsD3jee8BOLuPQ6r57rjKJpmVb", "DfaYbRSw6X21pxGApii0qweOJ64z1eNB", "52vckdype7aS5lLwU46sLHF0XTMQAze7", "uuBWL9In1wjj"};
    public final /* synthetic */ C8040GL A00;
    public final /* synthetic */ C9389cN A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 105);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{67, 116, 116, 105, 116, 38, 99, 126, 99, 101, 115, 114, 111, 104, 97, 38, 103, 101, 114, 111, 105, 104, 119, 117, 120, 120, 113, 102, 64, 109, 100, 113, 116, 112, 115, 118, 66, 77, 72, 80, 65, 86, 65, 64, 123, 71, 72, 77, 71, 79, 123, 64, 65, 72, 69, 93, 123, 73, 87, 2, Ascii.CAN, 52, 8, Ascii.f52481EM, Ascii.f52490SO, 10, Ascii.f52492US, 2, Ascii.f52484GS, Ascii.f52490SO, 52, 10, Ascii.CAN, 52, 8, Ascii.f52492US, 10, 52, Ascii.f52484GS, 89, 102, 125, 122, 98, 102, 118, 90, 119};
    }

    static {
        A01();
    }

    public C8043GO(C8040GL c8040gl, C9389cN c9389cN) {
        this.A00 = c8040gl;
        this.A01 = c9389cN;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8507O1
    public final void ABD() {
        this.A00.A0G = true;
        if (this.A00.A0H) {
            this.A00.A0A();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8931Us, com.facebook.ads.redexgen.core.InterfaceC8507O1
    public final void ABV(String str, Map<String, String> map) {
        C71601T c71601tA1Q;
        this.A00.A04.A0E().A45();
        Uri uriA00 = AbstractC8325L5.A00(str);
        map.put(A00(22, 10, 125), AdPlacementType.BANNER.name());
        map.put(A00(80, 8, 122), this.A00.A0I);
        if (this.A00.A03 != null) {
            map.put(A00(59, 21, 2), String.valueOf(this.A00.A03.A17()));
            map.put(A00(36, 23, 77), String.valueOf(this.A00.A03.A0U()));
        }
        C7941Ei c7941Ei = this.A00.A04;
        InterfaceC8208J7 interfaceC8208J7 = this.A00.A05;
        String strA6r = this.A01.A6r();
        if (this.A00.A03 == null) {
            c71601tA1Q = null;
        } else {
            C8040GL c8040gl = this.A00;
            if (A03[2].length() == 26) {
                throw new RuntimeException();
            }
            A03[2] = "FoTEC4l";
            c71601tA1Q = c8040gl.A03.A1Q();
        }
        AbstractC71130h abstractC71130hA00 = C71140i.A00(c7941Ei, interfaceC8208J7, strA6r, uriA00, map, c71601tA1Q);
        EnumC71120g enumC71120gA0C = EnumC71120g.A09;
        if (abstractC71130hA00 != null) {
            try {
                this.A00.A04.A0E().A42();
                enumC71120gA0C = abstractC71130hA00.A0C();
            } catch (Exception e3) {
                Log.e(C8040GL.A0L, A00(0, 22, InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL), e3);
            }
        }
        boolean z2 = ((abstractC71130hA00 instanceof C8045GQ) || (abstractC71130hA00 instanceof C8059Gf)) && AbstractC8385M3.A0g(this.A00.A04, enumC71120gA0C, map);
        String strA00 = A00(32, 4, 123);
        if (A03[4].charAt(4) != 'E') {
            A03[7] = "PCr0bqP";
            if (!strA00.equals(uriA00.getScheme())) {
                return;
            }
        } else {
            A03[2] = "BYDZhEbuDQGN48ANB4gw";
            if (!strA00.equals(uriA00.getScheme())) {
                return;
            }
        }
        if (C71140i.A04(uriA00.getAuthority()) && this.A00.A00 != null && !z2 && enumC71120gA0C != EnumC71120g.A06) {
            C8040GL c8040gl2 = this.A00;
            String[] strArr = A03;
            if (strArr[3].length() != strArr[1].length()) {
                String[] strArr2 = A03;
                strArr2[6] = "91HK9zTWq2DffgxIC51QeSnJfgkGnhrl";
                strArr2[0] = "HjaNeaEM7xFgNIhJT0kTm10VojUFz4RT";
                c8040gl2.A00.ABN(this.A00);
                return;
            }
            String[] strArr3 = A03;
            strArr3[3] = "J3zZp4TimrWeATuA7QTEE5NBu";
            strArr3[1] = "qZL";
            c8040gl2.A00.ABN(this.A00);
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8507O1
    public final void ACA() {
        this.A00.A04.A0E().A46(this.A00.A02 != null);
        if (this.A00.A02 != null) {
            this.A00.A02.A03();
        }
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC8931Us, com.facebook.ads.redexgen.core.InterfaceC8507O1
    public final void ACx() {
        this.A00.A04.A0E().A48();
        this.A00.A02.A07();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8507O1
    public final void AEC() {
    }
}
