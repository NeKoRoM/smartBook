package androidx.compose.p005ui.graphics;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.compose.p005ui.geometry.CornerRadius;
import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Rect;
import androidx.compose.p005ui.geometry.RoundRect;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u001b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0014\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ/\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ/\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001f\u0010\u001aJ?\u0010\"\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0016\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0018\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u000b2\u0006\u0010!\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\"\u0010#J?\u0010&\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000b2\u0006\u0010$\u001a\u00020\u000b2\u0006\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010#J\u001f\u0010)\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b)\u0010*J\u001f\u0010-\u001a\u00020\b2\u0006\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b-\u0010.J\"\u00102\u001a\u00020\b2\u0006\u0010/\u001a\u00020\u00012\u0006\u00101\u001a\u000200H\u0016ø\u0001\u0000¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\bH\u0016¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\bH\u0016¢\u0006\u0004\b6\u00105J\u000f\u00107\u001a\u00020\bH\u0016¢\u0006\u0004\b7\u00105J\u001a\u00108\u001a\u00020\b2\u0006\u00101\u001a\u000200H\u0016ø\u0001\u0000¢\u0006\u0004\b8\u00109J\u000f\u0010:\u001a\u00020\u0006H\u0016¢\u0006\u0004\b:\u0010;J*\u0010A\u001a\u00020@2\u0006\u0010<\u001a\u00020\u00012\u0006\u0010=\u001a\u00020\u00012\u0006\u0010?\u001a\u00020>H\u0016ø\u0001\u0000¢\u0006\u0004\bA\u0010BR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010C\u001a\u0004\bD\u0010ER\u0018\u0010H\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010GR\u0018\u0010K\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010JR\u0018\u0010N\u001a\u0004\u0018\u00010L8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010MR*\u0010U\u001a\u00020O2\u0006\u0010P\u001a\u00020O8V@VX\u0096\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\u001a\u0010Y\u001a\u00020@8VX\u0096\u0004¢\u0006\f\u0012\u0004\bX\u00105\u001a\u0004\bV\u0010WR\u0014\u0010Z\u001a\u00020@8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\bZ\u0010W\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006["}, m150671d2 = {"Landroidx/compose/ui/graphics/AndroidPath;", "Landroidx/compose/ui/graphics/Path;", "Landroid/graphics/Path;", "internalPath", "<init>", "(Landroid/graphics/Path;)V", "Landroidx/compose/ui/geometry/Rect;", "rect", "", "s", "(Landroidx/compose/ui/geometry/Rect;)V", "", "x", "y", "a", "(FF)V", "dx", "dy", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, TtmlNode.TAG_P, "x1", "y1", "x2", "y2", C13832nb.f102296q, "(FFFF)V", "dx1", "dy1", "dx2", "dy2", "h", "x3", "y3", "c", "(FFFFFF)V", "dx3", "dy3", "e", "Landroidx/compose/ui/graphics/Path$Direction;", "direction", "f", "(Landroidx/compose/ui/geometry/Rect;Landroidx/compose/ui/graphics/Path$Direction;)V", "Landroidx/compose/ui/geometry/RoundRect;", "roundRect", CampaignEx.JSON_KEY_AD_Q, "(Landroidx/compose/ui/geometry/RoundRect;Landroidx/compose/ui/graphics/Path$Direction;)V", "path", "Landroidx/compose/ui/geometry/Offset;", "offset", "j", "(Landroidx/compose/ui/graphics/Path;J)V", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "reset", "rewind", "g", "(J)V", "getBounds", "()Landroidx/compose/ui/geometry/Rect;", "path1", "path2", "Landroidx/compose/ui/graphics/PathOperation;", "operation", "", "o", "(Landroidx/compose/ui/graphics/Path;Landroidx/compose/ui/graphics/Path;I)Z", "Landroid/graphics/Path;", "r", "()Landroid/graphics/Path;", "Landroid/graphics/RectF;", "Landroid/graphics/RectF;", "rectF", "", "[F", "radii", "Landroid/graphics/Matrix;", "Landroid/graphics/Matrix;", "mMatrix", "Landroidx/compose/ui/graphics/PathFillType;", "value", "i", "()I", "m", "(I)V", "fillType", CampaignEx.JSON_KEY_AD_K, "()Z", "isConvex$annotations", "isConvex", "isEmpty", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class AndroidPath implements Path {

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Path internalPath;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private RectF rectF;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private float[] radii;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private Matrix mMatrix;

    public AndroidPath(Path path) {
        this.internalPath = path;
    }

    public /* synthetic */ AndroidPath(Path path, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new Path() : path);
    }

    /* JADX INFO: renamed from: s */
    private final void m17655s(Rect rect) {
        if (Float.isNaN(rect.m17496o()) || Float.isNaN(rect.m17499r()) || Float.isNaN(rect.m17497p()) || Float.isNaN(rect.m17490i())) {
            AndroidPath_androidKt.m17689d("Invalid rectangle, make sure no value is NaN");
        }
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: a */
    public void mo17656a(float x2, float y2) {
        this.internalPath.moveTo(x2, y2);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: b */
    public void mo17657b(float x2, float y2) {
        this.internalPath.lineTo(x2, y2);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: c */
    public void mo17658c(float x2, float y2, float x3, float y3, float x4, float y4) {
        this.internalPath.cubicTo(x2, y2, x3, y3, x4, y4);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    public void close() {
        this.internalPath.close();
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: d */
    public void mo17659d(float dx, float dy) {
        this.internalPath.rMoveTo(dx, dy);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: e */
    public void mo17660e(float dx1, float dy1, float dx2, float dy2, float dx3, float dy3) {
        this.internalPath.rCubicTo(dx1, dy1, dx2, dy2, dx3, dy3);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: f */
    public void mo17661f(Rect rect, Path.Direction direction) {
        m17655s(rect);
        if (this.rectF == null) {
            this.rectF = new RectF();
        }
        RectF rectF = this.rectF;
        Intrinsics.m151741g(rectF);
        rectF.set(rect.m17496o(), rect.m17499r(), rect.m17497p(), rect.m17490i());
        Path path = this.internalPath;
        RectF rectF2 = this.rectF;
        Intrinsics.m151741g(rectF2);
        path.addRect(rectF2, AndroidPath_androidKt.m17690e(direction));
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: g */
    public void mo17662g(long offset) {
        Matrix matrix = this.mMatrix;
        if (matrix == null) {
            this.mMatrix = new Matrix();
        } else {
            Intrinsics.m151741g(matrix);
            matrix.reset();
        }
        Matrix matrix2 = this.mMatrix;
        Intrinsics.m151741g(matrix2);
        matrix2.setTranslate(Offset.m17462m(offset), Offset.m17463n(offset));
        Path path = this.internalPath;
        Matrix matrix3 = this.mMatrix;
        Intrinsics.m151741g(matrix3);
        path.transform(matrix3);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    public Rect getBounds() {
        if (this.rectF == null) {
            this.rectF = new RectF();
        }
        RectF rectF = this.rectF;
        Intrinsics.m151741g(rectF);
        this.internalPath.computeBounds(rectF, true);
        return new Rect(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: h */
    public void mo17663h(float dx1, float dy1, float dx2, float dy2) {
        this.internalPath.rQuadTo(dx1, dy1, dx2, dy2);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: i */
    public int mo17664i() {
        return this.internalPath.getFillType() == Path.FillType.EVEN_ODD ? PathFillType.INSTANCE.m18049a() : PathFillType.INSTANCE.m18050b();
    }

    @Override // androidx.compose.p005ui.graphics.Path
    public boolean isEmpty() {
        return this.internalPath.isEmpty();
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: j */
    public void mo17665j(Path path, long offset) {
        Path path2 = this.internalPath;
        if (!(path instanceof AndroidPath)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        path2.addPath(((AndroidPath) path).getInternalPath(), Offset.m17462m(offset), Offset.m17463n(offset));
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: k */
    public boolean mo17666k() {
        return this.internalPath.isConvex();
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: l */
    public /* synthetic */ PathIterator mo17667l(PathIterator.ConicEvaluation conicEvaluation, float f3) {
        return AbstractC1568q2.m18759a(this, conicEvaluation, f3);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: m */
    public void mo17668m(int i3) {
        this.internalPath.setFillType(PathFillType.m18045f(i3, PathFillType.INSTANCE.m18049a()) ? Path.FillType.EVEN_ODD : Path.FillType.WINDING);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: n */
    public void mo17669n(float x2, float y2, float x3, float y3) {
        this.internalPath.quadTo(x2, y2, x3, y3);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: o */
    public boolean mo17670o(Path path1, Path path2, int operation) {
        Path.Op op;
        PathOperation.Companion companion = PathOperation.INSTANCE;
        if (PathOperation.m18058g(operation, companion.m18062a())) {
            op = Path.Op.DIFFERENCE;
        } else if (PathOperation.m18058g(operation, companion.m18063b())) {
            op = Path.Op.INTERSECT;
        } else if (PathOperation.m18058g(operation, companion.m18064c())) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = PathOperation.m18058g(operation, companion.m18065d()) ? Path.Op.UNION : Path.Op.XOR;
        }
        Path path = this.internalPath;
        if (!(path1 instanceof AndroidPath)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path internalPath = ((AndroidPath) path1).getInternalPath();
        if (path2 instanceof AndroidPath) {
            return path.op(internalPath, ((AndroidPath) path2).getInternalPath(), op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: p */
    public void mo17671p(float dx, float dy) {
        this.internalPath.rLineTo(dx, dy);
    }

    @Override // androidx.compose.p005ui.graphics.Path
    /* JADX INFO: renamed from: q */
    public void mo17672q(RoundRect roundRect, Path.Direction direction) {
        if (this.rectF == null) {
            this.rectF = new RectF();
        }
        RectF rectF = this.rectF;
        Intrinsics.m151741g(rectF);
        rectF.set(roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.LEFT java.lang.String(), roundRect.getTop(), roundRect.getCom.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.RIGHT java.lang.String(), roundRect.getBottom());
        if (this.radii == null) {
            this.radii = new float[8];
        }
        float[] fArr = this.radii;
        Intrinsics.m151741g(fArr);
        fArr[0] = CornerRadius.m17428e(roundRect.getTopLeftCornerRadius());
        fArr[1] = CornerRadius.m17429f(roundRect.getTopLeftCornerRadius());
        fArr[2] = CornerRadius.m17428e(roundRect.getTopRightCornerRadius());
        fArr[3] = CornerRadius.m17429f(roundRect.getTopRightCornerRadius());
        fArr[4] = CornerRadius.m17428e(roundRect.getBottomRightCornerRadius());
        fArr[5] = CornerRadius.m17429f(roundRect.getBottomRightCornerRadius());
        fArr[6] = CornerRadius.m17428e(roundRect.getBottomLeftCornerRadius());
        fArr[7] = CornerRadius.m17429f(roundRect.getBottomLeftCornerRadius());
        Path path = this.internalPath;
        RectF rectF2 = this.rectF;
        Intrinsics.m151741g(rectF2);
        float[] fArr2 = this.radii;
        Intrinsics.m151741g(fArr2);
        path.addRoundRect(rectF2, fArr2, AndroidPath_androidKt.m17690e(direction));
    }

    /* JADX INFO: renamed from: r, reason: from getter */
    public final Path getInternalPath() {
        return this.internalPath;
    }

    @Override // androidx.compose.p005ui.graphics.Path
    public void reset() {
        this.internalPath.reset();
    }

    @Override // androidx.compose.p005ui.graphics.Path
    public void rewind() {
        this.internalPath.rewind();
    }
}
