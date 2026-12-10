package com.json;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.logger.IronLog;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.i9 */
/* JADX INFO: loaded from: classes3.dex */
public class C13582i9 {

    /* JADX INFO: renamed from: k */
    private static final String f100654k = "1.0.6";

    /* JADX INFO: renamed from: l */
    public static String f100655l = "";

    /* JADX INFO: renamed from: a */
    private final InterfaceC13358ce f100656a;

    /* JADX INFO: renamed from: b */
    private String f100657b;

    /* JADX INFO: renamed from: c */
    private String f100658c;

    /* JADX INFO: renamed from: d */
    private String f100659d;

    /* JADX INFO: renamed from: e */
    private String f100660e;

    /* JADX INFO: renamed from: f */
    private ContextProvider f100661f;

    /* JADX INFO: renamed from: g */
    public Thread.UncaughtExceptionHandler f100662g;

    /* JADX INFO: renamed from: h */
    public String f100663h;

    /* JADX INFO: renamed from: i */
    private String f100664i;

    /* JADX INFO: renamed from: j */
    private boolean f100665j;

    /* JADX INFO: renamed from: com.ironsource.i9$a */
    /* JADX INFO: loaded from: classes13.dex */
    class a implements InterfaceC13307b {
        a() {
        }

        @Override // com.json.InterfaceC13307b
        /* JADX INFO: renamed from: a */
        public void mo90651a() {
            Map<Thread, StackTraceElement[]> allStackTraces = Thread.getAllStackTraces();
            StringBuilder sb = new StringBuilder(128);
            for (Thread thread : allStackTraces.keySet()) {
                StackTraceElement[] stackTrace = thread.getStackTrace();
                if (stackTrace != null && stackTrace.length > 0) {
                    sb.append("*** Thread Name ");
                    sb.append(thread.getName());
                    sb.append(" Thread ID ");
                    sb.append(thread.getId());
                    sb.append(" ");
                    sb.append("(");
                    sb.append(thread.getState().toString());
                    sb.append(")");
                    sb.append(" ***\n");
                    for (StackTraceElement stackTraceElement : stackTrace) {
                        sb.append(stackTraceElement.toString());
                        sb.append(" ");
                        sb.append(thread.getState().toString());
                        sb.append("\n");
                    }
                }
            }
            C13582i9.f100655l = sb.toString();
        }

        @Override // com.json.InterfaceC13307b
        /* JADX INFO: renamed from: b */
        public void mo90652b() {
        }
    }

    /* JADX INFO: renamed from: com.ironsource.i9$b */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f100667a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f100668b;

