package com.p346my.target;

import android.content.Context;
import android.os.Build;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: renamed from: com.my.target.d2 */
/* JADX INFO: loaded from: classes8.dex */
public class C17754d2 extends AbstractC17718b2 {

    /* JADX INFO: renamed from: a */
    public final C17735c2 f127983a = new C17735c2();

    /* JADX INFO: renamed from: b */
    public int f127984b;

    /* JADX INFO: renamed from: a */
    public static C17754d2 m116649a() {
        return new C17754d2();
    }

    @Override // com.p346my.target.AbstractC17718b2
    /* JADX INFO: renamed from: a */
    public C17735c2 mo116405a(String str, String str2, Map map, Context context) {
        this.f127984b = 0;
        m116651a(str, context);
        return this.f127983a;
    }

    /* JADX INFO: renamed from: a */
    public final String m116650a(HttpURLConnection httpURLConnection) {
        if (this.f127984b <= 10) {
            try {
                String string = httpURLConnection.getURL().toURI().resolve(new URI(httpURLConnection.getHeaderField(HttpHeaders.LOCATION))).toString();
                boolean z2 = Build.VERSION.SDK_INT < 28 || C17898la.m117275c(string);
                if (!C17898la.m117276d(string) && z2) {
                    return string;
                }
                this.f127983a.f127933d = string;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m116651a(String str, Context context) {
        HttpURLConnection httpURLConnection;
        this.f127983a.f127933d = str;
        AbstractC17864ja.m117087a("HttpStatRequest: Send stat request - " + str);
        C17722b6 c17722b6M116499a = C17722b6.m116499a(context);
        String strM116650a = null;
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setRequestMethod(C13293am.f99294a);
                httpURLConnection.addRequestProperty("User-Agent", System.getProperty("http.agent"));
                httpURLConnection.setInstanceFollowRedirects(false);
                httpURLConnection.setRequestProperty("connection", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                AbstractC17889l1.m117206a(httpURLConnection);
                c17722b6M116499a.m116502b(httpURLConnection);
                int responseCode = httpURLConnection.getResponseCode();
                this.f127983a.f127932c = responseCode;
                InputStream inputStream = httpURLConnection.getInputStream();
                if (inputStream != null) {
                    inputStream.close();
                }
                if (responseCode == 200 || responseCode == 204 || responseCode == 404 || responseCode == 403) {
                    c17722b6M116499a.m116500a(httpURLConnection);
                } else if (responseCode == 302 || responseCode == 301 || responseCode == 303) {
                    this.f127984b++;
                    strM116650a = m116650a(httpURLConnection);
                }
            } catch (Throwable th) {
                th = th;
                C17735c2 c17735c2 = this.f127983a;
                c17735c2.f127930a = false;
                c17735c2.f127934e = th.getMessage();
                AbstractC17864ja.m117087a("HttpStatRequest: Stat request error - " + this.f127983a.f127934e);
            }
        } catch (Throwable th2) {
            th = th2;
            httpURLConnection = null;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        if (strM116650a != null) {
            AbstractC17864ja.m117087a("HttpStatRequest: Redirected to - " + strM116650a);
            m116651a(strM116650a, context);
        }
    }
}
