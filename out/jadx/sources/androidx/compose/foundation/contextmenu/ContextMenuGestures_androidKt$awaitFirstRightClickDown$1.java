package androidx.compose.foundation.contextmenu;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.contextmenu.ContextMenuGestures_androidKt", m151441f = "ContextMenuGestures.android.kt", m151442l = {66}, m151443m = "awaitFirstRightClickDown")
final class ContextMenuGestures_androidKt$awaitFirstRightClickDown$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6099l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6100m;

    /* JADX INFO: renamed from: n */
    int f6101n;

    ContextMenuGestures_androidKt$awaitFirstRightClickDown$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6100m = obj;
        this.f6101n |= Integer.MIN_VALUE;
        return ContextMenuGestures_androidKt.m4320b(null, this);
    }
}
