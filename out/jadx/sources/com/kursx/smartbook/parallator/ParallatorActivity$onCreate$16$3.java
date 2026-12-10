package com.kursx.smartbook.parallator;

import com.kursx.smartbook.p211db.table.BookEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.parallator.ParallatorActivity$onCreate$16$3", m151441f = "ParallatorActivity.kt", m151442l = {282, 282}, m151443m = "invokeSuspend")
final class ParallatorActivity$onCreate$16$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f112334l;

    /* JADX INFO: renamed from: m */
    int f112335m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ ParallatorActivity f112336n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ParallatorActivity$onCreate$16$3(ParallatorActivity parallatorActivity, Continuation continuation) {
        super(2, continuation);
        this.f112336n = parallatorActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ParallatorActivity$onCreate$16$3(this.f112336n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ParallatorActivity$onCreate$16$3) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ParallatorActivity parallatorActivity;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112335m;
        if (i3 != 0) {
            if (i3 == 1) {
                parallatorActivity = (ParallatorActivity) this.f112334l;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        parallatorActivity = this.f112336n;
        ParallatorViewModel parallatorViewModelM104797R0 = parallatorActivity.m104797R0();
        ParallatorActivity parallatorActivity2 = this.f112336n;
        this.f112334l = parallatorActivity;
        this.f112335m = 1;
        obj = parallatorViewModelM104797R0.mo104688u(parallatorActivity2, this);
        if (obj == objF) {
            return objF;
        }
        this.f112334l = null;
        this.f112335m = 2;
        if (parallatorActivity.m104778b1((BookEntity) obj, this) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
