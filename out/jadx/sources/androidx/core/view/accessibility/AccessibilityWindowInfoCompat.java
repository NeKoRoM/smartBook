package androidx.core.view.accessibility;

import android.graphics.Rect;
import android.graphics.Region;
import android.os.Build;
import android.os.LocaleList;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityWindowInfo;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.core.os.LocaleListCompat;

/* JADX INFO: loaded from: classes12.dex */
public class AccessibilityWindowInfoCompat {

    /* JADX INFO: renamed from: a */
    private final Object f36163a;

    /* JADX INFO: loaded from: classes5.dex */
    @RequiresApi
    private static class Api21Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static void m28455a(AccessibilityWindowInfo accessibilityWindowInfo, Rect rect) {
            accessibilityWindowInfo.getBoundsInScreen(rect);
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static AccessibilityWindowInfo m28456b(AccessibilityWindowInfo accessibilityWindowInfo, int i3) {
            return accessibilityWindowInfo.getChild(i3);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        static int m28457c(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getChildCount();
        }

        @DoNotInline
        /* JADX INFO: renamed from: d */
        static int m28458d(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: e */
        static int m28459e(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLayer();
        }

        @DoNotInline
        /* JADX INFO: renamed from: f */
        static AccessibilityWindowInfo m28460f(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getParent();
        }

        @DoNotInline
        /* JADX INFO: renamed from: g */
        static AccessibilityNodeInfo m28461g(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getRoot();
        }

        @DoNotInline
        /* JADX INFO: renamed from: h */
        static int m28462h(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getType();
        }

        @DoNotInline
        /* JADX INFO: renamed from: i */
        static boolean m28463i(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isAccessibilityFocused();
        }

        @DoNotInline
        /* JADX INFO: renamed from: j */
        static boolean m28464j(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isActive();
        }

        @DoNotInline
        /* JADX INFO: renamed from: k */
        static boolean m28465k(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isFocused();
        }

        @DoNotInline
        /* JADX INFO: renamed from: l */
        static AccessibilityWindowInfo m28466l() {
            return AccessibilityWindowInfo.obtain();
        }

        @DoNotInline
        /* JADX INFO: renamed from: m */
        static AccessibilityWindowInfo m28467m(AccessibilityWindowInfo accessibilityWindowInfo) {
            return AccessibilityWindowInfo.obtain(accessibilityWindowInfo);
        }
    }

    @RequiresApi
    private static class Api24Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static AccessibilityNodeInfo m28468a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getAnchor();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static CharSequence m28469b(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTitle();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api26Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static boolean m28470a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.isInPictureInPictureMode();
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class Api30Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static AccessibilityWindowInfo m28471a() {
            return new AccessibilityWindowInfo();
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @RequiresApi
    private static class Api33Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static int m28472a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getDisplayId();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        static void m28473b(AccessibilityWindowInfo accessibilityWindowInfo, Region region) {
            accessibilityWindowInfo.getRegionInScreen(region);
        }

        @DoNotInline
        /* JADX INFO: renamed from: c */
        public static AccessibilityNodeInfoCompat m28474c(Object obj, int i3) {
            return AccessibilityNodeInfoCompat.m28301h1(((AccessibilityWindowInfo) obj).getRoot(i3));
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @RequiresApi
    private static class Api34Impl {
        @DoNotInline
        /* JADX INFO: renamed from: a */
        static LocaleList m28475a(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getLocales();
        }

        @DoNotInline
        /* JADX INFO: renamed from: b */
        public static long m28476b(AccessibilityWindowInfo accessibilityWindowInfo) {
            return accessibilityWindowInfo.getTransitionTimeMillis();
        }
    }

    private AccessibilityWindowInfoCompat(Object obj) {
        this.f36163a = obj;
    }

    /* JADX INFO: renamed from: k */
    private static String m28443k(int i3) {
        if (i3 == 1) {
            return "TYPE_APPLICATION";
        }
        if (i3 == 2) {
            return "TYPE_INPUT_METHOD";
        }
        if (i3 != 3) {
            return i3 != 4 ? "<UNKNOWN>" : "TYPE_ACCESSIBILITY_OVERLAY";
        }
        return "TYPE_SYSTEM";
    }

    /* JADX INFO: renamed from: l */
    static AccessibilityWindowInfoCompat m28444l(Object obj) {
        if (obj != null) {
            return new AccessibilityWindowInfoCompat(obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    public void m28445a(Rect rect) {
        Api21Impl.m28455a((AccessibilityWindowInfo) this.f36163a, rect);
    }

    /* JADX INFO: renamed from: b */
    public int m28446b() {
        return Api21Impl.m28457c((AccessibilityWindowInfo) this.f36163a);
    }

    /* JADX INFO: renamed from: c */
    public int m28447c() {
        return Api21Impl.m28458d((AccessibilityWindowInfo) this.f36163a);
    }

    /* JADX INFO: renamed from: d */
    public int m28448d() {
        return Api21Impl.m28459e((AccessibilityWindowInfo) this.f36163a);
    }

    /* JADX INFO: renamed from: e */
    public LocaleListCompat m28449e() {
        return Build.VERSION.SDK_INT >= 34 ? LocaleListCompat.m27441j(Api34Impl.m28475a((AccessibilityWindowInfo) this.f36163a)) : LocaleListCompat.m27440e();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof AccessibilityWindowInfoCompat)) {
            return false;
        }
        AccessibilityWindowInfoCompat accessibilityWindowInfoCompat = (AccessibilityWindowInfoCompat) obj;
        Object obj2 = this.f36163a;
        if (obj2 == null) {
            return accessibilityWindowInfoCompat.f36163a == null;
        }
        return obj2.equals(accessibilityWindowInfoCompat.f36163a);
    }

    /* JADX INFO: renamed from: f */
    public AccessibilityWindowInfoCompat m28450f() {
        return m28444l(Api21Impl.m28460f((AccessibilityWindowInfo) this.f36163a));
    }

    /* JADX INFO: renamed from: g */
    public long m28451g() {
        if (Build.VERSION.SDK_INT >= 34) {
            return Api34Impl.m28476b((AccessibilityWindowInfo) this.f36163a);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: h */
    public int m28452h() {
        return Api21Impl.m28462h((AccessibilityWindowInfo) this.f36163a);
    }

    public int hashCode() {
        Object obj = this.f36163a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public boolean m28453i() {
        return Api21Impl.m28464j((AccessibilityWindowInfo) this.f36163a);
    }

    /* JADX INFO: renamed from: j */
    public boolean m28454j() {
        return Api21Impl.m28465k((AccessibilityWindowInfo) this.f36163a);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        Rect rect = new Rect();
        m28445a(rect);
        sb.append("AccessibilityWindowInfo[");
        sb.append("id=");
        sb.append(m28447c());
        sb.append(", type=");
        sb.append(m28443k(m28452h()));
        sb.append(", layer=");
        sb.append(m28448d());
        sb.append(", bounds=");
        sb.append(rect);
        sb.append(", focused=");
        sb.append(m28454j());
        sb.append(", active=");
        sb.append(m28453i());
        sb.append(", hasParent=");
        sb.append(m28450f() != null);
        sb.append(", hasChildren=");
        sb.append(m28446b() > 0);
        sb.append(", transitionTime=");
        sb.append(m28451g());
        sb.append(", locales=");
        sb.append(m28449e());
        sb.append(']');
        return sb.toString();
    }
}
