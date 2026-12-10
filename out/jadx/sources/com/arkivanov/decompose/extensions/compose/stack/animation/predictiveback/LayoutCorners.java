package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0080\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016¨\u0006\u0019"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorners;", "", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;", "topStart", "topEnd", "bottomEnd", "bottomStart", "<init>", "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
public final /* data */ class LayoutCorners {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final LayoutCorner topStart;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final LayoutCorner topEnd;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final LayoutCorner bottomEnd;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final LayoutCorner bottomStart;

    public LayoutCorners(LayoutCorner topStart, LayoutCorner topEnd, LayoutCorner bottomEnd, LayoutCorner bottomStart) {
        Intrinsics.m151744j(topStart, "topStart");
        Intrinsics.m151744j(topEnd, "topEnd");
        Intrinsics.m151744j(bottomEnd, "bottomEnd");
        Intrinsics.m151744j(bottomStart, "bottomStart");
        this.topStart = topStart;
        this.topEnd = topEnd;
        this.bottomEnd = bottomEnd;
        this.bottomStart = bottomStart;
    }

    public /* synthetic */ LayoutCorners(LayoutCorner layoutCorner, LayoutCorner layoutCorner2, LayoutCorner layoutCorner3, LayoutCorner layoutCorner4, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? new LayoutCorner(0.0f, false, 3, null) : layoutCorner, (i3 & 2) != 0 ? new LayoutCorner(0.0f, false, 3, null) : layoutCorner2, (i3 & 4) != 0 ? new LayoutCorner(0.0f, false, 3, null) : layoutCorner3, (i3 & 8) != 0 ? new LayoutCorner(0.0f, false, 3, null) : layoutCorner4);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final LayoutCorner getBottomEnd() {
        return this.bottomEnd;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final LayoutCorner getBottomStart() {
        return this.bottomStart;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final LayoutCorner getTopEnd() {
        return this.topEnd;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final LayoutCorner getTopStart() {
        return this.topStart;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LayoutCorners)) {
            return false;
        }
        LayoutCorners layoutCorners = (LayoutCorners) other;
        return Intrinsics.m151739e(this.topStart, layoutCorners.topStart) && Intrinsics.m151739e(this.topEnd, layoutCorners.topEnd) && Intrinsics.m151739e(this.bottomEnd, layoutCorners.bottomEnd) && Intrinsics.m151739e(this.bottomStart, layoutCorners.bottomStart);
    }

    public int hashCode() {
        return (((((this.topStart.hashCode() * 31) + this.topEnd.hashCode()) * 31) + this.bottomEnd.hashCode()) * 31) + this.bottomStart.hashCode();
    }

    public String toString() {
        return "LayoutCorners(topStart=" + this.topStart + ", topEnd=" + this.topEnd + ", bottomEnd=" + this.bottomEnd + ", bottomStart=" + this.bottomStart + ')';
    }
}
