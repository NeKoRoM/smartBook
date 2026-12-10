package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.gestures.ScrollExtensionsKt", m151441f = "ScrollExtensions.kt", m151442l = {61}, m151443m = "scrollBy")
final class ScrollExtensionsKt$scrollBy$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f6768l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f6769m;

    /* JADX INFO: renamed from: n */
    int f6770n;

    ScrollExtensionsKt$scrollBy$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f6769m = obj;
        this.f6770n |= Integer.MIN_VALUE;
        return ScrollExtensionsKt.m4713b(null, 0.0f, this);
    }
}
