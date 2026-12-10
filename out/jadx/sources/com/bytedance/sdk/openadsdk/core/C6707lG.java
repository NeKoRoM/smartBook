package com.bytedance.sdk.openadsdk.core;

import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Context;
import android.view.ViewConfiguration;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.settings.InterfaceC6798vc;
import com.bytedance.sdk.openadsdk.pDU.p184tN.C6899tN;
import com.bytedance.sdk.openadsdk.pDU.p184tN.InterfaceC6898Sg;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.lG */
/* JADX INFO: loaded from: classes5.dex */
public class C6707lG {

    /* JADX INFO: renamed from: Sg */
    private static volatile InterfaceC6741qO<com.bytedance.sdk.openadsdk.AlY.YFl> f66600Sg = null;

    @SuppressLint({"StaticFieldLeak"})
    private static volatile Context YFl = null;

    /* JADX INFO: renamed from: tN */
    private static int f66601tN = -1;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.lG$YFl */
    /* JADX INFO: loaded from: classes13.dex */
    private static class YFl {

        @SuppressLint({"StaticFieldLeak"})
        private static volatile Application YFl;

        static {
            try {
                Object objM59194Sg = m59194Sg();
                YFl = (Application) objM59194Sg.getClass().getMethod("getApplication", null).invoke(objM59194Sg, null);
                com.bytedance.sdk.component.utils.YoT.YFl("MyApplication", "application get success");
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("MyApplication", "application get failed", th);
            }
        }

        /* JADX INFO: renamed from: Sg */
        private static Object m59194Sg() {
            try {
                Method method = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);
                method.setAccessible(true);
                return method.invoke(null, null);
            } catch (Throwable th) {
                com.bytedance.sdk.component.utils.YoT.YFl("MyApplication", "ActivityThread get error, maybe api level <= 4.2.2", th);
                return null;
            }
        }

        @Nullable
        public static Application YFl() {
            return YFl;
        }
    }

    public static InterfaceC6798vc AlY() {
        return com.bytedance.sdk.openadsdk.core.settings.rkt.JwO();
    }

    /* JADX INFO: renamed from: Sg */
    public static int m59190Sg() {
        Context contextYFl;
        if (f66601tN < 0 && (contextYFl = YFl()) != null) {
            f66601tN = ViewConfiguration.get(contextYFl).getScaledTouchSlop();
        }
        return f66601tN;
    }

    /* JADX INFO: renamed from: Sg */
    public static void m59191Sg(Context context) {
        if (YFl == null) {
            synchronized (C6707lG.class) {
                try {
                    if (YFl == null) {
                        if (context != null) {
                            YFl = context;
                            Context applicationContext = context.getApplicationContext();
                            if (applicationContext != null) {
                                YFl = applicationContext;
                            }
                            return;
                        }
                        try {
                            Application applicationYFl = YFl.YFl();
                            if (applicationYFl != null) {
                                YFl = applicationYFl;
                            }
                        } catch (Throwable unused) {
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public static Context YFl() {
        if (YFl == null) {
            m59191Sg(null);
        }
        return YFl;
    }

    public static Context YFl(Context context) {
        if (context == null) {
            context = YFl();
        }
        if (context instanceof Application) {
            return context;
        }
        if (context != null) {
            return context.getApplicationContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: tN */
    public static InterfaceC6741qO<com.bytedance.sdk.openadsdk.AlY.YFl> m59192tN() {
        if (f66600Sg == null) {
            synchronized (C6707lG.class) {
                try {
                    if (f66600Sg == null) {
                        f66600Sg = new aIu(YFl);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f66600Sg;
    }

    /* JADX INFO: renamed from: wN */
    public static InterfaceC6898Sg m59193wN() {
        return !com.bytedance.sdk.openadsdk.core.settings.YoT.YFl() ? C6899tN.YFl() : com.bytedance.sdk.openadsdk.AlY.YFl.AlY.YFl();
    }
}
