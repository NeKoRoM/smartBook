package androidx.compose.material3;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposableSingletons$BottomSheetScaffoldKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$BottomSheetScaffoldKt f17016a = new ComposableSingletons$BottomSheetScaffoldKt();

    /* JADX INFO: renamed from: b */
    public static Function2 f17017b = ComposableLambdaKt.m16514c(-927355320, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m11295b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-927355320, i3, -1, "androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt.lambda-1.<anonymous> (BottomSheetScaffold.kt:120)");
            }
            BottomSheetDefaults.f16226a.m10904a(null, 0.0f, 0.0f, null, 0L, composer, 196608, 31);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m11295b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: c */
    public static Function3 f17018c = ComposableLambdaKt.m16514c(923568898, false, new Function3<SnackbarHostState, Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt$lambda-2$1
        /* JADX INFO: renamed from: b */
        public final void m11296b(SnackbarHostState snackbarHostState, Composer composer, int i3) {
            if ((i3 & 6) == 0) {
                i3 |= composer.mo14935p(snackbarHostState) ? 4 : 2;
            }
            if ((i3 & 19) == 18 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(923568898, i3, -1, "androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt.lambda-2.<anonymous> (BottomSheetScaffold.kt:123)");
            }
            SnackbarHostKt.m12891b(snackbarHostState, null, null, composer, i3 & 14, 6);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m11296b((SnackbarHostState) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: d */
    public static Function2 f17019d = ComposableLambdaKt.m16514c(1800698411, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt$lambda-3$1
        /* JADX INFO: renamed from: b */
        public final void m11297b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(1800698411, i3, -1, "androidx.compose.material3.ComposableSingletons$BottomSheetScaffoldKt.lambda-3.<anonymous> (BottomSheetScaffold.kt:358)");
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m11297b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function2 m11292a() {
        return f17017b;
    }

    /* JADX INFO: renamed from: b */
    public final Function3 m11293b() {
        return f17018c;
    }

    /* JADX INFO: renamed from: c */
    public final Function2 m11294c() {
        return f17019d;
    }
}
