package com.kursx.smartbook.offline;

import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.WordTranslationWorker$processSublist$1", m151441f = "WordTranslationWorker.kt", m151442l = {285}, m151443m = "invokeSuspend")
final class WordTranslationWorker$processSublist$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f111876l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordTranslationWorker f111877m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f111878n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f111879o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ Translator f111880p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordTranslationWorker$processSublist$1(WordTranslationWorker wordTranslationWorker, String str, Direction direction, Translator translator, Continuation continuation) {
        super(2, continuation);
        this.f111877m = wordTranslationWorker;
        this.f111878n = str;
        this.f111879o = direction;
        this.f111880p = translator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordTranslationWorker$processSublist$1(this.f111877m, this.f111878n, this.f111879o, this.f111880p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordTranslationWorker$processSublist$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111876l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            NotTranslatableRepository notTranslatableRepository = this.f111877m.notTranslatableRepository;
            String str = this.f111878n;
            Direction direction = this.f111879o;
            String id = this.f111880p.getId();
            this.f111876l = 1;
            if (notTranslatableRepository.m101310d(str, direction, id, this) == objF) {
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
