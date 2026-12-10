package com.kursx.smartbook.p211db.repository;

import com.kursx.smartbook.p211db.table.EmphasisEntity;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.db.repository.EmphasisRepository$edit$1", m151441f = "EmphasisRepository.kt", m151442l = {41}, m151443m = "invokeSuspend")
final class EmphasisRepository$edit$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107999l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ Function2 f108000m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ EmphasisEntity f108001n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f108002o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ EmphasisRepository f108003p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisRepository$edit$1(Function2 function2, EmphasisEntity emphasisEntity, String str, EmphasisRepository emphasisRepository, Continuation continuation) {
        super(2, continuation);
        this.f108000m = function2;
        this.f108001n = emphasisEntity;
        this.f108002o = str;
        this.f108003p = emphasisRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EmphasisRepository$edit$1(this.f108000m, this.f108001n, this.f108002o, this.f108003p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((EmphasisRepository$edit$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107999l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                this.f108000m.invoke(this.f108001n.getHash(), this.f108002o);
                EmphasisRepository emphasisRepository = this.f108003p;
                String hash = this.f108001n.getHash();
                String str = this.f108002o;
                this.f107999l = 1;
                if (emphasisRepository.m101586h(hash, str, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (IOException e3) {
            e3.printStackTrace();
        }
        return Unit.f175455a;
    }
}
