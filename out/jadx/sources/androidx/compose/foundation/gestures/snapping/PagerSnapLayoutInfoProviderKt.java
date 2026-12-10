package androidx.compose.foundation.gestures.snapping;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.pager.PageInfo;
import androidx.compose.foundation.pager.PagerLayoutInfo;
import androidx.compose.foundation.pager.PagerLayoutInfoKt;
import androidx.compose.foundation.pager.PagerSnapDistance;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\u001a?\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u001e\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\f\u001a\u0013\u0010\u000e\u001a\u00020\u0005*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a?\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m150671d2 = {"Landroidx/compose/foundation/pager/PagerState;", "pagerState", "Landroidx/compose/foundation/pager/PagerSnapDistance;", "pagerSnapDistance", "Lkotlin/Function3;", "", "calculateFinalSnappingBound", "Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "a", "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/foundation/pager/PagerSnapDistance;Lkotlin/jvm/functions/Function3;)Landroidx/compose/foundation/gestures/snapping/SnapLayoutInfoProvider;", "", "f", "(Landroidx/compose/foundation/pager/PagerState;)Z", "g", "e", "(Landroidx/compose/foundation/pager/PagerState;)F", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "snapPositionalThreshold", "flingVelocity", "lowerBoundOffset", "upperBoundOffset", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/foundation/pager/PagerState;Landroidx/compose/ui/unit/LayoutDirection;FFFF)F", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PagerSnapLayoutInfoProviderKt {
    /* JADX INFO: renamed from: a */
    public static final SnapLayoutInfoProvider m4914a(final PagerState pagerState, final PagerSnapDistance pagerSnapDistance, final Function3 function3) {
        return new SnapLayoutInfoProvider() { // from class: androidx.compose.foundation.gestures.snapping.PagerSnapLayoutInfoProviderKt$SnapLayoutInfoProvider$1
            /* JADX INFO: renamed from: e */
            private final Pair m4921e(SnapPosition snapPosition) {
                float f3;
                List visiblePagesInfo = m4922c().getVisiblePagesInfo();
                PagerState pagerState2 = pagerState;
                int size = visiblePagesInfo.size();
                int i3 = 0;
                float f4 = Float.NEGATIVE_INFINITY;
                float f5 = Float.POSITIVE_INFINITY;
                while (true) {
                    f3 = 0.0f;
                    if (i3 >= size) {
                        break;
                    }
                    PageInfo pageInfo = (PageInfo) visiblePagesInfo.get(i3);
                    float fM4953a = SnapPositionKt.m4953a(PagerLayoutInfoKt.m6677a(m4922c()), m4922c().mo6674c(), m4922c().getAfterContentPadding(), m4922c().getPageSize(), pageInfo.getOffset(), pageInfo.getIndex(), snapPosition, pagerState2.mo6622E());
                    if (fM4953a <= 0.0f && fM4953a > f4) {
                        f4 = fM4953a;
                    }
                    if (fM4953a >= 0.0f && fM4953a < f5) {
                        f5 = fM4953a;
                    }
                    i3++;
                }
                if (f4 == Float.NEGATIVE_INFINITY) {
                    f4 = f5;
                }
                if (f5 == Float.POSITIVE_INFINITY) {
                    f5 = f4;
                }
                boolean z2 = PagerSnapLayoutInfoProviderKt.m4918e(pagerState) == 0.0f;
                if (!pagerState.mo4233c()) {
                    if (!z2 && PagerSnapLayoutInfoProviderKt.m4920g(pagerState)) {
                        f4 = 0.0f;
                    }
                    f5 = 0.0f;
                }
                if (pagerState.mo4234d()) {
                    f3 = f4;
                } else if (!z2 && !PagerSnapLayoutInfoProviderKt.m4920g(pagerState)) {
                    f5 = 0.0f;
                }
                return TuplesKt.m150704a(Float.valueOf(f3), Float.valueOf(f5));
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            /* JADX INFO: renamed from: a */
            public float mo4906a(float velocity) {
                Pair pairM4921e = m4921e(pagerState.m6747B().getSnapPosition());
                float fFloatValue = ((Number) pairM4921e.getFirst()).floatValue();
                float fFloatValue2 = ((Number) pairM4921e.getSecond()).floatValue();
                float fFloatValue3 = ((Number) function3.invoke(Float.valueOf(velocity), Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2))).floatValue();
                if (fFloatValue3 == fFloatValue || fFloatValue3 == fFloatValue2 || fFloatValue3 == 0.0f) {
                    if (m4923d(fFloatValue3)) {
                        return fFloatValue3;
                    }
                    return 0.0f;
                }
                throw new IllegalStateException(("Final Snapping Offset Should Be one of " + fFloatValue + ", " + fFloatValue2 + " or 0.0").toString());
            }

            @Override // androidx.compose.foundation.gestures.snapping.SnapLayoutInfoProvider
            /* JADX INFO: renamed from: b */
            public float mo4907b(float velocity, float decayOffset) {
                int iM6750F = pagerState.m6750F() + pagerState.m6752H();
                if (iM6750F == 0) {
                    return 0.0f;
                }
                int firstVisiblePage = velocity < 0.0f ? pagerState.getFirstVisiblePage() + 1 : pagerState.getFirstVisiblePage();
                int iD = RangesKt.m151903d(Math.abs((RangesKt.m151912m(pagerSnapDistance.mo6719a(firstVisiblePage, RangesKt.m151912m(((int) (decayOffset / iM6750F)) + firstVisiblePage, 0, pagerState.mo6622E()), velocity, pagerState.m6750F(), pagerState.m6752H()), 0, pagerState.mo6622E()) - firstVisiblePage) * iM6750F) - iM6750F, 0);
                if (iD == 0) {
                    return iD;
                }
                return Math.signum(velocity) * iD;
            }

            /* JADX INFO: renamed from: c */
            public final PagerLayoutInfo m4922c() {
                return pagerState.m6747B();
            }

            /* JADX INFO: renamed from: d */
            public final boolean m4923d(float f3) {
                return (f3 == Float.POSITIVE_INFINITY || f3 == Float.NEGATIVE_INFINITY) ? false : true;
            }
        };
    }

    /* JADX INFO: renamed from: d */
    public static final float m4917d(PagerState pagerState, LayoutDirection layoutDirection, float f3, float f4, float f5, float f6) {
        boolean zM4920g;
        if (pagerState.m6747B().getOrientation() == Orientation.Vertical || layoutDirection == LayoutDirection.Ltr) {
            zM4920g = m4920g(pagerState);
        } else {
            zM4920g = !m4920g(pagerState);
        }
        int pageSize = pagerState.m6747B().getPageSize();
        float fM4918e = pageSize == 0 ? 0.0f : m4918e(pagerState) / pageSize;
        float f7 = fM4918e - ((int) fM4918e);
        int iM4910c = LazyListSnapLayoutInfoProviderKt.m4910c(pagerState.getDensity(), f4);
        FinalSnappingItem.Companion companion = FinalSnappingItem.INSTANCE;
        if (FinalSnappingItem.m4894f(iM4910c, companion.m4898a())) {
            if (Math.abs(f7) > f3) {
                if (!zM4920g) {
                    return f5;
                }
            } else if (Math.abs(fM4918e) >= Math.abs(pagerState.m6755K())) {
                if (zM4920g) {
                    return f5;
                }
            } else if (Math.abs(f5) < Math.abs(f6)) {
                return f5;
            }
        } else if (!FinalSnappingItem.m4894f(iM4910c, companion.m4899b())) {
            if (FinalSnappingItem.m4894f(iM4910c, companion.m4900c())) {
                return f5;
            }
            return 0.0f;
        }
        return f6;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final float m4918e(PagerState pagerState) {
        return pagerState.m6747B().getOrientation() == Orientation.Horizontal ? Offset.m17462m(pagerState.m6760R()) : Offset.m17463n(pagerState.m6760R());
    }

    /* JADX INFO: renamed from: f */
    private static final boolean m4919f(PagerState pagerState) {
        return m4918e(pagerState) > 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m4920g(PagerState pagerState) {
        boolean reverseLayout = pagerState.m6747B().getReverseLayout();
        return (m4919f(pagerState) && reverseLayout) || !(m4919f(pagerState) || reverseLayout);
    }
}
