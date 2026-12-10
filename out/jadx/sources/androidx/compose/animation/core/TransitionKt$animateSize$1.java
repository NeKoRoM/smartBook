package androidx.compose.animation.core;

import androidx.compose.p005ui.geometry.Size;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class TransitionKt$animateSize$1 extends Lambda implements Function3<Transition.Segment<Object>, Composer, Integer, SpringSpec<Size>> {

    /* JADX INFO: renamed from: g */
    public static final TransitionKt$animateSize$1 f5265g = new TransitionKt$animateSize$1();

    public TransitionKt$animateSize$1() {
        super(3);
    }

    /* JADX INFO: renamed from: b */
    public final SpringSpec m3676b(Transition.Segment segment, Composer composer, int i3) {
        composer.mo14936q(-1607152761);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1607152761, i3, -1, "androidx.compose.animation.core.animateSize.<anonymous> (Transition.kt:2056)");
        }
        SpringSpec springSpecM3256l = AnimationSpecKt.m3256l(0.0f, 0.0f, Size.m17531c(VisibilityThresholdsKt.m3748d(Size.INSTANCE)), 3, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return springSpecM3256l;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m3676b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
