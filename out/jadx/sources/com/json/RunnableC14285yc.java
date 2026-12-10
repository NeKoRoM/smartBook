package com.json;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventTypes;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.config.ConfigFile;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.unity3d.services.core.device.reader.JsonStorageKeyNames;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: renamed from: com.ironsource.yc */
/* JADX INFO: loaded from: classes8.dex */
public class RunnableC14285yc implements Runnable {

    /* JADX INFO: renamed from: M */
    public static final String f104684M = "sdkVersion";

    /* JADX INFO: renamed from: N */
    public static final String f104685N = "AdvIdOptOutReason";

    /* JADX INFO: renamed from: O */
    private static final int f104686O = 15;

    /* JADX INFO: renamed from: P */
    private static final int f104687P = 840;

    /* JADX INFO: renamed from: Q */
    private static final int f104688Q = -720;

    /* JADX INFO: renamed from: K */
    private Context f104699K;

    /* JADX INFO: renamed from: a */
    private final String f104701a = getClass().getSimpleName();

    /* JADX INFO: renamed from: b */
    private final String f104702b = "bundleId";

    /* JADX INFO: renamed from: c */
    private final String f104703c = "advertisingId";

    /* JADX INFO: renamed from: d */
    private final String f104704d = C14170v8.i.f104227M;

    /* JADX INFO: renamed from: e */
    private final String f104705e = "appKey";

    /* JADX INFO: renamed from: f */
    private final String f104706f = "deviceOS";

    /* JADX INFO: renamed from: g */
    private final String f104707g = "osVersion";

    /* JADX INFO: renamed from: h */
    private final String f104708h = C14170v8.i.f104277t;

    /* JADX INFO: renamed from: i */
    private final String f104709i = C14170v8.i.f104278u;

    /* JADX INFO: renamed from: j */
    private final String f104710j = "language";

    /* JADX INFO: renamed from: k */
    private final String f104711k = C14170v8.i.f104260k;

    /* JADX INFO: renamed from: l */
    private final String f104712l = C14170v8.i.f104262l;

    /* JADX INFO: renamed from: m */
    private final String f104713m = C14170v8.i.f104274r;

    /* JADX INFO: renamed from: n */
    private final String f104714n = "externalFreeMemory";

    /* JADX INFO: renamed from: o */
    private final String f104715o = "internalFreeMemory";

    /* JADX INFO: renamed from: p */
    private final String f104716p = "battery";

    /* JADX INFO: renamed from: q */
    private final String f104717q = "gmtMinutesOffset";

    /* JADX INFO: renamed from: r */
    private final String f104718r = C14170v8.i.f104237W;

    /* JADX INFO: renamed from: s */
    private final String f104719s = JsonStorageKeyNames.SESSION_ID_KEY;

    /* JADX INFO: renamed from: t */
    private final String f104720t = "pluginType";

    /* JADX INFO: renamed from: u */
    private final String f104721u = "pluginVersion";

    /* JADX INFO: renamed from: v */
    private final String f104722v = "plugin_fw_v";

    /* JADX INFO: renamed from: w */
    private final String f104723w = "jb";

    /* JADX INFO: renamed from: x */
    private final String f104724x = "advertisingIdType";

    /* JADX INFO: renamed from: y */
    private final String f104725y = C12918ad.f95402I0;

    /* JADX INFO: renamed from: z */
    private final String f104726z = "firstSession";

    /* JADX INFO: renamed from: A */
    private final String f104689A = "mcc";

    /* JADX INFO: renamed from: B */
    private final String f104690B = "mnc";

    /* JADX INFO: renamed from: C */
    private final String f104691C = "icc";

    /* JADX INFO: renamed from: D */
    private final String f104692D = "tz";

    /* JADX INFO: renamed from: E */
    private final String f104693E = "auid";

    /* JADX INFO: renamed from: F */
    private final String f104694F = "userLat";

    /* JADX INFO: renamed from: G */
    private final String f104695G = "publisherAPI";

    /* JADX INFO: renamed from: H */
    private final String f104696H = "missingDependencies";

    /* JADX INFO: renamed from: I */
    private final String f104697I = "missingManifest";

    /* JADX INFO: renamed from: J */
    private final String f104698J = "other";

    /* JADX INFO: renamed from: L */
    private final InterfaceC13358ce f104700L = C13439el.m94407N().mo94422f();

    private RunnableC14285yc() {
    }

    public RunnableC14285yc(Context context) {
        this.f104699K = context.getApplicationContext();
    }

