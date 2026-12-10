package com.kursx.smartbook.known.words.store;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.store.KnownWordsExecutor$showWords$1", m151441f = "KnownWordsExecutor.kt", m151442l = {IronSourceConstants.REGISTER_TRIGGER_FAIL, IronSourceConstants.SET_NETWORK_DATA}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class KnownWordsExecutor$showWords$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f110826l;

    /* JADX INFO: renamed from: m */
    Object f110827m;

    /* JADX INFO: renamed from: n */
    Object f110828n;

    /* JADX INFO: renamed from: o */
    int f110829o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ KnownWordsExecutor f110830p;

    /* JADX INFO: renamed from: q */
    final /* synthetic */ Direction f110831q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsExecutor$showWords$1(KnownWordsExecutor knownWordsExecutor, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f110830p = knownWordsExecutor;
        this.f110831q = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KnownWordsExecutor$showWords$1(this.f110830p, this.f110831q, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KnownWordsExecutor$showWords$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Direction direction;
        KnownWordsExecutor knownWordsExecutor;
        KnownWordsExecutor knownWordsExecutor2;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110829o;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                knownWordsExecutor = (KnownWordsExecutor) this.f110828n;
                direction = (Direction) this.f110827m;
                knownWordsExecutor2 = (KnownWordsExecutor) this.f110826l;
                ResultKt.m150695b(obj);
            }
            knownWordsExecutor.m55283d(new KnownWordsStore.Message.ShowWords((List) obj));
            knownWordsExecutor2.m55283d(new KnownWordsStore.Message.ShowLanguage(direction.getFrom()));
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        KnownWordsRepository knownWordsRepository = this.f110830p.repository;
        Direction direction2 = this.f110831q;
        this.f110829o = 1;
        obj = knownWordsRepository.mo101294f(direction2, this);
        if (obj == objF) {
            return objF;
        }
        if (((List) obj).isEmpty()) {
            obj = null;
        }
        if (((List) obj) != null) {
            KnownWordsExecutor knownWordsExecutor3 = this.f110830p;
            direction = this.f110831q;
            KnownWordsRepository knownWordsRepository2 = knownWordsExecutor3.repository;
            this.f110826l = knownWordsExecutor3;
            this.f110827m = direction;
            this.f110828n = knownWordsExecutor3;
            this.f110829o = 2;
            Object objMo101294f = knownWordsRepository2.mo101294f(direction, this);
            if (objMo101294f == objF) {
                return objF;
            }
            knownWordsExecutor = knownWordsExecutor3;
            obj = objMo101294f;
            knownWordsExecutor2 = knownWordsExecutor;
            knownWordsExecutor.m55283d(new KnownWordsStore.Message.ShowWords((List) obj));
            knownWordsExecutor2.m55283d(new KnownWordsStore.Message.ShowLanguage(direction.getFrom()));
        }
        return Unit.f175455a;
    }
}
