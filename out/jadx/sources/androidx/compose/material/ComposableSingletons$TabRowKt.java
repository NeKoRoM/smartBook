package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposableSingletons$TabRowKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$TabRowKt f12824a = new ComposableSingletons$TabRowKt();

    /* JADX INFO: renamed from: b */
    public static Function2 f12825b = ComposableLambdaKt.m16514c(182187156, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$TabRowKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m9475b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(182187156, i3, -1, "androidx.compose.material.ComposableSingletons$TabRowKt.lambda-1.<anonymous> (TabRow.kt:146)");
            }
            TabRowDefaults.f14846a.m10333a(null, 0.0f, 0L, composer, 3072, 7);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m9475b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: c */
    public static Function2 f12826c = ComposableLambdaKt.m16514c(-1480449365, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$TabRowKt$lambda-2$1
        /* JADX INFO: renamed from: b */
        public final void m9476b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1480449365, i3, -1, "androidx.compose.material.ComposableSingletons$TabRowKt.lambda-2.<anonymous> (TabRow.kt:241)");
            }
            TabRowDefaults.f14846a.m10333a(null, 0.0f, 0L, composer, 3072, 7);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m9476b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function2 m9473a() {
        return f12825b;
    }

    /* JADX INFO: renamed from: b */
    public final Function2 m9474b() {
        return f12826c;
    }
}
