package com.kursx.smartbook.home.p216vm;

import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.model.C15665SB;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.home.vm.HomeViewModel$initRecommendations$1", m151441f = "HomeViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class HomeViewModel$initRecommendations$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110230l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ HomeViewModel f110231m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HomeViewModel$initRecommendations$1(HomeViewModel homeViewModel, Continuation continuation) {
        super(2, continuation);
        this.f110231m = homeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new HomeViewModel$initRecommendations$1(this.f110231m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((HomeViewModel$initRecommendations$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f110230l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        final List listM104928r = Preferences.m104928r(this.f110231m.prefs, SBKey.PREFERRED_LANGUAGES.f112642c, null, 2, null);
        List listM104928r2 = Preferences.m104928r(this.f110231m.prefs, SBKey.CLOSED_BOOKS_RECOMMENDATIONS.f112586c, null, 2, null);
        MutableStateFlow mutableStateFlow = this.f110231m.recommendationsFlow;
        HomeViewModel homeViewModel = this.f110231m;
        List listM103448v0 = homeViewModel.m103448v0(homeViewModel.defaultBooks, listM104928r, this.f110231m.prefs);
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : listM103448v0) {
            if (!listM104928r2.contains(((C15665SB) obj2).getFilename())) {
                arrayList.add(obj2);
            }
        }
        HomeViewModel homeViewModel2 = this.f110231m;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : arrayList) {
            if (homeViewModel2.booksDao.mo101436b(((C15665SB) obj3).getFilename()) == null) {
                arrayList2.add(obj3);
            }
        }
        List<C15665SB> listD1 = CollectionsKt.m151116d1(arrayList2, new Comparator() { // from class: com.kursx.smartbook.home.vm.HomeViewModel$initRecommendations$1$invokeSuspend$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(Object obj4, Object obj5) {
                return ComparisonsKt.m151394d(Integer.valueOf(listM104928r.indexOf(((C15665SB) obj4).m108860a().getFrom())), Integer.valueOf(listM104928r.indexOf(((C15665SB) obj5).m108860a().getFrom())));
            }
        });
        LinkedList linkedList = new LinkedList(listD1);
        ArrayList arrayList3 = new ArrayList();
        for (C15665SB c15665sb : listD1) {
            arrayList3.add(c15665sb);
            if (linkedList.remove(c15665sb)) {
                break;
            }
        }
        while (!linkedList.isEmpty()) {
            boolean z2 = false;
            for (C15665SB c15665sb2 : new ArrayList(linkedList)) {
                if (!Intrinsics.m151739e(((C15665SB) CollectionsKt.m151093G0(arrayList3)).m108860a().getFrom(), c15665sb2.m108860a().getFrom())) {
                    arrayList3.add(c15665sb2);
                    linkedList.remove(c15665sb2);
                    z2 = true;
                }
            }
            if (!z2) {
                break;
            }
        }
        arrayList3.addAll(linkedList);
        mutableStateFlow.setValue(arrayList3);
        return Unit.f175455a;
    }
}
