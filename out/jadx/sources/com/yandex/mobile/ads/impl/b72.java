package com.yandex.mobile.ads.impl;

import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
public final class b72 {

    /* JADX INFO: renamed from: c */
    @NotNull
    public static final C21314a f150225c = new C21314a(0);

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile b72 f150226d;

    /* JADX INFO: renamed from: a */
    private final Context f150227a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final wj1 f150228b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.b72$a */
    @SourceDebugExtension
    public static final class C21314a {
        private C21314a() {
        }

        public /* synthetic */ C21314a(int i3) {
            this();
        }

        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public final b72 m134237a(@NotNull Context context) {
            Intrinsics.m151744j(context, "context");
            b72 b72Var = b72.f150226d;
            if (b72Var == null) {
                synchronized (this) {
                    b72Var = b72.f150226d;
                    if (b72Var == null) {
                        b72Var = new b72(context, 0);
                        b72.f150226d = b72Var;
                    }
                }
            }
            return b72Var;
        }
    }

    private b72(Context context) {
        Context appContext = context.getApplicationContext();
        this.f150227a = appContext;
        Intrinsics.m151743i(appContext, "appContext");
        this.f150228b = dd2.m135434a(appContext, 4);
    }

    public /* synthetic */ b72(Context context, int i3) {
        this(context);
    }

    /* JADX INFO: renamed from: a */
    public final void m134236a(@NotNull String url) {
        Intrinsics.m151744j(url, "url");
        Context context = this.f150227a;
        Intrinsics.m151743i(context, "appContext");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(url, "url");
        this.f150228b.m142443a(new lb1(context, url, new ya2()));
    }
}
