package com.kursx.smartbook.home.p216vm;

import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.model.C15665SB;
import com.kursx.smartbook.shared.routing.Router;
import com.unity3d.mediation.LevelPlayAdError;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$openRecommendation$1", m151441f = "HomeViewModel.kt", m151442l = {LevelPlayAdError.ERROR_CODE_SHOW_BEFORE_LOAD_SUCCESS_CALLBACK}, m151443m = "invokeSuspend")
final class HomeViewModel$openRecommendation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110251l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HomeViewModel f110252m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ C15665SB f110253n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$openRecommendation$1(HomeViewModel homeViewModel, C15665SB c15665sb, Continuation continuation) {
        super(2, continuation);
        this.f110252m = homeViewModel;
        this.f110253n = c15665sb;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$openRecommendation$1(this.f110252m, this.f110253n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$openRecommendation$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110251l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            BooksDao booksDao = this.f110252m.booksDao;
            C15665SB c15665sb = this.f110253n;
            this.f110251l = 1;
            obj = booksDao.mo101439e(c15665sb, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        Router.DefaultImpls.m108932a(this.f110252m.router, this.f110253n.getFilename(), false, true, BookConfig.m108827b(((BookEntity) obj).m101703f(), null, null, 3, null), null, 18, null);
        return Unit.f175455a;
    }
}
