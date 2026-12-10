package com.kursx.smartbook;

import com.kursx.smartbook.settings.UnnecessaryFilesMigration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.Migrations$migration15$1", m151441f = "Migrations.kt", m151442l = {107}, m151443m = "invokeSuspend")
final class Migrations$migration15$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f105511l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Migrations f105512m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Migrations$migration15$1(Migrations migrations, Continuation continuation) {
        super(2, continuation);
        this.f105512m = migrations;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new Migrations$migration15$1(this.f105512m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((Migrations$migration15$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f105511l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            UnnecessaryFilesMigration unnecessaryFilesMigration = (UnnecessaryFilesMigration) this.f105512m.unnecessaryFilesMigration.get();
            this.f105511l = 1;
            if (unnecessaryFilesMigration.m106770d(this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return Unit.f175455a;
    }
}
