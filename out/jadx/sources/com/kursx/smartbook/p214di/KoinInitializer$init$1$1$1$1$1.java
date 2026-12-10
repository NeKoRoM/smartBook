package com.kursx.smartbook.p214di;

import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.p400io.FilesKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.di.KoinInitializer$init$1$1$1$1$1", m151441f = "KoinInitializer.kt", m151442l = {}, m151443m = "invokeSuspend")
final class KoinInitializer$init$1$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108302l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ File f108303m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ File f108304n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KoinInitializer$init$1$1$1$1$1(File file, File file2, Continuation continuation) {
        super(2, continuation);
        this.f108303m = file;
        this.f108304n = file2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KoinInitializer$init$1$1$1$1$1(this.f108303m, this.f108304n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KoinInitializer$init$1$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f108302l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        try {
            FilesKt.m151509o(this.f108303m, this.f108304n, true, 0, 4, null);
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        return Unit.f175455a;
    }
}
