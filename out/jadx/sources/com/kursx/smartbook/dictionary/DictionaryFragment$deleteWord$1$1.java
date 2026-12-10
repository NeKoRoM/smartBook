package com.kursx.smartbook.dictionary;

import com.kursx.smartbook.dictionary.adapters.WordCardsAdapter;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.dictionary.DictionaryFragment$deleteWord$1$1", m151441f = "DictionaryFragment.kt", m151442l = {441}, m151443m = "invokeSuspend")
final class DictionaryFragment$deleteWord$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f108493l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ DictionaryFragment f108494m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f108495n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    DictionaryFragment$deleteWord$1$1(DictionaryFragment dictionaryFragment, int i3, Continuation continuation) {
        super(2, continuation);
        this.f108494m = dictionaryFragment;
        this.f108495n = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new DictionaryFragment$deleteWord$1$1(this.f108494m, this.f108495n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((DictionaryFragment$deleteWord$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f108493l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordCardsAdapter wordCardsAdapterM102101s0 = this.f108494m.m102101s0();
            int i4 = this.f108495n;
            this.f108493l = 1;
            if (wordCardsAdapterM102101s0.mo102290m(i4, this) == objF) {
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
