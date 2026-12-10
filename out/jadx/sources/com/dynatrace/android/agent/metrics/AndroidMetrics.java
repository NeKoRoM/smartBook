package com.dynatrace.android.agent.metrics;

import android.app.ActivityManager;
import android.content.Context;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.Display;
import com.dynatrace.android.agent.AdkSettings;
import com.dynatrace.android.agent.Global;
import com.dynatrace.android.agent.RootDetector;
import com.dynatrace.android.agent.TimeLineProvider;
import com.dynatrace.android.agent.util.SdkVersionProviderImpl;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetrics;
import com.dynatrace.android.lifecycle.activitytracking.metrics.ScreenMetricsUtility;
import com.json.C14170v8;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Locale;
import okio.Segment;

/* JADX INFO: loaded from: classes6.dex */
public class AndroidMetrics {

    /* JADX INFO: renamed from: u */
    private static final String f68883u = Global.f68522a + "AndroidMetrics";

    /* JADX INFO: renamed from: v */
    private static volatile AndroidMetrics f68884v = null;

    /* JADX INFO: renamed from: a */
    private final Context f68885a;

    /* JADX INFO: renamed from: b */
    private final BatteryTracker f68886b;

    /* JADX INFO: renamed from: c */
    private final AppVersionTracker f68887c;

    /* JADX INFO: renamed from: d */
    public Long f68888d;

    /* JADX INFO: renamed from: e */
    public String f68889e;

    /* JADX INFO: renamed from: f */
    public String f68890f;

    /* JADX INFO: renamed from: g */
    public boolean f68891g;

    /* JADX INFO: renamed from: h */
    public String f68892h;

    /* JADX INFO: renamed from: l */
    public String f68896l;

    /* JADX INFO: renamed from: m */
    public String f68897m;

    /* JADX INFO: renamed from: n */
    public String f68898n;

    /* JADX INFO: renamed from: p */
    public Long f68900p;

    /* JADX INFO: renamed from: q */
    public String f68901q;

    /* JADX INFO: renamed from: s */
    private String f68903s;

    /* JADX INFO: renamed from: t */
    private AppVersion f68904t;

    /* JADX INFO: renamed from: i */
    public volatile ConnectionType f68893i = ConnectionType.OFFLINE;

    /* JADX INFO: renamed from: j */
    public String f68894j = null;

    /* JADX INFO: renamed from: k */
    public int f68895k = 0;

    /* JADX INFO: renamed from: o */
    public int f68899o = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: r */
    ScreenMetrics f68902r = null;

