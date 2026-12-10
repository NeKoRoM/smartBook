package com.kursx.smartbook.chapters.statistics.word;

import com.kursx.smartbook.shared.WordTop;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\"\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0010\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/statistics/word/WordItem;", "", "", "word", "", "frequency", "Lcom/kursx/smartbook/shared/WordTop;", "wordTopPosition", "", "known", "<init>", "(Ljava/lang/String;ILcom/kursx/smartbook/shared/WordTop;Z)V", "a", "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "Lcom/kursx/smartbook/shared/WordTop;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/WordTop;", "Z", "()Z", "e", "(Z)V", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class WordItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String word;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final int frequency;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final WordTop wordTopPosition;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private boolean known;

    public WordItem(String word, int i3, WordTop wordTop, boolean z2) {
        Intrinsics.m151744j(word, "word");
        this.word = word;
        this.frequency = i3;
        this.wordTopPosition = wordTop;
        this.known = z2;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final int getFrequency() {
        return this.frequency;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getKnown() {
        return this.known;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final String getWord() {
        return this.word;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final WordTop getWordTopPosition() {
        return this.wordTopPosition;
    }

    /* JADX INFO: renamed from: e */
    public final void m100914e(boolean z2) {
        this.known = z2;
    }
}
