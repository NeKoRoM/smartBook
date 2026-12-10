package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.hj */
/* JADX INFO: loaded from: classes9.dex */
public final class C21737hj {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final List<g42> f153227a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22517tq f153228b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final WeakReference<ViewGroup> f153229c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final gh0 f153230d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private a40 f153231e;

    @JvmOverloads
    public C21737hj(@NotNull ViewGroup adViewGroup, @NotNull List<g42> friendlyOverlays, @NotNull C22517tq binder, @NotNull WeakReference<ViewGroup> adViewGroupReference, @NotNull gh0 binderPrivate, @Nullable a40 a40Var) {
        Intrinsics.m151744j(adViewGroup, "adViewGroup");
        Intrinsics.m151744j(friendlyOverlays, "friendlyOverlays");
        Intrinsics.m151744j(binder, "binder");
        Intrinsics.m151744j(adViewGroupReference, "adViewGroupReference");
        Intrinsics.m151744j(binderPrivate, "binderPrivate");
        this.f153227a = friendlyOverlays;
        this.f153228b = binder;
        this.f153229c = adViewGroupReference;
        this.f153230d = binderPrivate;
        this.f153231e = a40Var;
    }

    /* JADX INFO: renamed from: a */
    public final void m137030a() {
        ViewGroup viewGroup = this.f153229c.get();
        if (viewGroup != null) {
            if (this.f153231e == null) {
                Context context = viewGroup.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                a40 a40Var = new a40(context);
                a40Var.setTag("instream_ad_view");
                this.f153231e = a40Var;
                viewGroup.addView(this.f153231e, new ViewGroup.LayoutParams(-1, -1));
            }
            a40 a40Var2 = this.f153231e;
            if (a40Var2 != null) {
                this.f153230d.m136701a(a40Var2, this.f153227a);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m137031a(@Nullable w32 w32Var) {
        this.f153228b.m141157a(w32Var);
    }

    /* JADX INFO: renamed from: b */
    public final void m137032b() {
        a40 a40Var;
        ViewGroup viewGroup = this.f153229c.get();
        if (viewGroup != null && (a40Var = this.f153231e) != null) {
            viewGroup.removeView(a40Var);
        }
        this.f153231e = null;
        C22517tq c22517tq = this.f153228b;
        c22517tq.m141156a((ae2) null);
        c22517tq.m141161e();
        c22517tq.invalidateAdPlayer();
        c22517tq.m141154a();
    }

    /* JADX INFO: renamed from: c */
    public final void m137033c() {
        this.f153230d.m136700a();
    }

    /* JADX INFO: renamed from: d */
    public final void m137034d() {
        this.f153230d.m136702b();
    }
}
