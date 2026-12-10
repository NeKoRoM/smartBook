package com.google.firebase.storage.network;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.FirebaseApp;
import com.google.firebase.storage.StorageException;
import com.google.firebase.storage.internal.StorageReferenceUri;
import com.google.firebase.storage.network.connection.HttpURLConnectionFactory;
import com.google.firebase.storage.network.connection.HttpURLConnectionFactoryImpl;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.services.UnityAdsConstants;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes7.dex */
public abstract class NetworkRequest {

    /* JADX INFO: renamed from: k */
    public static final Uri f92573k = Uri.parse("https://firebasestorage.googleapis.com/v0");

    /* JADX INFO: renamed from: l */
    static HttpURLConnectionFactory f92574l = new HttpURLConnectionFactoryImpl();

    /* JADX INFO: renamed from: a */
    protected Exception f92575a;

    /* JADX INFO: renamed from: b */
    private StorageReferenceUri f92576b;

    /* JADX INFO: renamed from: c */
    private Context f92577c;

    /* JADX INFO: renamed from: d */
    private Map f92578d;

    /* JADX INFO: renamed from: e */
    private int f92579e;

    /* JADX INFO: renamed from: f */
    private String f92580f;

    /* JADX INFO: renamed from: g */
    private int f92581g;

    /* JADX INFO: renamed from: h */
    private InputStream f92582h;

    /* JADX INFO: renamed from: i */
    private HttpURLConnection f92583i;

    /* JADX INFO: renamed from: j */
    private Map f92584j = new HashMap();

    public NetworkRequest(StorageReferenceUri storageReferenceUri, FirebaseApp firebaseApp) {
        Preconditions.checkNotNull(storageReferenceUri);
        Preconditions.checkNotNull(firebaseApp);
        this.f92576b = storageReferenceUri;
        this.f92577c = firebaseApp.m82279k();
        m87034G("x-firebase-gmpid", firebaseApp.m82281n().m82307c());
    }

    /* JADX INFO: renamed from: A */
    private final void m87022A(String str, String str2) {
        m87032D(str, str2);
        try {
            m87023E();
        } catch (IOException e3) {
            Log.w("NetworkRequest", "error sending network request " + mo87019e() + " " + mo87021u(), e3);
            this.f92575a = e3;
            this.f92579e = -2;
        }
        m87031C();
    }

