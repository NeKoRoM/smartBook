package androidx.compose.material.ripple;

import androidx.compose.animation.AbstractC0536a;
import androidx.compose.foundation.Indication;
import androidx.compose.foundation.IndicationInstance;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.SnapshotStateKt;
import androidx.compose.runtime.Stable;
import androidx.compose.runtime.State;
import com.json.InterfaceC13347c3;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\b!\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJF\u0010\u0013\u001a\u00020\u00122\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u0006H'ø\u0001\u0000¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00022\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0096\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u001a\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u000e\u0010\u001eR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006 "}, m150671d2 = {"Landroidx/compose/material/ripple/Ripple;", "Landroidx/compose/foundation/Indication;", "", "bounded", "Landroidx/compose/ui/unit/Dp;", "radius", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/graphics/Color;", "color", "<init>", "(ZFLandroidx/compose/runtime/State;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/foundation/interaction/InteractionSource;", "interactionSource", "Landroidx/compose/foundation/IndicationInstance;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/IndicationInstance;", "Landroidx/compose/material/ripple/RippleAlpha;", "rippleAlpha", "Landroidx/compose/material/ripple/RippleIndicationInstance;", "c", "(Landroidx/compose/foundation/interaction/InteractionSource;ZFLandroidx/compose/runtime/State;Landroidx/compose/runtime/State;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material/ripple/RippleIndicationInstance;", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "a", "Z", "F", "Landroidx/compose/runtime/State;", "material-ripple_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Stable
@Deprecated
@SourceDebugExtension
public abstract class Ripple implements Indication {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean bounded;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final float radius;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final State color;

    private Ripple(boolean z2, float f3, State state) {
        this.bounded = z2;
        this.radius = f3;
        this.color = state;
    }

    public /* synthetic */ Ripple(boolean z2, float f3, State state, DefaultConstructorMarker defaultConstructorMarker) {
        this(z2, f3, state);
    }

    @Override // androidx.compose.foundation.Indication
    /* JADX INFO: renamed from: b */
    public final IndicationInstance mo3993b(InteractionSource interactionSource, Composer composer, int i3) {
        long jMo9441a;
        composer.mo14936q(988743187);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(988743187, i3, -1, "androidx.compose.material.ripple.Ripple.rememberUpdatedInstance (Ripple.kt:196)");
        }
        RippleTheme rippleTheme = (RippleTheme) composer.mo14900C(RippleThemeKt.m10677d());
        if (((Color) this.color.getValue()).getValue() != 16) {
            composer.mo14936q(-303571590);
            composer.mo14933n();
            jMo9441a = ((Color) this.color.getValue()).getValue();
        } else {
            composer.mo14936q(-303521246);
            jMo9441a = rippleTheme.mo9441a(composer, 0);
            composer.mo14933n();
        }
        int i4 = i3 & 14;
        RippleIndicationInstance rippleIndicationInstanceMo10616c = mo10616c(interactionSource, this.bounded, this.radius, SnapshotStateKt.m15832o(Color.m17822h(jMo9441a), composer, 0), SnapshotStateKt.m15832o(rippleTheme.mo9442b(composer, 0), composer, 0), composer, i4 | ((i3 << 12) & 458752));
        boolean zMo14911N = composer.mo14911N(rippleIndicationInstanceMo10616c) | (((i4 ^ 6) > 4 && composer.mo14935p(interactionSource)) || (i3 & 6) == 4);
        Object objMo14909L = composer.mo14909L();
        if (zMo14911N || objMo14909L == Composer.INSTANCE.m14946a()) {
            objMo14909L = new Ripple$rememberUpdatedInstance$1$1(interactionSource, rippleIndicationInstanceMo10616c, null);
            composer.mo14902E(objMo14909L);
        }
        EffectsKt.m15219d(rippleIndicationInstanceMo10616c, interactionSource, (Function2) objMo14909L, composer, (i3 << 3) & InterfaceC13347c3.d.b.INSTANCE_DESTROYED);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return rippleIndicationInstanceMo10616c;
    }

    /* JADX INFO: renamed from: c */
    public abstract RippleIndicationInstance mo10616c(InteractionSource interactionSource, boolean z2, float f3, State state, State state2, Composer composer, int i3);

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Ripple)) {
            return false;
        }
        Ripple ripple = (Ripple) other;
        return this.bounded == ripple.bounded && C1840Dp.m23555j(this.radius, ripple.radius) && Intrinsics.m151739e(this.color, ripple.color);
    }

    public int hashCode() {
        return (((AbstractC0536a.m3176a(this.bounded) * 31) + C1840Dp.m23556k(this.radius)) * 31) + this.color.hashCode();
    }
}
