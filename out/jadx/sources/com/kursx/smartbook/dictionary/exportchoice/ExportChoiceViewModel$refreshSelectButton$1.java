package com.kursx.smartbook.dictionary.exportchoice;

import com.kursx.smartbook.dictionary.exportchoice.adapters.ExportChoiceItem;
import com.kursx.smartbook.dictionary.exportchoice.adapters.ExportChoiceWordItem;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.exportchoice.ExportChoiceViewModel$refreshSelectButton$1", m151441f = "ExportChoiceViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class ExportChoiceViewModel$refreshSelectButton$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108912l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ExportChoiceViewModel f108913m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ExportChoiceViewModel$refreshSelectButton$1(ExportChoiceViewModel exportChoiceViewModel, Continuation continuation) {
        super(2, continuation);
        this.f108913m = exportChoiceViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ExportChoiceViewModel$refreshSelectButton$1(this.f108913m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ExportChoiceViewModel$refreshSelectButton$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f108912l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        MutableStateFlow mutableStateFlow = this.f108913m._selectButton;
        Iterable iterable = (Iterable) this.f108913m.getState().getValue();
        boolean z2 = true;
        if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
            Iterator it = iterable.iterator();
            loop0: while (it.hasNext()) {
                List items = ((ExportChoiceItem) it.next()).getItems();
                if (!(items instanceof Collection) || !items.isEmpty()) {
                    Iterator it2 = items.iterator();
                    while (it2.hasNext()) {
                        if (!((ExportChoiceWordItem) it2.next()).getIsSelected()) {
                            z2 = false;
                            break loop0;
                        }
                    }
                }
            }
        }
        mutableStateFlow.setValue(Boxing.m151433a(z2));
        return Unit.f175455a;
    }
}
