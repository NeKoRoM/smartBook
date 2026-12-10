package com.kursx.smartbook.settings.translators.comparing;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.entities.Translator;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.newreward.player.view.hybrid.util.MRAIDCommunicatorUtil;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001:\u0002\u001c\u001dB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0019\u001a\u0004\b\u000f\u0010\u001b¨\u0006\u001e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/comparing/ComparingState;", "", "", "step", "", "text", "", MRAIDCommunicatorUtil.STATES_LOADING, "", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingState$Translation;", "translations", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingState$Result;", "answers", "<init>", "(ILjava/lang/String;ZLjava/util/List;Ljava/util/List;)V", "a", "I", "c", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Ljava/lang/String;", "Z", "()Z", "Ljava/util/List;", "e", "()Ljava/util/List;", "Result", "Translation", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComparingState {

    /* JADX INFO: renamed from: f */
    public static final int f116708f = 8;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final int step;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String text;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final boolean loading;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List translations;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final List answers;

    /* JADX INFO: loaded from: classes3.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/comparing/ComparingState$Result;", "", "Lcom/kursx/smartbook/entities/Translator;", "translator", "", "count", "<init>", "(Lcom/kursx/smartbook/entities/Translator;I)V", "a", "Lcom/kursx/smartbook/entities/Translator;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/entities/Translator;", "I", "()I", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Result {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Translator translator;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int count;

        public Result(Translator translator, int i3) {
            Intrinsics.m151744j(translator, "translator");
            this.translator = translator;
            this.count = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getCount() {
            return this.count;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Translator getTranslator() {
            return this.translator;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000fR+\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u0012\u001a\u0004\b\t\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/comparing/ComparingState$Translation;", "", "", "text", "", "Lcom/kursx/smartbook/entities/Translator;", "translators", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Ljava/lang/String;", "Ljava/util/List;", "c", "()Ljava/util/List;", "", "<set-?>", "Landroidx/compose/runtime/MutableState;", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Z)V", "checked", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Translation {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String text;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List translators;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final MutableState checked;

        public Translation(String text, List translators) {
            Intrinsics.m151744j(text, "text");
            Intrinsics.m151744j(translators, "translators");
            this.text = text;
            this.translators = translators;
            this.checked = SnapshotStateKt__SnapshotStateKt.m15856e(Boolean.FALSE, null, 2, null);
        }

        /* JADX INFO: renamed from: a */
        public final boolean m107834a() {
            return ((Boolean) this.checked.getValue()).booleanValue();
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final List getTranslators() {
            return this.translators;
        }

        /* JADX INFO: renamed from: d */
        public final void m107837d(boolean z2) {
            this.checked.setValue(Boolean.valueOf(z2));
        }
    }

    public ComparingState(int i3, String text, boolean z2, List translations, List answers) {
        Intrinsics.m151744j(text, "text");
        Intrinsics.m151744j(translations, "translations");
        Intrinsics.m151744j(answers, "answers");
        this.step = i3;
        this.text = text;
        this.loading = z2;
        this.translations = translations;
        this.answers = answers;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final List getAnswers() {
        return this.answers;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getLoading() {
        return this.loading;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getStep() {
        return this.step;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final List getTranslations() {
        return this.translations;
    }
}
