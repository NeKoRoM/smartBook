package com.p346my.target;

import android.content.Context;
import android.graphics.BitmapFactory;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import okio.Segment;

/* JADX INFO: renamed from: com.my.target.z1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C18133z1 extends AbstractC17718b2 {

    /* JADX INFO: renamed from: a */
    public final C17735c2 f129655a = new C17735c2();

    /* JADX INFO: renamed from: a */
    public static C18133z1 m118384a() {
        return new C18133z1();
    }

    @Override // com.p346my.target.AbstractC17718b2
    /* JADX INFO: renamed from: a */
    public C17735c2 mo116405a(String str, String str2, Map map, Context context) {
        C17906m1 c17906m1M117291b = C17906m1.m117291b(context);
        if (c17906m1M117291b != null) {
            this.f129655a.f127933d = c17906m1M117291b.m117294a(str);
            C17735c2 c17735c2 = this.f129655a;
            if (c17735c2.f127933d != null) {
                c17735c2.f127931b = true;
                return c17735c2;
            }
        } else {
            AbstractC17864ja.m117087a("HttpImageRequest: Unable to open disk cache and get image - " + str);
        }
        m118386a(c17906m1M117291b, str);
        return this.f129655a;
    }

    /* JADX INFO: renamed from: a */
    public final void m118385a(C17906m1 c17906m1, InputStream inputStream, String str) {
        File fileM117297a = c17906m1.m117297a(inputStream, str);
        if (fileM117297a != null) {
            this.f129655a.f127933d = BitmapFactory.decodeFile(fileM117297a.getAbsolutePath());
            return;
        }
        C17735c2 c17735c2 = this.f129655a;
        c17735c2.f127930a = false;
        c17735c2.f127934e = "Image request error - can't save image to disk cache";
        AbstractC17864ja.m117087a("HttpImageRequest: Load in cache error - " + this.f129655a.f127934e);
    }

    /* JADX INFO: renamed from: a */
    public final void m118386a(C17906m1 c17906m1, String str) {
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2 = null;
        try {
            AbstractC17864ja.m117087a("HttpImageRequest: Send image request - " + str);
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("connection", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                AbstractC17889l1.m117206a(httpURLConnection);
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                C17735c2 c17735c2 = this.f129655a;
                c17735c2.f127932c = responseCode;
                if (responseCode == 200) {
                    InputStream inputStream = httpURLConnection.getInputStream();
                    if (c17906m1 != null) {
                        m118385a(c17906m1, inputStream, str);
                    } else {
                        m118387a(inputStream);
                    }
                } else {
                    c17735c2.f127930a = false;
                    c17735c2.f127934e = "Image request error - response code " + responseCode;
                    AbstractC17864ja.m117087a("HttpImageRequest: " + this.f129655a.f127934e);
                }
            } catch (Throwable th) {
                th = th;
                httpURLConnection2 = httpURLConnection;
                C17735c2 c17735c3 = this.f129655a;
                c17735c3.f127930a = false;
                c17735c3.f127934e = th.getMessage();
                AbstractC17864ja.m117087a("HttpImageRequest: Image request error - " + this.f129655a.f127934e);
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m118387a(InputStream inputStream) {
        BufferedInputStream bufferedInputStream = new BufferedInputStream(inputStream, Segment.SIZE);
        this.f129655a.f127933d = BitmapFactory.decodeStream(bufferedInputStream);
        try {
            bufferedInputStream.close();
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("HttpImageRequest: Load in memory error - " + th.getMessage());
        }
    }
}
