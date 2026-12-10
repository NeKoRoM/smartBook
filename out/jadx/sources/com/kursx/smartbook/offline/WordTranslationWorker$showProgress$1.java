package com.kursx.smartbook.offline;

import androidx.work.Data;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.WordTranslationWorker$showProgress$1", m151441f = "WordTranslationWorker.kt", m151442l = {335}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class WordTranslationWorker$showProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111881l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordTranslationWorker f111882m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ float f111883n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordTranslationWorker$showProgress$1(WordTranslationWorker wordTranslationWorker, float f3, Continuation continuation) {
        super(2, continuation);
        this.f111882m = wordTranslationWorker;
        this.f111883n = f3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordTranslationWorker$showProgress$1(this.f111882m, this.f111883n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordTranslationWorker$showProgress$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111881l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            WordTranslationWorker wordTranslationWorker = this.f111882m;
            Pair[] pairArr = {TuplesKt.m150704a("PROGRESS", Boxing.m151436d(this.f111883n))};
            Data.Builder builder = new Data.Builder();
            Pair pair = pairArr[0];
            builder.m41881b((String) pair.m150681e(), pair.m150682f());
            Data dataM41880a = builder.m41880a();
            Intrinsics.m151743i(dataM41880a, "dataBuilder.build()");
            this.f111881l = 1;
            if (wordTranslationWorker.setProgress(dataM41880a, this) == objF) {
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
