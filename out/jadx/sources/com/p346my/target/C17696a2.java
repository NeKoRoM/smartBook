package com.p346my.target;

import android.content.Context;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedWriter;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.a2 */
/* JADX INFO: loaded from: classes4.dex */
public class C17696a2 extends AbstractC17718b2 {
    /* JADX INFO: renamed from: a */
    public static C17696a2 m116404a() {
        return new C17696a2();
    }

    @Override // com.p346my.target.AbstractC17718b2
    /* JADX INFO: renamed from: a */
    public C17735c2 mo116405a(String str, String str2, Map map, Context context) {
        C17735c2 c17735c2 = new C17735c2();
        if (str2 == null) {
            AbstractC17864ja.m117087a("HttpLogRequest: Can't send log request - body is null");
            c17735c2.f127930a = false;
            return c17735c2;
        }
        AbstractC17864ja.m117087a("HttpLogRequest: Send log request");
        HttpURLConnection httpURLConnection = null;
        try {
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection2.setUseCaches(false);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setConnectTimeout(5000);
                httpURLConnection2.setReadTimeout(5000);
                httpURLConnection2.setRequestMethod(C13293am.f99295b);
                httpURLConnection2.setRequestProperty("Content-Type", "text/html; charset=utf-8");
                httpURLConnection2.setRequestProperty("connection", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                AbstractC17889l1.m117206a(httpURLConnection2);
                httpURLConnection2.connect();
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(outputStream, StandardCharsets.UTF_8));
                bufferedWriter.write(str2);
                bufferedWriter.flush();
                bufferedWriter.close();
                outputStream.close();
                httpURLConnection2.getInputStream().close();
                httpURLConnection2.disconnect();
            } catch (Throwable th) {
                th = th;
                httpURLConnection = httpURLConnection2;
                try {
                    c17735c2.f127930a = false;
                    c17735c2.f127934e = th.getMessage();
                    AbstractC17864ja.m117087a("HttpLogRequest: Log request error - " + c17735c2.f127934e);
                } finally {
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
        return c17735c2;
    }
}
