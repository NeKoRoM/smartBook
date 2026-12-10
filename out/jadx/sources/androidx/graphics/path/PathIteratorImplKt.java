package androidx.graphics.path;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m150671d2 = {"", "platformType", "Landroidx/graphics/path/PathSegment$Type;", "c", "(I)Landroidx/graphics/path/PathSegment$Type;", "", "a", "[Landroidx/graphics/path/PathSegment$Type;", "PathSegmentTypes", "graphics-path_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PathIteratorImplKt {

    /* JADX INFO: renamed from: a */
    private static final PathSegment.Type[] f38064a = PathSegment.Type.values();

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final PathSegment.Type m31273c(int i3) {
        switch (i3) {
            case 0:
                return PathSegment.Type.Move;
            case 1:
                return PathSegment.Type.Line;
            case 2:
                return PathSegment.Type.Quadratic;
            case 3:
                return PathSegment.Type.Conic;
            case 4:
                return PathSegment.Type.Cubic;
            case 5:
                return PathSegment.Type.Close;
            case 6:
                return PathSegment.Type.Done;
            default:
                throw new IllegalArgumentException("Unknown path segment type " + i3);
        }
    }
}
