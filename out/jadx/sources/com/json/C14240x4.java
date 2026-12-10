package com.json;

import com.json.mediationsdk.model.NetworkSettings;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.x4 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0010¢\u0006\u0004\b\"\u0010#J.\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006H\u0002J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nJ$\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0014\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006J\u000e\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u000f\u001a\u00020\u000eR\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R#\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00010\u00138\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\t\u0010\u0016R\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0014\u0010\u001bR\u001b\u0010!\u001a\u00060\u001dj\u0002`\u001e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u001f\u001a\u0004\b\u0019\u0010 ¨\u0006$"}, m150671d2 = {"Lcom/ironsource/x4;", "", "", "instanceName", "", "instanceType", "", "biddingData", "", "a", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", C13672kq.f100972b, "Lcom/ironsource/u7;", "biddingResponse", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/s1;", "Lcom/ironsource/s1;", "adUnitData", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/Map;", "()Ljava/util/Map;", "bidderCandidates", "", "c", "Ljava/util/List;", "()Ljava/util/List;", "nonBidderCandidates", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "Ljava/lang/StringBuilder;", "()Ljava/lang/StringBuilder;", "waterfallString", "<init>", "(Lcom/ironsource/s1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14240x4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final Map<String, Object> bidderCandidates;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final List<String> nonBidderCandidates;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final StringBuilder waterfallString;

    public C14240x4(@NotNull AbstractC14007s1 adUnitData) {
        Intrinsics.m151744j(adUnitData, "adUnitData");
        this.adUnitData = adUnitData;
        this.bidderCandidates = new HashMap();
        this.nonBidderCandidates = new ArrayList();
        this.waterfallString = new StringBuilder();
    }

    /* JADX INFO: renamed from: a */
    private final void m98904a(String instanceName, int instanceType, Map<String, ? extends Object> biddingData) {
        this.bidderCandidates.put(instanceName, biddingData);
        StringBuilder sb = this.waterfallString;
        sb.append(instanceType);
        sb.append(instanceName);
        sb.append(StringUtils.COMMA);
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m98905a() {
        return this.bidderCandidates;
    }

    /* JADX INFO: renamed from: a */
    public final void m98906a(@NotNull NetworkSettings providerSettings) {
        Intrinsics.m151744j(providerSettings, "providerSettings");
        List<String> list = this.nonBidderCandidates;
        String providerInstanceName = providerSettings.getProviderInstanceName();
        Intrinsics.m151743i(providerInstanceName, "providerSettings.providerInstanceName");
        list.add(providerInstanceName);
        StringBuilder sb = this.waterfallString;
        sb.append(providerSettings.getInstanceType(this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String()));
        sb.append(providerSettings.getProviderInstanceName());
        sb.append(StringUtils.COMMA);
    }

    /* JADX INFO: renamed from: a */
    public final void m98907a(@NotNull NetworkSettings providerSettings, @NotNull Map<String, ? extends Object> biddingData) {
        Intrinsics.m151744j(providerSettings, "providerSettings");
        Intrinsics.m151744j(biddingData, "biddingData");
        String providerInstanceName = providerSettings.getProviderInstanceName();
        Intrinsics.m151743i(providerInstanceName, "providerSettings.providerInstanceName");
        m98904a(providerInstanceName, providerSettings.getInstanceType(this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String()), biddingData);
    }

    /* JADX INFO: renamed from: a */
    public final void m98908a(@NotNull C14132u7 biddingResponse) {
        Intrinsics.m151744j(biddingResponse, "biddingResponse");
        String strM98504c = biddingResponse.m98504c();
        Intrinsics.m151743i(strM98504c, "biddingResponse.instanceName");
        int iM98505d = biddingResponse.m98505d();
        Map<String, Object> mapM98502a = biddingResponse.m98502a();
        Intrinsics.m151743i(mapM98502a, "biddingResponse.biddingData");
        m98904a(strM98504c, iM98505d, mapM98502a);
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public final List<String> m98909b() {
        return this.nonBidderCandidates;
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final StringBuilder getWaterfallString() {
        return this.waterfallString;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m98911d() {
        return (this.bidderCandidates.isEmpty() && this.nonBidderCandidates.isEmpty()) ? false : true;
    }
}
