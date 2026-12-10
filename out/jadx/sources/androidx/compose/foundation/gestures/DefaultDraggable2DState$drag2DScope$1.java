package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J\u001a\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0007"}, m150671d2 = {"androidx/compose/foundation/gestures/DefaultDraggable2DState$drag2DScope$1", "Landroidx/compose/foundation/gestures/Drag2DScope;", "Landroidx/compose/ui/geometry/Offset;", "pixels", "", "a", "(J)V", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DefaultDraggable2DState$drag2DScope$1 implements Drag2DScope {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DefaultDraggable2DState f6382a;

    @Override // androidx.compose.foundation.gestures.Drag2DScope
    /* JADX INFO: renamed from: a */
    public void mo4548a(long pixels) {
        this.f6382a.getOnDelta().invoke(Offset.m17453d(pixels));
    }
}
