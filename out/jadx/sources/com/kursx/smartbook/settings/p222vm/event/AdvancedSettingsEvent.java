package com.kursx.smartbook.settings.p222vm.event;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0007\u0004\u0005\u0006\u0007\b\t\nB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0007\u000b\f\r\u000e\u000f\u0010\u0011¨\u0006\u0012"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "Lcom/kursx/smartbook/settings/vm/event/SettingsUiEvent;", "<init>", "()V", "ClearUnnecessaryFiles", "ShowResetDialog", "ResetSettings", "ProcessBackup", "ImportBackup", "CreateBackup", "CreateSecretBackup", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ClearUnnecessaryFiles;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$CreateBackup;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$CreateSecretBackup;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ImportBackup;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ProcessBackup;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ResetSettings;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ShowResetDialog;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class AdvancedSettingsEvent implements SettingsUiEvent {

    /* JADX INFO: loaded from: classes7.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ClearUnnecessaryFiles;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ClearUnnecessaryFiles extends AdvancedSettingsEvent {

        /* JADX INFO: renamed from: a */
        public static final ClearUnnecessaryFiles f117165a = new ClearUnnecessaryFiles();

        private ClearUnnecessaryFiles() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ClearUnnecessaryFiles);
        }

        public int hashCode() {
            return -388292885;
        }

        public String toString() {
            return "ClearUnnecessaryFiles";
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$CreateBackup;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class CreateBackup extends AdvancedSettingsEvent {

        /* JADX INFO: renamed from: a */
        public static final CreateBackup f117166a = new CreateBackup();

        private CreateBackup() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CreateBackup);
        }

        public int hashCode() {
            return 599321089;
        }

        public String toString() {
            return "CreateBackup";
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$CreateSecretBackup;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class CreateSecretBackup extends AdvancedSettingsEvent {

        /* JADX INFO: renamed from: a */
        public static final CreateSecretBackup f117167a = new CreateSecretBackup();

        private CreateSecretBackup() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof CreateSecretBackup);
        }

        public int hashCode() {
            return -793709167;
        }

        public String toString() {
            return "CreateSecretBackup";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ImportBackup;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ImportBackup extends AdvancedSettingsEvent {

        /* JADX INFO: renamed from: a */
        public static final ImportBackup f117168a = new ImportBackup();

        private ImportBackup() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ImportBackup);
        }

        public int hashCode() {
            return 1309432298;
        }

        public String toString() {
            return "ImportBackup";
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ProcessBackup;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "Ljava/io/File;", C14170v8.h.f104164b, "<init>", "(Ljava/io/File;)V", "a", "Ljava/io/File;", "()Ljava/io/File;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ProcessBackup extends AdvancedSettingsEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final File file;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ProcessBackup(File file) {
            super(null);
            Intrinsics.m151744j(file, "file");
            this.file = file;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final File getFile() {
            return this.file;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ResetSettings;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ResetSettings extends AdvancedSettingsEvent {

        /* JADX INFO: renamed from: a */
        public static final ResetSettings f117170a = new ResetSettings();

        private ResetSettings() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ResetSettings);
        }

        public int hashCode() {
            return -307007793;
        }

        public String toString() {
            return "ResetSettings";
        }
    }

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent$ShowResetDialog;", "Lcom/kursx/smartbook/settings/vm/event/AdvancedSettingsEvent;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ShowResetDialog extends AdvancedSettingsEvent {

        /* JADX INFO: renamed from: a */
        public static final ShowResetDialog f117171a = new ShowResetDialog();

        private ShowResetDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowResetDialog);
        }

        public int hashCode() {
            return 1264804151;
        }

        public String toString() {
            return "ShowResetDialog";
        }
    }

    private AdvancedSettingsEvent() {
    }

    public /* synthetic */ AdvancedSettingsEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
