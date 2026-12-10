package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.core.content.p006pm.PackageInfoCompat;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.Command;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes8.dex */
public class ConfigFetchHttpClient {

    /* JADX INFO: renamed from: h */
    private static final Pattern f91946h = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* JADX INFO: renamed from: a */
    private final Context f91947a;

    /* JADX INFO: renamed from: b */
    private final String f91948b;

    /* JADX INFO: renamed from: c */
    private final String f91949c;

    /* JADX INFO: renamed from: d */
    private final String f91950d;

    /* JADX INFO: renamed from: e */
    private final String f91951e;

    /* JADX INFO: renamed from: f */
    private final long f91952f;

    /* JADX INFO: renamed from: g */
    private final long f91953g;

    public ConfigFetchHttpClient(Context context, String str, String str2, String str3, long j3, long j4) {
        this.f91947a = context;
        this.f91948b = str;
        this.f91949c = str2;
        this.f91950d = m86540f(str);
        this.f91951e = str3;
        this.f91952f = j3;
        this.f91953g = j4;
    }

    /* JADX INFO: renamed from: a */
    private boolean m86536a(JSONObject jSONObject) {
        try {
            return !jSONObject.get("state").equals("NO_CHANGE");
        } catch (JSONException unused) {
            return true;
        }
    }

