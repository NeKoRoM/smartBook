package androidx.webkit.internal;

import android.os.Build;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import org.chromium.support_lib_boundary.util.BoundaryInterfaceReflectionUtil;

/* JADX INFO: loaded from: classes3.dex */
public abstract class ApiFeature implements ConditionallySupportedFeature {

    /* JADX INFO: renamed from: c */
    private static final Set f48336c = new HashSet();

    /* JADX INFO: renamed from: a */
    private final String f48337a;

    /* JADX INFO: renamed from: b */
    private final String f48338b;

    /* JADX INFO: loaded from: classes14.dex */
    private static class LAZY_HOLDER {

        /* JADX INFO: renamed from: a */
        static final Set f48339a = new HashSet(Arrays.asList(WebViewGlueCommunicator.m41568d().mo41545a()));
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.ApiFeature$M */
    /* JADX INFO: loaded from: classes4.dex */
    public static class C3502M extends ApiFeature {
        C3502M(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: b */
        public final boolean mo41474b() {
            return Build.VERSION.SDK_INT >= 23;
        }
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.ApiFeature$N */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C3503N extends ApiFeature {
        C3503N(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: b */
        public final boolean mo41474b() {
            return Build.VERSION.SDK_INT >= 24;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class NoFramework extends ApiFeature {
        NoFramework(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: b */
        public final boolean mo41474b() {
            return false;
        }
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.ApiFeature$O */
    /* JADX INFO: loaded from: classes14.dex */
    public static class C3504O extends ApiFeature {
        C3504O(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: b */
        public final boolean mo41474b() {
            return Build.VERSION.SDK_INT >= 26;
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class O_MR1 extends ApiFeature {
        O_MR1(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: b */
        public final boolean mo41474b() {
            return Build.VERSION.SDK_INT >= 27;
        }
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.ApiFeature$P */
    /* JADX INFO: loaded from: classes12.dex */
    public static class C3505P extends ApiFeature {
        C3505P(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: b */
        public final boolean mo41474b() {
            return Build.VERSION.SDK_INT >= 28;
        }
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.ApiFeature$Q */
    /* JADX INFO: loaded from: classes13.dex */
    public static class C3506Q extends ApiFeature {
        C3506Q(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: b */
        public final boolean mo41474b() {
            return Build.VERSION.SDK_INT >= 29;
        }
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.ApiFeature$T */
    /* JADX INFO: loaded from: classes14.dex */
    public static class C3507T extends ApiFeature {
        C3507T(String str, String str2) {
            super(str, str2);
        }

        @Override // androidx.webkit.internal.ApiFeature
        /* JADX INFO: renamed from: b */
        public final boolean mo41474b() {
            return Build.VERSION.SDK_INT >= 33;
        }
    }

    ApiFeature(String str, String str2) {
        this.f48337a = str;
        this.f48338b = str2;
        f48336c.add(this);
    }

    /* JADX INFO: renamed from: d */
    public static Set m41472d() {
        return Collections.unmodifiableSet(f48336c);
    }

    @Override // androidx.webkit.internal.ConditionallySupportedFeature
    /* JADX INFO: renamed from: a */
    public String mo41473a() {
        return this.f48337a;
    }

    /* JADX INFO: renamed from: b */
    public abstract boolean mo41474b();

    /* JADX INFO: renamed from: c */
    public boolean mo41475c() {
        return BoundaryInterfaceReflectionUtil.m163603b(LAZY_HOLDER.f48339a, this.f48338b);
    }

    @Override // androidx.webkit.internal.ConditionallySupportedFeature
    public boolean isSupported() {
        return mo41474b() || mo41475c();
    }
}
