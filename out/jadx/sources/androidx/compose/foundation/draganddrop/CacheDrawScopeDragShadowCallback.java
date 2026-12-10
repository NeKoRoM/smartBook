package androidx.compose.foundation.draganddrop;

import android.graphics.Picture;
import androidx.compose.foundation.ExperimentalFoundationApi;
import androidx.compose.p005ui.draw.CacheDrawScope;
import androidx.compose.p005ui.draw.DrawResult;
import androidx.compose.p005ui.geometry.Size;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.Canvas;
import androidx.compose.p005ui.graphics.drawscope.ContentDrawScope;
import androidx.compose.p005ui.graphics.drawscope.DrawContext;
import androidx.compose.p005ui.graphics.drawscope.DrawScope;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.unit.Density;
import androidx.compose.p005ui.unit.LayoutDirection;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes.dex */
@ExperimentalFoundationApi
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0015\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Landroidx/compose/foundation/draganddrop/CacheDrawScopeDragShadowCallback;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/drawscope/DrawScope;", "drawScope", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/drawscope/DrawScope;)V", "Landroidx/compose/ui/draw/CacheDrawScope;", "scope", "Landroidx/compose/ui/draw/DrawResult;", "a", "(Landroidx/compose/ui/draw/CacheDrawScope;)Landroidx/compose/ui/draw/DrawResult;", "Landroid/graphics/Picture;", "Landroid/graphics/Picture;", "cachedPicture", "foundation_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class CacheDrawScopeDragShadowCallback {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private Picture cachedPicture;

    /* JADX INFO: renamed from: a */
    public final DrawResult m4371a(CacheDrawScope scope) {
        final Picture picture = new Picture();
        this.cachedPicture = picture;
        final int iM17537i = (int) Size.m17537i(scope.m17120b());
        final int iM17535g = (int) Size.m17535g(scope.m17120b());
        return scope.m17124q(new Function1<ContentDrawScope, Unit>() { // from class: androidx.compose.foundation.draganddrop.CacheDrawScopeDragShadowCallback$cachePicture$1$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX INFO: renamed from: b */
            public final void m4373b(ContentDrawScope contentDrawScope) {
                Canvas canvasM17578b = AndroidCanvas_androidKt.m17578b(picture.beginRecording(iM17537i, iM17535g));
                LayoutDirection layoutDirection = contentDrawScope.getLayoutDirection();
                long jMo18415b = contentDrawScope.mo18415b();
                Density density = contentDrawScope.getDrawContext().getDensity();
                LayoutDirection layoutDirection2 = contentDrawScope.getDrawContext().getLayoutDirection();
                Canvas canvasMo18442e = contentDrawScope.getDrawContext().mo18442e();
                long jMo18439b = contentDrawScope.getDrawContext().mo18439b();
                GraphicsLayer graphicsLayer = contentDrawScope.getDrawContext().getGraphicsLayer();
                DrawContext drawContext = contentDrawScope.getDrawContext();
                drawContext.mo18440c(contentDrawScope);
                drawContext.mo18438a(layoutDirection);
                drawContext.mo18446i(canvasM17578b);
                drawContext.mo18443f(jMo18415b);
                drawContext.mo18445h(null);
                canvasM17578b.mo17556e();
                try {
                    contentDrawScope.mo18457J0();
                    canvasM17578b.mo17567p();
                    DrawContext drawContext2 = contentDrawScope.getDrawContext();
                    drawContext2.mo18440c(density);
                    drawContext2.mo18438a(layoutDirection2);
                    drawContext2.mo18446i(canvasMo18442e);
                    drawContext2.mo18443f(jMo18439b);
                    drawContext2.mo18445h(graphicsLayer);
                    picture.endRecording();
                    AndroidCanvas_androidKt.m17580d(contentDrawScope.getDrawContext().mo18442e()).drawPicture(picture);
                } catch (Throwable th) {
                    canvasM17578b.mo17567p();
                    DrawContext drawContext3 = contentDrawScope.getDrawContext();
                    drawContext3.mo18440c(density);
                    drawContext3.mo18438a(layoutDirection2);
                    drawContext3.mo18446i(canvasMo18442e);
                    drawContext3.mo18443f(jMo18439b);
                    drawContext3.mo18445h(graphicsLayer);
                    throw th;
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m4373b((ContentDrawScope) obj);
                return Unit.f175455a;
            }
        });
    }

    /* JADX INFO: renamed from: b */
    public final void m4372b(DrawScope drawScope) {
        Picture picture = this.cachedPicture;
        if (picture == null) {
            throw new IllegalArgumentException("No cached drag shadow. Check if Modifier.cacheDragShadow(painter) was called.");
        }
        AndroidCanvas_androidKt.m17580d(drawScope.getDrawContext().mo18442e()).drawPicture(picture);
    }
}
