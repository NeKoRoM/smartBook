package com.kursx.smartbook.settings.p222vm.event;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.UiEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\t\u0002\u0003\u0004\u0005\u0006\u0007\b\t\n\u0082\u0001\f\u000b\f\r\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "Lcom/kursx/smartbook/shared/UiEvent;", "Refresh", "ItemChanged", "StringPreferenceChanged", "IntPreferenceChanged", "FloatPreferenceChanged", "BooleanPreferenceChanged", "SwitchItemChanged", "CollapsableRadioCheckedChanged", "OpenLink", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "Lcom/kursx/smartbook/settings/vm/event/BookSettingsEvent;", "Lcom/kursx/smartbook/settings/vm/event/PronunciationSettingsEvent;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$BooleanPreferenceChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$CollapsableRadioCheckedChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$FloatPreferenceChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$IntPreferenceChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$ItemChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$OpenLink;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$Refresh;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$StringPreferenceChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$SwitchItemChanged;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public interface SettingsUiEvent extends UiEvent {

    /* JADX INFO: loaded from: classes11.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$BooleanPreferenceChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", "value", "<init>", "(Lcom/kursx/smartbook/prefs/SBKey;Z)V", "a", "Lcom/kursx/smartbook/prefs/SBKey;", "()Lcom/kursx/smartbook/prefs/SBKey;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class BooleanPreferenceChanged implements SettingsUiEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SBKey sbKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean value;

        public BooleanPreferenceChanged(SBKey sbKey, boolean z2) {
            Intrinsics.m151744j(sbKey, "sbKey");
            this.sbKey = sbKey;
            this.value = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SBKey getSbKey() {
            return this.sbKey;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$CollapsableRadioCheckedChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "", C14170v8.h.f104147L, "", "checked", "<init>", "(IZ)V", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "Z", "()Z", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class CollapsableRadioCheckedChanged implements SettingsUiEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int position;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean checked;

        public CollapsableRadioCheckedChanged(int i3, boolean z2) {
            this.position = i3;
            this.checked = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getPosition() {
            return this.position;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$FloatPreferenceChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", "value", "<init>", "(Lcom/kursx/smartbook/prefs/SBKey;F)V", "a", "Lcom/kursx/smartbook/prefs/SBKey;", "()Lcom/kursx/smartbook/prefs/SBKey;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "F", "()F", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class FloatPreferenceChanged implements SettingsUiEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SBKey sbKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final float value;

        public FloatPreferenceChanged(SBKey sbKey, float f3) {
            Intrinsics.m151744j(sbKey, "sbKey");
            this.sbKey = sbKey;
            this.value = f3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SBKey getSbKey() {
            return this.sbKey;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final float getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$IntPreferenceChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", "value", "<init>", "(Lcom/kursx/smartbook/prefs/SBKey;I)V", "a", "Lcom/kursx/smartbook/prefs/SBKey;", "()Lcom/kursx/smartbook/prefs/SBKey;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "()I", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class IntPreferenceChanged implements SettingsUiEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SBKey sbKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final int value;

        public IntPreferenceChanged(SBKey sbKey, int i3) {
            Intrinsics.m151744j(sbKey, "sbKey");
            this.sbKey = sbKey;
            this.value = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SBKey getSbKey() {
            return this.sbKey;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$ItemChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "", C14170v8.h.f104147L, "", "value", "<init>", "(ILjava/lang/Object;)V", "a", "I", "()I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/Object;", "()Ljava/lang/Object;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ItemChanged implements SettingsUiEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int position;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final Object value;

        public ItemChanged(int i3, Object value) {
            Intrinsics.m151744j(value, "value");
            this.position = i3;
            this.value = value;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPosition() {
            return this.position;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Object getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$OpenLink;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "", "link", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OpenLink implements SettingsUiEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String link;

        public OpenLink(String link) {
            Intrinsics.m151744j(link, "link");
            this.link = link;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLink() {
            return this.link;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$Refresh;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class Refresh implements SettingsUiEvent {

        /* JADX INFO: renamed from: a */
        public static final Refresh f117185a = new Refresh();

        private Refresh() {
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof Refresh);
        }

        public int hashCode() {
            return -2132092186;
        }

        public String toString() {
            return "Refresh";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$StringPreferenceChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "Lcom/kursx/smartbook/prefs/SBKey;", "sbKey", "", "value", "<init>", "(Lcom/kursx/smartbook/prefs/SBKey;Ljava/lang/String;)V", "a", "Lcom/kursx/smartbook/prefs/SBKey;", "()Lcom/kursx/smartbook/prefs/SBKey;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class StringPreferenceChanged implements SettingsUiEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final SBKey sbKey;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final String value;

        public StringPreferenceChanged(SBKey sbKey, String value) {
            Intrinsics.m151744j(sbKey, "sbKey");
            Intrinsics.m151744j(value, "value");
            this.sbKey = sbKey;
            this.value = value;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final SBKey getSbKey() {
            return this.sbKey;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent$SwitchItemChanged;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "", C14170v8.h.f104147L, "", "checked", "<init>", "(IZ)V", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "Z", "()Z", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class SwitchItemChanged implements SettingsUiEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int position;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean checked;

        public SwitchItemChanged(int i3, boolean z2) {
            this.position = i3;
            this.checked = z2;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getPosition() {
            return this.position;
        }
    }
}
