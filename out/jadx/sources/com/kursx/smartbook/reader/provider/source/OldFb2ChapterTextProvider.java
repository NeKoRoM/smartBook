package com.kursx.smartbook.reader.provider.source;

import com.json.C14170v8;
import com.kursx.fb2.FictionBook;
import com.kursx.fb2.Section;
import com.kursx.fb2.Tag;
import com.kursx.smartbook.book.text.Fb2BookTextProviderKt;
import com.kursx.smartbook.p211db.ChapterNotFound;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.prefs.Preferences;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.List;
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
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u0016H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u001cH\u0016¢\u0006\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R&\u0010&\u001a\u0012\u0012\u0004\u0012\u00020\u00150\u0014j\b\u0012\u0004\u0012\u00020\u0015`\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010%¨\u0006'"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/source/OldFb2ChapterTextProvider;", "Lcom/kursx/smartbook/reader/provider/source/XMLChapterTextProvider;", "Lcom/kursx/fb2/FictionBook;", "fb2", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "dividingRepository", "<init>", "(Lcom/kursx/fb2/FictionBook;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/table/Bookmark;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/prefs/Preferences;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/db/repository/DividingRepository;)V", "Ljava/util/ArrayList;", "Lcom/kursx/fb2/Tag;", "Lkotlin/collections/ArrayList;", "s", "()Ljava/util/ArrayList;", "Lcom/kursx/fb2/Section;", "t", "()Lcom/kursx/fb2/Section;", "", C14170v8.h.f104147L, "r", "(I)Lcom/kursx/fb2/Tag;", "j", "Lcom/kursx/fb2/FictionBook;", CampaignEx.JSON_KEY_AD_Q, "()Lcom/kursx/fb2/FictionBook;", CampaignEx.JSON_KEY_AD_K, "Ljava/util/ArrayList;", "paragraphs", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class OldFb2ChapterTextProvider extends XMLChapterTextProvider {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final FictionBook fb2;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private ArrayList paragraphs;

    /* JADX INFO: renamed from: com.kursx.smartbook.reader.provider.source.OldFb2ChapterTextProvider$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.reader.provider.source.OldFb2ChapterTextProvider$1", m151441f = "OldFb2ChapterTextProvider.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C152761 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f113989l;

        /* JADX INFO: renamed from: n */
        final /* synthetic */ Section f113991n;

        /* JADX INFO: renamed from: o */
        final /* synthetic */ Bookmark f113992o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C152761(Section section, Bookmark bookmark, Continuation continuation) {
            super(2, continuation);
            this.f113991n = section;
            this.f113992o = bookmark;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OldFb2ChapterTextProvider.this.new C152761(this.f113991n, this.f113992o, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C152761) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f113989l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            OldFb2ChapterTextProvider.this.paragraphs = new ArrayList(OldFb2ChapterTextProvider.this.m105862l(this.f113991n, this.f113992o));
            return Unit.f175455a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OldFb2ChapterTextProvider(FictionBook fb2, BookEntity bookEntity, Bookmark bookmark, BooksDao booksDao, BookmarksDao bookmarksDao, Preferences prefs, CoroutineScope viewModelScope, DividingRepository dividingRepository) throws ChapterNotFound {
        super(bookEntity, bookmark.m101751d(), booksDao, bookmarksDao, prefs, viewModelScope, dividingRepository);
        Intrinsics.m151744j(fb2, "fb2");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(bookmark, "bookmark");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(viewModelScope, "viewModelScope");
        Intrinsics.m151744j(dividingRepository, "dividingRepository");
        this.fb2 = fb2;
        Section sectionM105829t = m105829t();
        m105863o(sectionM105829t.m99314i(", ", ". "));
        BuildersKt__BuildersKt.m158290b(null, new C152761(sectionM105829t, bookmark, null), 1, null);
    }

    /* JADX INFO: renamed from: q, reason: from getter */
    public final FictionBook getFb2() {
        return this.fb2;
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Tag mo105813d(int position) {
        Object obj = this.paragraphs.get(position);
        Intrinsics.m151743i(obj, "get(...)");
        return (Tag) obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: s, reason: from getter */
    public ArrayList getParagraphs() {
        return this.paragraphs;
    }

    /* JADX INFO: renamed from: t */
    public final Section m105829t() throws ChapterNotFound {
        List chaptersPath = getChaptersPath();
        Section section = (Section) CollectionsKt.m151154x0(Fb2BookTextProviderKt.m100329a(this.fb2), ((Number) chaptersPath.get(0)).intValue());
        if (section == null) {
            throw new ChapterNotFound(chaptersPath);
        }
        int size = chaptersPath.size();
        for (int i3 = 1; i3 < size; i3++) {
            List listM99313h = section.m99313h();
            Intrinsics.m151743i(listM99313h, "getSections(...)");
            section = (Section) CollectionsKt.m151154x0(listM99313h, ((Number) chaptersPath.get(i3)).intValue());
            if (section == null) {
                throw new ChapterNotFound(chaptersPath);
            }
        }
        return section;
    }
}
