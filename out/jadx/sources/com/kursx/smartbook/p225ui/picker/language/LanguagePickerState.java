package com.kursx.smartbook.p225ui.picker.language;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\t\u001a\u0004\b\b\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/ui/picker/language/LanguagePickerState;", "", "", "", "lastUsedLanguages", "languages", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "a", "Ljava/util/List;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/util/List;", "ui_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LanguagePickerState {

    /* JADX INFO: renamed from: c */
    public static final int f121554c = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final List lastUsedLanguages;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final List languages;

    public LanguagePickerState(List lastUsedLanguages, List languages) {
        Intrinsics.m151744j(lastUsedLanguages, "lastUsedLanguages");
        Intrinsics.m151744j(languages, "languages");
        this.lastUsedLanguages = lastUsedLanguages;
        this.languages = languages;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getLanguages() {
        return this.languages;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final List getLastUsedLanguages() {
        return this.lastUsedLanguages;
    }
}
