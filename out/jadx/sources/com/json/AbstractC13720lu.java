package com.json;

import com.json.mediationsdk.C13747c;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.model.NetworkSettings;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.lu */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \u001e2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u001c\u0010\u001dJ\"\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002J\u0018\u0010\t\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH&J$\u0010\t\u001a\u00020\u000f2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u001b\u001a\u00020\u00178\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\t\u0010\u001a¨\u0006\u001f"}, m150671d2 = {"Lcom/ironsource/lu;", "", "Lcom/ironsource/f5;", "item", "Lcom/ironsource/c5;", "auctionData", "Lcom/ironsource/a0;", "adInstanceFactory", "Lcom/ironsource/x;", "a", "Lcom/ironsource/mu;", "waterfallFetcherListener", "", "", "waterfallItems", "Lcom/ironsource/nu;", "Lcom/ironsource/p2;", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/s1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/on;", "c", "Lcom/ironsource/on;", "()Lcom/ironsource/on;", "outcomeReporter", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/s1;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC13720lu {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13881on outcomeReporter;

    /* JADX INFO: renamed from: com.ironsource.lu$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\n"}, m150671d2 = {"Lcom/ironsource/lu$a;", "", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/lu;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC13720lu m95996a(@NotNull C13897p2 adTools, @NotNull AbstractC14007s1 adUnitData) {
            Intrinsics.m151744j(adTools, "adTools");
            Intrinsics.m151744j(adUnitData, "adUnitData");
            return adUnitData.m97811u() ? new C13578i5(adTools, adUnitData) : new C14258xm(adTools, adUnitData);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.lu$b */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m150671d2 = {"com/ironsource/lu$b", "Lcom/ironsource/on;", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13881on {
        b() {
        }

        @Override // com.json.InterfaceC13881on
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo95997a(AbstractC14235x abstractC14235x, String str, C13709lj c13709lj) {
            AbstractC13379cz.m94146a(this, abstractC14235x, str, c13709lj);
        }

        @Override // com.json.InterfaceC13881on
        /* JADX INFO: renamed from: a */
        public /* synthetic */ void mo95998a(List list, AbstractC14235x abstractC14235x) {
            AbstractC13379cz.m94147b(this, list, abstractC14235x);
        }
    }

    public AbstractC13720lu(@NotNull C13897p2 adTools, @NotNull AbstractC14007s1 adUnitData) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        this.adTools = adTools;
        this.adUnitData = adUnitData;
        this.outcomeReporter = new b();
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC14235x m95994a(C13467f5 item, AuctionResponseData auctionData, InterfaceC12905a0 adInstanceFactory) {
        AbstractC14007s1 abstractC14007s1 = this.adUnitData;
        String strM94605c = item.m94605c();
        Intrinsics.m151743i(strM94605c, "item.instanceName");
        NetworkSettings networkSettingsM97791a = abstractC14007s1.m97791a(strM94605c);
        if (networkSettingsM97791a != null) {
            C13747c.m96225b().m96238b(networkSettingsM97791a, this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String(), this.adUnitData.getAdProperties().getLevelPlayAdId().getId());
            int iM95608g = this.adTools.m95608g();
            AbstractC14007s1 abstractC14007s2 = this.adUnitData;
            return adInstanceFactory.mo90654a(new AdInstanceData(abstractC14007s2, networkSettingsM97791a, auctionData, new C14164v2(networkSettingsM97791a, abstractC14007s2.mo94278b(networkSettingsM97791a), this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String()), item, iM95608g));
        }
        String str = "could not find matching provider settings for auction response item - item = " + item.m94605c();
        IronLog.INTERNAL.error(C13647k1.m95593a(this.adTools, str, (String) null, 2, (Object) null));
        this.adTools.getEventSender().getTroubleshoot().m98580g(str);
        return null;
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final WaterfallInstances m95995a(@NotNull List<? extends C13467f5> waterfallItems, @NotNull AuctionResponseData auctionData, @NotNull InterfaceC12905a0 adInstanceFactory) {
        Intrinsics.m151744j(waterfallItems, "waterfallItems");
        Intrinsics.m151744j(auctionData, "auctionData");
        Intrinsics.m151744j(adInstanceFactory, "adInstanceFactory");
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adTools, "waterfall.size() = " + waterfallItems.size(), (String) null, 2, (Object) null));
        ArrayList arrayList = new ArrayList();
        int size = waterfallItems.size();
        for (int i3 = 0; i3 < size; i3++) {
            AbstractC14235x abstractC14235xM95994a = m95994a(waterfallItems.get(i3), auctionData, adInstanceFactory);
            if (abstractC14235xM95994a != null && abstractC14235xM95994a.m98857f() != null) {
                arrayList.add(abstractC14235xM95994a);
            }
        }
        WaterfallInstances waterfallInstances = new WaterfallInstances(arrayList);
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adTools, "updateWaterfall() - next waterfall is " + waterfallInstances + ".toWaterfallString()", (String) null, 2, (Object) null));
        return waterfallInstances;
    }

    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public InterfaceC13881on getOutcomeReporter() {
        return this.outcomeReporter;
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo95312a(@NotNull InterfaceC12905a0 adInstanceFactory, @NotNull InterfaceC13814mu waterfallFetcherListener);
}
