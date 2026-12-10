package androidx.compose.material;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposableSingletons$BottomSheetScaffoldKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$BottomSheetScaffoldKt f12797a = new ComposableSingletons$BottomSheetScaffoldKt();

    /* JADX INFO: renamed from: b */
    public static Function3 f12798b = ComposableLambdaKt.m16514c(239945703, false, new Function3<SnackbarHostState, Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m9452b(SnackbarHostState snackbarHostState, Composer composer, int i3) {
            if ((i3 & 6) == 0) {
                i3 |= composer.mo14935p(snackbarHostState) ? 4 : 2;
            }
            if ((i3 & 19) == 18 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(239945703, i3, -1, "androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt.lambda-1.<anonymous> (BottomSheetScaffold.kt:336)");
            }
            SnackbarHostKt.m10113b(snackbarHostState, null, null, composer, i3 & 14, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m9452b((SnackbarHostState) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: c */
    public static Function2 f12799c = ComposableLambdaKt.m16514c(690018774, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt$lambda-2$1
        /* JADX INFO: renamed from: b */
        public final void m9453b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(690018774, i3, -1, "androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt.lambda-2.<anonymous> (BottomSheetScaffold.kt:504)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m9453b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: d */
    public static Function2 f12800d = ComposableLambdaKt.m16514c(1054313561, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt$lambda-3$1
        /* JADX INFO: renamed from: b */
        public final void m9454b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1054313561, i3, -1, "androidx.compose.material.ComposableSingletons$BottomSheetScaffoldKt.lambda-3.<anonymous> (BottomSheetScaffold.kt:507)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m9454b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function3 m9449a() {
        return f12798b;
    }

    /* JADX INFO: renamed from: b */
    public final Function2 m9450b() {
        return f12799c;
    }

    /* JADX INFO: renamed from: c */
    public final Function2 m9451c() {
        return f12800d;
    }
}
