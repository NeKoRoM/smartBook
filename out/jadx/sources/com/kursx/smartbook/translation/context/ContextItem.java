package com.kursx.smartbook.translation.context;

import androidx.compose.animation.AbstractC0536a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m150671d2 = {"Lcom/kursx/smartbook/translation/context/ContextItem;", "", "", "source", "target", "", "isParent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "Z", "()Z", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final /* data */ class ContextItem {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final String source;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final String target;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final boolean isParent;

    public ContextItem(String source, String target, boolean z2) {
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(target, "target");
        this.source = source;
        this.target = target;
        this.isParent = z2;
    }

    public /* synthetic */ ContextItem(String str, String str2, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i3 & 4) != 0 ? false : z2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getSource() {
        return this.source;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getTarget() {
        return this.target;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final boolean getIsParent() {
        return this.isParent;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContextItem)) {
            return false;
        }
        ContextItem contextItem = (ContextItem) other;
        return Intrinsics.m151739e(this.source, contextItem.source) && Intrinsics.m151739e(this.target, contextItem.target) && this.isParent == contextItem.isParent;
    }

    public int hashCode() {
        return (((this.source.hashCode() * 31) + this.target.hashCode()) * 31) + AbstractC0536a.m3176a(this.isParent);
    }

    public String toString() {
        return "ContextItem(source=" + this.source + ", target=" + this.target + ", isParent=" + this.isParent + ")";
    }
}
