package com.json;

import com.json.mediationsdk.C13767e;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.impressionData.ImpressionDataListener;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.w4 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0015\u001a\u00020\u0012¢\u0006\u0004\b\u001a\u0010\u001bJ$\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002J\"\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u001e\u0010\t\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\n0\f2\u0006\u0010\u000e\u001a\u00020\nH\u0016R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m150671d2 = {"Lcom/ironsource/w4;", "Lcom/ironsource/on;", "Lcom/ironsource/lj;", "publisherDataHolder", "Lcom/ironsource/f5;", "auctionResponseItem", "", C13633jo.f100855d, "", "a", "Lcom/ironsource/x;", C13467f5.f100128o, "", "waterfallInstances", "winnerInstance", "Lcom/ironsource/p2;", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/mediationsdk/e;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/mediationsdk/e;", "auctionHandler", "", "c", "Z", "loadResultsReported", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/mediationsdk/e;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14203w4 implements InterfaceC13881on {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13767e auctionHandler;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private boolean loadResultsReported;

    public C14203w4(@NotNull C13897p2 adTools, @NotNull C13767e auctionHandler) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(auctionHandler, "auctionHandler");
        this.adTools = adTools;
        this.auctionHandler = auctionHandler;
    }

    /* JADX INFO: renamed from: a */
    private final void m98752a(C13709lj publisherDataHolder, C13467f5 auctionResponseItem, String placementName) {
        if (auctionResponseItem == null) {
            IronLog.INTERNAL.error(C13647k1.m95593a(this.adTools, "reportImpressionDataToPublisher - no auctionResponseItem or listener", (String) null, 2, (Object) null));
            this.adTools.getEventSender().getTroubleshoot().m98579f("reportImpressionDataToPublisher - no auctionResponseItem or listener");
            return;
        }
        final ImpressionData impressionDataM94602a = auctionResponseItem.m94602a(placementName);
        if (impressionDataM94602a != null) {
            for (final ImpressionDataListener impressionDataListener : new HashSet(publisherDataHolder.m95905a())) {
                this.adTools.m97289e(new Runnable() { // from class: com.ironsource.y00
                    @Override // java.lang.Runnable
                    public final void run() {
                        C14203w4.m98753a(this.f104642b, impressionDataListener, impressionDataM94602a);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98753a(C14203w4 this$0, ImpressionDataListener listener, ImpressionData impressionData) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(listener, "$listener");
        IronLog.CALLBACK.info(C13647k1.m95593a(this$0.adTools, "onImpressionSuccess " + listener.getClass().getSimpleName() + ": " + impressionData, (String) null, 2, (Object) null));
        listener.onImpressionSuccess(impressionData);
    }

    @Override // com.json.InterfaceC13881on
    /* JADX INFO: renamed from: a */
    public void mo95997a(@NotNull AbstractC14235x instance, @Nullable String placementName, @NotNull C13709lj publisherDataHolder) {
        Intrinsics.m151744j(instance, "instance");
        Intrinsics.m151744j(publisherDataHolder, "publisherDataHolder");
        this.auctionHandler.m96386a(instance.getAuctionResponseItem(), instance.getInstanceType(), instance.getGenericNotifications(), placementName);
        m98752a(publisherDataHolder, instance.getAuctionResponseItem(), placementName);
    }

    @Override // com.json.InterfaceC13881on
    /* JADX INFO: renamed from: a */
    public void mo95998a(@NotNull List<? extends AbstractC14235x> waterfallInstances, @NotNull AbstractC14235x winnerInstance) {
        Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
        Intrinsics.m151744j(winnerInstance, "winnerInstance");
        if (this.loadResultsReported) {
            return;
        }
        this.loadResultsReported = true;
        C13467f5 auctionResponseItem = winnerInstance.getAuctionResponseItem();
        this.auctionHandler.m96385a(auctionResponseItem, winnerInstance.getInstanceType(), winnerInstance.getGenericNotifications());
        ArrayList<String> arrayList = new ArrayList<>();
        ConcurrentHashMap<String, C13467f5> concurrentHashMap = new ConcurrentHashMap<>();
        for (AbstractC14235x abstractC14235x : waterfallInstances) {
            arrayList.add(abstractC14235x.getInstanceName());
            concurrentHashMap.put(abstractC14235x.getInstanceName(), abstractC14235x.getAuctionResponseItem());
        }
        this.auctionHandler.m96387a(arrayList, concurrentHashMap, winnerInstance.getInstanceType(), winnerInstance.getGenericNotifications(), auctionResponseItem);
    }
}