    /* JADX INFO: renamed from: b */
    private String m86537b(long j3) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        return simpleDateFormat.format(Long.valueOf(j3));
    }

    /* JADX INFO: renamed from: c */
    private JSONObject m86538c(String str, String str2, Map map, Long l2) throws FirebaseRemoteConfigClientException {
        HashMap map2 = new HashMap();
        if (str == null) {
            throw new FirebaseRemoteConfigClientException("Fetch failed: Firebase installation id is null.");
        }
        map2.put("appInstanceId", str);
        map2.put("appInstanceIdToken", str2);
        map2.put("appId", this.f91948b);
        Locale locale = this.f91947a.getResources().getConfiguration().locale;
        map2.put("countryCode", locale.getCountry());
        int i3 = Build.VERSION.SDK_INT;
        map2.put("languageCode", locale.toLanguageTag());
        map2.put("platformVersion", Integer.toString(i3));
        map2.put("timeZone", TimeZone.getDefault().getID());
        try {
            PackageInfo packageInfo = this.f91947a.getPackageManager().getPackageInfo(this.f91947a.getPackageName(), 0);
            if (packageInfo != null) {
                map2.put(C14170v8.i.f104237W, packageInfo.versionName);
                map2.put("appBuild", Long.toString(PackageInfoCompat.m26929a(packageInfo)));
            }
        } catch (PackageManager.NameNotFoundException unused) {
        }
        map2.put(HandleInvocationsFromAdViewer.KEY_PACKAGE_NAME, this.f91947a.getPackageName());
        map2.put("sdkVersion", "22.0.1");
        map2.put("analyticsUserProperties", new JSONObject(map));
        if (l2 != null) {
            map2.put("firstOpenTime", m86537b(l2.longValue()));
        }
        return new JSONObject(map2);
    }

    /* JADX INFO: renamed from: e */
    private static ConfigContainer m86539e(JSONObject jSONObject, Date date) throws FirebaseRemoteConfigClientException {
        JSONObject jSONObject2;
        JSONArray jSONArray;
        JSONObject jSONObject3;
        try {
            ConfigContainer.Builder builderM86495e = ConfigContainer.m86483l().m86495e(date);
            JSONArray jSONArray2 = null;
            try {
                jSONObject2 = jSONObject.getJSONObject("entries");
            } catch (JSONException unused) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null) {
                builderM86495e = builderM86495e.m86493c(jSONObject2);
            }
            try {
                jSONArray = jSONObject.getJSONArray("experimentDescriptions");
            } catch (JSONException unused2) {
                jSONArray = null;
            }
            if (jSONArray != null) {
                builderM86495e = builderM86495e.m86494d(jSONArray);
            }
            try {
                jSONObject3 = jSONObject.getJSONObject("personalizationMetadata");
            } catch (JSONException unused3) {
                jSONObject3 = null;
            }
            if (jSONObject3 != null) {
                builderM86495e = builderM86495e.m86496f(jSONObject3);
            }
            String string = jSONObject.has("templateVersion") ? jSONObject.getString("templateVersion") : null;
            if (string != null) {
                builderM86495e.m86498h(Long.parseLong(string));
            }
            try {
                jSONArray2 = jSONObject.getJSONArray("rolloutMetadata");
            } catch (JSONException unused4) {
            }
            if (jSONArray2 != null) {
                builderM86495e = builderM86495e.m86497g(jSONArray2);
            }
            return builderM86495e.m86491a();
        } catch (JSONException e3) {
            throw new FirebaseRemoteConfigClientException("Fetch failed: fetch response could not be parsed.", e3);
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m86540f(String str) {
        Matcher matcher = f91946h.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private JSONObject m86541g(URLConnection uRLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream(), C13832nb.f102272N));
        StringBuilder sb = new StringBuilder();
        while (true) {
            int i3 = bufferedReader.read();
            if (i3 == -1) {
                return new JSONObject(sb.toString());
            }
            sb.append((char) i3);
        }
    }

    /* JADX INFO: renamed from: h */
    private String m86542h(String str, String str2) {
        return String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", str, str2);
    }

    /* JADX INFO: renamed from: i */
    private String m86543i() {
        try {
            Context context = this.f91947a;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f91947a.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException e3) {
            Log.e("FirebaseRemoteConfig", "No such package: " + this.f91947a.getPackageName(), e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m86544j(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f91949c);
        httpURLConnection.setRequestProperty("X-Android-Package", this.f91947a.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", m86543i());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("Content-Type", C13832nb.f102270L);
        httpURLConnection.setRequestProperty("Accept", C13832nb.f102270L);
    }

    /* JADX INFO: renamed from: k */
    private void m86545k(HttpURLConnection httpURLConnection, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* JADX INFO: renamed from: l */
    private void m86546l(HttpURLConnection httpURLConnection, byte[] bArr) throws IOException {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    /* JADX INFO: renamed from: m */
    private void m86547m(HttpURLConnection httpURLConnection, String str, String str2, Map map) {
        httpURLConnection.setDoOutput(true);
        TimeUnit timeUnit = TimeUnit.SECONDS;
        httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(this.f91952f));
        httpURLConnection.setReadTimeout((int) timeUnit.toMillis(this.f91953g));
        httpURLConnection.setRequestProperty("If-None-Match", str);
        m86544j(httpURLConnection, str2);
        m86545k(httpURLConnection, map);
    }

    /* JADX INFO: renamed from: d */
    HttpURLConnection m86548d() {
        try {
            return (HttpURLConnection) new URL(m86542h(this.f91950d, this.f91951e)).openConnection();
        } catch (IOException e3) {
            throw new FirebaseRemoteConfigException(e3.getMessage());
        }
    }

    @Keep
    ConfigFetchHandler.FetchResponse fetch(HttpURLConnection httpURLConnection, String str, String str2, Map<String, String> map, String str3, Map<String, String> map2, Long l2, Date date) throws FirebaseRemoteConfigException {
        m86547m(httpURLConnection, str3, str2, map2);
        try {
            try {
                m86546l(httpURLConnection, m86538c(str, str2, map, l2).toString().getBytes(C13832nb.f102272N));
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                if (responseCode != 200) {
                    throw new FirebaseRemoteConfigServerException(responseCode, httpURLConnection.getResponseMessage());
                }
                String headerField = httpURLConnection.getHeaderField(Command.HTTP_HEADER_ETAG);
                JSONObject jSONObjectM86541g = m86541g(httpURLConnection);
                httpURLConnection.disconnect();
                try {
                    httpURLConnection.getInputStream().close();
                } catch (IOException unused) {
                }
                ConfigContainer configContainerM86539e = m86539e(jSONObjectM86541g, date);
                return !m86536a(jSONObjectM86541g) ? ConfigFetchHandler.FetchResponse.m86528a(date, configContainerM86539e) : ConfigFetchHandler.FetchResponse.m86529b(configContainerM86539e, headerField);
            } catch (Throwable th) {
                httpURLConnection.disconnect();
                try {
                    httpURLConnection.getInputStream().close();
                } catch (IOException unused2) {
                }
                throw th;
            }
        } catch (IOException | JSONException e3) {
            throw new FirebaseRemoteConfigClientException("The client had an error while calling the backend!", e3);
        }
    }
}
