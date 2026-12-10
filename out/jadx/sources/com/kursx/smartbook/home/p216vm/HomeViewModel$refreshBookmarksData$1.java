package com.kursx.smartbook.home.p216vm;

import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.settings.User;
import com.kursx.smartbook.shared.DateTime;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.PsExtractor;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AdaptedFunctionReference;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$refreshBookmarksData$1", m151441f = "HomeViewModel.kt", m151442l = {579, 580}, m151443m = "invokeSuspend")
final class HomeViewModel$refreshBookmarksData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f110254l;

    /* JADX INFO: renamed from: m */
    Object f110255m;

    /* JADX INFO: renamed from: n */
    int f110256n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ HomeViewModel f110257o;

    /* JADX INFO: renamed from: com.kursx.smartbook.home.vm.HomeViewModel$refreshBookmarksData$1$1 */
    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    /* synthetic */ class C148251 extends AdaptedFunctionReference implements Function0<Unit> {
        C148251(Object obj) {
            super(0, obj, HomeViewModel.class, "initBookData", "initBookData()Lkotlinx/coroutines/Job;", 8);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m168395invoke();
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: invoke, reason: collision with other method in class */
        public final void m168395invoke() {
            ((HomeViewModel) this.receiver).m103375E0();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$refreshBookmarksData$1(HomeViewModel homeViewModel, Continuation continuation) {
        super(2, continuation);
        this.f110257o = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$refreshBookmarksData$1(this.f110257o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$refreshBookmarksData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Preferences preferences;
        DateTime dateTime;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110256n;
        if (i3 != 0) {
            if (i3 == 1) {
                preferences = (Preferences) this.f110255m;
                dateTime = (DateTime) this.f110254l;
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            User.INSTANCE.m106776c(this.f110257o.readingTimeRepository, this.f110257o.networkManager, this.f110257o.prefs, this.f110257o.userEmailProvider, this.f110257o.bookStatisticsRepository, this.f110257o.databaseHelper, (PsExtractor.AUDIO_STREAM & 64) != 0 ? null : new C148251(this.f110257o), (PsExtractor.AUDIO_STREAM & 128) != 0 ? null : null);
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        DateTime dateTime2 = DateTime.f117260a;
        preferences = this.f110257o.prefs;
        ReadingTimeRepository readingTimeRepository = this.f110257o.readingTimeRepository;
        this.f110254l = dateTime2;
        this.f110255m = preferences;
        this.f110256n = 1;
        Object objMo101603i = readingTimeRepository.mo101603i(this);
        if (objMo101603i == objF) {
            return objF;
        }
        dateTime = dateTime2;
        obj = objMo101603i;
        dateTime.m108211l(preferences, ((Number) obj).intValue() / 60);
        Job jobM103375E0 = this.f110257o.m103375E0();
        this.f110254l = null;
        this.f110255m = null;
        this.f110256n = 2;
        if (jobM103375E0.mo148636r0(this) == objF) {
            return objF;
        }
        User.INSTANCE.m106776c(this.f110257o.readingTimeRepository, this.f110257o.networkManager, this.f110257o.prefs, this.f110257o.userEmailProvider, this.f110257o.bookStatisticsRepository, this.f110257o.databaseHelper, (PsExtractor.AUDIO_STREAM & 64) != 0 ? null : new C148251(this.f110257o), (PsExtractor.AUDIO_STREAM & 128) != 0 ? null : null);
        return Unit.f175455a;
    }
}
