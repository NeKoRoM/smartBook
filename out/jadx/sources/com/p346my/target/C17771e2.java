package com.p346my.target;

import android.content.Context;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.e2 */
/* JADX INFO: loaded from: classes7.dex */
public final class C17771e2 extends AbstractC17718b2 {
    /* JADX INFO: renamed from: a */
    public static C17771e2 m116712a() {
        return new C17771e2();
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00d7  */
    @Override // com.p346my.target.AbstractC17718b2
    /* JADX INFO: renamed from: a */
    public C17735c2 mo116405a(String str, String str2, Map map, Context context) {
        HttpURLConnection httpURLConnection;
        StringBuilder sb;
        C17735c2 c17735c2 = new C17735c2();
        C17906m1 c17906m1M117291b = C17906m1.m117291b(context);
        if (c17906m1M117291b == null) {
            AbstractC17864ja.m117087a("HttpVideoRequest: Unable to open disk cache and load/save video " + str);
            c17735c2.f127930a = false;
            return c17735c2;
        }
        String strM117302b = c17906m1M117291b.m117302b(str);
        c17735c2.f127933d = strM117302b;
        if (strM117302b != null) {
            c17735c2.f127931b = true;
            return c17735c2;
        }
        HttpURLConnection httpURLConnection2 = null;
        try {
            AbstractC17864ja.m117087a("HttpVideoRequest: Send video request - " + str);
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("connection", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                AbstractC17889l1.m117206a(httpURLConnection);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                c17735c2.f127932c = responseCode;
                if (responseCode == 200) {
                    File fileM117301b = c17906m1M117291b.m117301b(httpURLConnection.getInputStream(), str);
                    if (fileM117301b != null) {
                        c17735c2.f127933d = fileM117301b.getAbsolutePath();
                    } else {
                        c17735c2.f127930a = false;
                        c17735c2.f127934e = "Video request error - can't save video to disk cache";
                        sb = new StringBuilder();
                        sb.append("HttpVideoRequest: ");
                        sb.append(c17735c2.f127934e);
                    }
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return c17735c2;
                }
                c17735c2.f127930a = false;
                c17735c2.f127934e = "Video request error - response code " + responseCode;
                sb = new StringBuilder();
                sb.append("HttpVideoRequest: ");
                sb.append(c17735c2.f127934e);
                AbstractC17864ja.m117087a(sb.toString());
            } catch (Throwable th) {
                th = th;
                httpURLConnection2 = httpURLConnection;
                c17735c2.f127930a = false;
                c17735c2.f127934e = th.getMessage();
                AbstractC17864ja.m117087a("HttpVideoRequest: Video request error - " + c17735c2.f127934e);
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        return c17735c2;
    }
}
