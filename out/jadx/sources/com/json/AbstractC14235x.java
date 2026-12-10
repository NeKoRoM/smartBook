package com.json;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.environment.ContextProvider;
import com.json.mediationsdk.IronSource;
import com.json.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.json.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener;
import com.json.mediationsdk.adunit.adapter.listener.NetworkInitializationListener;
import com.json.mediationsdk.adunit.adapter.utility.AdData;
import com.json.mediationsdk.adunit.adapter.utility.AdapterErrorType;
import com.json.mediationsdk.impressionData.ImpressionData;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.json.mediationsdk.utils.ErrorBuilder;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.mediation.LevelPlayAdInfo;
import java.lang.ref.WeakReference;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.x */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000»\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\n\b&\u0018\u00002\u00020\u0001:\u0001\u0005B\u001f\u0012\u0006\u00103\u001a\u00020/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u000208¢\u0006\u0004\b}\u0010~J\u001a\u0010\u0005\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\b\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\u0006H\u0002J\u000f\u0010\u0005\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0005\u0010\u000bJ\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0002J\b\u0010\u000e\u001a\u00020\u0006H\u0002J\u001a\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002J\b\u0010\u0013\u001a\u00020\u0006H\u0002J \u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002J\b\u0010\u0016\u001a\u00020\u0006H\u0002J\b\u0010\u0017\u001a\u00020\u0006H\u0002J*\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001a\u001a\u00020\u0019H\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001bH\u0004J\b\u0010\u001e\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\u001fH\u0016J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H&J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010$\u001a\u00020#H\u0004J\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u001fJ\u000e\u0010\u0005\u001a\u00020\u00062\u0006\u0010'\u001a\u00020&J\b\u0010(\u001a\u00020\u0006H\u0016J\b\u0010)\u001a\u00020\u0006H$J\u0014\u0010\u0005\u001a\u00020\u00112\n\b\u0002\u0010*\u001a\u0004\u0018\u00010\u0011H\u0004J\b\u0010+\u001a\u00020\u0006H\u0016J \u0010,\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016J\b\u0010-\u001a\u00020\u0006H\u0016J\b\u0010.\u001a\u00020\u0006H\u0016R\u0017\u00103\u001a\u00020/8\u0006¢\u0006\f\n\u0004\b\u0005\u00100\u001a\u0004\b1\u00102R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b(\u00104\u001a\u0004\b5\u00106R$\u0010'\u001a\u0010\u0012\f\u0012\n 9*\u0004\u0018\u00010808078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0016\u0010=\u001a\u00020&8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001e\u0010<R!\u0010A\u001a\f\u0012\u0002\b\u0003\u0012\u0002\b\u0003\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b1\u0010>\u001a\u0004\b?\u0010@R\u0018\u0010D\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010CR\u0018\u0010H\u001a\u0004\u0018\u00010E8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR$\u0010N\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010MR$\u0010Q\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bO\u0010K\u001a\u0004\bP\u0010MR$\u0010T\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bR\u0010K\u001a\u0004\bS\u0010MR$\u0010W\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020\u001f8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bU\u0010K\u001a\u0004\bV\u0010MR\u001a\u0010[\u001a\u00020X8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b5\u0010Y\u001a\u0004\bJ\u0010ZR\u0017\u0010`\u001a\u00020\\8\u0006¢\u0006\f\n\u0004\b]\u0010^\u001a\u0004\bF\u0010_R\u0019\u0010b\u001a\u0004\u0018\u00010\\8\u0006¢\u0006\f\n\u0004\ba\u0010^\u001a\u0004\bU\u0010_R\u0017\u0010e\u001a\u00020\u001f8\u0006¢\u0006\f\n\u0004\bc\u0010K\u001a\u0004\bd\u0010MR\u0017\u0010i\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bf\u0010g\u001a\u0004\ba\u0010hR\u0017\u0010m\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bf\u0010lR\u0017\u0010o\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\bn\u0010g\u001a\u0004\bc\u0010hR\u0017\u0010s\u001a\u00020p8\u0006¢\u0006\f\n\u0004\bd\u0010q\u001a\u0004\b:\u0010rR\u0017\u0010t\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\bV\u0010k\u001a\u0004\bn\u0010lR\u0017\u0010\u001c\u001a\u00020u8\u0006¢\u0006\f\n\u0004\bP\u0010v\u001a\u0004\bj\u0010wR\u0014\u0010x\u001a\u00020\u000f8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b]\u0010lR\u0014\u0010y\u001a\u00020\u00118DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bR\u0010hR\u0016\u0010|\u001a\u0004\u0018\u00010z8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bO\u0010{¨\u0006\u007f"}, m150671d2 = {"Lcom/ironsource/x;", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/listener/AdapterAdListener;", "Lcom/ironsource/y;", "instanceData", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "a", "", "E", "F", "z", "com/ironsource/x$b", "()Lcom/ironsource/x$b;", "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "D", "", "errorCode", "", "errorMessage", "B", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdapterErrorType;", "adapterErrorType", "C", "A", "errorType", "", IronSourceConstants.EVENTS_DURATION, "Lcom/ironsource/m1$a;", "performance", "Lcom/unity3d/mediation/LevelPlayAdInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "x", "Lcom/ironsource/f0;", "adInstancePresenter", "Ljava/lang/Runnable;", "callback", "status", "Lcom/ironsource/c0;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "y", PglCryptUtils.KEY_MESSAGE, "onAdLoadSuccess", C13337bt.f99455b, C13337bt.f99456c, C13337bt.f99459f, "Lcom/ironsource/p2;", "Lcom/ironsource/p2;", "e", "()Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/y;", "l", "()Lcom/ironsource/y;", "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/b0;", "kotlin.jvm.PlatformType", "c", "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/c0;", "loadListener", "Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "f", "()Lcom/ironsource/mediationsdk/adunit/adapter/internal/BaseAdAdapter;", "adapter", "Lcom/ironsource/ta;", "Lcom/ironsource/ta;", "loadDuration", "Lcom/ironsource/yp;", "g", "Lcom/ironsource/yp;", "timeoutRunnable", "<set-?>", "h", "Z", "v", "()Z", "isInstanceLoading", "i", "u", "isInstanceLoaded", "j", "w", "isInstanceOpened", CampaignEx.JSON_KEY_AD_K, "t", "isInstanceFailed", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "()Lcom/ironsource/mediationsdk/adunit/adapter/utility/AdData;", "currentAdData", "Lcom/ironsource/f5;", "m", "Lcom/ironsource/f5;", "()Lcom/ironsource/f5;", "auctionResponseItem", C13832nb.f102296q, "genericNotifications", "o", "s", "isBidder", TtmlNode.TAG_P, "Ljava/lang/String;", "()Ljava/lang/String;", "instanceName", CampaignEx.JSON_KEY_AD_Q, "I", "()I", "instanceType", "r", "instanceSignature", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", "()Lcom/ironsource/mediationsdk/IronSource$AD_UNIT;", ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT, "sessionDepth", "Lcom/ironsource/e0;", "Lcom/ironsource/e0;", "()Lcom/ironsource/e0;", "instanceLoadTimeoutInSeconds", "currentPlacementName", "Lcom/ironsource/mediationsdk/model/Placement;", "()Lcom/ironsource/mediationsdk/model/Placement;", "currentPlacement", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/y;Lcom/ironsource/b0;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC14235x implements AdapterAdListener {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AdInstanceData instanceData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private WeakReference<InterfaceC13308b0> listener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private InterfaceC13344c0 loadListener;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @Nullable
    private final BaseAdAdapter<?, ?> adapter;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private C14098ta loadDuration;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @Nullable
    private AbstractRunnableC14298yp timeoutRunnable;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private boolean isInstanceLoading;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isInstanceLoaded;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private boolean isInstanceOpened;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private boolean isInstanceFailed;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    @NotNull
    private final AdData currentAdData;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    @NotNull
    private final C13467f5 auctionResponseItem;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    @Nullable
    private final C13467f5 genericNotifications;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final boolean isBidder;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    @NotNull
    private final String instanceName;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final int instanceType;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    @NotNull
    private final String instanceSignature;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    @NotNull
    private final IronSource.AD_UNIT adFormat;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final int sessionDepth;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    @NotNull
    private final AdInstancePerformance performance;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.ironsource.x$a */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\t\u0010\nJ\b\u0010\u0003\u001a\u00020\u0002H\u0016J\u001a\u0010\b\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¨\u0006\u000b"}, m150671d2 = {"Lcom/ironsource/x$a;", "Lcom/ironsource/mediationsdk/adunit/adapter/listener/NetworkInitializationListener;", "", "onInitSuccess", "", "errorCode", "", "errorMessage", "onInitFailed", "<init>", "(Lcom/ironsource/x;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    final class a implements NetworkInitializationListener {
        public a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m98875a(AbstractC14235x this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.m98825D();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m98876a(AbstractC14235x this$0, int i3, String str) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.m98832a(i3, str);
        }

        @Override // com.json.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
        public void onInitFailed(final int errorCode, @Nullable final String errorMessage) {
            final AbstractC14235x abstractC14235x = AbstractC14235x.this;
            abstractC14235x.m98853a(new Runnable() { // from class: com.ironsource.l10
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC14235x.a.m98876a(abstractC14235x, errorCode, errorMessage);
                }
            });
        }

        @Override // com.json.mediationsdk.adunit.adapter.listener.NetworkInitializationListener
        public void onInitSuccess() {
            final AbstractC14235x abstractC14235x = AbstractC14235x.this;
            abstractC14235x.m98853a(new Runnable() { // from class: com.ironsource.k10
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC14235x.a.m98875a(abstractC14235x);
                }
            });
        }
    }

    /* JADX INFO: renamed from: com.ironsource.x$b */
    @Metadata(m150670d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u0004"}, m150671d2 = {"com/ironsource/x$b", "Lcom/ironsource/yp;", "", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b extends AbstractRunnableC14298yp {
        b() {
        }

        @Override // com.json.AbstractRunnableC14298yp
        /* JADX INFO: renamed from: a */
        public void mo93692a() {
            long jM98377a = C14098ta.m98377a(AbstractC14235x.this.loadDuration);
            IronLog.INTERNAL.verbose(AbstractC14235x.this.m98850a("Load duration = " + jM98377a + ", isBidder = " + AbstractC14235x.this.getIsBidder()));
            AbstractC14235x.this.isInstanceFailed = true;
            AbstractC14235x.this.getAdTools().getEventSender().getLoad().m98248a(jM98377a, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT);
            AbstractC14235x.this.getAdTools().getEventSender().getLoad().m98249a(jM98377a, IronSourceError.ERROR_LOAD_FAILED_TIMEOUT, "time out");
            AbstractC14235x abstractC14235x = AbstractC14235x.this;
            IronSourceError ironSourceErrorBuildLoadFailedError = ErrorBuilder.buildLoadFailedError("time out");
            Intrinsics.m151743i(ironSourceErrorBuildLoadFailedError, "buildLoadFailedError(errorMessage)");
            abstractC14235x.m98835a(ironSourceErrorBuildLoadFailedError);
        }
    }

    public AbstractC14235x(@NotNull C13897p2 adTools, @NotNull AdInstanceData instanceData, @NotNull InterfaceC13308b0 listener) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(instanceData, "instanceData");
        Intrinsics.m151744j(listener, "listener");
        this.adTools = adTools;
        this.instanceData = instanceData;
        this.listener = new WeakReference<>(listener);
        this.currentAdData = instanceData.getAdData();
        this.auctionResponseItem = instanceData.m98988n();
        this.genericNotifications = instanceData.getGenericNotifications();
        this.isBidder = instanceData.m98984j().m98611j();
        this.instanceName = instanceData.getInstanceName();
        this.instanceType = instanceData.getInstanceType();
        this.instanceSignature = instanceData.getSignature();
        this.adFormat = instanceData.getAdFormat();
        this.sessionDepth = instanceData.m98996v();
        this.performance = instanceData.getPerformance();
        BaseAdAdapter<?, ?> baseAdAdapterM98828a = m98828a(instanceData);
        this.adapter = baseAdAdapterM98828a;
        adTools.getEventSender().m95860a(new C14309z(adTools, instanceData, baseAdAdapterM98828a));
        adTools.getEventSender().m95860a(new C13825n4(instanceData.m98985k()));
    }

    /* JADX INFO: renamed from: A */
    private final void m98822A() {
        IronLog.INTERNAL.verbose(m98831a(this, (String) null, 1, (Object) null));
        this.adTools.getEventSender().getAdInteraction().m95426a(m98861j());
        InterfaceC13308b0 interfaceC13308b0 = this.listener.get();
        if (interfaceC13308b0 != null) {
            interfaceC13308b0.mo93607a(this);
        }
    }

    /* JADX INFO: renamed from: B */
    private final void m98823B() {
        IronLog ironLog = IronLog.INTERNAL;
        InterfaceC13344c0 interfaceC13344c0 = null;
        ironLog.verbose(m98831a(this, (String) null, 1, (Object) null));
        m98827F();
        if (this.isInstanceFailed || this.isInstanceLoaded) {
            return;
        }
        this.isInstanceLoaded = true;
        long jM98377a = C14098ta.m98377a(this.loadDuration);
        ironLog.verbose(m98850a("Load duration = " + jM98377a));
        this.adTools.getEventSender().getLoad().m98250a(jM98377a, false);
        m98852a(C13728m1.a.LoadedSuccessfully);
        InterfaceC13344c0 interfaceC13344c1 = this.loadListener;
        if (interfaceC13344c1 == null) {
            Intrinsics.m151734B("loadListener");
        } else {
            interfaceC13344c0 = interfaceC13344c1;
        }
        interfaceC13344c0.mo93786a(this);
    }

    /* JADX INFO: renamed from: C */
    private final void m98824C() {
        IronLog.INTERNAL.verbose(m98831a(this, (String) null, 1, (Object) null));
        if (this.isInstanceOpened) {
            return;
        }
        this.isInstanceOpened = true;
        this.adTools.getEventSender().getAdInteraction().m95438g(m98861j());
        m98852a(C13728m1.a.ShowedSuccessfully);
        InterfaceC13308b0 interfaceC13308b0 = this.listener.get();
        if (interfaceC13308b0 != null) {
            interfaceC13308b0.mo93608b(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final void m98825D() {
        IronLog.INTERNAL.verbose(m98831a(this, (String) null, 1, (Object) null));
        m98827F();
        if (this.isInstanceFailed) {
            return;
        }
        m98849z();
    }

    /* JADX INFO: renamed from: E */
    private final void m98826E() {
        m98827F();
        b bVarM98830a = m98830a();
        this.timeoutRunnable = bVarM98830a;
        if (bVarM98830a != null) {
            this.adTools.m97278a((AbstractRunnableC14298yp) bVarM98830a, TimeUnit.SECONDS.toMillis(m98848m()));
        }
    }

    /* JADX INFO: renamed from: F */
    private final void m98827F() {
        AbstractRunnableC14298yp abstractRunnableC14298yp = this.timeoutRunnable;
        if (abstractRunnableC14298yp != null) {
            this.adTools.m97285b(abstractRunnableC14298yp);
            this.timeoutRunnable = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private final BaseAdAdapter<?, ?> m98828a(AdInstanceData instanceData) {
        return this.adTools.m97355a(instanceData);
    }

    /* JADX INFO: renamed from: a */
    private final b m98830a() {
        return new b();
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m98831a(AbstractC14235x abstractC14235x, String str, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createLogMessage");
        }
        if ((i3 & 1) != 0) {
            str = null;
        }
        return abstractC14235x.m98850a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m98832a(int errorCode, String errorMessage) {
        IronLog.INTERNAL.verbose(m98850a("error = " + errorCode + ", " + errorMessage));
        m98827F();
        this.isInstanceFailed = true;
        m98834a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, errorCode, errorMessage, C14098ta.m98377a(this.loadDuration));
        m98835a(new IronSourceError(errorCode, errorMessage));
    }

    /* JADX INFO: renamed from: a */
    private final void m98833a(AdapterErrorType adapterErrorType, int errorCode, String errorMessage) {
        long jM98377a = C14098ta.m98377a(this.loadDuration);
        IronLog.INTERNAL.verbose(m98850a("Load duration = " + jM98377a + ", error = " + errorCode + ", " + errorMessage));
        m98827F();
        m98834a(adapterErrorType, errorCode, errorMessage, jM98377a);
        this.isInstanceFailed = true;
        m98835a(new IronSourceError(errorCode, errorMessage));
    }

    /* JADX INFO: renamed from: a */
    private final void m98834a(AdapterErrorType errorType, int errorCode, String errorMessage, long duration) {
        if (errorType == AdapterErrorType.ADAPTER_ERROR_TYPE_NO_FILL) {
            this.adTools.getEventSender().getLoad().m98255b(duration, errorCode);
        } else {
            this.adTools.getEventSender().getLoad().m98249a(duration, errorCode, errorMessage);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m98835a(IronSourceError error) {
        m98852a(C13728m1.a.FailedToLoad);
        InterfaceC13344c0 interfaceC13344c0 = this.loadListener;
        if (interfaceC13344c0 == null) {
            Intrinsics.m151734B("loadListener");
            interfaceC13344c0 = null;
        }
        interfaceC13344c0.mo93785a(error, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final void m98837a(AbstractC14235x this$0, AdapterErrorType adapterErrorType, int i3, String errorMessage) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(adapterErrorType, "$adapterErrorType");
        Intrinsics.m151744j(errorMessage, "$errorMessage");
        this$0.m98833a(adapterErrorType, i3, errorMessage);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final void m98842c(AbstractC14235x this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m98822A();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m98843d(AbstractC14235x this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m98823B();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final void m98844e(AbstractC14235x this$0) {
        Intrinsics.m151744j(this$0, "this$0");
        this$0.m98824C();
    }

    /* JADX INFO: renamed from: m */
    private final int m98848m() {
        Integer numM94607e = this.instanceData.m98988n().m94607e();
        return (numM94607e == null || numM94607e.intValue() <= 0) ? this.instanceData.m98983i().getInstanceLoadTimeout() : numM94607e.intValue();
    }

    /* JADX INFO: renamed from: z */
    private final void m98849z() {
        IronLog.INTERNAL.verbose(m98831a(this, (String) null, 1, (Object) null));
        try {
            m98826E();
            mo97241y();
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str = "unexpected error while calling adapter.loadAd() - " + th.getMessage();
            IronLog.INTERNAL.error(m98850a(str));
            this.adTools.getEventSender().getTroubleshoot().m98579f(str);
            m98833a(AdapterErrorType.ADAPTER_ERROR_TYPE_INTERNAL, 510, str);
        }
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected final String m98850a(@Nullable String message) {
        return this.adTools.m95596a(message, this.instanceSignature);
    }

    /* JADX INFO: renamed from: a */
    public final void m98851a(@NotNull InterfaceC13344c0 listener) {
        Intrinsics.m151744j(listener, "listener");
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(m98831a(this, (String) null, 1, (Object) null));
        this.loadListener = listener;
        this.isInstanceLoading = true;
        try {
            this.adTools.getEventSender().getLoad().m98252a(false);
            this.loadDuration = new C14098ta();
            m98826E();
            BaseAdAdapter<?, ?> baseAdAdapter = this.adapter;
            Intrinsics.m151741g(baseAdAdapter);
            AdapterBaseInterface networkAdapter = baseAdAdapter.getNetworkAdapter();
            if (networkAdapter != null) {
                networkAdapter.init(this.instanceData.getAdData(), ContextProvider.getInstance().getApplicationContext(), new a());
            } else {
                String str = "loadAd - network adapter not available " + this.instanceSignature;
                ironLog.error(m98850a(str));
                m98832a(C14089t1.m98317c(this.instanceData.getAdFormat()), str);
            }
        } catch (Throwable th) {
            C13582i9.m95343d().m95345a(th);
            String str2 = "loadAd - exception = " + th.getLocalizedMessage();
            IronLog.INTERNAL.error(m98850a(str2));
            this.adTools.getEventSender().getTroubleshoot().m98579f(str2);
            m98832a(C14089t1.m98317c(this.instanceData.getAdFormat()), str2);
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo97240a(@NotNull InterfaceC13462f0 adInstancePresenter);

    /* JADX INFO: renamed from: a */
    protected final void m98852a(@NotNull C13728m1.a performance) {
        Intrinsics.m151744j(performance, "performance");
        this.instanceData.m98975a(performance);
    }

    /* JADX INFO: renamed from: a */
    protected final void m98853a(@NotNull Runnable callback) {
        Intrinsics.m151744j(callback, "callback");
        this.adTools.m97279a(callback);
    }

    /* JADX INFO: renamed from: a */
    public final void m98854a(boolean status) {
        this.adTools.getEventSender().getAdInteraction().m95431a(status);
    }

    /* JADX INFO: renamed from: b */
    public void mo97483b() {
        IronLog.INTERNAL.verbose(m98831a(this, (String) null, 1, (Object) null));
        m98827F();
        this.adTools.getEventSender().getLoad().m98246a(this.sessionDepth);
    }

    @NotNull
    /* JADX INFO: renamed from: c, reason: from getter */
    public final IronSource.AD_UNIT getAdFormat() {
        return this.adFormat;
    }

    @NotNull
    /* JADX INFO: renamed from: d */
    public LevelPlayAdInfo mo97586d() {
        String strM93611b = this.instanceData.m98983i().getAdProperties().getAdUnitId();
        String string = this.instanceData.getAdFormat().toString();
        Intrinsics.m151743i(string, "instanceData.adFormat.toString()");
        return new LevelPlayAdInfo(strM93611b, string, this.instanceData.m98988n().m94602a(m98861j()), null, 8, null);
    }

    @NotNull
    /* JADX INFO: renamed from: e, reason: from getter */
    public final C13897p2 getAdTools() {
        return this.adTools;
    }

    @Nullable
    /* JADX INFO: renamed from: f */
    public final BaseAdAdapter<?, ?> m98857f() {
        return this.adapter;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    public final C13467f5 getAuctionResponseItem() {
        return this.auctionResponseItem;
    }

    @NotNull
    /* JADX INFO: renamed from: h, reason: from getter */
    protected final AdData getCurrentAdData() {
        return this.currentAdData;
    }

    @Nullable
    /* JADX INFO: renamed from: i */
    protected final Placement m98860i() {
        return this.instanceData.m98983i().getAdProperties().getPlacement();
    }

    @NotNull
    /* JADX INFO: renamed from: j */
    protected final String m98861j() {
        return this.instanceData.m98983i().m97803m();
    }

    @Nullable
    /* JADX INFO: renamed from: k, reason: from getter */
    public final C13467f5 getGenericNotifications() {
        return this.genericNotifications;
    }

    @NotNull
    /* JADX INFO: renamed from: l, reason: from getter */
    protected final AdInstanceData getInstanceData() {
        return this.instanceData;
    }

    @NotNull
    /* JADX INFO: renamed from: n, reason: from getter */
    public final String getInstanceName() {
        return this.instanceName;
    }

    @NotNull
    /* JADX INFO: renamed from: o, reason: from getter */
    public final String getInstanceSignature() {
        return this.instanceSignature;
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdClicked() {
        m98853a(new Runnable() { // from class: com.ironsource.i10
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14235x.m98842c(this.f100620b);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadFailed(@NotNull final AdapterErrorType adapterErrorType, final int errorCode, @NotNull final String errorMessage) {
        Intrinsics.m151744j(adapterErrorType, "adapterErrorType");
        Intrinsics.m151744j(errorMessage, "errorMessage");
        m98853a(new Runnable() { // from class: com.ironsource.h10
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14235x.m98837a(this.f100439b, adapterErrorType, errorCode, errorMessage);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdLoadSuccess() {
        m98853a(new Runnable() { // from class: com.ironsource.g10
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14235x.m98843d(this.f100279b);
            }
        });
    }

    @Override // com.json.mediationsdk.adunit.adapter.internal.listener.AdapterAdListener
    public void onAdOpened() {
        m98853a(new Runnable() { // from class: com.ironsource.j10
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC14235x.m98844e(this.f100776b);
            }
        });
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final int getInstanceType() {
        return this.instanceType;
    }

    @NotNull
    /* JADX INFO: renamed from: q, reason: from getter */
    public final AdInstancePerformance getPerformance() {
        return this.performance;
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final int getSessionDepth() {
        return this.sessionDepth;
    }

    /* JADX INFO: renamed from: s, reason: from getter */
    public final boolean getIsBidder() {
        return this.isBidder;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final boolean getIsInstanceFailed() {
        return this.isInstanceFailed;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final boolean getIsInstanceLoaded() {
        return this.isInstanceLoaded;
    }

    /* JADX INFO: renamed from: v, reason: from getter */
    public final boolean getIsInstanceLoading() {
        return this.isInstanceLoading;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final boolean getIsInstanceOpened() {
        return this.isInstanceOpened;
    }

    /* JADX INFO: renamed from: x */
    public boolean m98874x() {
        return this.isInstanceLoaded;
    }

    /* JADX INFO: renamed from: y */
    protected abstract void mo97241y();
}
