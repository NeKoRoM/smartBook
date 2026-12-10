package com.yandex.mobile.ads.instream;

import android.content.Context;
import androidx.annotation.MainThread;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.yandex.mobile.ads.impl.be2;
import com.yandex.mobile.ads.impl.cf1;
import com.yandex.mobile.ads.impl.fe2;
import com.yandex.mobile.ads.impl.vh0;
import com.yandex.mobile.ads.impl.ze2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m150671d2 = {"Lcom/yandex/mobile/ads/instream/InstreamAdLoader;", "Lcom/yandex/mobile/ads/impl/cf1;", "Landroid/content/Context;", "context", "Lcom/yandex/mobile/ads/instream/InstreamAdRequestConfiguration;", "configuration", "", "loadInstreamAd", "(Landroid/content/Context;Lcom/yandex/mobile/ads/instream/InstreamAdRequestConfiguration;)V", "Lcom/yandex/mobile/ads/instream/InstreamAdLoadListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setInstreamAdLoadListener", "(Lcom/yandex/mobile/ads/instream/InstreamAdLoadListener;)V", "<init>", "(Landroid/content/Context;)V", "mobileads_externalRelease"}, m150672k = 1, m150673mv = {1, 9, 0})
@MainThread
@SourceDebugExtension
public final class InstreamAdLoader extends cf1 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private final vh0 f162099a;

    public InstreamAdLoader(@NotNull Context context) {
        Intrinsics.m151744j(context, "context");
        this.f162099a = new vh0(context, new ze2(context));
    }

    public final void loadInstreamAd(@NotNull Context context, @NotNull InstreamAdRequestConfiguration configuration) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(configuration, "configuration");
        this.f162099a.m142005a(new fe2(configuration));
    }

    public final void setInstreamAdLoadListener(@Nullable InstreamAdLoadListener listener) {
        this.f162099a.m142007a(listener != null ? new be2(listener) : null);
    }
}
