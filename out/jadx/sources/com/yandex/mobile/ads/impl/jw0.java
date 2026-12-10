package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes14.dex */
public final class jw0 {

    /* JADX INFO: renamed from: e */
    @NotNull
    public static final C21889a f154329e = new C21889a(0);

    /* JADX INFO: renamed from: f */
    @Nullable
    private static volatile jw0 f154330f;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Object f154331a = new Object();

    /* JADX INFO: renamed from: b */
    private volatile boolean f154332b = true;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21580f1 f154333c = new C21580f1();

    /* JADX INFO: renamed from: d */
    @NotNull
    private final wa1 f154334d = new wa1();

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.jw0$a */
    /* JADX INFO: loaded from: classes6.dex */
    @SourceDebugExtension
    public static final class C21889a {
        private C21889a() {
        }

        public /* synthetic */ C21889a(int i3) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final jw0 m137867a() {
            jw0 jw0Var = jw0.f154330f;
            if (jw0Var == null) {
                synchronized (this) {
                    jw0Var = jw0.f154330f;
                    if (jw0Var == null) {
                        jw0Var = new jw0();
                        jw0.f154330f = jw0Var;
                    }
                }
            }
            return jw0Var;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137866a(@NotNull Context context) throws nk0 {
        Intrinsics.m151744j(context, "context");
        if (this.f154332b) {
            synchronized (this.f154331a) {
                try {
                    if (this.f154332b) {
                        if (C21915k9.m138104a(context)) {
                            this.f154333c.m136062a(context);
                            this.f154334d.getClass();
                            wa1.m142379a(context);
                        }
                        this.f154332b = false;
                    }
                    Unit unit = Unit.f175455a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
