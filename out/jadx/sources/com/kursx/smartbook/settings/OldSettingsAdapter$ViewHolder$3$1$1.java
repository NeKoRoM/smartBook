package com.kursx.smartbook.settings;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.OldSettingsAdapter$ViewHolder$3$1$1", m151441f = "OldSettingsAdapter.kt", m151442l = {}, m151443m = "invokeSuspend")
final class OldSettingsAdapter$ViewHolder$3$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f115250l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function1 f115251m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ boolean f115252n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OldSettingsAdapter$ViewHolder$3$1$1(Function1 function1, boolean z2, Continuation continuation) {
        super(2, continuation);
        this.f115251m = function1;
        this.f115252n = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OldSettingsAdapter$ViewHolder$3$1$1(this.f115251m, this.f115252n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OldSettingsAdapter$ViewHolder$3$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f115250l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        this.f115251m.invoke(Boxing.m151433a(this.f115252n));
        return Unit.f175455a;
    }
}
