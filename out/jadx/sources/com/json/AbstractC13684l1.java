package com.json;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.C13748d;
import com.json.mediationsdk.logger.IronLog;
import com.json.mediationsdk.logger.IronSourceError;
import com.json.mediationsdk.model.Placement;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.l1 */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0002\b&\u0018\u00002\u00020\u0001:\u0001\u0006B\u001f\u0012\u0006\u0010:\u001a\u000209\u0012\u0006\u0010\u0018\u001a\u00020\u0014\u0012\u0006\u0010(\u001a\u00020%¢\u0006\u0004\b;\u0010<J\u000f\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\b\u0010\u0006\u001a\u00020\u0005H$J\u000e\u0010\u0006\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007J\u000e\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\nJ\u0006\u0010\f\u001a\u00020\tJ\u0018\u0010\u0006\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0004J\b\u0010\u0012\u001a\u00020\u0011H\u0016J\u0012\u0010\u0006\u001a\u00020\u000f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u000fH\u0004R\u001a\u0010\u0018\u001a\u00020\u00148\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001d\u001a\u00020\u00198\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0003\u0010\u001fR\u001a\u0010$\u001a\u00020 8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\f\u0010!\u001a\u0004\b\"\u0010#R\"\u0010(\u001a\u0010\u0012\f\u0012\n &*\u0004\u0018\u00010%0%0\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\u001fR\u0018\u0010+\u001a\u0004\u0018\u00010)8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010*R\u0014\u0010.\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010-R\u0016\u00102\u001a\u0004\u0018\u00010/8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b0\u00101R\u0014\u00105\u001a\u00020\u000f8DX\u0084\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u0014\u00108\u001a\u0002068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u00107¨\u0006="}, m150671d2 = {"Lcom/ironsource/l1;", "", "com/ironsource/l1$b", "c", "()Lcom/ironsource/l1$b;", "Lcom/ironsource/a0;", "a", "Lcom/ironsource/f2;", "loadListener", "", "Lcom/ironsource/f0;", "adInstancePresenter", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "errorCode", "", "errorReason", "Lcom/ironsource/n1;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, PglCryptUtils.KEY_MESSAGE, "Lcom/ironsource/s1;", "Lcom/ironsource/s1;", "f", "()Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/p2;", "Lcom/ironsource/p2;", "g", "()Lcom/ironsource/p2;", "adUnitTools", "Ljava/lang/ref/WeakReference;", "Ljava/lang/ref/WeakReference;", "Lcom/ironsource/ku;", "Lcom/ironsource/ku;", "j", "()Lcom/ironsource/ku;", C13748d.f101434g, "Lcom/ironsource/d2;", "kotlin.jvm.PlatformType", "e", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/ta;", "Lcom/ironsource/ta;", "loadDuration", "Lcom/ironsource/lb;", "Lcom/ironsource/lb;", "eventsWrapper", "Lcom/ironsource/mediationsdk/model/Placement;", "h", "()Lcom/ironsource/mediationsdk/model/Placement;", "currentPlacement", "i", "()Ljava/lang/String;", "currentPlacementName", "Lcom/ironsource/f1;", "()Lcom/ironsource/f1;", "adReadyStatus", "Lcom/ironsource/k1;", "adTools", "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/s1;Lcom/ironsource/d2;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC13684l1 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adUnitTools;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private WeakReference<InterfaceC13464f2> loadListener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final C13676ku waterfall;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    @NotNull
    private final WeakReference<InterfaceC13383d2> listener;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    @Nullable
    private C14098ta loadDuration;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final C13694lb eventsWrapper;

    /* JADX INFO: renamed from: com.ironsource.l1$a */
    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0094\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0010\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\t"}, m150671d2 = {"Lcom/ironsource/l1$a;", "Lcom/ironsource/b0;", "Lcom/ironsource/x;", C13467f5.f100128o, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "a", "<init>", "(Lcom/ironsource/l1;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    protected class a implements InterfaceC13308b0 {
        public a() {
        }

        @Override // com.json.InterfaceC13308b0
        /* JADX INFO: renamed from: a */
        public void mo93607a(@NotNull AbstractC14235x instance) {
            Intrinsics.m151744j(instance, "instance");
            AbstractC13684l1.this.eventsWrapper.getAdInteraction().m95426a(AbstractC13684l1.this.m95803i());
            InterfaceC13383d2 interfaceC13383d2 = (InterfaceC13383d2) AbstractC13684l1.this.listener.get();
            if (interfaceC13383d2 != null) {
                interfaceC13383d2.mo94173j(new AdUnitCallback(AbstractC13684l1.this, instance.mo97586d()));
            }
        }

        @Override // com.json.InterfaceC13308b0
        /* JADX INFO: renamed from: b */
        public void mo93608b(@NotNull AbstractC14235x instance) {
            Intrinsics.m151744j(instance, "instance");
            IronLog.INTERNAL.verbose(AbstractC13684l1.this.m95794a(instance.getInstanceSignature()));
            AbstractC13684l1.this.getWaterfall().m95780b(instance);
            AbstractC13684l1.this.eventsWrapper.getAdInteraction().m95438g(AbstractC13684l1.this.m95803i());
            AbstractC13684l1.this.getAdUnitTools().m97365n().mo95406b(AbstractC13684l1.this.getAdUnitData().getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String());
            InterfaceC13383d2 interfaceC13383d2 = (InterfaceC13383d2) AbstractC13684l1.this.listener.get();
            if (interfaceC13383d2 != null) {
                interfaceC13383d2.mo94174m(new AdUnitCallback(AbstractC13684l1.this, instance.mo97586d()));
            }
        }
    }

    /* JADX INFO: renamed from: com.ironsource.l1$b */
    @Metadata(m150670d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¨\u0006\u000b"}, m150671d2 = {"com/ironsource/l1$b", "Lcom/ironsource/qu;", "Lcom/ironsource/x;", C13467f5.f100128o, "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "errorCode", "", "errorReason", "a", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class b implements InterfaceC13962qu {
        b() {
        }

        @Override // com.json.InterfaceC13962qu
        /* JADX INFO: renamed from: a */
        public void mo95805a(int errorCode, @NotNull String errorReason) {
            Intrinsics.m151744j(errorReason, "errorReason");
            AbstractC13684l1.this.m95795a(errorCode, errorReason);
        }

        @Override // com.json.InterfaceC13962qu
        /* JADX INFO: renamed from: a */
        public void mo95806a(@NotNull AbstractC14235x instance) {
            Intrinsics.m151744j(instance, "instance");
            AbstractC13684l1.this.getAdUnitTools().getEventSender().getAdInteraction().m95436e(AbstractC13684l1.this.m95803i());
            WeakReference weakReference = AbstractC13684l1.this.loadListener;
            if (weakReference == null) {
                Intrinsics.m151734B("loadListener");
                weakReference = null;
            }
            InterfaceC13464f2 interfaceC13464f2 = (InterfaceC13464f2) weakReference.get();
            if (interfaceC13464f2 != null) {
                interfaceC13464f2.mo94524i(new AdUnitCallback(AbstractC13684l1.this, instance.mo97586d()));
            }
        }

        @Override // com.json.InterfaceC13962qu
        /* JADX INFO: renamed from: b */
        public void mo95807b(@NotNull AbstractC14235x instance) {
            Intrinsics.m151744j(instance, "instance");
            AbstractC13684l1.this.eventsWrapper.getLoad().m98250a(C14098ta.m98377a(AbstractC13684l1.this.loadDuration), false);
            WeakReference weakReference = AbstractC13684l1.this.loadListener;
            if (weakReference == null) {
                Intrinsics.m151734B("loadListener");
                weakReference = null;
            }
            InterfaceC13464f2 interfaceC13464f2 = (InterfaceC13464f2) weakReference.get();
            if (interfaceC13464f2 != null) {
                interfaceC13464f2.mo94525l(new AdUnitCallback(AbstractC13684l1.this, instance.mo97586d()));
            }
        }
    }

    public AbstractC13684l1(@NotNull C13647k1 adTools, @NotNull AbstractC14007s1 adUnitData, @NotNull InterfaceC13383d2 listener) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(listener, "listener");
        this.adUnitData = adUnitData;
        C13897p2 c13897p2 = new C13897p2(adTools, adUnitData, C14237x1.b.MEDIATION);
        this.adUnitTools = c13897p2;
        this.waterfall = new C13676ku(c13897p2, adUnitData, m95791c());
        this.listener = new WeakReference<>(listener);
        this.eventsWrapper = c13897p2.getEventSender();
        IronLog.INTERNAL.verbose("adFormat = " + adUnitData.getAdProperties().getCom.ironsource.mediationsdk.impressionData.ImpressionData.IMPRESSION_DATA_KEY_AD_FORMAT java.lang.String() + ", adUnitId = " + adUnitData.getAdProperties().getAdUnitId());
    }

    /* JADX INFO: renamed from: c */
    private final b m95791c() {
        return new b();
    }

    @NotNull
    /* JADX INFO: renamed from: a */
    protected abstract InterfaceC12905a0 mo94373a();

    @NotNull
    /* JADX INFO: renamed from: a */
    protected final String m95794a(@Nullable String message) {
        return C13647k1.m95593a(this.adUnitTools, message, (String) null, 2, (Object) null);
    }

    /* JADX INFO: renamed from: a */
    protected final void m95795a(int errorCode, @NotNull String errorReason) {
        Intrinsics.m151744j(errorReason, "errorReason");
        IronLog.INTERNAL.verbose(m95794a("errorCode = " + errorCode + ", errorReason = " + errorReason));
        this.eventsWrapper.getLoad().m98249a(C14098ta.m98377a(this.loadDuration), errorCode, errorReason);
        WeakReference<InterfaceC13464f2> weakReference = this.loadListener;
        if (weakReference == null) {
            Intrinsics.m151734B("loadListener");
            weakReference = null;
        }
        InterfaceC13464f2 interfaceC13464f2 = weakReference.get();
        if (interfaceC13464f2 != null) {
            interfaceC13464f2.mo94523a(new AdUnitCallback(this, null, 2, null), new IronSourceError(errorCode, errorReason));
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m95796a(@NotNull InterfaceC13462f0 adInstancePresenter) {
        Intrinsics.m151744j(adInstancePresenter, "adInstancePresenter");
        this.waterfall.m95779a(adInstancePresenter);
    }

    /* JADX INFO: renamed from: a */
    public final void m95797a(@NotNull InterfaceC13464f2 loadListener) {
        Intrinsics.m151744j(loadListener, "loadListener");
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adUnitTools, (String) null, (String) null, 3, (Object) null));
        this.adUnitTools.m97357a(mo94375b());
        this.loadListener = new WeakReference<>(loadListener);
        this.eventsWrapper.m95861a(this.adUnitData.getIsPublisherLoad());
        this.loadDuration = new C14098ta();
        this.waterfall.m95778a(mo94373a());
    }

    @NotNull
    /* JADX INFO: renamed from: b */
    public C13822n1 mo94375b() {
        return new C13822n1(this.adUnitData.getAdProperties());
    }

    /* JADX INFO: renamed from: d */
    public final void m95798d() {
        IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adUnitTools, (String) null, (String) null, 3, (Object) null));
        this.waterfall.m95777a();
    }

    @NotNull
    /* JADX INFO: renamed from: e */
    public InterfaceC13463f1 m95799e() {
        return this.waterfall.m95781b() ? new InterfaceC13463f1.Ready(false, 1, null) : new InterfaceC13463f1.NotReady(false, null, 3, null);
    }

    @NotNull
    /* JADX INFO: renamed from: f, reason: from getter */
    protected final AbstractC14007s1 getAdUnitData() {
        return this.adUnitData;
    }

    @NotNull
    /* JADX INFO: renamed from: g, reason: from getter */
    protected final C13897p2 getAdUnitTools() {
        return this.adUnitTools;
    }

    @Nullable
    /* JADX INFO: renamed from: h */
    protected final Placement m95802h() {
        return this.adUnitData.getAdProperties().getPlacement();
    }

    @NotNull
    /* JADX INFO: renamed from: i */
    protected final String m95803i() {
        return this.adUnitData.m97803m();
    }

    @NotNull
    /* JADX INFO: renamed from: j, reason: from getter */
    protected final C13676ku getWaterfall() {
        return this.waterfall;
    }
}
