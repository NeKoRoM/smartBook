package androidx.compose.p005ui.draw;

import androidx.collection.MutableObjectList;
import androidx.collection.ObjectListKt;
import androidx.compose.p005ui.graphics.GraphicsContext;
import androidx.compose.p005ui.graphics.layer.GraphicsLayer;
import androidx.compose.p005ui.internal.InlineClassHelperKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\u0003R\u001e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\rR.\u0010\u0015\u001a\u0004\u0018\u00010\u00012\b\u0010\u000f\u001a\u0004\u0018\u00010\u00018\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\t\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0016"}, m150671d2 = {"Landroidx/compose/ui/draw/ScopedGraphicsContext;", "Landroidx/compose/ui/graphics/GraphicsContext;", "<init>", "()V", "Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "a", "()Landroidx/compose/ui/graphics/layer/GraphicsLayer;", "layer", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/ui/graphics/layer/GraphicsLayer;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Landroidx/collection/MutableObjectList;", "Landroidx/collection/MutableObjectList;", "allocatedGraphicsLayers", "value", "Landroidx/compose/ui/graphics/GraphicsContext;", "c", "()Landroidx/compose/ui/graphics/GraphicsContext;", "e", "(Landroidx/compose/ui/graphics/GraphicsContext;)V", "graphicsContext", "ui_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class ScopedGraphicsContext implements GraphicsContext {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private MutableObjectList allocatedGraphicsLayers;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private GraphicsContext graphicsContext;

    @Override // androidx.compose.p005ui.graphics.GraphicsContext
    /* JADX INFO: renamed from: a */
    public GraphicsLayer mo17168a() {
        GraphicsContext graphicsContext = this.graphicsContext;
        if (!(graphicsContext != null)) {
            InlineClassHelperKt.m19569b("GraphicsContext not provided");
        }
        GraphicsLayer graphicsLayerMo17168a = graphicsContext.mo17168a();
        MutableObjectList mutableObjectList = this.allocatedGraphicsLayers;
        if (mutableObjectList == null) {
            this.allocatedGraphicsLayers = ObjectListKt.m2583f(graphicsLayerMo17168a);
        } else {
            mutableObjectList.m2479l(graphicsLayerMo17168a);
        }
        return graphicsLayerMo17168a;
    }

    @Override // androidx.compose.p005ui.graphics.GraphicsContext
    /* JADX INFO: renamed from: b */
    public void mo17169b(GraphicsLayer layer) {
        GraphicsContext graphicsContext = this.graphicsContext;
        if (graphicsContext != null) {
            graphicsContext.mo17169b(layer);
        }
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final GraphicsContext getGraphicsContext() {
        return this.graphicsContext;
    }

    /* JADX INFO: renamed from: d */
    public final void m17171d() {
        MutableObjectList mutableObjectList = this.allocatedGraphicsLayers;
        if (mutableObjectList != null) {
            Object[] objArr = mutableObjectList.content;
            int i3 = mutableObjectList._size;
            for (int i4 = 0; i4 < i3; i4++) {
                mo17169b((GraphicsLayer) objArr[i4]);
            }
            mutableObjectList.m2482o();
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m17172e(GraphicsContext graphicsContext) {
        m17171d();
        this.graphicsContext = graphicsContext;
    }
}
