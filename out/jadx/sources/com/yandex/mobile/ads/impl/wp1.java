package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes5.dex */
@SourceDebugExtension
public final class wp1 {

    /* JADX INFO: renamed from: j */
    @NotNull
    private static final Object f160605j = new Object();

    /* JADX INFO: renamed from: k */
    @Nullable
    private static volatile wp1 f160606k;

    /* JADX INFO: renamed from: l */
    public static final /* synthetic */ int f160607l = 0;

    /* JADX INFO: renamed from: a */
    @Nullable
    private un1 f160608a;

    /* JADX INFO: renamed from: b */
    @Nullable
    private Boolean f160609b;

    /* JADX INFO: renamed from: c */
    @Nullable
    private Boolean f160610c;

    /* JADX INFO: renamed from: d */
    private boolean f160611d;

    /* JADX INFO: renamed from: e */
    private boolean f160612e;

    /* JADX INFO: renamed from: f */
    private boolean f160613f;

    /* JADX INFO: renamed from: g */
    private boolean f160614g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private Integer f160615h;

    /* JADX INFO: renamed from: i */
    private boolean f160616i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.wp1$a */
    @SourceDebugExtension
    public static final class C22708a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static wp1 m142505a() {
            wp1 wp1Var;
            wp1 wp1Var2 = wp1.f160606k;
            if (wp1Var2 != null) {
                return wp1Var2;
            }
            synchronized (wp1.f160605j) {
                wp1Var = wp1.f160606k;
                if (wp1Var == null) {
                    wp1Var = new wp1(0);
                    wp1.f160606k = wp1Var;
                }
            }
            return wp1Var;
        }
    }

    private wp1() {
        this.f160613f = true;
        this.f160614g = true;
    }

    public /* synthetic */ wp1(int i3) {
        this();
    }

    @Nullable
    /* JADX INFO: renamed from: c */
    public static void m142487c() {
        synchronized (f160605j) {
        }
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final un1 m142488a(@NotNull Context context) {
        un1 un1Var;
        Intrinsics.m151744j(context, "context");
        synchronized (f160605j) {
            try {
                if (this.f160608a == null) {
                    InterfaceC21290ap.f150023a.getClass();
                    this.f160608a = InterfaceC21290ap.a.m134067a(context).mo134065a();
                }
                un1Var = this.f160608a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return un1Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m142489a(@NotNull Context context, @NotNull un1 sdkConfiguration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(sdkConfiguration, "sdkConfiguration");
        synchronized (f160605j) {
            this.f160608a = sdkConfiguration;
            InterfaceC21290ap.f150023a.getClass();
            InterfaceC21290ap.a.m134067a(context).mo134066a(sdkConfiguration);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142490a(@Nullable Integer num) {
        synchronized (f160605j) {
            this.f160615h = num;
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m142491a(boolean z2) {
        synchronized (f160605j) {
            this.f160611d = z2;
            this.f160613f = z2;
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m142492b(boolean z2) {
        synchronized (f160605j) {
            this.f160611d = z2;
            this.f160612e = z2;
            this.f160613f = z2;
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m142493c(boolean z2) {
        synchronized (f160605j) {
            this.f160610c = Boolean.valueOf(z2);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m142494d(boolean z2) {
        synchronized (f160605j) {
            this.f160614g = z2;
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m142495d() {
        boolean z2;
        synchronized (f160605j) {
            z2 = this.f160616i;
        }
        return z2;
    }

    @Nullable
    /* JADX INFO: renamed from: e */
    public final Integer m142496e() {
        Integer num;
        synchronized (f160605j) {
            num = this.f160615h;
        }
        return num;
    }

    /* JADX INFO: renamed from: e */
    public final void m142497e(boolean z2) {
        synchronized (f160605j) {
            this.f160616i = z2;
            Unit unit = Unit.f175455a;
        }
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final Boolean m142498f() {
        Boolean bool;
        synchronized (f160605j) {
            bool = this.f160610c;
        }
        return bool;
    }

    /* JADX INFO: renamed from: f */
    public final void m142499f(boolean z2) {
        synchronized (f160605j) {
            this.f160609b = Boolean.valueOf(z2);
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: g */
    public final boolean m142500g() {
        boolean z2;
        synchronized (f160605j) {
            z2 = this.f160614g;
        }
        return z2;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m142501h() {
        boolean z2;
        synchronized (f160605j) {
            z2 = this.f160611d;
        }
        return z2;
    }

    /* JADX INFO: renamed from: i */
    public final boolean m142502i() {
        boolean z2;
        synchronized (f160605j) {
            z2 = this.f160612e;
        }
        return z2;
    }

    @Nullable
    /* JADX INFO: renamed from: j */
    public final Boolean m142503j() {
        Boolean bool;
        synchronized (f160605j) {
            bool = this.f160609b;
        }
        return bool;
    }

    /* JADX INFO: renamed from: k */
    public final boolean m142504k() {
        boolean z2;
        synchronized (f160605j) {
            z2 = this.f160613f;
        }
        return z2;
    }
}
