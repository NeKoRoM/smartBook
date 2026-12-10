package androidx.compose.material.icons.filled;

import androidx.compose.material.icons.Icons;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.graphics.SolidColor;
import androidx.compose.p005ui.graphics.StrokeCap;
import androidx.compose.p005ui.graphics.StrokeJoin;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.p005ui.graphics.vector.PathBuilder;
import androidx.compose.p005ui.graphics.vector.VectorKt;
import androidx.compose.p005ui.unit.C1840Dp;
import com.json.mediationsdk.metadata.C13781a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.Segment;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u0015\u0010\u0006\u001a\u00020\u0000*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0001\u0010\u0005¨\u0006\u0007"}, m150671d2 = {"Landroidx/compose/ui/graphics/vector/ImageVector;", "a", "Landroidx/compose/ui/graphics/vector/ImageVector;", "_close", "Landroidx/compose/material/icons/Icons$Filled;", "(Landroidx/compose/material/icons/Icons$Filled;)Landroidx/compose/ui/graphics/vector/ImageVector;", "Close", "material-icons-core_release"}, m150672k = 2, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CloseKt {

    /* JADX INFO: renamed from: a */
    private static ImageVector f15459a;

    /* JADX INFO: renamed from: a */
    public static final ImageVector m10508a(Icons.Filled filled) {
        ImageVector imageVector = f15459a;
        if (imageVector != null) {
            Intrinsics.m151741g(imageVector);
            return imageVector;
        }
        ImageVector.Builder builder = new ImageVector.Builder("Filled.Close", C1840Dp.m23553h(24.0f), C1840Dp.m23553h(24.0f), 24.0f, 24.0f, 0L, 0, false, 96, null);
        int iM19014b = VectorKt.m19014b();
        SolidColor solidColor = new SolidColor(Color.INSTANCE.m17837a(), null);
        int iM18176a = StrokeCap.INSTANCE.m18176a();
        int iM18189a = StrokeJoin.INSTANCE.m18189a();
        PathBuilder pathBuilder = new PathBuilder();
        pathBuilder.m18858g(19.0f, 6.41f);
        pathBuilder.m18856e(17.59f, 5.0f);
        pathBuilder.m18856e(12.0f, 10.59f);
        pathBuilder.m18856e(6.41f, 5.0f);
        pathBuilder.m18856e(5.0f, 6.41f);
        pathBuilder.m18856e(10.59f, 12.0f);
        pathBuilder.m18856e(5.0f, 17.59f);
        pathBuilder.m18856e(6.41f, 19.0f);
        pathBuilder.m18856e(12.0f, 13.41f);
        pathBuilder.m18856e(17.59f, 19.0f);
        pathBuilder.m18856e(19.0f, 17.59f);
        pathBuilder.m18856e(13.41f, 12.0f);
        pathBuilder.m18852a();
        ImageVector imageVectorM18833f = builder.m18832c(pathBuilder.m18854c(), (14336 & 2) != 0 ? VectorKt.m19014b() : iM19014b, (14336 & 4) != 0 ? "" : "", (14336 & 8) != 0 ? null : solidColor, (14336 & 16) != 0 ? 1.0f : 1.0f, (14336 & 32) == 0 ? null : null, (14336 & 64) != 0 ? 1.0f : 1.0f, (14336 & 128) != 0 ? 0.0f : 1.0f, (14336 & 256) != 0 ? VectorKt.m19015c() : iM18176a, (14336 & 512) != 0 ? VectorKt.m19016d() : iM18189a, (14336 & 1024) != 0 ? 4.0f : 1.0f, (14336 & C13781a.f101803n) != 0 ? 0.0f : 0.0f, (14336 & 4096) == 0 ? 0.0f : 1.0f, (14336 & Segment.SIZE) == 0 ? 0.0f : 0.0f).m18833f();
        f15459a = imageVectorM18833f;
        Intrinsics.m151741g(imageVectorM18833f);
        return imageVectorM18833f;
    }
}
