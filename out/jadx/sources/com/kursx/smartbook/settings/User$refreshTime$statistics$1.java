package com.kursx.smartbook.settings;

import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.settings.User$refreshTime$statistics$1", m151441f = "User.kt", m151442l = {47}, m151443m = "invokeSuspend")
final class User$refreshTime$statistics$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BookStatisticsEntity>, Object> {

    /* JADX INFO: renamed from: l */
    int f115558l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ BookStatisticsRepository f115559m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f115560n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    User$refreshTime$statistics$1(BookStatisticsRepository bookStatisticsRepository, String str, Continuation continuation) {
        super(2, continuation);
        this.f115559m = bookStatisticsRepository;
        this.f115560n = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new User$refreshTime$statistics$1(this.f115559m, this.f115560n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((User$refreshTime$statistics$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f115558l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BookStatisticsRepository bookStatisticsRepository = this.f115559m;
            String str = this.f115560n;
            this.f115558l = 1;
            obj = bookStatisticsRepository.m101557j(str, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
