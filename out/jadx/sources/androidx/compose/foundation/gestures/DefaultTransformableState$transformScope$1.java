package androidx.compose.foundation.gestures;

import androidx.compose.p005ui.geometry.Offset;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\n\u0018\u00002\u00020\u0001J*\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m150671d2 = {"androidx/compose/foundation/gestures/DefaultTransformableState$transformScope$1", "Landroidx/compose/foundation/gestures/TransformScope;", "", "zoomChange", "Landroidx/compose/ui/geometry/Offset;", "panChange", "rotationChange", "", "a", "(FJF)V", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class DefaultTransformableState$transformScope$1 implements TransformScope {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ DefaultTransformableState f6431a;

    @Override // androidx.compose.foundation.gestures.TransformScope
    /* JADX INFO: renamed from: a */
    public void mo4575a(float zoomChange, long panChange, float rotationChange) {
        this.f6431a.getOnTransformation().invoke(Float.valueOf(zoomChange), Offset.m17453d(panChange), Float.valueOf(rotationChange));
    }
}
