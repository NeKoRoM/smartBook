package com.kursx.smartbook.search;

import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.search.p219vm.SearchVMEvent;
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

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$launchAndCollect$2"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.search.SearchFragment$onViewCreated$$inlined$launchAndCollect$default$1", m151441f = "SearchFragment.kt", m151442l = {59}, m151443m = "invokeSuspend")
public final class SearchFragment$onViewCreated$$inlined$launchAndCollect$default$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f114316l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f114317m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f114318n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ SearchFragment f114319o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ ChapterModel f114320p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SearchFragment$onViewCreated$$inlined$launchAndCollect$default$1(Flow flow, Continuation continuation, SearchFragment searchFragment, ChapterModel chapterModel) {
        super(2, continuation);
        this.f114318n = flow;
        this.f114319o = searchFragment;
        this.f114320p = chapterModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SearchFragment$onViewCreated$$inlined$launchAndCollect$default$1 searchFragment$onViewCreated$$inlined$launchAndCollect$default$1 = new SearchFragment$onViewCreated$$inlined$launchAndCollect$default$1(this.f114318n, continuation, this.f114319o, this.f114320p);
        searchFragment$onViewCreated$$inlined$launchAndCollect$default$1.f114317m = obj;
        return searchFragment$onViewCreated$$inlined$launchAndCollect$default$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SearchFragment$onViewCreated$$inlined$launchAndCollect$default$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114316l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f114317m;
            Flow flow = this.f114318n;
            final SearchFragment searchFragment = this.f114319o;
            final ChapterModel chapterModel = this.f114320p;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.search.SearchFragment$onViewCreated$$inlined$launchAndCollect$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    searchFragment.m105952r0().m108184l(new SearchVMEvent.InitBook(chapterModel, (ReaderUIState) obj2));
                    return Unit.f175455a;
                }
            };
            this.f114316l = 1;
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
