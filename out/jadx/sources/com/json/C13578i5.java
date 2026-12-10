package com.json;

import android.text.TextUtils;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.utils.IronSourceConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.ironsource.i5 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010 \u001a\u00020\u001d\u0012\u0006\u0010$\u001a\u00020!¢\u0006\u0004\b6\u00107Jj\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0014\u001a\u0004\u0018\u00010\tH\u0002J@\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000f2\u0006\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0012\u0010\u0016\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\fH\u0002J\u0018\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001a\u0010-\u001a\u00020)8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b\u0016\u0010,R\u0014\u00101\u001a\u00020.8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104¨\u00068"}, m150671d2 = {"Lcom/ironsource/i5;", "Lcom/ironsource/lu;", "Lcom/ironsource/a0;", "adInstanceFactory", "Lcom/ironsource/mu;", "waterfallFetcherListener", "", "Lcom/ironsource/f5;", "newWaterfall", "", "auctionId", "genericNotifications", "Lorg/json/JSONObject;", "genericParams", "configurations", "", "auctionTrial", "", "elapsedTime", "troubleshootErrorCode", "troubleshootErrorMessage", "", "a", "errorCode", "errorMessage", IronSourceConstants.AUCTION_FALLBACK, "Lcom/ironsource/nu;", "waterfallInstances", "config", "Lcom/ironsource/p2;", "e", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/s1;", "f", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/j5;", "g", "Lcom/ironsource/j5;", "auctioneer", "Lcom/ironsource/on;", "h", "Lcom/ironsource/on;", "()Lcom/ironsource/on;", "outcomeReporter", "Lcom/ironsource/xm;", "i", "Lcom/ironsource/xm;", "fallbackWaterfallFetcher", "Lcom/ironsource/k5;", "j", "Lcom/ironsource/k5;", "completionListenerStrongReference", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/s1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
@SourceDebugExtension
public final class C13578i5 extends AbstractC13720lu {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adTools;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final C13614j5 auctioneer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13881on outcomeReporter;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    @NotNull
    private final C14258xm fallbackWaterfallFetcher;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    @Nullable
    private InterfaceC13651k5 completionListenerStrongReference;

    /* JADX INFO: renamed from: com.ironsource.i5$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u00009\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JZ\u0010\u0012\u001a\u00020\u00112\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u00032\u0006\u0010\t\u001a\u00020\b2\b\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u0016J0\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016J\u0018\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u0005H\u0016¨\u0006\u0017"}, m150671d2 = {"com/ironsource/i5$a", "Lcom/ironsource/k5;", "", "Lcom/ironsource/f5;", "newWaterfall", "", "auctionId", "genericNotifications", "Lorg/json/JSONObject;", "genericParams", "configurations", "", "auctionTrial", "", "elapsedTime", "troubleshootErrorCode", "troubleshootErrorMessage", "", "a", "errorCode", "errorMessage", IronSourceConstants.AUCTION_FALLBACK, "errorReason", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13651k5 {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC12905a0 f100636b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC13814mu f100637c;

        a(InterfaceC12905a0 interfaceC12905a0, InterfaceC13814mu interfaceC13814mu) {
            this.f100636b = interfaceC12905a0;
            this.f100637c = interfaceC13814mu;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m95313a(C13578i5 this$0, InterfaceC12905a0 adInstanceFactory, InterfaceC13814mu waterfallFetcherListener, int i3, String errorMessage, int i4, String auctionFallback, long j3) {
            Intrinsics.m151744j(this$0, "this$0");
            Intrinsics.m151744j(adInstanceFactory, "$adInstanceFactory");
            Intrinsics.m151744j(waterfallFetcherListener, "$waterfallFetcherListener");
            Intrinsics.m151744j(errorMessage, "$errorMessage");
            Intrinsics.m151744j(auctionFallback, "$auctionFallback");
            this$0.completionListenerStrongReference = null;
            this$0.m95304a(adInstanceFactory, waterfallFetcherListener, i3, errorMessage, i4, auctionFallback, j3);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m95314a(C13578i5 this$0, InterfaceC12905a0 adInstanceFactory, InterfaceC13814mu waterfallFetcherListener, List newWaterfall, String auctionId, C13467f5 genericNotifications, JSONObject genericParams, JSONObject jSONObject, int i3, long j3, int i4, String str) {
            Intrinsics.m151744j(this$0, "this$0");
            Intrinsics.m151744j(adInstanceFactory, "$adInstanceFactory");
            Intrinsics.m151744j(waterfallFetcherListener, "$waterfallFetcherListener");
            Intrinsics.m151744j(newWaterfall, "$newWaterfall");
            Intrinsics.m151744j(auctionId, "$auctionId");
            Intrinsics.m151744j(genericNotifications, "$genericNotifications");
            Intrinsics.m151744j(genericParams, "$genericParams");
            this$0.completionListenerStrongReference = null;
            this$0.m95305a(adInstanceFactory, waterfallFetcherListener, newWaterfall, auctionId, genericNotifications, genericParams, jSONObject, i3, j3, i4, str);
        }

        @Override // com.json.InterfaceC13651k5
        /* JADX INFO: renamed from: a */
        public void mo95317a(int errorCode, @NotNull String errorReason) {
            Intrinsics.m151744j(errorReason, "errorReason");
            this.f100637c.mo95782a(errorCode, errorReason);
        }

