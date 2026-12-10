package androidx.compose.material.internal;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.StrokeJoin;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.graphics.vector.PathBuilder;
import androidx.compose.p005ui.graphics.vector.VectorKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.mediationsdk.metadata.C13781a;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, m150671d2 = {"Landroidx/compose/material/internal/Icons;", "", "()V", "Filled", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class Icons {

    /* JADX INFO: renamed from: a */
    public static final Icons f15497a = new Icons();

    /* JADX INFO: loaded from: classes7.dex */
    @StabilityInferred
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/material/internal/Icons$Filled;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/vector/ImageVector;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/compose/ui/graphics/vector/ImageVector;", "_arrowDropDown", "a", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "ArrowDropDown", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Filled {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private static ImageVector _arrowDropDown;

        /* JADX INFO: renamed from: a */
        public static final Filled f15498a = new Filled();

        /* JADX INFO: renamed from: c */
        public static final int f15500c = 8;

        private Filled() {
        }

        /* JADX INFO: renamed from: a */
        public final ImageVector m10530a() {
            ImageVector imageVector = _arrowDropDown;
            if (imageVector != null) {
                Intrinsics.m151741g(imageVector);
                return imageVector;
            }
            ImageVector.Builder builder = new ImageVector.Builder("Filled.ArrowDropDown", C1840Dp.m23553h(24.0f), C1840Dp.m23553h(24.0f), 24.0f, 24.0f, 0L, 0, false, 224, null);
            int iM19014b = VectorKt.m19014b();
            SolidColor solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
            int iM18176a = StrokeCap.INSTANCE.m18176a();
            int iM18189a = StrokeJoin.INSTANCE.m18189a();
            PathBuilder pathBuilder = new PathBuilder();
            pathBuilder.m18858g(7.0f, 10.0f);
            pathBuilder.m18857f(5.0f, 5.0f);
            pathBuilder.m18857f(5.0f, -5.0f);
            pathBuilder.m18852a();
            ImageVector imageVectorM18833f = builder.m18832c(pathBuilder.m18854c(), (14336 & 2) != 0 ? VectorKt.m19014b() : iM19014b, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? VectorKt.m19015c() : iM18176a, (14336 & 512) != 0 ? VectorKt.m19016d() : iM18189a, (14336 & 1024) != 0 ? 4.0f : 1.0f, (14336 & C13781a.f101803n) != 0 ? 0.0f : 0.0f, (14336 & 4096) == 0 ? 0.0f : 1.0f, (14336 & Segment.SIZE) == 0 ? 0.0f : 0.0f).m18833f();
            _arrowDropDown = imageVectorM18833f;
            Intrinsics.m151741g(imageVectorM18833f);
            return imageVectorM18833f;
        }
    }

    private Icons() {
    }
}
