package com.kursx.smartbook.settings.translators.comparing;

import androidx.compose.material.TextKt;
import androidx.compose.p005ui.text.font.FontWeight;
import androidx.compose.p005ui.unit.TextUnitKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.kursx.smartbook.p225ui.Colors;
import com.kursx.smartbook.p225ui.SmartBookThemeKt;
import com.kursx.smartbook.strings.StringRes;
import com.kursx.smartbook.strings.StringResKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComposableSingletons$ComparingFragmentKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$ComparingFragmentKt f116771a = new ComposableSingletons$ComparingFragmentKt();

    /* JADX INFO: renamed from: b */
    public static Function2 f116772b = ComposableLambdaKt.m16514c(-1069217594, false, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.settings.translators.comparing.ComposableSingletons$ComparingFragmentKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m107866b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(-1069217594, i3, -1, "com.kursx.smartbook.settings.translators.comparing.ComposableSingletons$ComparingFragmentKt.lambda-1.<anonymous> (ComparingFragment.kt:81)");
            }
            TextKt.m10467c(StringResKt.m109986d(StringRes.compare, new Object[0], composer, 6), null, ((Colors) composer.mo14900C(SmartBookThemeKt.m111126f())).getStrongGrayTextColor(), TextUnitKt.m23667f(20), null, FontWeight.INSTANCE.m22887f(), null, 0L, null, null, TextUnitKt.m23667f(24), 0, false, 0, 0, null, null, composer, 199680, 6, 130002);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m107866b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function2 m107865a() {
        return f116772b;
    }
}
