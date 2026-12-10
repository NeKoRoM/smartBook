package androidx.compose.material;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes12.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\f"}, m150671d2 = {"Landroidx/compose/material/FloatingActionButtonDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/unit/Dp;", "defaultElevation", "pressedElevation", "hoveredElevation", "focusedElevation", "Landroidx/compose/material/FloatingActionButtonElevation;", "a", "(FFFFLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/FloatingActionButtonElevation;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class FloatingActionButtonDefaults {

    /* JADX INFO: renamed from: a */
    public static final FloatingActionButtonDefaults f13251a = new FloatingActionButtonDefaults();

    private FloatingActionButtonDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final FloatingActionButtonElevation m9696a(float f3, float f4, float f5, float f6, Composer composer, int i3, int i4) {
        if ((i4 & 1) != 0) {
            f3 = C1840Dp.m23553h(6);
        }
        float f7 = f3;
        if ((i4 & 2) != 0) {
            f4 = C1840Dp.m23553h(12);
        }
        float f8 = f4;
        if ((i4 & 4) != 0) {
            f5 = C1840Dp.m23553h(8);
        }
        float f9 = f5;
        if ((i4 & 8) != 0) {
            f6 = C1840Dp.m23553h(8);
        }
        float f10 = f6;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(380403812, i3, -1, "androidx.compose.material.FloatingActionButtonDefaults.elevation (FloatingActionButton.kt:248)");
        }
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14939t(f7)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14939t(f8)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14939t(f9)) || (i3 & 384) == 256) | ((((i3 & 7168) ^ 3072) > 2048 && composer.mo14939t(f10)) || (i3 & 3072) == 2048);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new DefaultFloatingActionButtonElevation(f7, f8, f9, f10, null);
            composer.mo14902E(objMo14909L);
        }
        DefaultFloatingActionButtonElevation defaultFloatingActionButtonElevation = (DefaultFloatingActionButtonElevation) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultFloatingActionButtonElevation;
    }
}
