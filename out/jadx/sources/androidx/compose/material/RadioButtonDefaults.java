package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes8.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m150671d2 = {"Landroidx/compose/material/RadioButtonDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "selectedColor", "unselectedColor", "disabledColor", "Landroidx/compose/material/RadioButtonColors;", "a", "(JJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/RadioButtonColors;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RadioButtonDefaults {

    /* JADX INFO: renamed from: a */
    public static final RadioButtonDefaults f13884a = new RadioButtonDefaults();

    private RadioButtonDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final RadioButtonColors m9968a(long j3, long j4, long j5, Composer composer, int i3, int i4) {
        long jM9418l = (i4 & 1) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9418l() : j3;
        long jM17826l = (i4 & 2) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        long jM17826l2 = (i4 & 4) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j5;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(1370708026, i3, -1, "androidx.compose.material.RadioButtonDefaults.colors (RadioButton.kt:165)");
        }
        boolean z2 = (((6 ^ (i3 & 14)) > 4 && composer.mo14941v(jM9418l)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14941v(jM17826l)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14941v(jM17826l2)) || (i3 & 384) == 256);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new DefaultRadioButtonColors(jM9418l, jM17826l, jM17826l2, null);
            composer.mo14902E(objMo14909L);
        }
        DefaultRadioButtonColors defaultRadioButtonColors = (DefaultRadioButtonColors) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultRadioButtonColors;
    }
}
