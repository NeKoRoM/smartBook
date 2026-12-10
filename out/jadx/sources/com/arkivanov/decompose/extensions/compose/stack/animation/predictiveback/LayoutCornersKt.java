package com.arkivanov.decompose.extensions.compose.stack.animation.predictiveback;

import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00062\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorners;", "", NotificationCompat.CATEGORY_PROGRESS, "Landroidx/compose/foundation/shape/RoundedCornerShape;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorners;F)Landroidx/compose/foundation/shape/RoundedCornerShape;", "Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;", "Landroidx/compose/ui/unit/Dp;", "a", "(Lcom/arkivanov/decompose/extensions/compose/stack/animation/predictiveback/LayoutCorner;F)F", "extensions-compose_release"}, m150672k = 2, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class LayoutCornersKt {
    /* JADX INFO: renamed from: a */
    private static final float m54800a(LayoutCorner layoutCorner, float f3) {
        boolean isFixed = layoutCorner.getIsFixed();
        float radius = layoutCorner.getRadius();
        return isFixed ? radius : C1840Dp.m23553h(radius * f3);
    }

    /* JADX INFO: renamed from: b */
    public static final RoundedCornerShape m54801b(LayoutCorners layoutCorners, float f3) {
        Intrinsics.m151744j(layoutCorners, "<this>");
        return RoundedCornerShapeKt.m6879d(m54800a(layoutCorners.getTopStart(), f3), m54800a(layoutCorners.getTopEnd(), f3), m54800a(layoutCorners.getBottomEnd(), f3), m54800a(layoutCorners.getBottomStart(), f3));
    }
}
