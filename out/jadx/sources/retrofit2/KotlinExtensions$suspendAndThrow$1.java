package retrofit2;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "retrofit2.KotlinExtensions", m151441f = "KotlinExtensions.kt", m151442l = {119}, m151443m = "suspendAndThrow")
final class KotlinExtensions$suspendAndThrow$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f187640l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f187641m;

    /* JADX INFO: renamed from: n */
    int f187642n;

    KotlinExtensions$suspendAndThrow$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f187641m = obj;
        this.f187642n |= Integer.MIN_VALUE;
        return KotlinExtensions.m165469e(null, this);
    }
}
