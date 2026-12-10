package androidx.compose.p005ui.graphics.layer;

import android.graphics.Canvas;
import android.media.Image;
import android.media.ImageReader;
import android.os.Build;
import android.os.Handler;
import android.view.Surface;
import androidx.collection.MutableObjectList;
import androidx.collection.MutableScatterSet;
import androidx.collection.ScatterSet;
import androidx.compose.p005ui.graphics.AndroidCanvas;
import androidx.compose.p005ui.graphics.CanvasHolder;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001%J\u001d\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\u0005¢\u0006\u0004\b\r\u0010\fR\u0017\u0010\u0013\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0015R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001e\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001fR\u0016\u0010#\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\"¨\u0006&"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/LayerManager;", "", "Landroidx/collection/ScatterSet;", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layers", "", "c", "(Landroidx/collection/ScatterSet;)V", "layer", "e", "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()V", "f", "Landroidx/compose/ui/graphics/CanvasHolder;", "a", "Landroidx/compose/ui/graphics/CanvasHolder;", "getCanvasHolder", "()Landroidx/compose/ui/graphics/CanvasHolder;", "canvasHolder", "Landroidx/collection/MutableScatterSet;", "Landroidx/collection/MutableScatterSet;", "layerSet", "Landroid/media/ImageReader;", "Landroid/media/ImageReader;", "imageReader", "Landroid/os/Handler;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroid/os/Handler;", "handler", "Landroidx/collection/MutableObjectList;", "Landroidx/collection/MutableObjectList;", "postponedReleaseRequests", "", "Z", "persistenceIterationInProgress", "g", "Companion", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayerManager {

    /* JADX INFO: renamed from: h */
    private static final boolean f27025h;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CanvasHolder canvasHolder;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final MutableScatterSet layerSet;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private ImageReader imageReader;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private MutableObjectList postponedReleaseRequests;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private boolean persistenceIterationInProgress;

    static {
        String lowerCase = Build.FINGERPRINT.toLowerCase(Locale.ROOT);
        Intrinsics.m151743i(lowerCase, "this as java.lang.String).toLowerCase(Locale.ROOT)");
        f27025h = Intrinsics.m151739e(lowerCase, "robolectric");
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0096 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:24:0x0098 A[LOOP:0: B:14:0x005c->B:24:0x0098, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:36:0x009c A[EDGE_INSN: B:36:0x009c->B:25:0x009c BREAK  A[LOOP:0: B:14:0x005c->B:24:0x0098], SYNTHETIC] */
    /* JADX INFO: renamed from: c */
    private final void m18663c(ScatterSet layers) {
        if (Build.VERSION.SDK_INT < 23 || !layers.m2618f() || f27025h) {
            return;
        }
        ImageReader imageReaderNewInstance = this.imageReader;
        if (imageReaderNewInstance == null) {
            imageReaderNewInstance = ImageReader.newInstance(1, 1, 1, 3);
            imageReaderNewInstance.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: androidx.compose.ui.graphics.layer.y
                @Override // android.media.ImageReader.OnImageAvailableListener
                public final void onImageAvailable(ImageReader imageReader) {
                    LayerManager.m18664d(imageReader);
                }
            }, this.handler);
            this.imageReader = imageReaderNewInstance;
        }
        Surface surface = imageReaderNewInstance.getSurface();
        Canvas canvasM18671a = LockHardwareCanvasHelper.f27045a.m18671a(surface);
        this.persistenceIterationInProgress = true;
        CanvasHolder canvasHolder = this.canvasHolder;
        Canvas internalCanvas = canvasHolder.getAndroidCanvas().getInternalCanvas();
        canvasHolder.getAndroidCanvas().m17576z(canvasM18671a);
        AndroidCanvas androidCanvas = canvasHolder.getAndroidCanvas();
        canvasM18671a.save();
        canvasM18671a.clipRect(0, 0, 1, 1);
        Object[] objArr = layers.elements;
        long[] jArr = layers.com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode.TAG_METADATA java.lang.String;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j3 = jArr[i3];
                if ((((~j3) << 7) & j3 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i3 != length) {
                        break;
                        break;
                    }
                    i3++;
                } else {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((j3 & 255) < 128) {
                            ((GraphicsLayer) objArr[(i3 << 3) + i5]).m18580f(androidCanvas);
                        }
                        j3 >>= 8;
                    }
                    if (i4 != 8) {
                        break;
                    } else if (i3 != length) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        canvasM18671a.restore();
        canvasHolder.getAndroidCanvas().m17576z(internalCanvas);
        this.persistenceIterationInProgress = false;
        MutableObjectList mutableObjectList = this.postponedReleaseRequests;
        if (mutableObjectList != null && mutableObjectList.m2574g()) {
            Object[] objArr2 = mutableObjectList.content;
            int i6 = mutableObjectList._size;
            for (int i7 = 0; i7 < i6; i7++) {
                m18666e((GraphicsLayer) objArr2[i7]);
            }
            mutableObjectList.m2482o();
        }
        surface.unlockCanvasAndPost(canvasM18671a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final void m18664d(ImageReader imageReader) {
        Image imageAcquireLatestImage;
        if (imageReader == null || (imageAcquireLatestImage = imageReader.acquireLatestImage()) == null) {
            return;
        }
        imageAcquireLatestImage.close();
    }

    /* JADX INFO: renamed from: b */
    public final void m18665b() {
        ImageReader imageReader = this.imageReader;
        if (imageReader != null) {
            imageReader.close();
        }
        this.imageReader = null;
    }

    /* JADX INFO: renamed from: e */
    public final void m18666e(GraphicsLayer layer) {
        if (!this.persistenceIterationInProgress) {
            if (this.layerSet.m2546y(layer)) {
                layer.m18578d();
            }
        } else {
            MutableObjectList mutableObjectList = this.postponedReleaseRequests;
            if (mutableObjectList == null) {
                mutableObjectList = new MutableObjectList(0, 1, null);
                this.postponedReleaseRequests = mutableObjectList;
            }
            mutableObjectList.m2479l(layer);
        }
    }

    /* JADX INFO: renamed from: f */
    public final void m18667f() {
        m18665b();
        m18663c(this.layerSet);
    }
}
