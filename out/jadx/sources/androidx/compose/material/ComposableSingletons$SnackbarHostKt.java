package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposableSingletons$SnackbarHostKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$SnackbarHostKt f12821a = new ComposableSingletons$SnackbarHostKt();

    /* JADX INFO: renamed from: b */
    public static Function3 f12822b = ComposableLambdaKt.m16514c(996639038, false, new Function3<SnackbarData, Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$SnackbarHostKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m9472b(SnackbarData snackbarData, Composer composer, int i3) {
            int i4;
            if ((i3 & 6) == 0) {
                i4 = i3 | ((i3 & 8) == 0 ? composer.mo14935p(snackbarData) : composer.mo14911N(snackbarData) ? 4 : 2);
            } else {
                i4 = i3;
            }
            if ((i4 & 19) == 18 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(996639038, i4, -1, "androidx.compose.material.ComposableSingletons$SnackbarHostKt.lambda-1.<anonymous> (SnackbarHost.kt:156)");
            }
            SnackbarKt.m10133d(snackbarData, null, false, null, 0L, 0L, 0L, 0.0f, composer, i4 & 14, 254);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m9472b((SnackbarData) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function3 m9471a() {
        return f12822b;
    }
}
