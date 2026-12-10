package com.kursx.smartbook.reader.provider.source;

import com.google.gson.Gson;
import com.json.C13832nb;
import com.kursx.fb2.C14346P;
import com.kursx.fb2.Section;
import com.kursx.fb2.Tag;
import com.kursx.smartbook.book.text.ChapterSplitter;
import com.kursx.smartbook.book.text.OldChapterSplitter;
import com.kursx.smartbook.book.text.XMLBookTextProvider;
import com.kursx.smartbook.common.StringUtil;
import com.kursx.smartbook.p211db.OutOfMemoryBookException;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.Bookmark;
import com.kursx.smartbook.p211db.table.DividingEntity;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.reader.binder.ElementBinder;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0006\b&\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BE\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013JW\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00160 2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u00162\n\u0010\u001a\u001a\u00060\u0018j\u0002`\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0018\u0010\u001f\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0004\u0012\u00020\u001e0\u001dH\u0002¢\u0006\u0004\b!\u0010\"J#\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b'\u0010(R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001a\u0010\u000f\u001a\u00020\u000e8\u0004X\u0084\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b9\u0010:R\"\u0010A\u001a\u00020\u00168\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\u001a\u0010G\u001a\u00020B8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006H"}, m150671d2 = {"Lcom/kursx/smartbook/reader/provider/source/XMLChapterTextProvider;", "Lcom/kursx/smartbook/reader/provider/source/ChapterTextProvider;", "Lcom/kursx/fb2/Tag;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "", "chaptersPath", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lkotlinx/coroutines/CoroutineScope;", "viewModelScope", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "dividingRepository", "<init>", "(Lcom/kursx/smartbook/db/table/BookEntity;Ljava/util/List;Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/prefs/Preferences;Lkotlinx/coroutines/CoroutineScope;Lcom/kursx/smartbook/db/repository/DividingRepository;)V", "Lcom/kursx/smartbook/db/table/DividingEntity;", "dividingEntity", "", "title", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "content", "", "isOldDividing", "Lkotlin/Function1;", "", "saveIndexes", "", C13832nb.f102296q, "(Lcom/kursx/smartbook/db/table/DividingEntity;Ljava/lang/String;Ljava/lang/StringBuilder;ZLkotlin/jvm/functions/Function1;)Ljava/util/List;", "Lcom/kursx/fb2/Section;", "currentSection", "Lcom/kursx/smartbook/db/table/Bookmark;", "bookmark", "l", "(Lcom/kursx/fb2/Section;Lcom/kursx/smartbook/db/table/Bookmark;)Ljava/util/List;", "c", "Lcom/kursx/smartbook/db/dao/BooksDao;", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/db/dao/BooksDao;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "getBookmarksDao", "()Lcom/kursx/smartbook/db/dao/BookmarksDao;", "e", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "f", "Lkotlinx/coroutines/CoroutineScope;", "getViewModelScope", "()Lkotlinx/coroutines/CoroutineScope;", "g", "Lcom/kursx/smartbook/db/repository/DividingRepository;", "h", "Ljava/lang/String;", "getSectionName", "()Ljava/lang/String;", "o", "(Ljava/lang/String;)V", "sectionName", "Lcom/kursx/smartbook/reader/binder/ElementBinder;", "i", "Lcom/kursx/smartbook/reader/binder/ElementBinder;", "j", "()Lcom/kursx/smartbook/reader/binder/ElementBinder;", "binder", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class XMLChapterTextProvider extends ChapterTextProvider<Tag> {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final CoroutineScope viewModelScope;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final DividingRepository dividingRepository;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private String sectionName;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ElementBinder binder;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XMLChapterTextProvider(BookEntity bookEntity, List chaptersPath, BooksDao booksDao, BookmarksDao bookmarksDao, Preferences prefs, CoroutineScope viewModelScope, DividingRepository dividingRepository) {
        super(bookEntity, chaptersPath);
        Intrinsics.m151744j(bookEntity, "bookEntity");
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(viewModelScope, "viewModelScope");
        Intrinsics.m151744j(dividingRepository, "dividingRepository");
        this.booksDao = booksDao;
        this.bookmarksDao = bookmarksDao;
        this.prefs = prefs;
        this.viewModelScope = viewModelScope;
        this.dividingRepository = dividingRepository;
        this.sectionName = "";
        this.binder = new ElementBinder(getBook());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m105858m(XMLChapterTextProvider xMLChapterTextProvider, Bookmark bookmark, List indexes) {
        Intrinsics.m151744j(indexes, "indexes");
        xMLChapterTextProvider.dividingRepository.m101576g(xMLChapterTextProvider.getBook(), bookmark, indexes);
        return Unit.f175455a;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x005d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x005f  */
    /* JADX WARN: Code duplicated, block: B:23:0x006e  */
    /* JADX INFO: renamed from: n */
    private final List m105859n(DividingEntity dividingEntity, String title, StringBuilder content, boolean isOldDividing, Function1 saveIndexes) {
        ArrayList arrayListM100365a;
        List listM100301c;
        List list;
        if (dividingEntity != null) {
            try {
                XMLBookTextProvider.Companion companion = XMLBookTextProvider.INSTANCE;
                String string = content.toString();
                Intrinsics.m151743i(string, "toString(...)");
                arrayListM100365a = companion.m100365a(string, dividingEntity);
                if (title != null && title.length() != 0) {
                    arrayListM100365a.add(0, title);
                }
            } catch (StringIndexOutOfBoundsException e3) {
                LoggerKt.m108355b(e3, getBook().getFilename() + " " + dividingEntity.getIndexes());
                this.dividingRepository.m101572c(dividingEntity);
                saveIndexes.invoke(CollectionsKt.m151042n());
                arrayListM100365a = null;
            }
        } else {
            arrayListM100365a = null;
        }
        if (arrayListM100365a == null) {
            if (isOldDividing) {
                OldChapterSplitter oldChapterSplitter = OldChapterSplitter.f106022a;
                String string2 = content.toString();
                Intrinsics.m151743i(string2, "toString(...)");
                listM100301c = oldChapterSplitter.m100337b(string2, saveIndexes);
            } else {
                ChapterSplitter chapterSplitter = ChapterSplitter.f106017a;
                String strM101715t = getBook().m101715t();
                String string3 = content.toString();
                Intrinsics.m151743i(string3, "toString(...)");
                listM100301c = chapterSplitter.m100301c(strM101715t, string3, saveIndexes);
            }
            list = listM100301c;
            if (title != null && title.length() != 0) {
                list.add(0, title);
            }
        } else {
            list = arrayListM100365a.isEmpty() ? null : arrayListM100365a;
            if (list == null) {
                if (isOldDividing) {
                    OldChapterSplitter oldChapterSplitter2 = OldChapterSplitter.f106022a;
                    String string4 = content.toString();
                    Intrinsics.m151743i(string4, "toString(...)");
                    listM100301c = oldChapterSplitter2.m100337b(string4, saveIndexes);
                } else {
                    ChapterSplitter chapterSplitter2 = ChapterSplitter.f106017a;
                    String strM101715t2 = getBook().m101715t();
                    String string5 = content.toString();
                    Intrinsics.m151743i(string5, "toString(...)");
                    listM100301c = chapterSplitter2.m100301c(strM101715t2, string5, saveIndexes);
                }
                list = listM100301c;
                if (title != null) {
                    list.add(0, title);
                }
            }
        }
        return list;
    }

    @Override // com.kursx.smartbook.reader.provider.source.ChapterTextProvider
    /* JADX INFO: renamed from: j, reason: from getter and merged with bridge method [inline-methods] */
    public ElementBinder mo105810a() {
        return this.binder;
    }

    /* JADX INFO: renamed from: k, reason: from getter */
    public final BooksDao getBooksDao() {
        return this.booksDao;
    }

    /* JADX INFO: renamed from: l */
    public final List m105862l(Section currentSection, final Bookmark bookmark) throws OutOfMemoryBookException {
        Intrinsics.m151744j(currentSection, "currentSection");
        Intrinsics.m151744j(bookmark, "bookmark");
        boolean z2 = Intrinsics.m151739e(this.prefs.m104959v(), "ru") && StringUtil.f107087a.m101063f(getBook().getFilename());
        try {
            if (this.prefs.m104950k(SBKey.SETTINGS_DISABLE_FB2_DIVIDING.f112683c.m104992b(getBook().getFilename()), false)) {
                List listM99310e = currentSection.m99310e();
                Intrinsics.m151743i(listM99310e, "getChilds(...)");
                return listM99310e;
            }
            ArrayList arrayList = new ArrayList();
            Pair pairM100366b = XMLBookTextProvider.INSTANCE.m100366b(currentSection, arrayList);
            List<String> listM105859n = m105859n((DividingEntity) BuildersKt__BuildersKt.m158290b(null, new XMLChapterTextProvider$getParagraphs$dividing$1(this, bookmark, null), 1, null), (String) pairM100366b.getFirst(), (StringBuilder) pairM100366b.getSecond(), z2, new Function1() { // from class: com.kursx.smartbook.reader.provider.source.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return XMLChapterTextProvider.m105858m(this.f114025b, bookmark, (List) obj);
                }
            });
            if (listM105859n.size() <= 1) {
                List listM99310e2 = currentSection.m99310e();
                Intrinsics.m151741g(listM99310e2);
                return listM99310e2;
            }
            BuildersKt__Builders_commonKt.m158294d(this.viewModelScope, null, null, new XMLChapterTextProvider$getParagraphs$1(this, listM105859n, null), 3, null);
            ArrayList arrayList2 = new ArrayList();
            float length = 0.0f;
            for (String str : listM105859n) {
                if (!arrayList.isEmpty() && length >= ((Number) ((Pair) CollectionsKt.m151148u0(arrayList)).m150681e()).intValue()) {
                    arrayList2.add(((Pair) CollectionsKt.m151148u0(arrayList)).m150682f());
                    arrayList.remove(0);
                }
                arrayList2.add(new C14346P(str));
                length += str.length();
            }
            Iterator it = arrayList.iterator();
            Intrinsics.m151743i(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.m151743i(next, "next(...)");
                arrayList2.add(((Pair) next).m150682f());
            }
            return arrayList2;
        } catch (IndexOutOfBoundsException e3) {
            LoggerKt.m108355b(e3, getBook().getFilename() + " - " + CollectionsKt.m151091E0(getChaptersPath(), StringUtils.COMMA, null, null, 0, null, null, 62, null) + "\n" + new Gson().m87090v(getBook().m101703f()));
            List listM99310e3 = currentSection.m99310e();
            Intrinsics.m151743i(listM99310e3, "getChilds(...)");
            return listM99310e3;
        } catch (OutOfMemoryError e4) {
            throw new OutOfMemoryBookException(e4);
        }
    }

    /* JADX INFO: renamed from: o */
    protected final void m105863o(String str) {
        Intrinsics.m151744j(str, "<set-?>");
        this.sectionName = str;
    }
}
