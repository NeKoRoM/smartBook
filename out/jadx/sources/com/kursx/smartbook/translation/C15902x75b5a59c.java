package com.kursx.smartbook.translation;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: renamed from: com.kursx.smartbook.translation.TranslationLimitFragment$onViewCreated$lambda$2$$inlined$awaitFirst$default$1 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n¨\u0006\u0003"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;", "com/kursx/smartbook/shared/extensions/KotlinExtensionsKt$awaitFirst$1"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.translation.TranslationLimitFragment$onViewCreated$lambda$2$$inlined$awaitFirst$default$1", m151441f = "TranslationLimitFragment.kt", m151442l = {66}, m151443m = "invokeSuspend")
public final class C15902x75b5a59c extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f119928l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f119929m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Flow f119930n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ TranslationLimitFragment f119931o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15902x75b5a59c(Flow flow, Continuation continuation, TranslationLimitFragment translationLimitFragment) {
        super(2, continuation);
        this.f119930n = flow;
        this.f119931o = translationLimitFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        C15902x75b5a59c c15902x75b5a59c = new C15902x75b5a59c(this.f119930n, continuation, this.f119931o);
        c15902x75b5a59c.f119929m = obj;
        return c15902x75b5a59c;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((C15902x75b5a59c) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f119928l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            final CoroutineScope coroutineScope = (CoroutineScope) this.f119929m;
            Flow flow = this.f119930n;
            final TranslationLimitFragment translationLimitFragment = this.f119931o;
            FlowCollector flowCollector = new FlowCollector() { // from class: com.kursx.smartbook.translation.TranslationLimitFragment$onViewCreated$lambda$2$$inlined$awaitFirst$default$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    ((Boolean) obj2).booleanValue();
                    translationLimitFragment.m110095l0();
                    CoroutineScopeKt.m158412f(coroutineScope, null, 1, null);
                    return Unit.f175455a;
                }
            };
            this.f119928l = 1;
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
