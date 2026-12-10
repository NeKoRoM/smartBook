package com.facebook.ads.redexgen.core;

import android.net.Uri;
import android.text.TextUtils;
import com.applovin.exoplayer2.common.base.Ascii;
import java.util.Arrays;
import java.util.Map;
import okio.Utf8;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ga */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8055Ga extends AbstractC9414cm {
    public static byte[] A03;
    public Map<String, String> A00;
    public boolean A01;
    public final Uri A02;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A03, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ 77);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A03 = new byte[]{88, 93, 90, 95, 59, 60, 39, 58, 45, Ascii.ETB, 61, 58, 36, Ascii.ETB, Utf8.REPLACEMENT_BYTE, 45, 42, Ascii.ETB, 46, 41, 36, 36, 42, 41, 43, 35};
    }

    public C8055Ga(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, Uri uri, Map<String, String> mExtraData) {
        super(c9237Zs, interfaceC8208J7, str, null, true, true);
        this.A02 = uri;
        this.A00 = mExtraData;
    }

    public C8055Ga(C9237Zs c9237Zs, InterfaceC8208J7 interfaceC8208J7, String str, Uri uri, Map<String, String> mExtraData, boolean z2) {
        this(c9237Zs, interfaceC8208J7, str, uri, mExtraData);
        this.A01 = z2;
    }

    @Override // com.facebook.ads.redexgen.core.AbstractC9414cm
    public final EnumC71120g A0D() {
        A0E(this.A00, null);
        return EnumC71120g.A09;
    }

    public final Uri A0G() {
        String queryParameter = this.A02.getQueryParameter(A00(4, 22, 5));
        if (this.A01 && !TextUtils.isEmpty(queryParameter)) {
            return AbstractC8325L5.A00(queryParameter);
        }
        Uri uri = this.A02;
        String url = A00(0, 4, 121);
        return AbstractC8325L5.A00(uri.getQueryParameter(url));
    }
}
