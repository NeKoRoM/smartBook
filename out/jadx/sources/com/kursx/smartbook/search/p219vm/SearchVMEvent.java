package com.kursx.smartbook.search.p219vm;

import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.reader.provider.reader_model.ReaderUIState;
import com.kursx.smartbook.shared.UiEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchVMEvent;", "Lcom/kursx/smartbook/shared/UiEvent;", "InitBook", "Start", "Lcom/kursx/smartbook/search/vm/SearchVMEvent$InitBook;", "Lcom/kursx/smartbook/search/vm/SearchVMEvent$Start;", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface SearchVMEvent extends UiEvent {

    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001b\u0010\u0005\u001a\u0006\u0012\u0002\b\u00030\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchVMEvent$InitBook;", "Lcom/kursx/smartbook/search/vm/SearchVMEvent;", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "chapterReaderUIState", "<init>", "(Lcom/kursx/smartbook/db/book/ChapterModel;Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;)V", "a", "Lcom/kursx/smartbook/db/book/ChapterModel;", "()Lcom/kursx/smartbook/db/book/ChapterModel;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "()Lcom/kursx/smartbook/reader/provider/reader_model/ReaderUIState;", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class InitBook implements SearchVMEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final ChapterModel chapterModel;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final ReaderUIState chapterReaderUIState;

        public InitBook(ChapterModel chapterModel, ReaderUIState chapterReaderUIState) {
            Intrinsics.m151744j(chapterModel, "chapterModel");
            Intrinsics.m151744j(chapterReaderUIState, "chapterReaderUIState");
            this.chapterModel = chapterModel;
            this.chapterReaderUIState = chapterReaderUIState;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final ChapterModel getChapterModel() {
            return this.chapterModel;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final ReaderUIState getChapterReaderUIState() {
            return this.chapterReaderUIState;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/search/vm/SearchVMEvent$Start;", "Lcom/kursx/smartbook/search/vm/SearchVMEvent;", "", "query", "", "fullSearch", "<init>", "(Ljava/lang/String;Z)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Z", "()Z", "search_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Start implements SearchVMEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String query;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean fullSearch;

        public Start(String query, boolean z2) {
            Intrinsics.m151744j(query, "query");
            this.query = query;
            this.fullSearch = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getFullSearch() {
            return this.fullSearch;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getQuery() {
            return this.query;
        }
    }
}
