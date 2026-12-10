package androidx.compose.foundation.gestures.snapping;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\u001aO\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"", "mainAxisViewPortSize", "beforeContentPadding", "afterContentPadding", "itemSize", "itemOffset", "itemIndex", "Landroidx/compose/foundation/gestures/snapping/SnapPosition;", "snapPosition", "itemCount", "", "a", "(IIIIIILandroidx/compose/foundation/gestures/snapping/SnapPosition;I)F", "foundation_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SnapPositionKt {
    /* JADX INFO: renamed from: a */
    public static final float m4953a(int i3, int i4, int i5, int i6, int i7, int i8, SnapPosition snapPosition, int i9) {
        return i7 - snapPosition.mo4952a(i3, i6, i4, i5, i8, i9);
    }
}
