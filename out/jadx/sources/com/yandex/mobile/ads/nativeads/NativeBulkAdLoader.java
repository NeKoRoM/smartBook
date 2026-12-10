package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.yandex.mobile.ads.impl.C21882jr;
import com.yandex.mobile.ads.impl.te2;
import com.yandex.mobile.ads.impl.ze2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0013"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/NativeBulkAdLoader;", "", "Lcom/yandex/mobile/ads/nativeads/NativeBulkAdLoadListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setNativeBulkAdLoadListener", "(Lcom/yandex/mobile/ads/nativeads/NativeBulkAdLoadListener;)V", "Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration;", "nativeAdRequestConfiguration", "", "adsCount", "loadAds", "(Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration;I)V", "cancelLoading", "()V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@MainThread
@SourceDebugExtension
public final class NativeBulkAdLoader {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21882jr f162151a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22921f f162152b;

    public NativeBulkAdLoader(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f162151a = new C21882jr(context, new ze2(context));
        this.f162152b = new C22921f();
    }

    public final void cancelLoading() {
        this.f162151a.m137820a();
    }

    public final void loadAds(@NotNull NativeAdRequestConfiguration nativeAdRequestConfiguration, int adsCount) {
    }

    public final void setNativeBulkAdLoadListener(@Nullable NativeBulkAdLoadListener listener) {
        this.f162151a.m137825a(listener != null ? new te2(listener) : null);
    }
}
