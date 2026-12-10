package com.kursx.smartbook.entities;

import androidx.compose.animation.AbstractC0536a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u000bR\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m150671d2 = {"Lcom/kursx/smartbook/entities/CheckableItem;", "", "", "value", "", "checked", "<init>", "(Ljava/lang/String;Z)V", "a", "(Ljava/lang/String;Z)Lcom/kursx/smartbook/entities/CheckableItem;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "c", "()Z", "e", "(Z)V", "entities_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class CheckableItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String value;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private boolean checked;

    public CheckableItem(String value, boolean z2) {
        Intrinsics.m151744j(value, "value");
        this.value = value;
        this.checked = z2;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ CheckableItem m102597b(CheckableItem checkableItem, String str, boolean z2, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            str = checkableItem.value;
        }
        if ((i3 & 2) != 0) {
            z2 = checkableItem.checked;
        }
        return checkableItem.m102598a(str, z2);
    }

    /* JADX INFO: renamed from: a */
    public final CheckableItem m102598a(String value, boolean checked) {
        Intrinsics.m151744j(value, "value");
        return new CheckableItem(value, checked);
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* JADX INFO: renamed from: e */
    public final void m102601e(boolean z2) {
        this.checked = z2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckableItem)) {
            return false;
        }
        CheckableItem checkableItem = (CheckableItem) other;
        return Intrinsics.m151739e(this.value, checkableItem.value) && this.checked == checkableItem.checked;
    }

    public int hashCode() {
        return (this.value.hashCode() * 31) + AbstractC0536a.m3176a(this.checked);
    }

    public String toString() {
        return "CheckableItem(value=" + this.value + ", checked=" + this.checked + ")";
    }
}
