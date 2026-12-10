package com.json;

import com.applovin.sdk.AppLovinEventTypes;
import com.json.mediationsdk.C13747c;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.C13784p;
import com.json.mediationsdk.IronSourceSegment;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.p2 */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0000\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0001\u0012\u0006\u0010&\u001a\u00020%\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*B\u0019\b\u0016\u0012\u0006\u0010+\u001a\u00020\u0000\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010,J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002J\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\u000e\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bJ\u0018\u0010\u000e\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\u0010\u001a\u00020\u000fJ\u0014\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b\u0018\u00010\u0011J\u0016\u0010\u000e\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0015\u001a\u00020\bJ\b\u0010\u0016\u001a\u0004\u0018\u00010\bR\u0014\u0010\u0019\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0017\u0010\u001e\u001a\u00020\u001a8\u0006¢\u0006\f\n\u0004\b\n\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR$\u0010$\u001a\u0004\u0018\u00010\u001f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b\u000e\u0010#¨\u0006-"}, m150671d2 = {"Lcom/ironsource/p2;", "Lcom/ironsource/k1;", "Lcom/ironsource/yp;", "task", "", "c", "Lcom/ironsource/mediationsdk/IronSourceSegment;", "m", "", C13467f5.f100131r, "h", "Lcom/ironsource/y;", "instanceData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "a", "Lcom/ironsource/mg$a;", C13832nb.f102296q, "", "l", "", "timeStamp", "instanceName", CampaignEx.JSON_KEY_AD_K, "g", "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/k2;", "Lcom/ironsource/k2;", "i", "()Lcom/ironsource/k2;", "auctionHistory", "Lcom/ironsource/z4;", "Lcom/ironsource/z4;", "j", "()Lcom/ironsource/z4;", "(Lcom/ironsource/z4;)V", "auctionRequestEnricher", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/x1$b;", AppLovinEventTypes.USER_COMPLETED_LEVEL, "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/s1;Lcom/ironsource/x1$b;)V", "adUnitTools", "(Lcom/ironsource/p2;Lcom/ironsource/x1$b;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13897p2 extends C13647k1 {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final C13648k2 auctionHistory;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @Nullable
    private InterfaceC14314z4 auctionRequestEnricher;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13897p2(@NotNull C13647k1 adTools, @NotNull AbstractC14007s1 adUnitData, @NotNull C14237x1.b level) {
        super(adTools, level);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(level, "level");
        this.adTools = adTools;
        C13648k2 c13648k2M95740a = C13674ks.m95740a(adUnitData, adUnitData.getAuctionSettings().m94982c());
        Intrinsics.m151743i(c13648k2M95740a, "getAdUnitPerformance(\n  …auctionSavedHistoryLimit)");
        this.auctionHistory = c13648k2M95740a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13897p2(@NotNull C13897p2 adUnitTools, @NotNull C14237x1.b level) {
        super(adUnitTools, level);
        Intrinsics.m151744j(adUnitTools, "adUnitTools");
        Intrinsics.m151744j(level, "level");
        this.adTools = adUnitTools.adTools;
        this.auctionHistory = adUnitTools.auctionHistory;
        this.auctionRequestEnricher = adUnitTools.auctionRequestEnricher;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final BaseAdAdapter<?, ?> m97355a(@NotNull AdInstanceData instanceData) {
        Intrinsics.m151744j(instanceData, "instanceData");
        return C13747c.m96225b().m96233a(instanceData.m98995u(), instanceData.getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String(), instanceData.m98983i().getAdProperties().getLevelPlayAdId().getId());
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final String m97356a(long timeStamp, @NotNull String instanceName) {
        Intrinsics.m151744j(instanceName, "instanceName");
        String transId = IronSourceUtils.getTransId(timeStamp, instanceName);
        Intrinsics.m151743i(transId, "getTransId(timeStamp, instanceName)");
        return transId;
    }

    /* JADX INFO: renamed from: a */
    public final void m97357a(@Nullable InterfaceC14314z4 interfaceC14314z4) {
        this.auctionRequestEnricher = interfaceC14314z4;
    }

    /* JADX INFO: renamed from: c */
    public final void m97358c(@NotNull AbstractRunnableC14298yp task) {
        Intrinsics.m151744j(task, "task");
        C13718ls.m95969a(C13718ls.f101153a, task, 0L, 2, null);
    }

    @NotNull
    /* JADX INFO: renamed from: h */
    public final String m97359h(@NotNull String serverData) {
        Intrinsics.m151744j(serverData, "serverData");
        String strM96255c = C13748d.m96246b().m96255c(serverData);
        Intrinsics.m151743i(strM96255c, "getInstance().getDynamic…romServerData(serverData)");
        return strM96255c;
    }

    @NotNull
    /* JADX INFO: renamed from: i, reason: from getter */
    public final C13648k2 getAuctionHistory() {
        return this.auctionHistory;
    }

    @Nullable
    /* JADX INFO: renamed from: j, reason: from getter */
    public final InterfaceC14314z4 getAuctionRequestEnricher() {
        return this.auctionRequestEnricher;
    }

    @Nullable
    /* JADX INFO: renamed from: k */
    public final String m97362k() {
        return C13784p.m96581m().m96654l();
    }

    @Nullable
    /* JADX INFO: renamed from: l */
    public final Map<String, String> m97363l() {
        return C13784p.m96581m().m96662s();
    }

    @Nullable
    /* JADX INFO: renamed from: m */
    public final IronSourceSegment m97364m() {
        return C13674ks.m95743a();
    }

    @NotNull
    /* JADX INFO: renamed from: n */
    public final InterfaceC13800mg.a m97365n() {
        return C13439el.INSTANCE.m94447a().mo94421e();
    }
}
