package com.kursx.smartbook.search;

import android.content.Context;
import android.widget.ProgressBar;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.BookExceptionKt;
import com.kursx.smartbook.search.p219vm.SearchVMEffect;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.search.SearchFragment$onViewCreated$$inlined$launchAndCollect$default$2", m151441f = "SearchFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class SearchFragment$onViewCreated$$inlined$launchAndCollect$default$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f114324l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f114325m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f114326n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SearchFragment f114327o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragment$onViewCreated$$inlined$launchAndCollect$default$2(Flow flow, Continuation continuation, SearchFragment searchFragment) {
        super(2, continuation);
        this.f114326n = flow;
        this.f114327o = searchFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SearchFragment$onViewCreated$$inlined$launchAndCollect$default$2 searchFragment$onViewCreated$$inlined$launchAndCollect$default$2 = new SearchFragment$onViewCreated$$inlined$launchAndCollect$default$2(this.f114326n, continuation, this.f114327o);
        searchFragment$onViewCreated$$inlined$launchAndCollect$default$2.f114325m = obj;
        return searchFragment$onViewCreated$$inlined$launchAndCollect$default$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SearchFragment$onViewCreated$$inlined$launchAndCollect$default$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114324l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f114325m;
            Flow flow = this.f114326n;
            final SearchFragment searchFragment = this.f114327o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.search.SearchFragment$onViewCreated$$inlined$launchAndCollect$default$2.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    SearchVMEffect searchVMEffect = (SearchVMEffect) obj2;
                    SearchAdapter searchAdapter = null;
                    if (searchVMEffect instanceof SearchVMEffect.ItemFound) {
                        SearchAdapter searchAdapter2 = searchFragment.adapter;
                        if (searchAdapter2 == null) {
                            Intrinsics.m151734B("adapter");
                        } else {
                            searchAdapter = searchAdapter2;
                        }
                        searchAdapter.m105938i(((SearchVMEffect.ItemFound) searchVMEffect).getItem());
                    } else if (searchVMEffect instanceof SearchVMEffect.HideProgress) {
                        ProgressBar progress = searchFragment.m105950j0().f114365f;
                        Intrinsics.m151743i(progress, "progress");
                        ViewExtensionsKt.m108795p(progress);
                    } else if (searchVMEffect instanceof SearchVMEffect.ShowProgress) {
                        ProgressBar progress2 = searchFragment.m105950j0().f114365f;
                        Intrinsics.m151743i(progress2, "progress");
                        ViewExtensionsKt.m108797r(progress2);
                    } else {
                        if (!(searchVMEffect instanceof SearchVMEffect.Error)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        searchFragment.m105950j0().f114363d.setTextColor(-65536);
                        Context contextRequireContext = searchFragment.requireContext();
                        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                        BookException error = ((SearchVMEffect.Error) searchVMEffect).getError();
                        Context contextRequireContext2 = searchFragment.requireContext();
                        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                        ContextExtensionsKt.m101034f(contextRequireContext, BookExceptionKt.m101339a(error, contextRequireContext2), 0, 2, null);
                    }
                    return Unit.f175455a;
                }
            };
            this.f114324l = 1;
            if (flow.collect(flowCollector, this) == objF) {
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
