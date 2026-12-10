package com.kursx.smartbook.offline;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.p211db.repository.EmphasisRepository;
import com.kursx.smartbook.p211db.table.EmphasisEntity;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\u0010\u0000\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0001j\b\u0012\u0004\u0012\u00020\u0002`\u00032\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005H\n"}, m150671d2 = {"<anonymous>", "Ljava/util/ArrayList;", "Lcom/kursx/smartbook/db/table/EmphasisEntity;", "Lkotlin/collections/ArrayList;", "it", "Lkotlin/Function1;", "", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.EmphasisManager$click$4$1", m151441f = "EmphasisManager.kt", m151442l = {IronSourceConstants.FIRST_INSTANCE_RESULT}, m151443m = "invokeSuspend")
final class EmphasisManager$click$4$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super ArrayList<EmphasisEntity>>, Object> {

    /* JADX INFO: renamed from: l */
    int f111546l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ EmphasisManager f111547m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    EmphasisManager$click$4$1(EmphasisManager emphasisManager, Continuation continuation) {
        super(2, continuation);
        this.f111547m = emphasisManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new EmphasisManager$click$4$1(this.f111547m, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((EmphasisManager$click$4$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111546l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            EmphasisRepository emphasisRepository = this.f111547m.emphasisRepository;
            this.f111546l = 1;
            obj = emphasisRepository.m101584e(this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type java.util.ArrayList<com.kursx.smartbook.db.table.EmphasisEntity>");
        return (ArrayList) obj;
    }
}
