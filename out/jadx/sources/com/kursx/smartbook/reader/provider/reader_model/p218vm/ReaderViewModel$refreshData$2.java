package com.kursx.smartbook.reader.provider.reader_model.p218vm;

import androidx.p504lifecycle.ViewModelKt;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.BookNotFound;
import com.kursx.smartbook.p211db.BookmarkNotFoundException;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.shared.LoggerKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
@DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$2", m151441f = "ReaderViewModel.kt", m151442l = {106}, m151443m = "invokeSuspend")
final class ReaderViewModel$refreshData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

    /* JADX INFO: renamed from: l */
    int f113927l;

    /* JADX INFO: renamed from: m */
    final /* synthetic */ ReaderViewModel f113928m;

    /* JADX INFO: renamed from: n */
    final /* synthetic */ int f113929n;

    /* JADX INFO: renamed from: o */
    final /* synthetic */ MutableSharedFlow f113930o;

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$2$1 */
    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$2$1", m151441f = "ReaderViewModel.kt", m151442l = {137}, m151443m = "invokeSuspend")
    static final class C152481 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f113931l;

        /* JADX INFO: renamed from: m */
        final /* synthetic */ ReaderViewModel f113932m;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ ChapterModel f113933n;

        /* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$2$1$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes8.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "word", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.reader_model.vm.ReaderViewModel$refreshData$2$1$1", m151441f = "ReaderViewModel.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f113934l;

            /* JADX INFO: renamed from: m */
            /* synthetic */ Object f113935m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ ReaderViewModel f113936n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(ReaderViewModel readerViewModel, Continuation continuation) {
                super(2, continuation);
                this.f113936n = readerViewModel;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: k */
            public static final ReaderViewModel.ReaderVMEffect m105801k(String str) {
                return new ReaderViewModel.ReaderVMEffect.RefreshHoldersWithWord(str);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f113936n, continuation);
                anonymousClass1.f113935m = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public final Object invoke(String str, Continuation continuation) {
                return ((AnonymousClass1) create(str, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f113934l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                final String str = (String) this.f113935m;
                this.f113936n.m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.x
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ReaderViewModel$refreshData$2.C152481.AnonymousClass1.m105801k(str);
                    }
                });
                return Unit.f175455a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C152481(ReaderViewModel readerViewModel, ChapterModel chapterModel, Continuation continuation) {
            super(2, continuation);
            this.f113932m = readerViewModel;
            this.f113933n = chapterModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new C152481(this.f113932m, this.f113933n, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C152481) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f113931l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow flowM159125z = FlowKt.m159125z(FlowKt.m159083O(this.f113932m.knownWordsRepository.mo101298j(this.f113933n.m101399a()), this.f113932m.recommendationsRepository.mo101622f(this.f113933n.getSourceLanguage()), this.f113932m.wordsRepository.mo101657f(this.f113933n.getSourceLanguage())));
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f113932m, null);
                this.f113931l = 1;
                if (FlowKt.m159110k(flowM159125z, anonymousClass1, this) == objF) {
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ReaderViewModel$refreshData$2(ReaderViewModel readerViewModel, int i3, MutableSharedFlow mutableSharedFlow, Continuation continuation) {
        super(2, continuation);
        this.f113928m = readerViewModel;
        this.f113929n = i3;
        this.f113930o = mutableSharedFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final ReaderViewModel.ReaderVMEffect m105798k() {
        return ReaderViewModel.ReaderVMEffect.HideLoadingDialog.f113899a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final ReaderViewModel.ReaderVMEffect m105799o(BookException bookException) {
        return new ReaderViewModel.ReaderVMEffect.ShowErrorDialog(bookException);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new ReaderViewModel$refreshData$2(this.f113928m, this.f113929n, this.f113930o, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
        return ((ReaderViewModel$refreshData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objF = IntrinsicsKt.m151432f();
        int i3 = this.f113927l;
        try {
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                BookmarksDao bookmarksDao = this.f113928m.bookmarksDao;
                int i4 = this.f113929n;
                this.f113927l = 1;
                obj = bookmarksDao.mo101420o(i4, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            Bookmark bookmark = (Bookmark) obj;
            if (bookmark == null) {
                throw BookmarkNotFoundException.f107635d;
            }
            BookEntity bookEntityMo101436b = this.f113928m.booksDao.mo101436b(bookmark.getBookFilename());
            if (bookEntityMo101436b == null) {
                throw BookNotFound.f107634d;
            }
            ReaderViewModel.Companion companion = ReaderViewModel.INSTANCE;
            ChapterModel chapterModelM105776b = companion.m105776b(bookEntityMo101436b, bookmark, this.f113928m.prefs);
            this.f113928m.lastBookmarkPosition = chapterModelM105776b.getBookmark().getCom.ironsource.v8.h.L java.lang.String();
            ReaderUIState readerUIStateM105775a = companion.m105775a(this.f113928m.prefs, this.f113928m.epubReaderFactory, this.f113928m.txtReaderFactory, this.f113928m.sbReaderFactory, this.f113928m.sb2ReaderFactory, this.f113928m.oldFb2ReaderFactory, this.f113928m.fb2ReaderFactory, chapterModelM105776b, this.f113930o, ViewModelKt.m31475a(this.f113928m));
            readerUIStateM105775a.m105677v();
            readerUIStateM105775a.m105679x();
            this.f113928m._uiState.setValue(readerUIStateM105775a);
            LoggerKt.m108354a(chapterModelM105776b.getBookEntity().getFilename() + ": " + chapterModelM105776b.getBookmark().getChapterPath() + " (" + chapterModelM105776b.m101399a() + ")");
            BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this.f113928m), null, null, new C152481(this.f113928m, chapterModelM105776b, null), 3, null);
            this.f113928m.googleOfflineTranslator.m110783e(chapterModelM105776b.m101399a());
            return Unit.f175455a;
        } catch (BookException e3) {
            e3.m101338b();
            this.f113928m.m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.v
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel$refreshData$2.m105798k();
                }
            });
            this.f113928m.m108183k(new Function0() { // from class: com.kursx.smartbook.reader.provider.reader_model.vm.w
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ReaderViewModel$refreshData$2.m105799o(e3);
                }
            });
        }
    }
}
