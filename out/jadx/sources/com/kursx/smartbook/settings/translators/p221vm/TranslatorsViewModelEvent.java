package com.kursx.smartbook.settings.translators.p221vm;

import androidx.compose.runtime.internal.StabilityInferred;
import com.json.C14170v8;
import com.kursx.smartbook.shared.UiEvent;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent;", "Lcom/kursx/smartbook/shared/UiEvent;", "<init>", "()V", "OpenBrowser", "OnClickItem", "OnCheckItem", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent$OnCheckItem;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent$OnClickItem;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent$OpenBrowser;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public abstract class TranslatorsViewModelEvent implements UiEvent {

    /* JADX INFO: loaded from: classes11.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\n\u0010\f\u001a\u0004\b\b\u0010\r¨\u0006\u000e"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent$OnCheckItem;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent;", "", C14170v8.h.f104147L, "", "checked", "<init>", "(IZ)V", "a", "I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "Z", "()Z", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnCheckItem extends TranslatorsViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int position;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final boolean checked;

        public OnCheckItem(int i3, boolean z2) {
            super(null);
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

    /* JADX INFO: loaded from: classes12.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent$OnClickItem;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent;", "", C14170v8.h.f104147L, "<init>", "(I)V", "a", "I", "()I", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OnClickItem extends TranslatorsViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final int position;

        public OnClickItem(int i3) {
            super(null);
            this.position = i3;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getPosition() {
            return this.position;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent$OpenBrowser;", "Lcom/kursx/smartbook/settings/translators/vm/TranslatorsViewModelEvent;", "", "link", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class OpenBrowser extends TranslatorsViewModelEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private final String link;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OpenBrowser(String link) {
            super(null);
            Intrinsics.m151744j(link, "link");
            this.link = link;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getLink() {
            return this.link;
        }
    }

    private TranslatorsViewModelEvent() {
    }

    public /* synthetic */ TranslatorsViewModelEvent(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }
}
