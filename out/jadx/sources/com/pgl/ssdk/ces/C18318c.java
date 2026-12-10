package com.pgl.ssdk.ces;

import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.json.C13977r8;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.pgl.ssdk.AbstractC18315c;
import com.pgl.ssdk.C18290A;
import com.pgl.ssdk.C18291B;
import com.pgl.ssdk.C18292C;
import com.pgl.ssdk.C18293D;
import com.pgl.ssdk.C18295F;
import com.pgl.ssdk.C18297H;
import com.pgl.ssdk.C18300K;
import com.pgl.ssdk.C18301L;
import com.pgl.ssdk.C18302M;
import com.pgl.ssdk.C18307S;
import com.pgl.ssdk.C18335q;
import com.pgl.ssdk.C18336r;
import com.pgl.ssdk.C18337s;
import com.pgl.ssdk.C18338t;
import com.pgl.ssdk.C18340v;
import com.pgl.ssdk.C18342x;
import com.pgl.ssdk.C18343y;
import com.pgl.ssdk.C18344z;
import com.pgl.ssdk.HandlerC18306Q;
import com.pgl.ssdk.ces.out.PglSSConfig;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.UUID;
import okhttp3.HttpUrl;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.pgl.ssdk.ces.c */
/* JADX INFO: loaded from: classes14.dex */
public class C18318c {

    /* JADX INFO: renamed from: h */
    private static volatile C18318c f130481h = null;

    /* JADX INFO: renamed from: i */
    private static boolean f130482i = false;

    /* JADX INFO: renamed from: j */
    private static Map<String, Object> f130483j = null;

    /* JADX INFO: renamed from: k */
    private static int f130484k = 1;

    /* JADX INFO: renamed from: l */
    private static C18300K.a f130485l;

    /* JADX INFO: renamed from: a */
    public Context f130486a;

    /* JADX INFO: renamed from: b */
    private String f130487b;

    /* JADX INFO: renamed from: c */
    private int f130488c;

    /* JADX INFO: renamed from: d */
    private int f130489d;

    /* JADX INFO: renamed from: e */
    private String f130490e = null;

    /* JADX INFO: renamed from: f */
    private String f130491f = null;

