package com.applovin.impl.sdk;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.hardware.SensorManager;
import android.media.AudioDeviceInfo;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.PowerManager;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.media.session.PlaybackStateCompat;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import com.applovin.impl.AbstractC4123a4;
import com.applovin.impl.AbstractC4313e4;
import com.applovin.impl.AbstractC4358fc;
import com.applovin.impl.AbstractC4567l0;
import com.applovin.impl.AbstractC5105sr;
import com.applovin.impl.AbstractC5140tp;
import com.applovin.impl.AbstractC5207vi;
import com.applovin.impl.AbstractC5243wh;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.AbstractC5340z3;
import com.applovin.impl.AbstractRunnableC5321yl;
import com.applovin.impl.C4207ba;
import com.applovin.impl.C4243ca;
import com.applovin.impl.C4276d4;
import com.applovin.impl.C4331em;
import com.applovin.impl.C4516jn;
import com.applovin.impl.C5097sj;
import com.applovin.impl.C5137tm;
import com.applovin.impl.C5171uj;
import com.applovin.impl.C5188v;
import com.applovin.impl.C5251wp;
import com.applovin.impl.sdk.array.ArrayService;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinBidTokenCollectionListener;
import com.applovin.sdk.AppLovinEventTypes;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.json.C12918ad;
import com.json.C14170v8;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.File;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.sdk.k */
/* JADX INFO: loaded from: classes8.dex */
public class C5021k {

    /* JADX INFO: renamed from: i */
    private static String f58374i;

    /* JADX INFO: renamed from: j */
    private static final AtomicReference f58375j = new AtomicReference();

    /* JADX INFO: renamed from: k */
    private static final AtomicReference f58376k = new AtomicReference();

    /* JADX INFO: renamed from: a */
    private final C5018j f58377a;

    /* JADX INFO: renamed from: b */
    private final C5030n f58378b;

    /* JADX INFO: renamed from: c */
    private final Context f58379c;

    /* JADX INFO: renamed from: d */
    private final Map f58380d;

    /* JADX INFO: renamed from: f */
    private final Map f58382f;

    /* JADX INFO: renamed from: g */
    private boolean f58383g;

    /* JADX INFO: renamed from: e */
    private final Object f58381e = new Object();

    /* JADX INFO: renamed from: h */
    private final AtomicReference f58384h = new AtomicReference();

    /* JADX INFO: renamed from: com.applovin.impl.sdk.k$a */
    /* JADX INFO: loaded from: classes9.dex */
    class a implements C4331em.a {
        a() {
        }

