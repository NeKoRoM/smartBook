package com.kursx.smartbook.reader.item;

import com.kursx.smartbook.book.text.dto.SbParagraphDto;
import com.kursx.smartbook.shared.model.Chapter;
import com.kursx.smartbook.shared.model.SbParagraph;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\r\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u000e\u0010\n\u001a\u0004\b\u000f\u0010\fR\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\t\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/reader/item/ChapterItem;", "", "Lcom/kursx/smartbook/shared/model/Chapter;", "chapter", "", "index", "<init>", "(Lcom/kursx/smartbook/shared/model/Chapter;I)V", "", "a", "Ljava/lang/String;", "getChapterName", "()Ljava/lang/String;", "chapterName", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "getChapterDescription", "chapterDescription", "", "Lcom/kursx/smartbook/reader/item/SbParagraphItem;", "c", "Ljava/util/List;", "()Ljava/util/List;", "paragraphs", "reader_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ChapterItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String chapterName;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String chapterDescription;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final List paragraphs;

    public ChapterItem(Chapter chapter, int i3) {
        List listN;
        Intrinsics.m151744j(chapter, "chapter");
        this.chapterName = chapter.m108836b(i3);
        this.chapterDescription = chapter.m108835a();
        ArrayList arrayListM108837c = chapter.m108837c();
        if (arrayListM108837c != null) {
            listN = new ArrayList(CollectionsKt.m151055y(arrayListM108837c, 10));
            Iterator it = arrayListM108837c.iterator();
            while (it.hasNext()) {
                listN.add(new SbParagraphItem(new SbParagraphDto((SbParagraph) it.next())));
            }
        } else {
            listN = CollectionsKt.m151042n();
        }
        this.paragraphs = listN;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getParagraphs() {
        return this.paragraphs;
    }
}
