package com.kursx.smartbook.book.text;

import com.google.gson.Gson;
import com.json.C13474fc;
import com.kursx.smartbook.book.text.dto.ChapterCountsDto;
import com.kursx.smartbook.book.text.dto.ChapterDto;
import com.kursx.smartbook.book.text.dto.SbParagraphDto;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.BookFileSystemException;
import com.kursx.smartbook.p211db.ChapterNotFound;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.model.C15665SB;
import com.kursx.smartbook.shared.model.Chapter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\b\b\u0016\u0018\u0000 \u00182\u00020\u0001:\u0001\u001dB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\r\u001a\u00020\f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u000b\u001a\u00020\tH\u0096@¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0010\u001a\u00020\u000f2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J4\u0010\u0018\u001a\u00020\u00152\"\u0010\u0017\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0012H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/SBBookTextProvider;", "Lcom/kursx/smartbook/book/text/BookTextProvider;", "Lcom/kursx/smartbook/shared/model/SB;", "sb", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "<init>", "(Lcom/kursx/smartbook/shared/model/SB;Lcom/kursx/smartbook/db/table/BookEntity;)V", "", "", "chaptersPath", "bookmark", "Lcom/kursx/smartbook/book/text/dto/ChapterCountsDto;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/book/text/dto/ChapterDto;", "g", "(Ljava/util/List;)Lcom/kursx/smartbook/book/text/dto/ChapterDto;", "Lkotlin/Function2;", "", "Lkotlin/coroutines/Continuation;", "", "", "callback", "c", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/shared/model/SB;", "getSb", "()Lcom/kursx/smartbook/shared/model/SB;", "Companion", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class SBBookTextProvider extends BookTextProvider {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final C15665SB sb;

    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0010\u0010\u0011J+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/SBBookTextProvider$Companion;", "", "<init>", "()V", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "", "chaptersPath", "Ljava/io/File;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/table/BookEntity;Ljava/util/List;)Ljava/io/File;", "", C13474fc.c.f100190b, "c", "(Lcom/kursx/smartbook/common/files/FilesManager;Ljava/lang/String;Ljava/util/List;)Ljava/io/File;", "Lcom/kursx/smartbook/shared/model/Chapter;", "a", "(Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/db/table/BookEntity;Ljava/util/List;)Lcom/kursx/smartbook/shared/model/Chapter;", "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Chapter m100341a(FilesManager filesManager, BookEntity bookEntity, List chaptersPath) throws ChapterNotFound {
            Intrinsics.m151744j(filesManager, "filesManager");
            Intrinsics.m151744j(bookEntity, "bookEntity");
            Intrinsics.m151744j(chaptersPath, "chaptersPath");
            File fileM100342b = m100342b(filesManager, bookEntity, chaptersPath);
            if (fileM100342b.isDirectory()) {
                throw new ChapterNotFound("Book chapter not found");
            }
            Object objM87082m = new Gson().m87082m(SBSecurity.f106033a.m100351b(fileM100342b), Chapter.class);
            Intrinsics.m151743i(objM87082m, "fromJson(...)");
            return (Chapter) objM87082m;
        }

        /* JADX INFO: renamed from: b */
        public final File m100342b(FilesManager filesManager, BookEntity bookEntity, List chaptersPath) {
            Intrinsics.m151744j(filesManager, "filesManager");
            Intrinsics.m151744j(bookEntity, "bookEntity");
            Intrinsics.m151744j(chaptersPath, "chaptersPath");
            return m100343c(filesManager, bookEntity.m101713r(), chaptersPath);
        }

        /* JADX INFO: renamed from: c */
        public final File m100343c(FilesManager filesManager, String fileName, List chaptersPath) throws ChapterNotFound, BookFileSystemException {
            List listM108740l;
            Intrinsics.m151744j(filesManager, "filesManager");
            Intrinsics.m151744j(fileName, "fileName");
            Intrinsics.m151744j(chaptersPath, "chaptersPath");
            File fileM101111f = filesManager.m101111f(fileName);
            int size = chaptersPath.size();
            for (int i3 = 0; i3 < size; i3++) {
                File[] fileArrListFiles = fileM101111f.listFiles();
                if (fileArrListFiles == null || (listM108740l = ExtensionsKt.m108740l(fileArrListFiles)) == null) {
                    throw BookFileSystemException.f107633d;
                }
                fileM101111f = (File) CollectionsKt.m151154x0(listM108740l, ((Number) chaptersPath.get(i3)).intValue());
                if (fileM101111f == null) {
                    throw new ChapterNotFound(chaptersPath);
                }
            }
            return fileM101111f;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SBBookTextProvider(C15665SB sb, BookEntity bookEntity) {
        super(bookEntity);
        Intrinsics.m151744j(sb, "sb");
        Intrinsics.m151744j(bookEntity, "bookEntity");
        this.sb = sb;
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ Object m100339h(SBBookTextProvider sBBookTextProvider, List list, int i3, Continuation continuation) throws ChapterNotFound {
        ChapterDto chapterDtoMo100338g = sBBookTextProvider.mo100338g(list);
        int iM100297e = 0;
        int length = 0;
        int i4 = 0;
        for (Object obj : chapterDtoMo100338g.getParagraphs()) {
            int i5 = i4 + 1;
            if (i4 < 0) {
                CollectionsKt.m151052x();
            }
            SbParagraphDto sbParagraphDto = (SbParagraphDto) obj;
            if (i3 == 0 || i4 <= i3) {
                try {
                    length += sbParagraphDto.getFrom().length();
                    iM100297e += sBBookTextProvider.m100297e(sbParagraphDto.getFrom());
                } catch (IllegalArgumentException e3) {
                    e3.printStackTrace();
                }
            }
            i4 = i5;
        }
        return new ChapterCountsDto(iM100297e, length, chapterDtoMo100338g.getParagraphs().size());
    }

    /* JADX INFO: renamed from: i */
    static /* synthetic */ Object m100340i(SBBookTextProvider sBBookTextProvider, Function2 function2, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158453a(), new SBBookTextProvider$findAllTextLines$2(sBBookTextProvider, function2, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.book.text.BookTextProvider
    /* JADX INFO: renamed from: b */
    public Object mo100294b(List list, int i3, Continuation continuation) {
        return m100339h(this, list, i3, continuation);
    }

    @Override // com.kursx.smartbook.book.text.BookTextProvider
    /* JADX INFO: renamed from: c */
    public Object mo100295c(Function2 function2, Continuation continuation) {
        return m100340i(this, function2, continuation);
    }

    /* JADX INFO: renamed from: g */
    public ChapterDto mo100338g(List chaptersPath) throws ChapterNotFound {
        Chapter chapterM108838d;
        Intrinsics.m151744j(chaptersPath, "chaptersPath");
        int iIntValue = ((Number) chaptersPath.get(0)).intValue();
        ArrayList chapters = this.sb.getChapters();
        if (chapters == null || (chapterM108838d = (Chapter) CollectionsKt.m151154x0(chapters, iIntValue)) == null) {
            throw new ChapterNotFound(chaptersPath);
        }
        int size = chaptersPath.size();
        for (int i3 = 1; i3 < size; i3++) {
            iIntValue = ((Number) chaptersPath.get(i3)).intValue();
            chapterM108838d = chapterM108838d.m108838d(iIntValue);
            if (chapterM108838d == null) {
                throw new ChapterNotFound(chaptersPath);
            }
        }
        return new ChapterDto(chapterM108838d, iIntValue);
    }
}