        @Override // com.applovin.impl.C4331em.a
        /* JADX INFO: renamed from: a */
        public void mo47664a(AbstractC4567l0.a aVar) {
            C5021k.f58375j.set(aVar);
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.k$b */
    /* JADX INFO: loaded from: classes3.dex */
    public static class b {

        /* JADX INFO: renamed from: a */
        public final String f58386a;

        /* JADX INFO: renamed from: b */
        public final int f58387b;

        public b(String str, int i3) {
            this.f58386a = str;
            this.f58387b = i3;
        }
    }

    /* JADX INFO: renamed from: com.applovin.impl.sdk.k$c */
    /* JADX INFO: loaded from: classes3.dex */
    public static class c {

        /* JADX INFO: renamed from: a */
        public int f58388a = -1;

        /* JADX INFO: renamed from: b */
        public int f58389b = -1;

        /* JADX INFO: renamed from: c */
        public Boolean f58390c = null;
    }

    protected C5021k(C5018j c5018j) {
        if (c5018j == null) {
            throw new IllegalArgumentException("No sdk specified");
        }
        this.f58377a = c5018j;
        this.f58378b = c5018j.m52003I();
        this.f58379c = C5018j.m51984m();
        this.f58380d = m52138z();
        this.f58382f = m52137y();
    }

    /* JADX INFO: renamed from: A */
    private double m52098A() {
        return Math.round((((double) TimeZone.getDefault().getOffset(new Date().getTime())) * 10.0d) / 3600000.0d) / 10.0d;
    }

    /* JADX INFO: renamed from: F */
    private Map m52099F() {
        return AbstractC5325yp.m54216a(m52148a(null, true, false));
    }

    /* JADX INFO: renamed from: I */
    private JSONArray m52100I() {
        if (AbstractC5340z3.m54352f()) {
            return CollectionUtils.toJSONArray(Build.SUPPORTED_ABIS);
        }
        JSONArray jSONArray = new JSONArray();
        JsonUtils.putStringIfValid(jSONArray, Build.CPU_ABI);
        JsonUtils.putStringIfValid(jSONArray, Build.CPU_ABI2);
        return jSONArray;
    }

    /* JADX INFO: renamed from: J */
    private boolean m52101J() {
        try {
            return m52117b() || m52119c();
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: K */
    private boolean m52102K() {
        ConnectivityManager connectivityManager;
        if (AbstractC5340z3.m54354h() && (connectivityManager = (ConnectivityManager) this.f58379c.getSystemService("connectivity")) != null) {
            try {
                return connectivityManager.getRestrictBackgroundStatus() == 3;
            } catch (Throwable th) {
                this.f58377a.m52003I();
                if (C5030n.m52216a()) {
                    this.f58377a.m52003I().m52228a("DataCollector", "Unable to collect constrained network info.", th);
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: L */
    private Boolean m52103L() {
        if (AbstractC5340z3.m54355i()) {
            return Boolean.valueOf(this.f58379c.getResources().getConfiguration().isScreenHdr());
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public /* synthetic */ void m52104N() {
        this.f58384h.set(m52128o());
    }

    /* JADX INFO: renamed from: a */
    private String m52105a(int i3) {
        if (i3 == 0) {
            return "landscape_right";
        }
        if (i3 == 1) {
            return "portrait_upside_down";
        }
        if (i3 != 2) {
            return i3 != 3 ? "unknown" : C14170v8.h.f104131D;
        }
        return "landscape_left";
    }

    /* JADX INFO: renamed from: a */
    private Map m52106a(Map map, boolean z2) {
        AbstractC4567l0.a aVarM52152f;
        PowerManager powerManager;
        Map map2 = CollectionUtils.map(map);
        Point pointM54346b = AbstractC5340z3.m54346b(this.f58379c);
        map2.put("dx", Integer.valueOf(pointM54346b.x));
        map2.put("dy", Integer.valueOf(pointM54346b.y));
        DisplayMetrics displayMetrics = this.f58379c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            map2.put("screen_size_in", Double.valueOf(Math.sqrt(Math.pow(pointM54346b.x, 2.0d) + Math.pow(pointM54346b.y, 2.0d)) / ((double) displayMetrics.xdpi)));
        }
        map2.put("is_tablet", Boolean.valueOf(AppLovinSdkUtils.isTablet(this.f58379c)));
        if (z2) {
            aVarM52152f = (AbstractC4567l0.a) f58375j.get();
            if (aVarM52152f != null) {
                m52146O();
            } else if (AbstractC5325yp.m54279h()) {
                aVarM52152f = new AbstractC4567l0.a();
                map2.put("inc", Boolean.TRUE);
            } else {
                aVarM52152f = m52152f();
            }
        } else {
            aVarM52152f = m52152f();
        }
        String strM49347a = aVarM52152f.m49347a();
        if (StringUtils.isValidString(strM49347a)) {
            map2.put("idfa", strM49347a);
        }
        map2.put("dnt", Boolean.valueOf(aVarM52152f.m49353c()));
        map2.put("dnt_code", aVarM52152f.m49352b().m49355b());
        b bVar = (b) f58376k.get();
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58724A3)).booleanValue() && bVar != null) {
            map2.put("idfv", bVar.f58386a);
            map2.put("idfv_scope", Integer.valueOf(bVar.f58387b));
        }
        Boolean boolM45770b = AbstractC4123a4.m45764b().m45770b(this.f58379c);
        if (boolM45770b != null) {
            map2.put("huc", boolM45770b);
        }
        Boolean boolM45770b2 = AbstractC4123a4.m45766c().m45770b(this.f58379c);
        if (boolM45770b2 != null) {
            map2.put("aru", boolM45770b2);
        }
        Boolean boolM45770b3 = AbstractC4123a4.m45759a().m45770b(this.f58379c);
        if (boolM45770b3 != null) {
            map2.put("dns", boolM45770b3);
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58818N3)).booleanValue()) {
            c cVarM52123h = m52123h();
            CollectionUtils.putIntegerIfValid("act", Integer.valueOf(cVarM52123h.f58388a), map2);
            CollectionUtils.putIntegerIfValid("acm", Integer.valueOf(cVarM52123h.f58389b), map2);
            CollectionUtils.putBooleanIfValid("sowpie", cVarM52123h.f58390c, map2);
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58874V3)).booleanValue()) {
            map2.put("mtl", Integer.valueOf(this.f58377a.m52055e0().getLastTrimMemoryLevel()));
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58895Y3)).booleanValue()) {
            map2.put("adr", Boolean.valueOf(m52101J()));
        }
        Integer numM52128o = z2 ? (Integer) this.f58384h.get() : m52128o();
        if (numM52128o != null) {
            map2.put("volume", numM52128o);
        }
        CollectionUtils.putBooleanIfValid("ma", m52132s(), map2);
        CollectionUtils.putBooleanIfValid("spo", m52133t(), map2);
        CollectionUtils.putBooleanIfValid("aif", Boolean.valueOf(!this.f58377a.m52055e0().isApplicationPaused()), map2);
        CollectionUtils.putLongIfValid("af_ts_ms", Long.valueOf(this.f58377a.m52055e0().getAppEnteredForegroundTimeMillis()), map2);
        CollectionUtils.putLongIfValid("ab_ts_ms", Long.valueOf(this.f58377a.m52055e0().getAppEnteredBackgroundTimeMillis()), map2);
        try {
            map2.put("sb", Integer.valueOf((int) ((Settings.System.getInt(this.f58379c.getContentResolver(), "screen_brightness") / 255.0f) * 100.0f)));
        } catch (Settings.SettingNotFoundException e3) {
            if (C5030n.m52216a()) {
                this.f58378b.m52228a("DataCollector", "Unable to collect screen brightness", e3);
            }
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58916b4)).booleanValue() && AbstractC5325yp.m54268d(this.f58377a)) {
            AbstractC5105sr.m52529a(this.f58377a);
            String strM52528a = AbstractC5105sr.m52528a();
            if (StringUtils.isValidString(strM52528a)) {
                map2.put(C12918ad.f95425U, strM52528a);
            }
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f59027p4)).booleanValue()) {
            AbstractC5105sr.m52531b(this.f58377a);
            CollectionUtils.putIntegerIfValid("wvvc", Integer.valueOf(AbstractC5105sr.m52534d()), map2);
            CollectionUtils.putStringIfValid("wvv", AbstractC5105sr.m52533c(), map2);
            CollectionUtils.putStringIfValid("wvpn", AbstractC5105sr.m52530b(), map2);
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58832P3)).booleanValue()) {
            try {
                map2.put(C12918ad.f95390C0, Long.valueOf(Environment.getDataDirectory().getFreeSpace()));
                map2.put("tds", Long.valueOf(Environment.getDataDirectory().getTotalSpace()));
            } catch (Throwable th) {
                map2.put(C12918ad.f95390C0, -1);
                map2.put("tds", -1);
                if (C5030n.m52216a()) {
                    this.f58378b.m52228a("DataCollector", "Unable to collect total & free space.", th);
                }
            }
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58839Q3)).booleanValue()) {
            ActivityManager.MemoryInfo memoryInfoM54200a = AbstractC5325yp.m54200a((ActivityManager) this.f58379c.getSystemService("activity"));
            if (memoryInfoM54200a != null) {
                map2.put("fm", Long.valueOf(memoryInfoM54200a.availMem));
                map2.put("tm", Long.valueOf(memoryInfoM54200a.totalMem));
                map2.put("lmt", Long.valueOf(memoryInfoM54200a.threshold));
                map2.put("lm", Boolean.valueOf(memoryInfoM54200a.lowMemory));
            } else {
                map2.put("fm", -1);
                map2.put("tm", -1);
                map2.put("lmt", -1);
            }
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58846R3)).booleanValue() && AbstractC5340z3.m54345a("android.permission.READ_PHONE_STATE", this.f58379c) && AbstractC5340z3.m54354h()) {
            map2.put("rat", Integer.valueOf(((TelephonyManager) this.f58379c.getSystemService("phone")).getDataNetworkType()));
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58825O3)).booleanValue()) {
            String strM52136x = m52136x();
            if (!TextUtils.isEmpty(strM52136x)) {
                map2.put("so", strM52136x);
            }
        }
        map2.put("device_orientation", m52126l());
        map2.put("orientation_lock", m52122g());
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58853S3)).booleanValue()) {
            map2.put("vs", Boolean.valueOf(AbstractC5325yp.m54283j()));
        }
        if (AbstractC5340z3.m54352f() && (powerManager = (PowerManager) this.f58379c.getSystemService("power")) != null) {
            map2.put(C12918ad.f95400H0, Integer.valueOf(powerManager.isPowerSaveMode() ? 1 : 0));
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58932d4)).booleanValue() && this.f58377a.m52053d0() != null) {
            map2.put("da", Float.valueOf(this.f58377a.m52053d0().m50575a()));
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58939e4)).booleanValue() && this.f58377a.m52053d0() != null) {
            map2.put("dm", Float.valueOf(this.f58377a.m52053d0().m50576b()));
        }
        map2.put("mute_switch", Integer.valueOf(this.f58377a.m52075o().m51913a()));
        map2.put("network", AbstractC4313e4.m47474g(this.f58377a));
        String strM52127n = m52127n();
        if (StringUtils.isValidString(strM52127n)) {
            map2.put("kb", strM52127n);
        }
        ArrayService arrayServiceM52073n = this.f58377a.m52073n();
        if (arrayServiceM52073n.isAppHubInstalled()) {
            if (arrayServiceM52073n.getIsDirectDownloadEnabled() != null) {
                map2.put("ah_dd_enabled", arrayServiceM52073n.getIsDirectDownloadEnabled());
            }
            map2.put("ah_sdk_version_code", Long.valueOf(arrayServiceM52073n.getAppHubVersionCode()));
            map2.put("ah_random_user_token", StringUtils.emptyIfNull(arrayServiceM52073n.getRandomUserToken()));
            map2.put("ah_sdk_package_name", StringUtils.emptyIfNull(arrayServiceM52073n.getAppHubPackageName()));
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public static void m52108a(AbstractC4567l0.a aVar) {
        f58375j.set(aVar);
    }

    /* JADX INFO: renamed from: a */
    public static void m52109a(b bVar) {
        f58376k.set(bVar);
    }

    /* JADX INFO: renamed from: a */
    private void m52111a(Map map) {
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58860T3)).booleanValue() && !map.containsKey("af")) {
            map.put("af", Long.valueOf(m52120d()));
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58867U3)).booleanValue() && !map.containsKey("font")) {
            map.put("font", Float.valueOf(m52129p()));
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58916b4)).booleanValue() && AbstractC5325yp.m54268d(this.f58377a)) {
            AbstractC5105sr.m52529a(this.f58377a);
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f59027p4)).booleanValue()) {
            AbstractC5105sr.m52531b(this.f58377a);
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58909a4)).booleanValue() && !map.containsKey("sua")) {
            map.put("sua", System.getProperty("http.agent"));
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58881W3)).booleanValue() && !map.containsKey("network_restricted")) {
            map.put("network_restricted", Boolean.valueOf(m52102K()));
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58947f4)).booleanValue()) {
            boolean z2 = false;
            boolean z3 = this.f58379c.getResources().getConfiguration().keyboard == 2;
            boolean zHasSystemFeature = this.f58379c.getPackageManager().hasSystemFeature("com.google.android.play.feature.HPE_EXPERIENCE");
            boolean zHasSystemFeature2 = this.f58379c.getPackageManager().hasSystemFeature("android.hardware.type.pc");
            if (z3 && (zHasSystemFeature || zHasSystemFeature2)) {
                z2 = true;
            }
            map.put("is_pc", Boolean.valueOf(z2));
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f59043r4)).booleanValue()) {
            CollectionUtils.putStringIfValid("oglv", m52142E(), map);
        }
    }

    /* JADX INFO: renamed from: a */
    private boolean m52112a(String str) {
        return m52118c(str) == 1;
    }

    /* JADX INFO: renamed from: b */
    private String m52113b(int i3) {
        if (i3 == 0) {
            return C14170v8.h.f104131D;
        }
        if (i3 == 1) {
            return "landscape_right";
        }
        if (i3 != 2) {
            return i3 != 3 ? "unknown" : "landscape_left";
        }
        return "portrait_upside_down";
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public /* synthetic */ void m52115b(AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        try {
            String strM52141D = m52141D();
            if (StringUtils.isValidString(strM52141D)) {
                this.f58377a.m52003I();
                if (C5030n.m52216a()) {
                    this.f58377a.m52003I().m52227a("DataCollector", "Successfully retrieved bid token");
                }
                AbstractC4358fc.m47863a(appLovinBidTokenCollectionListener, strM52141D);
                return;
            }
            this.f58377a.m52003I();
            if (C5030n.m52216a()) {
                this.f58377a.m52003I().m52230b("DataCollector", "Empty bid token");
            }
            AbstractC4358fc.m47894b(appLovinBidTokenCollectionListener, "Empty bid token");
        } catch (Throwable th) {
            if (C5030n.m52216a()) {
                this.f58378b.m52228a("DataCollector", "Failed to collect bid token", th);
            }
            this.f58377a.m51997D().m49517a("DataCollector", "collectBidToken", th);
            AbstractC4358fc.m47894b(appLovinBidTokenCollectionListener, "Failed to collect bid token");
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m52116b(String str) {
        if (StringUtils.isValidString(C5018j.m51984m().getPackageManager().getInstallerPackageName(C5018j.m51984m().getApplicationInfo().packageName))) {
            return;
        }
        f58374i = str;
    }

    /* JADX INFO: renamed from: b */
    private boolean m52117b() {
        String str = Build.TAGS;
        return str != null && str.contains(m52121d("lz}$blpz"));
    }

    /* JADX INFO: renamed from: c */
    private int m52118c(String str) {
        try {
            return Settings.Secure.getInt(this.f58379c.getContentResolver(), str);
        } catch (Throwable unused) {
            return -1;
        }
    }

    /* JADX INFO: renamed from: c */
    private boolean m52119c() {
        String[] strArr = {"&zpz}ld&hyy&Z|yl{|zl{'hyb", "&zk`g&z|", "&zpz}ld&k`g&z|", "&zpz}ld&qk`g&z|", "&mh}h&efjhe&qk`g&z|", "&mh}h&efjhe&k`g&z|", "&zpz}ld&zm&qk`g&z|", "&zpz}ld&k`g&oh`ezhol&z|", "&mh}h&efjhe&z|"};
        for (int i3 = 0; i3 < 9; i3++) {
            if (new File(m52121d(strArr[i3])).exists()) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01aa  */
    /* JADX WARN: Code duplicated, block: B:108:0x01b1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:112:0x01c1  */
    /* JADX WARN: Code duplicated, block: B:114:0x01c8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:115:0x01ca  */
    /* JADX WARN: Code duplicated, block: B:118:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:120:0x01df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x01e1  */
    /* JADX WARN: Code duplicated, block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:106:0x01aa, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:112:0x01c1, please report this as an issue */
    /* JADX INFO: renamed from: d */
    private long m52120d() {
        long j3;
        int iM52118c;
        int iM52118c2;
        int iM52118c3;
        long j4;
        long j5;
        long j6;
        List listAsList = Arrays.asList(StringUtils.emptyIfNull(Settings.Secure.getString(this.f58379c.getContentResolver(), "enabled_accessibility_services")).split(io.appmetrica.analytics.coreutils.internal.StringUtils.PROCESS_POSTFIX_DELIMITER));
        long j7 = listAsList.contains("AccessibilityMenuService") ? 256L : 0L;
        if (listAsList.contains("SelectToSpeakService")) {
            j7 |= 512;
        }
        if (listAsList.contains("SoundAmplifierService")) {
            j7 |= 2;
        }
        if (listAsList.contains("SpeechToTextAccessibilityService")) {
            j7 |= 128;
        }
        if (listAsList.contains("SwitchAccessService")) {
            j7 |= 4;
        }
        if ((this.f58379c.getResources().getConfiguration().uiMode & 48) == 32) {
            j7 |= 1024;
        }
        if (m52112a("accessibility_enabled")) {
            j7 |= 8;
        }
        if (m52112a("touch_exploration_enabled")) {
            j7 |= 16;
        }
        if (AbstractC5340z3.m54352f()) {
            if (m52112a("accessibility_display_inversion_enabled")) {
                j7 |= 32;
            }
            if (m52112a("skip_first_use_hints")) {
                j7 |= 64;
            }
        }
        if (m52112a("lock_screen_allow_remote_input")) {
            j7 |= PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH;
        }
        if (m52112a("enabled_accessibility_audio_description_by_default")) {
            j7 |= PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
        }
        if (m52112a("accessibility_shortcut_on_lock_screen")) {
            j7 |= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
        }
        if (m52112a("wear_talkback_enabled")) {
            j7 |= 16384;
        }
        if (m52112a("hush_gesture_used")) {
            j7 |= PlaybackStateCompat.ACTION_PREPARE_FROM_MEDIA_ID;
        }
        if (m52112a("high_text_contrast_enabled")) {
            j7 |= PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH;
        }
        if (m52112a("accessibility_display_magnification_enabled")) {
            j7 |= PlaybackStateCompat.ACTION_PREPARE_FROM_URI;
        }
        if (m52112a("accessibility_display_magnification_navbar_enabled")) {
            j7 |= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
        }
        if (m52112a("accessibility_captioning_enabled")) {
            j7 |= PlaybackStateCompat.ACTION_SET_SHUFFLE_MODE_ENABLED;
        }
        if (m52112a("accessibility_display_daltonizer_enabled")) {
            j7 |= PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
        }
        if (m52112a("accessibility_autoclick_enabled")) {
            j7 |= 2097152;
        }
        if (m52112a("accessibility_large_pointer_icon")) {
            j7 |= PlaybackStateCompat.ACTION_SET_PLAYBACK_SPEED;
        }
        if (m52112a("reduce_bright_colors_activated")) {
            j7 |= 8388608;
        }
        if (m52112a("reduce_bright_colors_persist_across_reboots")) {
            j7 |= 16777216;
        }
        if (m52112a("tty_mode_enabled")) {
            j7 |= 33554432;
        }
        if (m52112a("rtt_calling_mode")) {
            j7 |= 67108864;
        }
        if (m52112a("accessibility_floating_menu_fade_enabled")) {
            j7 |= 134217728;
        }
        if (m52112a("accessibility_show_window_magnification_prompt")) {
            j7 |= 268435456;
        }
        if (m52112a("accessibility_floating_menu_migration_tooltip_prompt")) {
            j7 |= 536870912;
        }
        int iM52118c4 = m52118c("accessibility_magnification_mode");
        if (iM52118c4 == 0) {
            j3 = 1073741824;
        } else if (iM52118c4 == 1) {
            j3 = 2147483648L;
        } else {
            if (iM52118c4 != 2) {
                if (iM52118c4 == 3) {
                    j3 = 8589934592L;
                }
                iM52118c = m52118c("accessibility_button_mode");
                if (iM52118c == 0) {
                    j6 = iM52118c == 1 ? 34359738368L : 17179869184L;
                    iM52118c2 = m52118c("accessibility_floating_menu_size");
                    if (iM52118c2 == 0) {
                        j5 = iM52118c2 == 1 ? 137438953472L : 68719476736L;
                        iM52118c3 = m52118c("accessibility_floating_menu_icon_type");
                        if (iM52118c3 == 0) {
                            j4 = 274877906944L;
                        } else {
                            if (iM52118c3 == 1) {
                                return j7;
                            }
                            j4 = 549755813888L;
                        }
                        return j7 | j4;
                    }
                    j7 |= j5;
                    iM52118c3 = m52118c("accessibility_floating_menu_icon_type");
                    if (iM52118c3 == 0) {
                        j4 = 274877906944L;
                    } else {
                        if (iM52118c3 == 1) {
                            return j7;
                        }
                        j4 = 549755813888L;
                    }
                    return j7 | j4;
                }
                j7 |= j6;
                iM52118c2 = m52118c("accessibility_floating_menu_size");
                if (iM52118c2 == 0) {
                    if (iM52118c2 == 1) {
                    }
                    iM52118c3 = m52118c("accessibility_floating_menu_icon_type");
                    if (iM52118c3 == 0) {
                        j4 = 274877906944L;
                    } else {
                        if (iM52118c3 == 1) {
                            return j7;
                        }
                        j4 = 549755813888L;
                    }
                    return j7 | j4;
                }
                j7 |= j5;
                iM52118c3 = m52118c("accessibility_floating_menu_icon_type");
                if (iM52118c3 == 0) {
                    j4 = 274877906944L;
                } else {
                    if (iM52118c3 == 1) {
                        return j7;
                    }
                    j4 = 549755813888L;
                }
                return j7 | j4;
            }
            j3 = 4294967296L;
        }
        j7 |= j3;
        iM52118c = m52118c("accessibility_button_mode");
        if (iM52118c == 0) {
            if (iM52118c == 1) {
            }
            iM52118c2 = m52118c("accessibility_floating_menu_size");
            if (iM52118c2 == 0) {
                if (iM52118c2 == 1) {
                }
                iM52118c3 = m52118c("accessibility_floating_menu_icon_type");
                if (iM52118c3 == 0) {
                    j4 = 274877906944L;
                } else {
                    if (iM52118c3 == 1) {
                        return j7;
                    }
                    j4 = 549755813888L;
                }
                return j7 | j4;
            }
            j7 |= j5;
            iM52118c3 = m52118c("accessibility_floating_menu_icon_type");
            if (iM52118c3 == 0) {
                j4 = 274877906944L;
            } else {
                if (iM52118c3 == 1) {
                    return j7;
                }
                j4 = 549755813888L;
            }
            return j7 | j4;
        }
        j7 |= j6;
        iM52118c2 = m52118c("accessibility_floating_menu_size");
        if (iM52118c2 == 0) {
            if (iM52118c2 == 1) {
            }
            iM52118c3 = m52118c("accessibility_floating_menu_icon_type");
            if (iM52118c3 == 0) {
                j4 = 274877906944L;
            } else {
                if (iM52118c3 == 1) {
                    return j7;
                }
                j4 = 549755813888L;
            }
            return j7 | j4;
        }
        j7 |= j5;
        iM52118c3 = m52118c("accessibility_floating_menu_icon_type");
        if (iM52118c3 == 0) {
            j4 = 274877906944L;
        } else {
            if (iM52118c3 == 1) {
                return j7;
            }
            j4 = 549755813888L;
        }
        return j7 | j4;
    }

    /* JADX INFO: renamed from: d */
    private String m52121d(String str) {
        int length = str.length();
        int[] iArr = {11, 12, 10, 3, 2, 1, 15, 10, 15, 14};
        char[] cArr = new char[length];
        for (int i3 = 0; i3 < length; i3++) {
            cArr[i3] = str.charAt(i3);
            for (int i4 = 9; i4 >= 0; i4--) {
                cArr[i3] = (char) (cArr[i3] ^ iArr[i4]);
            }
        }
        return new String(cArr);
    }

    /* JADX INFO: renamed from: g */
    private String m52122g() {
        int orientation = AppLovinSdkUtils.getOrientation(this.f58379c);
        if (orientation == 1) {
            return C14170v8.h.f104131D;
        }
        return orientation == 2 ? C14170v8.h.f104129C : "none";
    }

    /* JADX INFO: renamed from: h */
    private c m52123h() {
        c cVar = new c();
        Intent intentRegisterReceiver = this.f58379c.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int intExtra = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra(AppLovinEventTypes.USER_COMPLETED_LEVEL, -1) : -1;
        int intExtra2 = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("scale", -1) : -1;
        if (intExtra <= 0 || intExtra2 <= 0) {
            cVar.f58389b = -1;
        } else {
            cVar.f58389b = (int) ((intExtra / intExtra2) * 100.0f);
        }
        cVar.f58388a = intentRegisterReceiver != null ? intentRegisterReceiver.getIntExtra("status", -1) : -1;
        if (AbstractC5340z3.m54350d()) {
            cVar.f58390c = Boolean.valueOf(Settings.Global.getInt(this.f58379c.getContentResolver(), "stay_on_while_plugged_in", -1) > 0);
        } else {
            cVar.f58390c = Boolean.valueOf(((intentRegisterReceiver.getIntExtra("plugged", -1) & 1) | 14) > 0);
        }
        return cVar;
    }

    /* JADX INFO: renamed from: i */
    private String m52124i() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f58379c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            return telephonyManager.getNetworkOperatorName();
        } catch (Throwable th) {
            if (!C5030n.m52216a()) {
                return "";
            }
            this.f58378b.m52228a("DataCollector", "Unable to collect carrier", th);
            return "";
        }
    }

    /* JADX INFO: renamed from: k */
    private String m52125k() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f58379c.getSystemService("phone");
        return telephonyManager != null ? telephonyManager.getSimCountryIso().toUpperCase(Locale.ENGLISH) : "";
    }

    /* JADX INFO: renamed from: l */
    private String m52126l() {
        Point pointM54346b = AbstractC5340z3.m54346b(this.f58379c);
        int i3 = pointM54346b.x;
        int i4 = pointM54346b.y;
        int iM54257c = AbstractC5325yp.m54257c(this.f58379c);
        return ((i3 <= i4 || !(iM54257c == 0 || iM54257c == 2)) && (i4 <= i3 || !(iM54257c == 1 || iM54257c == 3))) ? m52113b(iM54257c) : m52105a(iM54257c);
    }

    /* JADX INFO: renamed from: n */
    private String m52127n() {
        if (!AbstractC5340z3.m54354h()) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            LocaleList locales = this.f58379c.getResources().getConfiguration().getLocales();
            for (int i3 = 0; i3 < locales.size(); i3++) {
                sb.append(locales.get(i3));
                sb.append(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA);
            }
            if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
                sb.deleteCharAt(sb.length() - 1);
            }
            return sb.toString();
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private Integer m52128o() {
        AudioManager audioManager = (AudioManager) this.f58379c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        try {
            return Integer.valueOf((int) (audioManager.getStreamVolume(3) * ((Float) this.f58377a.m52027a(C5097sj.f58902Z3)).floatValue()));
        } catch (Throwable th) {
            this.f58377a.m52003I();
            if (C5030n.m52216a()) {
                this.f58377a.m52003I().m52228a("DataCollector", "Unable to collect device volume", th);
            }
            return null;
        }
    }

    /* JADX INFO: renamed from: p */
    private float m52129p() {
        try {
            return Settings.System.getFloat(this.f58379c.getContentResolver(), "font_scale");
        } catch (Settings.SettingNotFoundException e3) {
            if (!C5030n.m52216a()) {
                return -1.0f;
            }
            this.f58378b.m52228a("DataCollector", "Error collecting font scale", e3);
            return -1.0f;
        }
    }

    /* JADX INFO: renamed from: q */
    private boolean m52130q() {
        SensorManager sensorManager = (SensorManager) this.f58379c.getSystemService("sensor");
        return (sensorManager == null || sensorManager.getDefaultSensor(4) == null) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    private Map m52131r() {
        HashMap map = new HashMap();
        CollectionUtils.putIntegerIfValid("IABTCF_gdprApplies", this.f58377a.m52068j0().m50899g(), map);
        CollectionUtils.putStringIfValid(AndroidTcfDataSource.TCF_TCSTRING_KEY, this.f58377a.m52068j0().m50902k(), map);
        CollectionUtils.putStringIfValid("IABTCF_AddtlConsent", this.f58377a.m52068j0().m50894c(), map);
        return map;
    }

    /* JADX INFO: renamed from: s */
    private Boolean m52132s() {
        AudioManager audioManager = (AudioManager) this.f58379c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isMusicActive());
    }

    /* JADX INFO: renamed from: t */
    private Boolean m52133t() {
        AudioManager audioManager = (AudioManager) this.f58379c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        return Boolean.valueOf(audioManager.isSpeakerphoneOn());
    }

    /* JADX INFO: renamed from: u */
    private String m52134u() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f58379c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(0, Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!C5030n.m52216a()) {
                return "";
            }
            this.f58378b.m52228a("DataCollector", "Unable to collect mobile country code", th);
            return "";
        }
    }

    /* JADX INFO: renamed from: v */
    private String m52135v() {
        TelephonyManager telephonyManager = (TelephonyManager) this.f58379c.getSystemService("phone");
        if (telephonyManager == null) {
            return "";
        }
        try {
            String networkOperator = telephonyManager.getNetworkOperator();
            return networkOperator.substring(Math.min(3, networkOperator.length()));
        } catch (Throwable th) {
            if (!C5030n.m52216a()) {
                return "";
            }
            this.f58378b.m52228a("DataCollector", "Unable to collect mobile network code", th);
            return "";
        }
    }

    /* JADX INFO: renamed from: x */
    private String m52136x() {
        AudioManager audioManager = (AudioManager) this.f58379c.getSystemService("audio");
        if (audioManager == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (AbstractC5340z3.m54353g()) {
            for (AudioDeviceInfo audioDeviceInfo : audioManager.getDevices(2)) {
                sb.append(audioDeviceInfo.getType());
                sb.append(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA);
            }
        } else {
            if (audioManager.isWiredHeadsetOn()) {
                sb.append(3);
                sb.append(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA);
            }
            if (audioManager.isBluetoothScoOn()) {
                sb.append(7);
                sb.append(io.appmetrica.analytics.coreutils.internal.StringUtils.COMMA);
            }
            if (audioManager.isBluetoothA2dpOn()) {
                sb.append(8);
            }
        }
        if (sb.length() > 0 && sb.charAt(sb.length() - 1) == ',') {
            sb.deleteCharAt(sb.length() - 1);
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string) && C5030n.m52216a()) {
            this.f58378b.m52227a("DataCollector", "No sound outputs detected");
        }
        return string;
    }

    /* JADX INFO: renamed from: y */
    private Map m52137y() {
        PackageInfo packageInfo;
        HashMap map = new HashMap();
        PackageManager packageManager = this.f58379c.getPackageManager();
        ApplicationInfo applicationInfo = this.f58379c.getApplicationInfo();
        long jLastModified = new File(applicationInfo.sourceDir).lastModified();
        String installerPackageName = null;
        try {
            packageInfo = packageManager.getPackageInfo(this.f58379c.getPackageName(), 0);
            try {
                installerPackageName = packageManager.getInstallerPackageName(applicationInfo.packageName);
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            packageInfo = null;
        }
        map.put("app_name", packageManager.getApplicationLabel(applicationInfo));
        map.put("app_version", packageInfo != null ? packageInfo.versionName : "");
        map.put("app_version_code", Integer.valueOf(packageInfo != null ? packageInfo.versionCode : -1));
        if (installerPackageName == null) {
            installerPackageName = "";
        }
        map.put("installer_name", installerPackageName);
        map.put("tg", C5251wp.m53599a(this.f58377a));
        map.put("debug", Boolean.valueOf(AbstractC5325yp.m54263c(this.f58377a)));
        map.put("ia", Long.valueOf(jLastModified));
        map.put("alts_ms", Long.valueOf(C5018j.m51982l()));
        map.put("j8", Boolean.valueOf(C5018j.m51993w0()));
        map.put("ps_tpg", Boolean.valueOf(AbstractC5243wh.m53504d(this.f58379c)));
        map.put("ps_apg", Boolean.valueOf(AbstractC5243wh.m53502b(this.f58379c)));
        map.put("ps_capg", Boolean.valueOf(AbstractC5243wh.m53503c(this.f58379c)));
        map.put("ps_aipg", Boolean.valueOf(AbstractC5243wh.m53501a(this.f58379c)));
        C5018j c5018j = this.f58377a;
        C5171uj c5171uj = C5171uj.f59651f;
        Long l2 = (Long) c5018j.m52028a(c5171uj);
        if (l2 != null) {
            map.put("ia_v2", l2);
        } else {
            this.f58377a.m52047b(c5171uj, Long.valueOf(jLastModified));
        }
        map.put("sdk_version", AppLovinSdk.VERSION);
        map.put("omid_sdk_version", this.f58377a.m52022V().m50690c());
        CollectionUtils.putStringIfValid("ad_review_sdk_version", C5188v.m53074b(), map);
        map.put("api_did", this.f58377a.m52027a(C5097sj.f58950g));
        map.put("first_install_v3_ms", packageInfo != null ? Long.valueOf(packageInfo.firstInstallTime) : "");
        map.put("target_sdk", Integer.valueOf(applicationInfo.targetSdkVersion));
        if (AbstractC5340z3.m54354h()) {
            map.put("min_sdk", Integer.valueOf(applicationInfo.minSdkVersion));
        }
        map.put("epv", Integer.valueOf(AbstractC5325yp.m54274f()));
        if (this.f58377a.m52097z0()) {
            map.put("unity_version", AbstractC5325yp.m54208a(this.f58377a.m52058f0()));
        }
        return map;
    }

    /* JADX INFO: renamed from: z */
    private Map m52138z() {
        HashMap map = new HashMap(35);
        map.put("api_level", Integer.valueOf(Build.VERSION.SDK_INT));
        map.put("brand", Build.MANUFACTURER);
        map.put("brand_name", Build.BRAND);
        map.put("hardware", Build.HARDWARE);
        map.put("sim", Boolean.valueOf(AppLovinSdkUtils.isEmulator()));
        map.put("aida", Boolean.valueOf(AbstractC4567l0.m49344a()));
        map.put(CommonUrlParts.LOCALE, Locale.getDefault().toString());
        map.put("model", Build.MODEL);
        map.put(C12918ad.f95495y, Build.VERSION.RELEASE);
        map.put(C12918ad.f95385A, m52155w());
        map.put("revision", Build.DEVICE);
        map.put("tz_offset", Double.valueOf(m52098A()));
        map.put("gy", Boolean.valueOf(m52130q()));
        map.put("country_code", m52125k());
        map.put("mcc", m52134u());
        map.put("mnc", m52135v());
        map.put(C12918ad.f95496y0, m52124i());
        map.put("tv", Boolean.valueOf(AppLovinSdkUtils.isTv(this.f58379c)));
        map.put("pc", Integer.valueOf(Runtime.getRuntime().availableProcessors()));
        map.put("hdr", m52103L());
        map.put("supported_abis", m52100I());
        DisplayMetrics displayMetrics = this.f58379c.getResources().getDisplayMetrics();
        if (displayMetrics != null) {
            map.put("adns", Float.valueOf(displayMetrics.density));
            map.put("adnsd", Integer.valueOf(displayMetrics.densityDpi));
            map.put("xdpi", Float.valueOf(displayMetrics.xdpi));
            map.put("ydpi", Float.valueOf(displayMetrics.ydpi));
            AbstractC5340z3.a aVarM54343a = AbstractC5340z3.m54343a(this.f58379c, this.f58377a);
            if (aVarM54343a != null) {
                map.put("tl_cr", Integer.valueOf(aVarM54343a.m54363c()));
                map.put("tr_cr", Integer.valueOf(aVarM54343a.m54364d()));
                map.put("bl_cr", Integer.valueOf(aVarM54343a.m54360a()));
                map.put("br_cr", Integer.valueOf(aVarM54343a.m54362b()));
            }
        }
        map.put("bt_ms", Long.valueOf(System.currentTimeMillis() - SystemClock.elapsedRealtime()));
        map.put("tbalsi_ms", Long.valueOf(this.f58377a.m52001H() - C5018j.m51982l()));
        CollectionUtils.putBooleanIfValid("psase", Boolean.valueOf(AbstractC5243wh.m53505e(this.f58379c)), map);
        CollectionUtils.putStringIfValid("process_name", AbstractC5325yp.m54248b(this.f58379c), map);
        CollectionUtils.putBooleanIfValid("is_main_process", AbstractC5325yp.m54277g(this.f58379c), map);
        try {
            PackageInfo packageInfo = this.f58379c.getPackageManager().getPackageInfo("com.android.vending", 0);
            map.put("ps_version", packageInfo.versionName);
            map.put("ps_version_code", Integer.valueOf(packageInfo.versionCode));
        } catch (Throwable unused) {
            map.put("ps_version", "");
            map.put("ps_version_code", -1);
        }
        CollectionUtils.putBooleanIfValid("play_store_disabled", AbstractC5140tp.m52719a(this.f58379c), map);
        m52111a(map);
        return map;
    }

    /* JADX INFO: renamed from: B */
    public Map m52139B() {
        Map map = CollectionUtils.map(this.f58382f);
        String str = StringUtils.isValidString(f58374i) ? f58374i : this.f58379c.getApplicationInfo().packageName;
        map.put("package_name", str);
        map.put("vz", StringUtils.toShortSHA1Hash(str));
        map.put("first_install", Boolean.valueOf(this.f58377a.m52086t0()));
        map.put("first_install_v2", Boolean.valueOf(!this.f58377a.m52082r0()));
        map.put("test_ads", Boolean.valueOf(this.f58383g));
        map.put("muted", Boolean.valueOf(this.f58377a.m52058f0().isMuted()));
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58732B3)).booleanValue()) {
            CollectionUtils.putStringIfValid("cuid", this.f58377a.m52076o0().m53605c(), map);
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58755E3)).booleanValue()) {
            map.put("compass_random_token", this.f58377a.m52081r());
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58769G3)).booleanValue()) {
            map.put("applovin_random_token", this.f58377a.m52026Z());
        }
        map.putAll(m52131r());
        if (this.f58377a.m52025Y() != null) {
            CollectionUtils.putJsonArrayIfValid("ps_topics", this.f58377a.m52025Y().m52426a(), map);
        }
        return map;
    }

    /* JADX INFO: renamed from: C */
    public b m52140C() {
        return (b) f58376k.get();
    }

    /* JADX INFO: renamed from: D */
    protected String m52141D() {
        String strEncodeToString = Base64.encodeToString(new JSONObject(m52099F()).toString().getBytes(Charset.defaultCharset()), 2);
        return ((Boolean) this.f58377a.m52027a(C5097sj.f58925c5)).booleanValue() ? AbstractC5207vi.m53186b(strEncodeToString, AbstractC5325yp.m54198a(this.f58377a), AbstractC5207vi.a.m53191a(((Integer) this.f58377a.m52027a(C5097sj.f58933d5)).intValue()), this.f58377a.m52043a0(), this.f58377a) : strEncodeToString;
    }

    /* JADX INFO: renamed from: E */
    public String m52142E() {
        ActivityManager activityManager = (ActivityManager) this.f58379c.getSystemService("activity");
        if (activityManager == null) {
            return null;
        }
        return activityManager.getDeviceConfigurationInfo().getGlEsVersion();
    }

    /* JADX INFO: renamed from: G */
    public Map m52143G() {
        return CollectionUtils.map(this.f58382f);
    }

    /* JADX INFO: renamed from: H */
    public Map m52144H() {
        return CollectionUtils.map(this.f58380d);
    }

    /* JADX INFO: renamed from: M */
    public boolean m52145M() {
        return this.f58383g;
    }

    /* JADX INFO: renamed from: O */
    public void m52146O() {
        C5137tm c5137tmM52066i0 = this.f58377a.m52066i0();
        C4331em c4331em = new C4331em(this.f58377a, new a());
        C5137tm.b bVar = C5137tm.b.OTHER;
        c5137tmM52066i0.m52699a((AbstractRunnableC5321yl) c4331em, bVar);
        this.f58377a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58377a, true, "setDeviceVolume", new Runnable() { // from class: com.applovin.impl.sdk.e1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58229b.m52104N();
            }
        }), bVar);
    }

    /* JADX INFO: renamed from: P */
    public void m52147P() {
        synchronized (this.f58381e) {
            m52111a(this.f58380d);
        }
    }

    /* JADX INFO: renamed from: a */
    public Map m52148a(Map map, boolean z2, boolean z3) {
        HashMap map2 = new HashMap(64);
        Map mapM52149a = m52149a(z2);
        Map mapM52139B = m52139B();
        Map mapM52153j = m52153j();
        Map mapM52052c0 = this.f58377a.m52052c0();
        if (z3) {
            map2.put("device_info", mapM52149a);
            map2.put("app_info", mapM52139B);
            if (mapM52153j != null) {
                map2.put("connection_info", mapM52153j);
            }
            if (map != null) {
                map2.put("ad_info", map);
            }
            if (!CollectionUtils.isEmpty(mapM52052c0)) {
                map2.put("segments", mapM52052c0);
            }
        } else {
            map2.putAll(mapM52149a);
            map2.putAll(mapM52139B);
            if (mapM52153j != null) {
                map2.putAll(mapM52153j);
            }
            if (map != null) {
                map2.putAll(map);
            }
            if (!CollectionUtils.isEmpty(mapM52052c0)) {
                map2.putAll(mapM52052c0);
            }
        }
        map2.put("accept", "custom_size,launch_app,video");
        map2.put("format", "json");
        CollectionUtils.putStringIfValid("mediation_provider", this.f58377a.m52009N(), map2);
        CollectionUtils.putStringIfValid("mediation_provider_v2", this.f58377a.m52094y(), map2);
        CollectionUtils.putStringIfValid("plugin_version", (String) this.f58377a.m52027a(C5097sj.f58797K3), map2);
        CollectionUtils.putLongIfValid("tssf_ms", Long.valueOf(this.f58377a.m52071l0()), map2);
        if (!((Boolean) this.f58377a.m52027a(C5097sj.f58910a5)).booleanValue()) {
            map2.put(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, this.f58377a.m52043a0());
        }
        map2.putAll(m52151e());
        if (((Boolean) this.f58377a.m52027a(C5097sj.f58733B4)).booleanValue()) {
            C4243ca c4243caM51996C = this.f58377a.m51996C();
            map2.put("li", Long.valueOf(c4243caM51996C.m46807b(C4207ba.f53302e)));
            map2.put("si", Long.valueOf(c4243caM51996C.m46807b(C4207ba.f53305h)));
            map2.put("mad", Long.valueOf(c4243caM51996C.m46807b(C4207ba.f53303f)));
            map2.put("msad", Long.valueOf(c4243caM51996C.m46807b(C4207ba.f53306i)));
            map2.put("pf", Long.valueOf(c4243caM51996C.m46807b(C4207ba.f53310m)));
            map2.put("mpf", Long.valueOf(c4243caM51996C.m46807b(C4207ba.f53317t)));
            map2.put("gpf", Long.valueOf(c4243caM51996C.m46807b(C4207ba.f53311n)));
            map2.put("asoac", Long.valueOf(c4243caM51996C.m46807b(C4207ba.f53315r)));
        }
        map2.put("rid", UUID.randomUUID().toString());
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public Map m52149a(boolean z2) {
        Map map;
        synchronized (this.f58381e) {
            map = CollectionUtils.map(this.f58380d);
        }
        return m52106a(map, z2);
    }

    /* JADX INFO: renamed from: a */
    protected void m52150a(final AppLovinBidTokenCollectionListener appLovinBidTokenCollectionListener) {
        this.f58377a.m52066i0().m52699a((AbstractRunnableC5321yl) new C4516jn(this.f58377a, ((Boolean) this.f58377a.m52027a(C5097sj.f58811M3)).booleanValue(), "DataCollector", new Runnable() { // from class: com.applovin.impl.sdk.d1
            @Override // java.lang.Runnable
            public final void run() {
                this.f58221b.m52115b(appLovinBidTokenCollectionListener);
            }
        }), C5137tm.b.CORE);
    }

    /* JADX INFO: renamed from: e */
    public Map m52151e() {
        HashMap map = new HashMap();
        map.put("sc", this.f58377a.m52027a(C5097sj.f58998m));
        map.put("sc2", this.f58377a.m52027a(C5097sj.f59006n));
        map.put("sc3", this.f58377a.m52027a(C5097sj.f59014o));
        map.put("server_installed_at", this.f58377a.m52027a(C5097sj.f59022p));
        CollectionUtils.putStringIfValid("persisted_data", (String) this.f58377a.m52028a(C5171uj.f59639H), map);
        return map;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC4567l0.a m52152f() {
        List<String> testDeviceAdvertisingIds;
        AbstractC4567l0.a aVarM49345b = AbstractC4567l0.m49345b(this.f58379c);
        if (aVarM49345b == null) {
            return new AbstractC4567l0.a();
        }
        if (((Boolean) this.f58377a.m52027a(C5097sj.f59106z3)).booleanValue()) {
            if (aVarM49345b.m49353c() && !((Boolean) this.f58377a.m52027a(C5097sj.f59098y3)).booleanValue()) {
                aVarM49345b.m49349a("");
            }
            f58375j.set(aVarM49345b);
        } else {
            aVarM49345b = new AbstractC4567l0.a();
        }
        if (this.f58377a.m52093x0().get()) {
            testDeviceAdvertisingIds = this.f58377a.m52058f0().getTestDeviceAdvertisingIds();
        } else {
            testDeviceAdvertisingIds = this.f58377a.m52000G() != null ? this.f58377a.m52000G().getTestDeviceAdvertisingIds() : null;
        }
        if (testDeviceAdvertisingIds != null) {
            String strM49347a = aVarM49345b.m49347a();
            if (StringUtils.isValidString(strM49347a)) {
                this.f58383g = testDeviceAdvertisingIds.contains(strM49347a);
            }
            b bVarM52140C = m52140C();
            String str = bVarM52140C != null ? bVarM52140C.f58386a : null;
            if (StringUtils.isValidString(str)) {
                this.f58383g = testDeviceAdvertisingIds.contains(str) | this.f58383g;
            }
        } else {
            this.f58383g = false;
        }
        return aVarM49345b;
    }

    /* JADX INFO: renamed from: j */
    public Map m52153j() {
        C4276d4.d dVarM47074a = this.f58377a.m52085t().m47074a();
        if (dVarM47074a == null) {
            return null;
        }
        HashMap map = new HashMap(4);
        map.put("lrm_ts_ms", String.valueOf(dVarM47074a.m47086c()));
        map.put("lrm_url", dVarM47074a.m47087d());
        map.put("lrm_ct_ms", String.valueOf(dVarM47074a.m47083a()));
        map.put("lrm_rs", String.valueOf(dVarM47074a.m47085b()));
        return map;
    }

    /* JADX INFO: renamed from: m */
    public Map m52154m() {
        return m52149a(false);
    }

    /* JADX INFO: renamed from: w */
    public String m52155w() {
        return AppLovinSdkUtils.isFireOS(this.f58379c) ? "fireos" : "android";
    }
}
