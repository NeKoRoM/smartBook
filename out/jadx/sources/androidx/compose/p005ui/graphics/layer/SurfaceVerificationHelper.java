package androidx.compose.p005ui.graphics.layer;

import android.graphics.Canvas;
import android.view.Surface;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes.dex */
@RequiresApi
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m150671d2 = {"Landroidx/compose/ui/graphics/layer/SurfaceVerificationHelper;", "", "<init>", "()V", "Landroid/view/Surface;", "surface", "Landroid/graphics/Canvas;", "a", "(Landroid/view/Surface;)Landroid/graphics/Canvas;", "ui-graphics_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
final class SurfaceVerificationHelper {

    /* JADX INFO: renamed from: a */
    public static final SurfaceVerificationHelper f27057a = new SurfaceVerificationHelper();

    private SurfaceVerificationHelper() {
    }

    @DoNotInline
    @NotNull
    /* JADX INFO: renamed from: a */
    public final Canvas m18685a(@NotNull Surface surface) {
        return surface.lockHardwareCanvas();
    }
}
