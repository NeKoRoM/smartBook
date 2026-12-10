package com.yandex.mobile.ads.nativeads;

import android.content.Context;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.yandex.mobile.ads.impl.C21882jr;
import com.yandex.mobile.ads.impl.InterfaceC21812ir;
import com.yandex.mobile.ads.impl.pe2;
import com.yandex.mobile.ads.impl.ue2;
import com.yandex.mobile.ads.impl.ze2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u0011"}, m150671d2 = {"Lcom/yandex/mobile/ads/nativeads/NativeAdLoader;", "", "Lcom/yandex/mobile/ads/nativeads/NativeAdLoadListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "", "setNativeAdLoadListener", "(Lcom/yandex/mobile/ads/nativeads/NativeAdLoadListener;)V", "Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration;", "nativeAdRequestConfiguration", "loadAd", "(Lcom/yandex/mobile/ads/nativeads/NativeAdRequestConfiguration;)V", "cancelLoading", "()V", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@MainThread
@SourceDebugExtension
public class NativeAdLoader {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final C21882jr f162122a;

    /* JADX INFO: renamed from: b */
    @NotNull
    private final C22921f f162123b;

    public NativeAdLoader(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f162122a = new C21882jr(context, new ze2(context));
        this.f162123b = new C22921f();
    }

    public final void cancelLoading() {
        this.f162122a.m137820a();
    }

    public final void loadAd(@NotNull NativeAdRequestConfiguration nativeAdRequestConfiguration) {
    }

    public final void setNativeAdLoadListener(@Nullable NativeAdLoadListener listener) {
        InterfaceC21812ir pe2Var;
        if (listener instanceof InterfaceC22916a) {
            pe2Var = new ue2((InterfaceC22916a) listener);
        } else {
            pe2Var = listener != null ? new pe2(listener) : null;
        }
        this.f162122a.m137822a(pe2Var);
    }
}