    /* JADX INFO: renamed from: com.dynatrace.android.agent.metrics.AndroidMetrics$1 */
    /* JADX INFO: loaded from: classes3.dex */
    static /* synthetic */ class C70321 {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f68905a;

        static {
            int[] iArr = new int[ConnectionType.values().length];
            f68905a = iArr;
            try {
                iArr[ConnectionType.WIFI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f68905a[ConnectionType.MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f68905a[ConnectionType.LAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public AndroidMetrics(Context context) {
        this.f68885a = context;
        if (context == null) {
            this.f68887c = null;
            this.f68886b = null;
        } else {
            this.f68887c = new AppVersionTracker(context, new SdkVersionProviderImpl());
            this.f68886b = BatteryTracker.m61485b(context);
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m61459a(Locale locale) {
        String language = locale.getLanguage();
        if (locale.getCountry().length() <= 0) {
            return language;
        }
        return language + "_" + locale.getCountry();
    }

    /* JADX INFO: renamed from: b */
    private ActivityManager m61460b() {
        try {
            return (ActivityManager) this.f68885a.getSystemService("activity");
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61514w(f68883u, e3.toString());
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static AndroidMetrics m61461g() {
        if (f68884v == null) {
            synchronized (AndroidMetrics.class) {
                try {
                    if (f68884v == null) {
                        f68884v = new AndroidMetrics(AdkSettings.m60857e().m60860d());
                        f68884v.m61464k();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f68884v;
    }

    /* JADX INFO: renamed from: h */
    private String m61462h(NetworkInfo networkInfo) {
        switch (networkInfo.getSubtype()) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
            case 16:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
            case 17:
                return "3G";
            case 13:
            case 18:
            case 19:
                return "4G";
            case 20:
                return "5G";
            default:
                return networkInfo.getSubtypeName();
        }
    }

    /* JADX INFO: renamed from: i */
    private NetworkInfo m61463i() {
        Context context = this.f68885a;
        if (context == null) {
            return null;
        }
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
        } catch (Exception e3) {
            if (!Global.f68523b) {
                return null;
            }
            Utility.m61514w(f68883u, e3.toString());
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    private void m61464k() throws Throwable {
        this.f68889e = Build.MANUFACTURER;
        this.f68891g = RootDetector.m61053d();
        this.f68896l = Build.VERSION.RELEASE;
        this.f68897m = "Android " + this.f68896l;
        this.f68898n = Utility.m61493b();
        this.f68901q = Build.MODEL;
        this.f68890f = m61459a(Locale.getDefault());
        m61480v();
        m61477o();
        m61478r();
        this.f68902r = m61472f();
    }

    /* JADX INFO: renamed from: p */
    private void m61465p() {
        BatteryTracker batteryTracker = this.f68886b;
        if (batteryTracker != null) {
            this.f68899o = batteryTracker.m61486a();
        }
    }

    /* JADX INFO: renamed from: q */
    private void m61466q() {
        Context context = this.f68885a;
        if (context == null) {
            return;
        }
        this.f68892h = null;
        try {
            String networkOperatorName = ((TelephonyManager) context.getSystemService("phone")).getNetworkOperatorName();
            if (networkOperatorName != null) {
                this.f68892h = Utility.m61506o(networkOperatorName, IronSourceConstants.INTERSTITIAL_DAILY_CAPPED);
            }
        } catch (Exception e3) {
            if (Global.f68523b) {
                Utility.m61514w(f68883u, e3.toString());
            }
        }
    }

    /* JADX INFO: renamed from: s */
    private void m61467s() {
        NetworkInfo networkInfoM61463i = m61463i();
        this.f68893i = m61470d(networkInfoM61463i);
        int i3 = C70321.f68905a[this.f68893i.ordinal()];
        if (i3 == 1) {
            this.f68894j = "802.11x";
            return;
        }
        if (i3 == 2) {
            this.f68894j = m61462h(networkInfoM61463i);
        } else if (i3 != 3) {
            this.f68894j = null;
        } else {
            this.f68894j = "Ethernet";
        }
    }

    /* JADX INFO: renamed from: t */
    private void m61468t() {
        ActivityManager activityManagerM61460b = m61460b();
        if (activityManagerM61460b == null) {
            this.f68900p = null;
            return;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManagerM61460b.getMemoryInfo(memoryInfo);
        this.f68900p = Long.valueOf(memoryInfo.availMem / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
    }

    /* JADX INFO: renamed from: c */
    public AppVersion m61469c() {
        return this.f68904t;
    }

    /* JADX INFO: renamed from: d */
    public ConnectionType m61470d(NetworkInfo networkInfo) {
        if (networkInfo == null || !networkInfo.isAvailable() || !networkInfo.isConnected()) {
            return ConnectionType.OFFLINE;
        }
        switch (networkInfo.getType()) {
            case 0:
            case 2:
            case 3:
            case 4:
            case 5:
            case 10:
            case 11:
            case 12:
            case 14:
            case 15:
                return ConnectionType.MOBILE;
            case 1:
            case 13:
                return ConnectionType.WIFI;
            case 6:
            case 7:
            case 8:
            default:
                return ConnectionType.OTHER;
            case 9:
                return ConnectionType.LAN;
        }
    }

    /* JADX INFO: renamed from: e */
    public String m61471e() {
        return this.f68903s;
    }

    /* JADX INFO: renamed from: f */
    ScreenMetrics m61472f() {
        Context context = this.f68885a;
        if (context == null) {
            return null;
        }
        Display display = ((DisplayManager) context.getSystemService(C14170v8.h.f104168d)).getDisplay(0);
        if (display == null) {
            if (Global.f68523b) {
                Utility.m61509r(f68883u, "Could not find a default Display");
            }
            return null;
        }
        ScreenMetrics.Builder builder = new ScreenMetrics.Builder();
        DisplayMetrics displayMetricsM61592b = ScreenMetricsUtility.m61592b(display);
        builder.m61588g(displayMetricsM61592b.density);
        builder.m61587f(displayMetricsM61592b.densityDpi);
        Point pointM61591a = ScreenMetricsUtility.m61591a(display);
        builder.m61590i(pointM61591a.x);
        builder.m61589h(pointM61591a.y);
        return builder.m61586e();
    }

    /* JADX INFO: renamed from: j */
    public ScreenMetrics m61473j() {
        return this.f68902r;
    }

    /* JADX INFO: renamed from: l */
    public boolean m61474l() {
        NetworkInfo networkInfoM61463i = m61463i();
        boolean z2 = networkInfoM61463i != null && (networkInfoM61463i.isAvailable() || networkInfoM61463i.isConnected());
        if (!z2 && Global.f68523b) {
            Utility.m61513v(f68883u, "Network connection is not available");
        }
        return z2;
    }

    /* JADX INFO: renamed from: m */
    boolean m61475m(ScreenMetrics screenMetrics) {
        return screenMetrics != null && screenMetrics.m61580c() > 0 && screenMetrics.m61581d() > 0 && screenMetrics.m61578a() > 0 && screenMetrics.m61579b() != Float.POSITIVE_INFINITY && screenMetrics.m61579b() > 0.0f;
    }

    /* JADX INFO: renamed from: n */
    public void m61476n(String str) {
        this.f68903s = str;
    }

    /* JADX INFO: renamed from: o */
    public void m61477o() {
        Long lValueOf = Global.f68523b ? Long.valueOf(TimeLineProvider.m61057a()) : 0L;
        m61466q();
        if (Global.f68523b) {
            Utility.m61509r(f68883u, String.format("Basic metrics updated in %s ms", Long.valueOf(TimeLineProvider.m61057a() - lValueOf.longValue())));
        }
    }

    /* JADX INFO: renamed from: r */
    public void m61478r() {
        Long lValueOf = Global.f68523b ? Long.valueOf(TimeLineProvider.m61057a()) : 0L;
        m61467s();
        Context context = this.f68885a;
        if (context != null) {
            this.f68895k = context.getResources().getConfiguration().orientation;
        }
        m61465p();
        m61468t();
        AppVersionTracker appVersionTracker = this.f68887c;
        if (appVersionTracker != null) {
            this.f68904t = appVersionTracker.m61484a();
        }
        if (Global.f68523b) {
            Utility.m61509r(f68883u, String.format("Common metrics updated in %s ms", Long.valueOf(TimeLineProvider.m61057a() - lValueOf.longValue())));
        }
    }

    /* JADX INFO: renamed from: u */
    public void m61479u(ScreenMetrics screenMetrics) {
        if (m61475m(screenMetrics)) {
            this.f68902r = screenMetrics;
            return;
        }
        if (Global.f68523b) {
            Utility.m61514w(f68883u, "Rejecting invalid screen metrics: " + screenMetrics);
        }
        this.f68902r = null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0059 A[PHI: r2 r5
      0x0059: PHI (r2v8 long) = (r2v7 long), (r2v12 long) binds: [B:50:0x0097, B:21:0x0057] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r5v9 'e' java.io.IOException) = (r5v8 'e' java.io.IOException), (r5v18 'e' java.io.IOException) binds: [B:50:0x0097, B:21:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:72:0x00b6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x00a6 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX INFO: renamed from: v */
    public void m61480v() throws Throwable {
        BufferedReader bufferedReader;
        IOException e3;
        FileReader fileReader;
        long jLongValue = 0;
        Long lValueOf = Global.f68523b ? Long.valueOf(TimeLineProvider.m61057a()) : 0L;
        if (this.f68888d == null) {
            FileReader fileReader2 = null;
            try {
                fileReader = new FileReader(AndroidDynamicDeviceInfoDataSource.DIRECTORY_MEM_INFO);
                try {
                    bufferedReader = new BufferedReader(fileReader, Segment.SIZE);
                    try {
                        try {
                            jLongValue = Long.valueOf(bufferedReader.readLine().split("\\s+")[1]).longValue();
                            bufferedReader.close();
                            fileReader.close();
                            try {
                                fileReader.close();
                            } catch (IOException e4) {
                                if (Global.f68523b) {
                                    Utility.m61510s(f68883u, "Could not close input stream", e4);
                                }
                            }
                            try {
                                bufferedReader.close();
                            } catch (IOException e5) {
                                e = e5;
                                if (Global.f68523b) {
                                    Utility.m61510s(f68883u, "Could not close input stream", e);
                                }
                            }
                        } catch (IOException e6) {
                            e3 = e6;
                            if (Global.f68523b) {
                                Utility.m61510s(f68883u, "Unable to measure total memory", e3);
                            }
                            if (fileReader != null) {
                                try {
                                    fileReader.close();
                                } catch (IOException e7) {
                                    if (Global.f68523b) {
                                        Utility.m61510s(f68883u, "Could not close input stream", e7);
                                    }
                                }
                            }
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException e8) {
                                    e = e8;
                                    if (Global.f68523b) {
                                        Utility.m61510s(f68883u, "Could not close input stream", e);
                                    }
                                }
                            }
                        }
                    } catch (Throwable th) {
                        th = th;
                        fileReader2 = fileReader;
                        if (fileReader2 != null) {
                            try {
                                fileReader2.close();
                            } catch (IOException e9) {
                                if (Global.f68523b) {
                                    Utility.m61510s(f68883u, "Could not close input stream", e9);
                                }
                            }
                        }
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e10) {
                                if (Global.f68523b) {
                                    Utility.m61510s(f68883u, "Could not close input stream", e10);
                                }
                            }
                        }
                        throw th;
                    }
                } catch (IOException e11) {
                    bufferedReader = null;
                    e3 = e11;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                    fileReader2 = fileReader;
                    if (fileReader2 != null) {
                        fileReader2.close();
                    }
                    if (bufferedReader != null) {
                        bufferedReader.close();
                    }
                    throw th;
                }
            } catch (IOException e12) {
                bufferedReader = null;
                e3 = e12;
                fileReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
                if (fileReader2 != null) {
                    fileReader2.close();
                }
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                throw th;
            }
            this.f68888d = Long.valueOf(jLongValue / 1024);
        }
        if (Global.f68523b) {
            Utility.m61509r(f68883u, String.format("Verbose metrics updated in %s ms", Long.valueOf(TimeLineProvider.m61057a() - lValueOf.longValue())));
        }
    }
}
