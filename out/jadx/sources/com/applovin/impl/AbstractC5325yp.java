package com.applovin.impl;

import android.R;
import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.WindowManager;
import android.webkit.WebView;
import android.widget.Toast;
import com.applovin.impl.sdk.AppLovinAdBase;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;
import com.applovin.impl.sdk.p038ad.AbstractC4963b;
import com.applovin.impl.sdk.p038ad.AppLovinAdImpl;
import com.applovin.impl.sdk.p038ad.C4965c;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAd;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.mediation.MaxError;
import com.applovin.mediation.MaxNetworkResponseInfo;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinSdkSettings;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.AppLovinWebViewActivity;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.NetworkInterface;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.applovin.impl.yp */
/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractC5325yp {

    /* JADX INFO: renamed from: a */
    private static final int[] f60708a = {60, 60, 24, 7, 4, 12};

    /* JADX INFO: renamed from: b */
    private static final String[] f60709b = {" second", " minute", " hour", " day", " week", " month"};

    /* JADX INFO: renamed from: c */
    private static final String[] f60710c = {"s", "m", "h", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "w", "mth"};

    /* JADX INFO: renamed from: d */
    private static final DecimalFormat f60711d = new DecimalFormat();

    /* JADX INFO: renamed from: e */
    private static final Random f60712e = new Random();

    /* JADX INFO: renamed from: f */
    private static Boolean f60713f;

    /* JADX INFO: renamed from: g */
    private static Boolean f60714g;

    /* JADX INFO: renamed from: h */
    private static String f60715h;

    /* JADX INFO: renamed from: i */
    private static Boolean f60716i;

    /* JADX INFO: renamed from: com.applovin.impl.yp$a */
    /* JADX INFO: loaded from: classes3.dex */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.compareToIgnoreCase(str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public static double m54191a(long j3) {
        return j3 / 1024.0d;
    }

    /* JADX INFO: renamed from: a */
    public static double m54192a(String str, double d3) {
        try {
            return Double.parseDouble(str);
        } catch (Throwable th) {
            C5030n.m52220c("Utils", "Failed to parse double from String: " + str, th);
            return d3;
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m54193a(int i3) {
        return m54194a(i3, 95);
    }

    /* JADX INFO: renamed from: a */
    public static int m54194a(int i3, int i4) {
        return (i3 < 0 || i3 > 100) ? i4 : i3;
    }

    /* JADX INFO: renamed from: a */
    public static int m54195a(Context context) {
        AbstractC5340z3.m54350d();
        return Settings.System.getInt(context.getContentResolver(), "always_finish_activities", 0);
    }

    /* JADX INFO: renamed from: a */
    public static int m54196a(String str, String str2) {
        String digitsOnlyVersionString = StringUtils.toDigitsOnlyVersionString(str);
        String digitsOnlyVersionString2 = StringUtils.toDigitsOnlyVersionString(str2);
        try {
            String[] strArrSplit = digitsOnlyVersionString.split("\\.");
            String[] strArrSplit2 = digitsOnlyVersionString2.split("\\.");
            int iMax = Math.max(strArrSplit.length, strArrSplit2.length);
            for (int i3 = 0; i3 < iMax; i3++) {
                String str3 = StringUtils.isValidString(strArrSplit[i3]) ? strArrSplit[i3] : "0";
                String str4 = StringUtils.isValidString(strArrSplit2[i3]) ? strArrSplit2[i3] : "0";
                int i4 = Integer.parseInt(str3);
                int i5 = Integer.parseInt(str4);
                if (i4 < i5) {
                    return -1;
                }
                if (i4 > i5) {
                    return 1;
                }
            }
            return 0;
        } catch (Throwable th) {
            C5030n.m52220c("Utils", "Failed to process version string.", th);
            return 0;
        }
    }

    /* JADX INFO: renamed from: a */
    private static long m54197a(float f3) {
        return Math.round(f3);
    }

    /* JADX INFO: renamed from: a */
    public static long m54198a(C5018j c5018j) {
        long jLongValue = ((Long) c5018j.m52027a(C5097sj.f59076v5)).longValue();
        long jLongValue2 = ((Long) c5018j.m52027a(C5097sj.f59084w5)).longValue();
        long jCurrentTimeMillis = System.currentTimeMillis();
        return (jLongValue <= 0 || jLongValue2 <= 0) ? jCurrentTimeMillis : jCurrentTimeMillis + (jLongValue - jLongValue2);
    }

    /* JADX INFO: renamed from: a */
    public static long m54199a(byte[] bArr, int i3) {
        int i4 = i3 + 8;
        if (bArr.length < i4) {
            throw new IllegalArgumentException("byte array must be at least 8 bytes long");
        }
        long j3 = 0;
        while (i3 < i4) {
            j3 |= (((long) bArr[i3]) & 255) << (i3 * 8);
            i3++;
        }
        return j3;
    }

    /* JADX INFO: renamed from: a */
    public static ActivityManager.MemoryInfo m54200a(ActivityManager activityManager) {
        if (activityManager == null) {
            return null;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        try {
            activityManager.getMemoryInfo(memoryInfo);
            return memoryInfo;
        } catch (Throwable th) {
            C5030n.m52218b("Utils", "Unable to collect memory info.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static WebView m54201a(Context context, String str, boolean z2) {
        try {
            WebView webView = new WebView(context);
            if (z2) {
                webView.setWebViewClient(new C4834pi());
            }
            return webView;
        } catch (Throwable th) {
            C5030n.m52220c("Utils", "Failed to initialize WebView for " + str + ".", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public static C4420h0 m54202a(JSONObject jSONObject, C5018j c5018j) {
        return C4420h0.m48365a(AppLovinAdSize.fromString(JsonUtils.getString(jSONObject, "ad_size", null)), AppLovinAdType.fromString(JsonUtils.getString(jSONObject, "ad_type", null)), JsonUtils.getString(jSONObject, "zone_id", null), true, JsonUtils.getBoolean(jSONObject, "is_direct_sold", Boolean.FALSE).booleanValue());
    }

    /* JADX INFO: renamed from: a */
    public static AppLovinAd m54203a(AppLovinAd appLovinAd, C5018j c5018j) {
        if (!(appLovinAd instanceof C4965c)) {
            return appLovinAd;
        }
        C4965c c4965c = (C4965c) appLovinAd;
        AppLovinAd appLovinAdDequeueAd = c5018j.m52067j().dequeueAd(c4965c.getAdZone());
        c5018j.m52003I();
        if (C5030n.m52216a()) {
            c5018j.m52003I().m52227a("Utils", "Dequeued ad for dummy ad: " + appLovinAdDequeueAd);
        }
        if (appLovinAdDequeueAd == null) {
            return c4965c.m51808f();
        }
        c4965c.m51806a(appLovinAdDequeueAd);
        ((AppLovinAdImpl) appLovinAdDequeueAd).setDummyAd(c4965c);
        return appLovinAdDequeueAd;
    }

    /* JADX INFO: renamed from: a */
    public static String m54204a(int i3, Context context, C5018j c5018j) {
        if (i3 == 0) {
            return "";
        }
        try {
            InputStream inputStreamOpenRawResource = context.getResources().openRawResource(i3);
            try {
                byte[] bArr = new byte[inputStreamOpenRawResource.available()];
                inputStreamOpenRawResource.read(bArr);
                return new String(bArr);
            } catch (IOException e3) {
                if (c5018j != null) {
                    c5018j.m52003I();
                    if (C5030n.m52216a()) {
                        c5018j.m52003I().m52228a("Utils", "Opening raw resource file threw exception", e3);
                    }
                }
                return "";
            } finally {
                m54223a(inputStreamOpenRawResource, c5018j);
            }
        } catch (Throwable th) {
            if (c5018j != null) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("Utils", "Failed to retrieve resource " + i3, th);
                }
            }
            return "";
        }
    }

    /* JADX INFO: renamed from: a */
    public static String m54205a(long j3, boolean z2) {
        String[] strArr = z2 ? f60709b : f60710c;
        long jCurrentTimeMillis = (System.currentTimeMillis() - j3) / 1000;
        for (int i3 = 0; i3 < strArr.length; i3++) {
            long j4 = f60708a[i3];
            if (jCurrentTimeMillis < j4) {
                if (jCurrentTimeMillis <= 0) {
                    return z2 ? "just now" : "now";
                }
                return String.format("%d%s%s%s", Long.valueOf(jCurrentTimeMillis), strArr[i3], (!z2 || jCurrentTimeMillis <= 1) ? "" : "s", z2 ? " ago" : "");
            }
            jCurrentTimeMillis /= j4;
        }
        return z2 ? "just now" : "now";
    }

    /* JADX INFO: renamed from: a */
    public static String m54206a(Uri uri, String str, C5018j c5018j) {
        List listM52049c = c5018j.m52049c(C5097sj.f58766G0);
        String lastPathSegment = uri.getLastPathSegment();
        if (listM52049c.contains(lastPathSegment)) {
            return lastPathSegment;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = uri.getQueryParameterNames().iterator();
        while (it.hasNext()) {
            String queryParameter = uri.getQueryParameter(it.next());
            if (StringUtils.isValidString(queryParameter)) {
                arrayList.add(queryParameter);
            }
        }
        arrayList.addAll(uri.getPathSegments());
        String strEncodeUriString = StringUtils.encodeUriString(TextUtils.join("_", arrayList));
        Integer num = (Integer) c5018j.m52027a(C5097sj.f58773H0);
        int length = StringUtils.emptyIfNull(strEncodeUriString).length() + StringUtils.emptyIfNull(str).length();
        if (length > num.intValue() && StringUtils.isValidString(strEncodeUriString)) {
            strEncodeUriString = strEncodeUriString.substring(length - num.intValue());
        }
        if (!StringUtils.isValidString(strEncodeUriString) || !StringUtils.isValidString(str)) {
            return strEncodeUriString;
        }
        return str + strEncodeUriString;
    }

    /* JADX INFO: renamed from: a */
    public static String m54207a(C4759nh c4759nh) {
        if (c4759nh == null) {
            return "Unknown error";
        }
        Throwable cause = c4759nh.getCause();
        String message = cause != null ? cause.getMessage() : "Unknown";
        return "Code: " + c4759nh.f56940a + ", Name: " + c4759nh.m50276a() + ", Message: " + c4759nh.getMessage() + ", Cause Class: " + (cause != null ? cause.getClass().getName() : "") + ", Cause Message: " + message;
    }

    /* JADX INFO: renamed from: a */
    public static String m54208a(AppLovinSdkSettings appLovinSdkSettings) {
        String strEmptyIfNull = StringUtils.emptyIfNull(appLovinSdkSettings.getExtraParameters().get("applovin_unity_metadata"));
        if (TextUtils.isEmpty(strEmptyIfNull)) {
            return null;
        }
        Map<String, String> mapTryToStringMap = JsonUtils.tryToStringMap(JsonUtils.jsonObjectFromJsonString(strEmptyIfNull, new JSONObject()));
        if (CollectionUtils.isEmpty(mapTryToStringMap)) {
            return null;
        }
        return mapTryToStringMap.get("UnityVersion");
    }

    /* JADX INFO: renamed from: a */
    public static String m54209a(Object obj) {
        if (obj instanceof AbstractC4360fe) {
            return ((AbstractC4360fe) obj).m47982R();
        }
        if (AbstractC5351ze.m54463a(obj)) {
            return ((AbstractC4963b) obj).m51704I();
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public static String m54210a(Map map, boolean z2) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        if (z2) {
            TreeMap treeMap = new TreeMap(new a());
            treeMap.putAll(map);
            map = treeMap;
        }
        for (Map.Entry entry : map.entrySet()) {
            if (sb.length() > 0) {
                sb.append(C14170v8.i.f104244c);
            }
            Object value = entry.getValue();
            if (value instanceof String) {
                String str = (String) value;
                if (str.contains(C14170v8.i.f104244c)) {
                    value = str.replace(C14170v8.i.f104244c, "%26");
                }
            }
            sb.append(entry.getKey());
            sb.append(C13832nb.f102278T);
            sb.append(value);
        }
        return sb.toString();
    }

    /* JADX INFO: renamed from: a */
    public static Field m54211a(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Class superclass = cls.getSuperclass();
            if (superclass == null) {
                return null;
            }
            return m54211a(superclass, str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static List m54212a(JSONObject jSONObject, String str, String str2, C5018j c5018j) {
        return m54213a(jSONObject, str, null, str2, null, false, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static List m54213a(JSONObject jSONObject, String str, Map map, String str2, Map map2, boolean z2, C5018j c5018j) {
        if (map == null) {
            map = new HashMap(1);
        }
        Map map3 = map;
        map3.put("{CLCODE}", str);
        return m54214a(jSONObject, map3, str2, map2, z2, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static List m54214a(JSONObject jSONObject, Map map, String str, Map map2, boolean z2, C5018j c5018j) {
        ArrayList arrayList = new ArrayList(jSONObject.length() + 1);
        if (StringUtils.isValidString(str)) {
            arrayList.add(new C4932s(str, null, map2, z2));
        }
        if (jSONObject.length() <= 0) {
            return arrayList;
        }
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            try {
                String next = itKeys.next();
                if (!TextUtils.isEmpty(next)) {
                    String strOptString = jSONObject.optString(next);
                    String strReplace = StringUtils.replace(next, map);
                    if (AppLovinSdkUtils.isValidString(strOptString)) {
                        strOptString = StringUtils.replace(strOptString, map);
                    }
                    arrayList.add(new C4932s(strReplace, strOptString, map2, z2));
                }
            } catch (Throwable th) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("Utils", "Failed to create and add postback url.", th);
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static List m54215a(boolean z2, AbstractC4963b abstractC4963b, C5018j c5018j, Context context) {
        boolean z3;
        if (abstractC4963b instanceof C4186aq) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = new ArrayList(abstractC4963b.m51767i()).iterator();
        while (true) {
            z3 = false;
            if (!it.hasNext()) {
                break;
            }
            Uri uri = (Uri) it.next();
            boolean zM52191c = c5018j.m51994A().m52191c(uri.getLastPathSegment(), context);
            if (((Boolean) c5018j.m52027a(C5097sj.f58778H5)).booleanValue() && m54246b(uri.getPath()) == 0) {
                z3 = true;
            }
            if (!zM52191c || z3) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52230b("Utils", "Cached HTML asset missing: " + uri);
                }
                arrayList.add(uri);
            }
        }
        Uri uriMo46271u0 = abstractC4963b.mo46271u0();
        if (z2 && uriMo46271u0 != null) {
            boolean zM52191c2 = c5018j.m51994A().m52191c(uriMo46271u0.getLastPathSegment(), context);
            if (((Boolean) c5018j.m52027a(C5097sj.f58778H5)).booleanValue() && m54246b(uriMo46271u0.getPath()) == 0) {
                z3 = true;
            }
            if (!zM52191c2 || z3) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52230b("Utils", "Cached video missing: " + uriMo46271u0);
                }
                arrayList.add(uriMo46271u0);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: a */
    public static Map m54216a(Map map) {
        HashMap map2 = new HashMap();
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                map2.put((String) entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public static Map m54217a(Map map, C5018j c5018j) {
        Map map2 = CollectionUtils.map(map);
        for (String str : map2.keySet()) {
            String str2 = (String) map2.get(str);
            if (str2 != null) {
                map2.put(str, StringUtils.encodeUriString(str2));
            }
        }
        return map2;
    }

    /* JADX INFO: renamed from: a */
    public static void m54218a() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m54219a(Context context, String str) {
        Toast toastMakeText = Toast.makeText(context, str, 0);
        toastMakeText.setMargin(0.0f, 0.1f);
        toastMakeText.show();
    }

    /* JADX INFO: renamed from: a */
    public static void m54220a(Uri uri, Activity activity, C5018j c5018j) {
        if (activity == null) {
            activity = c5018j.m52072m0();
        }
        Intent intent = new Intent(activity, (Class<?>) AppLovinWebViewActivity.class);
        intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_SDK_KEY, c5018j.m52043a0());
        intent.putExtra(AppLovinWebViewActivity.INTENT_EXTRA_KEY_LOAD_URL, uri.toString());
        activity.startActivity(intent);
    }

    /* JADX INFO: renamed from: a */
    public static void m54221a(C5018j c5018j, String str) {
        String strM52043a0 = c5018j.m52043a0();
        if (((Boolean) c5018j.m52027a(C5097sj.f58736C)).booleanValue()) {
            if (strM52043a0 == null || strM52043a0.length() != 86) {
                m54230a(TextUtils.isEmpty(strM52043a0) ? "Empty SDK key" : "Invalid SDK key length", str, c5018j);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m54222a(MaxError maxError, String str, Context context) {
        StringBuilder sb = new StringBuilder();
        if (maxError.getCode() == -5001) {
            for (MaxNetworkResponseInfo maxNetworkResponseInfo : maxError.getWaterfall().getNetworkResponses()) {
                MaxError error = maxNetworkResponseInfo.getError();
                String name = maxNetworkResponseInfo.getMediatedNetwork().getName();
                sb.append("\nFailed to load " + str + " from " + name + ":\n");
                sb.append("\nMAX Error " + error.getCode() + ": " + error.getMessage() + "\n");
                sb.append("\n" + name + " Error " + error.getMediatedNetworkErrorCode() + ": " + error.getMediatedNetworkErrorMessage() + "\n\n");
            }
        } else {
            sb.append("Failed to load " + str + " with error " + maxError.getCode() + ": " + maxError.getMessage());
        }
        m54229a("", sb.toString(), context);
    }

    /* JADX INFO: renamed from: a */
    public static void m54223a(Closeable closeable, C5018j c5018j) {
        if (closeable == null) {
            return;
        }
        try {
            closeable.close();
        } catch (Throwable th) {
            if (c5018j != null) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("Utils", "Unable to close stream: " + closeable, th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m54224a(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(1);
        thread.start();
    }

    /* JADX INFO: renamed from: a */
    public static void m54225a(final String str, final Context context) {
        AppLovinSdkUtils.runOnUiThread(new Runnable() { // from class: com.applovin.impl.u90
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC5325yp.m54219a(context, str);
            }
        });
    }

    /* JADX INFO: renamed from: a */
    private static void m54226a(String str, AppLovinAdBase appLovinAdBase, String str2, C5018j c5018j) {
        StringBuilder sb = new StringBuilder();
        sb.append("sdkKey=");
        sb.append(c5018j.m52043a0());
        if (appLovinAdBase != null) {
            sb.append(",adSdkKey=");
            sb.append(appLovinAdBase.getSdk().m52043a0());
        }
        HashMap map = new HashMap();
        CollectionUtils.putStringIfValid("details", sb.toString(), map);
        CollectionUtils.putStringIfValid("error_message", str, map);
        c5018j.m51997D().m49510a(C4540ka.f55754V, str2, (Map) map);
    }

    /* JADX INFO: renamed from: a */
    public static void m54227a(String str, MaxAd maxAd, Context context) {
        Toast.makeText(context, maxAd.getFormat().getLabel() + ": " + str, 1).show();
    }

    /* JADX INFO: renamed from: a */
    public static void m54228a(String str, MaxAdFormat maxAdFormat, JSONObject jSONObject, C5018j c5018j) {
        if (jSONObject.has("no_fill_reason")) {
            Object object = JsonUtils.getObject(jSONObject, "no_fill_reason", new Object());
            StringBuilder sb = new StringBuilder();
            sb.append("\n**************************************************\nNO FILL received:\n..ID: \"");
            sb.append(str);
            sb.append("\"\n..FORMAT: \"");
            sb.append(maxAdFormat != null ? maxAdFormat.getLabel() : "None");
            sb.append("\"\n..SDK KEY: \"");
            sb.append(c5018j.m52043a0());
            sb.append("\"\n..PACKAGE NAME: \"");
            sb.append(C5018j.m51984m().getPackageName());
            sb.append("\"\n..Reason: ");
            sb.append(object);
            sb.append("\n**************************************************\n");
            String string = sb.toString();
            c5018j.m52003I();
            if (C5030n.m52216a()) {
                c5018j.m52003I().m52230b("AppLovinSdk", string);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m54229a(String str, String str2, Context context) {
        new AlertDialog.Builder(context).setTitle(str).setMessage(str2).setNegativeButton(R.string.ok, (DialogInterface.OnClickListener) null).create().show();
    }

    /* JADX INFO: renamed from: a */
    private static void m54230a(String str, String str2, C5018j c5018j) {
        m54226a(str, (AppLovinAdBase) null, str2, c5018j);
    }

    /* JADX INFO: renamed from: a */
    public static void m54231a(String str, String str2, Map map) {
        if (map.containsKey(str)) {
            map.put(str2, map.get(str));
            map.remove(str);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m54232a(HttpURLConnection httpURLConnection, C5018j c5018j) {
        if (httpURLConnection == null) {
            return;
        }
        try {
            httpURLConnection.disconnect();
        } catch (Throwable th) {
            if (c5018j != null) {
                c5018j.m52003I();
                if (C5030n.m52216a()) {
                    c5018j.m52003I().m52228a("Utils", "Unable to disconnect connection: " + httpURLConnection, th);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54233a(double d3) {
        if (d3 >= 100.0d) {
            return true;
        }
        return d3 > 0.0d && ((double) f60712e.nextFloat()) < d3 / 100.0d;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54234a(long j3, long j4) {
        return (j3 & j4) != 0;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54235a(C5097sj c5097sj, C5018j c5018j) {
        String str = c5018j.m52058f0().getExtraParameters().get("enable_black_screen_fixes");
        return StringUtils.isValidString(str) ? Boolean.parseBoolean(str) : ((Boolean) c5018j.m52027a(c5097sj)).booleanValue();
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54236a(MaxAdFormat maxAdFormat, MaxAdFormat maxAdFormat2) {
        return (maxAdFormat == null || maxAdFormat2 == null || (maxAdFormat != maxAdFormat2 && ((!maxAdFormat.isAdViewAd() || !maxAdFormat2.isAdViewAd()) && (!maxAdFormat.isFullscreenAd() || !maxAdFormat2.isFullscreenAd())))) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54237a(AppLovinAdSize appLovinAdSize) {
        return appLovinAdSize == AppLovinAdSize.BANNER || appLovinAdSize == AppLovinAdSize.MREC || appLovinAdSize == AppLovinAdSize.LEADER;
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54238a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            Class.forName(str);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54239a(String str, C5018j c5018j) {
        if (str == null) {
            return false;
        }
        return StringUtils.containsAtLeastOneSubstring(str, c5018j.m52049c(C5097sj.f59087x0));
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54240a(String str, List list) {
        return StringUtils.startsWithAtLeastOnePrefix(str, list);
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54241a(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (m54238a((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: a */
    public static byte[] m54242a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    /* JADX INFO: renamed from: b */
    public static float m54243b(float f3) {
        return f3 * 1000.0f;
    }

    /* JADX INFO: renamed from: b */
    public static int m54244b(int i3) {
        return i3 * 1024;
    }

    /* JADX INFO: renamed from: b */
    public static long m54245b(long j3) {
        return j3 * 8;
    }

    /* JADX INFO: renamed from: b */
    private static long m54246b(String str) {
        if (str == null) {
            return 0L;
        }
        return new File(str).length();
    }

    /* JADX INFO: renamed from: b */
    public static WebView m54247b(Context context, String str) {
        return m54201a(context, str, false);
    }

    /* JADX INFO: renamed from: b */
    public static String m54248b(Context context) {
        if (context == null) {
            return null;
        }
        if (StringUtils.isValidString(f60715h)) {
            return f60715h;
        }
        try {
            int iMyPid = Process.myPid();
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) context.getSystemService("activity")).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                C5030n.m52219c("Utils", "No running app processes. Unable to determine process name");
                return null;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (iMyPid == runningAppProcessInfo.pid) {
                    String str = runningAppProcessInfo.processName;
                    f60715h = str;
                    return str;
                }
            }
            return null;
        } catch (Throwable th) {
            C5030n.m52218b("Utils", "Unable to determine process name", th);
        }
    }

    /* JADX INFO: renamed from: b */
    public static String m54249b(Class cls, String str) {
        try {
            Field fieldM54211a = m54211a(cls, str);
            fieldM54211a.setAccessible(true);
            return (String) fieldM54211a.get(null);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m54250b() {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b */
    public static void m54251b(AppLovinAd appLovinAd, C5018j c5018j) {
        if (appLovinAd instanceof AppLovinAdBase) {
            AppLovinAdBase appLovinAdBase = (AppLovinAdBase) appLovinAd;
            String strM52043a0 = c5018j.m52043a0();
            String strM52043a1 = appLovinAdBase.getSdk().m52043a0();
            if (strM52043a0.equals(strM52043a1)) {
                return;
            }
            String str = "Ad was loaded from sdk with key: " + strM52043a1 + ", but is being rendered from sdk with key: " + strM52043a0;
            C5030n.m52223h("AppLovinAd", str);
            c5018j.m51996C().m46810c(C4207ba.f53314q);
            m54226a(str, appLovinAdBase, "AppLovinAd", c5018j);
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m54252b(String str, String str2) {
        if (str == null || str.length() <= m54244b(8)) {
            return;
        }
        C5030n.m52225j(str2, "Provided custom data parameter longer than supported (" + str.length() + " bytes, " + m54244b(8) + " maximum)");
    }

    /* JADX INFO: renamed from: b */
    public static boolean m54253b(C5018j c5018j) {
        if (!AbstractC5340z3.m54351e()) {
            return true;
        }
        try {
            JSONObject.wrap(JSONObject.NULL);
            return true;
        } catch (Throwable th) {
            c5018j.m52003I();
            if (!C5030n.m52216a()) {
                return false;
            }
            c5018j.m52003I().m52232d("Utils", "Failed to wrap JSONObject with exception", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: b */
    public static boolean m54254b(List list) {
        Context contextM51984m = C5018j.m51984m();
        if (contextM51984m != null) {
            return list.contains(contextM51984m.getPackageName());
        }
        C5030n.m52223h("Utils", "Failed to check whether or not app is member of package names");
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m54255b(byte[] bArr) {
        return bArr.length >= 2 && bArr[0] == 31 && bArr[1] == -117;
    }

    /* JADX INFO: renamed from: c */
    public static double m54256c(long j3) {
        return m54191a(m54245b(j3));
    }

    /* JADX INFO: renamed from: c */
    public static int m54257c(Context context) {
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return 0;
        }
        return windowManager.getDefaultDisplay().getRotation();
    }

    /* JADX INFO: renamed from: c */
    public static long m54258c(float f3) {
        return m54197a(m54243b(f3));
    }

    /* JADX INFO: renamed from: c */
    public static long m54259c(byte[] bArr) {
        return m54199a(bArr, 0);
    }

    /* JADX INFO: renamed from: c */
    public static String m54260c(String str) {
        return str.replace("ALPlayableAnalytics.trackEvent = ", "ALPlayableAnalytics.trackEvent = function (eventName) {const SDK_URL = 'applovin://com.applovin.sdk/playable_event';if (!Object.values(ALPlayableEvent).includes(eventName)) {var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=0&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();return;}var aTag = document.createElement('a');aTag.setAttribute('href', SDK_URL + '?success=1&type=' + encodeURIComponent(eventName));aTag.innerHTML = 'empty';aTag.click();}; ALPlayableAnalytics.trackEvent_ignore = ");
    }

    /* JADX INFO: renamed from: c */
    public static void m54261c() {
    }

    /* JADX INFO: renamed from: c */
    public static boolean m54263c(C5018j c5018j) {
        String str = c5018j.m52058f0().getExtraParameters().get("run_in_release_mode");
        return ((StringUtils.isValidString(str) && Boolean.parseBoolean(str)) || (C5018j.m51984m().getApplicationInfo().flags & 2) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: d */
    public static double m54264d(long j3) {
        return j3 / 1000.0d;
    }

    /* JADX INFO: renamed from: d */
    public static long m54265d(String str) {
        if (!StringUtils.isValidString(str)) {
            return Long.MAX_VALUE;
        }
        try {
            return Color.parseColor(str);
        } catch (Throwable unused) {
            return Long.MAX_VALUE;
        }
    }

    /* JADX INFO: renamed from: d */
    public static Context m54266d(Context context) {
        return m54284j(context) ? context : C5018j.m51984m();
    }

    /* JADX INFO: renamed from: d */
    public static String m54267d() {
        try {
            return Build.VERSION.RELEASE + " (" + m54270e() + " - API " + Build.VERSION.SDK_INT + ")";
        } catch (Throwable th) {
            C5030n.m52220c("Utils", "Unable to get Android OS info", th);
            return "";
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m54268d(C5018j c5018j) {
        String str = c5018j.m52058f0().getExtraParameters().get("user_agent_collection_enabled");
        if (StringUtils.isValidString(str)) {
            return Boolean.parseBoolean(str);
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static byte[] m54269d(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0 || !m54255b(bArr)) {
            return bArr;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPInputStream gZIPInputStream = new GZIPInputStream(new ByteArrayInputStream(bArr));
        byte[] bArr2 = new byte[1024];
        while (true) {
            int i3 = gZIPInputStream.read(bArr2);
            if (i3 <= 0) {
                gZIPInputStream.close();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr2, 0, i3);
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m54270e() {
        try {
            for (Field field : Build.VERSION_CODES.class.getFields()) {
                if (field.getInt(null) == Build.VERSION.SDK_INT) {
                    return field.getName();
                }
            }
            return "";
        } catch (Throwable th) {
            C5030n.m52220c("Utils", "Unable to get Android SDK codename", th);
            return "";
        }
    }

    /* JADX INFO: renamed from: e */
    public static String m54271e(String str) {
        return (str == null || str.length() <= 4) ? "NOKEY" : str.substring(str.length() - 4);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m54272e(Context context) {
        return C5115t0.m52541a(context).m52544a("applovin.sdk.is_test_environment");
    }

    /* JADX INFO: renamed from: e */
    public static boolean m54273e(C5018j c5018j) {
        return ((Boolean) c5018j.m52027a(C5097sj.f59025p2)).booleanValue() ? c5018j.m52058f0().isMuted() : ((Boolean) c5018j.m52027a(C5097sj.f59009n2)).booleanValue();
    }

    /* JADX INFO: renamed from: f */
    public static int m54274f() {
        return 2015001;
    }

    /* JADX INFO: renamed from: f */
    public static int m54275f(String str) {
        int i3 = 0;
        for (String str2 : str.replaceAll("-beta", ".").split("\\.")) {
            if (str2.length() > 2) {
                C5030n.m52223h("Utils", "Version number components cannot be longer than two digits -> " + str);
                return i3;
            }
            i3 = (i3 * 100) + Integer.parseInt(str2);
        }
        return !str.contains("-beta") ? (i3 * 100) + 99 : i3;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m54276f(Context context) {
        if (f60713f == null) {
            f60713f = Boolean.valueOf("com.applovin.apps.dspdemo".equals(context.getPackageName()));
        }
        return f60713f.booleanValue();
    }

    /* JADX INFO: renamed from: g */
    public static Boolean m54277g(Context context) {
        if (context == null) {
            return null;
        }
        Boolean bool = f60716i;
        if (bool != null) {
            return bool;
        }
        try {
            String strM52542a = C5115t0.m52541a(context).m52542a();
            String strM54248b = m54248b(context);
            if (strM54248b == null) {
                return null;
            }
            if (strM54248b.equals(strM52542a)) {
                Boolean bool2 = Boolean.TRUE;
                f60716i = bool2;
                return bool2;
            }
            if (TextUtils.isEmpty(strM52542a) && strM54248b.equals(context.getPackageName())) {
                Boolean bool3 = Boolean.TRUE;
                f60716i = bool3;
                return bool3;
            }
            Boolean bool4 = Boolean.FALSE;
            f60716i = bool4;
            return bool4;
        } catch (Throwable th) {
            C5030n.m52218b("Utils", "Unable to determine if the current process is the main process", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m54278g() {
        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
        try {
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
        } catch (Throwable th) {
            C5030n.m52220c("Utils", "Exception thrown while getting memory state.", th);
        }
        int i3 = runningAppProcessInfo.importance;
        return i3 == 100 || i3 == 200;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m54279h() {
        return Looper.myLooper() == Looper.getMainLooper();
    }

    /* JADX INFO: renamed from: h */
    public static boolean m54280h(Context context) {
        if (f60714g == null) {
            f60714g = Boolean.valueOf("com.applovin.apps.playables".equals(context.getPackageName()));
        }
        return f60714g.booleanValue();
    }

    /* JADX INFO: renamed from: i */
    public static boolean m54281i() {
        return !m54238a("com.applovin.sdk.AppLovinSdk");
    }

    /* JADX INFO: renamed from: i */
    public static boolean m54282i(Context context) {
        String packageName = context.getPackageName();
        return "com.revolverolver.fliptrickster".equals(packageName) || "com.mindstormstudios.idlemakeover".equals(packageName);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m54283j() {
        try {
            Enumeration<NetworkInterface> networkInterfaces = NetworkInterface.getNetworkInterfaces();
            while (networkInterfaces.hasMoreElements()) {
                String displayName = networkInterfaces.nextElement().getDisplayName();
                if (displayName.contains("tun") || displayName.contains("ppp") || displayName.contains("ipsec")) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th) {
            C5030n.m52220c("Utils", "Unable to check Network Interfaces", th);
            return false;
        }
    }

    /* JADX INFO: renamed from: j */
    public static boolean m54284j(Context context) {
        if (context == null) {
            return false;
        }
        try {
            context.getResources();
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    public static boolean m54285k() {
        Context contextM51984m = C5018j.m51984m();
        if (contextM51984m != null) {
            return C5115t0.m52541a(contextM51984m).m52544a("applovin.sdk.verbose_logging");
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m54286k(Context context) {
        if (context == null) {
            context = C5018j.m51984m();
        }
        if (context != null) {
            return C5115t0.m52541a(context).m52545a("applovin.sdk.verbose_logging", false);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public static String m54287l(Context context) {
        Intent intent = new Intent("android.intent.action.MAIN");
        intent.setPackage(context.getPackageName());
        List<ResolveInfo> listQueryIntentActivities = context.getPackageManager().queryIntentActivities(intent, 0);
        if (listQueryIntentActivities.isEmpty()) {
            return null;
        }
        return listQueryIntentActivities.get(0).activityInfo.name;
    }
}
