package androidx.compose.p005ui.graphics.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.unit.IntSize;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/LayerSnapshotV21;", "Landroidx/compose/ui/graphics/layer/LayerSnapshotImpl;", "<init>", "()V", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "graphicsLayer", "Landroid/graphics/Bitmap;", "a", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class LayerSnapshotV21 implements LayerSnapshotImpl {

    /* JADX INFO: renamed from: a */
    public static final LayerSnapshotV21 f27032a = new LayerSnapshotV21();

    private LayerSnapshotV21() {
    }

    @Override // androidx.compose.p005ui.graphics.layer.LayerSnapshotImpl
    /* JADX INFO: renamed from: a */
    public Object mo18668a(GraphicsLayer graphicsLayer, Continuation continuation) {
        long size = graphicsLayer.getSize();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(IntSize.m23637g(size), IntSize.m23636f(size), Bitmap.Config.ARGB_8888);
        graphicsLayer.m18579e(AndroidCanvas_androidKt.m17578b(new Canvas(bitmapCreateBitmap)), null);
        return bitmapCreateBitmap;
    }
}
