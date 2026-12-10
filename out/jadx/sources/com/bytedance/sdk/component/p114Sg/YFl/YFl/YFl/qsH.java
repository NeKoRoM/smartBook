package com.bytedance.sdk.component.p114Sg.YFl.YFl.YFl;

import com.bytedance.sdk.component.p114Sg.YFl.NjR;
import com.bytedance.sdk.component.p114Sg.YFl.rkt;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes4.dex */
public class qsH extends rkt {

    /* JADX INFO: renamed from: Sg */
    InputStream f63995Sg;
    HttpURLConnection YFl;

    qsH(HttpURLConnection httpURLConnection) throws IOException {
        this.YFl = httpURLConnection;
        this.f63995Sg = new C5949vc(httpURLConnection.getInputStream(), httpURLConnection);
    }

    qsH(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.YFl = httpURLConnection;
        this.f63995Sg = new C5949vc(inputStream, httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.rkt
    public byte[] AlY() {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int i3 = this.f63995Sg.read(bArr);
                if (i3 == -1) {
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.rkt
    /* JADX INFO: renamed from: Sg */
    public String mo56855Sg() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f63995Sg));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    String string = stringBuffer.toString();
                    close();
                    return string;
                }
                stringBuffer.append(line + "\n");
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.rkt
    public long YFl() {
        try {
            return this.YFl.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.rkt, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.f63995Sg.close();
            this.YFl.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.rkt
    /* JADX INFO: renamed from: tN */
    public InputStream mo56856tN() {
        return this.f63995Sg;
    }

    @Override // com.bytedance.sdk.component.p114Sg.YFl.rkt
    /* JADX INFO: renamed from: wN */
    public NjR mo56857wN() {
        if (this.YFl.getContentType() != null) {
            return NjR.YFl(this.YFl.getContentType());
        }
        return null;
    }
}
