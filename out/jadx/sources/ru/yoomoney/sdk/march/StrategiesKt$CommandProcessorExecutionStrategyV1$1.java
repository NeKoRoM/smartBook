package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.StrategiesKt", m151441f = "Strategies.kt", m151442l = {118, 121, 121, 125}, m151443m = "CommandProcessorExecutionStrategyV1")
final class StrategiesKt$CommandProcessorExecutionStrategyV1$1<ACTION> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194305l;

    /* JADX INFO: renamed from: m */
    Object f194306m;

    /* JADX INFO: renamed from: n */
    Object f194307n;

    /* JADX INFO: renamed from: o */
    Object f194308o;

    /* JADX INFO: renamed from: p */
    Object f194309p;

    /* JADX INFO: renamed from: q */
    Object f194310q;

    /* JADX INFO: renamed from: r */
    /* synthetic */ Object f194311r;

    /* JADX INFO: renamed from: s */
    int f194312s;

    StrategiesKt$CommandProcessorExecutionStrategyV1$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194311r = obj;
        this.f194312s |= Integer.MIN_VALUE;
        return StrategiesKt.m167274d(null, null, null, null, this);
    }
}
