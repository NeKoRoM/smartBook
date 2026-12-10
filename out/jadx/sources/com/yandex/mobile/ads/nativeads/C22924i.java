package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.ht1;
import com.yandex.mobile.ads.impl.k11;
import com.yandex.mobile.ads.impl.y01;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.i */
/* JADX INFO: loaded from: classes.dex */
@SourceDebugExtension
public final class C22924i extends C22920e implements SliderAd {

    /* JADX INFO: renamed from: d */
    @NotNull
    private final ht1 f162162d;

    /* JADX INFO: renamed from: e */
    @NotNull
    private final C22922g f162163e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C22924i(@NotNull ht1 sliderAdPrivate, @NotNull C22922g nativeAdViewBinderAdapter) {
        super(sliderAdPrivate);
        Intrinsics.m151744j(sliderAdPrivate, "sliderAdPrivate");
        Intrinsics.m151744j(nativeAdViewBinderAdapter, "nativeAdViewBinderAdapter");
        this.f162162d = sliderAdPrivate;
        this.f162163e = nativeAdViewBinderAdapter;
    }

    @Override // com.yandex.mobile.ads.nativeads.SliderAd
    public final void bindSliderAd(@NotNull NativeAdViewBinder viewBinder) throws y01 {
        Intrinsics.m151744j(viewBinder, "viewBinder");
        this.f162163e.getClass();
        this.f162162d.mo135677a(C22922g.m143654a(viewBinder));
    }

    @Override // com.yandex.mobile.ads.nativeads.C22920e
    public final boolean equals(@Nullable Object obj) {
        return (obj instanceof C22924i) && Intrinsics.m151739e(((C22924i) obj).f162162d, this.f162162d);
    }

    @Override // com.yandex.mobile.ads.nativeads.SliderAd
    @NotNull
    public final List<NativeAd> getNativeAds() {
        ArrayList arrayListMo135680d = this.f162162d.mo135680d();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(arrayListMo135680d, 10));
        Iterator it = arrayListMo135680d.iterator();
        while (it.hasNext()) {
            arrayList.add(new C22920e((k11) it.next()));
        }
        return arrayList;
    }

    @Override // com.yandex.mobile.ads.nativeads.C22920e
    public final int hashCode() {
        return this.f162162d.hashCode();
    }
}
