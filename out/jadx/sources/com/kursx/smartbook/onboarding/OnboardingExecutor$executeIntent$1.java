package com.kursx.smartbook.onboarding;

import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.entities.CheckableItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.onboarding.OnboardingExecutor$executeIntent$1", m151441f = "OnboardingExecutor.kt", m151442l = {33}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class OnboardingExecutor$executeIntent$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f112014l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ OnboardingExecutor f112015m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ OnboardingStore.State f112016n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    OnboardingExecutor$executeIntent$1(OnboardingExecutor onboardingExecutor, OnboardingStore.State state, Continuation continuation) {
        super(2, continuation);
        this.f112015m = onboardingExecutor;
        this.f112016n = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OnboardingExecutor$executeIntent$1(this.f112015m, this.f112016n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((OnboardingExecutor$executeIntent$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112014l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CommonRouter commonRouter = this.f112015m.commonRouter;
            List languages = ((OnboardingStore.State.SecondPage) this.f112016n).getLanguages();
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : languages) {
                if (((CheckableItem) obj2).getChecked()) {
                    arrayList.add(obj2);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((CheckableItem) it.next()).getValue());
            }
            this.f112014l = 1;
            if (commonRouter.mo101019b(arrayList2, this) == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        this.f112015m.m104519o();
        return Unit.f175455a;
    }
}
