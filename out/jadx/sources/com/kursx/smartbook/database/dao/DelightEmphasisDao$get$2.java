package com.kursx.smartbook.database.dao;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tables.Emphasis;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Ltables/Emphasis;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightEmphasisDao$get$2", m151441f = "EmphasisDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightEmphasisDao$get$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Emphasis>, Object> {

    /* JADX INFO: renamed from: l */
    int f107204l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightEmphasisDao f107205m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107206n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightEmphasisDao$get$2(DelightEmphasisDao delightEmphasisDao, String str, Continuation continuation) {
        super(2, continuation);
        this.f107205m = delightEmphasisDao;
        this.f107206n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightEmphasisDao$get$2(this.f107205m, this.f107206n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightEmphasisDao$get$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107204l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return CollectionsKt.m151152w0(this.f107205m.database.getEmphasisQueries().m167629L(this.f107206n).m42581b());
    }
}
