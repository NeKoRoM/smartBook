package com.kursx.smartbook.offline;

import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.server.exception.CheckInternetConnection;
import com.kursx.smartbook.server.exception.ReversoStatusException;
import com.kursx.smartbook.server.reverso.ReversoResponse;
import com.kursx.smartbook.server.reverso.ReversoTranslator;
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

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/server/reverso/ReversoResponse;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.offline.WordTranslationWorker$loadFromBook$observable$2$4", m151441f = "WordTranslationWorker.kt", m151442l = {216}, m151443m = "invokeSuspend")
final class WordTranslationWorker$loadFromBook$observable$2$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ReversoResponse>, Object> {

    /* JADX INFO: renamed from: l */
    int f111871l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordTranslationWorker f111872m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ String f111873n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Direction f111874o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ BookEntity f111875p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordTranslationWorker$loadFromBook$observable$2$4(WordTranslationWorker wordTranslationWorker, String str, Direction direction, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f111872m = wordTranslationWorker;
        this.f111873n = str;
        this.f111874o = direction;
        this.f111875p = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordTranslationWorker$loadFromBook$observable$2$4(this.f111872m, this.f111873n, this.f111874o, this.f111875p, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordTranslationWorker$loadFromBook$observable$2$4) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws ReversoStatusException, CheckInternetConnection {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f111871l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            ReversoTranslator reversoTranslator = this.f111872m.reversoTranslator;
            String str = this.f111873n;
            Intrinsics.m151741g(str);
            Direction direction = this.f111874o;
            String strM101713r = this.f111875p.m101713r();
            this.f111871l = 1;
            obj = reversoTranslator.m106492u(str, direction, strM101713r, null, this);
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
