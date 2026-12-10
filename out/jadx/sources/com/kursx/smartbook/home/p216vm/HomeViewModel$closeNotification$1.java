package com.kursx.smartbook.home.p216vm;

import com.kursx.smartbook.p211db.repository.NotificationsRepository;
import com.kursx.smartbook.p211db.table.NotificationEntity;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$closeNotification$1", m151441f = "HomeViewModel.kt", m151442l = {594}, m151443m = "invokeSuspend")
final class HomeViewModel$closeNotification$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110211l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HomeViewModel f110212m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ NotificationEntity f110213n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$closeNotification$1(HomeViewModel homeViewModel, NotificationEntity notificationEntity, Continuation continuation) {
        super(2, continuation);
        this.f110212m = homeViewModel;
        this.f110213n = notificationEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$closeNotification$1(this.f110212m, this.f110213n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$closeNotification$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110211l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            NotificationsRepository notificationsRepository = this.f110212m.notificationsRepository;
            NotificationEntity notificationEntity = this.f110213n;
            this.f110211l = 1;
            if (notificationsRepository.m101591c(notificationEntity, this) == objF) {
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
