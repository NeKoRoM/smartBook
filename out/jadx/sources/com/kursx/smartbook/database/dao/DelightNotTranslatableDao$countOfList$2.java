package com.kursx.smartbook.database.dao;

import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightNotTranslatableDao$countOfList$2", m151441f = "NotTranslatableDao.kt", m151442l = {}, m151443m = "invokeSuspend")
final class DelightNotTranslatableDao$countOfList$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: l */
    int f107251l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightNotTranslatableDao f107252m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f107253n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107254o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107255p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightNotTranslatableDao$countOfList$2(DelightNotTranslatableDao delightNotTranslatableDao, List list, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f107252m = delightNotTranslatableDao;
        this.f107253n = list;
        this.f107254o = str;
        this.f107255p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightNotTranslatableDao$countOfList$2(this.f107252m, this.f107253n, this.f107254o, this.f107255p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightNotTranslatableDao$countOfList$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107251l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return Boxing.m151437e((int) ((Number) this.f107252m.database.getNotTranslatableQueries().m167699C(this.f107253n, this.f107254o, this.f107255p).m42582c()).longValue());
    }
}
