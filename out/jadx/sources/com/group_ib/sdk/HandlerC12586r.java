package com.group_ib.sdk;

import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.HashMap;
import java.util.LinkedList;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.r */
/* JADX INFO: loaded from: classes8.dex */
public final class HandlerC12586r extends Handler {

    /* JADX INFO: renamed from: a */
    public final MobileSdkService f94401a;

    /* JADX INFO: renamed from: b */
    public URL f94402b;

    /* JADX INFO: renamed from: c */
    public boolean f94403c;

    /* JADX INFO: renamed from: d */
    public int f94404d;

    /* JADX INFO: renamed from: e */
    public final LinkedList f94405e;

    /* JADX INFO: renamed from: f */
    public JSONObject f94406f;

    /* JADX INFO: renamed from: g */
    public boolean f94407g;

    /* JADX INFO: renamed from: h */
    public boolean f94408h;

    /* JADX INFO: renamed from: com.group_ib.sdk.r$a */
    /* JADX INFO: loaded from: classes5.dex */
    public class a implements X509TrustManager {
        @Override // javax.net.ssl.X509TrustManager
        public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
            try {
                x509CertificateArr[0].checkValidity();
            } catch (Exception unused) {
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
            try {
                x509CertificateArr[0].checkValidity();
            } catch (Exception unused) {
            }
        }

