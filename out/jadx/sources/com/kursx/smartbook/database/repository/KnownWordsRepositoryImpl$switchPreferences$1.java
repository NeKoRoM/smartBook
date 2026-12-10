package com.kursx.smartbook.database.repository;

import com.mbridge.msdk.playercommon.exoplayer2.extractor.p307ts.TsExtractor;
import java.util.Iterator;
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
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.database.repository.KnownWordsRepositoryImpl$switchPreferences$1", m151441f = "KnownWordsRepository.kt", m151442l = {TsExtractor.TS_STREAM_TYPE_DVBSUBS}, m151443m = "invokeSuspend")
final class KnownWordsRepositoryImpl$switchPreferences$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    Object f107550l;

    /* JADX INFO: renamed from: m */
    int f107551m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ KnownWordsRepositoryImpl f107552n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    KnownWordsRepositoryImpl$switchPreferences$1(KnownWordsRepositoryImpl knownWordsRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.f107552n = knownWordsRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new KnownWordsRepositoryImpl$switchPreferences$1(this.f107552n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((KnownWordsRepositoryImpl$switchPreferences$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Iterator it;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f107551m;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            it = this.f107552n.dataChangedFlow.values().iterator();
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) this.f107550l;
            ResultKt.m150695b(obj);
        }
        while (it.hasNext()) {
            Object next = it.next();
            Intrinsics.m151743i(next, "next(...)");
            this.f107550l = it;
            this.f107551m = 1;
            if (((MutableSharedFlow) next).emit("", this) == objF) {
                return objF;
            }
        }
        return Unit.f175455a;
    }
}
