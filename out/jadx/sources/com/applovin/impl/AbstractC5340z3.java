package com.applovin.impl;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Build;
import android.os.StrictMode;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.RoundedCorner;
import android.view.WindowManager;
import com.applovin.impl.sdk.C5018j;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: com.applovin.impl.z3 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC5340z3 {

    /* JADX INFO: renamed from: a */
    private static final Map f60807a = new HashMap(2);

    /* JADX INFO: renamed from: com.applovin.impl.z3$a */
    public static class a {

        /* JADX INFO: renamed from: a */
        int f60808a;

        /* JADX INFO: renamed from: b */
        int f60809b;

        /* JADX INFO: renamed from: c */
        int f60810c;

        /* JADX INFO: renamed from: d */
        int f60811d;

        /* JADX INFO: renamed from: com.applovin.impl.z3$a$a, reason: collision with other inner class name */
        /* JADX INFO: loaded from: classes7.dex */
        public static class C28247a {

            /* JADX INFO: renamed from: a */
            private int f60812a;

            /* JADX INFO: renamed from: b */
            private int f60813b;

            /* JADX INFO: renamed from: c */
            private int f60814c;

            /* JADX INFO: renamed from: d */
            private int f60815d;

            C28247a() {
            }

            /* JADX INFO: renamed from: a */
            public C28247a m54365a(int i3) {
                this.f60814c = i3;
                return this;
            }

            /* JADX INFO: renamed from: a */
            public a m54366a() {
                return new a(this.f60812a, this.f60813b, this.f60814c, this.f60815d);
            }

            /* JADX INFO: renamed from: b */
            public C28247a m54367b(int i3) {
                this.f60815d = i3;
                return this;
            }

            /* JADX INFO: renamed from: c */
            public C28247a m54368c(int i3) {
                this.f60812a = i3;
                return this;
            }

            /* JADX INFO: renamed from: d */
            public C28247a m54369d(int i3) {
                this.f60813b = i3;
                return this;
            }

            public String toString() {
                return "CompatibilityUtils.ScreenCornerRadii.ScreenCornerRadiiBuilder(topLeft=" + this.f60812a + ", topRight=" + this.f60813b + ", bottomLeft=" + this.f60814c + ", bottomRight=" + this.f60815d + ")";
            }
        }

        a(int i3, int i4, int i5, int i6) {
            this.f60808a = i3;
            this.f60809b = i4;
            this.f60810c = i5;
            this.f60811d = i6;
        }

        /* JADX INFO: renamed from: a */
        public int m54360a() {
            return this.f60810c;
        }

        /* JADX INFO: renamed from: a */
        protected boolean m54361a(Object obj) {
            return obj instanceof a;
        }

        /* JADX INFO: renamed from: b */
        public int m54362b() {
            return this.f60811d;
        }

        /* JADX INFO: renamed from: c */
        public int m54363c() {
            return this.f60808a;
        }

        /* JADX INFO: renamed from: d */
        public int m54364d() {
            return this.f60809b;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.m54361a(this) && m54363c() == aVar.m54363c() && m54364d() == aVar.m54364d() && m54360a() == aVar.m54360a() && m54362b() == aVar.m54362b();
        }

        public int hashCode() {
            return ((((((m54363c() + 59) * 59) + m54364d()) * 59) + m54360a()) * 59) + m54362b();
        }

        public String toString() {
            return "CompatibilityUtils.ScreenCornerRadii(topLeft=" + m54363c() + ", topRight=" + m54364d() + ", bottomLeft=" + m54360a() + ", bottomRight=" + m54362b() + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    private static int m54341a(int i3, Display display) {
        RoundedCorner roundedCorner = display.getRoundedCorner(i3);
        if (roundedCorner != null) {
            return roundedCorner.getRadius();
        }
        return -1;
    }

    /* JADX INFO: renamed from: a */
    public static Point m54342a(Context context) {
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics);
        Point point = new Point(displayMetrics.widthPixels, displayMetrics.heightPixels);
        StrictMode.setVmPolicy(vmPolicy);
        return point;
    }

    /* JADX INFO: renamed from: a */
    public static a m54343a(Context context, C5018j c5018j) {
        a aVarM54366a = null;
        if (((Boolean) c5018j.m52027a(C5097sj.f58888X3)).booleanValue() && m54359m()) {
            StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
            StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                try {
                    Display defaultDisplay = windowManager.getDefaultDisplay();
                    aVarM54366a = new a.C28247a().m54368c(m54341a(0, defaultDisplay)).m54369d(m54341a(1, defaultDisplay)).m54365a(m54341a(3, defaultDisplay)).m54367b(m54341a(2, defaultDisplay)).m54366a();
                } catch (Throwable unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        }
        return aVarM54366a;
    }

    /* JADX INFO: renamed from: a */
    public static void m54344a() {
        try {
            StrictMode.setThreadPolicy(new StrictMode.ThreadPolicy.Builder().permitAll().build());
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m54345a(String str, Context context) {
        return context.getPackageManager().checkPermission(str, context.getPackageName()) == 0;
    }

    /* JADX INFO: renamed from: b */
    public static Point m54346b(Context context) {
        int orientation = AppLovinSdkUtils.getOrientation(context);
        C5018j c5018j = C5018j.f58287u0;
        boolean z2 = c5018j == null || ((Boolean) c5018j.m52027a(C5097sj.f58997l6)).booleanValue();
        if (!m54349c(context) || z2) {
            Map map = f60807a;
            if (map.containsKey(Integer.valueOf(orientation))) {
                return (Point) map.get(Integer.valueOf(orientation));
            }
        }
        Point point = new Point();
        point.x = 480;
        point.y = 320;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        StrictMode.setVmPolicy(StrictMode.VmPolicy.LAX);
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager != null) {
            Display defaultDisplay = windowManager.getDefaultDisplay();
            if (m54347b()) {
                Rect bounds = windowManager.getMaximumWindowMetrics().getBounds();
                point = new Point(bounds.width(), bounds.height());
            } else if (m54350d()) {
                defaultDisplay.getRealSize(point);
            } else {
                defaultDisplay.getSize(point);
            }
        }
        StrictMode.setVmPolicy(vmPolicy);
        f60807a.put(Integer.valueOf(orientation), point);
        return point;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m54347b() {
        return Build.VERSION.SDK_INT >= 30;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m54348c() {
        return Build.VERSION.SDK_INT >= 34;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m54349c(Context context) {
        PackageManager packageManager = context.getPackageManager();
        return packageManager.hasSystemFeature("android.hardware.type.foldable") || packageManager.hasSystemFeature("android.hardware.sensor.hinge_angle");
    }

    /* JADX INFO: renamed from: d */
    public static boolean m54350d() {
        return true;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m54351e() {
        return true;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m54352f() {
        return true;
    }

    /* JADX INFO: renamed from: g */
    public static boolean m54353g() {
        return Build.VERSION.SDK_INT >= 23;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m54354h() {
        return Build.VERSION.SDK_INT >= 24;
    }

    /* JADX INFO: renamed from: i */
    public static boolean m54355i() {
        return Build.VERSION.SDK_INT >= 26;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m54356j() {
        return Build.VERSION.SDK_INT >= 28;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m54357k() {
        return Build.VERSION.SDK_INT >= 29;
    }

    /* JADX INFO: renamed from: l */
    public static boolean m54358l() {
        return Build.VERSION.SDK_INT >= 33;
    }

    /* JADX INFO: renamed from: m */
    public static boolean m54359m() {
        return Build.VERSION.SDK_INT >= 31;
    }
}
