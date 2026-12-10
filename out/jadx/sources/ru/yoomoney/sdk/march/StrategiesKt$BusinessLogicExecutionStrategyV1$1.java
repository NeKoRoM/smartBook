package ru.yoomoney.sdk.march;

import com.json.mediationsdk.utils.IronSourceConstants;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.StrategiesKt", m151441f = "Strategies.kt", m151442l = {IronSourceConstants.TEST_SUITE_LAUNCH_TS, IronSourceConstants.TEST_SUITE_FAILED_TO_OPEN}, m151443m = "BusinessLogicExecutionStrategyV1")
final class StrategiesKt$BusinessLogicExecutionStrategyV1$1<STATE, ACTION, EFFECT> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194263l;

    /* JADX INFO: renamed from: m */
    Object f194264m;

    /* JADX INFO: renamed from: n */
    Object f194265n;

    /* JADX INFO: renamed from: o */
    Object f194266o;

    /* JADX INFO: renamed from: p */
    /* synthetic */ Object f194267p;

    /* JADX INFO: renamed from: q */
    int f194268q;

    StrategiesKt$BusinessLogicExecutionStrategyV1$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194267p = obj;
        this.f194268q |= Integer.MIN_VALUE;
        return StrategiesKt.m167271a(null, null, null, null, this);
    }
}
