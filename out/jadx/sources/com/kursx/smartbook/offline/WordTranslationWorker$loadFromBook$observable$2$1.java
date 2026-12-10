package com.kursx.smartbook.offline;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.server.exception.GoogleHttpException;
import com.kursx.smartbook.server.exception.TranslationException;
import com.kursx.smartbook.server.google.GoogleWordTranslator;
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

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.WordTranslationWorker$loadFromBook$observable$2$1", m151441f = "WordTranslationWorker.kt", m151442l = {179}, m151443m = "invokeSuspend")
final class WordTranslationWorker$loadFromBook$observable$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Object>, Object> {

    /* JADX INFO: renamed from: l */
    int f111867l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordTranslationWorker f111868m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f111869n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f111870o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordTranslationWorker$loadFromBook$observable$2$1(WordTranslationWorker wordTranslationWorker, String str, Direction direction, Continuation continuation) {
        super(2, continuation);
        this.f111868m = wordTranslationWorker;
        this.f111869n = str;
        this.f111870o = direction;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordTranslationWorker$loadFromBook$observable$2$1(this.f111868m, this.f111869n, this.f111870o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordTranslationWorker$loadFromBook$observable$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111867l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                GoogleWordTranslator googleWordTranslator = this.f111868m.googleWordTranslator;
                String str = this.f111869n;
                Intrinsics.m151741g(str);
                Direction direction = this.f111870o;
                this.f111867l = 1;
                obj = googleWordTranslator.m106354i(str, direction, this);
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
        } catch (GoogleHttpException unused) {
            return Unit.f175455a;
        } catch (TranslationException e3) {
            e3.printStackTrace();
            return Unit.f175455a;
        }
    }
}