        @Override // com.json.InterfaceC13687l4
        /* JADX INFO: renamed from: a */
        public void mo95044a(final int errorCode, @NotNull final String errorMessage, final int auctionTrial, @NotNull final String auctionFallback, final long elapsedTime) {
            Intrinsics.m151744j(errorMessage, "errorMessage");
            Intrinsics.m151744j(auctionFallback, "auctionFallback");
            C13897p2 c13897p2 = C13578i5.this.adTools;
            final C13578i5 c13578i5 = C13578i5.this;
            final InterfaceC12905a0 interfaceC12905a0 = this.f100636b;
            final InterfaceC13814mu interfaceC13814mu = this.f100637c;
            c13897p2.m97279a(new Runnable() { // from class: com.ironsource.sw
                @Override // java.lang.Runnable
                public final void run() {
                    C13578i5.a.m95313a(c13578i5, interfaceC12905a0, interfaceC13814mu, errorCode, errorMessage, auctionTrial, auctionFallback, elapsedTime);
                }
            });
        }

        @Override // com.json.InterfaceC13687l4
        /* JADX INFO: renamed from: a */
        public void mo95058a(@NotNull final List<C13467f5> newWaterfall, @NotNull final String auctionId, @NotNull final C13467f5 genericNotifications, @NotNull final JSONObject genericParams, @Nullable final JSONObject configurations, final int auctionTrial, final long elapsedTime, final int troubleshootErrorCode, @Nullable final String troubleshootErrorMessage) {
            Intrinsics.m151744j(newWaterfall, "newWaterfall");
            Intrinsics.m151744j(auctionId, "auctionId");
            Intrinsics.m151744j(genericNotifications, "genericNotifications");
            Intrinsics.m151744j(genericParams, "genericParams");
            C13897p2 c13897p2 = C13578i5.this.adTools;
            final C13578i5 c13578i5 = C13578i5.this;
            final InterfaceC12905a0 interfaceC12905a0 = this.f100636b;
            final InterfaceC13814mu interfaceC13814mu = this.f100637c;
            c13897p2.m97279a(new Runnable() { // from class: com.ironsource.tw
                @Override // java.lang.Runnable
                public final void run() {
                    C13578i5.a.m95314a(c13578i5, interfaceC12905a0, interfaceC13814mu, newWaterfall, auctionId, genericNotifications, genericParams, configurations, auctionTrial, elapsedTime, troubleshootErrorCode, troubleshootErrorMessage);
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13578i5(@NotNull C13897p2 adTools, @NotNull AbstractC14007s1 adUnitData) {
        super(adTools, adUnitData);
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        this.adTools = adTools;
        this.adUnitData = adUnitData;
        C13614j5 c13614j5 = new C13614j5(adTools, adUnitData);
        this.auctioneer = c13614j5;
        this.outcomeReporter = c13614j5.getOutcomeReporter();
        this.fallbackWaterfallFetcher = new C14258xm(adTools, adUnitData);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m95304a(InterfaceC12905a0 adInstanceFactory, InterfaceC13814mu waterfallFetcherListener, int errorCode, String errorMessage, int auctionTrial, String auctionFallback, long elapsedTime) {
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adTools, "Auction failed | moving to fallback waterfall (error " + errorCode + " - " + errorMessage + ')', (String) null, 2, (Object) null));
        this.adTools.getEventSender().getCom.ironsource.u3.f java.lang.String().m95617a(elapsedTime, errorCode, errorMessage);
        this.fallbackWaterfallFetcher.m98962a(waterfallFetcherListener, auctionTrial, auctionFallback, adInstanceFactory);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m95305a(InterfaceC12905a0 adInstanceFactory, InterfaceC13814mu waterfallFetcherListener, List<C13467f5> newWaterfall, String auctionId, C13467f5 genericNotifications, JSONObject genericParams, JSONObject configurations, int auctionTrial, long elapsedTime, int troubleshootErrorCode, String troubleshootErrorMessage) {
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adTools, (String) null, (String) null, 3, (Object) null));
        AuctionResponseData auctionResponseData = new AuctionResponseData(auctionId, genericParams, genericNotifications, auctionTrial, "");
        if (!TextUtils.isEmpty(troubleshootErrorMessage)) {
            this.adTools.getEventSender().getTroubleshoot().m98563a(troubleshootErrorCode, troubleshootErrorMessage);
        }
        m95310a(configurations);
        WaterfallInstances waterfallInstancesM95995a = m95995a(newWaterfall, auctionResponseData, adInstanceFactory);
        this.adTools.getEventSender().m95860a(new C13825n4(auctionResponseData));
        this.adTools.getEventSender().getCom.ironsource.u3.f java.lang.String().m95618a(elapsedTime, this.adUnitData.m97812w());
        this.adTools.getEventSender().getCom.ironsource.u3.f java.lang.String().m95621c(waterfallInstancesM95995a.m97175d());
        m95309a(waterfallInstancesM95995a, waterfallFetcherListener);
    }

    /* JADX INFO: renamed from: a */
    private final void m95309a(WaterfallInstances waterfallInstances, InterfaceC13814mu waterfallFetcherListener) {
        this.adTools.getAuctionHistory().m95614a(waterfallInstances);
        waterfallFetcherListener.mo95783a(waterfallInstances);
    }

    /* JADX INFO: renamed from: a */
    private final void m95310a(JSONObject config) {
        int i3;
        try {
            if (config == null) {
                this.adUnitData.m97794b(false);
                IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adTools, "loading configuration from auction response is null, using the following: " + this.adUnitData.m97812w(), (String) null, 2, (Object) null));
                return;
            }
            try {
                if (config.has(C13748d.f101450w) && (i3 = config.getInt(C13748d.f101450w)) > 0) {
                    this.adUnitData.m97792a(i3);
                }
                if (config.has(C13748d.f101451x)) {
                    this.adUnitData.m97793a(config.getBoolean(C13748d.f101451x));
                }
                this.adUnitData.m97794b(config.optBoolean(C13748d.f101452y, false));
                IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adTools, this.adUnitData.m97812w(), (String) null, 2, (Object) null));
            } catch (JSONException e3) {
                C13582i9.m95343d().m95345a(e3);
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.error("failed to update loading configuration for" + this.adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String() + " Error: " + e3.getMessage());
                ironLog.verbose(C13647k1.m95593a(this.adTools, this.adUnitData.m97812w(), (String) null, 2, (Object) null));
            }
        } catch (Throwable th) {
            IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adTools, this.adUnitData.m97812w(), (String) null, 2, (Object) null));
            throw th;
        }
    }

    @Override // com.json.AbstractC13720lu
    @NotNull
    /* JADX INFO: renamed from: a, reason: from getter */
    public InterfaceC13881on getOutcomeReporter() {
        return this.outcomeReporter;
    }

    @Override // com.json.AbstractC13720lu
    /* JADX INFO: renamed from: a */
    public void mo95312a(@NotNull InterfaceC12905a0 adInstanceFactory, @NotNull InterfaceC13814mu waterfallFetcherListener) {
        Intrinsics.m151744j(adInstanceFactory, "adInstanceFactory");
        Intrinsics.m151744j(waterfallFetcherListener, "waterfallFetcherListener");
        a aVar = new a(adInstanceFactory, waterfallFetcherListener);
        this.auctioneer.m95476b(aVar);
        this.completionListenerStrongReference = aVar;
    }
}
