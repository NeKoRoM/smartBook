package com.kursx.smartbook.book.text.dto;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\f\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/book/text/dto/ChapterCountsDto;", "", "", "wordsCount", "symbolsCount", "paragraphsCount", "<init>", "(III)V", "a", "I", "c", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "book-text_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ChapterCountsDto {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int wordsCount;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int symbolsCount;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final int paragraphsCount;

    public ChapterCountsDto(int i3, int i4, int i5) {
        this.wordsCount = i3;
        this.symbolsCount = i4;
        this.paragraphsCount = i5;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getParagraphsCount() {
        return this.paragraphsCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getSymbolsCount() {
        return this.symbolsCount;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getWordsCount() {
        return this.wordsCount;
    }
}
