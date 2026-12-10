package androidx.p504lifecycle;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "androidx.lifecycle.CoroutineLiveData", m151441f = "CoroutineLiveData.kt", m151442l = {235}, m151443m = "clearSource$lifecycle_livedata_release")
final class CoroutineLiveData$clearSource$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f38121l;

    /* JADX INFO: renamed from: m */
    /* synthetic */ Object f38122m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ CoroutineLiveData f38123n;

    /* JADX INFO: renamed from: o */
    int f38124o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CoroutineLiveData$clearSource$1(CoroutineLiveData coroutineLiveData, Continuation continuation) {
        super(continuation);
        this.f38123n = coroutineLiveData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f38122m = obj;
        this.f38124o |= Integer.MIN_VALUE;
        return this.f38123n.m31303s(this);
    }
}
