package com.google.android.datatransport.cct;

import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.cct.internal.AndroidClientInfo;
import com.google.android.datatransport.cct.internal.BatchedLogRequest;
import com.google.android.datatransport.cct.internal.ClientInfo;
import com.google.android.datatransport.cct.internal.ComplianceData;
import com.google.android.datatransport.cct.internal.ExperimentIds;
import com.google.android.datatransport.cct.internal.ExternalPRequestContext;
import com.google.android.datatransport.cct.internal.ExternalPrivacyContext;
import com.google.android.datatransport.cct.internal.LogEvent;
import com.google.android.datatransport.cct.internal.LogRequest;
import com.google.android.datatransport.cct.internal.LogResponse;
import com.google.android.datatransport.cct.internal.NetworkConnectionInfo;
import com.google.android.datatransport.cct.internal.QosTier;
import com.google.android.datatransport.runtime.EncodedPayload;
import com.google.android.datatransport.runtime.EventInternal;
import com.google.android.datatransport.runtime.backends.BackendRequest;
import com.google.android.datatransport.runtime.backends.BackendResponse;
import com.google.android.datatransport.runtime.backends.TransportBackend;
import com.google.android.datatransport.runtime.logging.Logging;
import com.google.android.datatransport.runtime.retries.Function;
import com.google.android.datatransport.runtime.retries.Retries;
import com.google.android.datatransport.runtime.retries.RetryStrategy;
import com.google.android.datatransport.runtime.time.Clock;
import com.google.firebase.encoders.DataEncoder;
import com.google.firebase.encoders.EncodingException;
import com.json.C13293am;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import ru.yoomoney.sdk.auth.net.HttpHeaders;

/* JADX INFO: loaded from: classes8.dex */
final class CctTransportBackend implements TransportBackend {

    /* JADX INFO: renamed from: a */
    private final DataEncoder f72750a;

    /* JADX INFO: renamed from: b */
    private final ConnectivityManager f72751b;

    /* JADX INFO: renamed from: c */
    private final Context f72752c;

    /* JADX INFO: renamed from: d */
    final URL f72753d;

    /* JADX INFO: renamed from: e */
    private final Clock f72754e;

    /* JADX INFO: renamed from: f */
    private final Clock f72755f;

    /* JADX INFO: renamed from: g */
    private final int f72756g;

    /* JADX INFO: loaded from: classes11.dex */
    static final class HttpRequest {

        /* JADX INFO: renamed from: a */
        final URL f72757a;

        /* JADX INFO: renamed from: b */
        final BatchedLogRequest f72758b;

        /* JADX INFO: renamed from: c */
        final String f72759c;

        HttpRequest(URL url, BatchedLogRequest batchedLogRequest, String str) {
            this.f72757a = url;
            this.f72758b = batchedLogRequest;
            this.f72759c = str;
        }

