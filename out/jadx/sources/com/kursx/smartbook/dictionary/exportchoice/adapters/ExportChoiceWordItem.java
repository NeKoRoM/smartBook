package com.kursx.smartbook.dictionary.exportchoice.adapters;

import androidx.compose.animation.AbstractC0536a;
import com.kursx.smartbook.p211db.model.EnWord;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordItem;", "", "Lcom/kursx/smartbook/db/model/EnWord;", "word", "", "isSelected", "<init>", "(Lcom/kursx/smartbook/db/model/EnWord;Z)V", "a", "(Lcom/kursx/smartbook/db/model/EnWord;Z)Lcom/kursx/smartbook/dictionary/exportchoice/adapters/ExportChoiceWordItem;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/kursx/smartbook/db/model/EnWord;", "c", "()Lcom/kursx/smartbook/db/model/EnWord;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "dictionary_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class ExportChoiceWordItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final EnWord word;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean isSelected;

    public ExportChoiceWordItem(EnWord word, boolean z2) {
        Intrinsics.m151744j(word, "word");
        this.word = word;
        this.isSelected = z2;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ ExportChoiceWordItem m102399b(ExportChoiceWordItem exportChoiceWordItem, EnWord enWord, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            enWord = exportChoiceWordItem.word;
        }
        if ((i3 & 2) != 0) {
            z2 = exportChoiceWordItem.isSelected;
        }
        return exportChoiceWordItem.m102400a(enWord, z2);
    }

    /* JADX INFO: renamed from: a */
    public final ExportChoiceWordItem m102400a(EnWord word, boolean isSelected) {
        Intrinsics.m151744j(word, "word");
        return new ExportChoiceWordItem(word, isSelected);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final EnWord getWord() {
        return this.word;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final boolean getIsSelected() {
        return this.isSelected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExportChoiceWordItem)) {
            return false;
        }
        ExportChoiceWordItem exportChoiceWordItem = (ExportChoiceWordItem) other;
        return Intrinsics.m151739e(this.word, exportChoiceWordItem.word) && this.isSelected == exportChoiceWordItem.isSelected;
    }

    public int hashCode() {
        return (this.word.hashCode() * 31) + AbstractC0536a.m3176a(this.isSelected);
    }

    public String toString() {
        return "ExportChoiceWordItem(word=" + this.word + ", isSelected=" + this.isSelected + ")";
    }
}
