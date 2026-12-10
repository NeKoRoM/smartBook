package com.json;

import com.json.mediationsdk.logger.IronLog;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: renamed from: com.ironsource.su */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u0000 \u000f2\u00020\u0001:\u0001\tB\u0017\u0012\u0006\u0010\u0012\u001a\u00020\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0013¢\u0006\u0004\b\u0016\u0010\u0017J\u001e\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004H\u0002J\u001c\u0010\t\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004J \u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rJ\u0010\u0010\u000f\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0002H&J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002H&J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u0002H&J\b\u0010\t\u001a\u00020\u0006H&R\u0014\u0010\u0012\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0011R\u0014\u0010\u0015\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0014¨\u0006\u0018"}, m150671d2 = {"Lcom/ironsource/su;", "", "Lcom/ironsource/x;", "winnerInstance", "", "orderedInstances", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "instanceToShow", "a", C13467f5.f100128o, "", C13633jo.f100855d, "Lcom/ironsource/lj;", "publisherDataHolder", "c", "Lcom/ironsource/k1;", "Lcom/ironsource/k1;", "adTools", "Lcom/ironsource/on;", "Lcom/ironsource/on;", "outcomeReporter", "<init>", "(Lcom/ironsource/k1;Lcom/ironsource/on;)V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
public abstract class AbstractC14081su {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    @NotNull
    private final C13647k1 adTools;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    @NotNull
    private final InterfaceC13881on outcomeReporter;

    /* JADX INFO: renamed from: com.ironsource.su$a, reason: from kotlin metadata */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ.\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¨\u0006\u0010"}, m150671d2 = {"Lcom/ironsource/su$a;", "", "Lcom/ironsource/p2;", "adTools", "Lcom/ironsource/s1;", "adUnitData", "Lcom/ironsource/on;", "outcomeReporter", "Lcom/ironsource/nu;", "waterfallInstances", "Lcom/ironsource/d0;", "adInstanceLoadStrategy", "Lcom/ironsource/su;", "a", "<init>", "()V", "mediationsdk_release"}, m150672k = 1, m150673mv = {1, 8, 0})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* JADX INFO: renamed from: a */
        public final AbstractC14081su m98307a(@NotNull C13897p2 adTools, @NotNull AbstractC14007s1 adUnitData, @NotNull InterfaceC13881on outcomeReporter, @NotNull WaterfallInstances waterfallInstances, @NotNull AbstractC13381d0 adInstanceLoadStrategy) {
            Intrinsics.m151744j(adTools, "adTools");
            Intrinsics.m151744j(adUnitData, "adUnitData");
            Intrinsics.m151744j(outcomeReporter, "outcomeReporter");
            Intrinsics.m151744j(waterfallInstances, "waterfallInstances");
            Intrinsics.m151744j(adInstanceLoadStrategy, "adInstanceLoadStrategy");
            return adUnitData.getCom.ironsource.mediationsdk.d.y java.lang.String() ? new C13453es(adTools, outcomeReporter, waterfallInstances, adInstanceLoadStrategy) : new C14245x9(adTools, outcomeReporter, waterfallInstances);
        }
    }

    public AbstractC14081su(@NotNull C13647k1 adTools, @NotNull InterfaceC13881on outcomeReporter) {
        Intrinsics.m151744j(adTools, "adTools");
        Intrinsics.m151744j(outcomeReporter, "outcomeReporter");
        this.adTools = adTools;
        this.outcomeReporter = outcomeReporter;
    }

    /* JADX INFO: renamed from: b */
    private final void m98304b(AbstractC14235x winnerInstance, List<? extends AbstractC14235x> orderedInstances) {
        for (AbstractC14235x abstractC14235x : orderedInstances) {
            if (abstractC14235x == winnerInstance) {
                winnerInstance.m98854a(true);
                return;
            }
            abstractC14235x.m98854a(false);
            IronLog.INTERNAL.verbose(C13647k1.m95593a(this.adTools, abstractC14235x.getInstanceSignature() + " - not ready to show", (String) null, 2, (Object) null));
        }
    }

    /* JADX INFO: renamed from: a */
    public abstract void mo94489a();

    /* JADX INFO: renamed from: a */
    public abstract void mo94490a(@NotNull AbstractC14235x instance);

    /* JADX INFO: renamed from: a */
    public final void m98305a(@NotNull AbstractC14235x instance, @Nullable String placementName, @NotNull C13709lj publisherDataHolder) {
        Intrinsics.m151744j(instance, "instance");
        Intrinsics.m151744j(publisherDataHolder, "publisherDataHolder");
        this.outcomeReporter.mo95997a(instance, placementName, publisherDataHolder);
    }

    /* JADX INFO: renamed from: a */
    public final void m98306a(@NotNull AbstractC14235x instanceToShow, @NotNull List<? extends AbstractC14235x> orderedInstances) {
        Intrinsics.m151744j(instanceToShow, "instanceToShow");
        Intrinsics.m151744j(orderedInstances, "orderedInstances");
        m98304b(instanceToShow, orderedInstances);
        mo94492c(instanceToShow);
    }

    /* JADX INFO: renamed from: b */
    public abstract void mo94491b(@NotNull AbstractC14235x instance);

    /* JADX INFO: renamed from: c */
    public abstract void mo94492c(@NotNull AbstractC14235x instanceToShow);
}
