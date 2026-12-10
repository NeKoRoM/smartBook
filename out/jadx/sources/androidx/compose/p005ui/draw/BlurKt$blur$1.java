package androidx.compose.p005ui.draw;

import androidx.compose.p005ui.graphics.GraphicsLayerScope;
import androidx.compose.p005ui.graphics.RectangleShapeKt;
import androidx.compose.p005ui.graphics.RenderEffectKt;
import androidx.compose.p005ui.graphics.Shape;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m150671d2 = {"Landroidx/compose/ui/graphics/GraphicsLayerScope;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/GraphicsLayerScope;)V"}, m150672k = 3, m150673mv = {1, 8, 0})
final class BlurKt$blur$1 extends Lambda implements Function1<GraphicsLayerScope, Unit> {

    /* JADX INFO: renamed from: g */
    final /* synthetic */ float f26179g;

    /* JADX INFO: renamed from: h */
    final /* synthetic */ float f26180h;

    /* JADX INFO: renamed from: i */
    final /* synthetic */ int f26181i;

    /* JADX INFO: renamed from: j */
    final /* synthetic */ Shape f26182j;

    /* JADX INFO: renamed from: k */
    final /* synthetic */ boolean f26183k;

    /* JADX INFO: renamed from: b */
    public final void m17107b(GraphicsLayerScope graphicsLayerScope) {
        float fMo4383D1 = graphicsLayerScope.mo4383D1(this.f26179g);
        float fMo4383D2 = graphicsLayerScope.mo4383D1(this.f26180h);
        graphicsLayerScope.mo17932j((fMo4383D1 <= 0.0f || fMo4383D2 <= 0.0f) ? null : RenderEffectKt.m18092a(fMo4383D1, fMo4383D2, this.f26181i));
        Shape shapeM18089a = this.f26182j;
        if (shapeM18089a == null) {
            shapeM18089a = RectangleShapeKt.m18089a();
        }
        graphicsLayerScope.mo17914B0(shapeM18089a);
        graphicsLayerScope.mo17937s(this.f26183k);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        m17107b((GraphicsLayerScope) obj);
        return Unit.f175455a;
    }
}
