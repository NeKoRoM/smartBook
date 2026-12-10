package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.TapGestureDetectorKt", m151441f = "TapGestureDetector.kt", m151442l = {279}, m151443m = "awaitFirstDown")
final class TapGestureDetectorKt$awaitFirstDown$2 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6892l;

    /* JADX INFO: renamed from: m */
    Object f6893m;

    /* JADX INFO: renamed from: n */
    boolean f6894n;

    /* JADX INFO: renamed from: o */
    /* synthetic */ Object f6895o;

    /* JADX INFO: renamed from: p */
    int f6896p;

    TapGestureDetectorKt$awaitFirstDown$2(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6895o = obj;
        this.f6896p |= Integer.MIN_VALUE;
        return TapGestureDetectorKt.m4800d(null, false, null, this);
    }
}
