package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollableKt", m151441f = "Scrollable.kt", m151442l = {966}, m151443m = "semanticsScrollBy-d-4ec7I")
final class ScrollableKt$semanticsScrollBy$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6794l;

    /* JADX INFO: renamed from: m */
    Object f6795m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f6796n;

    /* JADX INFO: renamed from: o */
    int f6797o;

    ScrollableKt$semanticsScrollBy$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6796n = obj;
        this.f6797o |= Integer.MIN_VALUE;
        return ScrollableKt.m4736j(null, 0L, this);
    }
}
