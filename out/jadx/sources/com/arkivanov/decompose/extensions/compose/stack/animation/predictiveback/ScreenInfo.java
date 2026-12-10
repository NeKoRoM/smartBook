package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\b\b\u0082\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\fJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0011\u0010\fJ\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0016\u001a\u0004\b\u0017\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0018\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/ScreenInfo;", "", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/CornerRadii;", "cornerRadii", "", "width", "height", "<init>", "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/CornerRadii;II)V", "a", "()Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/CornerRadii;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "c", "", "toString", "()Ljava/lang/String;", "hashCode", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/CornerRadii;", "getCornerRadii", "I", "getWidth", "getHeight", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final /* data */ class ScreenInfo {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final CornerRadii cornerRadii;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final int width;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata and from toString */
    private final int height;

    public ScreenInfo(CornerRadii cornerRadii, int i3, int i4) {
        Intrinsics.m151744j(cornerRadii, "cornerRadii");
        this.cornerRadii = cornerRadii;
        this.width = i3;
        this.height = i4;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final CornerRadii getCornerRadii() {
        return this.cornerRadii;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final int getWidth() {
        return this.width;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getHeight() {
        return this.height;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScreenInfo)) {
            return false;
        }
        ScreenInfo screenInfo = (ScreenInfo) other;
        return Intrinsics.m151739e(this.cornerRadii, screenInfo.cornerRadii) && this.width == screenInfo.width && this.height == screenInfo.height;
    }

    public int hashCode() {
        return (((this.cornerRadii.hashCode() * 31) + this.width) * 31) + this.height;
    }

    public String toString() {
        return "ScreenInfo(cornerRadii=" + this.cornerRadii + ", width=" + this.width + ", height=" + this.height + ')';
    }
}
