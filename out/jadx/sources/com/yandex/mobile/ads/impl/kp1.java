package com.yandex.mobile.ads.impl;

import android.view.View;
import com.monetization.ads.nativeads.CustomizableMediaView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.Delegates;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@SourceDebugExtension
public final class kp1 extends ps0 {

    /* JADX INFO: renamed from: j */
    static final /* synthetic */ KProperty<Object>[] f154746j = {Reflection.m151771f(new MutablePropertyReference1Impl(kp1.class, "weakMediaView", "getWeakMediaView()Lcom/monetization/ads/nativeads/CustomizableMediaView;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(kp1.class, "weakMediaValue", "getWeakMediaValue()Lcom/monetization/ads/network/model/MediaValue;", 0)), Reflection.m151771f(new MutablePropertyReference1Impl(kp1.class, "currentViewAdapter", "getCurrentViewAdapter()Lcom/monetization/ads/nativeads/assetadapter/viewadapter/MediaViewAdapter;", 0))};

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ps0 f154747d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final ps0 f154748e;

    /* JADX INFO: renamed from: f */
    @NotNull
    private final ls1 f154749f;

    /* JADX INFO: renamed from: g */
    @NotNull
    private final vh1 f154750g;

    /* JADX INFO: renamed from: h */
    @NotNull
    private final vh1 f154751h;

    /* JADX INFO: renamed from: i */
    @NotNull
    private final mp1 f154752i;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kp1$a */
    /* JADX INFO: loaded from: classes9.dex */
    private static final class C21949a implements CustomizableMediaView.InterfaceC17682a {

        /* JADX INFO: renamed from: a */
        @NotNull
        private final WeakReference<kp1> f154753a;

        public C21949a(@NotNull WeakReference<kp1> weakSdkMediaViewVideoWithFallbackAdapter) {
            Intrinsics.m151744j(weakSdkMediaViewVideoWithFallbackAdapter, "weakSdkMediaViewVideoWithFallbackAdapter");
            this.f154753a = weakSdkMediaViewVideoWithFallbackAdapter;
        }

        @Override // com.monetization.ads.nativeads.CustomizableMediaView.InterfaceC17682a
        /* JADX INFO: renamed from: a */
        public final void mo116379a(int i3, int i4) {
            kp1 kp1Var = this.f154753a.get();
            if (kp1Var != null) {
                ls1 ls1Var = kp1Var.f154749f;
                if (i3 < ls1Var.m138650b() || i4 < ls1Var.m138649a()) {
                    kp1.m138301a(kp1Var, kp1Var.f154748e);
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kp1(@NotNull CustomizableMediaView mediaView, @NotNull jp1 videoViewAdapter, @NotNull ps0 fallbackAdapter, @NotNull ws0 mediaViewRenderController, @NotNull ls1 fallbackSize) {
        super(mediaView, mediaViewRenderController);
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(videoViewAdapter, "videoViewAdapter");
        Intrinsics.m151744j(fallbackAdapter, "fallbackAdapter");
        Intrinsics.m151744j(mediaViewRenderController, "mediaViewRenderController");
        Intrinsics.m151744j(fallbackSize, "fallbackSize");
        this.f154747d = videoViewAdapter;
        this.f154748e = fallbackAdapter;
        this.f154749f = fallbackSize;
        this.f154750g = wh1.m142438a(null);
        this.f154751h = wh1.m142438a(null);
        Delegates delegates = Delegates.f175996a;
        this.f154752i = new mp1(videoViewAdapter, this);
        mediaView.setOnSizeChangedListener$mobileads_externalRelease(new C21949a(new WeakReference(this)));
    }

    /* JADX INFO: renamed from: a */
    public static final void m138301a(kp1 kp1Var, ps0 ps0Var) {
        kp1Var.f154752i.setValue(kp1Var, f154746j[2], ps0Var);
    }

    /* JADX INFO: renamed from: c */
    public static final ms0 m138303c(kp1 kp1Var) {
        return (ms0) kp1Var.f154751h.getValue(kp1Var, f154746j[1]);
    }

    /* JADX INFO: renamed from: d */
    public static final CustomizableMediaView m138304d(kp1 kp1Var) {
        return (CustomizableMediaView) kp1Var.f154750g.getValue(kp1Var, f154746j[0]);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo137816a() {
        this.f154752i.getValue(this, f154746j[2]).mo137816a();
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133954a(View view) {
        CustomizableMediaView view2 = (CustomizableMediaView) view;
        Intrinsics.m151744j(view2, "view");
        this.f154747d.mo133954a(view2);
        this.f154748e.mo133954a(view2);
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136780a(@NotNull CustomizableMediaView mediaView) {
        Intrinsics.m151744j(mediaView, "mediaView");
        this.f154747d.mo136780a(mediaView);
        this.f154748e.mo136780a(mediaView);
    }

    @Override // com.yandex.mobile.ads.impl.ps0, com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo133956b(@NotNull CustomizableMediaView mediaView, @NotNull ms0 value) {
        Intrinsics.m151744j(mediaView, "mediaView");
        Intrinsics.m151744j(value, "value");
        vh1 vh1Var = this.f154750g;
        KProperty<?>[] kPropertyArr = f154746j;
        vh1Var.setValue(this, kPropertyArr[0], mediaView);
        this.f154751h.setValue(this, kPropertyArr[1], value);
        this.f154752i.getValue(this, kPropertyArr[2]).mo133956b(mediaView, value);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final void mo136782a(C22061me asset, z82 viewConfigurator, ms0 ms0Var) {
        ms0 ms0Var2 = ms0Var;
        Intrinsics.m151744j(asset, "asset");
        Intrinsics.m151744j(viewConfigurator, "viewConfigurator");
        this.f154747d.mo136782a(asset, viewConfigurator, ms0Var2);
        this.f154748e.mo136782a(asset, viewConfigurator, ms0Var2);
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    /* JADX INFO: renamed from: a */
    public final void mo136783a(@NotNull ms0 mediaValue) {
        Intrinsics.m151744j(mediaValue, "mediaValue");
        this.f154752i.getValue(this, f154746j[2]).mo136783a(mediaValue);
    }

    @Override // com.yandex.mobile.ads.impl.w82
    /* JADX INFO: renamed from: a */
    public final boolean mo133955a(View view, ms0 ms0Var) {
        CustomizableMediaView view2 = (CustomizableMediaView) view;
        ms0 value = ms0Var;
        Intrinsics.m151744j(view2, "view");
        Intrinsics.m151744j(value, "value");
        return this.f154752i.getValue(this, f154746j[2]).mo133955a(view2, value);
    }

    @Override // com.yandex.mobile.ads.impl.ps0
    @NotNull
    /* JADX INFO: renamed from: d */
    public final ps0.EnumC22268a mo136784d() {
        return this.f154752i.getValue(this, f154746j[2]).mo136784d();
    }
}
