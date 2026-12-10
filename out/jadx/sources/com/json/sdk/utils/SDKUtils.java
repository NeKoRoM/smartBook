package com.json.sdk.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Environment;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import com.json.C13439el;
import com.json.C13582i9;
import com.json.C13947qf;
import com.json.C14170v8;
import com.json.C14224wp;
import com.json.InterfaceC13358ce;
import com.json.mediationsdk.logger.IronLog;
import com.json.sdk.controller.ControllerActivity;
import com.json.sdk.controller.OpenUrlActivity;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class SDKUtils {

    /* JADX INFO: renamed from: a */
    private static final String f103561a = "SDKUtils";

    /* JADX INFO: renamed from: b */
    private static String f103562b = null;

    /* JADX INFO: renamed from: c */
    private static String f103563c = null;

    /* JADX INFO: renamed from: d */
    private static String f103564d = null;

    /* JADX INFO: renamed from: e */
    private static int f103565e = 0;

    /* JADX INFO: renamed from: f */
    private static String f103566f = null;

    /* JADX INFO: renamed from: g */
    private static Map<String, String> f103567g = null;

    /* JADX INFO: renamed from: h */
    private static String f103568h = "";

    /* JADX INFO: renamed from: i */
    private static final AtomicInteger f103569i = new AtomicInteger(1);

    /* JADX INFO: renamed from: com.ironsource.sdk.utils.SDKUtils$a */
    /* JADX INFO: loaded from: classes4.dex */
    class DialogInterfaceOnClickListenerC14064a implements DialogInterface.OnClickListener {
        DialogInterfaceOnClickListenerC14064a() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i3) {
            dialogInterface.dismiss();
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m98232a() {
        AtomicInteger atomicInteger;
        int i3;
        int i4;
        do {
            atomicInteger = f103569i;
            i3 = atomicInteger.get();
            i4 = i3 + 1;
            if (i4 > 16777215) {
                i4 = 1;
            }
        } while (!atomicInteger.compareAndSet(i3, i4));
        return i3;
    }

    public static int convertDpToPx(int i3) {
        return (int) TypedValue.applyDimension(0, i3, Resources.getSystem().getDisplayMetrics());
    }

    public static int convertPxToDp(int i3) {
        return (int) TypedValue.applyDimension(1, i3, Resources.getSystem().getDisplayMetrics());
    }

    public static String decodeString(String str) {
        try {
            return URLDecoder.decode(str, C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            C13582i9.m95343d().m95345a(e3);
            Logger.m98222d(f103561a, "Failed decoding string " + e3.getMessage());
            return "";
        }
    }

    public static int dpToPx(long j3) {
        return (int) ((j3 * Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static String encodeString(String str) {
        try {
            return URLEncoder.encode(str, C16907C.UTF8_NAME).replace("+", "%20");
        } catch (UnsupportedEncodingException e3) {
            C13582i9.m95343d().m95345a(e3);
            return "";
        }
    }

    public static byte[] encrypt(String str) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
            try {
                messageDigest.reset();
                messageDigest.update(str.getBytes(C16907C.UTF8_NAME));
            } catch (UnsupportedEncodingException e3) {
                e = e3;
                C13582i9.m95343d().m95345a(e);
                IronLog.INTERNAL.error(e.toString());
            } catch (NoSuchAlgorithmException e4) {
                e = e4;
                C13582i9.m95343d().m95345a(e);
                IronLog.INTERNAL.error(e.toString());
            }
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e5) {
            e = e5;
            messageDigest = null;
        }
        if (messageDigest != null) {
            return messageDigest.digest();
        }
        return null;
    }

    public static String fetchDemandSourceId(C14224wp c14224wp) {
        return fetchDemandSourceId(c14224wp.m98791a());
    }

    public static String fetchDemandSourceId(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("demandSourceId");
        return !TextUtils.isEmpty(strOptString) ? strOptString : jSONObject.optString("demandSourceName");
    }

    public static String flatMapToJsonAsString(Map<String, String> map) {
        JSONObject jSONObject = new JSONObject();
        if (map != null) {
            Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<String, String> next = it.next();
                try {
                    jSONObject.putOpt(next.getKey(), encodeString(next.getValue()));
                } catch (JSONException e3) {
                    C13582i9.m95343d().m95345a(e3);
                    Logger.m98226i(f103561a, "flatMapToJsonAsStringfailed " + e3.toString());
                }
                it.remove();
            }
        }
        return jSONObject.toString();
    }

    public static int generateViewId() {
        return View.generateViewId();
    }

    public static int getActivityUIFlags(boolean z2) {
        return z2 ? 5894 : 1798;
    }

    public static String getAdvertiserId() {
        return f103562b;
    }

    public static String getControllerConfig() {
        return f103566f;
    }

    public static JSONObject getControllerConfigAsJSONObject() {
        try {
            return new JSONObject(getControllerConfig());
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return new JSONObject();
        }
    }

    public static String getControllerUrl() {
        return !TextUtils.isEmpty(f103564d) ? f103564d : "";
    }

    public static int getDebugMode() {
        return f103565e;
    }

    public static String getFileName(String str) {
        String[] strArrSplit = str.split(File.separator);
        try {
            return URLEncoder.encode(strArrSplit[strArrSplit.length - 1].split("\\?")[0], C16907C.UTF8_NAME);
        } catch (UnsupportedEncodingException e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return null;
        }
    }

    public static Map<String, String> getInitSDKParams() {
        return f103567g;
    }

    public static String getLimitAdTracking() {
        return f103563c;
    }

    public static String getMD5(String str) {
        try {
            String string = new BigInteger(1, MessageDigest.getInstance(SameMD5.TAG).digest(str.getBytes())).toString(16);
            while (string.length() < 32) {
                string = "0" + string;
            }
            return string;
        } catch (NoSuchAlgorithmException e3) {
            C13582i9.m95343d().m95345a(e3);
            throw new RuntimeException(e3);
        }
    }

    public static int getMinOSVersionSupport() {
        return getControllerConfigAsJSONObject().optInt(C14170v8.d.f104044b);
    }

    public static JSONObject getNetworkConfiguration() {
        JSONObject jSONObject = new JSONObject();
        try {
            return getControllerConfigAsJSONObject().getJSONObject(C14170v8.a.f103987b);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
            return jSONObject;
        }
    }

    public static JSONObject getOrientation(Context context) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("orientation", translateOrientation(interfaceC13358ceMo94422f.mo93907E(context)));
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            IronLog.INTERNAL.error(e3.toString());
        }
        return jSONObject;
    }

    public static C13947qf.e getProductType(String str) {
        C13947qf.e eVar = C13947qf.e.RewardedVideo;
        if (str.equalsIgnoreCase(eVar.toString())) {
            return eVar;
        }
        C13947qf.e eVar2 = C13947qf.e.Interstitial;
        if (str.equalsIgnoreCase(eVar2.toString())) {
            return eVar2;
        }
        return null;
    }

    public static String getSDKVersion() {
        return "8.4.0";
    }

    public static String getTesterParameters() {
        return f103568h;
    }

    public static String getValueFromJsonObject(String str, String str2) {
        try {
            return new JSONObject(str).getString(str2);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return null;
        }
    }

    public static boolean isApplicationVisible(Context context) {
        String packageName = context.getPackageName();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager == null) {
            return false;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.processName.equalsIgnoreCase(packageName) && runningAppProcessInfo.importance == 100) {
                return true;
            }
        }
        return false;
    }

    public static boolean isExternalStorageAvailable() {
        try {
            String externalStorageState = Environment.getExternalStorageState();
            return "mounted".equals(externalStorageState) || "mounted_ro".equals(externalStorageState);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            return false;
        }
    }

    public static boolean isIronSourceActivity(Activity activity) {
        return (activity instanceof ControllerActivity) || (activity instanceof OpenUrlActivity);
    }

    public static void loadGoogleAdvertiserInfo(Context context) {
        InterfaceC13358ce interfaceC13358ceMo94422f = C13439el.m94407N().mo94422f();
        String strMo93947p = interfaceC13358ceMo94422f.mo93947p(context);
        String strMo93916a = interfaceC13358ceMo94422f.mo93916a(context);
        if (!TextUtils.isEmpty(strMo93947p)) {
            f103562b = strMo93947p;
        }
        if (TextUtils.isEmpty(strMo93916a)) {
            return;
        }
        f103563c = strMo93916a;
    }

    public static Map<String, String> mergeHashMaps(Map<String, String>[] mapArr) {
        HashMap map = new HashMap();
        if (mapArr == null) {
            return map;
        }
        for (Map<String, String> map2 : mapArr) {
            if (map2 != null) {
                map.putAll(map2);
            }
        }
        return map;
    }

    public static JSONObject mergeJSONObjects(JSONObject jSONObject, JSONObject jSONObject2) throws Exception {
        JSONObject jSONObject3 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        if (jSONObject != null) {
            jSONObject3 = new JSONObject(jSONObject.toString());
        }
        if (jSONObject2 != null) {
            jSONArray = jSONObject2.names();
        }
        if (jSONArray != null) {
            for (int i3 = 0; i3 < jSONArray.length(); i3++) {
                String string = jSONArray.getString(i3);
                jSONObject3.putOpt(string, jSONObject2.opt(string));
            }
        }
        return jSONObject3;
    }

    public static int pxToDp(long j3) {
        return (int) ((j3 / Resources.getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static String requireNonEmptyOrNull(String str, String str2) {
        if (str != null) {
            return str;
        }
        throw new NullPointerException(str2);
    }

    public static <T> T requireNonNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        throw new NullPointerException(str);
    }

    public static void setControllerConfig(String str) {
        f103566f = str;
    }

    public static void setControllerUrl(String str) {
        f103564d = str;
    }

    public static void setDebugMode(int i3) {
        f103565e = i3;
    }

    public static void setInitSDKParams(Map<String, String> map) {
        f103567g = map;
    }

    public static void setTesterParameters(String str) {
        f103568h = str;
    }

    public static void showNoInternetDialog(Context context) {
        new AlertDialog.Builder(context).setMessage("No Internet Connection").setPositiveButton("Ok", new DialogInterfaceOnClickListenerC14064a()).show();
    }

    public static String translateDeviceOrientation(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? "none" : C14170v8.h.f104129C;
        }
        return C14170v8.h.f104131D;
    }

    public static String translateOrientation(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? "none" : C14170v8.h.f104129C;
        }
        return C14170v8.h.f104131D;
    }

    public static String translateRequestedOrientation(int i3) {
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 != 11) {
                    if (i3 != 12) {
                        switch (i3) {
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

    public static void updateControllerConfig(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject(f103566f);
            jSONObject2.put(str, jSONObject);
            f103566f = jSONObject2.toString();
        } catch (JSONException e3) {
            C13582i9.m95343d().m95345a(e3);
            Logger.m98226i(f103561a, "Unable to update controllerConfigs: " + e3.toString());
        }
    }
}
