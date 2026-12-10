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
import tables.NotificationQueries;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.dao.DelightNotificationDao$delete$2", m151441f = "NotificationDao.kt", m151442l = {IronSourceConstants.SET_USER_ID}, m151443m = "invokeSuspend")
final class DelightNotificationDao$delete$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f107274l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DelightNotificationDao f107275m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f107276n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DelightNotificationDao$delete$2(DelightNotificationDao delightNotificationDao, int i3, Continuation continuation) {
        super(2, continuation);
        this.f107275m = delightNotificationDao;
        this.f107276n = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DelightNotificationDao$delete$2(this.f107275m, this.f107276n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DelightNotificationDao$delete$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107274l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            NotificationQueries notificationQueries = this.f107275m.database.getNotificationQueries();
            long j3 = this.f107276n;
            this.f107274l = 1;
            if (notificationQueries.m167729C(j3, this) == objF) {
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
