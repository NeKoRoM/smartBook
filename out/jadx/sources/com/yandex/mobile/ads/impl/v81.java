package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.TimeUnit;
import kotlin.Function;
import kotlin.Unit;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
public final class v81 {

    /* JADX INFO: renamed from: g */
    @NotNull
    public static final C22618a f159803g = new C22618a(0);

    /* JADX INFO: renamed from: h */
    private static final long f159804h = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: i */
    @Nullable
    private static volatile v81 f159805i;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f159806a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final Handler f159807b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final u81 f159808c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final s81 f159809d;

    /* JADX INFO: renamed from: e */
    private boolean f159810e;

    /* JADX INFO: renamed from: f */
    private boolean f159811f;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v81$a */
    /* JADX INFO: loaded from: classes7.dex */
    @SourceDebugExtension
    public static final class C22618a {
        private C22618a() {
        }

        public /* synthetic */ C22618a(int i3) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final v81 m141951a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            v81 v81Var = v81.f159805i;
            if (v81Var == null) {
                synchronized (this) {
                    v81Var = v81.f159805i;
                    if (v81Var == null) {
                        v81Var = new v81(context, 0);
                        v81.f159805i = v81Var;
                    }
                }
            }
            return v81Var;
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.v81$b */
    /* JADX INFO: loaded from: classes.dex */
    /* synthetic */ class C22619b implements l32, FunctionAdapter {
        C22619b() {
        }

        @Override // com.yandex.mobile.ads.impl.l32
        /* JADX INFO: renamed from: b */
        public final void mo135689b() {
            v81.m141942a(v81.this);
        }

        public final boolean equals(@Nullable Object obj) {
            if ((obj instanceof l32) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m151739e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final Function<?> getFunctionDelegate() {
            return new FunctionReferenceImpl(0, v81.this, v81.class, "onOmSdkJsControllerLoaded", "onOmSdkJsControllerLoaded()V", 0);
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }
    }

    private v81(Context context) {
        this.f159806a = new Object();
        this.f159807b = new Handler(Looper.getMainLooper());
        this.f159808c = new u81(context);
        this.f159809d = new s81();
    }

    public /* synthetic */ v81(Context context, int i3) {
        this(context);
    }

    /* JADX INFO: renamed from: a */
    public static final void m141942a(v81 v81Var) {
        synchronized (v81Var.f159806a) {
            v81Var.f159811f = true;
            Unit unit = Unit.f175455a;
        }
        v81Var.m141947d();
        v81Var.f159809d.m140670b();
    }

    /* JADX INFO: renamed from: b */
    private final void m141943b() {
        boolean z2;
        synchronized (this.f159806a) {
            try {
                if (this.f159810e) {
                    z2 = false;
                } else {
                    z2 = true;
                    this.f159810e = true;
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            m141945c();
            this.f159808c.m141370a(new C22619b());
        }
    }

    /* JADX INFO: renamed from: c */
    private final void m141945c() {
        this.f159807b.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.iv2
            @Override // java.lang.Runnable
            public final void run() {
                v81.m141946c(this.f153936b);
            }
        }, f159804h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m141946c(v81 this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.f159808c.m141369a();
        synchronized (this$0.f159806a) {
            this$0.f159811f = true;
            Unit unit = Unit.f175455a;
        }
        this$0.m141947d();
        this$0.f159809d.m140670b();
    }

    /* JADX INFO: renamed from: d */
    private final void m141947d() {
        synchronized (this.f159806a) {
            this.f159807b.removeCallbacksAndMessages(null);
            this.f159810e = false;
            Unit unit = Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m141949a(@NotNull l32 listener) {
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f159806a) {
            try {
                this.f159809d.m140671b(listener);
                if (!this.f159809d.m140669a()) {
                    this.f159808c.m141369a();
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m141950b(@NotNull l32 listener) {
        boolean z2;
        Intrinsics.m151744j(listener, "listener");
        synchronized (this.f159806a) {
            try {
                z2 = this.f159811f;
                if (!z2) {
                    this.f159809d.m140668a(listener);
                }
                Unit unit = Unit.f175455a;
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z2) {
            listener.mo135689b();
        } else {
            m141943b();
        }
    }
}
