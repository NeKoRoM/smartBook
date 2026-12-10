package com.kursx.smartbook.known.words.add;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
import java.util.Locale;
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
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.add.AddKnownWordsExecutor$importWords$1$1$1", m151441f = "AddKnownWordsExecutor.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL}, m151443m = "invokeSuspend")
final class AddKnownWordsExecutor$importWords$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f110718l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ AddKnownWordsExecutor f110719m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f110720n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f110721o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AddKnownWordsExecutor$importWords$1$1$1(AddKnownWordsExecutor addKnownWordsExecutor, String str, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f110719m = addKnownWordsExecutor;
        this.f110720n = str;
        this.f110721o = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new AddKnownWordsExecutor$importWords$1$1$1(this.f110719m, this.f110720n, this.f110721o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((AddKnownWordsExecutor$importWords$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110718l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            KnownWordsRepository knownWordsRepository = this.f110719m.repository;
            String lowerCase = this.f110720n.toLowerCase(Locale.ROOT);
            Intrinsics.m151743i(lowerCase, "toLowerCase(...)");
            Direction direction = this.f110721o;
            this.f110718l = 1;
            if (knownWordsRepository.mo101301m(lowerCase, direction, this) == objF) {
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
