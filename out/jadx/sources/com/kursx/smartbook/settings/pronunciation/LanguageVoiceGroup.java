package com.kursx.smartbook.settings.pronunciation;

import android.speech.tts.Voice;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.thoughtbot.expandablerecyclerview.models.ExpandableGroup;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B'\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0016\u0010\u0007\u001a\u0012\u0012\u0004\u0012\u00020\u00020\u0005j\b\u0012\u0004\u0012\u00020\u0002`\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/pronunciation/LanguageVoiceGroup;", "Lcom/thoughtbot/expandablerecyclerview/models/ExpandableGroup;", "Landroid/speech/tts/Voice;", "", "language", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "voices", "<init>", "(Ljava/lang/String;Ljava/util/ArrayList;)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/lang/String;", "e", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class LanguageVoiceGroup extends ExpandableGroup<Voice> {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final String language;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LanguageVoiceGroup(String language, ArrayList voices) {
        super(language, voices);
        Intrinsics.m151744j(language, "language");
        Intrinsics.m151744j(voices, "voices");
        this.language = language;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }
}
