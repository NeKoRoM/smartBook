package com.google.firebase.installations.remote;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.TrafficStats;
import android.text.TextUtils;
import android.util.JsonReader;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.HeartBeatController;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsException;
import com.json.C13293am;
import com.json.C13832nb;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.util.concurrent.ExecutionException;
import java.util.regex.Pattern;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes13.dex */
public class FirebaseInstallationServiceClient {

    /* JADX INFO: renamed from: d */
    private static final Pattern f91087d = Pattern.compile("[0-9]+s");

    /* JADX INFO: renamed from: e */
    private static final Charset f91088e = Charset.forName(C16907C.UTF8_NAME);

    /* JADX INFO: renamed from: a */
    private final Context f91089a;

    /* JADX INFO: renamed from: b */
    private final Provider f91090b;

    /* JADX INFO: renamed from: c */
    private final RequestLimiter f91091c = new RequestLimiter();

    public FirebaseInstallationServiceClient(Context context, Provider provider) {
        this.f91089a = context;
        this.f91090b = provider;
    }

    /* JADX INFO: renamed from: a */
    private static String m85190a(String str, String str2, String str3) {
        String str4;
        if (TextUtils.isEmpty(str)) {
            str4 = "";
        } else {
            str4 = ", " + str;
        }
        return String.format("Firebase options used while communicating with Firebase server APIs: %s, %s%s", str2, str3, str4);
    }

