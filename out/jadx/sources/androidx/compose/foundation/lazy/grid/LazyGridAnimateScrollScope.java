package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.AbstractC0651d;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.ScrollScope;
import androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ#\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J9\u0010\u001a\u001a\u00020\u000e2'\u0010\u0019\u001a#\b\u0001\u0012\u0004\u0012\u00020\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0015¢\u0006\u0002\b\u0018H\u0096@¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001eR\u0014\u0010!\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001eR\u0014\u0010#\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001eR\u0014\u0010%\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001e¨\u0006&"}, m150671d2 = {"Landroidx/compose/foundation/lazy/grid/LazyGridAnimateScrollScope;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutAnimateScrollScope;", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "state", "<init>", "(Landroidx/compose/foundation/lazy/grid/LazyGridState;)V", "Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;", "layoutInfo", "", "g", "(Landroidx/compose/foundation/lazy/grid/LazyGridLayoutInfo;)I", "Landroidx/compose/foundation/gestures/ScrollScope;", "index", "scrollOffset", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/gestures/ScrollScope;II)V", "targetIndex", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(I)F", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", "e", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/compose/foundation/lazy/grid/LazyGridState;", "()I", "firstVisibleItemIndex", "f", "firstVisibleItemScrollOffset", "c", "lastVisibleItemIndex", "getItemCount", "itemCount", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LazyGridAnimateScrollScope implements LazyLayoutAnimateScrollScope {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final LazyGridState state;

    public LazyGridAnimateScrollScope(LazyGridState lazyGridState) {
        this.state = lazyGridState;
    }

    /* JADX INFO: renamed from: g */
    private final int m5919g(LazyGridLayoutInfo layoutInfo) {
        final boolean z2 = layoutInfo.getOrientation() == Orientation.Vertical;
        final List listMo5989g = layoutInfo.getVisibleItemsInfo();
        Function1<Integer, Integer> function1 = new Function1<Integer, Integer>() { // from class: androidx.compose.foundation.lazy.grid.LazyGridAnimateScrollScope$calculateLineAverageMainAxisSize$lineOf$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final Integer m5920b(int i3) {
                return Integer.valueOf(z2 ? ((LazyGridItemInfo) listMo5989g.get(i3)).getRow() : ((LazyGridItemInfo) listMo5989g.get(i3)).getColumn());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return m5920b(((Number) obj).intValue());
            }
        };
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        while (i3 < listMo5989g.size()) {
            int iIntValue = ((Number) function1.invoke(Integer.valueOf(i3))).intValue();
            if (iIntValue == -1) {
                i3++;
            } else {
                int iMax = 0;
                while (i3 < listMo5989g.size() && ((Number) function1.invoke(Integer.valueOf(i3))).intValue() == iIntValue) {
                    iMax = Math.max(iMax, z2 ? IntSize.m23636f(((LazyGridItemInfo) listMo5989g.get(i3)).getSize()) : IntSize.m23637g(((LazyGridItemInfo) listMo5989g.get(i3)).getSize()));
                    i3++;
                }
                i4 += iMax;
                i5++;
            }
        }
        return (i4 / i5) + layoutInfo.getMainAxisItemSpacing();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    /* JADX INFO: renamed from: a */
    public int mo5736a() {
        return this.state.m6079o();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    /* JADX INFO: renamed from: b */
    public void mo5737b(ScrollScope scrollScope, int i3, int i4) {
        this.state.m6073I(i3, i4, true);
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    /* JADX INFO: renamed from: c */
    public int mo5738c() {
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) CollectionsKt.m151095I0(this.state.m6083s().getVisibleItemsInfo());
        if (lazyGridItemInfo != null) {
            return lazyGridItemInfo.getIndex();
        }
        return 0;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    /* JADX INFO: renamed from: d */
    public float mo5739d(int targetIndex) {
        Object obj;
        LazyGridLayoutInfo lazyGridLayoutInfoM6083s = this.state.m6083s();
        if (lazyGridLayoutInfoM6083s.getVisibleItemsInfo().isEmpty()) {
            return 0.0f;
        }
        List listMo5989g = lazyGridLayoutInfoM6083s.getVisibleItemsInfo();
        int size = listMo5989g.size();
        int i3 = 0;
        while (true) {
            if (i3 >= size) {
                obj = null;
                break;
            }
            obj = listMo5989g.get(i3);
            if (((LazyGridItemInfo) obj).getIndex() == targetIndex) {
                break;
            }
            i3++;
        }
        LazyGridItemInfo lazyGridItemInfo = (LazyGridItemInfo) obj;
        if (lazyGridItemInfo != null) {
            return lazyGridLayoutInfoM6083s.getOrientation() == Orientation.Vertical ? IntOffset.m23602i(lazyGridItemInfo.getOffset()) : IntOffset.m23601h(lazyGridItemInfo.getOffset());
        }
        int iM6070B = this.state.m6070B();
        return (m5919g(lazyGridLayoutInfoM6083s) * (((targetIndex - mo5736a()) + ((iM6070B - 1) * (targetIndex < mo5736a() ? -1 : 1))) / iM6070B)) - mo5741f();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    /* JADX INFO: renamed from: e */
    public Object mo5740e(Function2 function2, Continuation continuation) {
        Object objM4880c = AbstractC0651d.m4880c(this.state, null, function2, continuation, 1, null);
        return objM4880c == IntrinsicsKt.m151432f() ? objM4880c : Unit.f175455a;
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    /* JADX INFO: renamed from: f */
    public int mo5741f() {
        return this.state.m6080p();
    }

    @Override // androidx.compose.foundation.lazy.layout.LazyLayoutAnimateScrollScope
    public int getItemCount() {
        return this.state.m6083s().getTotalItemsCount();
    }
}
