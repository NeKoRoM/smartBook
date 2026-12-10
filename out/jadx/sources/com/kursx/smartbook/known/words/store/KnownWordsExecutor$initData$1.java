package com.kursx.smartbook.known.words.store;

import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.entities.Direction;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.known.words.store.KnownWordsExecutor$initData$1", m151441f = "KnownWordsExecutor.kt", m151442l = {48, IronSourceConstants.SET_META_DATA_AFTER_INIT}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class KnownWordsExecutor$initData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f110815l;

    /* JADX INFO: renamed from: m */
    int f110816m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ KnownWordsExecutor f110817n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f110818o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsExecutor$initData$1(KnownWordsExecutor knownWordsExecutor, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f110817n = knownWordsExecutor;
        this.f110818o = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KnownWordsExecutor$initData$1(this.f110817n, this.f110818o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KnownWordsExecutor$initData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        KnownWordsExecutor knownWordsExecutor;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f110816m;
        if (i3 != 0) {
            if (i3 == 1) {
                ResultKt.m150695b(obj);
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                knownWordsExecutor = (KnownWordsExecutor) this.f110815l;
                ResultKt.m150695b(obj);
            }
            knownWordsExecutor.m55283d(new KnownWordsStore.Message.ShowWords((List) obj));
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        KnownWordsRepository knownWordsRepository = this.f110817n.repository;
        this.f110816m = 1;
        obj = knownWordsRepository.mo101290b(this);
        if (obj == objF) {
            return objF;
        }
        KnownWordsExecutor knownWordsExecutor2 = this.f110817n;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) obj) {
            if (Intrinsics.m151739e(((Direction) obj2).getTo(), knownWordsExecutor2.preferences.m104959v())) {
                arrayList.add(obj2);
            }
        }
        this.f110817n.m55283d(new KnownWordsStore.Message.InitLanguages(arrayList));
        if (!arrayList.isEmpty()) {
            KnownWordsExecutor knownWordsExecutor3 = this.f110817n;
            KnownWordsRepository knownWordsRepository2 = knownWordsExecutor3.repository;
            Direction direction = this.f110818o;
            if (direction == null) {
                direction = (Direction) CollectionsKt.m151148u0(arrayList);
            }
            this.f110815l = knownWordsExecutor3;
            this.f110816m = 2;
            Object objMo101294f = knownWordsRepository2.mo101294f(direction, this);
            if (objMo101294f == objF) {
                return objF;
            }
            knownWordsExecutor = knownWordsExecutor3;
            obj = objMo101294f;
            knownWordsExecutor.m55283d(new KnownWordsStore.Message.ShowWords((List) obj));
        }
        return Unit.f175455a;
    }
}
