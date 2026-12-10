package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.LazyLayoutItemProviderKt;
import androidx.compose.foundation.lazy.layout.LazyLayoutNearestRangeState;
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u000eJ\u001d\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u0019\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R+\u0010\u0003\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u00028F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$\"\u0004\b%\u0010\u001dR+\u0010\u0005\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u00048F@BX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(\"\u0004\b)\u0010\u001aR\u0016\u0010-\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010/\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010.R\u0017\u00103\u001a\u0002008\u0006¢\u0006\f\n\u0004\b\u0014\u00101\u001a\u0004\b+\u00102¨\u00064"}, m150671d2 = {"Landroidx/compose/foundation/pager/PagerScrollPosition;", "", "", "currentPage", "", "currentPageOffsetFraction", "Landroidx/compose/foundation/pager/PagerState;", "state", "<init>", "(IFLandroidx/compose/foundation/pager/PagerState;)V", "page", "offsetFraction", "", "i", "(IF)V", "Landroidx/compose/foundation/pager/PagerMeasureResult;", "measureResult", CampaignEx.JSON_KEY_AD_K, "(Landroidx/compose/foundation/pager/PagerMeasureResult;)V", "index", "f", "Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;", "itemProvider", "e", "(Landroidx/compose/foundation/pager/PagerLazyLayoutItemProvider;I)I", "j", "(F)V", "delta", "a", "(I)V", "Landroidx/compose/foundation/pager/PagerState;", "getState", "()Landroidx/compose/foundation/pager/PagerState;", "<set-?>", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/runtime/MutableIntState;", "()I", "g", "c", "Landroidx/compose/runtime/MutableFloatState;", "()F", "h", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Z", "hadFirstNotEmptyLayout", "Ljava/lang/Object;", "lastKnownCurrentPageKey", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "()Landroidx/compose/foundation/lazy/layout/LazyLayoutNearestRangeState;", "nearestRangeState", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PagerScrollPosition {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final PagerState state;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableIntState currentPage;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MutableFloatState currentPageOffsetFraction;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean hadFirstNotEmptyLayout;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Object lastKnownCurrentPageKey;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final LazyLayoutNearestRangeState nearestRangeState;

    public PagerScrollPosition(int i3, float f3, PagerState pagerState) {
        this.state = pagerState;
        this.currentPage = SnapshotIntStateKt.m15798a(i3);
        this.currentPageOffsetFraction = PrimitiveSnapshotStateKt.m15370a(f3);
        this.nearestRangeState = new LazyLayoutNearestRangeState(i3, 30, 100);
    }

    /* JADX INFO: renamed from: g */
    private final void m6706g(int i3) {
        this.currentPage.mo15326a(i3);
    }

    /* JADX INFO: renamed from: h */
    private final void m6707h(float f3) {
        this.currentPageOffsetFraction.mo15325o(f3);
    }

    /* JADX INFO: renamed from: i */
    private final void m6708i(int page, float offsetFraction) {
        m6706g(page);
        this.nearestRangeState.m6281l(page);
        m6707h(offsetFraction);
    }

    /* JADX INFO: renamed from: a */
    public final void m6709a(int delta) {
        m6707h(m6711c() + (this.state.m6751G() == 0 ? 0.0f : delta / this.state.m6751G()));
    }

    /* JADX INFO: renamed from: b */
    public final int m6710b() {
        return this.currentPage.getIntValue();
    }

    /* JADX INFO: renamed from: c */
    public final float m6711c() {
        return this.currentPageOffsetFraction.mo15227c();
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LazyLayoutNearestRangeState getNearestRangeState() {
        return this.nearestRangeState;
    }

    /* JADX INFO: renamed from: e */
    public final int m6713e(PagerLazyLayoutItemProvider itemProvider, int index) {
        int iM6261a = LazyLayoutItemProviderKt.m6261a(itemProvider, this.lastKnownCurrentPageKey, index);
        if (index != iM6261a) {
            m6706g(iM6261a);
            this.nearestRangeState.m6281l(index);
        }
        return iM6261a;
    }

    /* JADX INFO: renamed from: f */
    public final void m6714f(int index, float offsetFraction) {
        m6708i(index, offsetFraction);
        this.lastKnownCurrentPageKey = null;
    }

    /* JADX INFO: renamed from: j */
    public final void m6715j(float offsetFraction) {
        m6707h(offsetFraction);
    }

    /* JADX INFO: renamed from: k */
    public final void m6716k(PagerMeasureResult measureResult) {
        MeasuredPage currentPage = measureResult.getCurrentPage();
        this.lastKnownCurrentPageKey = currentPage != null ? currentPage.getCom.ironsource.v8.h.W java.lang.String() : null;
        if (this.hadFirstNotEmptyLayout || !measureResult.getVisiblePagesInfo().isEmpty()) {
            this.hadFirstNotEmptyLayout = true;
            MeasuredPage currentPage2 = measureResult.getCurrentPage();
            m6708i(currentPage2 != null ? currentPage2.getIndex() : 0, measureResult.getCurrentPageOffsetFraction());
        }
    }
}
