package com.yandex.mobile.ads.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ma */
/* JADX INFO: loaded from: classes9.dex */
public final class C22048ma {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final j20 f155414a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final j91 f155415b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C21894k0 f155416c;

    public /* synthetic */ C22048ma(j20 j20Var, j91 j91Var) {
        this(j20Var, j91Var, new C21894k0());
    }

    public C22048ma(@NotNull j20 eventListenerController, @NotNull j91 openUrlHandler, @NotNull C21894k0 activityContextProvider) {
        Intrinsics.m151744j(eventListenerController, "eventListenerController");
        Intrinsics.m151744j(openUrlHandler, "openUrlHandler");
        Intrinsics.m151744j(activityContextProvider, "activityContextProvider");
        this.f155414a = eventListenerController;
        this.f155415b = openUrlHandler;
        this.f155416c = activityContextProvider;
    }

    /* JADX INFO: renamed from: a */
    private final void m138821a(Context context, C22233pa c22233pa, C21530ea c21530ea) {
        new C21779ia(new C21916ka(context, c22233pa, new C21721ha(context, c22233pa), new C21851ja()).m138107a(), c22233pa, this.f155414a, this.f155415b, new Handler(Looper.getMainLooper())).m137389a(c21530ea.m135735c());
    }

    /* JADX INFO: renamed from: a */
    public final void m138822a(@NotNull View view, @NotNull C21530ea action) {
        Context context;
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(action, "action");
        this.f155416c.getClass();
        Intrinsics.m151744j(view, "view");
        while (true) {
            context = null;
            if (view == null) {
                break;
            }
            Context context2 = view.getContext();
            if (context2 instanceof Activity) {
                context = context2;
                break;
            } else {
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
        }
        if (context == null || !C21850j9.m137714a(context)) {
            return;
        }
        try {
            m138821a(context, new C22233pa(context), action);
        } catch (Throwable unused) {
        }
    }
}
