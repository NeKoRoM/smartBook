package androidx.compose.p005ui.draw;

import androidx.compose.p005ui.geometry.SizeKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.IntSize;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/compose/ui/graphics/drawscope/DrawScope;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
@SourceDebugExtension
final class CacheDrawScope$record$1 extends Lambda implements Function1<DrawScope, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ CacheDrawScope f26200g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ Density f26201h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ LayoutDirection f26202i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ long f26203j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ Function1 f26204k;

    /* JADX INFO: renamed from: b */
    public final void m17130b(DrawScope drawScope) {
        ContentDrawScope contentDrawScope = this.f26200g.getContentDrawScope();
        Intrinsics.m151741g(contentDrawScope);
        Density density = this.f26201h;
        LayoutDirection layoutDirection = this.f26202i;
        long j3 = this.f26203j;
        Function1 function1 = this.f26204k;
        Canvas canvasMo18442e = drawScope.getDrawContext().mo18442e();
        long jM17544a = SizeKt.m17544a(IntSize.m23637g(j3), IntSize.m23636f(j3));
        Density density2 = contentDrawScope.getDrawContext().getDensity();
        LayoutDirection layoutDirection2 = contentDrawScope.getDrawContext().getLayoutDirection();
        Canvas canvasMo18442e2 = contentDrawScope.getDrawContext().mo18442e();
        long jMo18439b = contentDrawScope.getDrawContext().mo18439b();
        GraphicsLayer graphicsLayer = contentDrawScope.getDrawContext().getGraphicsLayer();
        DrawContext drawContext = contentDrawScope.getDrawContext();
        drawContext.mo18440c(density);
        drawContext.mo18438a(layoutDirection);
        drawContext.mo18446i(canvasMo18442e);
        drawContext.mo18443f(jM17544a);
        drawContext.mo18445h(null);
        canvasMo18442e.mo17556e();
        try {
            function1.invoke(contentDrawScope);
        } finally {
            canvasMo18442e.mo17567p();
            DrawContext drawContext2 = contentDrawScope.getDrawContext();
            drawContext2.mo18440c(density2);
            drawContext2.mo18438a(layoutDirection2);
            drawContext2.mo18446i(canvasMo18442e2);
            drawContext2.mo18443f(jMo18439b);
            drawContext2.mo18445h(graphicsLayer);
        }
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m17130b((DrawScope) obj);
        return Unit.f175455a;
    }
}
