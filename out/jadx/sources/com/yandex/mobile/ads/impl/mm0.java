package com.yandex.mobile.ads.impl;

import android.content.Context;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import com.yandex.mobile.ads.C21220R;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
public final class mm0 implements da0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final InterfaceC21823iy<ExtendedNativeAdView> f155571a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final hj1 f155572b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final hk1 f155573c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final C21947ko f155574d;

    public mm0(@NotNull C22638vn adTypeSpecificBinder, @NotNull hj1 reporter, @NotNull hk1 resourceUtils, @NotNull C21947ko commonComponentsBinderProvider) {
        Intrinsics.m151744j(adTypeSpecificBinder, "adTypeSpecificBinder");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(resourceUtils, "resourceUtils");
        Intrinsics.m151744j(commonComponentsBinderProvider, "commonComponentsBinderProvider");
        this.f155571a = adTypeSpecificBinder;
        this.f155572b = reporter;
        this.f155573c = resourceUtils;
        this.f155574d = commonComponentsBinderProvider;
    }

    @Override // com.yandex.mobile.ads.impl.da0
    @NotNull
    /* JADX INFO: renamed from: a */
    public final pm0<ExtendedNativeAdView> mo135296a(@NotNull Context context, @NotNull C21976l7<?> adResponse, @NotNull k11 nativeAdPrivate, @NotNull InterfaceC22140np contentCloseListener, @NotNull InterfaceC21624fr nativeAdEventListener, @NotNull C21305b1 eventController) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(adResponse, "adResponse");
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(contentCloseListener, "contentCloseListener");
        Intrinsics.m151744j(nativeAdEventListener, "nativeAdEventListener");
        Intrinsics.m151744j(eventController, "eventController");
        C21563er adAssets = nativeAdPrivate.getAdAssets();
        hk1 hk1Var = this.f155573c;
        int i3 = C21220R.dimen.monetization_ads_internal_landscape_vertical_icon_size;
        hk1Var.getClass();
        Intrinsics.m151744j(context, "context");
        C22390ro c22390ro = new C22390ro(adAssets, MathKt.m151831d(context.getResources().getDimension(i3)));
        C21947ko c21947ko = this.f155574d;
        InterfaceC21823iy<ExtendedNativeAdView> interfaceC21823iy = this.f155571a;
        hj1 hj1Var = this.f155572b;
        c21947ko.getClass();
        C22258po c22258po = new C22258po(c22390ro, C21947ko.m138294a(nativeAdPrivate, contentCloseListener, nativeAdEventListener, interfaceC21823iy, hj1Var), new gq0(adAssets, new wz0(), new hq0(adAssets)), new ob1(adAssets, new gz0(), new jz0()), new hb2(), new C22135nl(nativeAdPrivate, new jz0()));
        C21563er adAssets2 = nativeAdPrivate.getAdAssets();
        hk1 hk1Var2 = this.f155573c;
        int i4 = C21220R.dimen.f149511xdb402ab0;
        hk1Var2.getClass();
        Intrinsics.m151744j(context, "context");
        return new pm0<>(C21220R.layout.f149526x3ece323, c22258po, new C22333qo(new p91(2), new nq0(adAssets2, MathKt.m151831d(context.getResources().getDimension(i4)), new hq0(adAssets2))));
    }
}
