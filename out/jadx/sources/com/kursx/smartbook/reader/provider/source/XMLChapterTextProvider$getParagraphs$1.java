package com.kursx.smartbook.reader.provider.source;

import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.model.ChapterConfig;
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

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.source.XMLChapterTextProvider$getParagraphs$1", m151441f = "XMLChapterTextProvider.kt", m151442l = {}, m151443m = "invokeSuspend")
final class XMLChapterTextProvider$getParagraphs$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f114008l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ XMLChapterTextProvider f114009m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ List f114010n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    XMLChapterTextProvider$getParagraphs$1(XMLChapterTextProvider xMLChapterTextProvider, List list, Continuation continuation) {
        super(2, continuation);
        this.f114009m = xMLChapterTextProvider;
        this.f114010n = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new XMLChapterTextProvider$getParagraphs$1(this.f114009m, this.f114010n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((XMLChapterTextProvider$getParagraphs$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.m151432f();
        if (this.f114008l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        BookConfig bookConfigM101703f = this.f114009m.getBook().m101703f();
        ChapterConfig chapterConfigM108831e = bookConfigM101703f.m108831e(this.f114009m.getChaptersPath());
        if (chapterConfigM108831e.getParagraphsSize() != this.f114010n.size()) {
            chapterConfigM108831e.m108853m(this.f114010n.size());
            this.f114009m.getBook().m101680M(bookConfigM101703f);
            this.f114009m.getBooksDao().mo101438d(this.f114009m.getBook());
        }
        return Unit.f175455a;
    }
}
