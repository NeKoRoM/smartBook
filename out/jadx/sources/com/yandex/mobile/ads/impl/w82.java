package com.yandex.mobile.ads.impl;

import android.annotation.SuppressLint;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public abstract class w82<V extends View, T> {

    /* JADX INFO: renamed from: b */
    static final /* synthetic */ KProperty<Object>[] f160451b = {C22170o9.m139387a(w82.class, "viewReference", "getViewReference()Landroid/view/View;", 0)};

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vh1 f160452a;

    public w82(@NotNull V view) {
        Intrinsics.m151744j(view, "view");
        this.f160452a = wh1.m142438a(view);
    }

    /* JADX INFO: renamed from: a */
    public void mo137816a() {
    }

    @SuppressLint({"ClickableViewAccessibility"})
    /* JADX INFO: renamed from: a */
    public void mo133954a(@NotNull V view) {
        Intrinsics.m151744j(view, "view");
        view.setVisibility(8);
        view.setOnClickListener(null);
        view.setOnTouchListener(null);
        view.setSelected(false);
    }

    /* JADX INFO: renamed from: a */
    public void mo136782a(@NotNull C22061me<?> asset, @NotNull z82 viewConfigurator, @Nullable T t2) {
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        View viewM142356b = m142356b();
        if (viewM142356b == null) {
            return;
        }
        viewConfigurator.mo135729a(viewM142356b, asset);
        viewConfigurator.mo135730a(asset, new y82(viewM142356b));
    }

    /* JADX INFO: renamed from: a */
    public abstract boolean mo133955a(@NotNull V v2, T t2);

    @Nullable
    /* JADX INFO: renamed from: b */
    public final V m142356b() {
        return (V) this.f160452a.getValue(this, f160451b[0]);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo133956b(@NotNull V v2, T t2);

    /* JADX INFO: renamed from: c */
    public final boolean m142357c() {
        View view = m142356b();
        if (view != null && !w92.m142375d(view)) {
            Intrinsics.m151744j(view, "view");
            if (view.getWidth() >= 1 && view.getHeight() >= 1) {
                return true;
            }
        }
        return false;
    }
}
