package com.kursx.smartbook.database.dao;

import com.json.mediationsdk.utils.IronSourceConstants;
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

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightEmphasisDao$insert$2", m151441f = "EmphasisDao.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "invokeSuspend")
final class DelightEmphasisDao$insert$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {

    /* JADX INFO: renamed from: l */
    int f107209l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightEmphasisDao f107210m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107211n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107212o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightEmphasisDao$insert$2(DelightEmphasisDao delightEmphasisDao, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f107210m = delightEmphasisDao;
        this.f107211n = str;
        this.f107212o = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightEmphasisDao$insert$2(this.f107210m, this.f107211n, this.f107212o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightEmphasisDao$insert$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107209l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            EmphasisQueries emphasisQueries = this.f107210m.database.getEmphasisQueries();
            String str = this.f107211n;
            String str2 = this.f107212o;
            this.f107209l = 1;
            if (emphasisQueries.m167633T(str, str2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return this.f107210m.database.getDividingQueries().m167595R().m42582c();
    }
}
