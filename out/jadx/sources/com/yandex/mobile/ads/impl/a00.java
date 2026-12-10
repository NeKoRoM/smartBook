package com.yandex.mobile.ads.impl;

import android.content.Context;
import android.view.ViewGroup;
import com.monetization.ads.nativeads.ExtendedNativeAdView;
import com.yandex.div.DivDataTag;
import com.yandex.div.core.DivConfiguration;
import com.yandex.div.core.view2.Div2View;
import com.yandex.div2.DivData;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes4.dex */
public final class a00 implements InterfaceC21823iy<ExtendedNativeAdView> {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final DivData f149668a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22345qz f149669b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final DivConfiguration f149670c;

    /* JADX INFO: renamed from: d */
    @NotNull
    private final hj1 f149671d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final p00 f149672e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final C22153nz f149673f;

    public /* synthetic */ a00(DivData divData, C22345qz c22345qz, DivConfiguration divConfiguration, hj1 hj1Var) {
        this(divData, c22345qz, divConfiguration, hj1Var, new p00(), new C22153nz());
    }

    public a00(@NotNull DivData divData, @NotNull C22345qz divKitActionAdapter, @NotNull DivConfiguration divConfiguration, @NotNull hj1 reporter, @NotNull p00 divViewCreator, @NotNull C22153nz divDataTagCreator) {
        Intrinsics.m151744j(divData, "divData");
        Intrinsics.m151744j(divKitActionAdapter, "divKitActionAdapter");
        Intrinsics.m151744j(divConfiguration, "divConfiguration");
        Intrinsics.m151744j(reporter, "reporter");
        Intrinsics.m151744j(divViewCreator, "divViewCreator");
        Intrinsics.m151744j(divDataTagCreator, "divDataTagCreator");
        this.f149668a = divData;
        this.f149669b = divKitActionAdapter;
        this.f149670c = divConfiguration;
        this.f149671d = reporter;
        this.f149672e = divViewCreator;
        this.f149673f = divDataTagCreator;
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: a */
    public final void mo133662a(ViewGroup viewGroup) {
        ExtendedNativeAdView container = (ExtendedNativeAdView) viewGroup;
        Intrinsics.m151744j(container, "container");
        try {
            Context context = container.getContext();
            p00 p00Var = this.f149672e;
            Intrinsics.m151741g(context);
            DivConfiguration divConfiguration = this.f149670c;
            p00Var.getClass();
            Div2View div2ViewM139724a = p00.m139724a(context, divConfiguration);
            container.addView(div2ViewM139724a);
            this.f149673f.getClass();
            String string = UUID.randomUUID().toString();
            Intrinsics.m151743i(string, "toString(...)");
            div2ViewM139724a.m121000j0(this.f149668a, new DivDataTag(string));
            C22912zy.m143646a(div2ViewM139724a).m136794a(this.f149669b);
        } catch (Throwable th) {
            dl0.m135497b(new Object[0]);
            this.f149671d.reportError("Failed to bind DivKit", th);
        }
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21823iy
    /* JADX INFO: renamed from: c */
    public final void mo133663c() {
    }
}
