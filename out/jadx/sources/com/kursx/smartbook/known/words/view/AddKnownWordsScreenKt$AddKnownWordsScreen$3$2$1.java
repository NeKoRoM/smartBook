package com.kursx.smartbook.known.words.view;

import androidx.compose.runtime.State;
import com.kursx.smartbook.known.words.add.AddKnownWordsStore;
import com.kursx.smartbook.known.words.component.AddKnownWordsComponent;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, m150671d2 = {"<anonymous>", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.view.AddKnownWordsScreenKt$AddKnownWordsScreen$3$2$1", m151441f = "AddKnownWordsScreen.kt", m151442l = {59}, m151443m = "invokeSuspend")
final class AddKnownWordsScreenKt$AddKnownWordsScreen$3$2$1 extends SuspendLambda implements Function1<Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f110898l;

    /* JADX INFO: renamed from: m */
    int f110899m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ AddKnownWordsComponent f110900n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Function2 f110901o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ State f110902p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddKnownWordsScreenKt$AddKnownWordsScreen$3$2$1(AddKnownWordsComponent addKnownWordsComponent, Function2 function2, State state, Continuation continuation) {
        super(1, continuation);
        this.f110900n = addKnownWordsComponent;
        this.f110901o = function2;
        this.f110902p = state;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new AddKnownWordsScreenKt$AddKnownWordsScreen$3$2$1(this.f110900n, this.f110901o, this.f110902p, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((AddKnownWordsScreenKt$AddKnownWordsScreen$3$2$1) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AddKnownWordsComponent addKnownWordsComponent;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110899m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            AddKnownWordsComponent addKnownWordsComponent2 = this.f110900n;
            Function2 function2 = this.f110901o;
            String language = AddKnownWordsScreenKt$AddKnownWordsScreen$3.m103887h(this.f110902p).getLanguage();
            this.f110898l = addKnownWordsComponent2;
            this.f110899m = 1;
            Object objInvoke = function2.invoke(language, this);
            if (objInvoke == objF) {
                return objF;
            }
            addKnownWordsComponent = addKnownWordsComponent2;
            obj = objInvoke;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            addKnownWordsComponent = (AddKnownWordsComponent) this.f110898l;
            ResultKt.m150695b(obj);
        }
        addKnownWordsComponent.m103773h(new AddKnownWordsStore.Intent.Import((String) obj));
        return Unit.f175455a;
    }
}
