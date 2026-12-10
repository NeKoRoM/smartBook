package com.group_ib.sdk;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.TrafficStats;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Base64;
import android.util.Log;
import com.applovin.sdk.AppLovinEventTypes;
import com.bytedance.sdk.component.embedapplog.BuildConfig;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.unity3d.services.core.p349di.ServiceProvider;
import java.io.BufferedReader;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import java.util.Iterator;
import java.util.LinkedList;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.t1 */
/* JADX INFO: loaded from: classes8.dex */
public final class HandlerC12596t1 extends Handler {

    /* JADX INFO: renamed from: r */
    public static final /* synthetic */ boolean f94436r = true;

    /* JADX INFO: renamed from: a */
    public final Context f94437a;

    /* JADX INFO: renamed from: b */
    public String f94438b;

    /* JADX INFO: renamed from: c */
    public final LinkedList f94439c;

    /* JADX INFO: renamed from: d */
    public final LinkedList f94440d;

    /* JADX INFO: renamed from: e */
    public final C12542h f94441e;

    /* JADX INFO: renamed from: f */
    public boolean f94442f;

    /* JADX INFO: renamed from: g */
    public int f94443g;

    /* JADX INFO: renamed from: h */
    public final C12604v1 f94444h;

    /* JADX INFO: renamed from: i */
    public final C12604v1 f94445i;

    /* JADX INFO: renamed from: j */
    public Cipher f94446j;

    /* JADX INFO: renamed from: k */
    public SecureRandom f94447k;

    /* JADX INFO: renamed from: l */
    public final SecretKeySpec f94448l;

    /* JADX INFO: renamed from: m */
    public final boolean f94449m;

    /* JADX INFO: renamed from: n */
    public boolean f94450n;

    /* JADX INFO: renamed from: o */
    public boolean f94451o;

    /* JADX INFO: renamed from: p */
    public boolean f94452p;

    /* JADX INFO: renamed from: q */
    public long f94453q;

