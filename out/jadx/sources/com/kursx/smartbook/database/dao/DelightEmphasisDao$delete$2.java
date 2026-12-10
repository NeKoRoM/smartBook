package com.kursx.smartbook.database.dao;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tables.EmphasisQueries;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightEmphasisDao$delete$2", m151441f = "EmphasisDao.kt", m151442l = {44}, m151443m = "invokeSuspend")
final class DelightEmphasisDao$delete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107201l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightEmphasisDao f107202m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107203n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightEmphasisDao$delete$2(DelightEmphasisDao delightEmphasisDao, String str, Continuation continuation) {
        super(2, continuation);
        this.f107202m = delightEmphasisDao;
        this.f107203n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightEmphasisDao$delete$2(this.f107202m, this.f107203n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightEmphasisDao$delete$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107201l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            EmphasisQueries emphasisQueries = this.f107202m.database.getEmphasisQueries();
            String str = this.f107203n;
            this.f107201l = 1;
            if (emphasisQueries.m167628I(str, this) == objF) {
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
