package com.p346my.tracker.obfuscated;

import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;

/* JADX INFO: renamed from: com.my.tracker.obfuscated.x */
/* JADX INFO: loaded from: classes7.dex */
public final class C18266x extends AbstractC18275z<String> {
    C18266x() {
    }

    /* JADX WARN: Type inference failed for: r3v16, types: [T, java.lang.String] */
    @Override // com.p346my.tracker.obfuscated.AbstractC18275z
    /* JADX INFO: renamed from: a */
    public AbstractC18275z.b<String> mo118725a(String str) {
        Throwable th;
        HttpURLConnection httpURLConnection;
        AbstractC18275z.b<String> bVarM119111c = AbstractC18275z.b.m119111c();
        BufferedReader bufferedReader = null;
        try {
            C18276z0.m119114a("HttpGetRequest: send request to " + str);
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setConnectTimeout(3000);
                httpURLConnection.setReadTimeout(3000);
                httpURLConnection.setRequestMethod(C13293am.f99294a);
                int responseCode = httpURLConnection.getResponseCode();
                C18276z0.m119114a("HttpGetRequest: response received with response code: " + responseCode);
                bVarM119111c.f130351a = responseCode == 200;
                try {
                    C18276z0.m119114a("HttpGetRequest: processing server response");
                    BufferedReader bufferedReader2 = bVarM119111c.f130351a ? new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream())) : new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader2.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    if (sb.length() > 0) {
                        bVarM119111c.f130352b = sb.toString();
                    } else {
                        C18276z0.m119114a("HttpGetRequest: response data is empty");
                    }
                    bufferedReader2.close();
                } catch (Throwable th2) {
                    if (0 != 0) {
                        bufferedReader.close();
                    }
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                try {
                    C18276z0.m119115a("HttpGetRequest: error", th);
                    bVarM119111c.f130351a = false;
                    bVarM119111c.f130353c = "HttpGetRequest: error while sending data";
                    return bVarM119111c;
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th4) {
            th = th4;
            httpURLConnection = null;
        }
        return bVarM119111c;
    }
}
