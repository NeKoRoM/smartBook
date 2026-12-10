package com.json;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.json.mediationsdk.adunit.adapter.utility.AdInfo;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.sl */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0098\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00012\u00020\u0004B=\u0012\u0010\u0010+\u001a\f\u0012\u0006\b\u0001\u0012\u00020\u0005\u0018\u00010*\u0012\u0006\u0010-\u001a\u00020,\u0012\b\u0010.\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u00100\u001a\u00020/\u0012\b\u00102\u001a\u0004\u0018\u000101¢\u0006\u0004\b3\u00104J<\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\b\u001a\u000e\u0012\u0002\b\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0014J\b\u0010\u0011\u001a\u00020\u0010H\u0014J\u0010\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012J\u0006\u0010\u0016\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017J \u0010\u0015\u001a\u00020\u00142\f\u0010\u001a\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0014J\u0012\u0010\u0015\u001a\u00020\u00142\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0014J\b\u0010\u001f\u001a\u00020\u0014H\u0014J\u001c\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010!\u001a\u00020 H\u0016J\u0010\u0010\u000f\u001a\u00020$2\u0006\u0010\u0006\u001a\u00020\u0005H\u0014J\b\u0010&\u001a\u00020%H\u0014J\b\u0010'\u001a\u00020\u000bH\u0014J\b\u0010(\u001a\u00020%H\u0014J\b\u0010)\u001a\u00020\u000bH\u0014¨\u00065"}, m150671d2 = {"Lcom/ironsource/sl;", "Lcom/ironsource/h7;", "Lcom/ironsource/wl;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;", "Lcom/ironsource/j2;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", C13672kq.f100972b, "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "adapter", "", "sessionDepth", "", "currentAuctionId", "Lcom/ironsource/f5;", "item", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/e2;", "g", "Lcom/ironsource/mediationsdk/model/Placement;", "placement", "", "a", "M", "Lcom/ironsource/mediationsdk/ads/nativead/internal/InternalNativeAdListener;", "nativeAdListener", "Lcom/ironsource/k7;", "smash", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdInfo;", "adInfo", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lcom/ironsource/u1;", NotificationCompat.CATEGORY_EVENT, "", "", "Lorg/json/JSONObject;", "", "v", "o", "H", "l", "", "providersList", "Lcom/ironsource/jl;", C13588if.f100694p, "userId", "Lcom/ironsource/lj;", "publisherDataHolder", "Lcom/ironsource/mediationsdk/IronSourceSegment;", C14128u3.f103866i, "<init>", "(Ljava/util/List;Lcom/ironsource/jl;Ljava/lang/String;Lcom/ironsource/lj;Lcom/ironsource/mediationsdk/IronSourceSegment;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14072sl extends AbstractC13543h7<C14220wl, AdapterAdListener> implements InterfaceC13611j2 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14072sl(@Nullable List<? extends NetworkSettings> list, @NotNull C13630jl configs, @Nullable String str, @NotNull C13709lj publisherDataHolder, @Nullable IronSourceSegment ironSourceSegment) {
        super(new NativeAdManagerData(str, list, configs), publisherDataHolder, ironSourceSegment);
        Intrinsics.m151744j(configs, "configs");
        Intrinsics.m151744j(publisherDataHolder, "publisherDataHolder");
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: G */
    protected void mo95033G() {
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: H */
    protected boolean mo95034H() {
        return false;
    }

    /* JADX INFO: renamed from: M */
    public final void m98258M() {
        C14154ut c14154ut;
        int iIntValue;
        C14071sk c14071sk;
        IronLog.INTERNAL.verbose();
        try {
            C14220wl c14220wl = (C14220wl) this.f100488a.m97347d();
            if (c14220wl != null) {
                Integer numM95664r = c14220wl.m95664r();
                if (numM95664r == null) {
                    iIntValue = this.f100480C.mo95405a(this.f100502o.getAdUnit());
                } else {
                    Intrinsics.m151743i(numM95664r, "it.sessionDepth ?: sessi…epth(mManagerData.adUnit)");
                    iIntValue = numM95664r.intValue();
                }
                C14237x1 c14237x1 = this.f100506s;
                if (c14237x1 != null && (c14071sk = c14237x1.f104513g) != null) {
                    c14071sk.m98246a(iIntValue);
                }
                c14220wl.m98779P();
                this.f100488a.m97341a(null);
                this.f100488a.m97345b(null);
            }
            this.f100496i = null;
            m95049a(AbstractC13543h7.f.NONE);
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "destroyNativeAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m95062b(str));
            C14237x1 c14237x2 = this.f100506s;
            if (c14237x2 == null || (c14154ut = c14237x2.f104517k) == null) {
                return;
            }
            c14154ut.m98579f(str);
        }
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    public /* bridge */ /* synthetic */ AbstractC13653k7 mo95037a(NetworkSettings networkSettings, BaseAdAdapter baseAdAdapter, int i3, String str, C13467f5 c13467f5) {
        return m98261b(networkSettings, (BaseAdAdapter<?, AdapterAdListener>) baseAdAdapter, i3, str, c13467f5);
    }

    @Override // com.json.AbstractC13543h7, com.json.InterfaceC14200w1
    @NotNull
    /* JADX INFO: renamed from: a */
    public Map<String, Object> mo94201a(@NotNull EnumC14126u1 event) {
        Intrinsics.m151744j(event, "event");
        Map<String, Object> data = super.mo94201a(event);
        Placement placement = this.f100496i;
        if (placement != null) {
            Intrinsics.m151743i(data, "data");
            data.put("placement", placement.getPlacementName());
        }
        UUID uuid = this.f100510w;
        if (uuid != null) {
            Intrinsics.m151743i(data, "data");
            data.put("objectId", uuid);
        }
        Intrinsics.m151743i(data, "data");
        return data;
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected void mo95050a(@Nullable AbstractC13653k7<?> smash, @Nullable AdInfo adInfo) {
        if (smash instanceof C14220wl) {
            C14220wl c14220wl = (C14220wl) smash;
            this.f100507t.mo94354a(c14220wl.getAdapterNativeAdData(), c14220wl.getNativeAdViewBinder(), adInfo);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m98259a(@NotNull InternalNativeAdListener nativeAdListener) {
        Intrinsics.m151744j(nativeAdListener, "nativeAdListener");
        m95048a(new C13990rl(nativeAdListener));
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: a */
    protected void mo95052a(@Nullable IronSourceError error) {
        this.f100507t.mo94356a(error);
    }

    /* JADX INFO: renamed from: a */
    public final void m98260a(@Nullable Placement placement) {
        String str;
        int iM98316b;
        IronLog.INTERNAL.verbose("placement = " + placement);
        if (placement == null || TextUtils.isEmpty(placement.getPlacementName())) {
            StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
            str = String.format("can't load native ad - %s", Arrays.copyOf(new Object[]{placement == null ? "placement is null" : "placement name is empty"}, 1));
            Intrinsics.m151743i(str, "format(format, *args)");
            iM98316b = C14089t1.m98316b(this.f100502o.getAdUnit());
        } else if (this.f100482E.mo94715b(ContextProvider.getInstance().getApplicationContext(), placement, this.f100502o.getAdUnit())) {
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.f175975a;
            str = String.format("placement %s is capped", Arrays.copyOf(new Object[]{placement.getPlacementName()}, 1));
            Intrinsics.m151743i(str, "format(format, *args)");
            iM98316b = C14089t1.m98320f(this.f100502o.getAdUnit());
        } else {
            str = null;
            iM98316b = 510;
        }
        if (TextUtils.isEmpty(str)) {
            this.f100496i = placement;
            m95032A();
        } else {
            IronLog.API.error(m95062b(str));
            mo95045a(iM98316b, str, false);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    protected C14220wl m98261b(@NotNull NetworkSettings providerSettings, @NotNull BaseAdAdapter<?, AdapterAdListener> adapter, int sessionDepth, @NotNull String currentAuctionId, @NotNull C13467f5 item) {
        Intrinsics.m151744j(providerSettings, "providerSettings");
        Intrinsics.m151744j(adapter, "adapter");
        Intrinsics.m151744j(currentAuctionId, "currentAuctionId");
        Intrinsics.m151744j(item, "item");
        return new C14220wl(this, new C13574i1(IronSource.AD_UNIT.NATIVE_AD, this.f100502o.getUserId(), sessionDepth, this.f100494g, currentAuctionId, this.f100492e, this.f100493f, providerSettings, this.f100502o.getSmashLoadTimeout()), adapter, this.f100496i, item, this);
    }

    @Override // com.json.AbstractC13543h7
    @NotNull
    /* JADX INFO: renamed from: b */
    protected JSONObject mo95063b(@NotNull NetworkSettings providerSettings) {
        Intrinsics.m151744j(providerSettings, "providerSettings");
        JSONObject nativeAdSettings = providerSettings.getNativeAdSettings();
        Intrinsics.m151743i(nativeAdSettings, "providerSettings.nativeAdSettings");
        return nativeAdSettings;
    }

    @Override // com.json.AbstractC13543h7
    @NotNull
    /* JADX INFO: renamed from: g */
    protected AbstractC13420e2 mo95071g() {
        return new C14135ua();
    }

    @Override // com.json.AbstractC13543h7
    @NotNull
    /* JADX INFO: renamed from: l */
    protected String mo95078l() {
        return "NA";
    }

    @Override // com.json.AbstractC13543h7
    @NotNull
    /* JADX INFO: renamed from: o */
    protected String mo95081o() {
        return IronSourceConstants.OPW_NT_MANAGER_NAME;
    }

    @Override // com.json.AbstractC13543h7
    /* JADX INFO: renamed from: v */
    protected boolean mo94635v() {
        return false;
    }
}
