package com.yandex.mobile.ads.nativeads.template;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.MainThread;
import com.json.C13672kq;
import com.yandex.mobile.ads.impl.AbstractC22085mr;
import com.yandex.mobile.ads.impl.InterfaceC22459sr;
import com.yandex.mobile.ads.impl.ef2;
import com.yandex.mobile.ads.impl.jd2;
import com.yandex.mobile.ads.impl.kd2;
import com.yandex.mobile.ads.impl.m11;
import com.yandex.mobile.ads.nativeads.NativeAd;
import com.yandex.mobile.ads.nativeads.template.appearance.NativeTemplateAppearance;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB\u001b\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\r\u0010\u0011B%\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\b\u0001\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\r\u0010\u0014J\u0015\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u0015"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/template/NativeBannerView;", "Lcom/yandex/mobile/ads/impl/mr;", "Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance;", "templateAppearance", "", "applyAppearance", "(Lcom/yandex/mobile/ads/nativeads/template/appearance/NativeTemplateAppearance;)V", "Lcom/yandex/mobile/ads/nativeads/NativeAd;", C13672kq.f100979i, "setAd", "(Lcom/yandex/mobile/ads/nativeads/NativeAd;)V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroid/util/AttributeSet;", "attrs", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyleAttr", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@MainThread
public final class NativeBannerView extends AbstractC22085mr {

    /* JADX INFO: renamed from: K */
    @NotNull
    private final jd2 f162166K;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeBannerView(@NotNull Context context) {
        this(context, null);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.m151744j(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeBannerView(@NotNull Context context, @Nullable AttributeSet attributeSet, @AttrRes int i3) {
        super(context, attributeSet, i3, new NativeTemplateAppearance.Builder().build(), ef2.f151931a, kd2.f154614a, null, null, null, 448, null);
        Intrinsics.m151744j(context, "context");
        this.f162166K = new jd2();
    }

    public final void applyAppearance(@NotNull NativeTemplateAppearance templateAppearance) {
        Intrinsics.m151744j(templateAppearance, "templateAppearance");
        applyAppearance((InterfaceC22459sr) templateAppearance);
    }

    public final void setAd(@NotNull NativeAd nativeAd) {
        Intrinsics.m151744j(nativeAd, "nativeAd");
        this.f162166K.getClass();
        Intrinsics.m151744j(nativeAd, "nativeAd");
        if (!(nativeAd instanceof m11)) {
            throw new IllegalArgumentException("You should pass NativeAd received from native ad loader API.");
        }
        setAd(((m11) nativeAd).mo138747a());
    }
}
