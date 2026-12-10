package com.kursx.smartbook.database.dao;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightBookStatisticsDao$update$2", m151441f = "BookStatisticsDao.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_HDMV_DTS}, m151443m = "invokeSuspend")
final class DelightBookStatisticsDao$update$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107161l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightBookStatisticsDao f107162m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107163n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ int f107164o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ int f107165p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ int f107166q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ int f107167r;

    /* JADX INFO: renamed from: s */
    final /* synthetic */ boolean f107168s;

    /* JADX INFO: renamed from: t */
    final /* synthetic */ boolean f107169t;

    /* JADX INFO: renamed from: u */
    final /* synthetic */ String f107170u;

    /* JADX INFO: renamed from: v */
    final /* synthetic */ long f107171v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightBookStatisticsDao$update$2(DelightBookStatisticsDao delightBookStatisticsDao, int i3, int i4, int i5, int i6, int i7, boolean z2, boolean z3, String str, long j3, Continuation continuation) {
        super(2, continuation);
        this.f107162m = delightBookStatisticsDao;
        this.f107163n = i3;
        this.f107164o = i4;
        this.f107165p = i5;
        this.f107166q = i6;
        this.f107167r = i7;
        this.f107168s = z2;
        this.f107169t = z3;
        this.f107170u = str;
        this.f107171v = j3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightBookStatisticsDao$update$2(this.f107162m, this.f107163n, this.f107164o, this.f107165p, this.f107166q, this.f107167r, this.f107168s, this.f107169t, this.f107170u, this.f107171v, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightBookStatisticsDao$update$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107161l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookStatisticsQueries bookStatisticsQueries = this.f107162m.database.getBookStatisticsQueries();
            long j3 = this.f107163n;
            long j4 = this.f107164o;
            long j5 = this.f107165p;
            long j6 = this.f107166q;
            long j7 = this.f107167r;
            long j8 = this.f107168s ? 1L : 0L;
            long j9 = this.f107169t ? 1L : 0L;
            String str = this.f107170u;
            long j10 = this.f107171v;
            this.f107161l = 1;
            if (bookStatisticsQueries.m167534B0(str, j3, j4, j5, j6, j7, j8, j9, j10, this) == objF) {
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
