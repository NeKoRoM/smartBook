package androidx.compose.p005ui.graphics.layer;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.graphics.layer.GraphicsLayer", m151441f = "AndroidGraphicsLayer.android.kt", m151442l = {847}, m151443m = "toImageBitmap")
final class GraphicsLayer$toImageBitmap$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f26917l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ GraphicsLayer f26918m;

    /* JADX INFO: renamed from: n */
    int f26919n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GraphicsLayer$toImageBitmap$1(GraphicsLayer graphicsLayer, Continuation continuation) {
        super(continuation);
        this.f26918m = graphicsLayer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f26917l = obj;
        this.f26919n |= Integer.MIN_VALUE;
        return this.f26918m.m18577c0(this);
    }
}
