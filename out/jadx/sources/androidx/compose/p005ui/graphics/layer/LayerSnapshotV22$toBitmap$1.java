package androidx.compose.p005ui.graphics.layer;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.ui.graphics.layer.LayerSnapshotV22", m151441f = "LayerSnapshot.android.kt", m151442l = {231}, m151443m = "toBitmap")
final class LayerSnapshotV22$toBitmap$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f27034l;

    /* JADX INFO: renamed from: m */
    Object f27035m;

    /* JADX INFO: renamed from: n */
    Object f27036n;

    /* JADX INFO: renamed from: o */
    Object f27037o;

    /* JADX INFO: renamed from: p */
    Object f27038p;

    /* JADX INFO: renamed from: q */
    /* synthetic */ Object f27039q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ LayerSnapshotV22 f27040r;

    /* JADX INFO: renamed from: s */
    int f27041s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    LayerSnapshotV22$toBitmap$1(LayerSnapshotV22 layerSnapshotV22, Continuation continuation) {
        super(continuation);
        this.f27040r = layerSnapshotV22;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f27039q = obj;
        this.f27041s |= Integer.MIN_VALUE;
        return this.f27040r.mo18668a(null, this);
    }
}
