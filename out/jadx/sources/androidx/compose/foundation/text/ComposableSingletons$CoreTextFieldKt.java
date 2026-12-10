package androidx.compose.foundation.text;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class ComposableSingletons$CoreTextFieldKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$CoreTextFieldKt f9922a = new ComposableSingletons$CoreTextFieldKt();

    /* JADX INFO: renamed from: b */
    public static Function3 f9923b = ComposableLambdaKt.m16514c(671295101, false, new Function3<Function2<? super Composer, ? super Integer, ? extends Unit>, Composer, Integer, Unit>() { // from class: androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m7016b(Function2 function2, Composer composer, int i3) {
            if ((i3 & 6) == 0) {
                i3 |= composer.mo14911N(function2) ? 4 : 2;
            }
            if ((i3 & 19) == 18 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(671295101, i3, -1, "androidx.compose.foundation.text.ComposableSingletons$CoreTextFieldKt.lambda-1.<anonymous> (CoreTextField.kt:219)");
            }
            function2.invoke(composer, Integer.valueOf(i3 & 14));
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
            m7016b((Function2) obj, (Composer) obj2, ((Number) obj3).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function3 m7015a() {
        return f9923b;
    }
}
