package com.kursx.smartbook.database.dao;

import io.appmetrica.analytics.impl.C24020c9;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightNotTranslatableDao$insert$2", m151441f = "NotTranslatableDao.kt", m151442l = {C24020c9.f164483J}, m151443m = "invokeSuspend")
final class DelightNotTranslatableDao$insert$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107265l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightNotTranslatableDao f107266m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107267n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107268o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107269p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightNotTranslatableDao$insert$2(DelightNotTranslatableDao delightNotTranslatableDao, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f107266m = delightNotTranslatableDao;
        this.f107267n = str;
        this.f107268o = str2;
        this.f107269p = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightNotTranslatableDao$insert$2(this.f107266m, this.f107267n, this.f107268o, this.f107269p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightNotTranslatableDao$insert$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107265l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            NotTranslatableQueries notTranslatableQueries = this.f107266m.database.getNotTranslatableQueries();
            String str = this.f107267n;
            String str2 = this.f107268o;
            String str3 = this.f107269p;
            this.f107265l = 1;
            if (notTranslatableQueries.m167702J(str, str2, str3, this) == objF) {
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
