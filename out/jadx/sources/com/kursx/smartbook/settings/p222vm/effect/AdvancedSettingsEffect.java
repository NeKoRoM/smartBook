package com.kursx.smartbook.settings.p222vm.effect;

import android.net.Uri;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\n\u0004\u0005\u0006\u0007\b\t\n\u000b\f\rB\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\n\u000e\u000f\u0010\u0011\u0012\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "Lcom/kursx/smartbook/settings/vm/effect/SettingsUiEffect;", "<init>", "()V", "ShowToast", "ShowToastMessage", "ImportBackup", "ShowProgressDialog", "ShowResultDialog", "ShareBackupIntent", "HideProgressDialog", "OpenStoreWithExport", "ShowResetDialog", "OpenLink", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$HideProgressDialog;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ImportBackup;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$OpenLink;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$OpenStoreWithExport;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShareBackupIntent;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowProgressDialog;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowResetDialog;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowResultDialog;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowToast;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowToastMessage;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class AdvancedSettingsEffect implements SettingsUiEffect {

    /* JADX INFO: loaded from: classes7.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$HideProgressDialog;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class HideProgressDialog extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a */
        public static final HideProgressDialog f117144a = new HideProgressDialog();

        private HideProgressDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof HideProgressDialog);
        }

        public int hashCode() {
            return 1098560552;
        }

        public String toString() {
            return "HideProgressDialog";
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ImportBackup;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ImportBackup extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a */
        public static final ImportBackup f117145a = new ImportBackup();

        private ImportBackup() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ImportBackup);
        }

        public int hashCode() {
            return 1506541304;
        }

        public String toString() {
            return "ImportBackup";
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$OpenLink;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "", "link", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OpenLink extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String link;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenLink(String link) {
            super(null);
            Intrinsics.m151744j(link, "link");
            this.link = link;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLink() {
            return this.link;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$OpenStoreWithExport;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class OpenStoreWithExport extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a */
        public static final OpenStoreWithExport f117147a = new OpenStoreWithExport();

        private OpenStoreWithExport() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof OpenStoreWithExport);
        }

        public int hashCode() {
            return 940025312;
        }

        public String toString() {
            return "OpenStoreWithExport";
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShareBackupIntent;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "Landroid/net/Uri;", "uri", "<init>", "(Landroid/net/Uri;)V", "a", "Landroid/net/Uri;", "()Landroid/net/Uri;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShareBackupIntent extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final Uri uri;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShareBackupIntent(Uri uri) {
            super(null);
            Intrinsics.m151744j(uri, "uri");
            this.uri = uri;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final Uri getUri() {
            return this.uri;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowProgressDialog;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "", NotificationCompat.CATEGORY_PROGRESS, "<init>", "(I)V", "a", "I", "()I", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowProgressDialog extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int progress;

        public ShowProgressDialog(int i3) {
            super(null);
            this.progress = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getProgress() {
            return this.progress;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowResetDialog;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "<init>", "()V", "equals", "", "other", "", "hashCode", "", "toString", "", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final /* data */ class ShowResetDialog extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a */
        public static final ShowResetDialog f117150a = new ShowResetDialog();

        private ShowResetDialog() {
            super(null);
        }

        public boolean equals(Object other) {
            return this == other || (other instanceof ShowResetDialog);
        }

        public int hashCode() {
            return 2118908265;
        }

        public String toString() {
            return "ShowResetDialog";
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowResultDialog;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowResultDialog extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ShowResultDialog(String message) {
            super(null);
            Intrinsics.m151744j(message, "message");
            this.message = message;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }
    }

    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowToast;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "", PglCryptUtils.KEY_MESSAGE, "<init>", "(I)V", "a", "I", "()I", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowToast extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int message;

        public ShowToast(int i3) {
            super(null);
            this.message = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getMessage() {
            return this.message;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect$ShowToastMessage;", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;", "", "a", "Ljava/lang/String;", "()Ljava/lang/String;", PglCryptUtils.KEY_MESSAGE, "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class ShowToastMessage extends AdvancedSettingsEffect {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String message;

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getMessage() {
            return this.message;
        }
    }

    private AdvancedSettingsEffect() {
    }

    public /* synthetic */ AdvancedSettingsEffect(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
