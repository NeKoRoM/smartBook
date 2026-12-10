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
import tables.NotificationQueries;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightNotificationDao$insert$2", m151441f = "NotificationDao.kt", m151442l = {41}, m151443m = "invokeSuspend")
final class DelightNotificationDao$insert$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Long>, Object> {

    /* JADX INFO: renamed from: l */
    int f107277l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightNotificationDao f107278m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f107279n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f107280o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f107281p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ String f107282q;

    /* JADX INFO: renamed from: r */
    final /* synthetic */ String f107283r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightNotificationDao$insert$2(DelightNotificationDao delightNotificationDao, String str, String str2, String str3, String str4, String str5, Continuation continuation) {
        super(2, continuation);
        this.f107278m = delightNotificationDao;
        this.f107279n = str;
        this.f107280o = str2;
        this.f107281p = str3;
        this.f107282q = str4;
        this.f107283r = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightNotificationDao$insert$2(this.f107278m, this.f107279n, this.f107280o, this.f107281p, this.f107282q, this.f107283r, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightNotificationDao$insert$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107277l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            NotificationQueries notificationQueries = this.f107278m.database.getNotificationQueries();
            String str = this.f107279n;
            String str2 = this.f107280o;
            String str3 = this.f107281p;
            String str4 = this.f107282q;
            String str5 = this.f107283r;
            this.f107277l = 1;
            if (notificationQueries.m167730F(str, str2, str3, str4, str5, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return this.f107278m.database.getNotificationQueries().m167731I().m42582c();
    }
}
