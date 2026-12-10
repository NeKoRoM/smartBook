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
import tables.DividingQueries;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightDividingDao$insert$2", m151441f = "DividingDao.kt", m151442l = {C24020c9.f164484K}, m151443m = "invokeSuspend")
final class DelightDividingDao$insert$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {

    /* JADX INFO: renamed from: l */
    int f107188l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightDividingDao f107189m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107190n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107191o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107192p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f107193q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightDividingDao$insert$2(DelightDividingDao delightDividingDao, int i3, String str, String str2, int i4, Continuation continuation) {
        super(2, continuation);
        this.f107189m = delightDividingDao;
        this.f107190n = i3;
        this.f107191o = str;
        this.f107192p = str2;
        this.f107193q = i4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightDividingDao$insert$2(this.f107189m, this.f107190n, this.f107191o, this.f107192p, this.f107193q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightDividingDao$insert$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107188l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            DividingQueries dividingQueries = this.f107189m.database.getDividingQueries();
            long j3 = this.f107190n;
            String str = this.f107191o;
            String str2 = this.f107192p;
            long j4 = this.f107193q;
            this.f107188l = 1;
            if (dividingQueries.m167594O(j3, str, str2, j4, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return this.f107189m.database.getDividingQueries().m167595R().m42582c();
    }
}
