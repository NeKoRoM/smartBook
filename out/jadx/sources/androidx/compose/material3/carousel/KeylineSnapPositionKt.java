package androidx.compose.material3.carousel;

import androidx.compose.foundation.gestures.snapping.SnapPosition;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.math.MathKt;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Landroidx/compose/material3/carousel/Strategy;", "strategy", "", "itemIndex", "itemCount", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/material3/carousel/Strategy;II)I", "Landroidx/compose/material3/carousel/CarouselPageSize;", "pageSize", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "a", "(Landroidx/compose/material3/carousel/CarouselPageSize;)Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "material3_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class KeylineSnapPositionKt {
    /* JADX INFO: renamed from: a */
    public static final SnapPosition m13580a(final CarouselPageSize carouselPageSize) {
        return new SnapPosition() { // from class: androidx.compose.material3.carousel.KeylineSnapPositionKt$KeylineSnapPosition$1
            @Override // androidx.compose.foundation.gestures.snapping.SnapPosition
            /* JADX INFO: renamed from: a */
            public int mo4952a(int layoutSize, int itemSize, int beforeContentPadding, int afterContentPadding, int itemIndex, int itemCount) {
                return KeylineSnapPositionKt.m13581b(carouselPageSize.m13527b(), itemIndex, itemCount);
            }
        };
    }

    /* JADX INFO: renamed from: b */
    public static final int m13581b(Strategy strategy, int i3, int i4) {
        if (!strategy.getIsValid()) {
            return 0;
        }
        int lastFocalIndex = strategy.getDefaultKeylines().getLastFocalIndex() - strategy.getDefaultKeylines().getFirstFocalIndex();
        int size = strategy.getStartKeylineSteps().size() + lastFocalIndex;
        int size2 = strategy.getEndKeylineSteps().size() + lastFocalIndex;
        int iD = MathKt.m151831d(strategy.getDefaultKeylines().m13552h().getUnadjustedOffset() - (strategy.m13595e() / 2.0f));
        if (i3 < size) {
            iD = MathKt.m151831d(((KeylineList) strategy.getStartKeylineSteps().get(Math.min(strategy.getStartKeylineSteps().size() - 1, Math.max(0, (size - 1) - i3)))).m13552h().getUnadjustedOffset() - (strategy.m13595e() / 2.0f));
        }
        if (i4 <= lastFocalIndex + 1 || i3 < i4 - size2) {
            return iD;
        }
        return MathKt.m151831d(((KeylineList) strategy.getEndKeylineSteps().get(Math.min(strategy.getEndKeylineSteps().size() - 1, Math.max(0, (i3 - i4) + size2)))).m13552h().getUnadjustedOffset() - (strategy.m13595e() / 2.0f));
    }
}
