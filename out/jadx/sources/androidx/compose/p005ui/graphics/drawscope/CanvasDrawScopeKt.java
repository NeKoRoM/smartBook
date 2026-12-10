package androidx.compose.p005ui.graphics.drawscope;

import androidx.compose.p005ui.geometry.Offset;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.InlineClassHelperKt;
import androidx.compose.p005ui.graphics.Path;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawContext;", "Landroidx/compose/ui/graphics/drawscope/DrawTransform;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/drawscope/DrawContext;)Landroidx/compose/ui/graphics/drawscope/DrawTransform;", "ui-graphics_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class CanvasDrawScopeKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final DrawTransform m18448b(final DrawContext drawContext) {
        return new DrawTransform() { // from class: androidx.compose.ui.graphics.drawscope.CanvasDrawScopeKt$asDrawTransform$1
            @Override // androidx.compose.p005ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: a */
            public void mo18449a(float left, float top, float right, float bottom, int clipOp) {
                drawContext.mo18442e().mo17553a(left, top, right, bottom, clipOp);
            }

            @Override // androidx.compose.p005ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: b */
            public void mo18450b(float left, float top) {
                drawContext.mo18442e().mo17554b(left, top);
            }

            @Override // androidx.compose.p005ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: c */
            public void mo18451c(float[] matrix) {
                drawContext.mo18442e().mo17571t(matrix);
            }

            @Override // androidx.compose.p005ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: d */
            public void mo18452d(Path path, int clipOp) {
                drawContext.mo18442e().mo17555d(path, clipOp);
            }

            @Override // androidx.compose.p005ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: e */
            public void mo18453e(float scaleX, float scaleY, long pivot) {
                Canvas canvasMo18442e = drawContext.mo18442e();
                canvasMo18442e.mo17554b(Offset.m17462m(pivot), Offset.m17463n(pivot));
                canvasMo18442e.mo17564m(scaleX, scaleY);
                canvasMo18442e.mo17554b(-Offset.m17462m(pivot), -Offset.m17463n(pivot));
            }

            @Override // androidx.compose.p005ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: f */
            public void mo18454f(float degrees, long pivot) {
                Canvas canvasMo18442e = drawContext.mo18442e();
                canvasMo18442e.mo17554b(Offset.m17462m(pivot), Offset.m17463n(pivot));
                canvasMo18442e.mo17570s(degrees);
                canvasMo18442e.mo17554b(-Offset.m17462m(pivot), -Offset.m17463n(pivot));
            }

            @Override // androidx.compose.p005ui.graphics.drawscope.DrawTransform
            /* JADX INFO: renamed from: g */
            public void mo18455g(float left, float top, float right, float bottom) {
                Canvas canvasMo18442e = drawContext.mo18442e();
                DrawContext drawContext2 = drawContext;
                long jM17544a = SizeKt.m17544a(Size.m17537i(m18456h()) - (right + left), Size.m17535g(m18456h()) - (bottom + top));
                if (!(Size.m17537i(jM17544a) >= 0.0f && Size.m17535g(jM17544a) >= 0.0f)) {
                    InlineClassHelperKt.m17960a("Width and height must be greater than or equal to zero");
                }
                drawContext2.mo18443f(jM17544a);
                canvasMo18442e.mo17554b(left, top);
            }

            /* JADX INFO: renamed from: h */
            public long m18456h() {
                return drawContext.mo18439b();
            }
        };
    }
}
