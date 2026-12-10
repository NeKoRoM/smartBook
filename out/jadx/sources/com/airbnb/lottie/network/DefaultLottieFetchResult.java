package com.airbnb.lottie.network;

import androidx.annotation.RestrictTo;
import com.airbnb.lottie.utils.Logger;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

/* JADX INFO: loaded from: classes13.dex */
@RestrictTo
public class DefaultLottieFetchResult implements LottieFetchResult {

    /* JADX INFO: renamed from: b */
    private final HttpURLConnection f51652b;

    public DefaultLottieFetchResult(HttpURLConnection httpURLConnection) {
        this.f51652b = httpURLConnection;
    }

    /* JADX INFO: renamed from: a */
    private String m44133a(HttpURLConnection httpURLConnection) {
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

    @Override // com.airbnb.lottie.network.LottieFetchResult
    /* JADX INFO: renamed from: A */
    public String mo44134A() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f51652b.getURL() + ". Failed with " + this.f51652b.getResponseCode() + "\n" + m44133a(this.f51652b);
        } catch (IOException e3) {
            Logger.m44310d("get error failed ", e3);
            return e3.getMessage();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f51652b.disconnect();
    }

    @Override // com.airbnb.lottie.network.LottieFetchResult
    /* JADX INFO: renamed from: d1 */
    public String mo44135d1() {
        return this.f51652b.getContentType();
    }

    @Override // com.airbnb.lottie.network.LottieFetchResult
    /* JADX INFO: renamed from: g1 */
    public InputStream mo44136g1() {
        return this.f51652b.getInputStream();
    }

    @Override // com.airbnb.lottie.network.LottieFetchResult
    public boolean isSuccessful() {
        try {
            return this.f51652b.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }
}
