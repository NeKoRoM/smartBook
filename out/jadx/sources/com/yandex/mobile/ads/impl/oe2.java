package com.yandex.mobile.ads.impl;

import com.monetization.ads.core.utils.CallbackStackTraceMarker;
import com.yandex.mobile.ads.nativeads.NativeAdImageLoadingListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
public final class oe2 implements InterfaceC21748hr {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final NativeAdImageLoadingListener f156273a;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.oe2$a */
    /* JADX INFO: loaded from: classes14.dex */
    static final class C22183a extends Lambda implements Function0<Unit> {
        C22183a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            oe2.this.f156273a.onFinishLoadingImages();
            return Unit.f175455a;
        }
    }

    public oe2(@NotNull NativeAdImageLoadingListener imageLoadingListener) {
        Intrinsics.m151744j(imageLoadingListener, "imageLoadingListener");
        this.f156273a = imageLoadingListener;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof oe2) && Intrinsics.m151739e(this.f156273a, ((oe2) obj).f156273a);
    }

    public final int hashCode() {
        return this.f156273a.hashCode();
    }

    @Override // com.yandex.mobile.ads.impl.InterfaceC21748hr
    public final void onFinishLoadingImages() {
        new CallbackStackTraceMarker(new C22183a());
    }

    @NotNull
    public final String toString() {
        return "YandexNativeAdImageLoadingListenerAdapter(imageLoadingListener=" + this.f156273a + ")";
    }
}
