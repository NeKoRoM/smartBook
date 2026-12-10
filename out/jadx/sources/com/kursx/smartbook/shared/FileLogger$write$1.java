package com.kursx.smartbook.shared;

import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.shared.FileLogger$write$1", m151441f = "FileLogger.kt", m151442l = {}, m151443m = "invokeSuspend")
final class FileLogger$write$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f117310l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ FileLogger f117311m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f117312n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ File f117313o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FileLogger$write$1(FileLogger fileLogger, String str, File file, Continuation continuation) {
        super(2, continuation);
        this.f117311m = fileLogger;
        this.f117312n = str;
        this.f117313o = file;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new FileLogger$write$1(this.f117311m, this.f117312n, this.f117313o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((FileLogger$write$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f117310l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.ResultKt.m150695b(obj);
        this.f117311m.m108281e(this.f117312n, this.f117313o);
        return Unit.f175455a;
    }
}