    /* JADX INFO: renamed from: E */
    private void m87023E() throws IOException {
        if (m87049v()) {
            m87051z(this.f92582h);
        } else {
            m87050w(this.f92582h);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m87024b(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        byte[] bArrMo87038h;
        int iMo87039i;
        Preconditions.checkNotNull(httpURLConnection);
        if (TextUtils.isEmpty(str)) {
            Log.w("NetworkRequest", "no auth token for request");
        } else {
            httpURLConnection.setRequestProperty(HttpHeaders.AUTHORIZATION, "Firebase " + str);
        }
        if (TextUtils.isEmpty(str2)) {
            Log.w("NetworkRequest", "No App Check token for request.");
        } else {
            httpURLConnection.setRequestProperty("x-firebase-appcheck", str2);
        }
        httpURLConnection.setRequestProperty("X-Firebase-Storage-Version", "Android/21.0.1");
        for (Map.Entry entry : this.f92584j.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
        JSONObject jSONObjectMo87037g = mo87037g();
        if (jSONObjectMo87037g != null) {
            bArrMo87038h = jSONObjectMo87037g.toString().getBytes(C16907C.UTF8_NAME);
            iMo87039i = bArrMo87038h.length;
        } else {
            bArrMo87038h = mo87038h();
            iMo87039i = mo87039i();
            if (iMo87039i == 0 && bArrMo87038h != null) {
                iMo87039i = bArrMo87038h.length;
            }
        }
        if (bArrMo87038h == null || bArrMo87038h.length <= 0) {
            httpURLConnection.setRequestProperty("Content-Length", "0");
        } else {
            if (jSONObjectMo87037g != null) {
                httpURLConnection.setRequestProperty("Content-Type", C13832nb.f102270L);
            }
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setRequestProperty("Content-Length", Integer.toString(iMo87039i));
        }
        httpURLConnection.setUseCaches(false);
        httpURLConnection.setDoInput(true);
        if (bArrMo87038h == null || bArrMo87038h.length <= 0) {
            return;
        }
        OutputStream outputStream = httpURLConnection.getOutputStream();
        if (outputStream == null) {
            Log.e("NetworkRequest", "Unable to write to the http request!");
            return;
        }
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(outputStream);
        try {
            bufferedOutputStream.write(bArrMo87038h, 0, iMo87039i);
        } finally {
            bufferedOutputStream.close();
        }
    }

    /* JADX INFO: renamed from: c */
    private HttpURLConnection m87025c() {
        Uri uriMo87021u = mo87021u();
        Map mapMo87020l = mo87020l();
        if (mapMo87020l != null) {
            Uri.Builder builderBuildUpon = uriMo87021u.buildUpon();
            for (Map.Entry entry : mapMo87020l.entrySet()) {
                builderBuildUpon.appendQueryParameter((String) entry.getKey(), (String) entry.getValue());
            }
            uriMo87021u = builderBuildUpon.build();
        }
        return f92574l.mo87052a(new URL(uriMo87021u.toString()));
    }

    /* JADX INFO: renamed from: d */
    private boolean m87026d(Context context) {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
            return true;
        }
        this.f92575a = new SocketException("Network subsystem is unavailable");
        this.f92579e = -2;
        return false;
    }

    /* JADX INFO: renamed from: k */
    private static String m87027k(Uri uri) {
        String path = uri.getPath();
        if (path == null) {
            return "";
        }
        return path.startsWith(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) ? path.substring(1) : path;
    }

    /* JADX INFO: renamed from: x */
    private void m87028x(InputStream inputStream) throws IOException {
        StringBuilder sb = new StringBuilder();
        if (inputStream != null) {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, C16907C.UTF8_NAME));
            while (true) {
                try {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    } else {
                        sb.append(line);
                    }
                } catch (Throwable th) {
                    bufferedReader.close();
                    throw th;
                }
            }
            bufferedReader.close();
        }
        this.f92580f = sb.toString();
        if (m87049v()) {
            return;
        }
        this.f92575a = new IOException(this.f92580f);
    }

    /* JADX INFO: renamed from: y */
    private void m87029y(HttpURLConnection httpURLConnection) {
        Preconditions.checkNotNull(httpURLConnection);
        this.f92579e = httpURLConnection.getResponseCode();
        this.f92578d = httpURLConnection.getHeaderFields();
        this.f92581g = httpURLConnection.getContentLength();
        if (m87049v()) {
            this.f92582h = httpURLConnection.getInputStream();
        } else {
            this.f92582h = httpURLConnection.getErrorStream();
        }
    }

    /* JADX INFO: renamed from: B */
    public void m87030B(String str, String str2, Context context) {
        if (m87026d(context)) {
            m87022A(str, str2);
        }
    }

    /* JADX INFO: renamed from: C */
    public void m87031C() {
        HttpURLConnection httpURLConnection = this.f92583i;
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
    }

    /* JADX INFO: renamed from: D */
    public void m87032D(String str, String str2) {
        if (this.f92575a != null) {
            this.f92579e = -1;
            return;
        }
        if (Log.isLoggable("NetworkRequest", 3)) {
            Log.d("NetworkRequest", "sending network request " + mo87019e() + " " + mo87021u());
        }
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.f92577c.getSystemService("connectivity")).getActiveNetworkInfo();
        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
            this.f92579e = -2;
            this.f92575a = new SocketException("Network subsystem is unavailable");
            return;
        }
        try {
            HttpURLConnection httpURLConnectionM87025c = m87025c();
            this.f92583i = httpURLConnectionM87025c;
            httpURLConnectionM87025c.setRequestMethod(mo87019e());
            m87024b(this.f92583i, str, str2);
            m87029y(this.f92583i);
            if (Log.isLoggable("NetworkRequest", 3)) {
                Log.d("NetworkRequest", "network request result " + this.f92579e);
            }
        } catch (IOException e3) {
            Log.w("NetworkRequest", "error sending network request " + mo87019e() + " " + mo87021u(), e3);
            this.f92575a = e3;
            this.f92579e = -2;
        }
    }

    /* JADX INFO: renamed from: F */
    public final void m87033F() {
        this.f92575a = null;
        this.f92579e = 0;
    }

    /* JADX INFO: renamed from: G */
    public void m87034G(String str, String str2) {
        this.f92584j.put(str, str2);
    }

    /* JADX INFO: renamed from: a */
    public void m87035a(TaskCompletionSource taskCompletionSource, Object obj) {
        Exception excM87036f = m87036f();
        if (m87049v() && excM87036f == null) {
            taskCompletionSource.setResult(obj);
        } else {
            taskCompletionSource.setException(StorageException.m86870e(excM87036f, m87043o()));
        }
    }

    /* JADX INFO: renamed from: e */
    protected abstract String mo87019e();

    /* JADX INFO: renamed from: f */
    public Exception m87036f() {
        return this.f92575a;
    }

    /* JADX INFO: renamed from: g */
    protected JSONObject mo87037g() {
        return null;
    }

    /* JADX INFO: renamed from: h */
    protected byte[] mo87038h() {
        return null;
    }

    /* JADX INFO: renamed from: i */
    protected int mo87039i() {
        return 0;
    }

    /* JADX INFO: renamed from: j */
    String m87040j() {
        return m87027k(this.f92576b.m87012a());
    }

    /* JADX INFO: renamed from: l */
    protected Map mo87020l() {
        return null;
    }

    /* JADX INFO: renamed from: m */
    public String m87041m() {
        return this.f92580f;
    }

    /* JADX INFO: renamed from: n */
    public JSONObject m87042n() {
        if (TextUtils.isEmpty(this.f92580f)) {
            return new JSONObject();
        }
        try {
            return new JSONObject(this.f92580f);
        } catch (JSONException e3) {
            Log.e("NetworkRequest", "error parsing result into JSON:" + this.f92580f, e3);
            return new JSONObject();
        }
    }

    /* JADX INFO: renamed from: o */
    public int m87043o() {
        return this.f92579e;
    }

    /* JADX INFO: renamed from: p */
    public Map m87044p() {
        return this.f92578d;
    }

    /* JADX INFO: renamed from: q */
    public String m87045q(String str) {
        List list;
        Map mapM87044p = m87044p();
        if (mapM87044p == null || (list = (List) mapM87044p.get(str)) == null || list.size() <= 0) {
            return null;
        }
        return (String) list.get(0);
    }

    /* JADX INFO: renamed from: r */
    public int m87046r() {
        return this.f92581g;
    }

    /* JADX INFO: renamed from: s */
    protected StorageReferenceUri m87047s() {
        return this.f92576b;
    }

    /* JADX INFO: renamed from: t */
    public InputStream m87048t() {
        return this.f92582h;
    }

    /* JADX INFO: renamed from: u */
    public Uri mo87021u() {
        return this.f92576b.m87014c();
    }

    /* JADX INFO: renamed from: v */
    public boolean m87049v() {
        int i3 = this.f92579e;
        return i3 >= 200 && i3 < 300;
    }

    /* JADX INFO: renamed from: w */
    protected void m87050w(InputStream inputStream) throws IOException {
        m87028x(inputStream);
    }

    /* JADX INFO: renamed from: z */
    protected void m87051z(InputStream inputStream) throws IOException {
        m87028x(inputStream);
    }
}
