package com.kursx.smartbook.database.dao;

import com.json.C13864o6;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import tables.NotTranslatableQueries;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightNotTranslatableDao$delete$2", m151441f = "NotTranslatableDao.kt", m151442l = {C13864o6.f102389f}, m151443m = "invokeSuspend")
final class DelightNotTranslatableDao$delete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107256l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightNotTranslatableDao f107257m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f107258n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107259o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightNotTranslatableDao$delete$2(DelightNotTranslatableDao delightNotTranslatableDao, List list, String str, Continuation continuation) {
        super(2, continuation);
        this.f107257m = delightNotTranslatableDao;
        this.f107258n = list;
        this.f107259o = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightNotTranslatableDao$delete$2(this.f107257m, this.f107258n, this.f107259o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightNotTranslatableDao$delete$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107256l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            NotTranslatableQueries notTranslatableQueries = this.f107257m.database.getNotTranslatableQueries();
            List list = this.f107258n;
            String str = this.f107259o;
            this.f107256l = 1;
            if (notTranslatableQueries.m167700E(list, str, this) == objF) {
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
