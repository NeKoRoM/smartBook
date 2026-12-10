package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.StrategiesKt", m151441f = "Strategies.kt", m151442l = {85, 86}, m151443m = "BusinessLogicExecutionStrategyV2")
final class StrategiesKt$BusinessLogicExecutionStrategyV2$1<STATE, ACTION, EFFECT> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194269l;

    /* JADX INFO: renamed from: m */
    Object f194270m;

    /* JADX INFO: renamed from: n */
    Object f194271n;

    /* JADX INFO: renamed from: o */
    Object f194272o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f194273p;

    /* JADX INFO: renamed from: q */
    int f194274q;

    StrategiesKt$BusinessLogicExecutionStrategyV2$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194273p = obj;
        this.f194274q |= Integer.MIN_VALUE;
        return StrategiesKt.m167272b(null, null, null, null, this);
    }
}
