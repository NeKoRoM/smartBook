package com.kursx.smartbook.book.text;

import com.kursx.fb2.C14346P;
import com.kursx.fb2.Section;
import com.kursx.fb2.SectionChild;
import com.kursx.fb2.Title;
import com.kursx.smartbook.book.text.dto.ChapterCountsDto;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.DividingEntity;
import com.kursx.smartbook.shared.LoggerKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\f\b&\u0018\u0000 )2\u00020\u0001:\u0001*B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ-\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\rj\b\u0012\u0004\u0012\u00020\u000b`\u000e2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\nH&¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0015\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\rj\b\u0012\u0004\u0012\u00020\u000b`\u000eH&¢\u0006\u0004\b\u0015\u0010\u0016J&\u0010\u0019\u001a\u00020\u00182\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\n2\u0006\u0010\u0017\u001a\u00020\u0011H\u0096@¢\u0006\u0004\b\u0019\u0010\u001aJ4\u0010!\u001a\u00020\u001e2\"\u0010 \u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001e0\u001d\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001bH\u0096@¢\u0006\u0004\b!\u0010\"R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b'\u0010(¨\u0006+"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/XMLBookTextProvider;", "Lcom/kursx/smartbook/book/text/BookTextProvider;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "booksDao", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "bookmarksDao", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "<init>", "(Lcom/kursx/smartbook/db/dao/BooksDao;Lcom/kursx/smartbook/db/dao/BookmarksDao;Lcom/kursx/smartbook/db/table/BookEntity;)V", "", "Lcom/kursx/fb2/Section;", "list", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", CampaignEx.JSON_KEY_AD_K, "(Ljava/util/List;)Ljava/util/ArrayList;", "", "chaptersPath", "l", "(Ljava/util/List;)Lcom/kursx/fb2/Section;", "h", "()Ljava/util/ArrayList;", "bookmark", "Lcom/kursx/smartbook/book/text/dto/ChapterCountsDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "", "callback", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/db/dao/BooksDao;", "getBooksDao", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "Lcom/kursx/smartbook/db/dao/BookmarksDao;", "getBookmarksDao", "()Lcom/kursx/smartbook/db/dao/BookmarksDao;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Companion", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public abstract class XMLBookTextProvider extends BookTextProvider {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final BooksDao booksDao;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final BookmarksDao bookmarksDao;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\u00040\bj\b\u0012\u0004\u0012\u00020\u0004`\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bJW\u0010\u0014\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u0004\u0012\b\u0012\u00060\u0012j\u0002`\u00130\u000e2\u0006\u0010\r\u001a\u00020\f2.\u0010\u0011\u001a*\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e0\bj\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00100\u000e`\t¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/XMLBookTextProvider$Companion;", "", "<init>", "()V", "", "input", "Lcom/kursx/smartbook/db/table/DividingEntity;", "dividingEntity", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "a", "(Ljava/lang/String;Lcom/kursx/smartbook/db/table/DividingEntity;)Ljava/util/ArrayList;", "Lcom/kursx/fb2/Section;", "currentSection", "Lkotlin/Pair;", "", "Lcom/kursx/fb2/Tag;", "images", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/fb2/Section;Ljava/util/ArrayList;)Lkotlin/Pair;", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final ArrayList m100365a(String input, DividingEntity dividingEntity) {
            Intrinsics.m151744j(input, "input");
            Intrinsics.m151744j(dividingEntity, "dividingEntity");
            ArrayList arrayList = new ArrayList();
            Iterator it = dividingEntity.m101768c().iterator();
            int i3 = 0;
            while (it.hasNext()) {
                int iIntValue = ((Number) it.next()).intValue();
                int i4 = iIntValue + 1;
                try {
                    String strSubstring = input.substring(i3, i4);
                    Intrinsics.m151743i(strSubstring, "substring(...)");
                    arrayList.add(StringsKt.m158044o1(strSubstring).toString());
                    i3 = i4;
                } catch (StringIndexOutOfBoundsException e3) {
                    LoggerKt.m108355b(e3, iIntValue + "|" + input + "|" + dividingEntity.getIndexes());
                    throw e3;
                }
            }
            String strSubstring2 = input.substring(i3);
            Intrinsics.m151743i(strSubstring2, "substring(...)");
            arrayList.add(StringsKt.m158044o1(strSubstring2).toString());
            if (Intrinsics.m151739e(CollectionsKt.m151093G0(arrayList), "")) {
                arrayList.remove(CollectionsKt.m151044p(arrayList));
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: b */
        public final Pair m100366b(Section currentSection, ArrayList images) {
            Intrinsics.m151744j(currentSection, "currentSection");
            Intrinsics.m151744j(images, "images");
            StringBuilder sb = new StringBuilder();
            String strMo99277a = null;
            for (SectionChild sectionChild : currentSection.m99310e()) {
                if (sectionChild instanceof C14346P) {
                    ArrayList arrayListM99302d = ((C14346P) sectionChild).m99302d();
                    Intrinsics.m151743i(arrayListM99302d, "getImages(...)");
                    if (!arrayListM99302d.isEmpty()) {
                        images.add(new Pair(Integer.valueOf(sb.length()), sectionChild));
                    }
                }
                if (sectionChild instanceof Title) {
                    strMo99277a = ((Title) sectionChild).mo99277a();
                    Unit unit = Unit.f175455a;
                } else {
                    String strMo99277a2 = sectionChild.mo99277a();
                    if (strMo99277a2 == null) {
                        strMo99277a2 = "";
                    }
                    sb.append(strMo99277a2);
                    if (new Regex("^.*\\w *$").m157911i(strMo99277a2)) {
                        sb.append(" ");
                    } else {
                        sb.append("\n");
                    }
                }
            }
            return TuplesKt.m150704a(strMo99277a, sb);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XMLBookTextProvider(BooksDao booksDao, BookmarksDao bookmarksDao, BookEntity bookEntity) {
        super(bookEntity);
        Intrinsics.m151744j(booksDao, "booksDao");
        Intrinsics.m151744j(bookmarksDao, "bookmarksDao");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        this.booksDao = booksDao;
        this.bookmarksDao = bookmarksDao;
    }

    /* JADX INFO: renamed from: i */
    static /* synthetic */ Object m100362i(XMLBookTextProvider xMLBookTextProvider, List list, int i3, Continuation continuation) {
        Section sectionMo100307l = xMLBookTextProvider.mo100307l(list);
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
                iM100297e += xMLBookTextProvider.m100297e(strMo99277a);
                length += strMo99277a.length();
            }
            i4 = i5;
        }
        return new ChapterCountsDto(iM100297e, length, sectionMo100307l.m99310e().size());
    }

    /* JADX INFO: renamed from: j */
    static /* synthetic */ Object m100363j(XMLBookTextProvider xMLBookTextProvider, Function2 function2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158453a(), new XMLBookTextProvider$findAllTextLines$2(xMLBookTextProvider, function2, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public final ArrayList m100364k(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = new ArrayList(list).iterator();
        Intrinsics.m151743i(it, "iterator(...)");
        while (it.hasNext()) {
            Section section = (Section) it.next();
            List listM99313h = section.m99313h();
            Intrinsics.m151743i(listM99313h, "getSections(...)");
            if (listM99313h.isEmpty()) {
                arrayList.add(section);
            } else {
                List listM99313h2 = section.m99313h();
                Intrinsics.m151743i(listM99313h2, "getSections(...)");
                arrayList.addAll(m100364k(listM99313h2));
            }
        }
        return arrayList;
    }

    @Override // com.kursx.smartbook.book.text.BookTextProvider
    /* JADX INFO: renamed from: b */
    public Object mo100294b(List list, int i3, Continuation continuation) {
        return m100362i(this, list, i3, continuation);
    }

    @Override // com.kursx.smartbook.book.text.BookTextProvider
    /* JADX INFO: renamed from: c */
    public Object mo100295c(Function2 function2, Continuation continuation) {
        return m100363j(this, function2, continuation);
    }

    /* JADX INFO: renamed from: h */
    public abstract ArrayList mo100306h();

    /* JADX INFO: renamed from: l */
    public abstract Section mo100307l(List chaptersPath);
}
