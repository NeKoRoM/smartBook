package org.jetbrains.compose.resources.plural;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\u008a@"}, m150671d2 = {"<anonymous>", "Lorg/jetbrains/compose/resources/plural/PluralRuleList;"}, m150672k = 3, m150673mv = {1, 9, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "org.jetbrains.compose.resources.plural.PluralRuleList$Companion$getInstance$3", m151441f = "PluralRuleList.kt", m151442l = {}, m151443m = "invokeSuspend")
final class PluralRuleList$Companion$getInstance$3 extends SuspendLambda implements Function1<Continuation<? super PluralRuleList>, Object> {

    /* JADX INFO: renamed from: l */
    int f186237l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ int f186238m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PluralRuleList$Companion$getInstance$3(int i3, Continuation continuation) {
        super(1, continuation);
        this.f186238m = i3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Continuation continuation) {
        return new PluralRuleList$Companion$getInstance$3(this.f186238m, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation continuation) {
        return ((PluralRuleList$Companion$getInstance$3) create(continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f186237l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        return PluralRuleList.INSTANCE.m163766c(this.f186238m);
    }
}
