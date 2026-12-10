package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.p005ui.unit.C1840Dp;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001f\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001f\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u0016R\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0017\u0010\u0016R\u001f\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0019"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/CornerRadii;", "", "Landroidx/compose/ui/unit/Dp;", "topLeft", "topRight", "bottomRight", "bottomLeft", "<init>", "(Landroidx/compose/ui/unit/Dp;Landroidx/compose/ui/unit/Dp;Landroidx/compose/ui/unit/Dp;Landroidx/compose/ui/unit/Dp;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroidx/compose/ui/unit/Dp;", "c", "()Landroidx/compose/ui/unit/Dp;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final /* data */ class CornerRadii {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final C1840Dp topLeft;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final C1840Dp topRight;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final C1840Dp bottomRight;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata and from toString */
    private final C1840Dp bottomLeft;

    private CornerRadii(C1840Dp c1840Dp, C1840Dp c1840Dp2, C1840Dp c1840Dp3, C1840Dp c1840Dp4) {
        this.topLeft = c1840Dp;
        this.topRight = c1840Dp2;
        this.bottomRight = c1840Dp3;
        this.bottomLeft = c1840Dp4;
    }

    public /* synthetic */ CornerRadii(C1840Dp c1840Dp, C1840Dp c1840Dp2, C1840Dp c1840Dp3, C1840Dp c1840Dp4, DefaultConstructorMarker defaultConstructorMarker) {
        this(c1840Dp, c1840Dp2, c1840Dp3, c1840Dp4);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final C1840Dp getBottomLeft() {
        return this.bottomLeft;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final C1840Dp getBottomRight() {
        return this.bottomRight;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final C1840Dp getTopLeft() {
        return this.topLeft;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final C1840Dp getTopRight() {
        return this.topRight;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CornerRadii)) {
            return false;
        }
        CornerRadii cornerRadii = (CornerRadii) other;
        return Intrinsics.m151739e(this.topLeft, cornerRadii.topLeft) && Intrinsics.m151739e(this.topRight, cornerRadii.topRight) && Intrinsics.m151739e(this.bottomRight, cornerRadii.bottomRight) && Intrinsics.m151739e(this.bottomLeft, cornerRadii.bottomLeft);
    }

    public int hashCode() {
        C1840Dp c1840Dp = this.topLeft;
        int iM23556k = (c1840Dp == null ? 0 : C1840Dp.m23556k(c1840Dp.getValue())) * 31;
        C1840Dp c1840Dp2 = this.topRight;
        int iM23556k2 = (iM23556k + (c1840Dp2 == null ? 0 : C1840Dp.m23556k(c1840Dp2.getValue()))) * 31;
        C1840Dp c1840Dp3 = this.bottomRight;
        int iM23556k3 = (iM23556k2 + (c1840Dp3 == null ? 0 : C1840Dp.m23556k(c1840Dp3.getValue()))) * 31;
        C1840Dp c1840Dp4 = this.bottomLeft;
        return iM23556k3 + (c1840Dp4 != null ? C1840Dp.m23556k(c1840Dp4.getValue()) : 0);
    }

    public String toString() {
        return "CornerRadii(topLeft=" + this.topLeft + ", topRight=" + this.topRight + ", bottomRight=" + this.bottomRight + ", bottomLeft=" + this.bottomLeft + ')';
    }
}
