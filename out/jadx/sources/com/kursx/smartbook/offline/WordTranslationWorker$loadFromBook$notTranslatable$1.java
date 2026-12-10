package com.kursx.smartbook.offline;

import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import java.util.HashSet;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.WordTranslationWorker$loadFromBook$notTranslatable$1", m151441f = "WordTranslationWorker.kt", m151442l = {149}, m151443m = "invokeSuspend")
final class WordTranslationWorker$loadFromBook$notTranslatable$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends String>>, Object> {

    /* JADX INFO: renamed from: l */
    int f111863l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordTranslationWorker f111864m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ Direction f111865n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Translator f111866o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordTranslationWorker$loadFromBook$notTranslatable$1(WordTranslationWorker wordTranslationWorker, Direction direction, Translator translator, Continuation continuation) {
        super(2, continuation);
        this.f111864m = wordTranslationWorker;
        this.f111865n = direction;
        this.f111866o = translator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordTranslationWorker$loadFromBook$notTranslatable$1(this.f111864m, this.f111865n, this.f111866o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordTranslationWorker$loadFromBook$notTranslatable$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111863l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            NotTranslatableRepository notTranslatableRepository = this.f111864m.notTranslatableRepository;
            HashSet hashSet = this.f111864m.filtered;
            Direction direction = this.f111865n;
            String id = this.f111866o.getId();
            this.f111863l = 1;
            obj = notTranslatableRepository.m101309c(hashSet, direction, id, this);
            if (obj == objF) {
                return objF;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
        }
        return obj;
    }
}
