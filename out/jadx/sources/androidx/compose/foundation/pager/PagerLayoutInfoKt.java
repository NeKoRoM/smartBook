package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.p005ui.unit.IntSize;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m150671d2 = {"Landroidx/compose/foundation/pager/PagerLayoutInfo;", "", "a", "(Landroidx/compose/foundation/pager/PagerLayoutInfo;)I", "mainAxisViewportSize", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PagerLayoutInfoKt {
    /* JADX INFO: renamed from: a */
    public static final int m6677a(PagerLayoutInfo pagerLayoutInfo) {
        return pagerLayoutInfo.getOrientation() == Orientation.Vertical ? IntSize.m23636f(pagerLayoutInfo.mo6672a()) : IntSize.m23637g(pagerLayoutInfo.mo6672a());
    }
}
