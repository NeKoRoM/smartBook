package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.View;
import com.monetization.ads.common.AdImpressionData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.impl.zg */
/* JADX INFO: loaded from: classes5.dex */
public final class C22892zg extends az1 {

    /* JADX INFO: renamed from: k */
    @NotNull
    private final zk0 f161907k;

    /* JADX INFO: renamed from: l */
    @NotNull
    private final InterfaceC22318qh f161908l;

    /* JADX INFO: renamed from: m */
    @NotNull
    private final so0 f161909m;

    /* JADX INFO: renamed from: n */
    private boolean f161910n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22892zg(@NotNull Context context, @NotNull C21976l7<String> adResponse, @NotNull C21645g3 adConfiguration, @NotNull zk0 adView, @NotNull InterfaceC22318qh bannerShowEventListener, @NotNull so0 mainThreadHandler) {
        super(context, new C22232p9(adView), adResponse, adConfiguration);
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(adConfiguration, "adConfiguration");
        Intrinsics.m151744j(adView, "adView");
        Intrinsics.m151744j(bannerShowEventListener, "bannerShowEventListener");
        Intrinsics.m151744j(mainThreadHandler, "mainThreadHandler");
        this.f161907k = adView;
        this.f161908l = bannerShowEventListener;
        this.f161909m = mainThreadHandler;
    }

    @Override // com.yandex.mobile.ads.impl.eg0.InterfaceC21545a
    /* JADX INFO: renamed from: a */
    public final void mo135790a(@Nullable AdImpressionData adImpressionData) {
        if (this.f161910n) {
            return;
        }
        this.f161910n = true;
        this.f161908l.mo134931a(adImpressionData);
    }

    @Override // com.yandex.mobile.ads.impl.az1
    /* JADX INFO: renamed from: a */
    protected final boolean mo134132a(int i3) {
        return w92.m142370a(this.f161907k.findViewById(2), i3);
    }

    @Override // com.yandex.mobile.ads.impl.AbstractC22762xh
    /* JADX INFO: renamed from: c */
    public final void mo142777c() {
        this.f161909m.m140793a();
        super.mo142777c();
    }

    @Override // com.yandex.mobile.ads.impl.az1
    /* JADX INFO: renamed from: k */
    protected final boolean mo134136k() {
        return w92.m142374c(this.f161907k.findViewById(2));
    }

    @Override // com.yandex.mobile.ads.impl.az1
    /* JADX INFO: renamed from: l */
    protected final boolean mo134137l() {
        View viewFindViewById = this.f161907k.findViewById(2);
        return viewFindViewById != null && w92.m142372b(viewFindViewById) >= 1;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22102n0
    public final void onLeftApplication() {
        this.f161908l.onLeftApplication();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC22102n0
    public final void onReturnedToApplication() {
        this.f161908l.onReturnedToApplication();
    }
}
