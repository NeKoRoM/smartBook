package androidx.compose.material;

import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.StabilityInferred;
import com.json.InterfaceC13347c3;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JD\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00042\b\b\u0002\u0010\t\u001a\u00020\u0004H\u0007ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, m150671d2 = {"Landroidx/compose/material/CheckboxDefaults;", "", "<init>", "()V", "Landroidx/compose/ui/graphics/Color;", "checkedColor", "uncheckedColor", "checkmarkColor", "disabledColor", "disabledIndeterminateColor", "Landroidx/compose/material/CheckboxColors;", "a", "(JJJJJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material/CheckboxColors;", "material_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class CheckboxDefaults {

    /* JADX INFO: renamed from: a */
    public static final CheckboxDefaults f12660a = new CheckboxDefaults();

    private CheckboxDefaults() {
    }

    /* JADX INFO: renamed from: a */
    public final CheckboxColors m9352a(long j3, long j4, long j5, long j6, long j7, Composer composer, int i3, int i4) {
        long jM17826l;
        long jM9418l = (i4 & 1) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9418l() : j3;
        long jM17826l2 = (i4 & 2) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null) : j4;
        long jM9420n = (i4 & 4) != 0 ? MaterialTheme.f13391a.m9756a(composer, 6).m9420n() : j5;
        long jM17826l3 = (i4 & 8) != 0 ? Color.m17826l(MaterialTheme.f13391a.m9756a(composer, 6).m9415i(), ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null) : j6;
        if ((i4 & 16) != 0) {
            jM17826l = Color.m17826l(jM9418l, ContentAlpha.f12829a.m9478b(composer, 6), 0.0f, 0.0f, 0.0f, 14, null);
        } else {
            jM17826l = j7;
        }
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(469524104, i3, -1, "androidx.compose.material.CheckboxDefaults.colors (Checkbox.kt:231)");
        }
        boolean z2 = ((((i3 & 14) ^ 6) > 4 && composer.mo14941v(jM9418l)) || (i3 & 6) == 4) | ((((i3 & InterfaceC13347c3.d.b.INSTANCE_DESTROYED) ^ 48) > 32 && composer.mo14941v(jM17826l2)) || (i3 & 48) == 32) | ((((i3 & 896) ^ 384) > 256 && composer.mo14941v(jM9420n)) || (i3 & 384) == 256) | ((((i3 & 7168) ^ 3072) > 2048 && composer.mo14941v(jM17826l3)) || (i3 & 3072) == 2048) | ((((57344 & i3) ^ 24576) > 16384 && composer.mo14941v(jM17826l)) || (i3 & 24576) == 16384);
        Object objMo14909L = composer.mo14909L();
        if (z2 || objMo14909L == Composer.INSTANCE.m14946a()) {
            long j8 = jM17826l;
            long j9 = jM17826l3;
            objMo14909L = new DefaultCheckboxColors(jM9420n, Color.m17826l(jM9420n, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), jM9418l, Color.m17826l(jM9418l, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), j9, Color.m17826l(j9, 0.0f, 0.0f, 0.0f, 0.0f, 14, null), j8, jM9418l, jM17826l2, j9, j8, null);
            composer.mo14902E(objMo14909L);
        }
        DefaultCheckboxColors defaultCheckboxColors = (DefaultCheckboxColors) objMo14909L;
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        return defaultCheckboxColors;
    }
}
