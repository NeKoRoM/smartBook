package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.ch */
/* JADX INFO: loaded from: classes6.dex */
public final class C21409ch extends zh1 implements InterfaceC22318qh {

    /* JADX INFO: renamed from: A */
    @NotNull
    private final zk0 f151015A;

    /* JADX INFO: renamed from: B */
    @NotNull
    private final C21341bh f151016B;

    /* JADX INFO: renamed from: C */
    @NotNull
    private final s62 f151017C;

    /* JADX INFO: renamed from: D */
    @NotNull
    private final C21546eh f151018D;

    /* JADX INFO: renamed from: E */
    @NotNull
    private final C21479dh f151019E;

    /* JADX INFO: renamed from: F */
    @NotNull
    private final oc0 f151020F;

    /* JADX INFO: renamed from: G */
    @Nullable
    private InterfaceC21674gh f151021G;

    /* JADX INFO: renamed from: H */
    @Nullable
    private InterfaceC21674gh f151022H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C21409ch(@NotNull Context context, @NotNull zk0 adView, @NotNull C21341bh bannerAdListener, @NotNull C22874z4 adLoadingPhasesManager, @NotNull s62 videoEventController, @NotNull C21546eh bannerAdSizeValidator, @NotNull C21479dh adResponseControllerFactoryCreator, @NotNull oc0 htmlAdResponseReportManager) {
        super(context, adView, adLoadingPhasesManager);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adView, "adView");
        Intrinsics.m151744j(bannerAdListener, "bannerAdListener");
        Intrinsics.m151744j(adLoadingPhasesManager, "adLoadingPhasesManager");
        Intrinsics.m151744j(videoEventController, "videoEventController");
        Intrinsics.m151744j(bannerAdSizeValidator, "bannerAdSizeValidator");
        Intrinsics.m151744j(adResponseControllerFactoryCreator, "adResponseControllerFactoryCreator");
        Intrinsics.m151744j(htmlAdResponseReportManager, "htmlAdResponseReportManager");
        this.f151015A = adView;
        this.f151016B = bannerAdListener;
        this.f151017C = videoEventController;
        this.f151018D = bannerAdSizeValidator;
        this.f151019E = adResponseControllerFactoryCreator;
        this.f151020F = htmlAdResponseReportManager;
        m134929a(adView);
        bannerAdListener.m134439a(htmlAdResponseReportManager);
    }

    /* JADX INFO: renamed from: a */
    private static void m134929a(zk0 zk0Var) {
        zk0Var.setHorizontalScrollBarEnabled(false);
        zk0Var.setVerticalScrollBarEnabled(false);
        zk0Var.setVisibility(8);
        zk0Var.setBackgroundColor(0);
    }

    @NotNull
    /* JADX INFO: renamed from: A */
    public final s62 m134930A() {
        return this.f151017C;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22318qh
    /* JADX INFO: renamed from: a */
    public final void mo134931a(@Nullable AdImpressionData adImpressionData) {
        this.f151016B.m134437a(adImpressionData);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi, com.yandex.mobile.ads.impl.kk1.InterfaceC21939b
    /* JADX INFO: renamed from: a */
    public final void mo133680a(@NotNull C21976l7<String> adResponse) {
        Intrinsics.m151744j(adResponse, "adResponse");
        super.mo133680a((C21976l7) adResponse);
        this.f151020F.m139404a(adResponse);
        this.f151020F.m139403a(m134469e());
        InterfaceC21674gh interfaceC21674ghMo137011a = this.f151019E.m135466a(adResponse).mo137011a(this);
        this.f151022H = interfaceC21674ghMo137011a;
        interfaceC21674ghMo137011a.mo116366a(m134474j(), adResponse);
    }

    /* JADX INFO: renamed from: a */
    public final void m134932a(@Nullable od2 od2Var) {
        m134455a(this.f151016B);
        this.f151016B.m134440a(od2Var);
    }

    @Override // com.yandex.mobile.ads.impl.zh1, com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: c */
    public final void mo134466c() {
        super.mo134466c();
        this.f151016B.m134440a((od2) null);
        a92.m133872a(this.f151015A, true);
        this.f151015A.setVisibility(8);
        w92.m142369a((ViewGroup) this.f151015A);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: d */
    public final void mo134468d() {
        InterfaceC21674gh[] interfaceC21674ghArr = {this.f151021G, this.f151022H};
        for (int i3 = 0; i3 < 2; i3++) {
            InterfaceC21674gh interfaceC21674gh = interfaceC21674ghArr[i3];
            if (interfaceC21674gh != null) {
                interfaceC21674gh.mo116365a(m134474j());
            }
        }
        super.mo134468d();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22318qh
    public final void onLeftApplication() {
        this.f151016B.m134436a();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22318qh
    public final void onReturnedToApplication() {
        this.f151016B.m134442b();
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC21342bi
    /* JADX INFO: renamed from: s */
    public final void mo134483s() {
        super.mo134483s();
        InterfaceC21674gh interfaceC21674gh = this.f151021G;
        if (interfaceC21674gh != this.f151022H) {
            InterfaceC21674gh interfaceC21674gh2 = new InterfaceC21674gh[]{interfaceC21674gh}[0];
            if (interfaceC21674gh2 != null) {
                interfaceC21674gh2.mo116365a(m134474j());
            }
            this.f151021G = this.f151022H;
        }
        ms1 ms1VarM136574r = m134469e().m136574r();
        if (ms1.EnumC22089a.f155692d != (ms1VarM136574r != null ? ms1VarM136574r.mo138965a() : null) || this.f151015A.getLayoutParams() == null) {
            return;
        }
        this.f151015A.getLayoutParams().height = -2;
    }

    /* JADX INFO: renamed from: x */
    public final boolean m134933x() {
        C21976l7<String> c21976l7M134473i = m134473i();
        ms1 ms1VarM138403I = c21976l7M134473i != null ? c21976l7M134473i.m138403I() : null;
        if (ms1VarM138403I != null) {
            ms1 ms1VarM136574r = m134469e().m136574r();
            C21976l7<String> c21976l7M134473i2 = m134473i();
            if (c21976l7M134473i2 != null && ms1VarM136574r != null && os1.m139534a(m134474j(), c21976l7M134473i2, ms1VarM138403I, this.f151018D, ms1VarM136574r)) {
                return true;
            }
        }
        return false;
    }

    @Nullable
    /* JADX INFO: renamed from: y */
    public final String m134934y() {
        InterfaceC21674gh interfaceC21674gh = this.f151022H;
        if (interfaceC21674gh != null) {
            return interfaceC21674gh.getAdInfo();
        }
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: z */
    public final zk0 m134935z() {
        return this.f151015A;
    }
}
