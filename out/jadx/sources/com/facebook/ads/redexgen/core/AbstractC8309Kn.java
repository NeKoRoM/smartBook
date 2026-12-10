package com.facebook.ads.redexgen.core;

import android.util.Log;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.util.Arrays;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Kn */
/* JADX INFO: loaded from: assets/audience_network.dex */
public abstract class AbstractC8309Kn implements InterfaceC8759S5 {
    public static byte[] A01;
    public final InterfaceC8760S6 A00;

    static {
        A01();
    }

    public static String A00(int i3, int i4, int i5) {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(A01, i3, i3 + i4);
        for (int i6 = 0; i6 < bArrCopyOfRange.length; i6++) {
            bArrCopyOfRange[i6] = (byte) ((bArrCopyOfRange[i6] - i5) - 25);
        }
        return new String(bArrCopyOfRange);
    }

    public static void A01() {
        A01 = new byte[]{108, -114, -114, -112, -101, -97, 88, 110, -109, -116, -99, -98, -112, -97, -42, -11, 7, -3, -9, -26, -7, 5, 9, -7, 7, 8, -36, -11, 2, -8, 0, -7, 6, -62, 3, 2, -39, 6, 6, 3, 6, -126, -82, -83, -77, -92, -83, -77, 108, -109, -72, -81, -92, -126, -127, 115, 90, 101};
    }

    public AbstractC8309Kn(InterfaceC8760S6 interfaceC8760S6) {
        this.A00 = interfaceC8760S6;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8759S5
    public final boolean ABv(C8757S3 c8757s3) {
        InterfaceC8743Rp interfaceC8743RpA00 = c8757s3.A00();
        if (this.A00.A9X()) {
            Log.e(AbstractC8309Kn.class.getSimpleName(), A00(14, 27, 123), c8757s3);
        }
        if (interfaceC8743RpA00 != null && interfaceC8743RpA00.A8R() > 0) {
            return true;
        }
        return false;
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8759S5
    public final HttpURLConnection AEH(String str, Proxy proxy) throws IOException {
        URL url = new URL(str);
        if (proxy == null) {
            return (HttpURLConnection) url.openConnection();
        }
        return (HttpURLConnection) url.openConnection(proxy);
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8759S5
    public final InputStream AEI(HttpURLConnection httpURLConnection) throws IOException {
        return httpURLConnection.getInputStream();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8759S5
    public final OutputStream AEJ(HttpURLConnection httpURLConnection) throws IOException {
        return httpURLConnection.getOutputStream();
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8759S5
    public final void AEZ(HttpURLConnection httpURLConnection, EnumC8755S1 enumC8755S1, String str) throws IOException {
        httpURLConnection.setRequestMethod(enumC8755S1.A03());
        httpURLConnection.setDoOutput(enumC8755S1.A05());
        httpURLConnection.setDoInput(enumC8755S1.A04());
        if (str != null) {
            httpURLConnection.setRequestProperty(A00(41, 12, 38), str);
        }
        httpURLConnection.setRequestProperty(A00(0, 14, 18), A00(53, 5, 20));
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8759S5
    public final byte[] AEr(InputStream inputStream) throws IOException {
        byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i3 = inputStream.read(bArr);
            if (i3 != -1) {
                byteArrayOutputStream.write(bArr, 0, i3);
            } else {
                byteArrayOutputStream.flush();
                byte[] data = byteArrayOutputStream.toByteArray();
                return data;
            }
        }
    }

    @Override // com.facebook.ads.redexgen.core.InterfaceC8759S5
    public final void AHj(OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(bArr);
    }
}
