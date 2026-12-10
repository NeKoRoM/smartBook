package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m151441f = "SelectionGestures.kt", m151442l = {158, 181}, m151443m = "mouseSelection")
final class SelectionGesturesKt$mouseSelection$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11640l;

    /* JADX INFO: renamed from: m */
    Object f11641m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f11642n;

    /* JADX INFO: renamed from: o */
    int f11643o;

    SelectionGesturesKt$mouseSelection$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11642n = obj;
        this.f11643o |= Integer.MIN_VALUE;
        return SelectionGesturesKt.m8723k(null, null, null, null, this);
    }
}
