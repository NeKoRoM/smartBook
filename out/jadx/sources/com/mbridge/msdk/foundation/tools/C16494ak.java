package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.ImageView;
import com.json.C13832nb;
import com.json.C13977r8;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.MBDownloadConfig;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper;
import com.mbridge.msdk.foundation.download.resource.ResourceConfig;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.entity.C16379c;
import com.mbridge.msdk.foundation.entity.C16382f;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.p252db.C16329g;
import com.mbridge.msdk.foundation.p252db.C16331i;
import com.mbridge.msdk.foundation.p252db.p253a.C16322a;
import com.mbridge.msdk.foundation.same.net.p265e.C16431d;
import com.mbridge.msdk.foundation.same.p254a.C16395b;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.InvocationTargetException;
import java.net.URLEncoder;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import okio.Segment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.tools.ak */
/* JADX INFO: loaded from: classes13.dex */
public final class C16494ak extends C16516n {

    /* JADX INFO: renamed from: a */
    private static int f123544a = 0;

    /* JADX INFO: renamed from: b */
    private static int f123545b = 1;

    /* JADX INFO: renamed from: c */
    private static int f123546c = 2;

    /* JADX INFO: renamed from: d */
    private static int f123547d = 3;

    /* JADX INFO: renamed from: e */
    private static int f123548e = 0;

    /* JADX INFO: renamed from: f */
    private static int f123549f = 7;

    /* JADX INFO: renamed from: g */
    private static int f123550g = 14;

    /* JADX INFO: renamed from: h */
    private static int f123551h = 19;

    /* JADX INFO: renamed from: i */
    private static int f123552i = 16;

    /* JADX INFO: renamed from: j */
    private static int f123553j = 26;

    /* JADX INFO: renamed from: k */
    private static char[] f123554k = {'.', 'X'};

    /* JADX INFO: renamed from: l */
    private static char[] f123555l = {'A', 'p', 'p', 'l', 'i', 'c', 'a', 't', 'i', 'o', 'n', 'I', 'n', 'f', 'o'};

    /* JADX INFO: renamed from: m */
    private static int f123556m = 1;

    /* JADX INFO: renamed from: n */
    private static boolean f123557n = true;

    /* JADX INFO: renamed from: o */
    private static volatile Boolean f123558o = null;

    /* JADX INFO: renamed from: p */
    private static String f123559p = "[一-龥]";

    /* JADX INFO: renamed from: q */
    private static Pattern f123560q = Pattern.compile("[一-龥]");

    /* JADX INFO: renamed from: r */
    private static Map<String, String> f123561r;

    /* JADX INFO: renamed from: s */
    private static Map<String, String> f123562s;

