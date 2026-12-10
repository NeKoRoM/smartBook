package androidx.compose.foundation.text.input.internal;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.compose.foundation.text.input.internal.TransformedTextFieldState", m151441f = "TransformedTextFieldState.kt", m151442l = {679}, m151443m = "collectImeNotifications")
final class TransformedTextFieldState$collectImeNotifications$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f11049l;

    /* JADX INFO: renamed from: m */
    Object f11050m;

    /* JADX INFO: renamed from: n */
    /* synthetic */ Object f11051n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TransformedTextFieldState f11052o;

    /* JADX INFO: renamed from: p */
    int f11053p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    TransformedTextFieldState$collectImeNotifications$1(TransformedTextFieldState transformedTextFieldState, Continuation continuation) {
        super(continuation);
        this.f11052o = transformedTextFieldState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f11051n = obj;
        this.f11053p |= Integer.MIN_VALUE;
        return this.f11052o.m8056g(null, this);
    }
}
