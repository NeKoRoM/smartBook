package com.bykv.p040vk.openvk.YFl.YFl.YFl;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.p114Sg.YFl.AbstractC5951eT;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: com.bykv.vk.openvk.YFl.YFl.YFl.tN */
/* JADX INFO: loaded from: classes13.dex */
public class C5499tN {

    /* JADX INFO: renamed from: a */
    private static Context f62277a = null;

    /* JADX INFO: renamed from: b */
    private static String f62278b = null;

    /* JADX INFO: renamed from: c */
    private static boolean f62279c = false;

    /* JADX INFO: renamed from: d */
    private static AbstractC5951eT f62280d = null;

    /* JADX INFO: renamed from: e */
    private static int f62281e = 1;

    /* JADX INFO: renamed from: f */
    public static boolean f62282f;

    /* JADX INFO: renamed from: a */
    public static AbstractC5951eT m55696a() {
        if (f62280d == null) {
            AbstractC5951eT.YFl yFl = new AbstractC5951eT.YFl("v_config");
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            f62280d = yFl.YFl(10000L, timeUnit).m56859Sg(10000L, timeUnit).m56860tN(10000L, timeUnit).YFl();
        }
        return f62280d;
    }

    /* JADX INFO: renamed from: b */
    public static String m55697b() {
        if (TextUtils.isEmpty(f62278b)) {
            try {
                File file = new File(m55698c().getFilesDir(), "ttad_dir");
                if (!file.exists()) {
                    file.mkdirs();
                }
                f62278b = file.getAbsolutePath();
            } catch (Throwable unused) {
            }
        }
        return f62278b;
    }

    /* JADX INFO: renamed from: c */
    public static Context m55698c() {
        return f62277a;
    }

    /* JADX INFO: renamed from: d */
    public static void m55699d(int i3) {
        f62281e = i3;
    }

    /* JADX INFO: renamed from: e */
    public static void m55700e(Context context, String str) {
        f62277a = context;
        f62278b = str;
    }

    /* JADX INFO: renamed from: f */
    public static void m55701f(AbstractC5951eT abstractC5951eT) {
        f62280d = abstractC5951eT;
    }

    /* JADX INFO: renamed from: g */
    public static void m55702g(boolean z2) {
        f62279c = z2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m55703h() {
        return f62279c;
    }

    /* JADX INFO: renamed from: i */
    public static int m55704i() {
        return f62281e;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m55705j() {
        return f62282f;
    }
}
