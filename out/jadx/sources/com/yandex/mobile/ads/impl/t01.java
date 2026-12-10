package com.yandex.mobile.ads.impl;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
public final class t01 {

    /* JADX INFO: renamed from: c */
    @NotNull
    private static final Object f158549c = new Object();

    /* JADX INFO: renamed from: d */
    @Nullable
    private static volatile t01 f158550d;

    /* JADX INFO: renamed from: e */
    public static final /* synthetic */ int f158551e = 0;

    /* JADX INFO: renamed from: a */
    @NotNull
    private final Handler f158552a;

    /* JADX INFO: renamed from: b */
    private boolean f158553b;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.t01$a */
    /* JADX INFO: loaded from: classes.dex */
    public static final class C22475a {
        @JvmStatic
        @NotNull
        /* JADX INFO: renamed from: a */
        public static t01 m140924a() {
            if (t01.f158550d == null) {
                synchronized (t01.f158549c) {
                    try {
                        if (t01.f158550d == null) {
                            t01.f158550d = new t01();
                        }
                        Unit unit = Unit.f175455a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
            t01 t01Var = t01.f158550d;
            if (t01Var != null) {
                return t01Var;
            }
            throw new IllegalArgumentException("Required value was null.");
        }
    }

    /* synthetic */ t01() {
        this(new Handler(Looper.getMainLooper()));
    }

    private t01(Handler handler) {
        this.f158552a = handler;
    }

    /* JADX INFO: renamed from: a */
    private final void m140918a(final View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 1) {
            if (!this.f158553b) {
                view.setAlpha(view.getAlpha() / 2);
                this.f158553b = true;
            }
            this.f158552a.postDelayed(new Runnable() { // from class: com.yandex.mobile.ads.impl.ht2
                @Override // java.lang.Runnable
                public final void run() {
                    t01.m140920a(this.f153317b, view);
                }
            }, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m140920a(t01 this$0, View view) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(view, "$view");
        if (this$0.f158553b) {
            view.setAlpha(view.getAlpha() * 2);
            this$0.f158553b = false;
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m140923b(@NotNull View view, @NotNull MotionEvent motionEvent) {
        Intrinsics.m151744j(view, "view");
        Intrinsics.m151744j(motionEvent, "motionEvent");
        if ((view instanceof TextView) || (view instanceof bh1)) {
            m140918a(view, motionEvent);
        }
    }
}
