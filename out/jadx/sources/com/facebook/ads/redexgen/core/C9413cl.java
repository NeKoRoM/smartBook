package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.text.TextUtils;
import com.json.InterfaceC13347c3;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cl */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C9413cl extends AbstractC71130h {
    public static byte[] A02;
    public static final String A03;
    public final Uri A00;
    public final Map<String, String> A01;

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A02, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 87);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A02 = new byte[]{52, 54, 45, 51, 54, 45, 56, 61, -32, -27, -36, -47};
    }

    static {
        A01();
        A03 = C9413cl.class.getSimpleName();
    }

    public C9413cl(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, Uri uri, Map<String, String> mExtraData) {
        super(c9237Zs, interfaceC8208J7, str);
        this.A00 = uri;
        this.A01 = mExtraData;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC71130h
    public final EnumC71120g A0C() {
        EnumC8210J9 enumC8210J9 = EnumC8210J9.A05;
        String queryParameter = this.A00.getQueryParameter(A00(0, 8, InterfaceC13347c3.d.b.f99516g));
        if (!TextUtils.isEmpty(queryParameter)) {
            try {
                enumC8210J9 = EnumC8210J9.values()[Integer.valueOf(queryParameter).intValue()];
            } catch (Exception unused) {
            }
        }
        super.A01.AAL(this.A02, this.A01, this.A00.getQueryParameter(A00(8, 4, 21)), enumC8210J9);
        return EnumC71120g.A09;
    }
}
