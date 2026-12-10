package com.google.firebase.crashlytics.internal.network;

import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.json.C13293am;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.net.ssl.HttpsURLConnection;
import okio.Segment;

/* JADX INFO: loaded from: classes8.dex */
public class HttpGetRequest {

    /* JADX INFO: renamed from: a */
    private final String f89827a;

    /* JADX INFO: renamed from: b */
    private final Map f89828b;

    /* JADX INFO: renamed from: c */
    private final Map f89829c = new HashMap();

    public HttpGetRequest(String str, Map map) {
        this.f89827a = str;
        this.f89828b = map;
    }

    /* JADX INFO: renamed from: a */
    private String m83538a(Map map) {
        StringBuilder sb = new StringBuilder();
        Iterator it = map.entrySet().iterator();
        Map.Entry entry = (Map.Entry) it.next();
        sb.append((String) entry.getKey());
        sb.append(C14170v8.i.f104242b);
        sb.append(entry.getValue() != null ? URLEncoder.encode((String) entry.getValue(), C16907C.UTF8_NAME) : "");
        while (it.hasNext()) {
            Map.Entry entry2 = (Map.Entry) it.next();
            sb.append(C14170v8.i.f104244c);
            sb.append((String) entry2.getKey());
            sb.append(C14170v8.i.f104242b);
            sb.append(entry2.getValue() != null ? URLEncoder.encode((String) entry2.getValue(), C16907C.UTF8_NAME) : "");
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: b */
    private String m83539b(String str, Map map) {
        String strM83538a = m83538a(map);
        if (strM83538a.isEmpty()) {
            return str;
        }
        if (!str.contains("?")) {
            return str + "?" + strM83538a;
        }
        if (!str.endsWith(C14170v8.i.f104244c)) {
            strM83538a = C14170v8.i.f104244c + strM83538a;
        }
        return str + strM83538a;
    }

    /* JADX INFO: renamed from: e */
    private String m83540e(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C16907C.UTF8_NAME));
        char[] cArr = new char[Segment.SIZE];
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i3 = bufferedReader.read(cArr);
            if (i3 == -1) {
                return sb.toString();
            }
            sb.append(cArr, 0, i3);
        }
    }

    /* JADX INFO: renamed from: c */
    public HttpResponse m83541c() throws Throwable {
        HttpsURLConnection httpsURLConnection;
        CrashlyticsWorkers.m83011d();
        InputStream inputStream = null;
        String strM83540e = null;
        inputStream = null;
        try {
            String strM83539b = m83539b(this.f89827a, this.f89828b);
            Logger.m82701f().m82708i("GET Request URL: " + strM83539b);
            httpsURLConnection = (HttpsURLConnection) new URL(strM83539b).openConnection();
            try {
                httpsURLConnection.setReadTimeout(10000);
                httpsURLConnection.setConnectTimeout(10000);
                httpsURLConnection.setRequestMethod(C13293am.f99294a);
                for (Map.Entry entry : this.f89829c.entrySet()) {
                    httpsURLConnection.addRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
                httpsURLConnection.connect();
                int responseCode = httpsURLConnection.getResponseCode();
                InputStream inputStream2 = httpsURLConnection.getInputStream();
                if (inputStream2 != null) {
                    try {
                        strM83540e = m83540e(inputStream2);
                    } catch (Throwable th) {
                        th = th;
                        inputStream = inputStream2;
                        if (inputStream != null) {
                            inputStream.close();
                        }
                        if (httpsURLConnection != null) {
                            httpsURLConnection.disconnect();
                        }
                        throw th;
                    }
                }
                if (inputStream2 != null) {
                    inputStream2.close();
                }
                httpsURLConnection.disconnect();
                return new HttpResponse(responseCode, strM83540e);
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            httpsURLConnection = null;
        }
    }

    /* JADX INFO: renamed from: d */
    public HttpGetRequest m83542d(String str, String str2) {
        this.f89829c.put(str, str2);
        return this;
    }
}
