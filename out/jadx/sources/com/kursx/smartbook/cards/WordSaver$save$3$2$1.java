package com.kursx.smartbook.cards;

import android.content.Context;
import com.kursx.smartbook.common.ContextExtensionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.cards.WordSaver$save$3$2$1", m151441f = "WordSaver.kt", m151442l = {}, m151443m = "invokeSuspend")
final class WordSaver$save$3$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106575l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Context f106576m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Throwable f106577n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordSaver$save$3$2$1(Context context, Throwable th, Continuation continuation) {
        super(2, continuation);
        this.f106576m = context;
        this.f106577n = th;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordSaver$save$3$2$1(this.f106576m, this.f106577n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordSaver$save$3$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f106575l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Context context = this.f106576m;
        ContextExtensionsKt.m101034f(context, context.getString(com.kursx.smartbook.shared.R.string.f117647U7) + "\n" + this.f106577n.getMessage(), 0, 2, null);
        return Unit.f175455a;
    }
}
