package com.pgl.ssdk;

import android.content.Context;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.Locale;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: renamed from: com.pgl.ssdk.G */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC18296G {

    /* JADX INFO: renamed from: a */
    private String f130439a;

    /* JADX INFO: renamed from: c */
    private int f130441c;

    /* JADX INFO: renamed from: d */
    private int f130442d;

    /* JADX INFO: renamed from: e */
    private byte[] f130443e;

    /* JADX INFO: renamed from: b */
    public String f130440b = "";

    /* JADX INFO: renamed from: f */
    private int f130444f = -1;

    /* JADX INFO: renamed from: g */
    private byte[] f130445g = null;

    /* JADX INFO: renamed from: h */
    private int f130446h = 10000;

    /* JADX INFO: renamed from: i */
    private int f130447i = 2;

    /* JADX INFO: renamed from: j */
    private int f130448j = 0;

    /* JADX INFO: renamed from: k */
    private boolean f130449k = false;

    /* JADX INFO: renamed from: l */
    private HttpURLConnection f130450l = null;

    /* JADX INFO: renamed from: m */
    private Runnable f130451m = new a();

    /* JADX INFO: renamed from: com.pgl.ssdk.G$a */
    /* JADX INFO: loaded from: classes5.dex */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (AbstractC18296G.this.m119212a() || AbstractC18296G.this.f130448j >= AbstractC18296G.this.f130447i) {
                return;
            }
            AbstractC18296G.m119215c(AbstractC18296G.this);
            HandlerC18306Q handlerC18306QM119234b = C18302M.m119232a().m119234b();
            if (handlerC18306QM119234b != null) {
                handlerC18306QM119234b.post(this);
            }
        }
    }

    public AbstractC18296G(Context context, String str) {
        this.f130439a = (str == null || str.length() <= 0) ? "" : str;
    }

    /* JADX INFO: renamed from: a */
    private void m119211a(int i3) {
        String str;
        if (i3 != 1) {
            str = i3 != 2 ? "" : "application/octet-stream";
        } else {
            str = "application/json; charset=utf-8";
        }
        if (str.length() > 0) {
            this.f130450l.addRequestProperty("Content-Type", str);
        }
        this.f130450l.addRequestProperty("Cookie", "sessionid=" + this.f130439a);
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                this.f130450l.addRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, Locale.getDefault().toString() + StringUtils.COMMA + language + ";q=0.9");
                return;
            }
            this.f130450l.addRequestProperty(HttpHeaders.ACCEPT_LANGUAGE, Locale.getDefault().toString() + StringUtils.COMMA + language + ";q=0.9,en-US;q=0.6,en;q=0.4");
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:46:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d8 A[PHI: r1 r3
      0x00d8: PHI (r1v2 java.net.HttpURLConnection) = (r1v1 java.net.HttpURLConnection), (r1v5 java.net.HttpURLConnection) binds: [B:50:0x00d6, B:44:0x00cc] A[DONT_GENERATE, DONT_INLINE]
      0x00d8: PHI (r3v1 boolean) = (r3v0 boolean), (r3v6 boolean) binds: [B:50:0x00d6, B:44:0x00cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:53:0x00e0  */
    /* JADX INFO: renamed from: a */
    public boolean m119212a() {
        HttpURLConnection httpURLConnection;
        boolean z2;
        String str;
        InputStream inputStream;
        boolean z3 = false;
        try {
            URL url = new URL(this.f130440b);
            if (this.f130449k) {
                HttpsURLConnection.setDefaultSSLSocketFactory(SSLContext.getInstance("TLS").getSocketFactory());
                this.f130450l = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection(Proxy.NO_PROXY)));
            } else {
                this.f130450l = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            }
            this.f130450l.setConnectTimeout(this.f130446h);
            this.f130450l.setReadTimeout(this.f130446h);
            int i3 = this.f130441c;
            z2 = true;
            if (i3 == 1) {
                str = C13293am.f99295b;
            } else if (i3 == 3) {
                str = "PUT";
            } else if (i3 == 4) {
                str = "DELETE";
            } else if (i3 != 5) {
                str = i3 != 6 ? C13293am.f99294a : "TRACE";
            } else {
                str = "HEAD";
            }
            this.f130450l.setRequestMethod(str);
            m119211a(this.f130442d);
            byte[] bArr = this.f130443e;
            if (bArr != null && bArr.length > 0) {
                this.f130450l.setDoOutput(true);
                OutputStream outputStream = this.f130450l.getOutputStream();
                outputStream.write(this.f130443e);
                outputStream.flush();
                outputStream.close();
            }
            this.f130450l.connect();
            try {
                this.f130444f = this.f130450l.getResponseCode();
                inputStream = this.f130450l.getInputStream();
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    byte[] bArr2 = new byte[1024];
                    while (true) {
                        int i4 = inputStream.read(bArr2, 0, 1024);
                        if (i4 <= 0) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i4);
                    }
                    this.f130445g = byteArrayOutputStream.toByteArray();
                } catch (Throwable unused) {
                    if (inputStream != null) {
                    }
                    httpURLConnection = this.f130450l;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                        this.f130450l = null;
                        z3 = z2;
                    } else {
                        z3 = true;
                    }
                    if (z3) {
                        mo119207a(this.f130444f, this.f130445g);
                    }
                    return z3;
                }
            } catch (Throwable unused2) {
                inputStream = null;
            }
            inputStream.close();
            httpURLConnection = this.f130450l;
            if (httpURLConnection != null) {
                httpURLConnection.disconnect();
                this.f130450l = null;
                z3 = z2;
            } else {
                z3 = true;
            }
        } catch (Throwable unused3) {
            HttpURLConnection httpURLConnection2 = this.f130450l;
            if (httpURLConnection2 != null) {
                httpURLConnection = httpURLConnection2;
                z2 = false;
                httpURLConnection.disconnect();
                this.f130450l = null;
                z3 = z2;
            }
        }
        if (z3) {
            mo119207a(this.f130444f, this.f130445g);
        }
        return z3;
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ int m119215c(AbstractC18296G abstractC18296G) {
        int i3 = abstractC18296G.f130448j;
        abstractC18296G.f130448j = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: a */
    public void m119217a(int i3, int i4, byte[] bArr) {
        HandlerC18306Q handlerC18306QM119234b;
        this.f130441c = i3;
        this.f130442d = i4;
        this.f130443e = bArr;
        Runnable runnable = this.f130451m;
        if (runnable == null || (handlerC18306QM119234b = C18302M.m119232a().m119234b()) == null) {
            return;
        }
        handlerC18306QM119234b.post(runnable);
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo119207a(int i3, byte[] bArr);
}
