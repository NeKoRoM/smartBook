package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\b\u0080\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00042\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0003\u001a\u00020\u00028\u0006ø\u0001\u0000ø\u0001\u0001¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;", "", "Landroidx/compose/ui/unit/Dp;", "radius", "", "isFixed", "<init>", "(FZLkotlin/jvm/internal/DefaultConstructorMarker;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "F", "()F", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Z", "()Z", "extensions-compose_release"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final /* data */ class LayoutCorner {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
    private final float radius;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
    private final boolean isFixed;

    private LayoutCorner(float f3, boolean z2) {
        this.radius = f3;
        this.isFixed = z2;
    }

    public /* synthetic */ LayoutCorner(float f3, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? C1840Dp.m23553h(16) : f3, (i3 & 2) != 0 ? false : z2, null);
    }

    public /* synthetic */ LayoutCorner(float f3, boolean z2, DefaultConstructorMarker defaultConstructorMarker) {
        this(f3, z2);
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final float getRadius() {
        return this.radius;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final boolean getIsFixed() {
        return this.isFixed;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LayoutCorner)) {
            return false;
        }
        LayoutCorner layoutCorner = (LayoutCorner) other;
        return C1840Dp.m23555j(this.radius, layoutCorner.radius) && this.isFixed == layoutCorner.isFixed;
    }

    public int hashCode() {
        return (C1840Dp.m23556k(this.radius) * 31) + AbstractC0536a.m3176a(this.isFixed);
    }

    public String toString() {
        return "LayoutCorner(radius=" + ((Object) C1840Dp.m23557l(this.radius)) + ", isFixed=" + this.isFixed + ')';
    }
}
