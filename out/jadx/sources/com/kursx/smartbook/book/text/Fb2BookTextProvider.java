package com.kursx.smartbook.book.text;

import com.kursx.fb2.FictionBook;
import com.kursx.fb2.Section;
import com.kursx.fb2.SectionChild;
import com.kursx.smartbook.book.text.dto.ChapterCountsDto;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ&\u0010\u0015\u001a\u00020\u00142\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0013\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0017\u001a\u00020\r2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/Fb2BookTextProvider;", "Lcom/kursx/smartbook/book/text/XMLBookTextProvider;", "Lcom/kursx/fb2/FictionBook;", "fb2", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "<init>", "(Lcom/kursx/fb2/FictionBook;Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/dao/BookmarksDao;)V", "Ljava/util/ArrayList;", "Lcom/kursx/fb2/Section;", "h", "()Ljava/util/ArrayList;", "", "", "chaptersPath", "bookmark", "Lcom/kursx/smartbook/book/text/dto/ChapterCountsDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "l", "(Ljava/util/List;)Lcom/kursx/fb2/Section;", "e", "Lcom/kursx/fb2/FictionBook;", "getFb2", "()Lcom/kursx/fb2/FictionBook;", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Fb2BookTextProvider extends XMLBookTextProvider {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FictionBook fb2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Fb2BookTextProvider(FictionBook fb2, BookEntity bookEntity, BooksDao booksDao, BookmarksDao bookmarksDao) {
        super(booksDao, bookmarksDao, bookEntity);
        Intrinsics.m151744j(fb2, "fb2");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        this.fb2 = fb2;
    }

    @Override // com.kursx.smartbook.book.text.XMLBookTextProvider, com.kursx.smartbook.book.text.BookTextProvider
    /* JADX INFO: renamed from: b */
    public Object mo100294b(List list, int i3, Continuation continuation) {
        Section sectionMo100307l = mo100307l(list);
        List listM99310e = sectionMo100307l.m99310e();
        Intrinsics.m151743i(listM99310e, "getChilds(...)");
        int iM100297e = 0;
        int length = 0;
        int i4 = 0;
        for (Object obj : listM99310e) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            String strMo99277a = ((SectionChild) obj).mo99277a();
            if ((i3 == 0 || i4 <= i3) && strMo99277a != null && strMo99277a.length() != 0) {
                iM100297e += m100297e(strMo99277a);
                length += strMo99277a.length();
            }
            i4 = i5;
        }
        return new ChapterCountsDto(iM100297e, length, sectionMo100307l.m99310e().size());
    }

    @Override // com.kursx.smartbook.book.text.XMLBookTextProvider
    /* JADX INFO: renamed from: h */
    public ArrayList mo100306h() {
        return Fb2BookTextProviderKt.m100329a(this.fb2);
    }

    @Override // com.kursx.smartbook.book.text.XMLBookTextProvider
    /* JADX INFO: renamed from: l */
    public Section mo100307l(List chaptersPath) {
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        Section section = (Section) CollectionsKt.m151154x0(mo100306h(), ((Number) chaptersPath.get(0)).intValue());
        if (section == null) {
            return new Section();
        }
        int size = chaptersPath.size();
        for (int i3 = 1; i3 < size; i3++) {
            List listM99313h = section.m99313h();
            Intrinsics.m151743i(listM99313h, "getSections(...)");
            section = (Section) CollectionsKt.m151154x0(listM99313h, ((Number) chaptersPath.get(i3)).intValue());
            if (section == null) {
                return new Section();
            }
        }
        return section;
    }
}
