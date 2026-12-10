package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposableSingletons$BasicTextFieldKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$BasicTextFieldKt f9913a = new ComposableSingletons$BasicTextFieldKt();

    /* JADX INFO: renamed from: b */
    public static Function3 f9914b = ComposableLambdaKt.m16514c(997835932, false, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m7011b(Function2 function2, Composer composer, int i3) {
            if ((i3 & 6) == 0) {
                i3 |= composer.mo14911N(function2) ? 4 : 2;
            }
            if ((i3 & 19) == 18 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(997835932, i3, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda-1.<anonymous> (BasicTextField.kt:610)");
            }
            function2.invoke(composer, Integer.valueOf(i3 & 14));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m7011b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: c */
    public static Function3 f9915c = ComposableLambdaKt.m16514c(2105616367, false, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt$lambda-2$1
        /* JADX INFO: renamed from: b */
        public final void m7012b(Function2 function2, Composer composer, int i3) {
            if ((i3 & 6) == 0) {
                i3 |= composer.mo14911N(function2) ? 4 : 2;
            }
            if ((i3 & 19) == 18 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(2105616367, i3, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda-2.<anonymous> (BasicTextField.kt:762)");
            }
            function2.invoke(composer, Integer.valueOf(i3 & 14));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m7012b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: d */
    public static Function3 f9916d = ComposableLambdaKt.m16514c(434140383, false, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt$lambda-3$1
        /* JADX INFO: renamed from: b */
        public final void m7013b(Function2 function2, Composer composer, int i3) {
            if ((i3 & 6) == 0) {
                i3 |= composer.mo14911N(function2) ? 4 : 2;
            }
            if ((i3 & 19) == 18 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(434140383, i3, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda-3.<anonymous> (BasicTextField.kt:806)");
            }
            function2.invoke(composer, Integer.valueOf(i3 & 14));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m7013b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: e */
    public static Function3 f9917e = ComposableLambdaKt.m16514c(-34833998, false, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt$lambda-4$1
        /* JADX INFO: renamed from: b */
        public final void m7014b(Function2 function2, Composer composer, int i3) {
            if ((i3 & 6) == 0) {
                i3 |= composer.mo14911N(function2) ? 4 : 2;
            }
            if ((i3 & 19) == 18 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-34833998, i3, -1, "androidx.compose.foundation.text.ComposableSingletons$BasicTextFieldKt.lambda-4.<anonymous> (BasicTextField.kt:846)");
            }
            function2.invoke(composer, Integer.valueOf(i3 & 14));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m7014b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function3 m7007a() {
        return f9914b;
    }

    /* JADX INFO: renamed from: b */
    public final Function3 m7008b() {
        return f9915c;
    }

    /* JADX INFO: renamed from: c */
    public final Function3 m7009c() {
        return f9916d;
    }

    /* JADX INFO: renamed from: d */
    public final Function3 m7010d() {
        return f9917e;
    }
}
