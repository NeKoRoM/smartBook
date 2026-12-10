package com.json;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.res.Resources;
import android.media.AudioManager;
import android.os.Build;
import android.os.Environment;
import android.os.PowerManager;
import android.os.StatFs;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import android.webkit.WebSettings;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.appset.AppSet;
import com.google.android.gms.tasks.OnSuccessListener;
import com.json.environment.ContextProvider;
import com.json.environment.IronSourceSharedPreferencesUtilities;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import java.io.File;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import java.util.UUID;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ma */
/* JADX INFO: loaded from: classes10.dex */
public class C13737ma implements InterfaceC13358ce, InterfaceC13358ce.a {

    /* JADX INFO: renamed from: A */
    private static final String f101319A = "IABTCF_TCString";

    /* JADX INFO: renamed from: B */
    private static final String f101320B = "IABTCF_AddtlConsent";

    /* JADX INFO: renamed from: i */
    private static final String f101321i = "android";

    /* JADX INFO: renamed from: j */
    private static final String f101322j = "com.google.android.gms.permission.AD_ID";

    /* JADX INFO: renamed from: k */
    private static final String f101323k = "com.google.android.gms.ads.identifier.AdvertisingIdClient";

    /* JADX INFO: renamed from: l */
    private static final String f101324l = "com.google.android.gms.appset.AppSet";

    /* JADX INFO: renamed from: m */
    private static final String f101325m = "com.google.android.gms.tasks.OnSuccessListener";

    /* JADX INFO: renamed from: n */
    private static final String f101326n = "getAdvertisingIdInfo";

    /* JADX INFO: renamed from: o */
    private static final String f101327o = "getClient";

    /* JADX INFO: renamed from: p */
    private static final String f101328p = "getAppSetIdInfo";

    /* JADX INFO: renamed from: q */
    private static final String f101329q = "addOnSuccessListener";

    /* JADX INFO: renamed from: r */
    private static final String f101330r = "getId";

    /* JADX INFO: renamed from: s */
    private static final String f101331s = "isLimitAdTrackingEnabled";

    /* JADX INFO: renamed from: t */
    private static final String f101332t = "Mediation_Shared_Preferences";

    /* JADX INFO: renamed from: u */
    private static final String f101333u = "supersonic_shared_preferen";

    /* JADX INFO: renamed from: v */
    private static final String f101334v = "cachedUUID";

    /* JADX INFO: renamed from: w */
    private static final String f101335w = "auid";

    /* JADX INFO: renamed from: x */
    private static final String f101336x = "browser_user_agent";

    /* JADX INFO: renamed from: y */
    private static final String f101337y = "browser_user_agent_time";

    /* JADX INFO: renamed from: z */
    private static final String f101338z = "IABTCF_gdprApplies";

    /* JADX INFO: renamed from: b */
    private String f101339b = null;

    /* JADX INFO: renamed from: c */
    private String f101340c = null;

    /* JADX INFO: renamed from: d */
    private String f101341d = "";

    /* JADX INFO: renamed from: e */
    private boolean f101342e = false;

    /* JADX INFO: renamed from: f */
    private String f101343f = "";

    /* JADX INFO: renamed from: g */
    private volatile String f101344g;

    /* JADX INFO: renamed from: h */
    private volatile String f101345h;

    /* JADX INFO: renamed from: com.ironsource.ma$a */
    class a implements InvocationHandler {
        a() {
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            Object obj2;
            if (objArr != null) {
                try {
                    if (objArr.length > 0 && (obj2 = objArr[0]) != null) {
                        String string = obj2.getClass().getMethod(C13737ma.f101330r, null).invoke(objArr[0], null).toString();
                        if (!TextUtils.isEmpty(string)) {
                            C13737ma.this.f101343f = string;
                        }
                    }
                } catch (Exception e3) {
                    C13582i9.m95343d().m95345a(e3);
                }
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: L */
    private String m96154L(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Object objM96156N = m96156N(context);
        return objM96156N.getClass().getMethod(f101330r, null).invoke(objM96156N, null).toString();
    }

    /* JADX INFO: renamed from: M */
    private void m96155M(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Object objInvoke = AppSet.class.getMethod(f101327o, Context.class).invoke(AppSet.class, context);
        Object objInvoke2 = objInvoke.getClass().getMethod(f101328p, null).invoke(objInvoke, null);
        objInvoke2.getClass().getMethod(f101329q, OnSuccessListener.class).invoke(objInvoke2, Proxy.newProxyInstance(Thread.currentThread().getContextClassLoader(), new Class[]{OnSuccessListener.class}, new a()));
    }

    /* JADX INFO: renamed from: N */
    private Object m96156N(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        return AdvertisingIdClient.class.getMethod(f101326n, Context.class).invoke(AdvertisingIdClient.class, context);
    }

    /* JADX INFO: renamed from: O */
    private String m96157O(Context context) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, InvocationTargetException {
        Object objM96156N = m96156N(context);
        return String.valueOf(((Boolean) objM96156N.getClass().getMethod("isLimitAdTrackingEnabled", null).invoke(objM96156N, null)).booleanValue());
    }

    @NotNull
    /* JADX INFO: renamed from: P */
    private String m96158P(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f101332t, f101336x, "");
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return "";
        }
    }

