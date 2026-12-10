package ru.yoomoney.sdk.march;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150672k = 3, m150673mv = {1, 7, 1}, m150675xi = 48)
@DebugMetadata(m151440c = "ru.yoomoney.sdk.march.CoreKt", m151441f = "Core.kt", m151442l = {200}, m151443m = "suspendUntilCancelled")
final class CoreKt$suspendUntilCancelled$1 extends ContinuationImpl {

    /* JADX INFO: renamed from: l */
    /* synthetic */ Object f194229l;

    /* JADX INFO: renamed from: m */
    int f194230m;

    CoreKt$suspendUntilCancelled$1(Continuation continuation) {
        super(continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.f194229l = obj;
        this.f194230m |= Integer.MIN_VALUE;
        return CoreKt.m167228i(this);
    }
}
