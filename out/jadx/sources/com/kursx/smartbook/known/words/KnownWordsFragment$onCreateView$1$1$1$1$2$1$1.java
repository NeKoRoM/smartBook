package com.kursx.smartbook.known.words;

import androidx.fragment.app.FragmentActivity;
import com.kursx.smartbook.known.words.component.RootComponent;
import com.kursx.smartbook.known.words.store.KnownWordsStore;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.KnownWordsFragment$onCreateView$1$1$1$1$2$1$1", m151441f = "KnownWordsFragment.kt", m151442l = {136}, m151443m = "invokeSuspend")
final class KnownWordsFragment$onCreateView$1$1$1$1$2$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110689l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ KnownWordsFragment f110690m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ RootComponent.Child f110691n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ String f110692o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f110693p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsFragment$onCreateView$1$1$1$1$2$1$1(KnownWordsFragment knownWordsFragment, RootComponent.Child child, String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f110690m = knownWordsFragment;
        this.f110691n = child;
        this.f110692o = str;
        this.f110693p = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KnownWordsFragment$onCreateView$1$1$1$1$2$1$1(this.f110690m, this.f110691n, this.f110692o, this.f110693p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KnownWordsFragment$onCreateView$1$1$1$1$2$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110689l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            if (this.f110690m.m103706f0().mo101017a()) {
                ((RootComponent.Child.KnownWords) this.f110691n).getComponent().m103780h(new KnownWordsStore.Intent.Loading(true));
                FragmentActivity fragmentActivityRequireActivity = this.f110690m.requireActivity();
                Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
                Export export = new Export(fragmentActivityRequireActivity);
                String str = this.f110692o;
                String str2 = this.f110693p;
                this.f110689l = 1;
                if (export.m103690a(str, str2, this) == objF) {
                    return objF;
                }
            } else {
                this.f110690m.m103704d0().mo101024g();
            }
            return Unit.f175455a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        ((RootComponent.Child.KnownWords) this.f110691n).getComponent().m103780h(new KnownWordsStore.Intent.Loading(false));
        return Unit.f175455a;
    }
}
