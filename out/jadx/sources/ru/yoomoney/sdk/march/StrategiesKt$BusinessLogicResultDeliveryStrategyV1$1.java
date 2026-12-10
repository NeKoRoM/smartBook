package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.StrategiesKt", m151441f = "Strategies.kt", m151442l = {148, 149, 153, 154}, m151443m = "BusinessLogicResultDeliveryStrategyV1")
final class StrategiesKt$BusinessLogicResultDeliveryStrategyV1$1<STATE, ACTION, EFFECT> extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    Object f194291l;

    /* JADX INFO: renamed from: m */
    Object f194292m;

    /* JADX INFO: renamed from: n */
    Object f194293n;

    /* JADX INFO: renamed from: o */
    Object f194294o;

    /* JADX INFO: renamed from: p */
    Object f194295p;

    /* JADX INFO: renamed from: q */
    Object f194296q;

    /* JADX INFO: renamed from: r */
    Object f194297r;

    /* JADX INFO: renamed from: s */
    Object f194298s;

    /* JADX INFO: renamed from: t */
    Object f194299t;

    /* JADX INFO: renamed from: u */
    /* synthetic */ Object f194300u;

    /* JADX INFO: renamed from: v */
    int f194301v;

    StrategiesKt$BusinessLogicResultDeliveryStrategyV1$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194300u = obj;
        this.f194301v |= Integer.MIN_VALUE;
        return StrategiesKt.m167273c(null, null, null, null, null, this);
    }
}
