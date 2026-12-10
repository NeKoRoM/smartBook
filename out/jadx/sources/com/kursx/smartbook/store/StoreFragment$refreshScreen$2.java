package com.kursx.smartbook.store;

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

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.store.StoreFragment$refreshScreen$2", m151441f = "StoreFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
final class StoreFragment$refreshScreen$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f119233l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ StoreFragment f119234m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    StoreFragment$refreshScreen$2(StoreFragment storeFragment, Continuation continuation) {
        super(2, continuation);
        this.f119234m = storeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new StoreFragment$refreshScreen$2(this.f119234m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((StoreFragment$refreshScreen$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f119233l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        if (this.f119234m.isAdded()) {
            if (((Boolean) this.f119234m.restrictedAccessFlow.getValue()).booleanValue()) {
                this.f119234m.m109399G0();
            } else {
                StoreAdapter storeAdapter = this.f119234m.listAdapter;
                if (storeAdapter == null) {
                    Intrinsics.m151734B("listAdapter");
                    storeAdapter = null;
                }
                storeAdapter.notifyItemChanged(0);
                this.f119234m.m109401I0();
            }
        }
        return Unit.f175455a;
    }
}
