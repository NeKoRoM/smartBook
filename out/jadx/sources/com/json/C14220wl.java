package com.json;

import android.app.Activity;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.ads.nativead.AdapterNativeAdData;
import com.json.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.json.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.json.mediationsdk.adunit.adapter.listener.NativeAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.Placement;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.wl */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u00032\u00020\u0004BI\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0014\u0010$\u001a\u0010\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010#\u0018\u00010\"\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u0012\u0006\u0010(\u001a\u00020'\u0012\b\u0010)\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b*\u0010+J\u0018\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002J\b\u0010\u000b\u001a\u00020\tH\u0002J\b\u0010\f\u001a\u00020\tH\u0014J\u0006\u0010\r\u001a\u00020\tJ\u0018\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016J\b\u0010\u000f\u001a\u00020\tH\u0016J\u001c\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016R(\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u00058\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R(\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006,"}, m150671d2 = {"Lcom/ironsource/wl;", "Lcom/ironsource/k7;", "Lcom/ironsource/j2;", "Lcom/ironsource/mediationsdk/adunit/adapter/listener/NativeAdListener;", "Lcom/ironsource/w1;", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "adapterNativeAdData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "nativeAdViewBinder", "", "a", "J", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "P", "onAdLoadSuccess", C13337bt.f99456c, "Lcom/ironsource/u1;", NotificationCompat.CATEGORY_EVENT, "", "", "", "<set-?>", "r", "Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "Q", "()Lcom/ironsource/mediationsdk/ads/nativead/AdapterNativeAdData;", "s", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "R", "()Lcom/ironsource/mediationsdk/adunit/adapter/internal/nativead/AdapterNativeAdViewBinder;", "Lcom/ironsource/ko;", "threadInterface", "Lcom/ironsource/i1;", "adSmashData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;", "adapter", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "Lcom/ironsource/f5;", "item", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "<init>", "(Lcom/ironsource/ko;Lcom/ironsource/i1;Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;Lcom/ironsource/mediationsdk/model/Placement;Lcom/ironsource/f5;Lcom/ironsource/j2;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14220wl extends AbstractC13653k7<InterfaceC13611j2> implements NativeAdListener, InterfaceC14200w1 {

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @Nullable
    private AdapterNativeAdData adapterNativeAdData;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @Nullable
    private AdapterNativeAdViewBinder nativeAdViewBinder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14220wl(@NotNull InterfaceC13670ko threadInterface, @NotNull C13574i1 adSmashData, @Nullable BaseAdAdapter<?, AdapterAdListener> baseAdAdapter, @Nullable Placement placement, @NotNull C13467f5 item, @Nullable InterfaceC13611j2 interfaceC13611j2) {
        super(threadInterface, adSmashData, baseAdAdapter, new C14164v2(adSmashData.m95284g(), adSmashData.m95284g().getNativeAdSettings(), IronSource.AD_UNIT.NATIVE_AD), item, interfaceC13611j2);
        Intrinsics.m151744j(threadInterface, "threadInterface");
        Intrinsics.m151744j(adSmashData, "adSmashData");
        Intrinsics.m151744j(item, "item");
        this.f100910g = placement;
    }

    /* JADX INFO: renamed from: J */
    private final void m98773J() {
        C14154ut c14154ut;
        IronLog.INTERNAL.verbose(m95651d());
        if (m95669y()) {
            super.onAdOpened();
            return;
        }
        if (this.f100908e != AbstractC13653k7.h.FAILED) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            String str = String.format("unexpected onAdOpened for %s, state - %s", Arrays.copyOf(new Object[]{m95658k(), this.f100908e}, 2));
            Intrinsics.m151743i(str, "format(format, *args)");
            C14237x1 c14237x1 = this.f100907d;
            if (c14237x1 == null || (c14154ut = c14237x1.f104517k) == null) {
                return;
            }
            c14154ut.m98588o(str);
        }
    }

    /* JADX INFO: renamed from: a */
    private final void m98776a(AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder nativeAdViewBinder) {
        this.adapterNativeAdData = adapterNativeAdData;
        this.nativeAdViewBinder = nativeAdViewBinder;
        super.onAdLoadSuccess();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98777a(C14220wl this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m98773J();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98778a(C14220wl this$0, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder nativeAdViewBinder) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adapterNativeAdData, "$adapterNativeAdData");
        Intrinsics.m151744j(nativeAdViewBinder, "$nativeAdViewBinder");
        this$0.m98776a(adapterNativeAdData, nativeAdViewBinder);
    }

    @Override // com.json.AbstractC13653k7
    /* JADX INFO: renamed from: G */
    protected void mo94195G() {
        C14154ut c14154ut;
        if (!(this.f100906c instanceof AdapterNativeAdInterface)) {
            IronLog.INTERNAL.error(m95647a("adapter not instance of AdapterNativeAdInterface"));
            return;
        }
        if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
            IronLog.INTERNAL.error(m95647a("activity must not be null"));
            C14237x1 c14237x1 = this.f100907d;
            if (c14237x1 == null || (c14154ut = c14237x1.f104517k) == null) {
                return;
            }
            c14154ut.m98579f("activity must not be null");
            return;
        }
        Object obj = this.f100906c;
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<com.ironsource.mediationsdk.adunit.adapter.listener.NativeAdListener>");
        AdData mCurrentAdData = this.f100914k;
        Intrinsics.m151743i(mCurrentAdData, "mCurrentAdData");
        Activity currentActiveActivity = ContextProvider.getInstance().getCurrentActiveActivity();
        Intrinsics.m151743i(currentActiveActivity, "getInstance().currentActiveActivity");
        ((AdapterNativeAdInterface) obj).loadAd(mCurrentAdData, currentActiveActivity, this);
    }

    /* JADX INFO: renamed from: P */
    public final void m98779P() {
        C14154ut c14154ut;
        C14071sk c14071sk;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95658k());
        m95648a(AbstractC13653k7.h.NONE);
        Object obj = this.f100906c;
        if (obj == null) {
            ironLog.warning("mAdapter == null");
            return;
        }
        try {
            if (obj instanceof AdapterNativeAdInterface) {
                Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.ironsource.mediationsdk.adunit.adapter.internal.AdapterNativeAdInterface<*>");
                AdData mCurrentAdData = this.f100914k;
                Intrinsics.m151743i(mCurrentAdData, "mCurrentAdData");
                ((AdapterNativeAdInterface) obj).destroyAd(mCurrentAdData);
            } else {
                ironLog.error(m95647a("adapter not instance of AdapterNativeAdInterface"));
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "destroyNativeAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m95647a(str));
            C14237x1 c14237x1 = this.f100907d;
            if (c14237x1 != null && (c14154ut = c14237x1.f104517k) != null) {
                c14154ut.m98579f(str);
            }
        }
        C14237x1 c14237x2 = this.f100907d;
        if (c14237x2 == null || (c14071sk = c14237x2.f104513g) == null) {
            return;
        }
        Integer sessionDepth = m95664r();
        Intrinsics.m151743i(sessionDepth, "sessionDepth");
        c14071sk.m98246a(sessionDepth.intValue());
    }

    @Nullable
    /* JADX INFO: renamed from: Q, reason: from getter */
    public final AdapterNativeAdData getAdapterNativeAdData() {
        return this.adapterNativeAdData;
    }

    @Nullable
    /* JADX INFO: renamed from: R, reason: from getter */
    public final AdapterNativeAdViewBinder getNativeAdViewBinder() {
        return this.nativeAdViewBinder;
    }

    @Override // com.json.AbstractC13653k7, com.json.InterfaceC14200w1
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(@NotNull EnumC14126u1 event) {
        Intrinsics.m151744j(event, "event");
        Map<String, Object> data = super.mo94201a(event);
        if (this.f100910g != null) {
            Intrinsics.m151743i(data, "data");
            data.put("placement", m95657j());
        }
        Intrinsics.m151743i(data, "data");
        return data;
    }

    @Override // com.json.mediationsdk.adunit.adapter.listener.NativeAdListener
    public void onAdLoadSuccess(@NotNull final AdapterNativeAdData adapterNativeAdData, @NotNull final AdapterNativeAdViewBinder nativeAdViewBinder) {
        Intrinsics.m151744j(adapterNativeAdData, "adapterNativeAdData");
        Intrinsics.m151744j(nativeAdViewBinder, "nativeAdViewBinder");
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new Runnable() { // from class: com.ironsource.c10
                @Override // java.lang.Runnable
                public final void run() {
                    C14220wl.m98778a(this.f99483b, adapterNativeAdData, nativeAdViewBinder);
                }
            });
        } else {
            m98776a(adapterNativeAdData, nativeAdViewBinder);
        }
    }

    @Override // com.json.AbstractC13653k7, com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        if (m95666u().mo95068c()) {
            m95666u().mo95056a(new Runnable() { // from class: com.ironsource.d10
                @Override // java.lang.Runnable
                public final void run() {
                    C14220wl.m98777a(this.f99811b);
                }
            });
        } else {
            m98773J();
        }
    }
}
