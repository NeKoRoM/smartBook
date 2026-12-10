package androidx.compose.foundation.text.selection;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.selection.SelectionGesturesKt", m151441f = "SelectionGestures.kt", m151442l = {425}, m151443m = "awaitDown")
final class SelectionGesturesKt$awaitDown$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11637l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f11638m;

    /* JADX INFO: renamed from: n */
    int f11639n;

    SelectionGesturesKt$awaitDown$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11638m = obj;
        this.f11639n |= Integer.MIN_VALUE;
        return SelectionGesturesKt.m8720h(null, this);
    }
}