    /* JADX INFO: renamed from: a */
    private String m99042a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "missingDependencies";
        }
        if (!C13619ja.f100803a.m95483b()) {
            return "publisherAPI";
        }
        if (this.f104700L.mo93955u(this.f104699K)) {
            return Boolean.parseBoolean(str) ? "userLat" : "other";
        }
        return "missingManifest";
    }

    /* JADX INFO: renamed from: a */
    private Map<String, Object> m99043a() {
        boolean z2;
        String str;
        HashMap map = new HashMap();
        map.put(JsonStorageKeyNames.SESSION_ID_KEY, IronSourceUtils.getSessionId());
        String strM99048e = m99048e();
        if (!TextUtils.isEmpty(strM99048e)) {
            map.put("bundleId", strM99048e);
            String strM98619b = C14165v3.m98619b(this.f104699K, strM99048e);
            if (!TextUtils.isEmpty(strM98619b)) {
                map.put(C14170v8.i.f104237W, strM98619b);
            }
        }
        map.put("appKey", m99046c());
        String strMo93947p = this.f104700L.mo93947p(this.f104699K);
        String strMo93916a = this.f104700L.mo93916a(this.f104699K);
        boolean z3 = false;
        if (TextUtils.isEmpty(strMo93947p)) {
            strMo93947p = this.f104700L.mo93912J(this.f104699K);
            z2 = true;
            str = !TextUtils.isEmpty(strMo93947p) ? IronSourceConstants.TYPE_UUID : "";
        } else {
            str = IronSourceConstants.TYPE_GAID;
            z2 = false;
        }
        if (!TextUtils.isEmpty(strMo93947p)) {
            map.put("advertisingId", strMo93947p);
            map.put("advertisingIdType", str);
        }
        if (!TextUtils.isEmpty(strMo93916a)) {
            z3 = Boolean.parseBoolean(strMo93916a);
            map.put(C14170v8.i.f104227M, Boolean.valueOf(z3));
        }
        if (z2 || z3) {
            map.put(f104685N, m99042a(strMo93916a));
        }
        map.put("deviceOS", m99051h());
        if (!TextUtils.isEmpty(m99045b())) {
            map.put("osVersion", m99045b());
        }
        String connectionType = IronSourceUtils.getConnectionType(this.f104699K);
        if (!TextUtils.isEmpty(connectionType)) {
            map.put(C14170v8.i.f104277t, connectionType);
        }
        String strM97839d = C14014s8.m97839d(this.f104699K);
        if (!TextUtils.isEmpty(strM97839d)) {
            map.put(C14170v8.i.f104278u, strM97839d);
        }
        map.put("sdkVersion", m99061r());
        String strM99055l = m99055l();
        if (!TextUtils.isEmpty(strM99055l)) {
            map.put("language", strM99055l);
        }
        String strM99050g = m99050g();
        if (!TextUtils.isEmpty(strM99050g)) {
            map.put(C14170v8.i.f104260k, strM99050g);
        }
        String strM99049f = m99049f();
        if (!TextUtils.isEmpty(strM99049f)) {
            map.put(C14170v8.i.f104262l, strM99049f);
        }
        String strM99057n = m99057n();
        if (!TextUtils.isEmpty(strM99057n)) {
            map.put(C14170v8.i.f104274r, strM99057n);
        }
        map.put("internalFreeMemory", Long.valueOf(m99054k()));
        map.put("externalFreeMemory", Long.valueOf(m99052i()));
        map.put("battery", Integer.valueOf(m99047d()));
        int iM99053j = m99053j();
        if (m99044a(iM99053j)) {
            map.put("gmtMinutesOffset", Integer.valueOf(iM99053j));
        }
        String strM99059p = m99059p();
        if (!TextUtils.isEmpty(strM99059p)) {
            map.put("pluginType", strM99059p);
        }
        String strM99060q = m99060q();
        if (!TextUtils.isEmpty(strM99060q)) {
            map.put("pluginVersion", strM99060q);
        }
        String strM99058o = m99058o();
        if (!TextUtils.isEmpty(strM99058o)) {
            map.put("plugin_fw_v", strM99058o);
        }
        String strValueOf = String.valueOf(this.f104700L.mo93927f());
        if (!TextUtils.isEmpty(strValueOf)) {
            map.put("jb", strValueOf);
        }
        String strM99056m = m99056m();
        if (!TextUtils.isEmpty(strM99056m)) {
            map.put(C12918ad.f95402I0, strM99056m);
        }
        String strValueOf2 = String.valueOf(IronSourceUtils.getFirstSession(this.f104699K));
        if (!TextUtils.isEmpty(strValueOf2)) {
            map.put("firstSession", strValueOf2);
        }
        String strMo93953s = this.f104700L.mo93953s(this.f104699K);
        if (!TextUtils.isEmpty(strMo93953s)) {
            map.put("auid", strMo93953s);
        }
        map.put("mcc", Integer.valueOf(C13977r8.m97692b(this.f104699K)));
        map.put("mnc", Integer.valueOf(C13977r8.m97693c(this.f104699K)));
        String strMo93943n = this.f104700L.mo93943n(this.f104699K);
        if (!TextUtils.isEmpty(strMo93943n)) {
            map.put("icc", strMo93943n);
        }
        String strMo93918b = this.f104700L.mo93918b();
        if (!TextUtils.isEmpty(strMo93918b)) {
            map.put("tz", strMo93918b);
        }
        IronLog.INTERNAL.verbose("collecting data for events: " + map);
        return map;
    }

    /* JADX INFO: renamed from: a */
    private boolean m99044a(int i3) {
        return i3 <= f104687P && i3 >= f104688Q && i3 % 15 == 0;
    }

    /* JADX INFO: renamed from: b */
    private String m99045b() {
        try {
            String str = Build.VERSION.RELEASE;
            return "" + Build.VERSION.SDK_INT + "(" + str + ")";
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: c */
    private String m99046c() {
        return C13784p.m96581m().m96656n();
    }

    /* JADX INFO: renamed from: d */
    private int m99047d() {
        try {
            Intent intentRegisterReceiver = this.f104699K.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : 0;
            int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : 0;
            if (intExtra == -1 || intExtra2 == -1) {
                return -1;
            }
            return (int) ((intExtra / intExtra2) * 100.0f);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f104701a + ":getBatteryLevel()", e3);
            return -1;
        }
    }

    /* JADX INFO: renamed from: e */
    private String m99048e() {
        try {
            return this.f104699K.getPackageName();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: f */
    private String m99049f() {
        try {
            return Build.MODEL;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: g */
    private String m99050g() {
        try {
            return Build.MANUFACTURER;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: h */
    private String m99051h() {
        return C14170v8.f103965d;
    }

    /* JADX INFO: renamed from: i */
    private long m99052i() {
        if (!m99062s()) {
            return -1L;
        }
        StatFs statFs = new StatFs(Environment.getExternalStorageDirectory().getPath());
        return (((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize())) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
    }

    /* JADX INFO: renamed from: j */
    private int m99053j() {
        try {
            TimeZone timeZone = TimeZone.getDefault();
            return Math.round(((timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis()) / 1000) / 60) / 15) * 15;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f104701a + ":getGmtMinutesOffset()", e3);
            return 0;
        }
    }

    /* JADX INFO: renamed from: k */
    private long m99054k() {
        try {
            StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
            return (((long) statFs.getAvailableBlocks()) * ((long) statFs.getBlockSize())) / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return -1L;
        }
    }

    /* JADX INFO: renamed from: l */
    private String m99055l() {
        try {
            return Locale.getDefault().getLanguage();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: m */
    private String m99056m() {
        return C13784p.m96581m().m96659q();
    }

    /* JADX INFO: renamed from: n */
    private String m99057n() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.f104699K.getSystemService("phone");
            if (telephonyManager == null) {
                return "";
            }
            String networkOperatorName = telephonyManager.getNetworkOperatorName();
            return !networkOperatorName.equals("") ? networkOperatorName : "";
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, this.f104701a + ":getMobileCarrier()", e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: o */
    private String m99058o() {
        try {
            return ConfigFile.getConfigFile().getPluginFrameworkVersion();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginFrameworkVersion()", e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: p */
    private String m99059p() {
        try {
            return ConfigFile.getConfigFile().getPluginType();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginType()", e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: q */
    private String m99060q() {
        try {
            return ConfigFile.getConfigFile().getPluginVersion();
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "getPluginVersion()", e3);
            return "";
        }
    }

    /* JADX INFO: renamed from: r */
    private String m99061r() {
        return IronSourceUtils.getSDKVersion();
    }

    /* JADX INFO: renamed from: s */
    private boolean m99062s() {
        try {
            return Environment.getExternalStorageState().equals("mounted");
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return false;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            C14248xc.m98933a().m98936a(m99043a());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronSourceLoggerManager.getLogger().logException(IronSourceLogger.IronSourceTag.NATIVE, "Thread name = " + getClass().getSimpleName(), e3);
        }
    }
}
