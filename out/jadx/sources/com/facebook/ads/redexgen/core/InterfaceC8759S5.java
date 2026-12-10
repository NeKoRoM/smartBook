package com.facebook.ads.redexgen.core;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.S5 */
/* JADX INFO: loaded from: assets/audience_network.dex */
public interface InterfaceC8759S5 {
    boolean ABv(C8757S3 c8757s3);

    HttpURLConnection AEH(String str, Proxy proxy) throws IOException;

    InputStream AEI(HttpURLConnection httpURLConnection) throws IOException;

    OutputStream AEJ(HttpURLConnection httpURLConnection) throws IOException;

    void AEZ(HttpURLConnection httpURLConnection, EnumC8755S1 enumC8755S1, String str) throws IOException;

    byte[] AEr(InputStream inputStream) throws IOException;

    void AHj(OutputStream outputStream, byte[] bArr) throws IOException;
}
