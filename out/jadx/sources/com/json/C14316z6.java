package com.json;

import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.sdk.utils.SDKUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ironsourceads.AdSize;
import com.unity3d.ironsourceads.banner.BannerAdLoaderListener;
import com.unity3d.ironsourceads.banner.BannerAdRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.z6 */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\n\u001a\u00020\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u000f¢\u0006\u0004\b\u0013\u0010\u0014J\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005R\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m150671d2 = {"Lcom/ironsource/z6;", "Lcom/ironsource/wk;", "Lcom/ironsource/tk;", "a", "Lcom/unity3d/ironsourceads/banner/BannerAdRequest;", "Lcom/unity3d/ironsourceads/banner/BannerAdRequest;", "adRequest", "Lcom/unity3d/ironsourceads/banner/BannerAdLoaderListener;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/unity3d/ironsourceads/banner/BannerAdLoaderListener;", "publisherListener", "Lcom/ironsource/x2;", "c", "Lcom/ironsource/x2;", "adapterConfigProvider", "Lcom/ironsource/i3;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/i3;", "analyticsFactory", "<init>", "(Lcom/unity3d/ironsourceads/banner/BannerAdRequest;Lcom/unity3d/ironsourceads/banner/BannerAdLoaderListener;Lcom/ironsource/x2;Lcom/ironsource/i3;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14316z6 implements InterfaceC14219wk {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final BannerAdRequest adRequest;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final BannerAdLoaderListener publisherListener;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14238x2 adapterConfigProvider;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13576i3 analyticsFactory;

    public C14316z6(@NotNull BannerAdRequest adRequest, @NotNull BannerAdLoaderListener publisherListener, @NotNull InterfaceC14238x2 adapterConfigProvider, @NotNull InterfaceC13576i3 analyticsFactory) {
        Intrinsics.m151744j(adRequest, "adRequest");
        Intrinsics.m151744j(publisherListener, "publisherListener");
        Intrinsics.m151744j(adapterConfigProvider, "adapterConfigProvider");
        Intrinsics.m151744j(analyticsFactory, "analyticsFactory");
        this.adRequest = adRequest;
        this.publisherListener = publisherListener;
        this.adapterConfigProvider = adapterConfigProvider;
        this.analyticsFactory = analyticsFactory;
    }

    public /* synthetic */ C14316z6(BannerAdRequest bannerAdRequest, BannerAdLoaderListener bannerAdLoaderListener, InterfaceC14238x2 interfaceC14238x2, InterfaceC13576i3 interfaceC13576i3, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(bannerAdRequest, bannerAdLoaderListener, interfaceC14238x2, (i3 & 8) != 0 ? new C13539h3(IronSource.AD_UNIT.BANNER) : interfaceC13576i3);
    }

    @Override // com.json.InterfaceC14219wk
    @NotNull
    /* JADX INFO: renamed from: a */
    public InterfaceC14108tk mo94484a() throws Exception {
        IronSourceError ironSourceErrorM95119a;
        String instanceId = this.adRequest.getInstanceId();
        String sDKVersion = SDKUtils.getSDKVersion();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        Intrinsics.m151743i(sDKVersion, "getSDKVersion()");
        InterfaceC13612j3 interfaceC13612j3Mo94973a = this.analyticsFactory.mo94973a(new C13384d3(sDKVersion, instanceId, ad_unit, false, false, false, 56, null));
        try {
            LoadTaskConfig loadTaskConfigMo93894a = new C14182vk(this.adRequest.getAdm(), this.adRequest.getProviderName(), this.adapterConfigProvider, C13366cm.INSTANCE.m94054a().getInitialized().get()).mo93894a();
            new C14242x6(loadTaskConfigMo93894a, this.adRequest.getSize()).mo93603a();
            C13880om c13880om = new C13880om();
            C13386d5 c13386d5 = new C13386d5(this.adRequest.getAdm(), this.adRequest.getProviderName());
            BannerAdRequest bannerAdRequest = this.adRequest;
            AdSize size = bannerAdRequest.getSize();
            Intrinsics.m151741g(loadTaskConfigMo93894a);
            C14176ve c14176ve = C14176ve.f104298a;
            return new C14205w6(bannerAdRequest, size, c13386d5, loadTaskConfigMo93894a, c13880om, interfaceC13612j3Mo94973a, new C14279y6(c14176ve, this.publisherListener), new C14241x5(interfaceC13612j3Mo94973a, c14176ve.m98657c()), null, null, 768, null);
        } catch (Exception e3) {
            C13582i9.m95343d().m95345a(e3);
            if (e3 instanceof C13488fq) {
                ironSourceErrorM95119a = ((C13488fq) e3).getError();
            } else {
                C13547hb c13547hb = C13547hb.f100549a;
                String message = e3.getMessage();
                if (message == null) {
                    message = "Unknown error";
                }
                ironSourceErrorM95119a = c13547hb.m95119a(message);
            }
            return new C13510gb(ironSourceErrorM95119a, new C14279y6(C14176ve.f104298a, this.publisherListener), interfaceC13612j3Mo94973a);
        }
    }
}
