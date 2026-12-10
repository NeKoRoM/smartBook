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
import tables.BookStatisticsQueries;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightBookStatisticsDao$insert$2", m151441f = "BookStatisticsDao.kt", m151442l = {106}, m151443m = "invokeSuspend")
final class DelightBookStatisticsDao$insert$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {

    /* JADX INFO: renamed from: l */
    int f107151l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightBookStatisticsDao f107152m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107153n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f107154o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f107155p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f107156q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ int f107157r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ int f107158s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ boolean f107159t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ boolean f107160u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightBookStatisticsDao$insert$2(DelightBookStatisticsDao delightBookStatisticsDao, String str, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, Continuation continuation) {
        super(2, continuation);
        this.f107152m = delightBookStatisticsDao;
        this.f107153n = str;
        this.f107154o = i3;
        this.f107155p = i4;
        this.f107156q = i5;
        this.f107157r = i6;
        this.f107158s = i7;
        this.f107159t = z2;
        this.f107160u = z3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightBookStatisticsDao$insert$2(this.f107152m, this.f107153n, this.f107154o, this.f107155p, this.f107156q, this.f107157r, this.f107158s, this.f107159t, this.f107160u, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightBookStatisticsDao$insert$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        DelightBookStatisticsDao$insert$2 delightBookStatisticsDao$insert$2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107151l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookStatisticsQueries bookStatisticsQueries = this.f107152m.database.getBookStatisticsQueries();
            String str = this.f107153n;
            long j3 = this.f107154o;
            long j4 = this.f107155p;
            long j5 = this.f107156q;
            long j6 = this.f107157r;
            long j7 = this.f107158s;
            long j8 = this.f107159t ? 1L : 0L;
            long j9 = this.f107160u ? 1L : 0L;
            this.f107151l = 1;
            if (bookStatisticsQueries.m167550w0(str, j3, j4, j5, j6, j7, j8, j9, this) == objF) {
                return objF;
            }
            delightBookStatisticsDao$insert$2 = this;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            delightBookStatisticsDao$insert$2 = this;
        }
        return delightBookStatisticsDao$insert$2.f107152m.database.getBookStatisticsQueries().m167551z0().m42582c();
    }
}
