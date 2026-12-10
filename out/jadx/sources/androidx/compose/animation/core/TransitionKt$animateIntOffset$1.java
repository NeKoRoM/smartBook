package androidx.compose.animation.core;

import androidx.compose.p005ui.unit.IntOffset;
import androidx.compose.p005ui.unit.IntOffsetKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class TransitionKt$animateIntOffset$1 extends Lambda implements Function3<Transition.Segment<Object>, Composer, Integer, SpringSpec<IntOffset>> {

    /* JADX INFO: renamed from: g */
    public static final TransitionKt$animateIntOffset$1 f5261g = new TransitionKt$animateIntOffset$1();

    public TransitionKt$animateIntOffset$1() {
        super(3);
    }

    /* JADX INFO: renamed from: b */
    public final SpringSpec m3672b(Transition.Segment segment, Composer composer, int i3) {
        composer.mo14936q(-1953479610);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-1953479610, i3, -1, "androidx.compose.animation.core.animateIntOffset.<anonymous> (Transition.kt:2088)");
        }
        SpringSpec springSpecM3256l = AnimationSpecKt.m3256l(0.0f, 0.0f, IntOffset.m23595b(IntOffsetKt.m23610a(1, 1)), 3, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return springSpecM3256l;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m3672b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