    /* JADX INFO: renamed from: Q */
    private long m96159Q(Context context) {
        try {
            return Long.parseLong(IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f101332t, f101337y, String.valueOf(-1L)));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return -1L;
        }
    }

    /* JADX INFO: renamed from: a */
    private long m96160a(File file) {
        StatFs statFs = new StatFs(file.getPath());
        return (statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong()) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    /* JADX INFO: renamed from: a */
    private void m96162a(Context context, String str) {
        try {
            IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f101332t, f101336x, str);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m96163b(Context context, long j3) {
        try {
            IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f101332t, f101337y, String.valueOf(j3));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    private boolean m96164b(String str) {
        try {
            String[] strArr = {"/sbin/", "/system/bin/", "/system/xbin/", "/data/local/xbin/", "/data/local/bin/", "/system/sd/xbin/", "/system/bin/failsafe/", "/data/local/"};
            for (int i3 = 0; i3 < 8; i3++) {
                if (new File(strArr[i3] + str).exists()) {
                    return true;
                }
            }
            return false;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return false;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: A */
    public String mo93903A(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromDefaultSharedPrefs(context, "IABTCF_TCString", null);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return null;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: B */
    public boolean mo93904B(Context context) {
        return Settings.System.getInt(context.getContentResolver(), "accelerometer_rotation", 0) != 1;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: C */
    public String mo93905C(Context context) {
        return Locale.getDefault().toString();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: D */
    public String mo93906D(Context context) {
        if (C13619ja.f100803a.m95485c()) {
            try {
                m96155M(context);
                if (!TextUtils.isEmpty(this.f101343f)) {
                    return this.f101343f;
                }
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
            }
        }
        return "";
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: E */
    public int mo93907E(Context context) {
        return context.getResources().getConfiguration().orientation;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: F */
    public String mo93908F(Context context) throws Exception {
        return context.getResources().getConfiguration().locale.getCountry();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: G */
    public boolean mo93909G(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("status", -1) : -1;
        return intExtra == 2 || intExtra == 5;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: H */
    public String mo93910H(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getStringFromDefaultSharedPrefs(context, f101320B, null);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return null;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: I */
    public int mo93911I(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: J */
    public synchronized String mo93912J(Context context) {
        if (!TextUtils.isEmpty(this.f101339b)) {
            return this.f101339b;
        }
        if (IronSourceSharedPreferencesUtilities.getBooleanFromSharedPrefs(context, f101332t, InterfaceC13358ce.f99545a, true)) {
            String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, f101332t, f101334v, "");
            if (TextUtils.isEmpty(stringFromSharedPrefs)) {
                String string = UUID.randomUUID().toString();
                this.f101339b = string;
                IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, f101332t, f101334v, string);
            } else {
                this.f101339b = stringFromSharedPrefs;
            }
        }
        return this.f101339b;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: K */
    public int mo93913K(Context context) {
        if (context instanceof Activity) {
            return ((Activity) context).getRequestedOrientation();
        }
        return -1;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: a */
    public int mo93914a() {
        return mo93934j();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: a */
    public long mo93915a(String str) {
        return m96160a(new File(str));
    }

    @Override // com.json.InterfaceC13358ce
    @Nullable
    /* JADX INFO: renamed from: a */
    public String mo93916a(Context context) {
        String strM96157O;
        try {
            if (!C13619ja.f100803a.m95481a()) {
                strM96157O = m96157O(context);
            } else {
                if (this.f101344g == null) {
                    String strM96157O2 = m96157O(context);
                    if (TextUtils.isEmpty(strM96157O2)) {
                        return strM96157O2;
                    }
                    this.f101344g = strM96157O2;
                    return strM96157O2;
                }
                strM96157O = this.f101344g;
            }
            return strM96157O;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return null;
        }
    }

    @Override // com.json.InterfaceC13358ce.a
    /* JADX INFO: renamed from: a */
    public void mo93961a(Context context, long j3) {
        if (context != null) {
            if (!new C14228wt(new InterfaceC13655k9.a()).m98805a(m96159Q(context), j3)) {
                String strM96158P = m96158P(context);
                this.f101341d = strM96158P;
                this.f101342e = !strM96158P.isEmpty();
            }
            if (this.f101341d.isEmpty()) {
                try {
                    String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
                    this.f101341d = defaultUserAgent;
                    m96162a(context, defaultUserAgent);
                    if (j3 > 0) {
                        m96163b(context, System.currentTimeMillis());
                    }
                } catch (Exception e3) {
                    C13582i9.m95343d().m95345a(e3);
                    IronLog.INTERNAL.error(e3.toString());
                }
            }
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: a */
    public boolean mo93917a(Activity activity) {
        int systemUiVisibility = activity.getWindow().getDecorView().getSystemUiVisibility();
        return (systemUiVisibility | 4096) == systemUiVisibility || (systemUiVisibility | C13781a.f101803n) == systemUiVisibility;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: b */
    public String mo93918b() {
        String id = TimeZone.getDefault().getID();
        return id != null ? id : "";
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: b */
    public String mo93919b(Context context) {
        return context.getResources().getConfiguration().locale.getLanguage();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: c */
    public boolean mo93920c() {
        try {
            return "mounted".equals(Environment.getExternalStorageState()) && Environment.isExternalStorageRemovable();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return false;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: c */
    public boolean mo93921c(Context context) {
        try {
            return Settings.System.getInt(context.getContentResolver(), "airplane_mode_on", 0) != 0;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return false;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: d */
    public int mo93922d() {
        return Resources.getSystem().getDisplayMetrics().widthPixels;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: d */
    public boolean mo93923d(Context context) {
        try {
            return Settings.Global.getInt(context.getContentResolver(), "stay_on_while_plugged_in", 0) != 0;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return false;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: e */
    public File mo93924e(Context context) {
        return context.getExternalCacheDir();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: e */
    public String mo93925e() {
        return Build.MODEL;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: f */
    public String mo93926f(Context context) {
        if (context == null) {
            return "";
        }
        int iMo93913K = mo93913K(context);
        if (iMo93913K != 0) {
            if (iMo93913K != 1) {
                if (iMo93913K != 11) {
                    if (iMo93913K != 12) {
                        switch (iMo93913K) {
                            case 6:
                            case 8:
                                break;
                            case 7:
                            case 9:
                                break;
                            default:
                                return "none";
                        }
                    }
                }
            }
            return C14170v8.h.f104131D;
        }
        return C14170v8.h.f104129C;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: f */
    public boolean mo93927f() {
        return m96164b("su");
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: g */
    public String mo93928g() {
        return Build.MANUFACTURER;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: g */
    public boolean mo93929g(Context context) {
        return context.getResources().getConfiguration().getLayoutDirection() == 1;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: h */
    public float mo93930h() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: h */
    public long mo93931h(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        if (activityManager == null) {
            return -1L;
        }
        activityManager.getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: i */
    public long mo93932i() {
        return Calendar.getInstance(TimeZone.getDefault()).getTime().getTime();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: i */
    public String mo93933i(Context context) {
        return mo93951r(context) ? "Tablet" : "Phone";
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: j */
    public int mo93934j() {
        return Resources.getSystem().getDisplayMetrics().heightPixels;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: j */
    public String mo93935j(Context context) {
        TelephonyManager telephonyManager;
        return (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : telephonyManager.getNetworkOperatorName();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: k */
    public int mo93936k() {
        return Build.VERSION.SDK_INT;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: k */
    public File mo93937k(Context context) {
        return context.getCacheDir();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: l */
    public int mo93938l(Context context) {
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return intentRegisterReceiver.getIntExtra("plugged", -1);
        }
        return -1;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: l */
    public String mo93939l() {
        return "android";
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: m */
    public float mo93940m(Context context) {
        AudioManager audioManager = (AudioManager) context.getSystemService("audio");
        try {
            return audioManager.getStreamVolume(3) / audioManager.getStreamMaxVolume(3);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return -1.0f;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: m */
    public long mo93941m() {
        if (mo93920c()) {
            return m96160a(Environment.getExternalStorageDirectory());
        }
        return 0L;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: n */
    public long mo93942n() {
        return m96160a(Environment.getDataDirectory());
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: n */
    public String mo93943n(Context context) {
        TelephonyManager telephonyManager;
        return (context == null || (telephonyManager = (TelephonyManager) context.getSystemService("phone")) == null) ? "" : telephonyManager.getNetworkCountryIso();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: o */
    public String mo93944o() {
        return Build.VERSION.RELEASE;
    }

    @Override // com.json.InterfaceC13358ce
    @SuppressLint({"QueryPermissionsNeeded"})
    /* JADX INFO: renamed from: o */
    public List<ApplicationInfo> mo93945o(Context context) {
        return context.getPackageManager().getInstalledApplications(0);
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: p */
    public int mo93946p() {
        return -(TimeZone.getDefault().getOffset(mo93932i()) / MBridgeCommon.DEFAULT_LOAD_TIMEOUT);
    }

    @Override // com.json.InterfaceC13358ce
    @Nullable
    /* JADX INFO: renamed from: p */
    public String mo93947p(Context context) {
        String strM96154L;
        C13619ja c13619ja = C13619ja.f100803a;
        if (!c13619ja.m95483b()) {
            return null;
        }
        try {
            if (!c13619ja.m95481a()) {
                strM96154L = m96154L(context);
            } else {
                if (this.f101345h == null) {
                    String strM96154L2 = m96154L(context);
                    if (TextUtils.isEmpty(strM96154L2)) {
                        return strM96154L2;
                    }
                    this.f101345h = strM96154L2;
                    return strM96154L2;
                }
                strM96154L = this.f101345h;
            }
            return strM96154L;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return null;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: q */
    public boolean mo93948q() {
        return this.f101342e;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: q */
    public boolean mo93949q(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isPowerSaveMode();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return false;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: r */
    public int mo93950r() {
        return mo93922d();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: r */
    public boolean mo93951r(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return false;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return ((float) displayMetrics.widthPixels) / displayMetrics.density >= 600.0f;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: s */
    public String mo93952s() {
        try {
            return this.f101341d.isEmpty() ? m96158P(ContextProvider.getInstance().getApplicationContext()) : this.f101341d;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: s */
    public synchronized String mo93953s(Context context) {
        if (!TextUtils.isEmpty(this.f101340c)) {
            return this.f101340c;
        }
        if (context == null) {
            return "";
        }
        String stringFromSharedPrefs = IronSourceSharedPreferencesUtilities.getStringFromSharedPrefs(context, "supersonic_shared_preferen", "auid", "");
        this.f101340c = stringFromSharedPrefs;
        if (TextUtils.isEmpty(stringFromSharedPrefs)) {
            String string = UUID.randomUUID().toString();
            this.f101340c = string;
            IronSourceSharedPreferencesUtilities.saveStringToSharedPrefs(context, "supersonic_shared_preferen", "auid", string);
        }
        return this.f101340c;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: t */
    public File mo93954t(Context context) {
        return context.getExternalFilesDir(null);
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: u */
    public boolean mo93955u(Context context) {
        try {
            for (String str : context.getPackageManager().getPackageInfo(context.getPackageName(), 4096).requestedPermissions) {
                if (str.equalsIgnoreCase(f101322j)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return false;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: v */
    public File mo93956v(Context context) {
        return context.getFilesDir();
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: w */
    public int mo93957w(Context context) {
        try {
            Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : 0;
            int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : 0;
            if (intExtra == -1 || intExtra2 == -1) {
                return -1;
            }
            return (int) ((intExtra / intExtra2) * 100.0f);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return -1;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: x */
    public int mo93958x(Context context) {
        int iMo93911I = mo93911I(context);
        int iMo93907E = mo93907E(context);
        return (((iMo93911I == 0 || iMo93911I == 2) && iMo93907E == 2) || ((iMo93911I == 1 || iMo93911I == 3) && iMo93907E == 1)) ? 2 : 1;
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: y */
    public int mo93959y(Context context) {
        try {
            return IronSourceSharedPreferencesUtilities.getIntFromDefaultSharedPrefs(context, f101338z, -1);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return -1;
        }
    }

    @Override // com.json.InterfaceC13358ce
    /* JADX INFO: renamed from: z */
    public int mo93960z(Context context) {
        if (context != null) {
            return Settings.System.getInt(context.getContentResolver(), "screen_brightness", -1);
        }
        return -1;
    }
}
