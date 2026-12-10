package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vn */
/* JADX INFO: loaded from: classes3.dex */
public final class C22638vn<V extends ViewGroup> implements InterfaceC21823iy<V>, InterfaceC21382c1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21976l7<?> f160005a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C21305b1 f160006b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final InterfaceC21559en f160007c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final InterfaceC22140np f160008d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final xz0 f160009e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final InterfaceC22269pt f160010f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final ay1 f160011g;

    /* JADX INFO: renamed from: h */
    @Nullable
    private InterfaceC21743hn f160012h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final rf1 f160013i;

    /* JADX INFO: renamed from: j */
    @NotNull
    private final InterfaceC21285an f160014j;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.vn$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final InterfaceC22140np f160015a;

        /* JADX INFO: renamed from: b */
        @NotNull
        private final InterfaceC22269pt f160016b;

        public a(@NotNull InterfaceC22140np mContentCloseListener, @NotNull InterfaceC22269pt mDebugEventsReporter) {
            Intrinsics.m151744j(mContentCloseListener, "mContentCloseListener");
            Intrinsics.m151744j(mDebugEventsReporter, "mDebugEventsReporter");
            this.f160015a = mContentCloseListener;
            this.f160016b = mDebugEventsReporter;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(@Nullable View view) {
            this.f160015a.mo135197f();
            this.f160016b.mo139862a(EnumC22209ot.f156457c);
        }
    }

    public C22638vn(@NotNull C21976l7<?> adResponse, @NotNull C21305b1 adActivityEventController, @NotNull InterfaceC21559en closeAppearanceController, @NotNull InterfaceC22140np contentCloseListener, @NotNull xz0 nativeAdControlViewProvider, @NotNull InterfaceC22269pt debugEventsReporter, @NotNull ay1 timeProviderContainer) {
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adActivityEventController, "adActivityEventController");
        Intrinsics.m151744j(closeAppearanceController, "closeAppearanceController");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdControlViewProvider, "nativeAdControlViewProvider");
        Intrinsics.m151744j(debugEventsReporter, "debugEventsReporter");
        Intrinsics.m151744j(timeProviderContainer, "timeProviderContainer");
        this.f160005a = adResponse;
        this.f160006b = adActivityEventController;
        this.f160007c = closeAppearanceController;
        this.f160008d = contentCloseListener;
        this.f160009e = nativeAdControlViewProvider;
        this.f160010f = debugEventsReporter;
        this.f160011g = timeProviderContainer;
        this.f160013i = timeProviderContainer.m134126e();
        this.f160014j = timeProviderContainer.m134123b();
    }

    /* JADX INFO: renamed from: a */
    private final void m142099a(View view, ProgressBar progressBar) {
        InterfaceC21743hn c22659vw;
        Long lM138432u = this.f160005a.m138432u();
        long jLongValue = lM138432u != null ? lM138432u.longValue() : 0L;
        if (progressBar != null) {
            c22659vw = new kf1(view, progressBar, new u10(), new C22197on(new C21536ec()), this.f160010f, this.f160013i, jLongValue);
        } else if (this.f160014j.mo134030a()) {
            c22659vw = new C22659vw(view, this.f160007c, this.f160010f, jLongValue, this.f160011g.m134124c());
        } else {
            c22659vw = null;
        }
        this.f160012h = c22659vw;
        if (c22659vw != null) {
            c22659vw.mo137066c();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
    /* JADX INFO: renamed from: a */
    public final void mo134620a() {
        InterfaceC21743hn interfaceC21743hn = this.f160012h;
        if (interfaceC21743hn != null) {
            interfaceC21743hn.mo137063a();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(@NotNull V container) {
        Intrinsics.m151744j(container, "container");
        View viewMo142923c = this.f160009e.mo142923c(container);
        ProgressBar progressBarMo142921a = this.f160009e.mo142921a(container);
        if (viewMo142923c != null) {
            this.f160006b.m134149a(this);
            Context context = viewMo142923c.getContext();
            int i3 = wp1.f160607l;
            wp1 wp1VarM142505a = wp1.C22708a.m142505a();
            Intrinsics.m151741g(context);
            un1 un1VarM142488a = wp1VarM142505a.m142488a(context);
            boolean z2 = false;
            boolean z3 = un1VarM142488a != null && un1VarM142488a.m141547m0();
            if (Intrinsics.m151739e(EnumC22152ny.DIV_KIT.m139264a(), this.f160005a.m138434w()) && z3) {
                z2 = true;
            }
            if (!z2) {
                viewMo142923c.setOnClickListener(new a(this.f160008d, this.f160010f));
            }
            m142099a(viewMo142923c, progressBarMo142921a);
            if (viewMo142923c.getTag() == null) {
                viewMo142923c.setTag(CampaignEx.JSON_NATIVE_VIDEO_CLOSE);
            }
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21382c1
    /* JADX INFO: renamed from: b */
    public final void mo134621b() {
        InterfaceC21743hn interfaceC21743hn = this.f160012h;
        if (interfaceC21743hn != null) {
            interfaceC21743hn.mo137065b();
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
        this.f160006b.m134151b(this);
        InterfaceC21743hn interfaceC21743hn = this.f160012h;
        if (interfaceC21743hn != null) {
            interfaceC21743hn.invalidate();
        }
    }
}