        b(Context context, String str) {
            this.f100667a = context;
            this.f100668b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                String strMo93947p = C13582i9.this.f100656a.mo93947p(this.f100667a);
                if (!TextUtils.isEmpty(strMo93947p)) {
                    C13582i9.this.f100658c = strMo93947p;
                }
                String strMo93916a = C13582i9.this.f100656a.mo93916a(this.f100667a);
                if (!TextUtils.isEmpty(strMo93916a)) {
                    C13582i9.this.f100660e = strMo93916a;
                }
                SharedPreferences.Editor editorEdit = this.f100667a.getSharedPreferences("CRep", 0).edit();
                editorEdit.putString("String1", C13582i9.this.f100658c);
                editorEdit.putString("sId", this.f100668b);
                editorEdit.apply();
            } catch (Exception e3) {
                IronLog.INTERNAL.error(e3.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.i9$c */
    /* JADX INFO: loaded from: classes4.dex */
    class c extends RunnableC13618j9 {
        c(JSONObject jSONObject) {
            super(jSONObject);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.i9$d */
    /* JADX INFO: loaded from: classes9.dex */
    @SuppressLint({"StaticFieldLeak"})
    private static class d {

        /* JADX INFO: renamed from: a */
        static volatile C13582i9 f100671a = new C13582i9(null);

        private d() {
        }
    }

    private C13582i9() {
        this.f100665j = false;
        this.f100656a = C13439el.m94407N().mo94422f();
        this.f100661f = ContextProvider.getInstance();
        Thread.UncaughtExceptionHandler defaultUncaughtExceptionHandler = Thread.getDefaultUncaughtExceptionHandler();
        this.f100662g = defaultUncaughtExceptionHandler;
        this.f100664i = " ";
        this.f100663h = "https://o-crash.mediation.unity3d.com/reporter";
        Thread.setDefaultUncaughtExceptionHandler(new C13508g9(defaultUncaughtExceptionHandler));
    }

    /* synthetic */ C13582i9(a aVar) {
        this();
    }

    /* JADX INFO: renamed from: a */
    private String m95337a(Context context) {
        ConnectivityManager connectivityManager;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getSystemService("connectivity")) == null) {
            return "none";
        }
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                NetworkCapabilities networkCapabilities = connectivityManager.getNetworkCapabilities(connectivityManager.getActiveNetwork());
                if (networkCapabilities == null) {
                    return "none";
                }
                if (networkCapabilities.hasTransport(1)) {
                    return C13977r8.f102826b;
                }
                if (networkCapabilities.hasTransport(0)) {
                    return C13977r8.f102831g;
                }
            } else {
                NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                    if (activeNetworkInfo.getTypeName().equalsIgnoreCase("WIFI")) {
                        return C13977r8.f102826b;
                    }
                    if (activeNetworkInfo.getTypeName().equalsIgnoreCase("MOBILE")) {
                        return C13977r8.f102831g;
                    }
                }
            }
            return "none";
        } catch (Exception e3) {
            IronLog.INTERNAL.error(e3.toString());
            return "none";
        }
    }

    /* JADX INFO: renamed from: a */
    private void m95339a(Context context, HashSet<String> hashSet) {
        String strM95337a = m95337a(m95344a());
        if (strM95337a.equals("none")) {
            return;
        }
        SharedPreferences sharedPreferences = context.getSharedPreferences("CRep", 0);
        String string = sharedPreferences.getString("String1", this.f100658c);
        String string2 = sharedPreferences.getString("sId", this.f100659d);
        List<C14210wb> listM97845b = C14015s9.m97845b();
        IronLog.INTERNAL.verbose("reportList size " + listM97845b.size());
        for (C14210wb c14210wb : listM97845b) {
            JSONObject jSONObject = new JSONObject();
            String strM98762b = c14210wb.m98762b();
            String strM98765e = c14210wb.m98765e();
            String strM98764d = c14210wb.m98764d();
            String packageName = context.getPackageName();
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("crashDate", strM98762b);
                jSONObject2.put("stacktraceCrash", strM98765e);
                jSONObject2.put("crashType", strM98764d);
                jSONObject2.put("CrashReporterVersion", f100654k);
                jSONObject2.put(C14170v8.i.f104272q, "8.4.0");
                jSONObject2.put(C14170v8.i.f104281x, this.f100656a.mo93919b(context));
                jSONObject2.put(C14170v8.i.f104237W, C14165v3.m98619b(context, packageName));
                jSONObject2.put(C14170v8.i.f104266n, this.f100656a.mo93944o());
                jSONObject2.put("network", strM95337a);
                jSONObject2.put(C14170v8.i.f104270p, this.f100656a.mo93936k());
                jSONObject2.put(C14170v8.i.f104262l, this.f100656a.mo93925e());
                jSONObject2.put("deviceOS", this.f100656a.mo93939l());
                jSONObject2.put("advertisingId", string);
                jSONObject2.put(C14170v8.i.f104260k, this.f100656a.mo93928g());
                jSONObject2.put("systemProperties", System.getProperties());
                jSONObject2.put("bundleId", packageName);
                jSONObject2.put("sId", string2);
                if (!TextUtils.isEmpty(this.f100660e)) {
                    jSONObject2.put(C14170v8.i.f104227M, Boolean.parseBoolean(this.f100660e));
                }
                if (hashSet == null || hashSet.isEmpty()) {
                    jSONObject = jSONObject2;
                } else {
                    for (String str : hashSet) {
                        try {
                            if (jSONObject2.has(str)) {
                                jSONObject.put(str, jSONObject2.opt(str));
                            }
                        } catch (Exception e3) {
                            IronLog.INTERNAL.error(e3.toString());
                        }
                    }
                }
            } catch (Exception unused) {
            }
            if (jSONObject.length() == 0) {
                Log.d("ISCrashReport", " Is Empty");
            } else {
                new Thread(new c(jSONObject)).start();
            }
        }
        C14015s9.m97842a();
    }

    /* JADX INFO: renamed from: c */
    static List<C14210wb> m95342c() {
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static C13582i9 m95343d() {
        return d.f100671a;
    }

    /* JADX INFO: renamed from: a */
    Context m95344a() {
        return this.f100661f.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    public void m95345a(Throwable th) {
        IronLog.INTERNAL.verbose("isInitialized=" + this.f100665j);
        if (!this.f100665j || th == null) {
            return;
        }
        new C14210wb(new CrashReportWrapper(th).getStackTrace(), "" + System.currentTimeMillis(), "Caught_IS_Crash").m98761a();
    }

    /* JADX INFO: renamed from: a */
    public void m95346a(HashSet<String> hashSet, String str, String str2, boolean z2, String str3, int i3, boolean z3) {
        Context applicationContext = this.f100661f.getApplicationContext();
        if (applicationContext != null) {
            Log.d("automation_log", "init ISCrashReporter");
            if (!TextUtils.isEmpty(str2)) {
                this.f100664i = str2;
            }
            if (!TextUtils.isEmpty(str)) {
                this.f100663h = str;
            }
            this.f100659d = str3;
            if (z2) {
                new C12904a(i3).m90646a(z3).m90649b(true).m90643a(new a()).start();
            }
            m95339a(applicationContext, hashSet);
            new Thread(new b(applicationContext, str3)).start();
        }
        this.f100665j = true;
        IronLog.INTERNAL.verbose("initialized");
    }

    /* JADX INFO: renamed from: b */
    public String m95347b() {
        return f100654k;
    }

    /* JADX INFO: renamed from: e */
    String m95348e() {
        return this.f100664i;
    }
}
