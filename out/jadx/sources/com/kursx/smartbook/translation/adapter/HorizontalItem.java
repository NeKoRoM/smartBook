package com.kursx.smartbook.translation.adapter;

import com.kursx.smartbook.shared.WordTop;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\b\u0016\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\f\u001a\u0004\b\u000f\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0013\u001a\u0004\b\u000b\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lcom/kursx/smartbook/translation/adapter/HorizontalItem;", "", "", "word", "language", "Lcom/kursx/smartbook/shared/WordTop;", "wordTop", "", "bookWordCount", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/shared/WordTop;Ljava/lang/Integer;)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/WordTop;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/WordTop;", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public class HorizontalItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String word;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String language;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final WordTop wordTop;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Integer bookWordCount;

    public HorizontalItem(String word, String language, WordTop wordTop, Integer num) {
        Intrinsics.m151744j(word, "word");
        Intrinsics.m151744j(language, "language");
        this.word = word;
        this.language = language;
        this.wordTop = wordTop;
        this.bookWordCount = num;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final Integer getBookWordCount() {
        return this.bookWordCount;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final WordTop getWordTop() {
        return this.wordTop;
    }
}
