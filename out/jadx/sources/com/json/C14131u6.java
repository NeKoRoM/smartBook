package com.json;

import com.json.lifecycle.C13703b;
import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: renamed from: com.ironsource.u6 */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\u0006\u0010\u0010\u001a\u00020\u000e\u0012\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b \u0010!J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\u0010\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\b\u001a\u00020\u0004H\u0002J\u0006\u0010\t\u001a\u00020\u0004J\u0006\u0010\u0005\u001a\u00020\u0004J\u0006\u0010\n\u001a\u00020\u0004J\u0006\u0010\u0007\u001a\u00020\u0004R\u0014\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\fR\u0014\u0010\u0010\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u000fR\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001c¨\u0006\""}, m150671d2 = {"Lcom/ironsource/u6;", "", "", "delay", "", "a", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "g", "h", "e", "Lcom/ironsource/g2;", "Lcom/ironsource/g2;", "loadingData", "Lcom/ironsource/b2;", "Lcom/ironsource/b2;", "interactionData", "Lcom/ironsource/y5;", "c", "Lcom/ironsource/y5;", "mListener", "Lcom/ironsource/pk;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "()Lcom/ironsource/pk;", "mBindLifecycleAwareTimer", "mImpressionTimeoutLifecycleAwareTimer", "", "Z", "isBannerReloadIntervalEnabled", "isBannerImpressionTimeoutEnabled", "isLoadOnShowLoadingMode", "<init>", "(Lcom/ironsource/g2;Lcom/ironsource/b2;Lcom/ironsource/y5;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C14131u6 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13501g2 loadingData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AdUnitInteractionData interactionData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC14278y5 mListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final Lazy mBindLifecycleAwareTimer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final Lazy mImpressionTimeoutLifecycleAwareTimer;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean isBannerReloadIntervalEnabled;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean isBannerImpressionTimeoutEnabled;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final boolean isLoadOnShowLoadingMode;

    /* JADX INFO: renamed from: com.ironsource.u6$a */
    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/pk;", "a", "()Lcom/ironsource/pk;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class a extends Lambda implements Function0<C13915pk> {
        a() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m98496a(C14131u6 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.mListener.mo99024e();
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C13915pk invoke() {
            final C14131u6 c14131u6 = C14131u6.this;
            return new C13915pk(new Runnable() { // from class: com.ironsource.w00
                @Override // java.lang.Runnable
                public final void run() {
                    C14131u6.a.m98496a(c14131u6);
                }
            }, C13703b.m95887d(), new C13850nt());
        }
    }

    /* JADX INFO: renamed from: com.ironsource.u6$b */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m150671d2 = {"Lcom/ironsource/pk;", "a", "()Lcom/ironsource/pk;"}, m150672k = 3, m150673mv = {1, 8, 0})
    static final class b extends Lambda implements Function0<C13915pk> {
        b() {
            super(0);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a */
        public static final void m98499a(C14131u6 this$0) {
            Intrinsics.m151744j(this$0, "this$0");
            this$0.mListener.mo99025f();
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final C13915pk invoke() {
            final C14131u6 c14131u6 = C14131u6.this;
            return new C13915pk(new Runnable() { // from class: com.ironsource.x00
                @Override // java.lang.Runnable
                public final void run() {
                    C14131u6.b.m98499a(c14131u6);
                }
            }, C13703b.m95887d(), new C13850nt());
        }
    }

    public C14131u6(@NotNull C13501g2 loadingData, @NotNull AdUnitInteractionData interactionData, @NotNull InterfaceC14278y5 mListener) {
        Intrinsics.m151744j(loadingData, "loadingData");
        Intrinsics.m151744j(interactionData, "interactionData");
        Intrinsics.m151744j(mListener, "mListener");
        this.loadingData = loadingData;
        this.interactionData = interactionData;
        this.mListener = mListener;
        this.mBindLifecycleAwareTimer = LazyKt.m150666b(new a());
        this.mImpressionTimeoutLifecycleAwareTimer = LazyKt.m150666b(new b());
        this.isBannerReloadIntervalEnabled = loadingData.m94771b() > 0;
        this.isBannerImpressionTimeoutEnabled = interactionData.m93620b() > 0;
        this.isLoadOnShowLoadingMode = loadingData.m94770a() == C13501g2.a.MANUAL_WITH_LOAD_ON_SHOW;
    }

    /* JADX INFO: renamed from: a */
    private final void m98486a(long delay) {
        if (this.isLoadOnShowLoadingMode && this.isBannerReloadIntervalEnabled) {
            m98488c().m97478a(delay);
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m98487b(long delay) {
        if (this.isLoadOnShowLoadingMode && this.isBannerImpressionTimeoutEnabled) {
            m98489d().m97478a(delay);
        }
    }

    /* JADX INFO: renamed from: c */
    private final C13915pk m98488c() {
        return (C13915pk) this.mBindLifecycleAwareTimer.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final C13915pk m98489d() {
        return (C13915pk) this.mImpressionTimeoutLifecycleAwareTimer.getValue();
    }

    /* JADX INFO: renamed from: f */
    private final void m98490f() {
        if (this.isLoadOnShowLoadingMode) {
            m98488c().m97479b();
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m98491g() {
        if (this.isLoadOnShowLoadingMode) {
            m98489d().m97479b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m98492a() {
        IronLog.INTERNAL.verbose();
        m98490f();
    }

    /* JADX INFO: renamed from: b */
    public final void m98493b() {
        IronLog.INTERNAL.verbose();
        m98491g();
    }

    /* JADX INFO: renamed from: e */
    public final void m98494e() {
        IronLog.INTERNAL.verbose();
        m98487b(this.interactionData.m93620b());
    }

    /* JADX INFO: renamed from: h */
    public final void m98495h() {
        if (!this.isBannerReloadIntervalEnabled) {
            IronLog.INTERNAL.verbose("banner reload interval is disabled");
        } else {
            IronLog.INTERNAL.verbose();
            m98486a(this.loadingData.m94771b());
        }
    }
}
