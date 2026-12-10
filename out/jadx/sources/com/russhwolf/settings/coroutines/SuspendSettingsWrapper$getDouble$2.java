package com.russhwolf.settings.coroutines;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0006\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.SuspendSettingsWrapper$getDouble$2", m151441f = "Converters.kt", m151442l = {}, m151443m = "invokeSuspend")
final class SuspendSettingsWrapper$getDouble$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Double>, Object> {

    /* JADX INFO: renamed from: l */
    int f130838l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SuspendSettingsWrapper f130839m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f130840n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ double f130841o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SuspendSettingsWrapper$getDouble$2(SuspendSettingsWrapper suspendSettingsWrapper, String str, double d3, Continuation continuation) {
        super(2, continuation);
        this.f130839m = suspendSettingsWrapper;
        this.f130840n = str;
        this.f130841o = d3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SuspendSettingsWrapper$getDouble$2(this.f130839m, this.f130840n, this.f130841o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SuspendSettingsWrapper$getDouble$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f130838l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return Boxing.m151435c(this.f130839m.delegate.mo119389b(this.f130840n, this.f130841o));
    }
}
