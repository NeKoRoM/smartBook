package com.kursx.smartbook.reader.controllers;

import androidx.recyclerview.widget.RecyclerView;
import com.kursx.smartbook.reader.layout.manager.PagesLayoutManager;
import com.kursx.smartbook.reader.layout.manager.ScrollLayoutManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.reader.controllers.ReaderViewController$drawBookData$$inlined$launchAndCollect$default$1 */
/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.controllers.ReaderViewController$drawBookData$$inlined$launchAndCollect$default$1", m151441f = "ReaderViewController.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class C15161xa3b4a380 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113117l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f113118m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f113119n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ RecyclerView.LayoutManager f113120o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ReaderViewController f113121p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15161xa3b4a380(Flow flow, Continuation continuation, RecyclerView.LayoutManager layoutManager, ReaderViewController readerViewController) {
        super(2, continuation);
        this.f113119n = flow;
        this.f113120o = layoutManager;
        this.f113121p = readerViewController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15161xa3b4a380 c15161xa3b4a380 = new C15161xa3b4a380(this.f113119n, continuation, this.f113120o, this.f113121p);
        c15161xa3b4a380.f113118m = obj;
        return c15161xa3b4a380;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15161xa3b4a380) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113117l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f113118m;
            Flow flow = this.f113119n;
            final RecyclerView.LayoutManager layoutManager = this.f113120o;
            final ReaderViewController readerViewController = this.f113121p;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.reader.controllers.ReaderViewController$drawBookData$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Integer numM105608U;
                    int iIntValue = ((Number) obj2).intValue();
                    RecyclerView.LayoutManager layoutManager2 = layoutManager;
                    if (layoutManager2 instanceof ScrollLayoutManager) {
                        int iFindFirstCompletelyVisibleItemPosition = ((ScrollLayoutManager) layoutManager2).findFirstCompletelyVisibleItemPosition();
                        int iFindLastCompletelyVisibleItemPosition = ((ScrollLayoutManager) layoutManager).findLastCompletelyVisibleItemPosition();
                        if (iIntValue < iFindFirstCompletelyVisibleItemPosition || iIntValue > iFindLastCompletelyVisibleItemPosition - 2) {
                            readerViewController.m105266K0(iIntValue);
                        }
                    } else if ((layoutManager2 instanceof PagesLayoutManager) && (numM105608U = ((PagesLayoutManager) layoutManager2).m105608U()) != null && iIntValue > numM105608U.intValue()) {
                        readerViewController.m105266K0(iIntValue);
                    }
                    return Unit.f175455a;
                }
            };
            this.f113117l = 1;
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
