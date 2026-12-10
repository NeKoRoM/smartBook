package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.gj */
/* JADX INFO: loaded from: classes3.dex */
public final class C21676gj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<g42> f152815a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22517tq f152816b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final WeakReference<ViewGroup> f152817c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final gh0 f152818d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private a40 f152819e;

    @JvmOverloads
    public C21676gj(@NotNull ViewGroup adViewGroup, @NotNull List<g42> friendlyOverlays, @NotNull C22517tq binder, @NotNull WeakReference<ViewGroup> adViewGroupReference, @NotNull gh0 binderPrivate, @Nullable a40 a40Var) {
        Intrinsics.m151744j(adViewGroup, "adViewGroup");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        Intrinsics.m151744j(binder, "binder");
        Intrinsics.m151744j(adViewGroupReference, "adViewGroupReference");
        Intrinsics.m151744j(binderPrivate, "binderPrivate");
        this.f152815a = friendlyOverlays;
        this.f152816b = binder;
        this.f152817c = adViewGroupReference;
        this.f152818d = binderPrivate;
        this.f152819e = a40Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m136714a() {
        ViewGroup viewGroup = this.f152817c.get();
        if (viewGroup != null) {
            if (this.f152819e == null) {
                Context context = viewGroup.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                this.f152819e = new a40(context);
                viewGroup.addView(this.f152819e, new ViewGroup.LayoutParams(-1, -1));
            }
            a40 a40Var = this.f152819e;
            if (a40Var != null) {
                this.f152818d.m136701a(a40Var, this.f152815a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m136715a(@Nullable w32 w32Var) {
        this.f152816b.m141157a(w32Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m136716b() {
        a40 a40Var;
        ViewGroup viewGroup = this.f152817c.get();
        if (viewGroup != null && (a40Var = this.f152819e) != null) {
            viewGroup.removeView(a40Var);
        }
        this.f152819e = null;
        C22517tq c22517tq = this.f152816b;
        c22517tq.m141156a((ae2) null);
        c22517tq.m141161e();
        c22517tq.invalidateAdPlayer();
        c22517tq.m141154a();
    }

    /* JADX INFO: renamed from: c */
    public final void m136717c() {
        this.f152818d.m136700a();
    }

    /* JADX INFO: renamed from: d */
    public final void m136718d() {
        this.f152818d.m136702b();
    }
}
