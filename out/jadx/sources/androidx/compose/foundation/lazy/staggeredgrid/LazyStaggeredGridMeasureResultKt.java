package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.lazy.layout.MutableIntervalList;
import androidx.compose.p005ui.layout.AbstractC1626d;
import androidx.compose.p005ui.layout.MeasureResult;
import androidx.compose.p005ui.unit.DensityKt;
import androidx.compose.p005ui.unit.IntSize;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001d\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u0014\u0010\b\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0007\" \u0010\u000f\u001a\u00020\t8\u0000X\u0080\u0004¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u0012\u0004\b\r\u0010\u000e\u001a\u0004\b\n\u0010\f¨\u0006\u0010"}, m150671d2 = {"Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;", "", "itemIndex", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemInfo;", "a", "(Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridLayoutInfo;I)Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridItemInfo;", "", "[I", "EmptyArray", "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "()Landroidx/compose/foundation/lazy/staggeredgrid/LazyStaggeredGridMeasureResult;", "getEmptyLazyStaggeredGridLayoutInfo$annotations", "()V", "EmptyLazyStaggeredGridLayoutInfo", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LazyStaggeredGridMeasureResultKt {

    /* JADX INFO: renamed from: a */
    private static final int[] f9005a;

    /* JADX INFO: renamed from: b */
    private static final LazyStaggeredGridMeasureResult f9006b;

    static {
        int[] iArr = new int[0];
        f9005a = iArr;
        f9006b = new LazyStaggeredGridMeasureResult(iArr, iArr, 0.0f, new MeasureResult() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt$EmptyLazyStaggeredGridLayoutInfo$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private final int width;

            /* JADX INFO: renamed from: b, reason: from kotlin metadata */
            private final int height;

            /* JADX INFO: renamed from: c, reason: from kotlin metadata */
            private final Map alignmentLines = MapsKt.m151206k();

            @Override // androidx.compose.p005ui.layout.MeasureResult
            public int getHeight() {
                return this.height;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            public int getWidth() {
                return this.width;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: n, reason: from getter */
            public Map getAlignmentLines() {
                return this.alignmentLines;
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: o */
            public /* synthetic */ Function1 getRulers() {
                return AbstractC1626d.m19870a(this);
            }

            @Override // androidx.compose.p005ui.layout.MeasureResult
            /* JADX INFO: renamed from: p */
            public void mo5798p() {
            }
        }, false, false, false, new LazyStaggeredGridSlots(iArr, iArr), new LazyStaggeredGridSpanProvider(new MutableIntervalList()), DensityKt.m23547b(1.0f, 0.0f, 2, null), 0, CollectionsKt.m151042n(), IntSize.INSTANCE.m23641a(), 0, 0, 0, 0, 0, CoroutineScopeKt.m158407a(EmptyCoroutineContext.f175698b), null);
    }

    /* JADX INFO: renamed from: a */
    public static final LazyStaggeredGridItemInfo m6535a(LazyStaggeredGridLayoutInfo lazyStaggeredGridLayoutInfo, final int i3) {
        if (lazyStaggeredGridLayoutInfo.getVisibleItemsInfo().isEmpty()) {
            return null;
        }
        int index = ((LazyStaggeredGridItemInfo) CollectionsKt.m151148u0(lazyStaggeredGridLayoutInfo.getVisibleItemsInfo())).getIndex();
        if (i3 > ((LazyStaggeredGridItemInfo) CollectionsKt.m151093G0(lazyStaggeredGridLayoutInfo.getVisibleItemsInfo())).getIndex() || index > i3) {
            return null;
        }
        return (LazyStaggeredGridItemInfo) CollectionsKt.m151154x0(lazyStaggeredGridLayoutInfo.getVisibleItemsInfo(), CollectionsKt.m151040l(lazyStaggeredGridLayoutInfo.getVisibleItemsInfo(), 0, 0, new Function1<LazyStaggeredGridItemInfo, Integer>() { // from class: androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridMeasureResultKt$findVisibleItem$index$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Integer invoke(LazyStaggeredGridItemInfo lazyStaggeredGridItemInfo) {
                return Integer.valueOf(lazyStaggeredGridItemInfo.getIndex() - i3);
            }
        }, 3, null));
    }

    /* JADX INFO: renamed from: b */
    public static final LazyStaggeredGridMeasureResult m6536b() {
        return f9006b;
    }
}
