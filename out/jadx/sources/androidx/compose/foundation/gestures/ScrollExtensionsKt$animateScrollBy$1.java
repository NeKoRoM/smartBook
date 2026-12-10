package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", m151441f = "ScrollExtensions.kt", m151442l = {40}, m151443m = "animateScrollBy")
final class ScrollExtensionsKt$animateScrollBy$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6758l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6759m;

    /* JADX INFO: renamed from: n */
    int f6760n;

    ScrollExtensionsKt$animateScrollBy$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6759m = obj;
        this.f6760n |= Integer.MIN_VALUE;
        return ScrollExtensionsKt.m4712a(null, 0.0f, null, this);
    }
}
