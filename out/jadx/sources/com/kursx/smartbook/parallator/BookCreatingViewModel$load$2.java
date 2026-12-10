package com.kursx.smartbook.parallator;

import android.content.Context;
import com.kursx.smartbook.common.FileExtension;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.model.BookConfig;
import com.kursx.smartbook.shared.model.ChapterConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "Lcom/kursx/smartbook/db/table/BookEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.parallator.BookCreatingViewModel$load$2", m151441f = "BookCreatingViewModel.kt", m151442l = {68}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class BookCreatingViewModel$load$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super BookEntity>, Object> {

    /* JADX INFO: renamed from: l */
    Object f112228l;

    /* JADX INFO: renamed from: m */
    int f112229m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookCreatingViewModel f112230n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ Context f112231o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BookCreatingViewModel$load$2(BookCreatingViewModel bookCreatingViewModel, Context context, Continuation continuation) {
        super(2, continuation);
        this.f112230n = bookCreatingViewModel;
        this.f112231o = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BookCreatingViewModel$load$2(this.f112230n, this.f112231o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((BookCreatingViewModel$load$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f112229m;
        if (i3 != 0) {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            BookEntity bookEntity = (BookEntity) this.f112228l;
            ResultKt.m150695b(obj);
            return bookEntity;
        }
        ResultKt.m150695b(obj);
        String str = StringUtil.f107087a.m101068k(this.f112230n.getBookName()) + "_" + new Date().getTime();
        String str2 = str + FileExtension.TXT;
        BookCreatingViewModel bookCreatingViewModel = this.f112230n;
        bookCreatingViewModel.m104846x(str, bookCreatingViewModel.mo104687q().getItems());
        BooksRepository booksRepository = this.f112230n.getBooksRepository();
        String strM104840p = this.f112230n.getLanguage();
        String strM104835j = this.f112230n.getBookName();
        String str3 = (String) this.f112230n.getAuthor().getValue();
        ArrayList items = this.f112230n.mo104687q().getItems();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(items, 10));
        Iterator it = items.iterator();
        while (it.hasNext()) {
            arrayList.add(new ChapterConfig(((ChapterItem) it.next()).getName(), 0, 0, null, null, 30, null));
        }
        BookEntity bookEntityM101566a = booksRepository.m101566a(strM104840p, strM104835j, str3, str2, new BookConfig(arrayList), (64 & 32) != 0 ? null : (String) this.f112230n.getEncoding().getValue(), (64 & 64) != 0 ? null : null, (64 & 128) != 0 ? "(\n\n|\r\n\r\n)" : (String) this.f112230n.getSplitter().getValue());
        BookCreatingViewModel bookCreatingViewModel2 = this.f112230n;
        Context context = this.f112231o;
        File fileM101115k = bookCreatingViewModel2.getFilesManager().m101115k(bookEntityM101566a.m101719x());
        this.f112228l = bookEntityM101566a;
        this.f112229m = 1;
        return bookCreatingViewModel2.m104833h(fileM101115k, context, this) == objF ? objF : bookEntityM101566a;
    }
}