        /* JADX INFO: renamed from: a */
        HttpRequest m66616a(URL url) {
            return new HttpRequest(url, this.f72758b, this.f72759c);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    static final class HttpResponse {

        /* JADX INFO: renamed from: a */
        final int f72760a;

        /* JADX INFO: renamed from: b */
        final URL f72761b;

        /* JADX INFO: renamed from: c */
        final long f72762c;

        HttpResponse(int i3, URL url, long j3) {
            this.f72760a = i3;
            this.f72761b = url;
            this.f72762c = j3;
        }
    }

    CctTransportBackend(Context context, Clock clock, Clock clock2) {
        this(context, clock, clock2, 130000);
    }

    CctTransportBackend(Context context, Clock clock, Clock clock2, int i3) {
        this.f72750a = BatchedLogRequest.m66718b();
        this.f72752c = context;
        this.f72751b = (ConnectivityManager) context.getSystemService("connectivity");
        this.f72753d = m66613o(CCTDestination.f72742c);
        this.f72754e = clock2;
        this.f72755f = clock;
        this.f72756g = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public HttpResponse m66603e(HttpRequest httpRequest) throws IOException {
        Logging.m66906f("CctTransportBackend", "Making request to: %s", httpRequest.f72757a);
        HttpURLConnection httpURLConnection = (HttpURLConnection) httpRequest.f72757a.openConnection();
        httpURLConnection.setConnectTimeout(30000);
        httpURLConnection.setReadTimeout(this.f72756g);
        httpURLConnection.setDoOutput(true);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestMethod(C13293am.f99295b);
        httpURLConnection.setRequestProperty("User-Agent", String.format("datatransport/%s android/", "3.3.0"));
        httpURLConnection.setRequestProperty("Content-Encoding", "gzip");
        httpURLConnection.setRequestProperty("Content-Type", C13832nb.f102270L);
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String str = httpRequest.f72759c;
        if (str != null) {
            httpURLConnection.setRequestProperty("X-Goog-Api-Key", str);
        }
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(outputStream);
                try {
                    this.f72750a.mo84953b(httpRequest.f72758b, new BufferedWriter(new OutputStreamWriter(gZIPOutputStream)));
                    gZIPOutputStream.close();
                    if (outputStream != null) {
                        outputStream.close();
                    }
                    int responseCode = httpURLConnection.getResponseCode();
                    Logging.m66906f("CctTransportBackend", "Status Code: %d", Integer.valueOf(responseCode));
                    Logging.m66902b("CctTransportBackend", "Content-Type: %s", httpURLConnection.getHeaderField("Content-Type"));
                    Logging.m66902b("CctTransportBackend", "Content-Encoding: %s", httpURLConnection.getHeaderField("Content-Encoding"));
                    if (responseCode == 302 || responseCode == 301 || responseCode == 307) {
                        return new HttpResponse(responseCode, new URL(httpURLConnection.getHeaderField(HttpHeaders.LOCATION)), 0L);
                    }
                    if (responseCode != 200) {
                        return new HttpResponse(responseCode, null, 0L);
                    }
                    InputStream inputStream = httpURLConnection.getInputStream();
                    try {
                        InputStream inputStreamM66612n = m66612n(inputStream, httpURLConnection.getHeaderField("Content-Encoding"));
                        try {
                            HttpResponse httpResponse = new HttpResponse(responseCode, null, LogResponse.m66731b(new BufferedReader(new InputStreamReader(inputStreamM66612n))).mo66711c());
                            if (inputStreamM66612n != null) {
                                inputStreamM66612n.close();
                            }
                            if (inputStream != null) {
                                inputStream.close();
                            }
                            return httpResponse;
                        } catch (Throwable th) {
                            if (inputStreamM66612n != null) {
                                try {
                                    inputStreamM66612n.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                            }
                            throw th;
                        }
                    } catch (Throwable th3) {
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                        }
                        throw th3;
                    }
                } catch (Throwable th5) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th6) {
                        th5.addSuppressed(th6);
                    }
                    throw th5;
                }
            } catch (Throwable th7) {
                if (outputStream != null) {
                    try {
                        outputStream.close();
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                    }
                }
                throw th7;
            }
        } catch (EncodingException e3) {
            e = e3;
            Logging.m66904d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new HttpResponse(CommonGatewayClient.CODE_400, null, 0L);
        } catch (ConnectException e4) {
            e = e4;
            Logging.m66904d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new HttpResponse(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, null, 0L);
        } catch (UnknownHostException e5) {
            e = e5;
            Logging.m66904d("CctTransportBackend", "Couldn't open connection, returning with 500", e);
            return new HttpResponse(UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE, null, 0L);
        } catch (IOException e6) {
            e = e6;
            Logging.m66904d("CctTransportBackend", "Couldn't encode request, returning with 400", e);
            return new HttpResponse(CommonGatewayClient.CODE_400, null, 0L);
        }
    }

    /* JADX INFO: renamed from: f */
    private static String m66604f(Context context) {
        String simOperator = m66609k(context).getSimOperator();
        return simOperator != null ? simOperator : "";
    }

    /* JADX INFO: renamed from: g */
    private static int m66605g(NetworkInfo networkInfo) {
        if (networkInfo == null) {
            return NetworkConnectionInfo.MobileSubtype.UNKNOWN_MOBILE_SUBTYPE.m66734b();
        }
        int subtype = networkInfo.getSubtype();
        if (subtype == -1) {
            return NetworkConnectionInfo.MobileSubtype.COMBINED.m66734b();
        }
        if (NetworkConnectionInfo.MobileSubtype.m66733a(subtype) != null) {
            return subtype;
        }
        return 0;
    }

    /* JADX INFO: renamed from: h */
    private static int m66606h(NetworkInfo networkInfo) {
        return networkInfo == null ? NetworkConnectionInfo.NetworkType.NONE.m66736b() : networkInfo.getType();
    }

    /* JADX INFO: renamed from: i */
    private static int m66607i(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e3) {
            Logging.m66904d("CctTransportBackend", "Unable to find version code for package", e3);
            return -1;
        }
    }

    /* JADX INFO: renamed from: j */
    private BatchedLogRequest m66608j(BackendRequest backendRequest) {
        LogEvent.Builder builderM66726l;
        HashMap map = new HashMap();
        for (EventInternal eventInternal : backendRequest.mo66827b()) {
            String strMo66752n = eventInternal.mo66752n();
            if (map.containsKey(strMo66752n)) {
                ((List) map.get(strMo66752n)).add(eventInternal);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(eventInternal);
                map.put(strMo66752n, arrayList);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            EventInternal eventInternal2 = (EventInternal) ((List) entry.getValue()).get(0);
            LogRequest.Builder builderMo66704b = LogRequest.m66727a().mo66708f(QosTier.DEFAULT).mo66709g(this.f72755f.mo67133a()).mo66710h(this.f72754e.mo67133a()).mo66704b(ClientInfo.m66719a().mo66660c(ClientInfo.ClientType.ANDROID_FIREBASE).mo66659b(AndroidClientInfo.m66619a().mo66644m(Integer.valueOf(eventInternal2.m66794i("sdk-version"))).mo66641j(eventInternal2.m66793b("model")).mo66637f(eventInternal2.m66793b("hardware")).mo66635d(eventInternal2.m66793b(C14170v8.h.f104137G)).mo66643l(eventInternal2.m66793b(AppLovinEventTypes.USER_VIEWED_PRODUCT)).mo66642k(eventInternal2.m66793b("os-uild")).mo66639h(eventInternal2.m66793b(CommonUrlParts.MANUFACTURER)).mo66636e(eventInternal2.m66793b("fingerprint")).mo66634c(eventInternal2.m66793b(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY)).mo66638g(eventInternal2.m66793b(CommonUrlParts.LOCALE)).mo66640i(eventInternal2.m66793b("mcc_mnc")).mo66633b(eventInternal2.m66793b("application_build")).mo66632a()).mo66658a());
            try {
                builderMo66704b.m66728i(Integer.parseInt((String) entry.getKey()));
            } catch (NumberFormatException unused) {
                builderMo66704b.m66729j((String) entry.getKey());
            }
            ArrayList arrayList3 = new ArrayList();
            for (EventInternal eventInternal3 : (List) entry.getValue()) {
                EncodedPayload encodedPayloadMo66746e = eventInternal3.mo66746e();
                Encoding encodingM66791b = encodedPayloadMo66746e.m66791b();
                if (encodingM66791b.equals(Encoding.m66585b("proto"))) {
                    builderM66726l = LogEvent.m66726l(encodedPayloadMo66746e.m66790a());
                } else if (encodingM66791b.equals(Encoding.m66585b("json"))) {
                    builderM66726l = LogEvent.m66725k(new String(encodedPayloadMo66746e.m66790a(), Charset.forName(C16907C.UTF8_NAME)));
                } else {
                    Logging.m66907g("CctTransportBackend", "Received event of unsupported encoding %s. Skipping...", encodingM66791b);
                }
                builderM66726l.mo66689d(eventInternal3.mo66747f()).mo66690e(eventInternal3.mo66753o()).mo66695j(eventInternal3.m66795j("tz-offset")).mo66692g(NetworkConnectionInfo.m66732a().mo66716c(NetworkConnectionInfo.NetworkType.m66735a(eventInternal3.m66794i("net-type"))).mo66715b(NetworkConnectionInfo.MobileSubtype.m66733a(eventInternal3.m66794i("mobile-subtype"))).mo66714a());
                if (eventInternal3.mo66745d() != null) {
                    builderM66726l.mo66688c(eventInternal3.mo66745d());
                }
                if (eventInternal3.mo66750l() != null) {
                    builderM66726l.mo66687b(ComplianceData.m66720a().mo66664b(ExternalPrivacyContext.m66723a().mo66676b(ExternalPRequestContext.m66722a().mo66673b(eventInternal3.mo66750l()).mo66672a()).mo66675a()).mo66665c(ComplianceData.ProductIdOrigin.EVENT_OVERRIDE).mo66663a());
                }
                if (eventInternal3.mo66748g() != null || eventInternal3.mo66749h() != null) {
                    ExperimentIds.Builder builderM66721a = ExperimentIds.m66721a();
                    if (eventInternal3.mo66748g() != null) {
                        builderM66721a.mo66669b(eventInternal3.mo66748g());
                    }
                    if (eventInternal3.mo66749h() != null) {
                        builderM66721a.mo66670c(eventInternal3.mo66749h());
                    }
                    builderM66726l.mo66691f(builderM66721a.mo66668a());
                }
                arrayList3.add(builderM66726l.mo66686a());
            }
            builderMo66704b.mo66705c(arrayList3);
            arrayList2.add(builderMo66704b.mo66703a());
        }
        return BatchedLogRequest.m66717a(arrayList2);
    }

    /* JADX INFO: renamed from: k */
    private static TelephonyManager m66609k(Context context) {
        return (TelephonyManager) context.getSystemService("phone");
    }

    /* JADX INFO: renamed from: l */
    static long m66610l() {
        Calendar.getInstance();
        return TimeZone.getDefault().getOffset(Calendar.getInstance().getTimeInMillis()) / 1000;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static /* synthetic */ HttpRequest m66611m(HttpRequest httpRequest, HttpResponse httpResponse) {
        URL url = httpResponse.f72761b;
        if (url == null) {
            return null;
        }
        Logging.m66902b("CctTransportBackend", "Following redirect to: %s", url);
        return httpRequest.m66616a(httpResponse.f72761b);
    }

    /* JADX INFO: renamed from: n */
    private static InputStream m66612n(InputStream inputStream, String str) {
        return "gzip".equals(str) ? new GZIPInputStream(inputStream) : inputStream;
    }

    /* JADX INFO: renamed from: o */
    private static URL m66613o(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e3) {
            throw new IllegalArgumentException("Invalid url: " + str, e3);
        }
    }

    @Override // com.google.android.datatransport.runtime.backends.TransportBackend
    /* JADX INFO: renamed from: a */
    public EventInternal mo66614a(EventInternal eventInternal) {
        NetworkInfo activeNetworkInfo = this.f72751b.getActiveNetworkInfo();
        return eventInternal.m66797p().m66798a("sdk-version", Build.VERSION.SDK_INT).m66800c("model", Build.MODEL).m66800c("hardware", Build.HARDWARE).m66800c(C14170v8.h.f104137G, Build.DEVICE).m66800c(AppLovinEventTypes.USER_VIEWED_PRODUCT, Build.PRODUCT).m66800c("os-uild", Build.ID).m66800c(CommonUrlParts.MANUFACTURER, Build.MANUFACTURER).m66800c("fingerprint", Build.FINGERPRINT).m66799b("tz-offset", m66610l()).m66798a("net-type", m66606h(activeNetworkInfo)).m66798a("mobile-subtype", m66605g(activeNetworkInfo)).m66800c(ImpressionData.IMPRESSION_DATA_KEY_COUNTRY, Locale.getDefault().getCountry()).m66800c(CommonUrlParts.LOCALE, Locale.getDefault().getLanguage()).m66800c("mcc_mnc", m66604f(this.f72752c)).m66800c("application_build", Integer.toString(m66607i(this.f72752c))).mo66754d();
    }

    @Override // com.google.android.datatransport.runtime.backends.TransportBackend
    /* JADX INFO: renamed from: b */
    public BackendResponse mo66615b(BackendRequest backendRequest) {
        BatchedLogRequest batchedLogRequestM66608j = m66608j(backendRequest);
        URL urlM66613o = this.f72753d;
        String strM66599d = null;
        if (backendRequest.mo66828c() != null) {
            try {
                CCTDestination cCTDestinationM66596c = CCTDestination.m66596c(backendRequest.mo66828c());
                strM66599d = cCTDestinationM66596c.m66599d() != null ? cCTDestinationM66596c.m66599d() : null;
                if (cCTDestinationM66596c.m66600e() != null) {
                    urlM66613o = m66613o(cCTDestinationM66596c.m66600e());
                }
            } catch (IllegalArgumentException unused) {
                return BackendResponse.m66839a();
            }
        }
        try {
            HttpResponse httpResponse = (HttpResponse) Retries.m66908a(5, new HttpRequest(urlM66613o, batchedLogRequestM66608j, strM66599d), new Function() { // from class: com.google.android.datatransport.cct.a
                @Override // com.google.android.datatransport.runtime.retries.Function
                public final Object apply(Object obj) {
                    return this.f72763a.m66603e((CctTransportBackend.HttpRequest) obj);
                }
            }, new RetryStrategy() { // from class: com.google.android.datatransport.cct.b
                @Override // com.google.android.datatransport.runtime.retries.RetryStrategy
                /* JADX INFO: renamed from: a */
                public final Object mo66618a(Object obj, Object obj2) {
                    return CctTransportBackend.m66611m((CctTransportBackend.HttpRequest) obj, (CctTransportBackend.HttpResponse) obj2);
                }
            });
            int i3 = httpResponse.f72760a;
            if (i3 == 200) {
                return BackendResponse.m66841e(httpResponse.f72762c);
            }
            if (i3 < 500 && i3 != 404) {
                return i3 == 400 ? BackendResponse.m66840d() : BackendResponse.m66839a();
            }
            return BackendResponse.m66842f();
        } catch (IOException e3) {
            Logging.m66904d("CctTransportBackend", "Could not make request to the backend", e3);
            return BackendResponse.m66842f();
        }
    }
}
