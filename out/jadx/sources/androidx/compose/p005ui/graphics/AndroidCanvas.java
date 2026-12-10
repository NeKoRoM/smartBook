package androidx.compose.p005ui.graphics;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Region;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntSize;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.List;
import kotlin.Metadata;
import kotlin.PublishedApi;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ-\u0010\u000e\u001a\u00020\t2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u001f\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001c\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001aJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u001e\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020!H\u0016ø\u0001\u0000¢\u0006\u0004\b#\u0010$J:\u0010+\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010*\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b+\u0010,J\"\u0010/\u001a\u00020\t2\u0006\u0010.\u001a\u00020-2\u0006\u0010*\u001a\u00020)H\u0016ø\u0001\u0000¢\u0006\u0004\b/\u00100J\u0014\u00102\u001a\u000201*\u00020)ø\u0001\u0000¢\u0006\u0004\b2\u00103J*\u00106\u001a\u00020\t2\u0006\u00104\u001a\u00020\u00052\u0006\u00105\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b6\u00107J7\u00108\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u00109JG\u0010<\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u00162\u0006\u0010;\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b<\u0010=J*\u0010@\u001a\u00020\t2\u0006\u0010>\u001a\u00020\u00052\u0006\u0010?\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\b@\u0010AJO\u0010F\u001a\u00020\t2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020\u00162\u0006\u0010(\u001a\u00020\u00162\u0006\u0010B\u001a\u00020\u00162\u0006\u0010C\u001a\u00020\u00162\u0006\u0010E\u001a\u00020D2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010H\u001a\u00020\t2\u0006\u0010.\u001a\u00020-2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\bH\u0010IJ*\u0010M\u001a\u00020\t2\u0006\u0010K\u001a\u00020J2\u0006\u0010L\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\bM\u0010NJB\u0010U\u001a\u00020\t2\u0006\u0010K\u001a\u00020J2\u0006\u0010P\u001a\u00020O2\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u00020O2\u0006\u0010T\u001a\u00020Q2\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\bU\u0010VJ0\u0010Y\u001a\u00020\t2\u0006\u0010X\u001a\u00020W2\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016ø\u0001\u0000¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\tH\u0016¢\u0006\u0004\b[\u0010\u0003J\u000f\u0010\\\u001a\u00020\tH\u0016¢\u0006\u0004\b\\\u0010\u0003R,\u0010e\u001a\u00060]j\u0002`^8\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b+\u0010_\u0012\u0004\bd\u0010\u0003\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010gR\u0018\u0010i\u001a\u0004\u0018\u00010f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010g\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006j"}, m150671d2 = {"Landroidx/compose/ui/graphics/AndroidCanvas;", "Landroidx/compose/ui/graphics/Canvas;", "<init>", "()V", "", "Landroidx/compose/ui/geometry/Offset;", "points", "Landroidx/compose/ui/graphics/Paint;", "paint", "", "x", "(Ljava/util/List;Landroidx/compose/ui/graphics/Paint;)V", "", "stepBy", "c", "(Ljava/util/List;Landroidx/compose/ui/graphics/Paint;I)V", "e", TtmlNode.TAG_P, "Landroidx/compose/ui/geometry/Rect;", "bounds", "i", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/graphics/Paint;)V", "", "dx", "dy", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(FF)V", "sx", "sy", "m", "degrees", "s", "(F)V", "Landroidx/compose/ui/graphics/Matrix;", "matrix", "t", "([F)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "Landroidx/compose/ui/graphics/ClipOp;", "clipOp", "a", "(FFFFI)V", "Landroidx/compose/ui/graphics/Path;", "path", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/compose/ui/graphics/Path;I)V", "Landroid/graphics/Region$Op;", "A", "(I)Landroid/graphics/Region$Op;", "p1", "p2", "r", "(JJLandroidx/compose/ui/graphics/Paint;)V", C13832nb.f102296q, "(FFFFLandroidx/compose/ui/graphics/Paint;)V", "radiusX", "radiusY", "w", "(FFFFFFLandroidx/compose/ui/graphics/Paint;)V", TtmlNode.CENTER, "radius", "v", "(JFLandroidx/compose/ui/graphics/Paint;)V", "startAngle", "sweepAngle", "", "useCenter", "h", "(FFFFFFZLandroidx/compose/ui/graphics/Paint;)V", "u", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/graphics/ImageBitmap;", "image", "topLeftOffset", "o", "(Landroidx/compose/ui/graphics/ImageBitmap;JLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/unit/IntOffset;", "srcOffset", "Landroidx/compose/ui/unit/IntSize;", "srcSize", "dstOffset", "dstSize", "g", "(Landroidx/compose/ui/graphics/ImageBitmap;JJJJLandroidx/compose/ui/graphics/Paint;)V", "Landroidx/compose/ui/graphics/PointMode;", "pointMode", "f", "(ILjava/util/List;Landroidx/compose/ui/graphics/Paint;)V", CampaignEx.JSON_KEY_AD_Q, "j", "Landroid/graphics/Canvas;", "Landroidx/compose/ui/graphics/NativeCanvas;", "Landroid/graphics/Canvas;", "y", "()Landroid/graphics/Canvas;", "z", "(Landroid/graphics/Canvas;)V", "getInternalCanvas$annotations", "internalCanvas", "Landroid/graphics/Rect;", "Landroid/graphics/Rect;", "srcRect", "dstRect", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@PublishedApi
@SourceDebugExtension
public final class AndroidCanvas implements Canvas {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Canvas internalCanvas = AndroidCanvas_androidKt.f26396a;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private Rect srcRect;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private Rect dstRect;

