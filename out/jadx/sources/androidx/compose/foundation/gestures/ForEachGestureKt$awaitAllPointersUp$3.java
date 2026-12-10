package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ForEachGestureKt", m151441f = "ForEachGesture.kt", m151442l = {86}, m151443m = "awaitAllPointersUp")
final class ForEachGestureKt$awaitAllPointersUp$3 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6727l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6728m;

    /* JADX INFO: renamed from: n */
    int f6729n;

    ForEachGestureKt$awaitAllPointersUp$3(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6728m = obj;
        this.f6729n |= Integer.MIN_VALUE;
        return ForEachGestureKt.m4698b(null, this);
    }
}
