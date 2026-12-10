package com.russhwolf.settings.coroutines;

import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\u008a@"}, m150671d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.russhwolf.settings.coroutines.BlockingSuspendSettings$keys$1", m151441f = "BlockingConverters.kt", m151442l = {44}, m151443m = "invokeSuspend")
final class BlockingSuspendSettings$keys$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Set<? extends String>>, Object> {

    /* JADX INFO: renamed from: l */
    int f130689l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BlockingSuspendSettings f130690m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BlockingSuspendSettings$keys$1(BlockingSuspendSettings blockingSuspendSettings, Continuation continuation) {
        super(2, continuation);
        this.f130690m = blockingSuspendSettings;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BlockingSuspendSettings$keys$1(this.f130690m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BlockingSuspendSettings$keys$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f130689l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            SuspendSettings suspendSettings = this.f130690m.delegate;
            this.f130689l = 1;
            obj = suspendSettings.mo119464o(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
