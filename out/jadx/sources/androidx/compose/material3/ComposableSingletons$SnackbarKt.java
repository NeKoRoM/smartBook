package androidx.compose.material3;

import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.CloseKt;
import androidx.compose.material3.internal.Strings;
import androidx.compose.material3.internal.Strings_androidKt;
import androidx.compose.p005ui.graphics.vector.ImageVector;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposableSingletons$SnackbarKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$SnackbarKt f17074a = new ComposableSingletons$SnackbarKt();

    /* JADX INFO: renamed from: b */
    public static Function2 f17075b = ComposableLambdaKt.m16514c(-505750804, false, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.ComposableSingletons$SnackbarKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m11341b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-505750804, i3, -1, "androidx.compose.material3.ComposableSingletons$SnackbarKt.lambda-1.<anonymous> (Snackbar.kt:231)");
            }
            ImageVector imageVectorM10508a = CloseKt.m10508a(Icons.Filled.f15450a);
            Strings.Companion companion = Strings.INSTANCE;
            IconKt.m11891d(imageVectorM10508a, Strings_androidKt.m13855a(Strings.m13850a(R.string.f19612P), composer, 0), null, 0L, composer, 0, 12);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m11341b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function2 m11340a() {
        return f17075b;
    }
}
