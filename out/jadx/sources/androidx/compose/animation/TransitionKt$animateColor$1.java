package androidx.compose.animation;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.SpringSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.p005ui.graphics.Color;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class TransitionKt$animateColor$1 extends Lambda implements Function3<Transition.Segment<Object>, Composer, Integer, SpringSpec<Color>> {

    /* JADX INFO: renamed from: g */
    public static final TransitionKt$animateColor$1 f4758g = new TransitionKt$animateColor$1();

    public TransitionKt$animateColor$1() {
        super(3);
    }

    /* JADX INFO: renamed from: b */
    public final SpringSpec m3175b(Transition.Segment segment, Composer composer, int i3) {
        composer.mo14936q(-1457805428);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1457805428, i3, -1, "androidx.compose.animation.animateColor.<anonymous> (Transition.kt:64)");
        }
        SpringSpec springSpecM3256l = AnimationSpecKt.m3256l(0.0f, 0.0f, null, 7, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return springSpecM3256l;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m3175b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