    /* JADX INFO: renamed from: a */
    public static double m113016a(Double d3) {
        try {
            String str = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.US)).format(d3);
            if (C16499ap.m113096b(str)) {
                return Double.parseDouble(str);
            }
            return 0.0d;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m113017a() {
        if (f123558o == null) {
            try {
                f123558o = MIMManager.C16481a.f123475a.m112878d();
            } catch (Exception e3) {
                C16489af.m112967b("SameTools", e3.getMessage());
            }
        }
        if (f123558o != null) {
            return f123558o.booleanValue() ? 1 : 0;
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static int m113018a(int i3) {
        if ((i3 > 100 && i3 < 199) || i3 == 2) {
            return 1;
        }
        if ((i3 <= 200 || i3 >= 299) && i3 != 4) {
            return (i3 <= 500 || i3 >= 599) ? -1 : 5;
        }
        return 2;
    }

    /* JADX INFO: renamed from: a */
    public static int m113019a(Context context, float f3) {
        Resources resources;
        if (context == null || (resources = context.getResources()) == null) {
            return 0;
        }
        return (int) ((f3 * resources.getDisplayMetrics().density) + 0.5f);
    }

    /* JADX INFO: renamed from: a */
    public static int m113020a(Object obj) {
        if (obj == null) {
            return 0;
        }
        try {
            if (obj instanceof String) {
                return Integer.parseInt((String) obj);
            }
            return 0;
        } catch (Throwable th) {
            C16489af.m112968b("SameTools", th.getMessage(), th);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m113021a(String str, String str2, int i3) {
        if (TextUtils.isEmpty(str)) {
            return i3;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri != null) {
                String queryParameter = uri.getQueryParameter(str2);
                return TextUtils.isEmpty(queryParameter) ? i3 : (int) Math.round(Double.valueOf(String.valueOf(queryParameter)).doubleValue());
            }
        } catch (Exception e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
        }
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0024 A[EXC_TOP_SPLITTER, PHI: r0 r2
      0x0024: PHI (r0v1 long) = (r0v0 long), (r0v3 long) binds: [B:21:0x002e, B:15:0x0022] A[DONT_GENERATE, DONT_INLINE]
      0x0024: PHI (r2v3 java.io.FileInputStream) = (r2v2 java.io.FileInputStream), (r2v4 java.io.FileInputStream) binds: [B:21:0x002e, B:15:0x0022] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX INFO: renamed from: a */
    public static long m113022a(File file) throws Exception {
        long jAvailable = 0;
        FileInputStream fileInputStream = null;
        try {
            if (file.exists()) {
                FileInputStream fileInputStream2 = new FileInputStream(file);
                try {
                    jAvailable = fileInputStream2.available();
                    fileInputStream = fileInputStream2;
                } catch (Exception unused) {
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception unused2) {
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = fileInputStream2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (Exception unused3) {
                        }
                    }
                    throw th;
                }
            } else {
                file.createNewFile();
            }
            if (fileInputStream != null) {
                fileInputStream.close();
            }
        } catch (Exception unused4) {
        } catch (Throwable th2) {
            th = th2;
        }
        return jAvailable;
    }

    /* JADX INFO: renamed from: a */
    public static ImageView m113023a(ImageView imageView, BitmapDrawable bitmapDrawable, DisplayMetrics displayMetrics) {
        try {
            bitmapDrawable.setTargetDensity(displayMetrics);
            imageView.setBackground(bitmapDrawable);
            imageView.setClickable(false);
            imageView.setFocusable(false);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return imageView;
    }

    /* JADX INFO: renamed from: a */
    public static String m113024a(Context context, String str) {
        String strM113031a = "";
        try {
            JSONArray jSONArrayM113049b = m113049b(context, str);
            strM113031a = jSONArrayM113049b.length() > 0 ? m113031a(jSONArrayM113049b) : "";
            C16489af.m112969c("SameTools", "get excludes:" + strM113031a);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return strM113031a;
    }

    /* JADX INFO: renamed from: a */
    public static synchronized String m113025a(Context context, String str, String str2) {
        StringBuilder sb;
        sb = new StringBuilder(str2);
        try {
            sb.append(m113028a(str2, context, str));
        } catch (Exception unused) {
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static String m113026a(CampaignEx campaignEx) {
        C16180g c16180gM111490b;
        CampaignEx.C16374a adchoice;
        String privacyUrl = "";
        if (campaignEx != null) {
            try {
                privacyUrl = campaignEx.getPrivacyUrl();
            } catch (Exception e3) {
                C16489af.m112967b("SameTools", e3.getMessage());
                return "";
            }
        }
        if (TextUtils.isEmpty(privacyUrl) && campaignEx != null && (adchoice = campaignEx.getAdchoice()) != null) {
            privacyUrl = adchoice.m112243c();
        }
        if (TextUtils.isEmpty(privacyUrl) && (c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k())) != null) {
            privacyUrl = c16180gM111490b.m111359j();
        }
        return TextUtils.isEmpty(privacyUrl) ? C16431d.m112589f().f123273f : privacyUrl;
    }

    /* JADX INFO: renamed from: a */
    public static String m113027a(String str) {
        try {
            return C16499ap.m113096b(str) ? URLEncoder.encode(str, C13832nb.f102272N) : "";
        } catch (Throwable th) {
            C16489af.m112968b("SameTools", th.getMessage(), th);
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object] */
    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:13:0x0025
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1478)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX INFO: renamed from: a */
    private static synchronized java.lang.String m113028a(java.lang.String r2, android.content.Context r3, java.lang.String r4) {
        /*
            java.lang.Class<com.mbridge.msdk.foundation.tools.ak> r0 = com.mbridge.msdk.foundation.tools.C16494ak.class
            monitor-enter(r0)
            android.net.Uri r2 = android.net.Uri.parse(r2)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            java.util.Set r2 = r2.getQueryParameterNames()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            if (r2 == 0) goto L1d
            int r2 = r2.size()     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            if (r2 <= 0) goto L1d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            java.lang.String r1 = "&rtins_type="
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            goto L2c
        L1b:
            r2 = move-exception
            goto L46
        L1d:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            java.lang.String r1 = "?rtins_type="
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L25
            goto L2c
        L25:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = "&rtins_type="
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L1b
        L2c:
            java.lang.Object r3 = m113045b(r4, r3)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L3c
            if (r3 == 0) goto L37
            r3 = 1
            r2.append(r3)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L3c
            goto L40
        L37:
            r3 = 2
            r2.append(r3)     // Catch: java.lang.Throwable -> L1b java.lang.Exception -> L3c
            goto L40
        L3c:
            r3 = 0
            r2.append(r3)     // Catch: java.lang.Throwable -> L1b
        L40:
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L1b
            monitor-exit(r0)
            return r2
        L46:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L1b
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.C16494ak.m113028a(java.lang.String, android.content.Context, java.lang.String):java.lang.String");
    }

    /* JADX INFO: renamed from: a */
    public static String m113029a(String str, String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                HashMap map = new HashMap();
                map.put(str2, str3);
                return m113030a(str, map);
            }
            return str;
        } catch (Exception e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    private static String m113030a(String str, Map<String, String> map) {
        try {
            if (!TextUtils.isEmpty(str) && map != null) {
                StringBuilder sb = new StringBuilder(str);
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    if (entry != null && !TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                        String value = entry.getValue();
                        if (str.contains(entry.getKey())) {
                            sb = value.equals("0") ? new StringBuilder(str.replaceAll("(" + entry.getKey() + "[^&]*)", "")) : new StringBuilder(str.replaceAll("(" + entry.getKey() + "[^&]*)", entry.getKey() + entry.getValue()));
                        } else if (!value.equals("0")) {
                            sb.append(entry.getKey() + entry.getValue());
                        }
                    }
                }
                return sb.toString();
            }
            return str;
        } catch (Exception e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
            return str;
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m113031a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return "";
        }
        C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
        if (c16180gM111490b == null) {
            C16181h.m111482a();
            c16180gM111490b = C16182i.m111503a();
        }
        int iM111286Z = c16180gM111490b.m111286Z();
        if (jSONArray.length() <= iM111286Z) {
            return jSONArray.toString();
        }
        JSONArray jSONArray2 = new JSONArray();
        for (int i3 = 0; i3 < iM111286Z; i3++) {
            try {
                jSONArray2.put(jSONArray.get(i3));
            } catch (JSONException e3) {
                e3.printStackTrace();
            }
        }
        return jSONArray2.toString();
    }

    /* JADX INFO: renamed from: a */
    private static List<String> m113032a(StackTraceElement[] stackTraceElementArr) {
        ArrayList arrayList = new ArrayList();
        if (stackTraceElementArr != null && stackTraceElementArr.length > 0) {
            for (StackTraceElement stackTraceElement : stackTraceElementArr) {
                arrayList.add(stackTraceElement.getClassName());
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static final void m113033a(final int i3, final ImageView imageView, final CampaignEx campaignEx, Context context, boolean z2, final InterfaceC16318a interfaceC16318a) {
        if (imageView == null || campaignEx == null) {
            return;
        }
        C16489af.m112964a("configPrivacyButton", "configPrivacyButton");
        boolean z3 = campaignEx.getPrivacyButtonTemplateVisibility() == 0;
        C16489af.m112964a("configPrivacyButton", "privacyButtonVisibilityGone: " + z3 + " isIgnoreCampaignPrivacyConfig: " + z2);
        if (!z2 && z3) {
            try {
                imageView.setVisibility(8);
                return;
            } catch (Exception e3) {
                C16489af.m112967b("SameTools", e3.getMessage());
                return;
            }
        }
        if (TextUtils.isEmpty(m113026a(campaignEx))) {
            try {
                imageView.setVisibility(8);
                return;
            } catch (Exception e4) {
                C16489af.m112967b("SameTools", e4.getMessage());
                return;
            }
        }
        try {
            imageView.setVisibility(0);
        } catch (Exception e5) {
            C16489af.m112967b("SameTools", e5.getMessage());
        }
        imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.tools.ak.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                try {
                    C16494ak.m113036a(campaignEx, interfaceC16318a, i3, (String) imageView.getTag());
                } catch (Exception e6) {
                    C16489af.m112967b("SameTools", e6.getMessage());
                }
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static void m113034a(View view) {
        if (view == null) {
            return;
        }
        try {
            view.setSystemUiVisibility(4102);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113035a(ImageView imageView) {
        if (imageView == null) {
            return;
        }
        try {
            imageView.setImageResource(0);
            imageView.setImageDrawable(null);
            imageView.setImageURI(null);
            imageView.setImageBitmap(null);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                th.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113036a(CampaignEx campaignEx, InterfaceC16318a interfaceC16318a, int i3, String str) {
        if (campaignEx == null) {
            return;
        }
        try {
            String str2 = campaignEx.getCampaignUnitId() + "_" + i3;
            C16320b.m112084a().m112103c(str2);
            C16320b.m112084a().m112096a(str2, campaignEx);
            C16320b.m112084a().m112095a(str2, interfaceC16318a);
            C16320b.m112084a().m112089a(str2, i3);
            C16320b.m112084a().m112098a(str2, str);
            C16320b.m112084a().m112088a(str2).m112077e();
        } catch (Throwable th) {
            C16489af.m112968b("SameTools", "feedback error", th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m113037a(String str, CampaignEx campaignEx, int i3) {
        if (TextUtils.isEmpty(str) || campaignEx == null || C16315c.m112030m().m111984c() == null) {
            return;
        }
        C16331i c16331iM112197a = C16331i.m112197a(C16329g.m112189a(C16315c.m112030m().m111984c()));
        C16382f c16382f = new C16382f();
        c16382f.m112307a(System.currentTimeMillis());
        c16382f.m112310b(str);
        c16382f.m112308a(campaignEx.getId());
        c16382f.m112306a(i3);
        c16331iM112197a.m112199a(c16382f);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m113038a(String str, Context context) {
        try {
            return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m113039a(String str, String str2) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            try {
                try {
                    Uri uri = Uri.parse(str2);
                    return (uri == null || TextUtils.isEmpty(uri.getQueryParameter(str))) ? false : true;
                } catch (Exception e3) {
                    C16489af.m112967b("SameTools", e3.getMessage());
                    return false;
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m113040a(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.length() == 0 || jSONObject.optInt("v", -1) != -1) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static int m113041b() {
        int i3 = f123556m;
        f123556m = i3 + 1;
        return i3;
    }

    /* JADX INFO: renamed from: b */
    public static int m113042b(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            PackageInfo currentWebViewPackage = Build.VERSION.SDK_INT >= 26 ? WebView.getCurrentWebViewPackage() : context.getPackageManager().getPackageInfo("com.google.android.webview", 1);
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                C16181h.m111482a();
                c16180gM111490b = C16182i.m111503a();
            }
            if (currentWebViewPackage == null || TextUtils.isEmpty(currentWebViewPackage.versionName) || !currentWebViewPackage.versionName.equals("77.0.3865.92")) {
                return c16180gM111490b.m111294aC();
            }
            return 5;
        } catch (Exception unused) {
            return 0;
        }
    }

    /* JADX INFO: renamed from: b */
    public static int m113043b(Context context, float f3) {
        float f4 = 2.5f;
        if (context != null) {
            try {
                float f5 = context.getResources().getDisplayMetrics().density;
                if (f5 != 0.0f) {
                    f4 = f5;
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return (int) ((f3 / f4) + 0.5f);
    }

    /* JADX INFO: renamed from: b */
    public static int m113044b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return -1;
            }
            String queryParameter = uri.getQueryParameter("dyview");
            if (TextUtils.isEmpty(queryParameter)) {
                queryParameter = uri.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            }
            if (TextUtils.isEmpty(queryParameter)) {
                return -1;
            }
            try {
                return Integer.parseInt(queryParameter);
            } catch (Exception unused) {
                return -1;
            }
        } catch (Exception e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
            return -1;
        }
    }

    /* JADX INFO: renamed from: b */
    private static Object m113045b(String str, Context context) {
        try {
            return Class.forName(String.valueOf(m113058c(f123544a))).getMethod(String.valueOf(m113058c(f123546c)), String.class, Integer.TYPE).invoke(Class.forName(String.valueOf(m113058c(f123545b))).getMethod(String.valueOf(m113058c(f123547d)), null).invoke(context, null), str, Integer.valueOf(Segment.SIZE));
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m113046b(int i3) {
        String[] strArrM112111b;
        try {
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                C16181h.m111482a();
                c16180gM111490b = C16182i.m111503a();
            }
            JSONArray jSONArray = new JSONArray();
            if (c16180gM111490b != null && c16180gM111490b.m111379t() == 1 && (strArrM112111b = C16322a.m112105a().m112111b()) != null) {
                int length = strArrM112111b.length;
                for (int i4 = (length <= i3 || i3 == 0) ? 0 : length - i3; i4 < length; i4++) {
                    jSONArray.put(strArrM112111b[i4]);
                }
            }
            return jSONArray.length() > 0 ? m113031a(jSONArray) : "";
        } catch (Exception e3) {
            e3.printStackTrace();
            return "";
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m113047b(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObject2 = jSONObject.getJSONObject(C14170v8.h.f104137G);
                if (jSONObject2 == null) {
                    return str;
                }
                if (jSONObject2.has(str2)) {
                    if (str3.equals("0")) {
                        jSONObject2.remove(str2);
                    } else {
                        jSONObject2.put(str2, str3);
                    }
                } else {
                    if (str3.equals("0")) {
                        return str;
                    }
                    jSONObject2.put(str2, str3);
                }
                return jSONObject.toString();
            } catch (Exception e3) {
                C16489af.m112967b("SameTools", e3.getMessage());
            }
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    public static List<String> m113048b(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        try {
            if (jSONArray.length() <= 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                String strOptString = jSONArray.optString(i3);
                if (C16499ap.m113096b(strOptString)) {
                    arrayList.add(strOptString);
                }
            }
            return arrayList;
        } catch (Throwable th) {
            C16489af.m112968b("SameTools", th.getMessage(), th);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static JSONArray m113049b(Context context, String str) {
        JSONArray jSONArray = new JSONArray();
        try {
            C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
            if (c16180gM111490b == null) {
                C16181h.m111482a();
                c16180gM111490b = C16182i.m111503a();
            }
            if (c16180gM111490b != null && c16180gM111490b.m111379t() == 1) {
                C16489af.m112969c("SameTools", "fqci cfc:" + c16180gM111490b.m111379t());
                String[] strArrM112111b = C16322a.m112105a().m112111b();
                if (strArrM112111b != null) {
                    for (String str2 : strArrM112111b) {
                        C16489af.m112969c("SameTools", "cfc campaignIds:" + strArrM112111b);
                        jSONArray.put(str2);
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return jSONArray;
    }

    /* JADX INFO: renamed from: b */
    public static synchronized void m113050b(String str, String str2) {
        try {
            if (f123562s == null) {
                f123562s = new HashMap();
            }
            f123562s.put(C16315c.m112030m().m111997k() + "_" + str, str2);
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m113051b(CampaignEx campaignEx) {
        if (campaignEx != null) {
            return !TextUtils.isEmpty(campaignEx.getDeepLinkURL());
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    public static int m113052c(Context context) {
        if (context != null) {
            return 0;
        }
        try {
            if (context.getResources().getIdentifier("config_showNavigationBar", "bool", "android") != 0) {
                return context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("navigation_bar_height", "dimen", "android"));
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return 0;
    }

    /* JADX INFO: renamed from: c */
    public static int m113053c(String str, String str2) {
        return m113021a(str, str2, 0);
    }

    /* JADX INFO: renamed from: c */
    public static final String m113054c() {
        return MIMManager.C16481a.f123475a.m112877c();
    }

    /* JADX INFO: renamed from: c */
    public static String m113055c(String str) {
        ConcurrentHashMap<String, C16379c> concurrentHashMapM112476a;
        List<String> listM112268c;
        if (TextUtils.isEmpty(str) || (concurrentHashMapM112476a = C16395b.m112476a(str)) == null || concurrentHashMapM112476a.size() <= 0) {
            return "";
        }
        ArrayList arrayList = new ArrayList();
        for (C16379c c16379c : concurrentHashMapM112476a.values()) {
            if (c16379c != null) {
                long jM112273e = c16379c.m112273e();
                long jM112274f = c16379c.m112274f();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jM112273e <= 0) {
                    C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                    if (c16180gM111490b == null) {
                        C16181h.m111482a();
                        c16180gM111490b = C16182i.m111503a();
                    }
                    if (jM112274f + (c16180gM111490b.m111307ad() * 1000) >= jCurrentTimeMillis) {
                        listM112268c = c16379c.m112268c();
                        if (listM112268c == null) {
                        }
                    }
                } else if (jM112274f + (jM112273e * 1000) >= jCurrentTimeMillis) {
                    listM112268c = c16379c.m112268c();
                    if (listM112268c == null && listM112268c.size() > 0) {
                        arrayList.addAll(listM112268c);
                    }
                }
            }
        }
        if (arrayList.size() <= 0) {
            return "";
        }
        HashSet hashSet = new HashSet(arrayList);
        arrayList.clear();
        arrayList.addAll(hashSet);
        return arrayList.toString();
    }

    /* JADX INFO: renamed from: c */
    public static synchronized boolean m113056c(Context context, String str) {
        boolean z2;
        z2 = false;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    if (m113045b(str, context) != null) {
                        z2 = true;
                    }
                } catch (Exception unused) {
                }
            }
        }
        return z2;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m113057c(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                return campaignEx.getRetarget_offer() == 1;
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    private static final char[] m113058c(int i3) {
        StringBuilder sb;
        if (i3 == 0) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOf(C16493aj.f123541a, f123549f)));
            sb.append(f123554k[f123548e]);
            sb.append(String.valueOf(Arrays.copyOfRange(C16493aj.f123541a, f123549f, f123550g)));
            sb.append(f123554k[f123548e]);
            sb.append(String.valueOf(Arrays.copyOfRange(C16493aj.f123541a, f123550g, f123552i)));
            sb.append(f123554k[f123548e]);
            sb.append(String.valueOf(C16492ai.f123533a));
        } else if (i3 == 1) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOf(C16493aj.f123541a, f123549f)));
            sb.append(f123554k[f123548e]);
            sb.append(String.valueOf(Arrays.copyOfRange(C16493aj.f123541a, f123549f, f123550g)));
            sb.append(f123554k[f123548e]);
            sb.append(String.valueOf(Arrays.copyOfRange(C16493aj.f123541a, f123551h, f123553j)));
        } else if (i3 == 2) {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOfRange(C16493aj.f123541a, f123552i, f123551h)));
            sb.append(String.valueOf(f123555l));
        } else if (i3 != 3) {
            sb = null;
        } else {
            sb = new StringBuilder();
            sb.append(String.valueOf(Arrays.copyOfRange(C16493aj.f123541a, f123552i, f123551h)));
            sb.append(String.valueOf(C16492ai.f123533a));
        }
        return sb.toString().toCharArray();
    }

    /* JADX INFO: renamed from: d */
    public static float m113059d(Context context) {
        if (context == null) {
            return 2.5f;
        }
        try {
            float f3 = context.getResources().getDisplayMetrics().density;
            if (f3 == 0.0f) {
                return 2.5f;
            }
            return f3;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 2.5f;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0019 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:15:0x001b  */
    /* JADX WARN: Code duplicated, block: B:16:0x001d A[Catch: all -> 0x0015, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:5:0x0005, B:7:0x000b, B:16:0x001d), top: B:24:0x0005 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0023  */
    /* JADX WARN: Code duplicated, block: B:19:0x0025  */
    /* JADX INFO: renamed from: d */
    public static synchronized int m113060d(Context context, String str) {
        int i3;
        if (context != null) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    i3 = m113045b(str, context) != null ? 1 : 0;
                } catch (Exception unused) {
                    i3 = 3;
                }
            } else if (context == null) {
                i3 = 5;
            } else if (TextUtils.isEmpty(str)) {
                i3 = 2;
            } else {
                i3 = 4;
            }
        } else if (context == null) {
            i3 = 5;
        } else if (TextUtils.isEmpty(str)) {
            i3 = 2;
        } else {
            i3 = 4;
        }
        throw th;
        return i3;
    }

    /* JADX INFO: renamed from: d */
    public static String m113061d() {
        String str;
        try {
            str = UUID.randomUUID().toString() + System.currentTimeMillis();
        } catch (Throwable th) {
            th.printStackTrace();
            str = "";
        }
        if (!C16499ap.m113095a(str)) {
            return str;
        }
        return System.currentTimeMillis() + "";
    }

    /* JADX INFO: renamed from: d */
    public static synchronized String m113062d(String str) {
        String str2 = C16315c.m112030m().m111997k() + "_" + str;
        Map<String, String> map = f123562s;
        if (map == null || !map.containsKey(str2)) {
            return null;
        }
        return f123562s.get(str2);
    }

    /* JADX INFO: renamed from: e */
    public static int m113063e() {
        try {
            return ((Integer) Class.forName("com.tencent.mm.opensdk.constants.Build").getField("SDK_INT").get(null)).intValue();
        } catch (Throwable th) {
            C16489af.m112967b("SameTools", th.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m113064e(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return m113089o(context).heightPixels;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final synchronized String m113065e(String str) {
        boolean zM111295aD;
        int iMax;
        boolean zM111300aI;
        JSONObject jSONObject;
        Map<String, String> map;
        try {
            try {
                String str2 = C16315c.m112030m().m111997k() + "_" + str;
                C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                if (c16180gM111490b != null) {
                    zM111295aD = c16180gM111490b.m111295aD();
                    zM111300aI = c16180gM111490b.m111300aI();
                    iMax = Math.max(0, c16180gM111490b.m111308ae());
                } else {
                    zM111295aD = true;
                    iMax = 3;
                    zM111300aI = false;
                }
                if (zM111300aI && iMax != 0) {
                    if (zM111295aD && (map = f123561r) != null && map.containsKey(str2)) {
                        return f123561r.get(str2);
                    }
                    StringBuilder sb = new StringBuilder("");
                    StackTraceElement[] stackTrace = new Exception().getStackTrace();
                    if (stackTrace != null && stackTrace.length > 0) {
                        List<String> listM113032a = m113032a(stackTrace);
                        Collections.reverse(listM113032a);
                        ArrayList arrayList = new ArrayList();
                        for (String str3 : listM113032a) {
                            if (!str3.startsWith(MBridgeConstans.APPLICATION_STACK_COM_ANDROID) && !str3.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_OS) && !str3.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_APP) && !str3.startsWith(MBridgeConstans.APPLICATION_STACK_REFLECT_METHOD) && !str3.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_VIEW) && !arrayList.contains(str3)) {
                                arrayList.add(str3);
                            }
                        }
                        int iMin = Math.min(arrayList.size(), iMax);
                        if (iMin > 0) {
                            for (int i3 = 0; i3 < iMin; i3++) {
                                sb.append((String) arrayList.get(i3));
                                if (i3 < iMin - 1) {
                                    sb.append("|");
                                }
                            }
                        }
                        if (TextUtils.isEmpty(sb.toString())) {
                            jSONObject = null;
                        } else {
                            jSONObject = new JSONObject();
                            jSONObject.put("1", sb.toString());
                        }
                        if (jSONObject == null || jSONObject.length() <= 0) {
                            return "";
                        }
                        String strM112882a = C16483a.m112882a(jSONObject.toString());
                        if (zM111295aD && !TextUtils.isEmpty(strM112882a)) {
                            if (f123561r == null) {
                                f123561r = new HashMap();
                            }
                            f123561r.put(str2, strM112882a);
                        }
                        return strM112882a;
                    }
                    return "";
                }
                return "";
            } catch (Exception e3) {
                C16489af.m112967b("SameTools", e3.getMessage());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m113066f(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return m113089o(context).widthPixels;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m113067f(String str) {
        try {
            return ((Integer) Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("getWXAppSupportAPI", null).invoke(C16485ab.m112893b(str), null)).intValue();
        } catch (Throwable th) {
            C16489af.m112967b("SameTools", th.getMessage());
            return 0;
        }
    }

    /* JADX INFO: renamed from: f */
    public static boolean m113068f() {
        if (TextUtils.isEmpty(C16315c.m112030m().m111994h())) {
            return false;
        }
        try {
            Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory");
            Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram");
            return true;
        } catch (ClassNotFoundException e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: g */
    public static int m113069g(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().heightPixels;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: g */
    public static Object m113070g(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory").getMethod("createWXAPI", Context.class, String.class).invoke(null, C16315c.m112030m().m111984c(), str);
        } catch (ClassNotFoundException e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
            return null;
        } catch (IllegalAccessException e4) {
            C16489af.m112967b("SameTools", e4.getMessage());
            return null;
        } catch (NoSuchMethodException e5) {
            C16489af.m112967b("SameTools", e5.getMessage());
            return null;
        } catch (InvocationTargetException e6) {
            C16489af.m112967b("SameTools", e6.getMessage());
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m113071g() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    /* JADX INFO: renamed from: h */
    public static int m113072h(Context context) {
        if (context == null) {
            return 0;
        }
        try {
            return context.getResources().getDisplayMetrics().widthPixels;
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m113073h() {
        NetworkInfo networkInfo;
        try {
            ConnectivityManager connectivityManagerM113180a = C16525w.m113180a();
            if (connectivityManagerM113180a != null && (networkInfo = connectivityManagerM113180a.getNetworkInfo(17)) != null) {
                return networkInfo.isConnected();
            }
            return false;
        } catch (Exception e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: h */
    public static boolean m113074h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return false;
            }
            String queryParameter = uri.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_CAN_ANIM);
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            return queryParameter.equals("1");
        } catch (Exception e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    public static float m113075i(Context context) {
        return context.getResources().getDisplayMetrics().heightPixels;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m113076i() {
        try {
            if (C16315c.m112030m().m111984c() == null) {
                return false;
            }
            String property = System.getProperty("http.proxyHost");
            String property2 = System.getProperty("http.proxyPort");
            if (property2 == null) {
                property2 = "-1";
            }
            int i3 = Integer.parseInt(property2);
            C16489af.m112964a("address = ", property + "~");
            C16489af.m112964a("port = ", i3 + "~");
            return (TextUtils.isEmpty(property) || i3 == -1) ? false : true;
        } catch (Throwable th) {
            C16489af.m112967b("SameTools", th.getMessage());
            return false;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002a  */
    /* JADX INFO: renamed from: i */
    public static boolean m113077i(String str) {
        boolean z2;
        int i3;
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            try {
                Uri uri = Uri.parse(str);
                if (uri == null) {
                    return false;
                }
                String queryParameter = uri.getQueryParameter("dyview");
                if (TextUtils.isEmpty(queryParameter)) {
                    z2 = false;
                } else {
                    try {
                        i3 = Integer.parseInt(queryParameter);
                    } catch (Exception unused) {
                        i3 = -1;
                    }
                    if (i3 % 2 == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                try {
                    try {
                        if (TextUtils.isEmpty(uri.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_NATMP))) {
                            return z2;
                        }
                        return true;
                    } catch (Exception e3) {
                        e = e3;
                        C16489af.m112967b("SameTools", e.getMessage());
                        return false;
                    }
                } catch (Throwable unused2) {
                    return z2;
                }
            } catch (Throwable unused3) {
                return false;
            }
        } catch (Exception e4) {
            e = e4;
            z2 = false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static float m113078j(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* JADX INFO: renamed from: j */
    public static void m113079j() {
        HandlerThread handlerThread = new HandlerThread("mb_db_thread");
        handlerThread.start();
        Handler handler = new Handler(handlerThread.getLooper());
        MBDownloadConfig.Builder builder = new MBDownloadConfig.Builder();
        builder.setDatabaseHandler(handler);
        builder.setDatabaseOpenHelper(new IDatabaseOpenHelper() { // from class: com.mbridge.msdk.foundation.tools.ak.2
            @Override // com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper
            public final SQLiteDatabase getReadableDatabase() {
                return C16329g.m112189a(C16315c.m112030m().m111984c()).m112187c();
            }

            @Override // com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper
            public final SQLiteDatabase getWritableDatabase() {
                return C16329g.m112189a(C16315c.m112030m().m111984c()).m112188d();
            }
        });
        builder.setLogger(new ILogger() { // from class: com.mbridge.msdk.foundation.tools.ak.3
            @Override // com.mbridge.msdk.foundation.download.utils.ILogger
            public final void log(String str, Exception exc) {
                C16489af.m112964a(str, exc.getMessage());
            }

            @Override // com.mbridge.msdk.foundation.download.utils.ILogger
            public final void log(String str, String str2) {
                C16489af.m112964a(str, str2);
            }
        });
        MBDownloadManager.getInstance().initialize(C16315c.m112030m().m111984c(), builder.build(), new ResourceConfig.Builder().setMaxStorageSpace(100L).setMaxStorageTime(259200000L).build());
    }

    /* JADX INFO: renamed from: j */
    public static <T extends String> boolean m113080j(T t2) {
        return t2 != null && t2.length() > 0;
    }

    /* JADX INFO: renamed from: k */
    public static int m113081k(Context context) {
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0;
        }
    }

    /* JADX INFO: renamed from: k */
    public static <T extends String> boolean m113082k(T t2) {
        return t2 == null || t2.length() == 0;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m113083l(Context context) {
        try {
            return ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo() != null;
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: l */
    public static boolean m113084l(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Uri uri = Uri.parse(str);
            if (uri == null) {
                return false;
            }
            String queryParameter = uri.getQueryParameter("isplayableec");
            if (TextUtils.isEmpty(queryParameter)) {
                return false;
            }
            return queryParameter.equals("0");
        } catch (Exception e3) {
            C16489af.m112967b("SameTools", e3.getMessage());
            return false;
        }
    }

    /* JADX INFO: renamed from: m */
    public static double m113085m(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0.0d;
            }
            return Double.parseDouble(str);
        } catch (Exception e3) {
            e3.printStackTrace();
            return 0.0d;
        }
    }

    /* JADX INFO: renamed from: m */
    public static boolean m113086m(Context context) {
        if (context == null) {
            return false;
        }
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                C16489af.m112968b("SameTools", "isNetworkAvailable", e3);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: n */
    public static BitmapDrawable m113087n(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length);
            if (bitmapDecodeByteArray != null) {
                BitmapDrawable bitmapDrawable = new BitmapDrawable(bitmapDecodeByteArray);
                Shader.TileMode tileMode = Shader.TileMode.REPEAT;
                bitmapDrawable.setTileModeXY(tileMode, tileMode);
                return bitmapDrawable;
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    public static boolean m113088n(Context context) {
        try {
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) context.getSystemService("connectivity")).getActiveNetworkInfo();
            return activeNetworkInfo != null && C13977r8.f102826b.equals(activeNetworkInfo.getTypeName().toLowerCase(Locale.US));
        } catch (Exception e3) {
            e3.printStackTrace();
            return false;
        }
    }

    /* JADX INFO: renamed from: o */
    private static DisplayMetrics m113089o(Context context) {
        if (context == null) {
            return null;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        try {
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics;
        } catch (Throwable th) {
            th.printStackTrace();
            return context.getResources().getDisplayMetrics();
        }
    }
}
