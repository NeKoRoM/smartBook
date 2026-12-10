package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageManager;
import android.util.Log;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Clock;
import com.google.android.gms.common.util.DefaultClock;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.google.firebase.remoteconfig.ConfigUpdate;
import com.google.firebase.remoteconfig.ConfigUpdateListener;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigServerException;
import com.json.C13293am;
import com.json.C13832nb;
import com.json.mediationsdk.metadata.C13781a;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class ConfigRealtimeHttpClient {

    /* JADX INFO: renamed from: q */
    static final int[] f91983q = {2, 4, 8, 16, 32, 64, 128, 256};

    /* JADX INFO: renamed from: r */
    private static final Pattern f91984r = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* JADX INFO: renamed from: a */
    private final Set f91985a;

    /* JADX INFO: renamed from: c */
    private int f91987c;

    /* JADX INFO: renamed from: g */
    private final ScheduledExecutorService f91991g;

    /* JADX INFO: renamed from: h */
    private final ConfigFetchHandler f91992h;

    /* JADX INFO: renamed from: i */
    private final FirebaseApp f91993i;

    /* JADX INFO: renamed from: j */
    private final FirebaseInstallationsApi f91994j;

    /* JADX INFO: renamed from: k */
    ConfigCacheClient f91995k;

    /* JADX INFO: renamed from: l */
    private final Context f91996l;

    /* JADX INFO: renamed from: m */
    private final String f91997m;

    /* JADX INFO: renamed from: p */
    private final ConfigMetadataClient f92000p;

    /* JADX INFO: renamed from: f */
    private final int f91990f = 8;

    /* JADX INFO: renamed from: b */
    private boolean f91986b = false;

    /* JADX INFO: renamed from: n */
    private final Random f91998n = new Random();

    /* JADX INFO: renamed from: o */
    private final Clock f91999o = DefaultClock.getInstance();

    /* JADX INFO: renamed from: d */
    private boolean f91988d = false;

    /* JADX INFO: renamed from: e */
    private boolean f91989e = false;

    public ConfigRealtimeHttpClient(FirebaseApp firebaseApp, FirebaseInstallationsApi firebaseInstallationsApi, ConfigFetchHandler configFetchHandler, ConfigCacheClient configCacheClient, Context context, String str, Set set, ConfigMetadataClient configMetadataClient, ScheduledExecutorService scheduledExecutorService) {
        this.f91985a = set;
        this.f91991g = scheduledExecutorService;
        this.f91987c = Math.max(8 - configMetadataClient.m86570h().m86583b(), 1);
        this.f91993i = firebaseApp;
        this.f91992h = configFetchHandler;
        this.f91994j = firebaseInstallationsApi;
        this.f91995k = configCacheClient;
        this.f91996l = context;
        this.f91997m = str;
        this.f92000p = configMetadataClient;
    }

    /* JADX INFO: renamed from: D */
    private void m86589D(Date date) {
        int iM86583b = this.f92000p.m86570h().m86583b() + 1;
        this.f92000p.m86576n(iM86583b, new Date(date.getTime() + m86599m(iM86583b)));
    }

    /* JADX INFO: renamed from: f */
    private synchronized boolean m86594f() {
        return (this.f91985a.isEmpty() || this.f91986b || this.f91988d || this.f91989e) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    private JSONObject m86595i(String str) {
        HashMap map = new HashMap();
        map.put("project", m86597k(this.f91993i.m82281n().m82307c()));
        map.put("namespace", this.f91997m);
        map.put("lastKnownVersionNumber", Long.toString(this.f91992h.m86527r()));
        map.put("appId", this.f91993i.m82281n().m82307c());
        map.put("sdkVersion", "22.0.1");
        map.put("appInstanceId", str);
        return new JSONObject(map);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public synchronized void m86596j() {
        this.f91988d = true;
    }

    /* JADX INFO: renamed from: k */
    private static String m86597k(String str) {
        Matcher matcher = f91984r.matcher(str);
        if (matcher.matches()) {
            return matcher.group(1);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private String m86598l() {
        try {
            Context context = this.f91996l;
            byte[] packageCertificateHashBytes = AndroidUtilsLight.getPackageCertificateHashBytes(context, context.getPackageName());
            if (packageCertificateHashBytes != null) {
                return Hex.bytesToStringUppercase(packageCertificateHashBytes, false);
            }
            Log.e("FirebaseRemoteConfig", "Could not get fingerprint hash for package: " + this.f91996l.getPackageName());
            return null;
        } catch (PackageManager.NameNotFoundException unused) {
            Log.i("FirebaseRemoteConfig", "No such package: " + this.f91996l.getPackageName());
            return null;
        }
    }

    /* JADX INFO: renamed from: m */
    private long m86599m(int i3) {
        int[] iArr = f91983q;
        int length = iArr.length;
        if (i3 >= length) {
            i3 = length;
        }
        long millis = TimeUnit.MINUTES.toMillis(iArr[i3 - 1]);
        return (millis / 2) + ((long) this.f91998n.nextInt((int) millis));
    }

    /* JADX INFO: renamed from: n */
    private String m86600n(String str) {
        return String.format("https://firebaseremoteconfigrealtime.googleapis.com/v1/projects/%s/namespaces/%s:streamFetchInvalidations", m86597k(this.f91993i.m82281n().m82307c()), str);
    }

    /* JADX INFO: renamed from: o */
    private URL m86601o() {
        try {
            return new URL(m86600n(this.f91997m));
        } catch (MalformedURLException unused) {
            Log.e("FirebaseRemoteConfig", "URL is malformed");
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    private boolean m86602p(int i3) {
        return i3 == 408 || i3 == 429 || i3 == 502 || i3 == 503 || i3 == 504;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:25:0x0074  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient] */
    /* JADX WARN: Type inference failed for: r12v0, types: [com.google.android.gms.tasks.Task] */
    /* JADX WARN: Type inference failed for: r12v14, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.net.HttpURLConnection] */
    /* JADX INFO: renamed from: q */
    public /* synthetic */ Task m86603q(Task task, Task task2) throws Throwable {
        Integer num;
        Throwable th;
        Integer numValueOf;
        FirebaseRemoteConfigServerException firebaseRemoteConfigServerException;
        try {
            try {
                if (!task.isSuccessful()) {
                    throw new IOException(task.getException());
                }
                m86610y(true);
                task = (HttpURLConnection) task.getResult();
                try {
                    int responseCode = task.getResponseCode();
                    numValueOf = Integer.valueOf(responseCode);
                    if (responseCode == 200) {
                        try {
                            m86608v();
                            this.f92000p.m86572j();
                            m86612B(task).m86464i();
                        } catch (IOException e3) {
                            e = e3;
                            Log.d("FirebaseRemoteConfig", "Exception connecting to real-time RC backend. Retrying the connection...", e);
                            m86615g(task);
                            m86610y(false);
                            boolean z2 = numValueOf == null || m86602p(numValueOf.intValue());
                            if (z2) {
                                m86589D(new Date(this.f91999o.currentTimeMillis()));
                            }
                            if (z2 || numValueOf.intValue() == 200) {
                                m86617w();
                            } else {
                                String strM86606t = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                                if (numValueOf.intValue() == 403) {
                                    strM86606t = m86606t(task.getErrorStream());
                                }
                                firebaseRemoteConfigServerException = new FirebaseRemoteConfigServerException(numValueOf.intValue(), strM86606t, FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR);
                            }
                            return Tasks.forResult(null);
                        }
                    }
                    m86615g(task);
                    m86610y(false);
                    boolean zM86602p = m86602p(responseCode);
                    if (zM86602p) {
                        m86589D(new Date(this.f91999o.currentTimeMillis()));
                    }
                    if (zM86602p || responseCode == 200) {
                        m86617w();
                    } else {
                        String strM86606t2 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", numValueOf);
                        if (responseCode == 403) {
                            strM86606t2 = m86606t(task.getErrorStream());
                        }
                        firebaseRemoteConfigServerException = new FirebaseRemoteConfigServerException(responseCode, strM86606t2, FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR);
                        m86607u(firebaseRemoteConfigServerException);
                    }
                } catch (IOException e4) {
                    e = e4;
                    numValueOf = null;
                } catch (Throwable th2) {
                    num = null;
                    th = th2;
                    m86615g(task);
                    m86610y(false);
                    boolean z3 = num == null || m86602p(num.intValue());
                    if (z3) {
                        m86589D(new Date(this.f91999o.currentTimeMillis()));
                    }
                    if (z3 || num.intValue() == 200) {
                        m86617w();
                    } else {
                        String strM86606t3 = String.format("Unable to connect to the server. Try again in a few minutes. HTTP status code: %d", num);
                        if (num.intValue() == 403) {
                            strM86606t3 = m86606t(task.getErrorStream());
                        }
                        m86607u(new FirebaseRemoteConfigServerException(num.intValue(), strM86606t3, FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR));
                    }
                    throw th;
                }
                return Tasks.forResult(null);
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (IOException e5) {
            e = e5;
            task = 0;
            numValueOf = null;
        } catch (Throwable th4) {
            num = null;
            th = th4;
            task = 0;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public /* synthetic */ Task m86604r(Task task, Task task2, Task task3) {
        if (!task.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation auth token for config update listener connection.", task.getException()));
        }
        if (!task2.isSuccessful()) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Firebase Installations failed to get installation ID for config update listener connection.", task2.getException()));
        }
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) m86601o().openConnection();
            m86611A(httpURLConnection, (String) task2.getResult(), ((InstallationTokenResult) task.getResult()).mo85072b());
            return Tasks.forResult(httpURLConnection);
        } catch (IOException e3) {
            return Tasks.forException(new FirebaseRemoteConfigClientException("Failed to open HTTP stream connection", e3));
        }
    }

    /* JADX INFO: renamed from: s */
    private synchronized void m86605s(long j3) {
        try {
            if (m86594f()) {
                int i3 = this.f91987c;
                if (i3 > 0) {
                    this.f91987c = i3 - 1;
                    this.f91991g.schedule(new Runnable() { // from class: com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient.1
                        @Override // java.lang.Runnable
                        public void run() {
                            ConfigRealtimeHttpClient.this.m86614e();
                        }
                    }, j3, TimeUnit.MILLISECONDS);
                } else if (!this.f91989e) {
                    m86607u(new FirebaseRemoteConfigClientException("Unable to connect to the server. Check your connection and try again.", FirebaseRemoteConfigException.Code.CONFIG_UPDATE_STREAM_ERROR));
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: t */
    private String m86606t(InputStream inputStream) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream));
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb.append(line);
            }
        } catch (IOException unused) {
            if (sb.length() == 0) {
                return "Unable to connect to the server, access is forbidden. HTTP status code: 403";
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public synchronized void m86607u(FirebaseRemoteConfigException firebaseRemoteConfigException) {
        Iterator it = this.f91985a.iterator();
        while (it.hasNext()) {
            ((ConfigUpdateListener) it.next()).mo86387b(firebaseRemoteConfigException);
        }
    }

    /* JADX INFO: renamed from: v */
    private synchronized void m86608v() {
        this.f91987c = 8;
    }

    /* JADX INFO: renamed from: x */
    private void m86609x(HttpURLConnection httpURLConnection, String str) {
        httpURLConnection.setRequestProperty("X-Goog-Firebase-Installations-Auth", str);
        httpURLConnection.setRequestProperty("X-Goog-Api-Key", this.f91993i.m82281n().m82306b());
        httpURLConnection.setRequestProperty("X-Android-Package", this.f91996l.getPackageName());
        httpURLConnection.setRequestProperty("X-Android-Cert", m86598l());
        httpURLConnection.setRequestProperty("X-Google-GFE-Can-Retry", "yes");
        httpURLConnection.setRequestProperty("X-Accept-Response-Streaming", C13781a.f101796g);
        httpURLConnection.setRequestProperty("Content-Type", C13832nb.f102270L);
        httpURLConnection.setRequestProperty("Accept", C13832nb.f102270L);
    }

    /* JADX INFO: renamed from: y */
    private synchronized void m86610y(boolean z2) {
        this.f91986b = z2;
    }

    /* JADX INFO: renamed from: A */
    public void m86611A(HttpURLConnection httpURLConnection, String str, String str2) throws IOException {
        httpURLConnection.setRequestMethod(C13293am.f99295b);
        m86609x(httpURLConnection, str2);
        byte[] bytes = m86595i(str).toString().getBytes(C13832nb.f102272N);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bytes);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    /* JADX INFO: renamed from: B */
    public synchronized ConfigAutoFetch m86612B(HttpURLConnection httpURLConnection) {
        return new ConfigAutoFetch(httpURLConnection, this.f91992h, this.f91995k, this.f91985a, new ConfigUpdateListener() { // from class: com.google.firebase.remoteconfig.internal.ConfigRealtimeHttpClient.2
            @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
            /* JADX INFO: renamed from: a */
            public void mo86386a(ConfigUpdate configUpdate) {
            }

            @Override // com.google.firebase.remoteconfig.ConfigUpdateListener
            /* JADX INFO: renamed from: b */
            public void mo86387b(FirebaseRemoteConfigException firebaseRemoteConfigException) {
                ConfigRealtimeHttpClient.this.m86596j();
                ConfigRealtimeHttpClient.this.m86607u(firebaseRemoteConfigException);
            }
        }, this.f91991g);
    }

    /* JADX INFO: renamed from: C */
    public void m86613C() {
        m86605s(0L);
    }

    /* JADX INFO: renamed from: e */
    public void m86614e() {
        if (m86594f()) {
            if (new Date(this.f91999o.currentTimeMillis()).before(this.f92000p.m86570h().m86582a())) {
                m86617w();
            } else {
                final Task taskM86616h = m86616h();
                Tasks.whenAllComplete((Task<?>[]) new Task[]{taskM86616h}).continueWith(this.f91991g, new Continuation() { // from class: com.google.firebase.remoteconfig.internal.k
                    @Override // com.google.android.gms.tasks.Continuation
                    public final Object then(Task task) {
                        return this.f92043a.m86603q(taskM86616h, task);
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: g */
    public void m86615g(HttpURLConnection httpURLConnection) {
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
            try {
                httpURLConnection.getInputStream().close();
                if (httpURLConnection.getErrorStream() != null) {
                    httpURLConnection.getErrorStream().close();
                }
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public Task m86616h() {
        final Task taskMo85109a = this.f91994j.mo85109a(false);
        final Task id = this.f91994j.getId();
        return Tasks.whenAllComplete((Task<?>[]) new Task[]{taskMo85109a, id}).continueWithTask(this.f91991g, new Continuation() { // from class: com.google.firebase.remoteconfig.internal.l
            @Override // com.google.android.gms.tasks.Continuation
            public final Object then(Task task) {
                return this.f92045a.m86604r(taskMo85109a, id, task);
            }
        });
    }

    /* JADX INFO: renamed from: w */
    public synchronized void m86617w() {
        m86605s(Math.max(0L, this.f92000p.m86570h().m86582a().getTime() - new Date(this.f91999o.currentTimeMillis()).getTime()));
    }

    /* JADX INFO: renamed from: z */
    void m86618z(boolean z2) {
        this.f91989e = z2;
    }
}