    public HandlerC12596t1(Looper looper, Context context, int i3) {
        byte[] bArrDecode;
        super(looper);
        this.f94442f = true;
        this.f94443g = 5000;
        this.f94446j = null;
        this.f94447k = null;
        this.f94448l = null;
        this.f94450n = false;
        this.f94451o = false;
        this.f94452p = false;
        this.f94453q = 0L;
        this.f94437a = context;
        this.f94439c = new LinkedList();
        this.f94440d = new LinkedList();
        this.f94441e = new C12542h(context, C12572n1.f94343d, i3 != 6 ? 2 : 1);
        this.f94444h = new C12604v1();
        this.f94445i = new C12604v1();
        String strM88981b = C12508a0.m88981b(14);
        if (strM88981b != null && (bArrDecode = Base64.decode(strM88981b, 2)) != null) {
            this.f94448l = new SecretKeySpec(bArrDecode, "AES");
        }
        this.f94449m = C12548i0.m89047d(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m89151a() {
        NetworkInfo activeNetworkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f94437a.getSystemService("connectivity");
        boolean z2 = (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
        this.f94442f = z2;
        if (z2 && this.f94452p) {
            if (this.f94444h.m89168b()) {
                try {
                    C12542h c12542h = this.f94441e;
                    C12604v1 c12604v1 = this.f94444h;
                    synchronized (c12542h) {
                        if (c12604v1 != null) {
                            c12604v1.m89167a(205000);
                            int i3 = 0;
                            while (i3 < 204800) {
                                int iM89028a = c12542h.m89028a(c12604v1);
                                if (iM89028a == 0) {
                                    break;
                                } else {
                                    i3 += iM89028a;
                                }
                            }
                        }
                    }
                } catch (Exception e3) {
                    m89153c("Failed to read logs from disk", e3);
                }
            }
            if (this.f94444h.m89168b()) {
                m89152b("no DISK messages, send control message in 30 mins");
                removeMessages(6);
                sendEmptyMessageDelayed(6, 1800000L);
            } else {
                boolean zM89156f = m89156f(this.f94444h);
                int i4 = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
                if (zM89156f) {
                    m89152b("sending logs from DISK over INET OK");
                    this.f94453q = System.currentTimeMillis();
                    try {
                        this.f94441e.m89029b();
                    } catch (Exception e4) {
                        m89153c("Failed to commit read logs", e4);
                    }
                    if (this.f94444h.f94473b >= 204800) {
                        i4 = 5000;
                    }
                    this.f94443g = i4;
                    m89152b("retry in " + this.f94443g + " ms");
                    removeMessages(1);
                    sendEmptyMessageDelayed(1, (long) this.f94443g);
                    this.f94444h.f94473b = 0;
                } else {
                    int i5 = this.f94443g * 3;
                    this.f94443g = i5;
                    if (i5 > 60000) {
                        this.f94443g = MBridgeCommon.DEFAULT_LOAD_TIMEOUT;
                    }
                    m89152b("sending logs over Internet FAILED, retry in " + this.f94443g + " ms");
                    removeMessages(1);
                    sendEmptyMessageDelayed(1, (long) this.f94443g);
                }
                removeMessages(6);
            }
            if (this.f94440d.size() > 0) {
                if (this.f94442f) {
                    LinkedList linkedList = this.f94440d;
                    C12604v1 c12604v2 = this.f94445i;
                    c12604v2.f94473b = 0;
                    m89154d(linkedList, c12604v2);
                    if (!this.f94445i.m89168b()) {
                        m89156f(this.f94445i);
                    }
                }
                this.f94440d.clear();
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m89152b(String str) {
        if (C12610x.m89178f(this.f94449m)) {
            Log.v("GIBSDK: [LogAgent]", str);
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m89153c(String str, Exception exc) {
        if (str != null) {
            if (exc != null) {
                Log.e("LogAgent", str, exc);
            } else {
                Log.e("LogAgent", str);
            }
            this.f94440d.push(new C12557k("LogAgent", str, exc));
            while (this.f94440d.size() > 30) {
                this.f94440d.removeFirst();
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m89154d(LinkedList linkedList, C12604v1 c12604v1) {
        String str;
        if (!f94436r && linkedList == null) {
            throw new AssertionError();
        }
        if (this.f94448l == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("version", BuildConfig.VERSION_NAME);
            jSONObject.put(ServiceProvider.NAMED_SDK, "Android SDK");
            jSONObject.put("sdk_version", "2.0.b302271022");
            synchronized (C12610x.class) {
                str = C12610x.f94485g;
            }
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, str != null ? C12610x.m89184l() : "@Test");
            jSONObject.put("app_version", C12610x.m89185m() != null ? C12610x.m89185m() : "N/A");
            jSONObject.put("device_id", C12572n1.f94344e);
            jSONObject.put("session", C12572n1.f94343d);
            JSONArray jSONArray = new JSONArray();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((C12557k) it.next()).m89058a());
            }
            jSONObject.put("messages", jSONArray);
            byte[] bytes = jSONObject.toString().getBytes();
            if (this.f94446j == null) {
                this.f94446j = Cipher.getInstance("AES/GCM/NoPadding");
            }
            if (this.f94447k == null) {
                this.f94447k = new SecureRandom();
            }
            byte[] bArr = new byte[12];
            this.f94447k.nextBytes(bArr);
            this.f94446j.init(1, this.f94448l, new IvParameterSpec(bArr));
            c12604v1.m89167a(bytes.length + 28);
            c12604v1.m89167a(12);
            System.arraycopy(bArr, 0, c12604v1.f94472a, c12604v1.f94473b, 12);
            int i3 = c12604v1.f94473b + 12;
            c12604v1.f94473b = i3;
            c12604v1.f94473b += this.f94446j.doFinal(bytes, 0, bytes.length, c12604v1.f94472a, i3);
        } catch (Exception unused) {
            c12604v1.f94473b = 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m89155e(HttpsURLConnection httpsURLConnection) {
        try {
            InputStream inputStream = httpsURLConnection.getInputStream();
            if (inputStream != null) {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream), 256);
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb.append(line);
                    }
                }
                bufferedReader.close();
                String str = (String) new JSONObject(sb.toString()).get(AppLovinEventTypes.USER_COMPLETED_LEVEL);
                if (str != null) {
                    C12572n1.m89088b(C12564l1.m89065a(str));
                }
            }
        } catch (Exception e3) {
            m89153c("failed to read response from server", e3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:29:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:31:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:87:0x0183  */
    /* JADX WARN: Code duplicated, block: B:89:0x0186  */
    /* JADX WARN: Instruction removed from duplicated block: B:28:0x00b0, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:29:0x00c4, please report this as an issue */
    /* JADX INFO: renamed from: f */
    public final boolean m89156f(C12604v1 c12604v1) {
        HttpsURLConnection httpsURLConnection;
        boolean z2;
        SSLContext sSLContext;
        boolean z3 = true;
        if (c12604v1 == null) {
            return false;
        }
        TrafficStats.setThreadStatsTag(1);
        try {
            httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(this.f94438b).openConnection()));
            try {
                if (this.f94449m) {
                    sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, new TrustManager[]{new C12584q1()}, new SecureRandom());
                    HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
                    HttpsURLConnection.setDefaultHostnameVerifier(new C12588r1());
                } else {
                    String str = C12610x.f94479a;
                    sSLContext = SSLContext.getInstance("TLS");
                    sSLContext.init(null, null, new SecureRandom());
                }
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                int i3 = c12604v1.f94473b;
                httpsURLConnection.setRequestMethod(C13293am.f99295b);
                httpsURLConnection.setDoOutput(true);
                httpsURLConnection.setFixedLengthStreamingMode(i3);
                httpsURLConnection.setRequestProperty("Content-Type", "application/octet-stream");
                httpsURLConnection.setConnectTimeout(20000);
                httpsURLConnection.setReadTimeout(20000);
                String str2 = C12610x.f94479a;
                httpsURLConnection.connect();
                int i4 = Build.VERSION.SDK_INT;
                if (i4 < 26 && !this.f94450n) {
                    C12572n1.m89098l("LogAgent", "ssl pinning check is not available for Android API " + i4);
                }
                try {
                    this.f94450n = true;
                    z2 = true;
                } catch (Exception e3) {
                    e = e3;
                    z2 = true;
                    if (this.f94451o) {
                        m89153c("failed to connect to " + this.f94438b, null);
                    } else {
                        C12572n1.m89095i("LogAgent", "failed to connect to " + this.f94438b, e);
                        this.f94451o = true;
                    }
                    if (httpsURLConnection != null) {
                        httpsURLConnection.disconnect();
                        httpsURLConnection = null;
                    }
                }
            } catch (Exception e4) {
                e = e4;
                z2 = false;
                if (this.f94451o) {
                    C12572n1.m89095i("LogAgent", "failed to connect to " + this.f94438b, e);
                    this.f94451o = true;
                } else {
                    m89153c("failed to connect to " + this.f94438b, null);
                }
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                    httpsURLConnection = null;
                }
                if (httpsURLConnection == null) {
                    z3 = false;
                } else {
                    z3 = false;
                }
                if (httpsURLConnection != null) {
                    httpsURLConnection.disconnect();
                }
                return z3;
            }
        } catch (Exception e5) {
            e = e5;
            httpsURLConnection = null;
        }
        if (httpsURLConnection == null && z2) {
            try {
                try {
                    OutputStream outputStream = httpsURLConnection.getOutputStream();
                    if (!c12604v1.m89168b()) {
                        outputStream.write(c12604v1.f94472a, 0, c12604v1.f94473b);
                    }
                    outputStream.close();
                    int responseCode = httpsURLConnection.getResponseCode();
                    if (responseCode == 200) {
                        m89155e(httpsURLConnection);
                    } else if (responseCode < 500 || responseCode > 505) {
                        try {
                            InputStream errorStream = httpsURLConnection.getErrorStream();
                            if (errorStream != null) {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream), 256);
                                while (bufferedReader.readLine() != null) {
                                }
                                bufferedReader.close();
                            }
                        } catch (IOException e6) {
                            m89153c("failed to read error from server", e6);
                        }
                    } else {
                        try {
                            InputStream errorStream2 = httpsURLConnection.getErrorStream();
                            if (errorStream2 != null) {
                                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(errorStream2), 256);
                                while (bufferedReader2.readLine() != null) {
                                }
                                bufferedReader2.close();
                            }
                        } catch (IOException e7) {
                            m89153c("failed to read error from server", e7);
                        }
                        z3 = false;
                    }
                } catch (IOException e8) {
                    if (this.f94451o) {
                        m89153c("failed to send log data over INET", null);
                    } else {
                        m89153c("failed to send log data over INET", e8);
                        this.f94451o = true;
                    }
                    try {
                        InputStream errorStream3 = httpsURLConnection.getErrorStream();
                        if (errorStream3 != null) {
                            BufferedReader bufferedReader3 = new BufferedReader(new InputStreamReader(errorStream3), 256);
                            while (bufferedReader3.readLine() != null) {
                            }
                            bufferedReader3.close();
                        }
                    } catch (IOException e9) {
                        m89153c("failed to read error from server", e9);
                    }
                }
            } catch (Exception e10) {
                m89153c("error while trying to send log data over INET", e10);
            }
        } else {
            z3 = false;
        }
        if (httpsURLConnection != null) {
            httpsURLConnection.disconnect();
        }
        return z3;
    }

    /* JADX INFO: renamed from: g */
    public final void m89157g() {
        if (this.f94439c.size() == 0) {
            return;
        }
        m89152b("have " + this.f94439c.size() + " messages in memory queue");
        LinkedList linkedList = this.f94439c;
        C12604v1 c12604v1 = this.f94445i;
        c12604v1.f94473b = 0;
        m89154d(linkedList, c12604v1);
        if (this.f94445i.m89168b()) {
            return;
        }
        try {
            this.f94441e.m89034g(this.f94445i);
            this.f94439c.clear();
            m89152b("MEMORY messages saved on disk");
        } catch (Exception e3) {
            m89153c("Failed to write new logs on disk", e3);
        }
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        String str;
        if (message == null) {
            return;
        }
        switch (message.what) {
            case 0:
                Object obj = message.obj;
                if (obj != null) {
                    C12557k c12557k = (C12557k) obj;
                    if (c12557k.f94296a == 1) {
                        try {
                            this.f94441e.m89036i();
                        } catch (Exception e3) {
                            m89153c("failed to switch to DIRECT mode", e3);
                        }
                        break;
                    }
                    this.f94439c.add(c12557k);
                    if (c12557k.f94296a == 1 || this.f94439c.size() > 10) {
                        m89157g();
                    }
                    if (c12557k.f94296a != 1 && System.currentTimeMillis() - this.f94453q <= 30000) {
                        return;
                    }
                    m89151a();
                    return;
                }
                return;
            case 1:
                m89152b("timer fired");
                removeMessages(1);
                m89151a();
                return;
            case 2:
                m89152b("got signal to QUIT");
                m89157g();
                getLooper().quit();
                return;
            case 3:
                if (!this.f94442f) {
                    this.f94443g = 5000;
                }
                this.f94450n = false;
                this.f94451o = false;
                this.f94442f = true;
                m89151a();
                return;
            case 4:
                m89152b("log initialized");
                String strEncodeToString = "";
                try {
                    strEncodeToString = Base64.encodeToString(C12548i0.m89051h(C12572n1.f94344e.getBytes()), 2);
                    break;
                } catch (Exception unused) {
                }
                this.f94439c.addFirst(new C12557k(3, "LogAgent", "Started with level " + C12564l1.m89066b(C12572n1.f94340a) + ", hashed AndroidID " + strEncodeToString));
                m89157g();
                m89151a();
                return;
            case 5:
                int i3 = C12572n1.f94340a;
                try {
                    if (i3 != 6) {
                        if (i3 == 1) {
                            this.f94441e.m89033f();
                            return;
                        } else {
                            this.f94441e.m89036i();
                            return;
                        }
                    }
                    C12542h c12542h = this.f94441e;
                    synchronized (c12542h) {
                        try {
                            if (c12542h.f94270q != 1) {
                                c12542h.f94270q = 1;
                                FileOutputStream fileOutputStream = c12542h.f94255b;
                                if (fileOutputStream != null) {
                                    fileOutputStream.close();
                                    c12542h.f94255b = null;
                                }
                                c12542h.f94256c = null;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    return;
                } catch (Exception e4) {
                    m89153c("failed to setup log level to ".concat(C12564l1.m89066b(i3)), e4);
                    return;
                }
            case 6:
                m89152b("there are no logs for too long period, send service message to update log level");
                this.f94439c.add(new C12557k(3, "LogAgent", "Continue with level ".concat(C12564l1.m89066b(C12572n1.f94340a))));
                m89157g();
                m89151a();
                return;
            case 7:
                if (this.f94452p) {
                    return;
                }
                this.f94452p = true;
                str = "Log sending resumed";
                m89152b(str);
                m89151a();
                return;
            case 8:
                if (this.f94452p) {
                    this.f94452p = false;
                    m89152b("Log sending paused");
                    return;
                }
                return;
            case 9:
                String strConcat = C12610x.f94482d;
                if (strConcat == null) {
                    URL url = C12610x.f94480b;
                    String string = url != null ? url.toString() : null;
                    if (string != null) {
                        strConcat = string.concat("/logs/");
                        C12610x.f94482d = strConcat;
                    }
                }
                this.f94438b = strConcat;
                if (this.f94452p) {
                    return;
                }
                this.f94452p = true;
                str = "Log sending started";
                m89152b(str);
                m89151a();
                return;
            default:
                return;
        }
    }
}