    /* JADX INFO: renamed from: c */
    private final void m17550c(List points, Paint paint, int stepBy) {
        if (points.size() >= 2) {
            Paint paintMo17631y = paint.getInternalPaint();
            int i3 = 0;
            while (i3 < points.size() - 1) {
                long packedValue = ((Offset) points.get(i3)).getPackedValue();
                long packedValue2 = ((Offset) points.get(i3 + 1)).getPackedValue();
                this.internalCanvas.drawLine(Offset.m17462m(packedValue), Offset.m17463n(packedValue), Offset.m17462m(packedValue2), Offset.m17463n(packedValue2), paintMo17631y);
                i3 += stepBy;
            }
        }
    }

    /* JADX INFO: renamed from: x */
    private final void m17551x(List points, Paint paint) {
        int size = points.size();
        for (int i3 = 0; i3 < size; i3++) {
            long packedValue = ((Offset) points.get(i3)).getPackedValue();
            this.internalCanvas.drawPoint(Offset.m17462m(packedValue), Offset.m17463n(packedValue), paint.getInternalPaint());
        }
    }

    /* JADX INFO: renamed from: A */
    public final Region.Op m17552A(int i3) {
        return ClipOp.m17809e(i3, ClipOp.INSTANCE.m17813a()) ? Region.Op.DIFFERENCE : Region.Op.INTERSECT;
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: a */
    public void mo17553a(float left, float top, float right, float bottom, int clipOp) {
        this.internalCanvas.clipRect(left, top, right, bottom, m17552A(clipOp));
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: b */
    public void mo17554b(float dx, float dy) {
        this.internalCanvas.translate(dx, dy);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: d */
    public void mo17555d(Path path, int clipOp) {
        Canvas canvas = this.internalCanvas;
        if (!(path instanceof AndroidPath)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((AndroidPath) path).getInternalPath(), m17552A(clipOp));
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: e */
    public void mo17556e() {
        this.internalCanvas.save();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: f */
    public void mo17557f(int pointMode, List points, Paint paint) {
        PointMode.Companion companion = PointMode.INSTANCE;
        if (PointMode.m18076f(pointMode, companion.m18080a())) {
            m17550c(points, paint, 2);
        } else if (PointMode.m18076f(pointMode, companion.m18082c())) {
            m17550c(points, paint, 1);
        } else if (PointMode.m18076f(pointMode, companion.m18081b())) {
            m17551x(points, paint);
        }
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: g */
    public void mo17558g(ImageBitmap image, long srcOffset, long srcSize, long dstOffset, long dstSize, Paint paint) {
        if (this.srcRect == null) {
            this.srcRect = new Rect();
            this.dstRect = new Rect();
        }
        Canvas canvas = this.internalCanvas;
        Bitmap bitmapM17603b = AndroidImageBitmap_androidKt.m17603b(image);
        Rect rect = this.srcRect;
        Intrinsics.m151741g(rect);
        rect.left = IntOffset.m23601h(srcOffset);
        rect.top = IntOffset.m23602i(srcOffset);
        rect.right = IntOffset.m23601h(srcOffset) + IntSize.m23637g(srcSize);
        rect.bottom = IntOffset.m23602i(srcOffset) + IntSize.m23636f(srcSize);
        Unit unit = Unit.f175455a;
        Rect rect2 = this.dstRect;
        Intrinsics.m151741g(rect2);
        rect2.left = IntOffset.m23601h(dstOffset);
        rect2.top = IntOffset.m23602i(dstOffset);
        rect2.right = IntOffset.m23601h(dstOffset) + IntSize.m23637g(dstSize);
        rect2.bottom = IntOffset.m23602i(dstOffset) + IntSize.m23636f(dstSize);
        canvas.drawBitmap(bitmapM17603b, rect, rect2, paint.getInternalPaint());
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: h */
    public void mo17559h(float left, float top, float right, float bottom, float startAngle, float sweepAngle, boolean useCenter, Paint paint) {
        this.internalCanvas.drawArc(left, top, right, bottom, startAngle, sweepAngle, useCenter, paint.getInternalPaint());
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: i */
    public void mo17560i(androidx.compose.p005ui.geometry.Rect bounds, Paint paint) {
        this.internalCanvas.saveLayer(bounds.m17496o(), bounds.m17499r(), bounds.m17497p(), bounds.m17490i(), paint.getInternalPaint(), 31);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: j */
    public void mo17561j() {
        CanvasUtils.f26484a.m17803a(this.internalCanvas, false);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: k */
    public /* synthetic */ void mo17562k(androidx.compose.p005ui.geometry.Rect rect, int i3) {
        AbstractC1562p0.m18737a(this, rect, i3);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: l */
    public /* synthetic */ void mo17563l(androidx.compose.p005ui.geometry.Rect rect, Paint paint) {
        AbstractC1562p0.m18738b(this, rect, paint);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: m */
    public void mo17564m(float sx, float sy) {
        this.internalCanvas.scale(sx, sy);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: n */
    public void mo17565n(float left, float top, float right, float bottom, Paint paint) {
        this.internalCanvas.drawRect(left, top, right, bottom, paint.getInternalPaint());
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: o */
    public void mo17566o(ImageBitmap image, long topLeftOffset, Paint paint) {
        this.internalCanvas.drawBitmap(AndroidImageBitmap_androidKt.m17603b(image), Offset.m17462m(topLeftOffset), Offset.m17463n(topLeftOffset), paint.getInternalPaint());
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: p */
    public void mo17567p() {
        this.internalCanvas.restore();
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: q */
    public void mo17568q() {
        CanvasUtils.f26484a.m17803a(this.internalCanvas, true);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: r */
    public void mo17569r(long p2, long p3, Paint paint) {
        this.internalCanvas.drawLine(Offset.m17462m(p2), Offset.m17463n(p2), Offset.m17462m(p3), Offset.m17463n(p3), paint.getInternalPaint());
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: s */
    public void mo17570s(float degrees) {
        this.internalCanvas.rotate(degrees);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: t */
    public void mo17571t(float[] matrix) {
        if (MatrixKt.m18013c(matrix)) {
            return;
        }
        Matrix matrix2 = new Matrix();
        AndroidMatrixConversions_androidKt.m17607a(matrix2, matrix);
        this.internalCanvas.concat(matrix2);
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: u */
    public void mo17572u(Path path, Paint paint) {
        Canvas canvas = this.internalCanvas;
        if (!(path instanceof AndroidPath)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((AndroidPath) path).getInternalPath(), paint.getInternalPaint());
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: v */
    public void mo17573v(long center, float radius, Paint paint) {
        this.internalCanvas.drawCircle(Offset.m17462m(center), Offset.m17463n(center), radius, paint.getInternalPaint());
    }

    @Override // androidx.compose.p005ui.graphics.Canvas
    /* JADX INFO: renamed from: w */
    public void mo17574w(float left, float top, float right, float bottom, float radiusX, float radiusY, Paint paint) {
        this.internalCanvas.drawRoundRect(left, top, right, bottom, radiusX, radiusY, paint.getInternalPaint());
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final Canvas getInternalCanvas() {
        return this.internalCanvas;
    }

    /* JADX INFO: renamed from: z */
    public final void m17576z(Canvas canvas) {
        this.internalCanvas = canvas;
    }
}