    /* JADX INFO: renamed from: b */
    private static JSONObject m85191b(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("fid", str);
            jSONObject.put("appId", str2);
            jSONObject.put("authVersion", "FIS_v2");
            jSONObject.put("sdkVersion", "a:18.0.0");
            return jSONObject;
        } catch (JSONException e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private static JSONObject m85192c() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkVersion", "a:18.0.0");
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("installation", jSONObject);
            return jSONObject2;
        } catch (JSONException e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* JADX INFO: renamed from: f */
    private String m85193f() {
        try {
            Context context = this.f91089a;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            Log.e("ContentValues", "Could not get fingerprint hash for package: " + this.f91089a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e3) {
            Log.e("ContentValues", "No such package: " + this.f91089a.getPackageName(), e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private URL m85194g(String str) throws FirebaseInstallationsException {
        try {
            return new URL(String.format("https://%s/%s/%s", "firebaseinstallations.googleapis.com", "v1", str));
        } catch (MalformedURLException e3) {
            throw new FirebaseInstallationsException(e3.getMessage(), FirebaseInstallationsException.Status.UNAVAILABLE);
        }
    }

    /* JADX INFO: renamed from: h */
    private static byte[] m85195h(JSONObject jSONObject) {
        return jSONObject.toString().getBytes(C16907C.UTF8_NAME);
    }

    /* JADX INFO: renamed from: i */
    private static boolean m85196i(int i3) {
        return i3 >= 200 && i3 < 300;
    }

    /* JADX INFO: renamed from: j */
    private static void m85197j() {
        Log.e("Firebase-Installations", "Firebase Installations can not communicate with Firebase server APIs due to invalid configuration. Please update your Firebase initialization process and set valid Firebase options (API key, Project ID, Application ID) when initializing Firebase.");
    }

    /* JADX INFO: renamed from: k */
    private static void m85198k(HttpURLConnection httpURLConnection, String str, String str2, String str3) {
        String strM85202o = m85202o(httpURLConnection);
        if (TextUtils.isEmpty(strM85202o)) {
            return;
        }
        Log.w("Firebase-Installations", strM85202o);
        Log.w("Firebase-Installations", m85190a(str, str2, str3));
    }

    /* JADX INFO: renamed from: l */
    private HttpURLConnection m85199l(URL url, String str) throws FirebaseInstallationsException {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) url.openConnection();
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.addRequestProperty("Content-Type", C13832nb.f102270L);
            httpURLConnection.addRequestProperty("Accept", C13832nb.f102270L);
            httpURLConnection.addRequestProperty("Content-Encoding", "gzip");
            httpURLConnection.addRequestProperty("Cache-Control", "no-cache");
            httpURLConnection.addRequestProperty("X-Android-Package", this.f91089a.getPackageName());
            HeartBeatController heartBeatController = (HeartBeatController) this.f91090b.get();
            if (heartBeatController != null) {
                try {
                    httpURLConnection.addRequestProperty("x-firebase-client", (String) Tasks.await(heartBeatController.mo85044b()));
                } catch (InterruptedException e3) {
                    Thread.currentThread().interrupt();
                    Log.w("ContentValues", "Failed to get heartbeats header", e3);
                } catch (ExecutionException e4) {
                    Log.w("ContentValues", "Failed to get heartbeats header", e4);
                }
            }
            httpURLConnection.addRequestProperty("X-Android-Cert", m85193f());
            httpURLConnection.addRequestProperty("x-goog-api-key", str);
            return httpURLConnection;
        } catch (IOException unused) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
    }

    /* JADX INFO: renamed from: m */
    static long m85200m(String str) {
        Preconditions.checkArgument(f91087d.matcher(str).matches(), "Invalid Expiration Timestamp.");
        if (str == null || str.length() == 0) {
            return 0L;
        }
        return Long.parseLong(str.substring(0, str.length() - 1));
    }

    /* JADX INFO: renamed from: n */
    private InstallationResponse m85201n(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f91088e));
        TokenResult.Builder builderM85217a = TokenResult.m85217a();
        InstallationResponse.Builder builderM85209a = InstallationResponse.m85209a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("name")) {
                builderM85209a.mo85182f(jsonReader.nextString());
            } else if (strNextName.equals("fid")) {
                builderM85209a.mo85179c(jsonReader.nextString());
            } else if (strNextName.equals("refreshToken")) {
                builderM85209a.mo85180d(jsonReader.nextString());
            } else if (strNextName.equals("authToken")) {
                jsonReader.beginObject();
                while (jsonReader.hasNext()) {
                    String strNextName2 = jsonReader.nextName();
                    if (strNextName2.equals("token")) {
                        builderM85217a.mo85188c(jsonReader.nextString());
                    } else if (strNextName2.equals("expiresIn")) {
                        builderM85217a.mo85189d(m85200m(jsonReader.nextString()));
                    } else {
                        jsonReader.skipValue();
                    }
                }
                builderM85209a.mo85178b(builderM85217a.mo85186a());
                jsonReader.endObject();
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return builderM85209a.mo85181e(InstallationResponse.ResponseCode.OK).mo85177a();
    }

    /* JADX INFO: renamed from: o */
    private static String m85202o(HttpURLConnection httpURLConnection) {
        InputStream errorStream = httpURLConnection.getErrorStream();
        if (errorStream == null) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(errorStream, f91088e));
        try {
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String line = bufferedReader.readLine();
                    if (line == null) {
                        break;
                    }
                    sb.append(line);
                    sb.append('\n');
                    return null;
                }
                String str = String.format("Error when communicating with the Firebase Installations server API. HTTP response: [%d %s: %s]", Integer.valueOf(httpURLConnection.getResponseCode()), httpURLConnection.getResponseMessage(), sb);
                try {
                    bufferedReader.close();
                } catch (IOException unused) {
                }
                return str;
            } catch (IOException unused2) {
            }
        } catch (IOException unused3) {
            bufferedReader.close();
            return null;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (IOException unused4) {
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: p */
    private TokenResult m85203p(HttpURLConnection httpURLConnection) throws IOException {
        InputStream inputStream = httpURLConnection.getInputStream();
        JsonReader jsonReader = new JsonReader(new InputStreamReader(inputStream, f91088e));
        TokenResult.Builder builderM85217a = TokenResult.m85217a();
        jsonReader.beginObject();
        while (jsonReader.hasNext()) {
            String strNextName = jsonReader.nextName();
            if (strNextName.equals("token")) {
                builderM85217a.mo85188c(jsonReader.nextString());
            } else if (strNextName.equals("expiresIn")) {
                builderM85217a.mo85189d(m85200m(jsonReader.nextString()));
            } else {
                jsonReader.skipValue();
            }
        }
        jsonReader.endObject();
        jsonReader.close();
        inputStream.close();
        return builderM85217a.mo85187b(TokenResult.ResponseCode.OK).mo85186a();
    }

    /* JADX INFO: renamed from: q */
    private void m85204q(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        m85206s(httpURLConnection, m85195h(m85191b(str, str2)));
    }

    /* JADX INFO: renamed from: r */
    private void m85205r(HttpURLConnection httpURLConnection) throws IOException {
        m85206s(httpURLConnection, m85195h(m85192c()));
    }

    /* JADX INFO: renamed from: s */
    private static void m85206s(URLConnection uRLConnection, byte[] bArr) throws IOException {
        OutputStream outputStream = uRLConnection.getOutputStream();
        if (outputStream == null) {
            throw new IOException("Cannot send request to FIS servers. No OutputStream available.");
        }
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
        try {
            gZIPOutputStream.write(bArr);
        } finally {
            try {
                gZIPOutputStream.close();
                outputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public InstallationResponse m85207d(String str, String str2, String str3, String str4, String str5) {
        InstallationResponse installationResponseM85201n;
        if (!this.f91091c.m85215b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlM85194g = m85194g(String.format("projects/%s/installations", str3));
        for (int i3 = 0; i3 <= 1; i3++) {
            TrafficStats.setThreadStatsTag(32769);
            HttpURLConnection httpURLConnectionM85199l = m85199l(urlM85194g, str);
            try {
                try {
                    httpURLConnectionM85199l.setRequestMethod(C13293am.f99295b);
                    httpURLConnectionM85199l.setDoOutput(true);
                    if (str5 != null) {
                        httpURLConnectionM85199l.addRequestProperty("x-goog-fis-android-iid-migration-auth", str5);
                    }
                    m85204q(httpURLConnectionM85199l, str2, str4);
                    int responseCode = httpURLConnectionM85199l.getResponseCode();
                    this.f91091c.m85216f(responseCode);
                    if (m85196i(responseCode)) {
                        installationResponseM85201n = m85201n(httpURLConnectionM85199l);
                    } else {
                        m85198k(httpURLConnectionM85199l, str4, str, str3);
                        if (responseCode == 429) {
                            throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                        }
                        if (responseCode < 500 || responseCode >= 600) {
                            m85197j();
                            installationResponseM85201n = InstallationResponse.m85209a().mo85181e(InstallationResponse.ResponseCode.BAD_CONFIG).mo85177a();
                        }
                        httpURLConnectionM85199l.disconnect();
                        TrafficStats.clearThreadStatsTag();
                    }
                    httpURLConnectionM85199l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return installationResponseM85201n;
                } catch (IOException | AssertionError unused) {
                }
            } catch (Throwable th) {
                httpURLConnectionM85199l.disconnect();
                TrafficStats.clearThreadStatsTag();
                throw th;
            }
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }

    /* JADX INFO: renamed from: e */
    public TokenResult m85208e(String str, String str2, String str3, String str4) {
        TokenResult tokenResultM85203p;
        if (!this.f91091c.m85215b()) {
            throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
        }
        URL urlM85194g = m85194g(String.format("projects/%s/installations/%s/authTokens:generate", str3, str2));
        for (int i3 = 0; i3 <= 1; i3++) {
            TrafficStats.setThreadStatsTag(32771);
            HttpURLConnection httpURLConnectionM85199l = m85199l(urlM85194g, str);
            try {
                try {
                    httpURLConnectionM85199l.setRequestMethod(C13293am.f99295b);
                    httpURLConnectionM85199l.addRequestProperty(HttpHeaders.AUTHORIZATION, "FIS_v2 " + str4);
                    httpURLConnectionM85199l.setDoOutput(true);
                    m85205r(httpURLConnectionM85199l);
                    int responseCode = httpURLConnectionM85199l.getResponseCode();
                    this.f91091c.m85216f(responseCode);
                    if (m85196i(responseCode)) {
                        tokenResultM85203p = m85203p(httpURLConnectionM85199l);
                    } else {
                        m85198k(httpURLConnectionM85199l, null, str, str3);
                        if (responseCode == 401 || responseCode == 404) {
                            tokenResultM85203p = TokenResult.m85217a().mo85187b(TokenResult.ResponseCode.AUTH_ERROR).mo85186a();
                        } else {
                            if (responseCode == 429) {
                                throw new FirebaseInstallationsException("Firebase servers have received too many requests from this client in a short period of time. Please try again later.", FirebaseInstallationsException.Status.TOO_MANY_REQUESTS);
                            }
                            if (responseCode < 500 || responseCode >= 600) {
                                m85197j();
                                tokenResultM85203p = TokenResult.m85217a().mo85187b(TokenResult.ResponseCode.BAD_CONFIG).mo85186a();
                            }
                            httpURLConnectionM85199l.disconnect();
                            TrafficStats.clearThreadStatsTag();
                        }
                    }
                    httpURLConnectionM85199l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    return tokenResultM85203p;
                } catch (Throwable th) {
                    httpURLConnectionM85199l.disconnect();
                    TrafficStats.clearThreadStatsTag();
                    throw th;
                }
            } catch (IOException | AssertionError unused) {
            }
        }
        throw new FirebaseInstallationsException("Firebase Installations Service is unavailable. Please try again later.", FirebaseInstallationsException.Status.UNAVAILABLE);
    }
}
