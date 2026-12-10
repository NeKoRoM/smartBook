package com.kursx.smartbook.settings.p222vm.event;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0004B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0001\u0005¨\u0006\u0006"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/PronunciationSettingsEvent;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "<init>", "()V", "DropDownChanged", "Lcom/kursx/smartbook/settings/vm/event/PronunciationSettingsEvent$DropDownChanged;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class PronunciationSettingsEvent implements SettingsUiEvent {

    /* JADX INFO: loaded from: classes13.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/PronunciationSettingsEvent$DropDownChanged;", "Lcom/kursx/smartbook/settings/vm/event/PronunciationSettingsEvent;", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", C14170v8.h.f104147L, "<init>", "(Lcom/kursx/smartbook/prefs/SBKey;I)V", "a", "Lcom/kursx/smartbook/prefs/SBKey;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()Lcom/kursx/smartbook/prefs/SBKey;", "I", "()I", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class DropDownChanged extends PronunciationSettingsEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SBKey sbKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int position;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DropDownChanged(SBKey sbKey, int i3) {
            super(null);
            Intrinsics.m151744j(sbKey, "sbKey");
            this.sbKey = sbKey;
            this.position = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final SBKey getSbKey() {
            return this.sbKey;
        }
    }

    private PronunciationSettingsEvent() {
    }

    public /* synthetic */ PronunciationSettingsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
