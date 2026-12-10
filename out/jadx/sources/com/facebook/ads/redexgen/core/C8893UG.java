package com.facebook.ads.redexgen.core;

import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.UG */
/* JADX INFO: loaded from: assets/audience_network.dex */
public class C8893UG implements InterfaceC8604Pa {
    public static byte[] A01;
    public static String[] A02 = {"j0Llx0J1MSgFmdDCajgZS", "WqPPZqRc0dX4AocYH9RDHKNy8FKfctFv", "x4SSjhhb9i0sKdnf0Wf5s", "xtX3gCAokrJDAeXWoUYA8plxhmXwCeOm", "uRKBJqZuIeGTpbClJ99Pe9ZmQekDyja2", "rD1ESZhEMARN2moY0NiI8P2eIcx2KKt8", "vMF11DxP2anc735da3YXnRmNGLge", "xeUiMncNmqcgkFgn7eafy8FxNu3C"};
    public final /* synthetic */ C7755BN A00;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        int i6 = 0;
        while (true) {
            int length = bArrCopyOfRange.length;
            String[] strArr = A02;
            if (strArr[2].length() != strArr[0].length()) {
                throw new RuntimeException();
            }
            String[] strArr2 = A02;
            strArr2[6] = "mcgN6rOfJkIrJEn9BPtko0s6E0JP";
            strArr2[7] = "7NujJgKdrQLNFT4Mmbwt8V3uSlrM";
            if (i6 >= length) {
                return new String(bArrCopyOfRange);
            }
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 20);
            i6++;
        }
    }

    public static void A01() {
        A01 = new byte[]{47, 46, 88, Ascii.ESC, 10, Ascii.f52481EM, Ascii.f52493VT, Ascii.DLE, Ascii.f52484GS, Ascii.f52483FS, Ascii.f52483FS, Ascii.f52490SO, 9, 52, Ascii.f52484GS, 2, Ascii.f52490SO, Ascii.f52483FS};
    }

    static {
        A01();
    }

    public C8893UG(C7755BN c7755bn) {
        this.A00 = c7755bn;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8604Pa
    public final void ADE() {
        C9236Zr context = AbstractC75307i.A00();
        if (context != null) {
            context.A07().AA0(A00(10, 8, 127), AbstractC75628E.A2g, new C75638F(A00(0, 10, 108)));
        }
    }
}