    /* JADX INFO: renamed from: g */
    private String f130492g = null;

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.c$a */
    /* JADX INFO: loaded from: classes10.dex */
    static class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C18340v.m119333a(C18340v.m119335b());
        }
    }

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.c$b */
    /* JADX INFO: loaded from: classes11.dex */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C18293D.m119203a(C18318c.this.f130486a).m119205a();
            C18292C.m119199a(C18318c.this.f130486a).m119200a();
        }
    }

    /* JADX INFO: renamed from: com.pgl.ssdk.ces.c$c */
    /* JADX INFO: loaded from: classes12.dex */
    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C18342x.m119344b(C18318c.this.f130486a);
        }
    }

    private C18318c(Context context, String str) {
        this.f130486a = context;
        this.f130487b = str;
    }

    /* JADX INFO: renamed from: a */
    public static C18318c m119255a(Context context, String str, int i3, int i4, int i5) {
        Application application;
        if (f130481h == null) {
            synchronized (C18318c.class) {
                try {
                    if (f130481h == null) {
                        if (context == null) {
                            try {
                                application = (Application) Class.forName("android.app.ActivityThread").getMethod("currentApplication", null).invoke(null, null);
                            } catch (Throwable unused) {
                                application = null;
                            }
                            context = application.getApplicationContext();
                        }
                        if (context == null) {
                            f130484k = 4;
                            return null;
                        }
                        C18295F.f130438a = i3;
                        C18300K.a aVarM119226a = C18300K.m119226a(context, "nms");
                        if (aVarM119226a != null) {
                            f130484k = aVarM119226a.f130463a;
                            f130485l = aVarM119226a;
                            return null;
                        }
                        C18318c c18318c = new C18318c(context, str);
                        f130481h = c18318c;
                        c18318c.f130488c = i4;
                        f130481h.f130489d = i5;
                        f130481h.m119256a(context);
                        C18318c c18318c2 = f130481h;
                        String strM119230a = C18301L.m119230a(context, "iid", "");
                        if (TextUtils.isEmpty(strM119230a)) {
                            strM119230a = UUID.randomUUID().toString();
                            C18301L.m119231b(context, "iid", strM119230a);
                        }
                        if (c18318c2 == null) {
                            throw null;
                        }
                        if (!TextUtils.isEmpty(strM119230a)) {
                            C18316a.meta(104, null, strM119230a);
                        }
                        C18340v.m119336b(context);
                        f130484k = 0;
                        AbstractC18315c.m119253a(new a());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f130481h;
    }

    /* JADX INFO: renamed from: a */
    private void m119256a(Context context) {
        String packageName;
        String absolutePath;
        String str;
        String absolutePath2;
        String path;
        if (context == null || f130482i) {
            return;
        }
        try {
            C18316a.meta(101, null, "1");
            C18316a.meta(102, null, this.f130487b);
            C18316a.meta(IronSourceConstants.FIRST_INSTANCE_RESULT, null, Integer.valueOf(this.f130488c));
            StringBuilder sb = new StringBuilder();
            sb.append(C18342x.m119345c(context));
            C18316a.meta(105, null, sb.toString());
            StringBuilder sb2 = new StringBuilder();
            try {
                packageName = context.getPackageName();
            } catch (Throwable unused) {
                packageName = null;
            }
            sb2.append(packageName == null ? "" : packageName.trim());
            C18316a.meta(106, null, sb2.toString());
            StringBuilder sb3 = new StringBuilder();
            try {
                absolutePath = context.getFilesDir().getAbsolutePath();
            } catch (Throwable unused2) {
                absolutePath = null;
            }
            sb3.append(absolutePath == null ? "" : absolutePath.trim());
            C18316a.meta(107, null, sb3.toString());
            StringBuilder sb4 = new StringBuilder();
            try {
                str = context.getApplicationInfo().sourceDir;
            } catch (Throwable unused3) {
                str = null;
            }
            sb4.append(str == null ? "" : str.trim());
            C18316a.meta(108, null, sb4.toString());
            StringBuilder sb5 = new StringBuilder();
            try {
                absolutePath2 = Environment.getExternalStorageDirectory().getAbsolutePath();
            } catch (Throwable unused4) {
                absolutePath2 = null;
            }
            sb5.append(absolutePath2 == null ? "" : absolutePath2.trim());
            C18316a.meta(InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR, null, sb5.toString());
            StringBuilder sb6 = new StringBuilder();
            try {
                path = Environment.getDataDirectory().getPath();
            } catch (Throwable unused5) {
                path = null;
            }
            sb6.append(path != null ? path.trim() : "");
            C18316a.meta(InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS, null, sb6.toString());
            f130482i = true;
        } catch (Throwable unused6) {
        }
    }

    /* JADX INFO: renamed from: d */
    public static String m119257d() {
        if (f130481h != null) {
            return f130481h.f130487b;
        }
        return null;
    }

    /* JADX INFO: renamed from: e */
    public static String m119258e() {
        if (f130481h != null) {
            return f130481h.f130490e;
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    public static int m119259f() {
        return f130484k;
    }

    /* JADX INFO: renamed from: g */
    public static C18318c m119260g() {
        return f130481h;
    }

    /* JADX INFO: renamed from: h */
    public static C18300K.a m119261h() {
        return f130485l;
    }

    /* JADX WARN: Code duplicated, block: B:142:0x025a  */
    /* JADX INFO: renamed from: a */
    public Object m119262a(int i3, Object obj) {
        ResolveInfo resolveInfo;
        String string;
        boolean z2 = true;
        if (i3 == 123) {
            return C18291B.m119193a(this.f130486a);
        }
        if (i3 == 121) {
            return (Build.VERSION.SDK_INT >= 24 ? LocaleList.getDefault().get(0) : Locale.getDefault()).getLanguage();
        }
        String displayName = null;
        if (i3 == 122) {
            try {
                displayName = TimeZone.getDefault().getDisplayName(false, 0);
            } catch (Throwable unused) {
            }
            if (displayName != null) {
                return displayName.trim();
            }
        } else {
            if (i3 == 126) {
                return C18344z.m119351a(this.f130486a);
            }
            if (i3 != 128) {
                if (i3 == 120) {
                    return C18343y.m119350b();
                }
                if (i3 == 124) {
                    return HttpUrl.PATH_SEGMENT_ENCODE_SET_URI;
                }
                if (i3 != 130) {
                    if (i3 == 145) {
                        Context context = this.f130486a;
                        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService(C13977r8.f102826b);
                        if (wifiManager != null) {
                            StringBuilder sb = new StringBuilder();
                            sb.append("");
                            sb.append(wifiManager.isWifiEnabled() ? "1" : "0");
                            string = sb.toString();
                        } else {
                            string = "0";
                        }
                        TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
                        if (telephonyManager != null) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(string);
                            sb2.append(telephonyManager.getSimState() != 5 ? "0" : "1");
                            return sb2.toString();
                        }
                        return string + "0";
                    }
                    if (i3 != 125) {
                        if (i3 == 129) {
                            return C18290A.m119192b(this.f130486a);
                        }
                        if (i3 == 141) {
                            Context context2 = this.f130486a;
                            int i4 = -1;
                            if (context2 != null) {
                                try {
                                    i4 = Settings.System.getInt(context2.getContentResolver(), "screen_brightness", -1);
                                } catch (Throwable unused2) {
                                }
                            }
                            return String.valueOf(i4);
                        }
                        if (i3 == 131) {
                            return C18307S.m119242a();
                        }
                        if (i3 == 132) {
                            m119264a((String) obj);
                        } else {
                            if (i3 == 134) {
                                return C18293D.m119203a(this.f130486a).m119206b();
                            }
                            if (i3 == 140) {
                                return C18292C.m119199a(this.f130486a).m119202c();
                            }
                            if (i3 == 144) {
                                return C18292C.m119199a(this.f130486a).m119201b();
                            }
                            if (i3 == 133) {
                                try {
                                    JSONObject jSONObject = new JSONObject();
                                    for (Map.Entry<String, Object> entry : f130483j.entrySet()) {
                                        if (entry.getValue() == null) {
                                            jSONObject.put(entry.getKey(), "");
                                        } else {
                                            jSONObject.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    displayName = jSONObject.toString();
                                } catch (Throwable unused3) {
                                }
                                return displayName == null ? JsonUtils.EMPTY_JSON : displayName.trim();
                            }
                            if (i3 == 135) {
                                return C18336r.m119311f();
                            }
                            if (i3 == 201) {
                                try {
                                    displayName = Settings.Secure.getString(this.f130486a.getContentResolver(), "android_id");
                                } catch (Throwable unused4) {
                                }
                                if (displayName != null) {
                                    return displayName.trim();
                                }
                            } else if (i3 != 202) {
                                if (i3 == 236) {
                                    try {
                                        return (String) Class.forName("android.os.SystemProperties").getDeclaredMethod("get", String.class).invoke(null, (String) obj);
                                    } catch (Throwable unused5) {
                                        return null;
                                    }
                                }
                                if (i3 == 142) {
                                    try {
                                        displayName = this.f130486a.getPackageResourcePath();
                                    } catch (Throwable unused6) {
                                    }
                                    if (displayName != null) {
                                        return displayName.trim();
                                    }
                                } else {
                                    if (i3 == 143) {
                                        return C18291B.m119198b(this.f130486a);
                                    }
                                    if (i3 == 146) {
                                        try {
                                            return C18336r.m119307b();
                                        } catch (Throwable unused7) {
                                            return null;
                                        }
                                    }
                                    if (i3 == 147) {
                                        Context context3 = this.f130486a;
                                        try {
                                            PackageManager packageManager = context3.getPackageManager();
                                            Intent intent = new Intent("android.intent.action.MAIN", (Uri) null);
                                            intent.addCategory("android.intent.category.LAUNCHER");
                                            intent.setPackage(context3.getPackageName());
                                            List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, 0);
                                            if (listQueryIntentActivities == null || listQueryIntentActivities.isEmpty() || (resolveInfo = listQueryIntentActivities.get(0)) == null) {
                                                z2 = false;
                                            } else {
                                                ActivityInfo activityInfo = resolveInfo.activityInfo;
                                                int componentEnabledSetting = packageManager.getComponentEnabledSetting(new ComponentName(activityInfo.packageName, activityInfo.name));
                                                if (componentEnabledSetting != 0 && componentEnabledSetting != 1) {
                                                    z2 = false;
                                                }
                                            }
                                        } catch (Throwable unused8) {
                                        }
                                        return Boolean.valueOf(z2);
                                    }
                                    if (i3 == 148) {
                                        return C18335q.m119300a(this.f130486a);
                                    }
                                    if (i3 == 149) {
                                        return C18337s.m119314a(this.f130486a);
                                    }
                                    if (i3 == 150) {
                                        return Integer.valueOf(C18338t.m119321a());
                                    }
                                    if (i3 == 151) {
                                        return C18337s.m119319c();
                                    }
                                    if (i3 == 161) {
                                        return Boolean.valueOf(C18336r.m119312g());
                                    }
                                }
                            }
                        }
                    }
                }
                return null;
            }
        }
        return "";
    }

    /* JADX INFO: renamed from: a */
    public void m119263a() {
        AbstractC18315c.m119253a(new b());
    }

    /* JADX INFO: renamed from: a */
    public void m119264a(String str) {
        try {
            long j3 = "CZL-L1st".equals(str) ? 10000L : 0L;
            HandlerC18306Q handlerC18306QM119235c = C18302M.m119232a().m119235c();
            if (handlerC18306QM119235c != null) {
                handlerC18306QM119235c.postDelayed(new RunnableC18319d(this.f130486a, str), j3);
            }
            AbstractC18315c.m119253a(new b());
            C18340v.m119334a();
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m119265a(String str, String str2, String str3, String str4) {
        this.f130490e = str2;
        this.f130491f = str3;
        C18316a.meta(113, null, str);
        C18316a.meta(InterfaceC13347c3.d.b.INSTANCE_DESTROYED, null, str3);
        C18316a.meta(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, null, str2);
        C18316a.meta(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, null, str4);
        try {
            C18297H.m119218b();
            C18307S.m119243a(this.f130486a, this.f130487b);
            m119264a("CZL-L1st");
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public void m119266a(Map<String, Object> map) {
        if (map != null) {
            f130483j = map;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m119267b() {
        Map<String, Object> map = f130483j;
        if (map != null) {
            Object obj = map.get(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ);
            if (obj instanceof String) {
                String str = (String) obj;
                String[] strArrSplit = !TextUtils.isEmpty(str) ? str.split("//") : null;
                ArrayList arrayList = new ArrayList();
                if (strArrSplit != null && strArrSplit.length > 0) {
                    for (String str2 : strArrSplit) {
                        try {
                            Class.forName(str2);
                            arrayList.add(str2);
                        } catch (ClassNotFoundException unused) {
                        }
                    }
                }
                String string = !arrayList.isEmpty() ? arrayList.toString() : null;
                if (TextUtils.isEmpty(string)) {
                    return;
                }
                C18316a.meta(159, null, string);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized void m119268b(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f130490e)) {
            C18316a.meta(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS, null, str);
            C18307S.m119245c();
            this.f130490e = str;
        }
    }

    /* JADX INFO: renamed from: c */
    public void m119269c() {
        AbstractC18315c.m119253a(new c());
    }

    /* JADX INFO: renamed from: c */
    public synchronized void m119270c(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f130492g)) {
            C18316a.meta(InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL, null, str);
            this.f130492g = str;
            C18307S.m119245c();
        }
    }

    /* JADX INFO: renamed from: d */
    public synchronized void m119271d(String str) {
        if (!TextUtils.isEmpty(str) && !str.equals(this.f130491f)) {
            C18316a.meta(InterfaceC13347c3.d.b.INSTANCE_DESTROYED, null, str);
            this.f130491f = str;
            C18307S.m119245c();
        }
    }
}
