package com.group_ib.sdk;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import com.applovin.exoplayer2.common.base.Ascii;
import com.json.C12918ad;
import com.json.C14170v8;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.lang.reflect.Method;
import java.net.URL;
import java.security.MessageDigest;
import java.util.Calendar;
import java.util.List;
import java.util.TimeZone;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.group_ib.sdk.i0 */
/* JADX INFO: loaded from: classes10.dex */
public final class C12548i0 {

    /* JADX INFO: renamed from: a */
    public static final char[] f94288a = "0123456789abcdef".toCharArray();

    static {
    }

    /* JADX INFO: renamed from: a */
    public static String m89044a() {
        if (Build.VERSION.SDK_INT >= 28) {
            return Application.getProcessName();
        }
        try {
            Method declaredMethod = Class.forName("android.app.ActivityThread").getDeclaredMethod("currentProcessName", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            if (objInvoke instanceof String) {
                return (String) objInvoke;
            }
        } catch (Throwable th) {
            System.out.println("GIBSDK: [Tools] Unable to check ActivityThread for processName " + th.getMessage());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static String m89045b(byte[] bArr) {
        if (bArr == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(40);
        for (byte b3 : bArr) {
            char[] cArr = f94288a;
            stringBuffer.append(cArr[(b3 >> 4) & 15]);
            stringBuffer.append(cArr[b3 & Ascii.f52489SI]);
        }
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: c */
    public static JSONObject m89046c(MobileSdkService mobileSdkService) {
        Display defaultDisplay;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject.put("version", "0.0.1").put("data", jSONObject2);
            jSONObject2.put("referrer", "");
            JSONObject jSONObjectPut = new JSONObject().put("href", C12610x.m89187o());
            URL url = C12610x.f94480b;
            jSONObject2.put("page", jSONObjectPut.put("hostname", url != null ? url.getHost() : ""));
            WindowManager windowManager = (WindowManager) mobileSdkService.getSystemService("window");
            if (windowManager != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                DisplayMetrics displayMetrics = mobileSdkService.getResources().getDisplayMetrics();
                if (displayMetrics != null) {
                    int iCeil = (int) Math.ceil(point.y / displayMetrics.density);
                    int iCeil2 = (int) Math.ceil(point.x / displayMetrics.density);
                    jSONObject2.put(C14170v8.h.f104168d, new JSONObject().put("height", iCeil).put("width", iCeil2).put("colorDepth", 24).put("availLeft", 0).put("availWidth", iCeil2).put("availTop", 0).put("availHeight", iCeil));
                }
            }
            TimeZone timeZone = TimeZone.getDefault();
            jSONObject2.put("timezone", Math.round(timeZone.getOffset(Calendar.getInstance(timeZone).getTimeInMillis()) / MBridgeCommon.DEFAULT_LOAD_TIMEOUT) * (-1));
            jSONObject2.put("userAgent", System.getProperty("http.agent"));
            jSONObject2.put(C14170v8.h.f104137G, new JSONObject().put("browser", "Netscape Mozilla").put(C12918ad.f95385A, Build.HARDWARE));
            return jSONObject;
        } catch (Exception e3) {
            C12572n1.m89095i("Tools", "failed to build sysInfo", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static boolean m89047d(Context context) {
        return (context.getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m89048e(MobileSdkService mobileSdkService, String str) {
        return ContextCompat.checkSelfPermission(mobileSdkService, str) == 0;
    }

    /* JADX INFO: renamed from: f */
    public static String[] m89049f(String str) {
        try {
            InputStream inputStream = Runtime.getRuntime().exec(str).getInputStream();
            if (inputStream == null) {
                return null;
            }
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int i3 = inputStream.read(bArr);
                if (i3 == -1) {
                    return byteArrayOutputStream.toString(C16907C.UTF8_NAME).split("\n");
                }
                byteArrayOutputStream.write(bArr, 0, i3);
            }
        } catch (Exception e3) {
            C12572n1.m89095i("Tools", "failed to execute '" + str + "'", e3);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static boolean m89050g(Context context) {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses;
        int i3;
        int iMyPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null && (runningAppProcesses = activityManager.getRunningAppProcesses()) != null && !runningAppProcesses.isEmpty()) {
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.pid == iMyPid) {
                    return (!runningAppProcessInfo.processName.equals(context.getPackageName()) || (i3 = runningAppProcessInfo.importance) == 230 || i3 == 300 || i3 == 400 || (Build.VERSION.SDK_INT < 26 && i3 == 130)) ? false : true;
                }
            }
        }
        System.out.println("GIBSDK: [Tools] Unable to check process importance");
        return true;
    }

    /* JADX INFO: renamed from: h */
    public static byte[] m89051h(byte[] bArr) {
        return MessageDigest.getInstance("SHA1").digest(bArr);
    }
}
