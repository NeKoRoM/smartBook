package com.kursx.smartbook.chapters;

import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.files.Files;
import java.io.File;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.chapters.ChaptersActivity$onCreate$1$3$1$1", m151441f = "ChaptersActivity.kt", m151442l = {}, m151443m = "invokeSuspend")
final class ChaptersActivity$onCreate$1$3$1$1 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Integer>, Object> {

    /* JADX INFO: renamed from: l */
    int f106672l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ChaptersActivity f106673m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ BookEntity f106674n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ChaptersActivity$onCreate$1$3$1$1(ChaptersActivity chaptersActivity, BookEntity bookEntity, Continuation continuation) {
        super(2, continuation);
        this.f106673m = chaptersActivity;
        this.f106674n = bookEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ChaptersActivity$onCreate$1$3$1$1(this.f106673m, this.f106674n, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public final Object invoke(Function1 function1, Continuation continuation) {
        return ((ChaptersActivity$onCreate$1$3$1$1) create(function1, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        IntrinsicsKt.m151432f();
        if (this.f106672l != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.m150695b(obj);
        Files files = Files.f118226a;
        files.m108814g(this.f106673m.m100791P0().m101111f(this.f106674n.getFilename()), this.f106673m.m100791P0().m101111f("restarted_" + this.f106674n.getFilename()));
        File fileM101090h = this.f106673m.m100791P0().getDirectoriesManager().m101090h(this.f106674n.m101713r());
        if (fileM101090h.exists()) {
            files.m108814g(fileM101090h, this.f106673m.m100791P0().getDirectoriesManager().m101090h("restarted_" + this.f106674n.m101713r()));
        }
        BooksDao booksDao = this.f106673m.m100788M0().getBooksDao();
        BookEntity bookEntity = this.f106674n;
        bookEntity.m101684Q("restarted_" + bookEntity.getFilename());
        return Boxing.m151437e(booksDao.mo101438d(bookEntity));
    }
}
