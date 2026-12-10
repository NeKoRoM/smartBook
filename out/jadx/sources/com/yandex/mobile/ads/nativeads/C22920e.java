package com.yandex.mobile.ads.nativeads;

import com.yandex.mobile.ads.impl.C22018lr;
import com.yandex.mobile.ads.impl.InterfaceC21624fr;
import com.yandex.mobile.ads.impl.k11;
import com.yandex.mobile.ads.impl.le2;
import com.yandex.mobile.ads.impl.m11;
import com.yandex.mobile.ads.impl.me2;
import com.yandex.mobile.ads.impl.oe2;
import com.yandex.mobile.ads.impl.re2;
import com.yandex.mobile.ads.impl.sd2;
import com.yandex.mobile.ads.impl.se2;
import com.yandex.mobile.ads.impl.tk1;
import com.yandex.mobile.ads.impl.y01;
import com.yandex.mobile.ads.nativeads.video.InterfaceC22934a;
import com.yandex.mobile.ads.nativeads.video.InterfaceC22935b;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.yandex.mobile.ads.nativeads.e */
/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public class C22920e implements NativeAd, CustomClickable, InterfaceC22934a, m11 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final k11 f162157a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22922g f162158b;

    /* JADX INFO: renamed from: c */
    @NotNull
    private final re2 f162159c;

    public /* synthetic */ C22920e(k11 k11Var) {
        this(k11Var, new C22923h(), new C22922g(), new re2());
    }

    public C22920e(@NotNull k11 nativeAdPrivate, @NotNull C22923h nativePromoAdViewAdapter, @NotNull C22922g nativeAdViewBinderAdapter, @NotNull re2 nativeAdTypeConverter) {
        Intrinsics.m151744j(nativeAdPrivate, "nativeAdPrivate");
        Intrinsics.m151744j(nativePromoAdViewAdapter, "nativePromoAdViewAdapter");
        Intrinsics.m151744j(nativeAdViewBinderAdapter, "nativeAdViewBinderAdapter");
        Intrinsics.m151744j(nativeAdTypeConverter, "nativeAdTypeConverter");
        this.f162157a = nativeAdPrivate;
        this.f162158b = nativeAdViewBinderAdapter;
        this.f162159c = nativeAdTypeConverter;
    }

    @Override // com.yandex.mobile.ads.impl.m11
    @NotNull
    /* JADX INFO: renamed from: a */
    public final k11 mo138747a() {
        return this.f162157a;
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAd
    public final void addImageLoadingListener(@NotNull NativeAdImageLoadingListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f162157a.mo135217b(new oe2(listener));
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAd
    public final void bindNativeAd(@NotNull NativeAdViewBinder viewBinder) throws NativeAdException {
        Intrinsics.m151744j(viewBinder, "viewBinder");
        try {
            this.f162158b.getClass();
            this.f162157a.mo135215b(C22922g.m143654a(viewBinder));
        } catch (y01 e3) {
            throw new NativeAdException(e3.m142945a(), e3);
        } catch (Throwable th) {
            throw new NativeAdException("Ad binding failed with unexpected exception", th);
        }
    }

    public boolean equals(@Nullable Object obj) {
        return (obj instanceof C22920e) && Intrinsics.m151739e(((C22920e) obj).f162157a, this.f162157a);
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAd
    @NotNull
    public final NativeAdAssets getAdAssets() {
        return new le2(this.f162157a.getAdAssets());
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAd
    @NotNull
    public final NativeAdType getAdType() {
        re2 re2Var = this.f162159c;
        tk1 responseNativeType = this.f162157a.getAdType();
        re2Var.getClass();
        Intrinsics.m151744j(responseNativeType, "responseNativeType");
        int iOrdinal = responseNativeType.ordinal();
        if (iOrdinal == 0) {
            return NativeAdType.CONTENT;
        }
        if (iOrdinal == 1) {
            return NativeAdType.APP_INSTALL;
        }
        if (iOrdinal == 2) {
            return NativeAdType.MEDIA;
        }
        if (iOrdinal == 3) {
            return NativeAdType.CONTENT;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAd
    @Nullable
    public final String getInfo() {
        return this.f162157a.getInfo();
    }

    @Override // com.yandex.mobile.ads.nativeads.video.NativeAdVideoControllerProvider
    @Nullable
    public final InterfaceC22935b getNativeAdVideoController() {
        C22018lr nativeAdVideoController = this.f162157a.getNativeAdVideoController();
        if (nativeAdVideoController != null) {
            return new se2(nativeAdVideoController);
        }
        return null;
    }

    public int hashCode() {
        return this.f162157a.hashCode();
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAd
    public final void loadImages() {
        this.f162157a.loadImages();
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAd
    public final void removeImageLoadingListener(@NotNull NativeAdImageLoadingListener listener) {
        Intrinsics.m151744j(listener, "listener");
        this.f162157a.mo135212a(new oe2(listener));
    }

    @Override // com.yandex.mobile.ads.nativeads.CustomClickable
    public final void setCustomClickHandler(@Nullable CustomClickHandler customClickHandler) {
        this.f162157a.mo135213a(customClickHandler != null ? new C22918c(customClickHandler) : null);
    }

    @Override // com.yandex.mobile.ads.nativeads.NativeAd
    public final void setNativeAdEventListener(@Nullable NativeAdEventListener nativeAdEventListener) {
        InterfaceC21624fr me2Var;
        if (nativeAdEventListener instanceof ClosableNativeAdEventListener) {
            me2Var = new sd2((ClosableNativeAdEventListener) nativeAdEventListener);
        } else {
            me2Var = nativeAdEventListener != null ? new me2(nativeAdEventListener) : null;
        }
        this.f162157a.mo135211a(me2Var);
    }
}
