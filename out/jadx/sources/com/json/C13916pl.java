package com.json;

import android.app.Activity;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.json.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.json.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.json.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.pl */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u001b\u0012\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007J\b\u0010\t\u001a\u00020\u0005H\u0014J\b\u0010\n\u001a\u00020\u0005H\u0016J\u0018\u0010\u000f\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016R(\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R(\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006!"}, m150671d2 = {"Lcom/ironsource/pl;", "Lcom/ironsource/x;", "Lcom/ironsource/mediationsdk/adunit/adapter/listener/NativeAdListener;", "Lcom/ironsource/f0;", "adInstancePresenter", "", "a", "Lcom/ironsource/il;", "nativeAdBinder", "y", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "adapterNativeAdData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAdViewBinder", "onAdLoadSuccess", "<set-?>", "v", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "w", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "H", "()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/y;", "instanceData", "Lcom/ironsource/b0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/y;Lcom/ironsource/b0;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13916pl extends AbstractC14235x implements NativeAdListener {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    @Nullable
    private AdapterNativeAdData adapterNativeAdData;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    @Nullable
    private AdapterNativeAdViewBinder nativeAdViewBinder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13916pl(@NotNull C13897p2 adTools, @NotNull AdInstanceData instanceData, @NotNull InterfaceC13308b0 listener) {
        super(adTools, instanceData, listener);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(instanceData, "instanceData");
        Intrinsics.m151744j(listener, "listener");
    }

    @Nullable
    /* JADX INFO: renamed from: G, reason: from getter */
    public final AdapterNativeAdData getAdapterNativeAdData() {
        return this.adapterNativeAdData;
    }

    @Nullable
    /* JADX INFO: renamed from: H, reason: from getter */
    public final AdapterNativeAdViewBinder getNativeAdViewBinder() {
        return this.nativeAdViewBinder;
    }

    @Override // com.json.AbstractC14235x
    /* JADX INFO: renamed from: a */
    public void mo97240a(@NotNull InterfaceC13462f0 adInstancePresenter) {
        Intrinsics.m151744j(adInstancePresenter, "adInstancePresenter");
        adInstancePresenter.mo94510a(this);
    }

    /* JADX INFO: renamed from: a */
    public final void m97482a(@NotNull C13594il nativeAdBinder) {
        Intrinsics.m151744j(nativeAdBinder, "nativeAdBinder");
        nativeAdBinder.m95369a(this.adapterNativeAdData);
        nativeAdBinder.m95370a(this.nativeAdViewBinder);
    }

    @Override // com.json.AbstractC14235x
    /* JADX INFO: renamed from: b */
    public void mo97483b() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(getInstanceSignature());
        if (m98857f() == null) {
            ironLog.warning("adapter == null");
            return;
        }
        try {
            if (m98857f() instanceof AdapterNativeAdInterface) {
                Object objM98857f = m98857f();
                Intrinsics.m151742h(objM98857f, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                ((AdapterNativeAdInterface) objM98857f).destroyAd(getCurrentAdData());
            } else {
                ironLog.error(m98850a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "destroyNativeAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m98850a(str));
            getAdTools().getEventSender().getTroubleshoot().m98579f(str);
        }
        super.mo97483b();
    }

    @Override // com.json.mediationsdk.adunit.adapter.listener.NativeAdListener
    public void onAdLoadSuccess(@NotNull AdapterNativeAdData adapterNativeAdData, @NotNull AdapterNativeAdViewBinder nativeAdViewBinder) {
        Intrinsics.m151744j(adapterNativeAdData, "adapterNativeAdData");
        Intrinsics.m151744j(nativeAdViewBinder, "nativeAdViewBinder");
        this.adapterNativeAdData = adapterNativeAdData;
        this.nativeAdViewBinder = nativeAdViewBinder;
        super.onAdLoadSuccess();
    }

    @Override // com.json.AbstractC14235x
    /* JADX INFO: renamed from: y */
    protected void mo97241y() {
        if (!(m98857f() instanceof AdapterNativeAdInterface)) {
            IronLog.INTERNAL.error(m98850a("adapter not instance of AdapterNativeAdInterface"));
            return;
        }
        AdData currentAdData = getCurrentAdData();
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            IronLog.INTERNAL.error(m98850a("activity must not be null"));
            getAdTools().getEventSender().getTroubleshoot().m98579f("activity must not be null");
            return;
        }
        Object objM98857f = m98857f();
        Intrinsics.m151742h(objM98857f, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
        Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
        Intrinsics.m151743i(currentActiveActivity, "getInstance().currentActiveActivity");
        ((AdapterNativeAdInterface) objM98857f).loadAd(currentAdData, currentActiveActivity, this);
    }
}