        @Override // javax.net.ssl.X509TrustManager
        public final X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }
    }

    /* JADX INFO: renamed from: com.group_ib.sdk.r$b */
    public class b implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public final boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    public HandlerC12586r(Looper looper, MobileSdkService mobileSdkService) {
        super(looper);
        this.f94402b = null;
        this.f94403c = false;
        this.f94404d = 4000;
        this.f94405e = new LinkedList();
        this.f94406f = null;
        this.f94407g = false;
        this.f94408h = true;
        this.f94401a = mobileSdkService;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0073  */
    /* JADX WARN: Code duplicated, block: B:42:0x0114  */
    /* JADX WARN: Code duplicated, block: B:45:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x0114, please report this as an issue */
    /* JADX INFO: renamed from: a */
    public final HttpsURLConnection m89132a(String str, int i3) {
        HttpsURLConnection httpsURLConnection;
        URL url;
        HttpsURLConnection httpsURLConnection2;
        SSLContext sSLContext;
        boolean z2 = true;
        if (str != null) {
            try {
                char[] cArr = C12548i0.f94288a;
                try {
                    str = URLEncoder.encode(str, C16907C.UTF8_NAME).replaceAll("\\%28", "(").replaceAll("\\%29", ")").replaceAll("\\+", "%20").replaceAll("\\%27", "'").replaceAll("\\%21", "!").replaceAll("\\%7E", "~");
                } catch (UnsupportedEncodingException unused) {
                }
                if (str != null) {
                    url = new URL(this.f94402b.toString() + "&cfids" + C12610x.f94479a + C14170v8.i.f104242b + str);
                } else {
                    url = null;
                }
            } catch (Exception e3) {
                e = e3;
                httpsURLConnection = null;
                url = null;
                z2 = false;
                if (url != null) {
                    C12572n1.m89094h("NetworkAgent", "Failed to open connection to " + url + ": " + e.getMessage());
                }
                httpsURLConnection2 = httpsURLConnection;
                if (httpsURLConnection2 != null) {
                }
                return httpsURLConnection2;
            }
        } else {
            url = null;
        }
        if (url == null) {
            try {
                url = this.f94402b;
            } catch (Exception e4) {
                e = e4;
                httpsURLConnection = null;
                z2 = false;
                if (url != null) {
                    C12572n1.m89094h("NetworkAgent", "Failed to open connection to " + url + ": " + e.getMessage());
                }
                httpsURLConnection2 = httpsURLConnection;
                if (httpsURLConnection2 != null) {
                }
                return httpsURLConnection2;
            }
        }
        httpsURLConnection2 = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        try {
            if (this.f94403c) {
                sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, new TrustManager[]{new a()}, new SecureRandom());
                HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
                HttpsURLConnection.setDefaultHostnameVerifier(new b());
            } else {
                String str2 = C12610x.f94479a;
                sSLContext = SSLContext.getInstance("TLS");
                sSLContext.init(null, null, new SecureRandom());
            }
            httpsURLConnection2.setSSLSocketFactory(sSLContext.getSocketFactory());
            httpsURLConnection2.setRequestMethod(C13293am.f99295b);
            httpsURLConnection2.setDoInput(true);
            httpsURLConnection2.setDoOutput(true);
            httpsURLConnection2.setFixedLengthStreamingMode(i3);
            httpsURLConnection2.setRequestProperty("Content-Type", "application/octet-stream");
            httpsURLConnection2.setConnectTimeout(20000);
            httpsURLConnection2.setReadTimeout(20000);
            String strM88964H = this.f94401a.m88964H();
            if (strM88964H != null) {
                httpsURLConnection2.setRequestProperty("Cookie", strM88964H);
            }
            String str3 = C12610x.f94479a;
            httpsURLConnection2.connect();
            if (Build.VERSION.SDK_INT < 26 && !this.f94407g) {
                C12572n1.m89100n("NetworkAgent", "SSL pinning check is unavailable for current Android OS");
            }
            try {
                this.f94407g = true;
            } catch (Exception e5) {
                e = e5;
                Exception exc = e;
                httpsURLConnection = httpsURLConnection2;
                e = exc;
                if (url != null) {
                    C12572n1.m89094h("NetworkAgent", "Failed to open connection to " + url + ": " + e.getMessage());
                }
                httpsURLConnection2 = httpsURLConnection;
            }
        } catch (Exception e6) {
            e = e6;
            z2 = false;
        }
        if (httpsURLConnection2 != null || z2) {
            return httpsURLConnection2;
        }
        httpsURLConnection2.disconnect();
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final void m89133b() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f94401a.getSystemService("connectivity");
        if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) {
            return;
        }
        JSONObject jSONObject = this.f94405e.isEmpty() ? this.f94406f : (JSONObject) this.f94405e.getFirst();
        if (jSONObject != null) {
            boolean zM89136e = m89136e(jSONObject);
            if (zM89136e) {
                if (jSONObject == this.f94406f) {
                    this.f94406f = null;
                } else {
                    this.f94405e.removeFirst();
                }
                StringBuilder sb = new StringBuilder("packet id ");
                sb.append(jSONObject.hashCode());
                sb.append(" sent successfully, ");
                sb.append(this.f94405e.size() + (this.f94406f != null ? 1 : 0));
                sb.append(" left in queue");
                C12572n1.m89100n("NetworkAgent", sb.toString());
                this.f94404d = (int) (((Math.round(Math.random() * 4000.0d) + 2000) * ((long) (this.f94405e.size() + 1))) / 21);
            } else {
                int i3 = this.f94404d * 2;
                this.f94404d = i3;
                if (i3 > 30000) {
                    this.f94404d = 30000;
                }
            }
            if (this.f94405e.isEmpty() && this.f94406f == null) {
                return;
            }
            if (!this.f94408h && !zM89136e) {
                C12572n1.m89100n("NetworkAgent", "failed to send packet, stop trying in background state");
                return;
            }
            C12572n1.m89100n("NetworkAgent", "next packet will be sent in " + this.f94404d + " ms");
            removeMessages(2);
            sendEmptyMessageDelayed(2, (long) this.f94404d);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m89134c(String str) {
        String str2;
        StringBuilder sb;
        String string;
        String str3 = str + "?as=2.0.b302271022";
        synchronized (C12610x.class) {
            str2 = C12610x.f94485g;
        }
        if (str2 != null) {
            String strReplaceAll = C12610x.m89184l() + '-' + C12610x.m89185m();
            char[] cArr = C12548i0.f94288a;
            try {
                strReplaceAll = URLEncoder.encode(strReplaceAll, C16907C.UTF8_NAME).replaceAll("\\%28", "(").replaceAll("\\%29", ")").replaceAll("\\+", "%20").replaceAll("\\%27", "'").replaceAll("\\%21", "!").replaceAll("\\%7E", "~");
            } catch (UnsupportedEncodingException unused) {
            }
            if (strReplaceAll != null) {
                string = str3 + "&p=" + strReplaceAll;
            } else {
                sb = new StringBuilder();
            }
            this.f94402b = new URL(string);
            this.f94403c = C12548i0.m89047d(this.f94401a);
        }
        sb = new StringBuilder();
        sb.append(str3);
        sb.append("&p=NA-NA");
        string = sb.toString();
        this.f94402b = new URL(string);
        this.f94403c = C12548i0.m89047d(this.f94401a);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m89135d(HttpsURLConnection httpsURLConnection) {
        JSONObject jSONObject;
        JSONObject jSONObject2;
        try {
            InputStream inputStream = httpsURLConnection.getInputStream();
            if (inputStream != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 256);
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                }
                bufferedReader.close();
                JSONObject jSONObject3 = new JSONObject(sb.toString());
                String string = jSONObject3.getString("status");
                if (string != null && string.matches("success") && (jSONObject = jSONObject3.getJSONObject("data")) != null && (jSONObject2 = jSONObject.getJSONObject("cs")) != null) {
                    String string2 = jSONObject2.has("cfids") ? jSONObject2.getString("cfids") : null;
                    String string3 = jSONObject2.has("gssc") ? jSONObject2.getString("gssc") : null;
                    if (string2 != null) {
                        this.f94401a.m88976z(string2, string3);
                        return true;
                    }
                }
            }
        } catch (Exception e3) {
            C12572n1.m89095i("NetworkAgent", "failed to read response from server", e3);
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m89136e(JSONObject jSONObject) {
        String str;
        TrafficStats.setThreadStatsTag(2);
        C12603v0 c12603v0 = this.f94401a.f94152n;
        HttpsURLConnection httpsURLConnectionM89132a = null;
        HashMap mapM89165a = c12603v0 != null ? c12603v0.m89165a() : null;
        if (mapM89165a != null) {
            str = (String) mapM89165a.get("cfids" + C12610x.f94479a);
        } else {
            str = null;
        }
        boolean zM89135d = false;
        try {
            jSONObject.put("cfids", str != null ? str : "");
            byte[] bytes = C12594t.m89149a(jSONObject.toString()).getBytes(C16907C.ASCII_NAME);
            httpsURLConnectionM89132a = m89132a(str, bytes.length);
            if (httpsURLConnectionM89132a != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                httpsURLConnectionM89132a.getOutputStream().write(bytes);
                httpsURLConnectionM89132a.getOutputStream().flush();
                int responseCode = httpsURLConnectionM89132a.getResponseCode();
                C12572n1.m89091e("NetworkAgent", "packet id " + jSONObject.hashCode() + " total elapsed request/response time, ms: " + (System.currentTimeMillis() - jCurrentTimeMillis) + "; response code: " + responseCode + ";\nURL: " + httpsURLConnectionM89132a.getURL());
                if (responseCode == 200) {
                    zM89135d = m89135d(httpsURLConnectionM89132a);
                } else if (responseCode < 500 || responseCode > 505) {
                    C12572n1.m89100n("NetworkAgent", "Server response code " + responseCode + ", skip data");
                    try {
                        InputStream errorStream = httpsURLConnectionM89132a.getErrorStream();
                        if (errorStream != null) {
                            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream), 256);
                            while (bufferedReader.readLine() != null) {
                            }
                            bufferedReader.close();
                        }
                    } catch (IOException e3) {
                        C12572n1.m89094h("NetworkAgent", "failed to read error from " + httpsURLConnectionM89132a.getURL() + ": " + e3.getMessage());
                    }
                    zM89135d = true;
                } else {
                    C12572n1.m89100n("NetworkAgent", "Server response code: " + responseCode + ", retry later");
                    try {
                        InputStream errorStream2 = httpsURLConnectionM89132a.getErrorStream();
                        if (errorStream2 != null) {
                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream2), 256);
                            while (bufferedReader2.readLine() != null) {
                            }
                            bufferedReader2.close();
                        }
                    } catch (IOException e4) {
                        C12572n1.m89094h("NetworkAgent", "failed to read error from " + httpsURLConnectionM89132a.getURL() + ": " + e4.getMessage());
                    }
                }
            }
        } catch (Exception e5) {
            C12572n1.m89094h("NetworkAgent", "error while trying to send data over INET: " + e5.getMessage());
        }
        if (httpsURLConnectionM89132a != null) {
            httpsURLConnectionM89132a.disconnect();
        }
        return zM89135d;
    }

    /* JADX INFO: renamed from: f */
    public final void m89137f(JSONObject jSONObject) {
        sendMessage(obtainMessage(5, jSONObject));
    }

    /* JADX INFO: renamed from: g */
    public final synchronized boolean m89138g() {
        return this.f94405e.isEmpty() && this.f94406f == null;
    }

    /* JADX INFO: renamed from: h */
    public final void m89139h(JSONObject jSONObject) {
        sendMessage(obtainMessage(4, jSONObject));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.os.Handler
    public final synchronized void handleMessage(Message message) {
        try {
            try {
                switch (message.what) {
                    case 1:
                        this.f94407g = false;
                        removeMessages(2);
                        m89133b();
                        break;
                    case 2:
                        m89133b();
                        break;
                    case 3:
                        C12572n1.m89100n("NetworkAgent", "got signal to QUIT");
                        getLooper().quit();
                        break;
                    case 4:
                        Object obj = message.obj;
                        if (obj instanceof JSONObject) {
                            this.f94405e.add((JSONObject) obj);
                            while (this.f94405e.size() > 20) {
                                this.f94405e.removeFirst();
                            }
                            this.f94406f = null;
                            C12572n1.m89100n("NetworkAgent", "packet id " + message.obj.hashCode() + " added, queue size: " + this.f94405e.size());
                            if (this.f94405e.size() == 1) {
                                m89133b();
                            }
                        }
                        break;
                    case 5:
                        if ((message.obj instanceof JSONObject) && this.f94405e.isEmpty() && this.f94406f == null) {
                            C12572n1.m89100n("NetworkAgent", "keep-alive packet id " + message.obj.hashCode() + " added, queue size: 1");
                            this.f94406f = (JSONObject) message.obj;
                            m89133b();
                        }
                        break;
                    case 6:
                        this.f94408h = true;
                        m89133b();
                        break;
                    case 7:
                        this.f94408h = false;
                        break;
                }
            } catch (Exception e3) {
                C12572n1.m89095i("NetworkAgent", "handleMessage: ", e3);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
