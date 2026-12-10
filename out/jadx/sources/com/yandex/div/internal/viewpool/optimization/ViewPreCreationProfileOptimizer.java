package com.yandex.div.internal.viewpool.optimization;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.yandex.div.internal.KLog;
import com.yandex.div.internal.viewpool.PreCreationModel;
import com.yandex.div.internal.viewpool.ViewPreCreationProfile;
import com.yandex.div.logging.Severity;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\u000b\u001a\u00020\u0004*\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00052\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u000f\u001a\u00020\r*\u00020\r2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u000e\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0013\u001a\u00020\u0011*\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0019\u001a\u00020\u0018*\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m150671d2 = {"Lcom/yandex/div/internal/viewpool/optimization/ViewPreCreationProfileOptimizer;", "", "<init>", "()V", "Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "", "", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$ViewObtainmentStatistics;", "statistics", "", "rate", "e", "(Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;Ljava/util/Map;D)Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;", "Lcom/yandex/div/internal/viewpool/PreCreationModel;", "convergenceRate", "f", "(Lcom/yandex/div/internal/viewpool/PreCreationModel;Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$ViewObtainmentStatistics;D)Lcom/yandex/div/internal/viewpool/PreCreationModel;", "", "capacity", "c", "(Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession$ViewObtainmentStatistics;I)I", "Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession;", "oldProfile", "newProfile", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lcom/yandex/div/internal/viewpool/optimization/PerformanceDependentSession;Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;Lcom/yandex/div/internal/viewpool/ViewPreCreationProfile;)V", "div_release"}, m150672k = 1, m150673mv = {1, 5, 1}, m150675xi = 48)
@SourceDebugExtension
public final class ViewPreCreationProfileOptimizer {

    /* JADX INFO: renamed from: a */
    public static final ViewPreCreationProfileOptimizer f135813a = new ViewPreCreationProfileOptimizer();

    private ViewPreCreationProfileOptimizer() {
    }

