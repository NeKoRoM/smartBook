package androidx.compose.p005ui.graphics.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.media.Image;
import android.media.ImageReader;
import android.os.Looper;
import android.view.Surface;
import androidx.annotation.RequiresApi;
import androidx.compose.p005ui.graphics.AndroidCanvas_androidKt;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.unit.IntSize;
import androidx.core.os.HandlerCompat;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jdk7.AutoCloseableKt;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;

/* JADX INFO: loaded from: classes4.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0096@¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/LayerSnapshotV22;", "Landroidx/compose/ui/graphics/layer/LayerSnapshotImpl;", "<init>", "()V", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "graphicsLayer", "Landroid/graphics/Bitmap;", "a", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayerSnapshotV22 implements LayerSnapshotImpl {

    /* JADX INFO: renamed from: a */
    public static final LayerSnapshotV22 f27033a = new LayerSnapshotV22();

    private LayerSnapshotV22() {
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // androidx.compose.p005ui.graphics.layer.LayerSnapshotImpl
    /* JADX INFO: renamed from: a */
    public Object mo18668a(GraphicsLayer graphicsLayer, Continuation continuation) throws Exception {
        LayerSnapshotV22$toBitmap$1 layerSnapshotV22$toBitmap$1;
        AutoCloseable autoCloseable;
        if (continuation instanceof LayerSnapshotV22$toBitmap$1) {
            layerSnapshotV22$toBitmap$1 = (LayerSnapshotV22$toBitmap$1) continuation;
            int i3 = layerSnapshotV22$toBitmap$1.f27041s;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                layerSnapshotV22$toBitmap$1.f27041s = i3 - Integer.MIN_VALUE;
            } else {
                layerSnapshotV22$toBitmap$1 = new LayerSnapshotV22$toBitmap$1(this, continuation);
            }
        } else {
            layerSnapshotV22$toBitmap$1 = new LayerSnapshotV22$toBitmap$1(this, continuation);
        }
        Object objM158345v = layerSnapshotV22$toBitmap$1.f27039q;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = layerSnapshotV22$toBitmap$1.f27041s;
        if (i4 == 0) {
            ResultKt.m150695b(objM158345v);
            long size = graphicsLayer.getSize();
            Looper looperMyLooper = Looper.myLooper();
            if (looperMyLooper == null) {
                looperMyLooper = Looper.getMainLooper();
            }
            ImageReader imageReaderNewInstance = ImageReader.newInstance(IntSize.m23637g(size), IntSize.m23636f(size), 1, 1);
            try {
                layerSnapshotV22$toBitmap$1.f27034l = graphicsLayer;
                layerSnapshotV22$toBitmap$1.f27035m = looperMyLooper;
                layerSnapshotV22$toBitmap$1.f27036n = imageReaderNewInstance;
                layerSnapshotV22$toBitmap$1.f27037o = imageReaderNewInstance;
                layerSnapshotV22$toBitmap$1.f27038p = layerSnapshotV22$toBitmap$1;
                layerSnapshotV22$toBitmap$1.f27041s = 1;
                final CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt.m151429c(layerSnapshotV22$toBitmap$1), 1);
                cancellableContinuationImpl.m158328C();
                imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.compose.ui.graphics.layer.LayerSnapshotV22$toBitmap$2$image$1$1
                    @Override // android.media.ImageReader.OnImageAvailableListener
                    public final void onImageAvailable(ImageReader imageReader) {
                        CancellableContinuation cancellableContinuation = cancellableContinuationImpl;
                        Result.Companion companion = Result.INSTANCE;
                        cancellableContinuation.resumeWith(Result.m150685b(imageReader.acquireLatestImage()));
                    }
                }, HandlerCompat.m27433a(looperMyLooper));
                Surface surface = imageReaderNewInstance.getSurface();
                Canvas canvasM18684b = SurfaceUtils.f27054a.m18684b(surface);
                try {
                    canvasM18684b.drawColor(ColorKt.m17856j(Color.INSTANCE.m17837a()), PorterDuff.Mode.CLEAR);
                    graphicsLayer.m18579e(AndroidCanvas_androidKt.m17578b(canvasM18684b), null);
                    surface.unlockCanvasAndPost(canvasM18684b);
                    objM158345v = cancellableContinuationImpl.m158345v();
                    if (objM158345v == IntrinsicsKt.m151432f()) {
                        DebugProbesKt.m151451c(layerSnapshotV22$toBitmap$1);
                    }
                    if (objM158345v == objF) {
                        return objF;
                    }
                    autoCloseable = imageReaderNewInstance;
                } catch (Throwable th) {
                    surface.unlockCanvasAndPost(canvasM18684b);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                autoCloseable = imageReaderNewInstance;
                throw th;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            autoCloseable = (AutoCloseable) layerSnapshotV22$toBitmap$1.f27036n;
            try {
                ResultKt.m150695b(objM158345v);
            } catch (Throwable th3) {
                th = th3;
                try {
                    throw th;
                } catch (Throwable th4) {
                    AutoCloseableKt.m151688a(autoCloseable, th);
                    throw th4;
                }
            }
        }
        Bitmap bitmapM18670b = LayerSnapshot_androidKt.m18670b((Image) objM158345v);
        AutoCloseableKt.m151688a(autoCloseable, null);
        return bitmapM18670b;
    }
}
