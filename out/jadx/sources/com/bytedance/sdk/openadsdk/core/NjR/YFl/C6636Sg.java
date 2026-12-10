package com.bytedance.sdk.openadsdk.core.NjR.YFl;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Process;
import android.util.ArrayMap;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.multipro.C6863Sg;
import com.json.C14170v8;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.NjR.YFl.Sg */
/* JADX INFO: loaded from: classes4.dex */
public class C6636Sg {
    private static volatile C6636Sg YFl;

    /* JADX INFO: renamed from: Sg */
    private final ArrayList<String> f66268Sg = new ArrayList<>();

    /* JADX INFO: renamed from: tN */
    private final AtomicBoolean f66271tN = new AtomicBoolean(false);
    private long AlY = System.currentTimeMillis();

    /* JADX INFO: renamed from: wN */
    private long f66273wN = 0;

    /* JADX INFO: renamed from: vc */
    private long f66272vc = 0;
    private String DSW = "";
    private String qsH = "";
    private String NjR = "";

    /* JADX INFO: renamed from: nc */
    private boolean f66270nc = false;

    /* JADX INFO: renamed from: eT */
    private boolean f66269eT = false;

    private static int YFl(Context context, String str) {
        try {
            return context.checkPermission(str, Process.myPid(), Process.myUid());
        } catch (Throwable unused) {
            return Build.VERSION.SDK_INT >= 23 ? -1 : 0;
        }
    }

    public static C6636Sg YFl(Application application) {
        if (YFl == null) {
            synchronized (C6636Sg.class) {
                try {
                    if (YFl == null) {
                        C6636Sg c6636Sg = new C6636Sg();
                        YFl = c6636Sg;
                        c6636Sg.f66270nc = YFl((Context) application);
                        YFl.f66269eT = YFl(application.getApplicationContext(), "android.permission.SYSTEM_ALERT_WINDOW") == 0;
                        YFl.YFl();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return YFl;
    }

    private void YFl() {
        int size;
        boolean z2 = true;
        try {
            Class<?> cls = Class.forName("android.app.ActivityThread");
            Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
            declaredMethod.setAccessible(true);
            Object objInvoke = declaredMethod.invoke(null, null);
            Field declaredField = cls.getDeclaredField("mActivities");
            declaredField.setAccessible(true);
            ArrayMap arrayMap = (ArrayMap) declaredField.get(objInvoke);
            if (arrayMap != null && (size = arrayMap.size()) > 0) {
                Class<?> cls2 = Class.forName("android.app.ActivityThread$ActivityClientRecord");
                Field declaredField2 = cls2.getDeclaredField(C14170v8.h.f104177h0);
                declaredField2.setAccessible(true);
                Field declaredField3 = cls2.getDeclaredField("activity");
                declaredField3.setAccessible(true);
                for (int i3 = 0; i3 < size; i3++) {
                    Object objValueAt = arrayMap.valueAt(i3);
                    if (!((Boolean) declaredField2.get(objValueAt)).booleanValue()) {
                        String localClassName = ((Activity) declaredField3.get(objValueAt)).getLocalClassName();
                        if (!this.f66268Sg.contains(localClassName)) {
                            this.f66268Sg.add(localClassName);
                        }
                    }
                }
                AtomicBoolean atomicBoolean = this.f66271tN;
                if (this.f66268Sg.size() > 0) {
                    z2 = false;
                }
                atomicBoolean.set(z2);
            }
        } catch (Throwable unused) {
        }
    }

    private static boolean YFl(Context context) {
        ApplicationInfo applicationInfo;
        return (context == null || (applicationInfo = context.getApplicationInfo()) == null || (applicationInfo.flags & 1) <= 0) ? false : true;
    }

    /* JADX INFO: renamed from: Sg */
    public void m58942Sg(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.f66268Sg.contains(localClassName)) {
            this.f66268Sg.remove(localClassName);
        }
        if (this.f66268Sg.size() == 0) {
            this.AlY = System.currentTimeMillis();
            this.f66271tN.set(true);
            this.qsH = localClassName;
        }
    }

    public String YFl(String str, long j3, int i3) {
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j4 = jCurrentTimeMillis - this.f66273wN;
        long j5 = jCurrentTimeMillis - j3;
        int i4 = j5 < 500 ? 1 : 0;
        if (this.f66271tN.get() && this.f66269eT) {
            i4 |= 2;
        }
        if (!this.f66271tN.get() && this.f66272vc >= DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS && j4 < 1000) {
            i4 = this.qsH.equals(this.NjR) ? i4 | 4 : i4 | 8;
        }
        try {
            string = new JSONObject().put("rst", i4).put("adtag", str).put("bakdur", this.f66272vc).put("rit", i3).put("poptime", j4).put("unlocktime", j5).put("bakground", this.f66271tN).put("alert", this.f66269eT).put(NotificationCompat.CATEGORY_SYSTEM, this.f66270nc).put("actsize", this.f66268Sg.size()).put("mutiproc", C6863Sg.m59812tN()).toString();
        } catch (JSONException unused) {
            string = "";
        }
        this.DSW = "";
        this.f66272vc = 0L;
        this.f66273wN = 0L;
        this.AlY = System.currentTimeMillis();
        return string;
    }

    public void YFl(Activity activity) {
        String localClassName = activity.getLocalClassName();
        if (this.f66268Sg.size() == 0) {
            this.DSW = localClassName;
            this.f66273wN = System.currentTimeMillis();
            this.f66272vc = System.currentTimeMillis() - this.AlY;
            this.f66271tN.set(false);
        }
        if (!this.f66268Sg.contains(localClassName)) {
            this.f66268Sg.add(localClassName);
        }
        if (localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTFullScreenExpressVideoActivity") || localClassName.contains("com.bytedance.sdk.openadsdk.activity.TTRewardExpressVideoActivity")) {
            return;
        }
        this.NjR = localClassName;
    }
}
