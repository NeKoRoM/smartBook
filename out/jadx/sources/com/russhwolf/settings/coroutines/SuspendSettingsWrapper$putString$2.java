package com.russhwolf.settings.coroutines;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.SuspendSettingsWrapper$putString$2", m151441f = "Converters.kt", m151442l = {}, m151443m = "invokeSuspend")
final class SuspendSettingsWrapper$putString$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f130898l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ SuspendSettingsWrapper f130899m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f130900n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f130901o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SuspendSettingsWrapper$putString$2(SuspendSettingsWrapper suspendSettingsWrapper, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f130899m = suspendSettingsWrapper;
        this.f130900n = str;
        this.f130901o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SuspendSettingsWrapper$putString$2(this.f130899m, this.f130900n, this.f130901o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SuspendSettingsWrapper$putString$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f130898l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        this.f130899m.delegate.putString(this.f130900n, this.f130901o);
        return Unit.f175455a;
    }
}
