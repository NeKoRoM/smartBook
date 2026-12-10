package com.kursx.smartbook.search.p219vm;

import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import com.kursx.smartbook.shared.model.ChapterConfig;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.search.vm.SearchViewModel$search$1", m151441f = "SearchViewModel.kt", m151442l = {48}, m151443m = "invokeSuspend")
@SourceDebugExtension
final class SearchViewModel$search$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f114390l;

    /* JADX INFO: renamed from: m */
    private /* synthetic */ Object f114391m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ SearchViewModel f114392n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ boolean f114393o;

    /* JADX INFO: renamed from: p */
    final /* synthetic */ String f114394p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SearchViewModel$search$1(SearchViewModel searchViewModel, boolean z2, String str, Continuation continuation) {
        super(2, continuation);
        this.f114392n = searchViewModel;
        this.f114393o = z2;
        this.f114394p = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final SearchVMEffect m106007o() {
        return SearchVMEffect.ShowProgress.f114374a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final SearchVMEffect m106008t(BookException bookException) {
        return new SearchVMEffect.Error(bookException);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final SearchVMEffect m106009u() {
        return SearchVMEffect.HideProgress.f114372a;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        SearchViewModel$search$1 searchViewModel$search$1 = new SearchViewModel$search$1(this.f114392n, this.f114393o, this.f114394p, continuation);
        searchViewModel$search$1.f114391m = obj;
        return searchViewModel$search$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((SearchViewModel$search$1) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f114390l;
        if (i3 == 0) {
            ResultKt.m150695b(obj);
            CoroutineScope coroutineScope2 = (CoroutineScope) this.f114391m;
            this.f114391m = coroutineScope2;
            this.f114390l = 1;
            if (DelayKt.m158438b(800L, this) == objF) {
                return objF;
            }
            coroutineScope = coroutineScope2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            coroutineScope = (CoroutineScope) this.f114391m;
            ResultKt.m150695b(obj);
        }
        this.f114392n.m108183k(new Function0() { // from class: com.kursx.smartbook.search.vm.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SearchViewModel$search$1.m106007o();
            }
        });
        try {
            ChapterModel chapterModel = null;
            if (this.f114393o) {
                ChapterModel chapterModel2 = this.f114392n.chapterModel;
                if (chapterModel2 == null) {
                    Intrinsics.m151734B("chapterModel");
                } else {
                    chapterModel = chapterModel2;
                }
                BookEntity bookEntity = chapterModel.getBookEntity();
                ArrayList<ChapterConfig> arrayListM108830c = bookEntity.m101703f().m108830c();
                SearchViewModel searchViewModel = this.f114392n;
                String str = this.f114394p;
                for (ChapterConfig chapterConfig : arrayListM108830c) {
                    BookmarksDao bookmarksDao = searchViewModel.bookmarksDao;
                    String filename = bookEntity.getFilename();
                    String chapterPath = chapterConfig.getChapterPath();
                    Intrinsics.m151741g(chapterPath);
                    searchViewModel.m105999v(coroutineScope, str, ReaderViewModel.INSTANCE.m105776b(bookEntity, bookmarksDao.mo101418m(filename, chapterPath, 0L), searchViewModel.prefs), true);
                }
            } else {
                ChapterModel chapterModel3 = this.f114392n.chapterModel;
                if (chapterModel3 == null) {
                    Intrinsics.m151734B("chapterModel");
                    chapterModel3 = null;
                }
                CollectionsKt.m151033e(chapterModel3);
                SearchViewModel searchViewModel2 = this.f114392n;
                String str2 = this.f114394p;
                ChapterModel chapterModel4 = searchViewModel2.chapterModel;
                if (chapterModel4 == null) {
                    Intrinsics.m151734B("chapterModel");
                } else {
                    chapterModel = chapterModel4;
                }
                searchViewModel2.m105999v(coroutineScope, str2, chapterModel, false);
            }
        } catch (BookException e3) {
            e3.m101338b();
            this.f114392n.m108183k(new Function0() { // from class: com.kursx.smartbook.search.vm.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return SearchViewModel$search$1.m106008t(e3);
                }
            });
        }
        this.f114392n.m108183k(new Function0() { // from class: com.kursx.smartbook.search.vm.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SearchViewModel$search$1.m106009u();
            }
        });
        return Unit.f175455a;
    }
}
