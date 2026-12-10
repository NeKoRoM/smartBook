package com.bytedance.adsdk.p085Sg.AlY;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public class YFl implements AlY {
    private final HttpURLConnection YFl;

    public YFl(HttpURLConnection httpURLConnection) {
        this.YFl = httpURLConnection;
    }

    private String YFl(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb.append(line);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }

    @Override // com.bytedance.adsdk.p085Sg.AlY.AlY
    public String AlY() {
        try {
            if (YFl()) {
                return null;
            }
            return "Unable to fetch " + this.YFl.getURL() + ". Failed with " + this.YFl.getResponseCode() + "\n" + YFl(this.YFl);
        } catch (IOException e3) {
            return e3.getMessage();
        }
    }

    @Override // com.bytedance.adsdk.p085Sg.AlY.AlY
    /* JADX INFO: renamed from: Sg */
    public InputStream mo56137Sg() throws IOException {
        return this.YFl.getInputStream();
    }

    @Override // com.bytedance.adsdk.p085Sg.AlY.AlY
    public boolean YFl() {
        try {
            return this.YFl.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.YFl.disconnect();
    }

    @Override // com.bytedance.adsdk.p085Sg.AlY.AlY
    /* JADX INFO: renamed from: tN */
    public String mo56138tN() {
        return this.YFl.getContentType();
    }
}
