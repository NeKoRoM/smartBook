package com.kursx.smartbook.database.dao;

import com.kursx.smartbook.entities.Direction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "Lcom/kursx/smartbook/entities/Direction;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightKnownWordsDao$directions$2", m151441f = "KnownWordsDao.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class DelightKnownWordsDao$directions$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Direction>>, Object> {

    /* JADX INFO: renamed from: l */
    int f107229l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightKnownWordsDao f107230m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightKnownWordsDao$directions$2(DelightKnownWordsDao delightKnownWordsDao, Continuation continuation) {
        super(2, continuation);
        this.f107230m = delightKnownWordsDao;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightKnownWordsDao$directions$2(this.f107230m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightKnownWordsDao$directions$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f107229l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        List listM42581b = this.f107230m.database.getKnownWordsQueries().m167673V().m42581b();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM42581b, 10));
        Iterator it = listM42581b.iterator();
        while (it.hasNext()) {
            arrayList.add(new Direction((String) it.next()));
        }
        return arrayList;
    }
}
