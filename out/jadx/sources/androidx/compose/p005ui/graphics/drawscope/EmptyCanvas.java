package androidx.compose.p005ui.graphics.drawscope;

import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.graphics.AbstractC1562p0;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.ImageBitmap;
import androidx.compose.p005ui.graphics.Paint;
import androidx.compose.p005ui.graphics.Path;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0003J\u001f\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u0011J\u0017\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0018H\u0016ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001bJ:\u0010\"\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010!\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b\"\u0010#J\"\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010!\u001a\u00020 H\u0016ø\u0001\u0000¢\u0006\u0004\b&\u0010'J*\u0010+\u001a\u00020\u00042\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,J7\u0010-\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b-\u0010.JG\u00101\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u0010/\u001a\u00020\r2\u0006\u00100\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b1\u00102J*\u00105\u001a\u00020\u00042\u0006\u00103\u001a\u00020(2\u0006\u00104\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\b5\u00106JO\u0010;\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\r2\u0006\u0010\u001d\u001a\u00020\r2\u0006\u0010\u001e\u001a\u00020\r2\u0006\u0010\u001f\u001a\u00020\r2\u0006\u00107\u001a\u00020\r2\u0006\u00108\u001a\u00020\r2\u0006\u0010:\u001a\u0002092\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b;\u0010<J\u001f\u0010=\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b=\u0010>J*\u0010B\u001a\u00020\u00042\u0006\u0010@\u001a\u00020?2\u0006\u0010A\u001a\u00020(2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bB\u0010CJB\u0010J\u001a\u00020\u00042\u0006\u0010@\u001a\u00020?2\u0006\u0010E\u001a\u00020D2\u0006\u0010G\u001a\u00020F2\u0006\u0010H\u001a\u00020D2\u0006\u0010I\u001a\u00020F2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bJ\u0010KJ0\u0010P\u001a\u00020\u00042\u0006\u0010M\u001a\u00020L2\f\u0010O\u001a\b\u0012\u0004\u0012\u00020(0N2\u0006\u0010\n\u001a\u00020\tH\u0016ø\u0001\u0000¢\u0006\u0004\bP\u0010QJ\u000f\u0010R\u001a\u00020\u0004H\u0016¢\u0006\u0004\bR\u0010\u0003J\u000f\u0010S\u001a\u00020\u0004H\u0016¢\u0006\u0004\bS\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006T"}, m150671d2 = {"Landroidx/compose/ui/graphics/drawscope/EmptyCanvas;", "Landroidx/compose/ui/graphics/Canvas;", "<init>", "()V", "", "e", TtmlNode.TAG_P, "Landroidx/compose/ui/geometry/Rect;", "bounds", "Landroidx/compose/ui/graphics/Paint;", "paint", "i", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/graphics/Paint;)V", "", "dx", "dy", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FF)V", "sx", "sy", "m", "degrees", "s", "(F)V", "Landroidx/compose/ui/graphics/Matrix;", "matrix", "t", "([F)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "Landroidx/compose/ui/graphics/ClipOp;", "clipOp", "a", "(FFFFI)V", "Landroidx/compose/ui/graphics/Path;", "path", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/graphics/Path;I)V", "Landroidx/compose/ui/geometry/Offset;", "p1", "p2", "r", "(JJLandroidx/compose/ui/graphics/Paint;)V", C13832nb.f102296q, "(FFFFLandroidx/compose/ui/graphics/Paint;)V", "radiusX", "radiusY", "w", "(FFFFFFLandroidx/compose/ui/graphics/Paint;)V", TtmlNode.CENTER, "radius", "v", "(JFLandroidx/compose/ui/graphics/Paint;)V", "startAngle", "sweepAngle", "", "useCenter", "h", "(FFFFFFZLandroidx/compose/ui/graphics/Paint;)V", "u", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "image", "topLeftOffset", "o", "(Landroidx/compose/ui/graphics/ImageBitmap;JLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/unit/IntOffset;", "srcOffset", "Landroidx/compose/ui/unit/IntSize;", "srcSize", "dstOffset", "dstSize", "g", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/graphics/PointMode;", "pointMode", "", "points", "f", "(ILjava/util/List;Landroidx/compose/ui/graphics/Paint;)V", CampaignEx.JSON_KEY_AD_Q, "j", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class EmptyCanvas implements Canvas {
    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: a */
    public void mo17553a(float left, float top, float right, float bottom, int clipOp) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: b */
    public void mo17554b(float dx, float dy) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: d */
    public void mo17555d(Path path, int clipOp) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: e */
    public void mo17556e() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: f */
    public void mo17557f(int pointMode, List points, Paint paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: g */
    public void mo17558g(ImageBitmap image, long srcOffset, long srcSize, long dstOffset, long dstSize, Paint paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: h */
    public void mo17559h(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, Paint paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: i */
    public void mo17560i(Rect bounds, Paint paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: j */
    public void mo17561j() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo17562k(Rect rect, int i3) {
        AbstractC1562p0.m18737a(this, rect, i3);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void mo17563l(Rect rect, Paint paint) {
        AbstractC1562p0.m18738b(this, rect, paint);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: m */
    public void mo17564m(float sx, float sy) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: n */
    public void mo17565n(float left, float top, float right, float bottom, Paint paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: o */
    public void mo17566o(ImageBitmap image, long topLeftOffset, Paint paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: p */
    public void mo17567p() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: q */
    public void mo17568q() {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: r */
    public void mo17569r(long p2, long p3, Paint paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: s */
    public void mo17570s(float degrees) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: t */
    public void mo17571t(float[] matrix) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: u */
    public void mo17572u(Path path, Paint paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: v */
    public void mo17573v(long center, float radius, Paint paint) {
        throw new UnsupportedOperationException();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: w */
    public void mo17574w(float left, float top, float right, float bottom, float radiusX, float radiusY, Paint paint) {
        throw new UnsupportedOperationException();
    }
}
