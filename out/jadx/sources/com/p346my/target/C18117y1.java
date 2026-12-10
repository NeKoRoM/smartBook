package com.p346my.target;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13293am;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Map;

/* JADX INFO: renamed from: com.my.target.y1 */
/* JADX INFO: loaded from: classes7.dex */
public final class C18117y1 extends AbstractC17718b2 {

    /* JADX INFO: renamed from: a */
    public static final Charset f129566a = StandardCharsets.UTF_8;

    /* JADX INFO: renamed from: a */
    public static C18117y1 m118286a() {
        return new C18117y1();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m118287a(Context context) {
        NetworkCapabilities networkCapabilities;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (Build.VERSION.SDK_INT < 23) {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                return activeNetworkInfo != null && activeNetworkInfo.isConnected();
            }
            Network activeNetwork = connectivityManager.getActiveNetwork();
            if (activeNetwork == null || (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) == null) {
                return false;
            }
            return networkCapabilities.hasTransport(1) || networkCapabilities.hasTransport(0) || networkCapabilities.hasTransport(3);
        } catch (Throwable th) {
            AbstractC17864ja.m117087a("HttpAdRequest: can't check network state " + th.getMessage());
            return false;
        }
    }

    @Override // com.p346my.target.AbstractC17718b2
    /* JADX INFO: renamed from: a */
    public C17735c2 mo116405a(String str, String str2, Map map, Context context) {
        HttpURLConnection httpURLConnection;
        String str3;
        C17735c2 c17735c2 = new C17735c2();
        HttpURLConnection httpURLConnection2 = null;
        try {
            AbstractC17864ja.m117087a("HttpAdRequest: Send ad request - " + str);
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                httpURLConnection.setReadTimeout(10000);
                httpURLConnection.setConnectTimeout(10000);
                httpURLConnection.setInstanceFollowRedirects(true);
                httpURLConnection.setRequestProperty("connection", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                AbstractC17889l1.m117206a(httpURLConnection);
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                if (str2 != null) {
                    str3 = "body - " + str2;
                    httpURLConnection.setDoOutput(true);
                    httpURLConnection.setRequestMethod(C13293am.f99295b);
                    httpURLConnection.setRequestProperty("Content-Type", "application/x-mtrgdata-v1");
                    OutputStream outputStream = httpURLConnection.getOutputStream();
                    try {
                        outputStream.write(str2.getBytes());
                        outputStream.close();
                    } catch (Throwable th) {
                        if (outputStream != null) {
                            try {
                                outputStream.close();
                            } catch (Throwable th2) {
                                th.addSuppressed(th2);
                            }
                        }
                        throw th;
                    }
                } else {
                    str3 = "url - " + str;
                    httpURLConnection.connect();
                }
                AbstractC17864ja.m117087a("HttpAdRequest: Send ad request, " + str3);
                int responseCode = httpURLConnection.getResponseCode();
                c17735c2.f127932c = responseCode;
                if (responseCode == 200) {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream(), f129566a));
                    try {
                        StringBuilder sb = new StringBuilder();
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                            th = th;
                            httpURLConnection2 = httpURLConnection;
                            if (th instanceof SocketTimeoutException) {
                                c17735c2.f127932c = 408;
                            }
                            c17735c2.f127930a = false;
                            c17735c2.f127934e = th.getMessage();
                            AbstractC17864ja.m117087a("HttpAdRequest: Ad request error - " + c17735c2.f127934e);
                            httpURLConnection = httpURLConnection2;
                        }
                        c17735c2.f127933d = sb.toString();
                        bufferedReader.close();
                    } catch (Throwable th3) {
                        try {
                            bufferedReader.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                        throw th3;
                    }
                } else if (responseCode != 204) {
                    c17735c2.f127930a = false;
                    c17735c2.f127934e = "Ad request error - response code " + responseCode;
                    AbstractC17864ja.m117087a("HttpAdRequest: " + c17735c2.f127934e);
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection2 = httpURLConnection;
            }
        } catch (Throwable th6) {
            th = th6;
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        return c17735c2;
    }
}
