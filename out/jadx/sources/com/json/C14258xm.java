package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.xm */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0016\u001a\u00020\u0013\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ \u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u000e\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002J\b\u0010\u000e\u001a\u00020\rH\u0002J\b\u0010\u000f\u001a\u00020\u0004H\u0002J\u0018\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J&\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001d"}, m150671d2 = {"Lcom/ironsource/xm;", "Lcom/ironsource/lu;", "Lcom/ironsource/mu;", "waterfallFetcherListener", "Lcom/ironsource/c5;", "auctionData", "Lcom/ironsource/a0;", "adInstanceFactory", "", "a", "", "Lcom/ironsource/f5;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "c", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "auctionTrial", IronSourceConstants.AUCTION_FALLBACK, "Lcom/ironsource/p2;", "e", "Lcom/ironsource/p2;", "tools", "Lcom/ironsource/s1;", "f", "Lcom/ironsource/s1;", "adUnitData", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/s1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C14258xm extends AbstractC13720lu {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 tools;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14258xm(@NotNull C13897p2 tools, @NotNull AbstractC14007s1 adUnitData) {
        super(tools, adUnitData);
        Intrinsics.m151744j(tools, "tools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        this.tools = tools;
        this.adUnitData = adUnitData;
    }

    /* JADX INFO: renamed from: a */
    private final void m98958a(InterfaceC13814mu waterfallFetcherListener, AuctionResponseData auctionData, InterfaceC12905a0 adInstanceFactory) {
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this.tools, (String) null, (String) null, 3, (Object) null));
        waterfallFetcherListener.mo95783a(m95995a(m98961d(), auctionData, adInstanceFactory));
    }

    /* JADX INFO: renamed from: b */
    private final AuctionResponseData m98959b() {
        return new AuctionResponseData("", new JSONObject(), null, 0, "");
    }

    /* JADX INFO: renamed from: c */
    private final String m98960c() {
        return "fallback_" + System.currentTimeMillis();
    }

    /* JADX INFO: renamed from: d */
    private final List<C13467f5> m98961d() {
        C14116ts testSuiteLoadAdConfig = this.adUnitData.getAdProperties().getTestSuiteLoadAdConfig();
        List<NetworkSettings> listM97804n = this.adUnitData.m97804n();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM97804n) {
            NetworkSettings networkSettings = (NetworkSettings) obj;
            if (testSuiteLoadAdConfig == null || testSuiteLoadAdConfig.m98457a(networkSettings, this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String())) {
                if (!networkSettings.isBidder(this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String())) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(new C13467f5(((NetworkSettings) it.next()).getProviderInstanceName()));
        }
        return arrayList2;
    }

    @Override // com.json.AbstractC13720lu
    /* JADX INFO: renamed from: a */
    public void mo95312a(@NotNull InterfaceC12905a0 adInstanceFactory, @NotNull InterfaceC13814mu waterfallFetcherListener) {
        Intrinsics.m151744j(adInstanceFactory, "adInstanceFactory");
        Intrinsics.m151744j(waterfallFetcherListener, "waterfallFetcherListener");
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this.tools, "auction disabled", (String) null, 2, (Object) null));
        m98958a(waterfallFetcherListener, m98959b(), adInstanceFactory);
    }

    /* JADX INFO: renamed from: a */
    public final void m98962a(@NotNull InterfaceC13814mu waterfallFetcherListener, int auctionTrial, @NotNull String auctionFallback, @NotNull InterfaceC12905a0 adInstanceFactory) {
        Intrinsics.m151744j(waterfallFetcherListener, "waterfallFetcherListener");
        Intrinsics.m151744j(auctionFallback, "auctionFallback");
        Intrinsics.m151744j(adInstanceFactory, "adInstanceFactory");
        m98958a(waterfallFetcherListener, new AuctionResponseData(m98960c(), new JSONObject(), null, auctionTrial, auctionFallback), adInstanceFactory);
    }
}
