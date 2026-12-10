package com.kursx.smartbook.known.words.view;

import androidx.compose.material3.TextKt;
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

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComposableSingletons$AddKnowWordsContentKt {

    /* JADX INFO: renamed from: a */
    public static final ComposableSingletons$AddKnowWordsContentKt f110903a = new ComposableSingletons$AddKnowWordsContentKt();

    /* JADX INFO: renamed from: b */
    public static Function2 f110904b = ComposableLambdaKt.m16514c(619523007, false, new Function2<Composer, Integer, Unit>() { // from class: com.kursx.smartbook.known.words.view.ComposableSingletons$AddKnowWordsContentKt$lambda-1$1
        /* JADX INFO: renamed from: b */
        public final void m103892b(Composer composer, int i3) {
            if ((i3 & 3) == 2 && composer.mo14921b()) {
                composer.mo14930k();
                return;
            }
            if (ComposerKt.m15069J()) {
                ComposerKt.m15078S(619523007, i3, -1, "com.kursx.smartbook.known.words.view.ComposableSingletons$AddKnowWordsContentKt.lambda-1.<anonymous> (AddKnowWordsContent.kt:57)");
            }
            TextKt.m13179c(StringResKt.m109986d(StringRes.text, new Object[0], composer, 6), null, ((Colors) composer.mo14900C(SmartBookThemeKt.m111126f())).getGrayTextColor(), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 131066);
            if (ComposerKt.m15069J()) {
                ComposerKt.m15077R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m103892b((Composer) obj, ((Number) obj2).intValue());
            return Unit.f175455a;
        }
    });

    /* JADX INFO: renamed from: a */
    public final Function2 m103891a() {
        return f110904b;
    }
}
