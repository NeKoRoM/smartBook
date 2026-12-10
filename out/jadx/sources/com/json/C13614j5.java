package com.json;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.AuctionRequestParams;
import com.json.mediationsdk.C13767e;
import com.json.mediationsdk.C13768f;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.j5 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0011\u001a\u00020\u000f\u0012\u0006\u0010\u0014\u001a\u00020\u0012¢\u0006\u0004\b\"\u0010#J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\u0018\u0010\t\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H\u0002J\u0018\u0010\u0005\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0014\u0010\u0005\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0002J\n\u0010\u0005\u001a\u0004\u0018\u00010\rH\u0002J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016R\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0017\u0010!\u001a\u00020\u001d8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\t\u0010 ¨\u0006$"}, m150671d2 = {"Lcom/ironsource/j5;", "", "Lcom/ironsource/k5;", "completionListener", "", "a", "Lcom/ironsource/j4;", C14128u3.f103863f, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "sessionDepth", "Lcom/ironsource/mediationsdk/i;", "", PglCryptUtils.KEY_MESSAGE, "Lcom/ironsource/p2;", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/s1;", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/ta;", "c", "Lcom/ironsource/ta;", "mInitDuration", "Lcom/ironsource/mediationsdk/e;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/ironsource/mediationsdk/e;", "auctionHandler", "Lcom/ironsource/w4;", "e", "Lcom/ironsource/w4;", "()Lcom/ironsource/w4;", "outcomeReporter", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/s1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public class C13614j5 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final C14098ta mInitDuration;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13767e auctionHandler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C14203w4 outcomeReporter;

    /* JADX INFO: renamed from: com.ironsource.j5$a */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006\b"}, m150671d2 = {"com/ironsource/j5$a", "Lcom/ironsource/j4$d;", "Lcom/ironsource/j4;", C14128u3.f103863f, "", "a", "", "error", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements C13613j4.d {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC13651k5 f100794b;

        a(InterfaceC13651k5 interfaceC13651k5) {
            this.f100794b = interfaceC13651k5;
        }

        @Override // com.json.C13613j4.d
        /* JADX INFO: renamed from: a */
        public void mo95465a(@NotNull C13613j4 auction) {
            Intrinsics.m151744j(auction, "auction");
            C13614j5.this.m95474b(auction, this.f100794b);
        }

        @Override // com.json.C13613j4.d
        /* JADX INFO: renamed from: a */
        public void mo95466a(@NotNull C13613j4 auction, @NotNull String error) {
            Intrinsics.m151744j(auction, "auction");
            Intrinsics.m151744j(error, "error");
            C13614j5.this.m95474b(auction, this.f100794b);
        }
    }

    /* JADX INFO: renamed from: com.ironsource.j5$b */
    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/j5$b", "Lcom/ironsource/yp;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b extends AbstractRunnableC14298yp {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC13651k5 f100796b;

        b(InterfaceC13651k5 interfaceC13651k5) {
            this.f100796b = interfaceC13651k5;
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            C13614j5.this.m95473a(this.f100796b);
        }
    }

    public C13614j5(@NotNull C13897p2 adTools, @NotNull AbstractC14007s1 adUnitData) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        this.adTools = adTools;
        this.adUnitData = adUnitData;
        this.mInitDuration = new C14098ta();
        C13541h5 auctionSettings = adUnitData.getAuctionSettings();
        String sessionId = IronSourceUtils.getSessionId();
        Intrinsics.m151743i(sessionId, "getSessionId()");
        C13767e c13767e = new C13767e(new C13768f(auctionSettings, sessionId));
        this.auctionHandler = c13767e;
        this.outcomeReporter = new C14203w4(adTools, c13767e);
    }

    /* JADX INFO: renamed from: a */
    private final AuctionRequestParams m95467a(C13613j4 auction, int sessionDepth) {
        AuctionRequestParams auctionRequestParams = new AuctionRequestParams(this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String());
        auctionRequestParams.m96421b(IronSourceUtils.isEncryptedResponse());
        auctionRequestParams.m96417a(auction.getAuctionRequestData().m98905a());
        auctionRequestParams.m96416a(auction.getAuctionRequestData().m98909b());
        auctionRequestParams.m96412a(this.adTools.getAuctionHistory());
        auctionRequestParams.m96409a(sessionDepth);
        auctionRequestParams.m96411a(this.adTools.m97364m());
        C14116ts testSuiteLoadAdConfig = this.adUnitData.getAdProperties().getTestSuiteLoadAdConfig();
        auctionRequestParams.m96429e(testSuiteLoadAdConfig != null ? testSuiteLoadAdConfig.m98458b() : false);
        InterfaceC14314z4 auctionRequestEnricher = this.adTools.getAuctionRequestEnricher();
        if (auctionRequestEnricher != null) {
            auctionRequestEnricher.mo95834a(auctionRequestParams);
        }
        return auctionRequestParams;
    }

    /* JADX INFO: renamed from: a */
    private final String m95468a() {
        return C13647k1.m95593a(this.adTools, (String) null, (String) null, 2, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    private final String m95469a(String message) {
        return C13647k1.m95593a(this.adTools, message, (String) null, 2, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    private final void m95470a(C13613j4 auction, InterfaceC13651k5 completionListener) {
        if (auction.m95459d()) {
            auction.m95456a(new a(completionListener));
        } else {
            m95474b(auction, completionListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m95473a(InterfaceC13651k5 completionListener) {
        IronLog.INTERNAL.verbose(m95468a());
        this.adTools.getEventSender().getCom.ironsource.u3.f java.lang.String().m95615a();
        C13613j4 c13613j4 = new C13613j4(this.adTools, this.adUnitData);
        if (this.adUnitData.getCollectBiddingDataAsyncEnabled()) {
            m95470a(c13613j4, completionListener);
        } else {
            m95474b(c13613j4, completionListener);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public final void m95474b(C13613j4 auction, InterfaceC13651k5 listener) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m95469a("auction waterfallString = " + ((Object) auction.getAuctionRequestData().getWaterfallString())));
        if (auction.m95460e()) {
            this.adTools.getEventSender().getCom.ironsource.u3.f java.lang.String().m95620b(auction.getAuctionRequestData().getWaterfallString().toString());
            this.auctionHandler.m96382a(ContextProvider.getInstance().getApplicationContext(), m95467a(auction, this.adTools.m95608g()), listener);
        } else {
            ironLog.verbose(m95469a("auction failed - no candidates"));
            this.adTools.getEventSender().getCom.ironsource.u3.f java.lang.String().m95616a(1005, "No candidates available for auctioning");
            listener.mo95317a(C14089t1.m98319e(this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String()), "no available ad to load");
        }
    }

    @NotNull
    /* JADX INFO: renamed from: b, reason: from getter */
    public final C14203w4 getOutcomeReporter() {
        return this.outcomeReporter;
    }

    /* JADX INFO: renamed from: b */
    public void m95476b(@NotNull InterfaceC13651k5 completionListener) {
        Intrinsics.m151744j(completionListener, "completionListener");
        IronLog.INTERNAL.verbose(m95468a());
        long jM94990k = this.adUnitData.getAuctionSettings().m94990k() - C14098ta.m98377a(this.mInitDuration);
        if (jM94990k > 0) {
            this.adTools.m97278a((AbstractRunnableC14298yp) new b(completionListener), jM94990k);
        } else {
            m95473a(completionListener);
        }
    }
}
