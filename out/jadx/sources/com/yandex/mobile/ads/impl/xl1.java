package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes12.dex */
@SourceDebugExtension
public final class xl1<V extends ViewGroup> implements InterfaceC21823iy<V> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f160982a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21305b1 f160983b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC22140np f160984c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final xz0 f160985d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final c41 f160986e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ay1 f160987f;

    /* JADX INFO: renamed from: g */
    @Nullable
    private final d00 f160988g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final C22078mn f160989h;

    /* JADX INFO: renamed from: i */
    @Nullable
    private y80 f160990i;

    /* JADX INFO: renamed from: j */
    @Nullable
    private xl1<V>.C22768b f160991j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xl1$a */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class ViewOnClickListenerC22767a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC22140np f160992a;

        public ViewOnClickListenerC22767a(@NotNull InterfaceC22140np contentCloseListener) {
            Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
            this.f160992a = contentCloseListener;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(@Nullable View view) {
            this.f160992a.mo135197f();
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xl1$b */
    /* JADX INFO: loaded from: classes2.dex */
    private final class C22768b implements InterfaceC21382c1 {
        public C22768b() {
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
        /* JADX INFO: renamed from: a */
        public final void mo134620a() {
            y80 y80Var = ((xl1) xl1.this).f160990i;
            if (y80Var != null) {
                y80Var.resume();
            }
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
        /* JADX INFO: renamed from: b */
        public final void mo134621b() {
            y80 y80Var = ((xl1) xl1.this).f160990i;
            if (y80Var != null) {
                y80Var.pause();
            }
        }
    }

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.xl1$c */
    /* JADX INFO: loaded from: classes13.dex */
    private static final class C22769c implements InterfaceC22257pn {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final WeakReference<View> f160994a;

        @JvmOverloads
        public C22769c(@NotNull View closeView, @NotNull WeakReference<View> closeViewReference) {
            Intrinsics.m151744j(closeView, "closeView");
            Intrinsics.m151744j(closeViewReference, "closeViewReference");
            this.f160994a = closeViewReference;
        }

        @Override // com.yandex.mobile.ads.impl.InterfaceC22257pn
        /* JADX INFO: renamed from: a */
        public final void mo139843a() {
            View view = this.f160994a.get();
            if (view != null) {
                view.setVisibility(0);
            }
        }
    }

    @JvmOverloads
    public xl1(@NotNull C21976l7 adResponse, @NotNull C21305b1 adActivityEventController, @NotNull InterfaceC22140np contentCloseListener, @NotNull zz0 nativeAdControlViewProvider, @NotNull c41 nativeMediaContent, @NotNull ay1 timeProviderContainer, @Nullable d00 d00Var, @NotNull C22078mn closeControllerProvider) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adActivityEventController, "adActivityEventController");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdControlViewProvider, "nativeAdControlViewProvider");
        Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        Intrinsics.m151744j(closeControllerProvider, "closeControllerProvider");
        this.f160982a = adResponse;
        this.f160983b = adActivityEventController;
        this.f160984c = contentCloseListener;
        this.f160985d = nativeAdControlViewProvider;
        this.f160986e = nativeMediaContent;
        this.f160987f = timeProviderContainer;
        this.f160988g = d00Var;
        this.f160989h = closeControllerProvider;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        y80 i31Var;
        Intrinsics.m151744j(container, "container");
        View viewMo142923c = this.f160985d.mo142923c(container);
        if (viewMo142923c != null) {
            xl1<V>.C22768b c22768b = new C22768b();
            this.f160983b.m134149a(c22768b);
            this.f160991j = c22768b;
            Context context = viewMo142923c.getContext();
            int i3 = wp1.f160607l;
            wp1 wp1VarM142505a = wp1.C22708a.m142505a();
            Intrinsics.m151741g(context);
            un1 un1VarM142488a = wp1VarM142505a.m142488a(context);
            boolean z2 = false;
            boolean z3 = un1VarM142488a != null && un1VarM142488a.m141547m0();
            if (Intrinsics.m151739e(EnumC22152ny.DIV_KIT.m139264a(), this.f160982a.m138434w()) && z3) {
                z2 = true;
            }
            if (!z2) {
                viewMo142923c.setOnClickListener(new ViewOnClickListenerC22767a(this.f160984c));
            }
            viewMo142923c.setVisibility(8);
            C22769c closeShowListener = new C22769c(viewMo142923c, new WeakReference(viewMo142923c));
            C22078mn c22078mn = this.f160989h;
            C21976l7<?> adResponse = this.f160982a;
            c41 nativeMediaContent = this.f160986e;
            ay1 timeProviderContainer = this.f160987f;
            d00 d00Var = this.f160988g;
            c22078mn.getClass();
            Intrinsics.m151744j(adResponse, "adResponse");
            Intrinsics.m151744j(closeShowListener, "closeShowListener");
            Intrinsics.m151744j(nativeMediaContent, "nativeMediaContent");
            Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
            p51 p51VarM134710a = nativeMediaContent.m134710a();
            t61 t61VarM134711b = nativeMediaContent.m134711b();
            y80 y80Var = null;
            if (Intrinsics.m151739e(d00Var != null ? d00Var.m135177e() : null, EnumC22216oy.f156525d.m139718a()) && timeProviderContainer.m134123b().mo134030a()) {
                i31Var = new i31(adResponse, closeShowListener, timeProviderContainer);
            } else if (p51VarM134710a != null) {
                i31Var = new n51(adResponse, p51VarM134710a, closeShowListener, timeProviderContainer, adResponse.m138432u(), timeProviderContainer.m134124c(), timeProviderContainer.m134123b());
            } else if (t61VarM134711b != null) {
                i31Var = new r61(t61VarM134711b, closeShowListener);
            } else {
                i31Var = timeProviderContainer.m134123b().mo134030a() ? new i31(adResponse, closeShowListener, timeProviderContainer) : null;
            }
            if (i31Var != null) {
                i31Var.start();
                y80Var = i31Var;
            }
            this.f160990i = y80Var;
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        xl1<V>.C22768b c22768b = this.f160991j;
        if (c22768b != null) {
            this.f160983b.m134151b(c22768b);
        }
        y80 y80Var = this.f160990i;
        if (y80Var != null) {
            y80Var.invalidate();
        }
    }
}
