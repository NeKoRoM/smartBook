package com.json;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.json.mediationsdk.C13747c;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceLogger;
import com.json.mediationsdk.logger.IronSourceLoggerManager;
import com.json.mediationsdk.model.NetworkSettings;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.j4 */
/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u007f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0002\u0018\u00002\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010 \u001a\u00020\u001e\u0012\u0006\u0010#\u001a\u00020!¢\u0006\u0004\b.\u0010/J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J(\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002J\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0002J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J4\u0010\u0003\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00142\u0006\u0010\u000f\u001a\u00020\u000eH\u0002J\u001e\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u0017H\u0002J*\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0017\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001a2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\u0006\u0010\u001c\u001a\u00020\u001bJ\u0006\u0010\u001d\u001a\u00020\u001bJ\u000e\u0010\u0003\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000eR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\"R\u0017\u0010(\u001a\u00020$8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u0011\u0010'R\u001d\u0010-\u001a\b\u0012\u0004\u0012\u00020*0)8\u0006¢\u0006\f\n\u0004\b\u001d\u0010+\u001a\u0004\b%\u0010,¨\u00060"}, m150671d2 = {"Lcom/ironsource/j4;", "", "com/ironsource/j4$b", "a", "()Lcom/ironsource/j4$b;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/AdapterBaseInterface;", "networkAdapter", "Lcom/ironsource/s7;", "biddingDataInterface", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "adData", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", C13672kq.f100972b, "", "Lcom/ironsource/j4$d;", "biddingDataListener", "Lcom/ironsource/t7$b;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", IronSourceConstants.EVENTS_DURATION, "", "Lcom/ironsource/u7;", "biddingDataList", "", "reachedTimeout", "instanceName", "", "", "e", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/p2;", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/s1;", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/x4;", "c", "Lcom/ironsource/x4;", "()Lcom/ironsource/x4;", "auctionRequestData", "", "Lcom/ironsource/q7;", "Ljava/util/List;", "()Ljava/util/List;", "callableList", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/s1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13613j4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C14240x4 auctionRequestData;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final List<CallableC13939q7> callableList;

    /* JADX INFO: renamed from: com.ironsource.j4$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/j4$a", "Lcom/ironsource/yp;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C14095t7 f100782a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C13613j4 f100783b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C14095t7.b f100784c;

        a(C14095t7 c14095t7, C13613j4 c13613j4, C14095t7.b bVar) {
            this.f100782a = c14095t7;
            this.f100783b = c13613j4;
            this.f100784c = bVar;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            this.f100782a.m98364a(this.f100783b.m95458c(), this.f100784c, this.f100783b.adUnitData.getCollectBiddingDataTimeout(), TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.j4$b */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016J\u0012\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\b"}, m150671d2 = {"com/ironsource/j4$b", "Lcom/ironsource/r7;", "Lcom/ironsource/mediationsdk/model/NetworkSettings;", C13672kq.f100972b, "", "a", "", PglCryptUtils.KEY_MESSAGE, "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13976r7 {
        b() {
        }

        @Override // com.json.InterfaceC13976r7
        /* JADX INFO: renamed from: a */
        public void mo95054a(@Nullable NetworkSettings providerSettings) {
            AdapterBaseInterface adapterBaseInterfaceM96238b = C13747c.m96225b().m96238b(providerSettings, C13613j4.this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String(), C13613j4.this.adUnitData.getAdProperties().getLevelPlayAdId().getId());
            if (adapterBaseInterfaceM96238b != null) {
                C13613j4.this.adTools.getEventSender().getToken().m97539a(C13613j4.this.m95449a(providerSettings, adapterBaseInterfaceM96238b));
            }
        }

        @Override // com.json.InterfaceC13976r7
        /* JADX INFO: renamed from: a */
        public void mo95057a(@Nullable String message) {
            C13613j4.this.adTools.getEventSender().getTroubleshoot().m98579f(message);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.j4$c */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J,\u0010\n\u001a\u00020\t2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0002H\u0016J\u0010\u0010\f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0007H\u0016¨\u0006\r"}, m150671d2 = {"com/ironsource/j4$c", "Lcom/ironsource/t7$b;", "", "Lcom/ironsource/u7;", "biddingDataList", "", IronSourceConstants.EVENTS_DURATION, "", "reachedTimeout", "", "a", "error", "onFailure", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class c implements C14095t7.b {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ d f100787b;

        c(d dVar) {
            this.f100787b = dVar;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m95461a(C13613j4 this$0, long j3, List biddingDataList, List reachedTimeout, d biddingDataListener) {
            Intrinsics.m151744j(this$0, "this$0");
            Intrinsics.m151744j(biddingDataList, "$biddingDataList");
            Intrinsics.m151744j(reachedTimeout, "$reachedTimeout");
            Intrinsics.m151744j(biddingDataListener, "$biddingDataListener");
            this$0.m95451a(j3, (List<? extends C14132u7>) biddingDataList, (List<String>) reachedTimeout, biddingDataListener);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m95462a(C13613j4 this$0, String error, d biddingDataListener) {
            Intrinsics.m151744j(this$0, "this$0");
            Intrinsics.m151744j(error, "$error");
            Intrinsics.m151744j(biddingDataListener, "$biddingDataListener");
            this$0.adTools.getEventSender().getToken().m97538a(error);
            biddingDataListener.mo95466a(this$0, error);
        }

        @Override // com.json.C14095t7.b
        /* JADX INFO: renamed from: a */
        public void mo95088a(@NotNull final List<? extends C14132u7> biddingDataList, final long duration, @NotNull final List<String> reachedTimeout) {
            Intrinsics.m151744j(biddingDataList, "biddingDataList");
            Intrinsics.m151744j(reachedTimeout, "reachedTimeout");
            C13897p2 c13897p2 = C13613j4.this.adTools;
            final C13613j4 c13613j4 = C13613j4.this;
            final d dVar = this.f100787b;
            c13897p2.m97279a(new Runnable() { // from class: com.ironsource.ax
                @Override // java.lang.Runnable
                public final void run() {
                    C13613j4.c.m95461a(c13613j4, duration, biddingDataList, reachedTimeout, dVar);
                }
            });
        }

        @Override // com.json.C14095t7.b
        public void onFailure(@NotNull final String error) {
            Intrinsics.m151744j(error, "error");
            C13897p2 c13897p2 = C13613j4.this.adTools;
            final C13613j4 c13613j4 = C13613j4.this;
            final d dVar = this.f100787b;
            c13897p2.m97279a(new Runnable() { // from class: com.ironsource.zw
                @Override // java.lang.Runnable
                public final void run() {
                    C13613j4.c.m95462a(c13613j4, error, dVar);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ironsource.j4$d */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, m150671d2 = {"Lcom/ironsource/j4$d;", "", "Lcom/ironsource/j4;", C14128u3.f103863f, "", "a", "", "error", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo95465a(@NotNull C13613j4 auction);

        /* JADX INFO: renamed from: a */
        void mo95466a(@NotNull C13613j4 auction, @NotNull String error);
    }

    public C13613j4(@NotNull C13897p2 adTools, @NotNull AbstractC14007s1 adUnitData) {
        StringBuilder sb;
        String providerName;
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        this.adTools = adTools;
        this.adUnitData = adUnitData;
        this.auctionRequestData = new C14240x4(adUnitData);
        this.callableList = new ArrayList();
        b bVarM95445a = m95445a();
        C14116ts testSuiteLoadAdConfig = adUnitData.getAdProperties().getTestSuiteLoadAdConfig();
        for (NetworkSettings networkSettings : adUnitData.m97804n()) {
            if (testSuiteLoadAdConfig == null || testSuiteLoadAdConfig.m98457a(networkSettings, this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String())) {
                AdData adDataMo94621a = this.adUnitData.mo94621a(networkSettings);
                if (networkSettings.isBidder(this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String())) {
                    AdapterBaseInterface adapterBaseInterfaceM95446a = m95446a(networkSettings);
                    if (!(adapterBaseInterfaceM95446a instanceof InterfaceC14013s7)) {
                        if (adapterBaseInterfaceM95446a == null) {
                            sb = new StringBuilder();
                            sb.append("prepareAuctionCandidates - could not load network adapter ");
                            providerName = networkSettings.getProviderName();
                        } else {
                            sb = new StringBuilder();
                            sb.append("network adapter ");
                            sb.append(networkSettings.getProviderName());
                            providerName = " does not implementing BiddingDataInterface";
                        }
                        sb.append(providerName);
                        this.adTools.getEventSender().getTroubleshoot().m98579f(sb.toString());
                    } else if (this.adUnitData.getCollectBiddingDataAsyncEnabled()) {
                        this.callableList.add(new CallableC13939q7(networkSettings.getInstanceType(this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String()), networkSettings.getProviderInstanceName(), adDataMo94621a, (InterfaceC14013s7) adapterBaseInterfaceM95446a, bVarM95445a, networkSettings));
                    } else {
                        m95453a(adapterBaseInterfaceM95446a, (InterfaceC14013s7) adapterBaseInterfaceM95446a, adDataMo94621a, networkSettings);
                    }
                } else {
                    this.auctionRequestData.m98906a(networkSettings);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private final b m95445a() {
        return new b();
    }

    /* JADX INFO: renamed from: a */
    private final AdapterBaseInterface m95446a(NetworkSettings providerSettings) {
        return C13747c.m96225b().m96238b(providerSettings, this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String(), this.adUnitData.getAdProperties().getLevelPlayAdId().getId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final Map<String, Object> m95449a(NetworkSettings providerSettings, AdapterBaseInterface networkAdapter) {
        String providerDefaultInstance;
        HashMap map = new HashMap();
        if (providerSettings != null) {
            try {
                providerDefaultInstance = providerSettings.getProviderDefaultInstance();
            } catch (Exception e3) {
                C13582i9.m95343d().m95345a(e3);
                IronSourceLoggerManager logger = IronSourceLoggerManager.getLogger();
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
                StringBuilder sb = new StringBuilder();
                sb.append("getProviderEventData ");
                sb.append(providerSettings != null ? providerSettings.getProviderDefaultInstance() : null);
                logger.logException(ironSourceTag, sb.toString(), e3);
            }
        } else {
            providerDefaultInstance = null;
        }
        map.put(IronSourceConstants.EVENTS_PROVIDER, providerDefaultInstance);
        map.put(IronSourceConstants.EVENTS_PROVIDER_ADAPTER_VERSION, networkAdapter != null ? networkAdapter.getAdapterVersion() : null);
        map.put(IronSourceConstants.EVENTS_PROVIDER_SDK_VERSION, networkAdapter != null ? networkAdapter.getNetworkSDKVersion() : null);
        map.put("spId", providerSettings != null ? providerSettings.getSubProviderId() : null);
        map.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
        map.put("instanceType", providerSettings != null ? Integer.valueOf(providerSettings.getInstanceType(this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String())) : null);
        return map;
    }

    /* JADX INFO: renamed from: a */
    private final Map<String, Object> m95450a(String instanceName) {
        NetworkSettings networkSettingsM97791a = this.adUnitData.m97791a(instanceName);
        return m95449a(networkSettingsM97791a, m95446a(networkSettingsM97791a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m95451a(long duration, List<? extends C14132u7> biddingDataList, List<String> reachedTimeout, d biddingDataListener) {
        this.adTools.getEventSender().getToken().m97537a(duration);
        for (C14132u7 c14132u7 : biddingDataList) {
            String strM98504c = c14132u7.m98504c();
            Intrinsics.m151743i(strM98504c, "biddingResponse.instanceName");
            Map<String, Object> mapM95450a = m95450a(strM98504c);
            if (c14132u7.m98502a() != null) {
                this.auctionRequestData.m98908a(c14132u7);
                this.adTools.getEventSender().getToken().m97540a(mapM95450a, c14132u7.m98506e());
            } else {
                this.adTools.getEventSender().getToken().m97541a(mapM95450a, c14132u7.m98506e(), c14132u7.m98503b());
            }
        }
        Iterator<String> it = reachedTimeout.iterator();
        while (it.hasNext()) {
            this.adTools.getEventSender().getToken().m97542b(m95450a(it.next()), duration);
        }
        biddingDataListener.mo95465a(this);
    }

    /* JADX INFO: renamed from: a */
    private final void m95453a(AdapterBaseInterface networkAdapter, InterfaceC14013s7 biddingDataInterface, AdData adData, NetworkSettings providerSettings) {
        StringBuilder sb;
        String str;
        try {
            Map<String, ? extends Object> mapMo96737a = biddingDataInterface.mo96737a(adData);
            if (mapMo96737a != null) {
                this.auctionRequestData.m98907a(providerSettings, mapMo96737a);
            } else {
                this.adTools.getEventSender().getTroubleshoot().m98569a(m95449a(providerSettings, networkAdapter), "Missing bidding data");
            }
        } catch (Exception e3) {
            e = e3;
            C13582i9.m95343d().m95345a(e);
            sb = new StringBuilder();
            str = "prepareAuctionCandidates - exception while calling networkAdapter.getBiddingData - ";
            sb.append(str);
            sb.append(e.getMessage());
            String string = sb.toString();
            IronLog.INTERNAL.error(string);
            this.adTools.getEventSender().getTroubleshoot().m98579f(string);
        } catch (NoClassDefFoundError e4) {
            e = e4;
            C13582i9.m95343d().m95345a(e);
            sb = new StringBuilder();
            str = "prepareAuctionCandidates - error while calling networkAdapter.getBiddingData - ";
            sb.append(str);
            sb.append(e.getMessage());
            String string2 = sb.toString();
            IronLog.INTERNAL.error(string2);
            this.adTools.getEventSender().getTroubleshoot().m98579f(string2);
        }
    }

    /* JADX INFO: renamed from: b */
    private final C14095t7.b m95455b(d biddingDataListener) {
        return new c(biddingDataListener);
    }

    /* JADX INFO: renamed from: a */
    public final void m95456a(@NotNull d biddingDataListener) {
        Intrinsics.m151744j(biddingDataListener, "biddingDataListener");
        C14095t7 c14095t7 = new C14095t7();
        C14095t7.b bVarM95455b = m95455b(biddingDataListener);
        this.adTools.getEventSender().getToken().m97536a();
        this.adTools.m97358c((AbstractRunnableC14298yp) new a(c14095t7, this, bVarM95455b));
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C14240x4 getAuctionRequestData() {
        return this.auctionRequestData;
    }

    @NotNull
    /* JADX INFO: renamed from: c */
    public final List<CallableC13939q7> m95458c() {
        return this.callableList;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m95459d() {
        return !this.callableList.isEmpty();
    }

    /* JADX INFO: renamed from: e */
    public final boolean m95460e() {
        return this.auctionRequestData.m98911d();
    }
}