    /* JADX INFO: renamed from: c */
    private final int m123663c(PerformanceDependentSession.ViewObtainmentStatistics viewObtainmentStatistics, int i3) {
        Integer numValueOf = Integer.valueOf(viewObtainmentStatistics.getMaxSuccessiveBlocked());
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        Integer minUnused = viewObtainmentStatistics.getMinUnused();
        Integer numValueOf2 = minUnused != null ? Integer.valueOf(-minUnused.intValue()) : null;
        return numValueOf2 != null ? numValueOf2.intValue() : -i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public final void m123664d(PerformanceDependentSession performanceDependentSession, ViewPreCreationProfile viewPreCreationProfile, ViewPreCreationProfile viewPreCreationProfile2) {
        if (performanceDependentSession instanceof PerformanceDependentSession.Lightweight) {
            for (Map.Entry entry : performanceDependentSession.mo123652a().entrySet()) {
                String str = (String) entry.getKey();
                PerformanceDependentSession.ViewObtainmentStatistics viewObtainmentStatistics = (PerformanceDependentSession.ViewObtainmentStatistics) entry.getValue();
                KLog kLog = KLog.f135483a;
                if (kLog.m123249a(Severity.DEBUG)) {
                    kLog.m123250b(3, "ViewPreCreationProfileOptimizer", str + ": " + viewObtainmentStatistics);
                }
            }
        } else if (performanceDependentSession instanceof PerformanceDependentSession.Detailed) {
            for (Map.Entry entry2 : ((PerformanceDependentSession.Detailed) performanceDependentSession).m123654c().entrySet()) {
                String str2 = (String) entry2.getKey();
                List list = (List) entry2.getValue();
                KLog kLog2 = KLog.f135483a;
                Severity severity = Severity.DEBUG;
                if (kLog2.m123249a(severity)) {
                    kLog2.m123250b(3, "ViewPreCreationProfileOptimizer", str2);
                }
                if (kLog2.m123249a(severity)) {
                    kLog2.m123250b(3, "ViewPreCreationProfileOptimizer", CollectionsKt.m151091E0(list, " ", "Obtained with block: ", null, 0, null, new Function1<PerformanceDependentSession.Detailed.ViewObtainment, CharSequence>() { // from class: com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileOptimizer$log$2$2$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final CharSequence invoke(PerformanceDependentSession.Detailed.ViewObtainment it) {
                            Intrinsics.m151744j(it, "it");
                            return it.getIsObtainedWithBlock() ? "1" : "0";
                        }
                    }, 28, null));
                }
                if (kLog2.m123249a(severity)) {
                    kLog2.m123250b(3, "ViewPreCreationProfileOptimizer", CollectionsKt.m151091E0(list, " ", "Available views left: ", null, 0, null, new Function1<PerformanceDependentSession.Detailed.ViewObtainment, CharSequence>() { // from class: com.yandex.div.internal.viewpool.optimization.ViewPreCreationProfileOptimizer$log$2$3$1
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final CharSequence invoke(PerformanceDependentSession.Detailed.ViewObtainment it) {
                            Intrinsics.m151744j(it, "it");
                            return String.valueOf(it.getAvailableViews());
                        }
                    }, 28, null));
                }
            }
        }
        KLog kLog3 = KLog.f135483a;
        Severity severity2 = Severity.DEBUG;
        if (kLog3.m123249a(severity2)) {
            kLog3.m123250b(3, "ViewPreCreationProfileOptimizer", viewPreCreationProfile.toString());
        }
        if (kLog3.m123249a(severity2)) {
            kLog3.m123250b(3, "ViewPreCreationProfileOptimizer", viewPreCreationProfile2.toString());
        }
        if (kLog3.m123249a(severity2)) {
            StringBuilder sb = new StringBuilder();
            sb.append("Is profile changed: ");
            sb.append(!Intrinsics.m151739e(viewPreCreationProfile, viewPreCreationProfile2));
            kLog3.m123250b(3, "ViewPreCreationProfileOptimizer", sb.toString());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public final ViewPreCreationProfile m123665e(ViewPreCreationProfile viewPreCreationProfile, Map map, double d3) {
        String id = viewPreCreationProfile.getId();
        ViewPreCreationProfileOptimizer viewPreCreationProfileOptimizer = f135813a;
        return new ViewPreCreationProfile(id, viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getText(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.TEXT_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getImage(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.IMAGE_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getGifImage(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.IMAGE_GIF_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getOverlapContainer(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.OVERLAP_CONTAINER_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getLinearContainer(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.LINEAR_CONTAINER_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getWrapContainer(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.WRAP_CONTAINER_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getGrid(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.GRID_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getGallery(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.GALLERY_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getPager(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.PAGER_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getTab(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.TAB_VIEW"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getState(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.STATE"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getCustom(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.CUSTOM"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getIndicator(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.INDICATOR"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getSlider(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.SLIDER"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getInput(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.INPUT"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getSelect(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.SELECT"), d3), viewPreCreationProfileOptimizer.m123666f(viewPreCreationProfile.getVideo(), (PerformanceDependentSession.ViewObtainmentStatistics) map.get("DIV2.VIDEO"), d3));
    }

    /* JADX INFO: renamed from: f */
    private final PreCreationModel m123666f(PreCreationModel preCreationModel, PerformanceDependentSession.ViewObtainmentStatistics viewObtainmentStatistics, double d3) {
        if (viewObtainmentStatistics == null) {
            return preCreationModel;
        }
        int iM123663c = m123663c(viewObtainmentStatistics, preCreationModel.getCapacity());
        return PreCreationModel.m123587b(preCreationModel, RangesKt.m151912m(MathKt.m151830c(((double) preCreationModel.getCapacity()) + (((double) MathKt.m151828a(iM123663c)) * Math.pow(Math.abs(iM123663c), d3))), preCreationModel.getMin(), preCreationModel.getMax()), 0, 0, 6, null);
    }
}
