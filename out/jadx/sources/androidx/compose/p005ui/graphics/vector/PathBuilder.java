package androidx.compose.p005ui.graphics.vector;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0004\u001a\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\t\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u001d\u0010\u000e\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u000e\u0010\nJ\u0015\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\u0011\u0010\u0010J\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u0006¢\u0006\u0004\b\u0012\u0010\u0010J=\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0018\u001a\u00020\u0006¢\u0006\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u0012\u0012\u0004\u0012\u00020\u001c0\u001bj\b\u0012\u0004\u0012\u00020\u001c`\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001eR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u001c0 8F¢\u0006\u0006\u001a\u0004\b!\u0010\"¨\u0006$"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/PathBuilder;", "", "<init>", "()V", "a", "()Landroidx/compose/ui/graphics/vector/PathBuilder;", "", "x", "y", "g", "(FF)Landroidx/compose/ui/graphics/vector/PathBuilder;", "e", "dx", "dy", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(F)Landroidx/compose/ui/graphics/vector/PathBuilder;", "h", "i", "dx1", "dy1", "dx2", "dy2", "dx3", "dy3", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FFFFFF)Landroidx/compose/ui/graphics/vector/PathBuilder;", "Ljava/util/ArrayList;", "Landroidx/compose/ui/graphics/vector/PathNode;", "Lkotlin/collections/ArrayList;", "Ljava/util/ArrayList;", "_nodes", "", "c", "()Ljava/util/List;", "nodes", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class PathBuilder {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final ArrayList _nodes = new ArrayList(32);

    /* JADX INFO: renamed from: a */
    public final PathBuilder m18852a() {
        this._nodes.add(PathNode.Close.f27191c);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final PathBuilder m18853b(float dx1, float dy1, float dx2, float dy2, float dx3, float dy3) {
        this._nodes.add(new PathNode.RelativeCurveTo(dx1, dy1, dx2, dy2, dx3, dy3));
        return this;
    }

    /* JADX INFO: renamed from: c */
    public final List m18854c() {
        return this._nodes;
    }

    /* JADX INFO: renamed from: d */
    public final PathBuilder m18855d(float dx) {
        this._nodes.add(new PathNode.RelativeHorizontalTo(dx));
        return this;
    }

    /* JADX INFO: renamed from: e */
    public final PathBuilder m18856e(float x2, float y2) {
        this._nodes.add(new PathNode.LineTo(x2, y2));
        return this;
    }

    /* JADX INFO: renamed from: f */
    public final PathBuilder m18857f(float dx, float dy) {
        this._nodes.add(new PathNode.RelativeLineTo(dx, dy));
        return this;
    }

    /* JADX INFO: renamed from: g */
    public final PathBuilder m18858g(float x2, float y2) {
        this._nodes.add(new PathNode.MoveTo(x2, y2));
        return this;
    }

    /* JADX INFO: renamed from: h */
    public final PathBuilder m18859h(float y2) {
        this._nodes.add(new PathNode.VerticalTo(y2));
        return this;
    }

    /* JADX INFO: renamed from: i */
    public final PathBuilder m18860i(float dy) {
        this._nodes.add(new PathNode.RelativeVerticalTo(dy));
        return this;
    }
}
