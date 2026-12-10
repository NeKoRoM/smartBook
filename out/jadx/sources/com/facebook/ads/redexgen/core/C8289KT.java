package com.facebook.ads.redexgen.core;

import android.util.Log;
import com.google.android.gms.drive.MetadataChangeSet;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.KT */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8289KT implements InterfaceC8743Rp {
    public static byte[] A04;
    public int A00;
    public String A01;
    public Map<String, List<String>> A02;
    public byte[] A03;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A04, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] ^ i5) ^ MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A04 = new byte[]{72, 99, 114, 113, 105, 116, 109, 38, 99, 116, 116, 105, 116};
    }

    public C8289KT(HttpURLConnection httpURLConnection, byte[] bArr) {
        try {
            this.A00 = httpURLConnection.getResponseCode();
            this.A01 = httpURLConnection.getURL().toString();
        } catch (IOException e3) {
            Log.e(getClass().getSimpleName(), A00(0, 13, 122), e3);
        }
        this.A02 = httpURLConnection.getHeaderFields();
        this.A03 = bArr;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8743Rp
    public final byte[] A6W() {
        return this.A03;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8743Rp
    public final String A6X() {
        if (this.A03 != null) {
            return new String(this.A03);
        }
        return null;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8743Rp
    public final Map<String, List<String>> A7X() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8743Rp
    public final int A8R() {
        return this.A00;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8743Rp
    public final String getUrl() {
        return this.A01;
    }
}
