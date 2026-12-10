package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes8.dex */
public final class rg0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final ea2 f157723a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22631vj f157724b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final C22663vy f157725c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final WeakHashMap<FrameLayout, WeakReference<C22562uj>> f157726d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final WeakHashMap<FrameLayout, WeakReference<tg0>> f157727e;

    public /* synthetic */ rg0() {
        this(new ea2(), new C22631vj(), new C22663vy());
    }

    public rg0(@NotNull ea2 descriptionCreator, @NotNull C22631vj borderViewManager, @NotNull C22663vy dimensionConverter) {
        Intrinsics.m151744j(descriptionCreator, "descriptionCreator");
        Intrinsics.m151744j(borderViewManager, "borderViewManager");
        Intrinsics.m151744j(dimensionConverter, "dimensionConverter");
        this.f157723a = descriptionCreator;
        this.f157724b = borderViewManager;
        this.f157725c = dimensionConverter;
        this.f157726d = new WeakHashMap<>();
        this.f157727e = new WeakHashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final void m140309a(@NotNull FrameLayout adView) {
        Intrinsics.m151744j(adView, "adView");
        WeakReference<C22562uj> weakReference = this.f157726d.get(adView);
        C22562uj c22562uj = weakReference != null ? weakReference.get() : null;
        if (c22562uj != null) {
            this.f157726d.remove(adView);
            adView.removeView(c22562uj);
        }
        WeakReference<tg0> weakReference2 = this.f157727e.get(adView);
        tg0 tg0Var = weakReference2 != null ? weakReference2.get() : null;
        if (tg0Var != null) {
            this.f157727e.remove(adView);
            adView.removeView(tg0Var);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m140310a(@NotNull FrameLayout adView, @NotNull c22 validationResult, boolean z2) {
        tg0 tg0Var;
        Intrinsics.m151744j(validationResult, "validationResult");
        Intrinsics.m151744j(adView, "adView");
        WeakReference<C22562uj> weakReference = this.f157726d.get(adView);
        C22562uj borderView = weakReference != null ? weakReference.get() : null;
        if (borderView == null) {
            Context context = adView.getContext();
            Intrinsics.m151743i(context, "getContext(...)");
            borderView = new C22562uj(context, this.f157725c, new s10());
            this.f157726d.put(adView, new WeakReference<>(borderView));
            adView.addView(borderView);
        }
        this.f157724b.getClass();
        Intrinsics.m151744j(borderView, "borderView");
        borderView.setColor(z2 ? -65536 : -16711936);
        if (!z2) {
            WeakReference<tg0> weakReference2 = this.f157727e.get(adView);
            tg0Var = weakReference2 != null ? weakReference2.get() : null;
            if (tg0Var != null) {
                this.f157727e.remove(adView);
                adView.removeView(tg0Var);
                return;
            }
            return;
        }
        WeakReference<tg0> weakReference3 = this.f157727e.get(adView);
        tg0Var = weakReference3 != null ? weakReference3.get() : null;
        if (tg0Var == null) {
            Context context2 = adView.getContext();
            Intrinsics.m151743i(context2, "getContext(...)");
            tg0Var = new tg0(context2, new C22663vy());
            this.f157727e.put(adView, new WeakReference<>(tg0Var));
            adView.addView(tg0Var);
        }
        this.f157723a.getClass();
        tg0Var.setDescription(ea2.m135736a(validationResult));
    }
}
