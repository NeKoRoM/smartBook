package androidx.compose.animation.core;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class TransitionKt$animateValue$1 extends Lambda implements Function3<Transition.Segment<Object>, Composer, Integer, SpringSpec<Object>> {

    /* JADX INFO: renamed from: g */
    public static final TransitionKt$animateValue$1 f5266g = new TransitionKt$animateValue$1();

    public TransitionKt$animateValue$1() {
        super(3);
    }

    /* JADX INFO: renamed from: b */
    public final SpringSpec m3677b(Transition.Segment segment, Composer composer, int i3) {
        composer.mo14936q(-895531546);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-895531546, i3, -1, "androidx.compose.animation.core.animateValue.<anonymous> (Transition.kt:1880)");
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
        return m3677b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
