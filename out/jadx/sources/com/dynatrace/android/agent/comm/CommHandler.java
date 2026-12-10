package com.dynatrace.android.agent.comm;

import android.os.Build;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.comm.ssl.LocalX509TrustManager;
import com.dynatrace.android.agent.events.eventsapi.EventPayloadUtility;
import com.dynatrace.android.agent.util.Utility;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;

/* JADX INFO: loaded from: classes8.dex */
public class CommHandler {

    /* JADX INFO: renamed from: a */
    private static final String f68547a = Global.f68522a + "CommHandler";

    /* JADX INFO: renamed from: b */
    private static int f68548b = 10000;

    /* JADX INFO: renamed from: c */
    private static int f68549c = 30000;

    /* JADX INFO: renamed from: a */
    private static byte[] m61067a(byte[] bArr) {
        return Utility.m61504m(new GZIPInputStream(new ByteArrayInputStream(bArr)));
    }

    /* JADX INFO: renamed from: c */
    private static boolean m61068c(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    /* JADX INFO: renamed from: d */
    private HttpURLConnection m61069d(URL url) throws NoSuchAlgorithmException, KeyManagementException {
        if (!HttpConstants.f68553b) {
            return (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        }
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
        if (Build.VERSION.SDK_INT < 24 || HttpConstants.f68555d != null || HttpConstants.f68554c) {
            SSLContext sSLContext = SSLContext.getInstance("TLS");
            sSLContext.init(HttpConstants.f68556e, new TrustManager[]{new LocalX509TrustManager(HttpConstants.f68555d, HttpConstants.f68554c)}, new SecureRandom());
            httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
        }
        return httpsURLConnection;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0140  */
    /* JADX WARN: Code duplicated, block: B:73:0x0145 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    HttpResponse m61070b(String str, String str2, boolean z2) throws Throwable {
        BufferedInputStream bufferedInputStream;
        byte[] bArrM61504m;
        InputStream errorStream;
        HttpURLConnection httpURLConnection = null;
        String str3 = null;
        try {
            HttpURLConnection httpURLConnectionM61069d = m61069d(new URL(str));
            try {
                httpURLConnectionM61069d.setConnectTimeout(f68548b);
                httpURLConnectionM61069d.setReadTimeout(f68549c);
                if (!z2) {
                    httpURLConnectionM61069d.setRequestProperty("Connection", CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
                }
                Map map = HttpConstants.f68552a;
                if (map != null) {
                    for (Map.Entry entry : map.entrySet()) {
                        httpURLConnectionM61069d.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                    }
                }
                httpURLConnectionM61069d.addRequestProperty("Accept-Encoding", "identity, gzip");
                if (str2 != null) {
                    httpURLConnectionM61069d.setRequestProperty("Content-Type", "text/plain; charset=utf-8");
                    httpURLConnectionM61069d.setRequestProperty("Content-Encoding", "gzip");
                    httpURLConnectionM61069d.setDoOutput(true);
                    if (Global.f68523b) {
                        Utility.m61509r(f68547a, String.format("aPOST url[%s] data[%s]", str, str2));
                    }
                    String strM61378a = EventPayloadUtility.m61378a(str2.replace("__tsNow__", String.valueOf(TimeLineProvider.m61057a())), TimeLineProvider.m61058b());
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(httpURLConnectionM61069d.getOutputStream());
                    gZIPOutputStream.write(strM61378a.getBytes(C13832nb.f102272N));
                    gZIPOutputStream.close();
                } else if (Global.f68523b) {
                    Utility.m61509r(f68547a, String.format("Send status request ... %s", str));
                }
                int responseCode = httpURLConnectionM61069d.getResponseCode();
                String responseMessage = httpURLConnectionM61069d.getResponseMessage();
                try {
                    bufferedInputStream = new BufferedInputStream(httpURLConnectionM61069d.getInputStream());
                    try {
                        try {
                            bArrM61504m = Utility.m61504m(bufferedInputStream);
                        } catch (IOException unused) {
                            if (!Global.f68523b || (errorStream = httpURLConnectionM61069d.getErrorStream()) == null) {
                                bArrM61504m = null;
                            } else {
                                BufferedInputStream bufferedInputStream2 = new BufferedInputStream(errorStream);
                                try {
                                    bArrM61504m = Utility.m61504m(bufferedInputStream2);
                                    bufferedInputStream = bufferedInputStream2;
                                } catch (Throwable th) {
                                    th = th;
                                    httpURLConnection = httpURLConnectionM61069d;
                                    bufferedInputStream = bufferedInputStream2;
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    if (bufferedInputStream != null) {
                                        try {
                                            bufferedInputStream.close();
                                        } catch (IOException e3) {
                                            if (Global.f68523b) {
                                                Utility.m61512u(f68547a, "execution of Http-Request fails", e3);
                                            }
                                        }
                                    }
                                    throw th;
                                }
                            }
                        }
                        if (bArrM61504m != null) {
                            if (m61068c(bArrM61504m)) {
                                bArrM61504m = m61067a(bArrM61504m);
                            }
                            str3 = new String(bArrM61504m);
                        }
                        if (Global.f68523b) {
                            Utility.m61509r(f68547a, String.format("Response code: %s, msg: %s, body: %s", Integer.valueOf(responseCode), responseMessage, str3));
                        }
                        HttpResponse httpResponse = new HttpResponse(responseCode, responseMessage, str3, httpURLConnectionM61069d.getHeaderFields());
                        httpURLConnectionM61069d.disconnect();
                        if (bufferedInputStream != null) {
                            try {
                                bufferedInputStream.close();
                            } catch (IOException e4) {
                                if (Global.f68523b) {
                                    Utility.m61512u(f68547a, "execution of Http-Request fails", e4);
                                }
                            }
                        }
                        return httpResponse;
                    } catch (Throwable th2) {
                        th = th2;
                        httpURLConnection = httpURLConnectionM61069d;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        if (bufferedInputStream != null) {
                            bufferedInputStream.close();
                        }
                        throw th;
                    }
                } catch (IOException unused2) {
                    bufferedInputStream = null;
                }
            } catch (Throwable th3) {
                th = th3;
                bufferedInputStream = null;
            }
        } catch (Throwable th4) {
            th = th4;
            bufferedInputStream = null;
        }
    }
}
