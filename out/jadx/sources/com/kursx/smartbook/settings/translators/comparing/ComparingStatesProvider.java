package com.kursx.smartbook.settings.translators.comparing;

import androidx.compose.p005ui.tooling.preview.PreviewParameterProvider;
import androidx.compose.runtime.internal.StabilityInferred;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.WordTranslator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* JADX INFO: loaded from: classes3.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 \u00032\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0004¨\u0006\u0005"}, m150671d2 = {"Lcom/kursx/smartbook/settings/translators/comparing/ComparingStatesProvider;", "Landroidx/compose/ui/tooling/preview/PreviewParameterProvider;", "Lcom/kursx/smartbook/settings/translators/comparing/ComparingState;", "a", "Companion", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class ComparingStatesProvider implements PreviewParameterProvider<ComparingState> {

    /* JADX INFO: renamed from: b */
    public static final int f116720b = 8;

    /* JADX INFO: renamed from: c */
    private static final List f116721c;

    static {
        TextTranslator textTranslator = TextTranslator.DeepL;
        ComparingState.Translation translation = new ComparingState.Translation("Мистер и миссис Дурсли из дома номер четыре по улице Прайвет Драйв с гордостью заявили, что они совершенно нормальные, спасибо вам большое.", CollectionsKt.m151033e(textTranslator));
        TextTranslator textTranslator2 = TextTranslator.GoogleText;
        f116721c = CollectionsKt.m151033e(new ComparingState(0, "Mr. and Mrs. Dursley, of number four, Privet Drive, were proud to say that they were perfectly normal, thank you very much.", false, CollectionsKt.m151045q(translation, new ComparingState.Translation("Г-н. и миссис Дурслей, номер четыре, «Привет Драйв», с гордостью говорил, что они были совершенно нормальными, большое спасибо.", CollectionsKt.m151033e(textTranslator2)), new ComparingState.Translation("Господин и миссис Дурсли, из числа четырех, Привет Драйв, были горды, чтобы сказать, что они были совершенно нормальными, спасибо большое.", CollectionsKt.m151033e(TextTranslator.Papago)), new ComparingState.Translation("Мистер и миссис Дурсли, дом номер четыре по Тисовой улице, с гордостью сказали, что они совершенно нормальные люди, большое вам спасибо.", CollectionsKt.m151033e(TextTranslator.Deep)), new ComparingState.Translation("Мистер. и миссис. Дурсль, из числа четырех, Прайвет драйв, были с гордостью сказать, что они были совершенно нормально, спасибо.", CollectionsKt.m151033e(TextTranslator.YandexText)), new ComparingState.Translation("Мистер и миссис Дёрсли, номер четыре, Privet Drive, с гордостью сказали, что они совершенно нормальные, большое спасибо.", CollectionsKt.m151033e(TextTranslator.Microsoft))), CollectionsKt.m151036h(new ComparingState.Result(textTranslator, 5), new ComparingState.Result(textTranslator2, 1), new ComparingState.Result(WordTranslator.YandexWord, 15))));
    }
}
