package androidx.compose.animation.core;

import androidx.compose.p005ui.unit.C1840Dp;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 176)
@SourceDebugExtension
public final class TransitionKt$animateDp$1 extends Lambda implements Function3<Transition.Segment<Object>, Composer, Integer, SpringSpec<C1840Dp>> {

    /* JADX INFO: renamed from: g */
    public static final TransitionKt$animateDp$1 f5258g = new TransitionKt$animateDp$1();

    public TransitionKt$animateDp$1() {
        super(3);
    }

    /* JADX INFO: renamed from: b */
    public final SpringSpec m3669b(Transition.Segment segment, Composer composer, int i3) {
        composer.mo14936q(-575880366);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15078S(-575880366, i3, -1, "androidx.compose.animation.core.animateDp.<anonymous> (Transition.kt:1994)");
        }
        SpringSpec springSpecM3256l = AnimationSpecKt.m3256l(0.0f, 0.0f, C1840Dp.m23551d(VisibilityThresholdsKt.m3745a(C1840Dp.INSTANCE)), 3, null);
        if (ComposerKt.m15069J()) {
            ComposerKt.m15077R();
        }
        composer.mo14933n();
        return springSpecM3256l;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return m3669b((Transition.Segment) obj, (Composer) obj2, ((Number) obj3).intValue());
    }
}
