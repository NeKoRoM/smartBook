package com.json;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.json.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.ku */
/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\f\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0014\u001a\u00020\u0012\u0012\u0006\u0010\u0017\u001a\u00020\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0018¢\u0006\u0004\b0\u00101J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0006\u001a\u00020\u0004H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tJ\u0006\u0010\u000b\u001a\u00020\u0007J\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fJ\u0006\u0010\u0005\u001a\u00020\u0004J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016J\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eR\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013R\u0014\u0010\u0017\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0016R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0016\u0010%\u001a\u00020\"8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b#\u0010$R\u001a\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0018\u0010,\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b*\u0010+R\u0016\u0010/\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00062"}, m150671d2 = {"Lcom/ironsource/ku;", "Lcom/ironsource/c0;", "Lcom/ironsource/nu;", "waterfallInstances", "", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "", "c", "Lcom/ironsource/a0;", "adInstanceFactory", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/ironsource/f0;", "adInstancePresenter", "Lcom/ironsource/x;", C13467f5.f100128o, "Lcom/ironsource/mediationsdk/logger/IronSourceError;", "error", "Lcom/ironsource/p2;", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/s1;", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/qu;", "Lcom/ironsource/qu;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/ironsource/lu;", "Lcom/ironsource/lu;", "waterfallFetcher", "Lcom/ironsource/d0;", "e", "Lcom/ironsource/d0;", "adInstanceLoadStrategy", "Lcom/ironsource/su;", "f", "Lcom/ironsource/su;", "waterfallReporter", "", "g", "Ljava/util/List;", "instancesReadyToShow", "h", "Lcom/ironsource/x;", "showingAdInstance", "i", "Z", "isDestroyed", "<init>", "(Lcom/ironsource/p2;Lcom/ironsource/s1;Lcom/ironsource/qu;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public final class C13676ku implements InterfaceC13344c0 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13897p2 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final AbstractC14007s1 adUnitData;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13962qu listener;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    @NotNull
    private final AbstractC13720lu waterfallFetcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private AbstractC13381d0 adInstanceLoadStrategy;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private AbstractC14081su waterfallReporter;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    @NotNull
    private final List<AbstractC14235x> instancesReadyToShow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    @Nullable
    private AbstractC14235x showingAdInstance;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isDestroyed;

    /* JADX INFO: renamed from: com.ironsource.ku$a */
    /* JADX INFO: loaded from: classes5.dex */
    @Metadata(m150670d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0010\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016J\u0018\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0016¨\u0006\n"}, m150671d2 = {"com/ironsource/ku$a", "Lcom/ironsource/mu;", "Lcom/ironsource/nu;", "waterfallInstances", "", "a", "", "errorCode", "", "errorReason", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class a implements InterfaceC13814mu {
        a() {
        }

        @Override // com.json.InterfaceC13814mu
        /* JADX INFO: renamed from: a */
        public void mo95782a(int errorCode, @NotNull String errorReason) {
            Intrinsics.m151744j(errorReason, "errorReason");
            if (C13676ku.this.isDestroyed) {
                return;
            }
            C13676ku.this.listener.mo95805a(errorCode, errorReason);
        }

        @Override // com.json.InterfaceC13814mu
        /* JADX INFO: renamed from: a */
        public void mo95783a(@NotNull WaterfallInstances waterfallInstances) {
            Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
            if (C13676ku.this.isDestroyed) {
                return;
            }
            C13676ku.this.m95773a(waterfallInstances);
        }
    }

    public C13676ku(@NotNull C13897p2 adTools, @NotNull AbstractC14007s1 adUnitData, @NotNull InterfaceC13962qu listener) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(adUnitData, "adUnitData");
        Intrinsics.m151744j(listener, "listener");
        this.adTools = adTools;
        this.adUnitData = adUnitData;
        this.listener = listener;
        this.waterfallFetcher = AbstractC13720lu.INSTANCE.m95996a(adTools, adUnitData);
        this.instancesReadyToShow = new ArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public final void m95773a(WaterfallInstances waterfallInstances) {
        this.adInstanceLoadStrategy = AbstractC13381d0.INSTANCE.m94157a(this.adUnitData, waterfallInstances);
        AbstractC14081su.Companion companion = AbstractC14081su.INSTANCE;
        C13897p2 c13897p2 = this.adTools;
        AbstractC14007s1 abstractC14007s1 = this.adUnitData;
        InterfaceC13881on outcomeReporter = this.waterfallFetcher.getOutcomeReporter();
        AbstractC13381d0 abstractC13381d0 = this.adInstanceLoadStrategy;
        if (abstractC13381d0 == null) {
            Intrinsics.m151734B("adInstanceLoadStrategy");
            abstractC13381d0 = null;
        }
        this.waterfallReporter = companion.m98307a(c13897p2, abstractC14007s1, outcomeReporter, waterfallInstances, abstractC13381d0);
        m95776d();
    }

    /* JADX INFO: renamed from: c */
    private final boolean m95775c() {
        return this.showingAdInstance != null;
    }

    /* JADX INFO: renamed from: d */
    private final void m95776d() {
        AbstractC13381d0 abstractC13381d0 = this.adInstanceLoadStrategy;
        AbstractC14081su abstractC14081su = null;
        if (abstractC13381d0 == null) {
            Intrinsics.m151734B("adInstanceLoadStrategy");
            abstractC13381d0 = null;
        }
        AbstractC13381d0.b bVarM94156d = abstractC13381d0.m94156d();
        if (bVarM94156d.m94163e()) {
            this.listener.mo95805a(IronSourceError.ERROR_CODE_NO_ADS_TO_SHOW, "Mediation No fill");
            return;
        }
        if (!bVarM94156d.m94164f()) {
            Iterator<AbstractC14235x> it = bVarM94156d.m94158a().iterator();
            while (it.hasNext()) {
                it.next().m98851a(this);
            }
        } else {
            AbstractC14081su abstractC14081su2 = this.waterfallReporter;
            if (abstractC14081su2 == null) {
                Intrinsics.m151734B("waterfallReporter");
            } else {
                abstractC14081su = abstractC14081su2;
            }
            abstractC14081su.mo94489a();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m95777a() {
        this.isDestroyed = true;
        AbstractC14235x abstractC14235x = this.showingAdInstance;
        if (abstractC14235x != null) {
            abstractC14235x.mo97483b();
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m95778a(@NotNull InterfaceC12905a0 adInstanceFactory) {
        Intrinsics.m151744j(adInstanceFactory, "adInstanceFactory");
        this.waterfallFetcher.mo95312a(adInstanceFactory, new a());
    }

    /* JADX INFO: renamed from: a */
    public final void m95779a(@NotNull InterfaceC13462f0 adInstancePresenter) {
        Intrinsics.m151744j(adInstancePresenter, "adInstancePresenter");
        AbstractC13381d0 abstractC13381d0 = this.adInstanceLoadStrategy;
        AbstractC14081su abstractC14081su = null;
        if (abstractC13381d0 == null) {
            Intrinsics.m151734B("adInstanceLoadStrategy");
            abstractC13381d0 = null;
        }
        AbstractC13381d0.ShowSelection showSelectionM94155c = abstractC13381d0.m94155c();
        AbstractC14235x abstractC14235xM94170c = showSelectionM94155c.m94170c();
        if (abstractC14235xM94170c != null) {
            this.showingAdInstance = abstractC14235xM94170c;
            AbstractC14081su abstractC14081su2 = this.waterfallReporter;
            if (abstractC14081su2 == null) {
                Intrinsics.m151734B("waterfallReporter");
            } else {
                abstractC14081su = abstractC14081su2;
            }
            abstractC14081su.m98306a(showSelectionM94155c.m94170c(), showSelectionM94155c.m94171d());
            this.instancesReadyToShow.clear();
            showSelectionM94155c.m94170c().mo97240a(adInstancePresenter);
        }
    }

    @Override // com.json.InterfaceC13344c0
    /* JADX INFO: renamed from: a */
    public void mo93785a(@NotNull IronSourceError error, @NotNull AbstractC14235x instance) {
        Intrinsics.m151744j(error, "error");
        Intrinsics.m151744j(instance, "instance");
        if (this.isDestroyed) {
            return;
        }
        m95776d();
    }

    @Override // com.json.InterfaceC13344c0
    /* JADX INFO: renamed from: a */
    public void mo93786a(@NotNull AbstractC14235x instance) {
        Intrinsics.m151744j(instance, "instance");
        if (this.isDestroyed || m95775c()) {
            return;
        }
        AbstractC14081su abstractC14081su = this.waterfallReporter;
        AbstractC13381d0 abstractC13381d0 = null;
        AbstractC14081su abstractC14081su2 = null;
        if (abstractC14081su == null) {
            Intrinsics.m151734B("waterfallReporter");
            abstractC14081su = null;
        }
        abstractC14081su.mo94490a(instance);
        this.instancesReadyToShow.add(instance);
        if (this.instancesReadyToShow.size() == 1) {
            AbstractC14081su abstractC14081su3 = this.waterfallReporter;
            if (abstractC14081su3 == null) {
                Intrinsics.m151734B("waterfallReporter");
            } else {
                abstractC14081su2 = abstractC14081su3;
            }
            abstractC14081su2.mo94491b(instance);
            this.listener.mo95807b(instance);
            return;
        }
        AbstractC13381d0 abstractC13381d1 = this.adInstanceLoadStrategy;
        if (abstractC13381d1 == null) {
            Intrinsics.m151734B("adInstanceLoadStrategy");
        } else {
            abstractC13381d0 = abstractC13381d1;
        }
        if (abstractC13381d0.m94153a(instance)) {
            this.listener.mo95806a(instance);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m95780b(@NotNull AbstractC14235x instance) {
        Intrinsics.m151744j(instance, "instance");
        AbstractC14081su abstractC14081su = this.waterfallReporter;
        if (abstractC14081su == null) {
            Intrinsics.m151734B("waterfallReporter");
            abstractC14081su = null;
        }
        abstractC14081su.m98305a(instance, this.adUnitData.m97803m(), this.adUnitData.getPublisherDataHolder());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m95781b() {
        Iterator<AbstractC14235x> it = this.instancesReadyToShow.iterator();
        while (it.hasNext()) {
            if (it.next().m98874x()) {
                return true;
            }
        }
        return false;
    }
}
