package androidx.compose.foundation.layout;

import androidx.compose.p005ui.Modifier;
import androidx.compose.p005ui.layout.AbstractC1627e;
import androidx.compose.p005ui.layout.AlignmentLine;
import androidx.compose.p005ui.layout.HorizontalAlignmentLine;
import androidx.compose.p005ui.layout.Measurable;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.layout.MeasureScope;
import androidx.compose.p005ui.layout.Placeable;
import androidx.compose.p005ui.platform.InspectableValueKt;
import androidx.compose.p005ui.platform.InspectorInfo;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.p005ui.unit.Constraints;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a2\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a>\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0017\u001a\u00020\u0014*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/AlignmentLine;", "alignmentLine", "Landroidx/compose/ui/unit/Dp;", "before", "after", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/AlignmentLine;FF)Landroidx/compose/ui/Modifier;", "top", "bottom", "g", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/MeasureScope;", "Landroidx/compose/ui/layout/Measurable;", "measurable", "Landroidx/compose/ui/unit/Constraints;", "constraints", "Landroidx/compose/ui/layout/MeasureResult;", "c", "(Landroidx/compose/ui/layout/MeasureScope;Landroidx/compose/ui/layout/AlignmentLine;FFLandroidx/compose/ui/layout/Measurable;J)Landroidx/compose/ui/layout/MeasureResult;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/layout/AlignmentLine;)Z", "horizontal", "foundation-layout_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AlignmentLineKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final MeasureResult m4985c(MeasureScope measureScope, final AlignmentLine alignmentLine, final float f3, float f4, Measurable measurable, long j3) {
        final Placeable placeableMo19637f0 = measurable.mo19637f0(m4986d(alignmentLine) ? Constraints.m23510d(j3, 0, 0, 0, 0, 11, null) : Constraints.m23510d(j3, 0, 0, 0, 0, 14, null));
        int iMo19640g0 = placeableMo19637f0.mo19640g0(alignmentLine);
        if (iMo19640g0 == Integer.MIN_VALUE) {
            iMo19640g0 = 0;
        }
        int height = m4986d(alignmentLine) ? placeableMo19637f0.getHeight() : placeableMo19637f0.getWidth();
        int iM23517k = m4986d(alignmentLine) ? Constraints.m23517k(j3) : Constraints.m23518l(j3);
        C1840Dp.Companion companion = C1840Dp.INSTANCE;
        int i3 = iM23517k - height;
        final int iM = RangesKt.m151912m((!C1840Dp.m23555j(f3, companion.m23562c()) ? measureScope.mo4391b1(f3) : 0) - iMo19640g0, 0, i3);
        final int iM2 = RangesKt.m151912m(((!C1840Dp.m23555j(f4, companion.m23562c()) ? measureScope.mo4391b1(f4) : 0) - height) + iMo19640g0, 0, i3 - iM);
        final int width = m4986d(alignmentLine) ? placeableMo19637f0.getWidth() : Math.max(placeableMo19637f0.getWidth() + iM + iM2, Constraints.m23520n(j3));
        final int iMax = m4986d(alignmentLine) ? Math.max(placeableMo19637f0.getHeight() + iM + iM2, Constraints.m23519m(j3)) : placeableMo19637f0.getHeight();
        return AbstractC1627e.m19872b(measureScope, width, iMax, null, new Function1<Placeable.PlacementScope, Unit>() { // from class: androidx.compose.foundation.layout.AlignmentLineKt$alignmentLineOffsetMeasure$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4991b(Placeable.PlacementScope placementScope) {
                int width2;
                int height2;
                if (AlignmentLineKt.m4986d(alignmentLine)) {
                    width2 = 0;
                } else {
                    width2 = !C1840Dp.m23555j(f3, C1840Dp.INSTANCE.m23562c()) ? iM : (width - iM2) - placeableMo19637f0.getWidth();
                }
                if (AlignmentLineKt.m4986d(alignmentLine)) {
                    height2 = !C1840Dp.m23555j(f3, C1840Dp.INSTANCE.m23562c()) ? iM : (iMax - iM2) - placeableMo19637f0.getHeight();
                } else {
                    height2 = 0;
                }
                Placeable.PlacementScope.m19800m(placementScope, placeableMo19637f0, width2, height2, 0.0f, 4, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4991b((Placeable.PlacementScope) obj);
                return Unit.f175455a;
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final boolean m4986d(AlignmentLine alignmentLine) {
        return alignmentLine instanceof HorizontalAlignmentLine;
    }

    /* JADX INFO: renamed from: e */
    public static final Modifier m4987e(Modifier modifier, final AlignmentLine alignmentLine, final float f3, final float f4) {
        return modifier.mo2732j0(new AlignmentLineOffsetDpElement(alignmentLine, f3, f4, InspectableValueKt.m21300b() ? new Function1<InspectorInfo, Unit>() { // from class: androidx.compose.foundation.layout.AlignmentLineKt$paddingFrom-4j6BHR0$$inlined$debugInspectorInfo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4992b(InspectorInfo inspectorInfo) {
                inspectorInfo.m21305b("paddingFrom");
                inspectorInfo.getProperties().m21411c("alignmentLine", alignmentLine);
                inspectorInfo.getProperties().m21411c("before", C1840Dp.m23551d(f3));
                inspectorInfo.getProperties().m21411c("after", C1840Dp.m23551d(f4));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4992b((InspectorInfo) obj);
                return Unit.f175455a;
            }
        } : InspectableValueKt.m21299a(), null));
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Modifier m4988f(Modifier modifier, AlignmentLine alignmentLine, float f3, float f4, int i3, Object obj) {
        if ((i3 & 2) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 4) != 0) {
            f4 = C1840Dp.INSTANCE.m23562c();
        }
        return m4987e(modifier, alignmentLine, f3, f4);
    }

    /* JADX INFO: renamed from: g */
    public static final Modifier m4989g(Modifier modifier, float f3, float f4) {
        C1840Dp.Companion companion = C1840Dp.INSTANCE;
        return modifier.mo2732j0(!C1840Dp.m23555j(f3, companion.m23562c()) ? m4988f(Modifier.INSTANCE, androidx.compose.p005ui.layout.AlignmentLineKt.m19572a(), f3, 0.0f, 4, null) : Modifier.INSTANCE).mo2732j0(!C1840Dp.m23555j(f4, companion.m23562c()) ? m4988f(Modifier.INSTANCE, androidx.compose.p005ui.layout.AlignmentLineKt.m19573b(), 0.0f, f4, 2, null) : Modifier.INSTANCE);
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Modifier m4990h(Modifier modifier, float f3, float f4, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            f3 = C1840Dp.INSTANCE.m23562c();
        }
        if ((i3 & 2) != 0) {
            f4 = C1840Dp.INSTANCE.m23562c();
        }
        return m4989g(modifier, f3, f4);
    }
}
