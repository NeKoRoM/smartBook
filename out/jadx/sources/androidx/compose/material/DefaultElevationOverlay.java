package androidx.compose.material;

import androidx.compose.p005ui.graphics.ColorKt;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.p420ws.WebSocketProtocol;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\"\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m150671d2 = {"Landroidx/compose/material/DefaultElevationOverlay;", "Landroidx/compose/material/ElevationOverlay;", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "color", "Landroidx/compose/ui/unit/Dp;", "elevation", "a", "(JFLandroidx/compose/runtime/Composer;I)J", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class DefaultElevationOverlay implements ElevationOverlay {

    /* JADX INFO: renamed from: a */
    public static final DefaultElevationOverlay f12871a = new DefaultElevationOverlay();

    private DefaultElevationOverlay() {
    }

    @Override // androidx.compose.material.ElevationOverlay
    /* JADX INFO: renamed from: a */
    public long mo9489a(long j3, float f3, Composer composer, int i3) {
        composer.mo14936q(-1687113661);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1687113661, i3, -1, "androidx.compose.material.DefaultElevationOverlay.apply (ElevationOverlay.kt:68)");
        }
        Colors colorsM9756a = MaterialTheme.f13391a.m9756a(composer, 6);
        if (C1840Dp.m23552g(f3, C1840Dp.m23553h(0)) <= 0 || colorsM9756a.m9421o()) {
            composer.mo14936q(1169152471);
            composer.mo14933n();
        } else {
            composer.mo14936q(1169013963);
            j3 = ColorKt.m17853g(ElevationOverlayKt.m9636b(j3, f3, composer, i3 & WebSocketProtocol.PAYLOAD_SHORT), j3);
            composer.mo14933n();
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return j3;
    }
}
