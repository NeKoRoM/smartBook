package com.kursx.smartbook.chapters.statistics.word;

import android.widget.TextView;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.words.count.BookWordsDto;
import java.util.Collection;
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
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog$configureWordStatistics$2", m151441f = "WordStatisticsDialog.kt", m151442l = {}, m151443m = "invokeSuspend")
final class WordStatisticsDialog$configureWordStatistics$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f106968l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ WordStatisticsDialog f106969m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookWordsDto f106970n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    WordStatisticsDialog$configureWordStatistics$2(WordStatisticsDialog wordStatisticsDialog, BookWordsDto bookWordsDto, Continuation continuation) {
        super(2, continuation);
        this.f106969m = wordStatisticsDialog;
        this.f106970n = bookWordsDto;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new WordStatisticsDialog$configureWordStatistics$2(this.f106969m, this.f106970n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((WordStatisticsDialog$configureWordStatistics$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f106968l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        TextView textView = this.f106969m.m100958v0().f106835k;
        int size = this.f106970n.getWordsCount().size();
        Collection collectionValues = this.f106970n.getWordsCount().values();
        Intrinsics.m151743i(collectionValues, "<get-values>(...)");
        textView.setText(size + " / " + CollectionsKt.m151117e1(collectionValues));
        TextView numberWordsDescription = this.f106969m.m100958v0().f106836l;
        Intrinsics.m151743i(numberWordsDescription, "numberWordsDescription");
        ViewExtensionsKt.m108797r(numberWordsDescription);
        return Unit.f175455a;
    }
}
