package com.kursx.smartbook.translation.p224vm;

import android.text.SpannableString;
import android.text.style.StyleSpan;
import androidx.core.app.NotificationCompat;
import androidx.p504lifecycle.ViewModelKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.kursx.smartbook.entities.TextTranslator;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.entities.WordTranslator;
import com.kursx.smartbook.server.response.AiDefinitionsResponse;
import com.kursx.smartbook.server.response.AiEtymologyResponse;
import com.kursx.smartbook.server.response.AiExamplesResponse;
import com.kursx.smartbook.server.response.AiExplanationResponse;
import com.kursx.smartbook.server.response.AiGrammarResponse;
import com.kursx.smartbook.server.response.AiInitialFormResponse;
import com.kursx.smartbook.server.response.AiSynonymsResponse;
import com.kursx.smartbook.server.response.AiTranscriptionResponse;
import com.kursx.smartbook.server.usecase.AiDefinitionsUseCase;
import com.kursx.smartbook.server.usecase.AiEtymologyUseCase;
import com.kursx.smartbook.server.usecase.AiExamplesUseCase;
import com.kursx.smartbook.server.usecase.AiExplanationUseCase;
import com.kursx.smartbook.server.usecase.AiGrammarUseCase;
import com.kursx.smartbook.server.usecase.AiInitialFormUseCase;
import com.kursx.smartbook.server.usecase.AiSynonymsUseCase;
import com.kursx.smartbook.server.usecase.AiTranscriptionUseCase;
import com.kursx.smartbook.shared.BaseViewModel;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.ViewModelFactory;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.assisted.AssistedFactory;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0019\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001:\u0001LBQ\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017JM\u0010!\u001a\u00020 \"\u0004\b\u0000\u0010\u00182\"\u0010\u001d\u001a\u001e\b\u0001\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001b0\u001a\u0012\u0006\u0012\u0004\u0018\u00010\u001c0\u00192\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\u001e0\u0019H\u0002¢\u0006\u0004\b!\u0010\"J/\u0010)\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b)\u0010*J'\u0010,\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010+\u001a\u00020%H\u0002¢\u0006\u0004\b,\u0010-J'\u0010.\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010+\u001a\u00020%H\u0002¢\u0006\u0004\b.\u0010-J/\u0010/\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010'\u001a\u00020%2\u0006\u0010(\u001a\u00020%H\u0002¢\u0006\u0004\b/\u0010*J'\u00100\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010+\u001a\u00020%H\u0002¢\u0006\u0004\b0\u0010-J'\u00102\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u00101\u001a\u00020%H\u0002¢\u0006\u0004\b2\u0010-J'\u00103\u001a\u00020 2\u0006\u0010$\u001a\u00020#2\u0006\u0010&\u001a\u00020%2\u0006\u0010+\u001a\u00020%H\u0002¢\u0006\u0004\b3\u0010-J'\u00105\u001a\u00020 2\u0006\u0010$\u001a\u0002042\u0006\u0010&\u001a\u00020%2\u0006\u0010+\u001a\u00020%H\u0002¢\u0006\u0004\b5\u00106J\u0017\u00108\u001a\u00020 2\u0006\u00107\u001a\u00020\u0002H\u0016¢\u0006\u0004\b8\u00109R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b:\u0010;R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b>\u0010?R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010AR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bD\u0010ER\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bH\u0010IR\u0014\u0010\u0015\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010K¨\u0006M"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorViewModel;", "Lcom/kursx/smartbook/shared/BaseViewModel;", "Lcom/kursx/smartbook/translation/vm/TranslatorEvent;", "Lcom/kursx/smartbook/translation/vm/TranslatorEffect;", "Lcom/kursx/smartbook/server/usecase/AiDefinitionsUseCase;", "aiDefinitions", "Lcom/kursx/smartbook/server/usecase/AiExamplesUseCase;", "aiExamples", "Lcom/kursx/smartbook/server/usecase/AiSynonymsUseCase;", "aiSynonyms", "Lcom/kursx/smartbook/server/usecase/AiTranscriptionUseCase;", "aiTranscription", "Lcom/kursx/smartbook/server/usecase/AiExplanationUseCase;", "aiExplanation", "Lcom/kursx/smartbook/server/usecase/AiInitialFormUseCase;", "aiInitialForm", "Lcom/kursx/smartbook/server/usecase/AiGrammarUseCase;", "aiGrammar", "Lcom/kursx/smartbook/server/usecase/AiEtymologyUseCase;", "aiEtymology", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "<init>", "(Lcom/kursx/smartbook/server/usecase/AiDefinitionsUseCase;Lcom/kursx/smartbook/server/usecase/AiExamplesUseCase;Lcom/kursx/smartbook/server/usecase/AiSynonymsUseCase;Lcom/kursx/smartbook/server/usecase/AiTranscriptionUseCase;Lcom/kursx/smartbook/server/usecase/AiExplanationUseCase;Lcom/kursx/smartbook/server/usecase/AiInitialFormUseCase;Lcom/kursx/smartbook/server/usecase/AiGrammarUseCase;Lcom/kursx/smartbook/server/usecase/AiEtymologyUseCase;Lcom/kursx/smartbook/shared/StringResource;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "Lkotlin/Result;", "", "block", "", "parseResponse", "", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "Lcom/kursx/smartbook/entities/WordTranslator;", "translator", "", "text", "from", "to", "H", "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "language", "L", "(Lcom/kursx/smartbook/entities/WordTranslator;Ljava/lang/String;Ljava/lang/String;)V", "U", "J", "W", "context", "N", "S", "Lcom/kursx/smartbook/entities/Translator;", "P", "(Lcom/kursx/smartbook/entities/Translator;Ljava/lang/String;Ljava/lang/String;)V", NotificationCompat.CATEGORY_EVENT, "F", "(Lcom/kursx/smartbook/translation/vm/TranslatorEvent;)V", "g", "Lcom/kursx/smartbook/server/usecase/AiDefinitionsUseCase;", "h", "Lcom/kursx/smartbook/server/usecase/AiExamplesUseCase;", "i", "Lcom/kursx/smartbook/server/usecase/AiSynonymsUseCase;", "j", "Lcom/kursx/smartbook/server/usecase/AiTranscriptionUseCase;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/server/usecase/AiExplanationUseCase;", "l", "Lcom/kursx/smartbook/server/usecase/AiInitialFormUseCase;", "m", "Lcom/kursx/smartbook/server/usecase/AiGrammarUseCase;", C13832nb.f102296q, "Lcom/kursx/smartbook/server/usecase/AiEtymologyUseCase;", "o", "Lcom/kursx/smartbook/shared/StringResource;", "Factory", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class TranslatorViewModel extends BaseViewModel<TranslatorEvent, TranslatorEffect> {

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final AiDefinitionsUseCase aiDefinitions;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final AiExamplesUseCase aiExamples;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final AiSynonymsUseCase aiSynonyms;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final AiTranscriptionUseCase aiTranscription;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final AiExplanationUseCase aiExplanation;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final AiInitialFormUseCase aiInitialForm;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final AiGrammarUseCase aiGrammar;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final AiEtymologyUseCase aiEtymology;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final StringResource stringResource;

    /* JADX INFO: loaded from: classes.dex */
    @Metadata(m150670d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001¨\u0006\u0003"}, m150671d2 = {"Lcom/kursx/smartbook/translation/vm/TranslatorViewModel$Factory;", "Lcom/kursx/smartbook/shared/ViewModelFactory;", "Lcom/kursx/smartbook/translation/vm/TranslatorViewModel;", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    @AssistedFactory
    public interface Factory extends ViewModelFactory<TranslatorViewModel> {
    }

    public TranslatorViewModel(AiDefinitionsUseCase aiDefinitions, AiExamplesUseCase aiExamples, AiSynonymsUseCase aiSynonyms, AiTranscriptionUseCase aiTranscription, AiExplanationUseCase aiExplanation, AiInitialFormUseCase aiInitialForm, AiGrammarUseCase aiGrammar, AiEtymologyUseCase aiEtymology, StringResource stringResource) {
        Intrinsics.m151744j(aiDefinitions, "aiDefinitions");
        Intrinsics.m151744j(aiExamples, "aiExamples");
        Intrinsics.m151744j(aiSynonyms, "aiSynonyms");
        Intrinsics.m151744j(aiTranscription, "aiTranscription");
        Intrinsics.m151744j(aiExplanation, "aiExplanation");
        Intrinsics.m151744j(aiInitialForm, "aiInitialForm");
        Intrinsics.m151744j(aiGrammar, "aiGrammar");
        Intrinsics.m151744j(aiEtymology, "aiEtymology");
        Intrinsics.m151744j(stringResource, "stringResource");
        this.aiDefinitions = aiDefinitions;
        this.aiExamples = aiExamples;
        this.aiSynonyms = aiSynonyms;
        this.aiTranscription = aiTranscription;
        this.aiExplanation = aiExplanation;
        this.aiInitialForm = aiInitialForm;
        this.aiGrammar = aiGrammar;
        this.aiEtymology = aiEtymology;
        this.stringResource = stringResource;
    }

    /* JADX INFO: renamed from: G */
    private final void m110833G(Function1 block, Function1 parseResponse) {
        BuildersKt__Builders_commonKt.m158294d(ViewModelKt.m31475a(this), null, null, new TranslatorViewModel$receiveData$1(block, this, parseResponse, null), 3, null);
    }

    /* JADX INFO: renamed from: H */
    private final void m110834H(WordTranslator translator, String text, String from, String to) {
        m110833G(new TranslatorViewModel$receiveDefinitions$1(this, translator, text, from, to, null), new Function1() { // from class: com.kursx.smartbook.translation.vm.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorViewModel.m110835I((AiDefinitionsResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final CharSequence m110835I(AiDefinitionsResponse it) {
        Intrinsics.m151744j(it, "it");
        return it.getDefinitions();
    }

    /* JADX INFO: renamed from: J */
    private final void m110836J(WordTranslator translator, String text, String from, String to) {
        m110833G(new TranslatorViewModel$receiveEtymology$1(this, translator, text, from, to, null), new Function1() { // from class: com.kursx.smartbook.translation.vm.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorViewModel.m110837K((AiEtymologyResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public static final CharSequence m110837K(AiEtymologyResponse it) {
        Intrinsics.m151744j(it, "it");
        return it.getEtymology();
    }

    /* JADX INFO: renamed from: L */
    private final void m110838L(WordTranslator translator, final String text, String language) {
        m110833G(new TranslatorViewModel$receiveExamples$1(this, translator, text, language, null), new Function1() { // from class: com.kursx.smartbook.translation.vm.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorViewModel.m110839M(text, (AiExamplesResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final CharSequence m110839M(String str, AiExamplesResponse response) {
        Intrinsics.m151744j(response, "response");
        SpannableString spannableString = new SpannableString(response.getExamples());
        int iK0 = StringsKt.m158035k0(response.getExamples(), str, 0, true, 2, null);
        while (iK0 >= 0) {
            int length = iK0 + str.length();
            spannableString.setSpan(new StyleSpan(1), iK0, length, 33);
            iK0 = StringsKt.m158035k0(response.getExamples(), str, length, false, 4, null);
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: N */
    private final void m110840N(WordTranslator translator, String text, String context) {
        m110833G(new TranslatorViewModel$receiveExplanation$1(this, translator, text, context, null), new Function1() { // from class: com.kursx.smartbook.translation.vm.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorViewModel.m110841O((AiExplanationResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static final CharSequence m110841O(AiExplanationResponse it) {
        Intrinsics.m151744j(it, "it");
        return it.getExplanation();
    }

    /* JADX INFO: renamed from: P */
    private final void m110842P(final Translator translator, String text, String language) {
        if (text.length() > 3000) {
            m108183k(new Function0() { // from class: com.kursx.smartbook.translation.vm.g
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TranslatorViewModel.m110844R(this.f121056b);
                }
            });
        } else {
            m110833G(new TranslatorViewModel$receiveGrammar$2(this, translator, text, language, null), new Function1() { // from class: com.kursx.smartbook.translation.vm.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return TranslatorViewModel.m110843Q(translator, (AiGrammarResponse) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static final CharSequence m110843Q(Translator translator, AiGrammarResponse response) {
        Intrinsics.m151744j(response, "response");
        String strM157912j = new Regex("[\\*#]").m157912j(response.getGrammar(), "");
        SpannableString spannableString = new SpannableString(strM157912j);
        for (Pair pair : translator == TextTranslator.Gemini ? CollectionsKt.m151042n() : CollectionsKt.m151045q(TuplesKt.m150704a("(^- [^-]+ -)|(\n- [^-]+ -)|((?<=\n)- [^-]+ -)", 2), TuplesKt.m150704a("(^  - [^-]+ -)|(\n  - [^-]+ -)|((?<=\n)  - [^-]+ -)", 4))) {
            String str = (String) pair.getFirst();
            int iIntValue = ((Number) pair.getSecond()).intValue();
            for (MatchResult matchResult : Regex.m157906f(new Regex(str), strM157912j, 0, 2, null)) {
                spannableString.setSpan(new StyleSpan(1), matchResult.mo157893d().getStart().intValue() + iIntValue, matchResult.mo157893d().mo27675d().intValue() - 1, 33);
            }
        }
        return spannableString;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final TranslatorEffect m110844R(TranslatorViewModel translatorViewModel) {
        return new TranslatorEffect.ShowAiResponse(translatorViewModel.stringResource.invoke(R.string.f117922z, new Object[0]));
    }

    /* JADX INFO: renamed from: S */
    private final void m110845S(WordTranslator translator, String text, String language) {
        m110833G(new TranslatorViewModel$receiveInitialForm$1(this, translator, text, language, null), new Function1() { // from class: com.kursx.smartbook.translation.vm.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorViewModel.m110846T((AiInitialFormResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final CharSequence m110846T(AiInitialFormResponse it) {
        Intrinsics.m151744j(it, "it");
        return it.getInitial();
    }

    /* JADX INFO: renamed from: U */
    private final void m110847U(WordTranslator translator, String text, String language) {
        m110833G(new TranslatorViewModel$receiveSynonyms$1(this, translator, text, language, null), new Function1() { // from class: com.kursx.smartbook.translation.vm.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorViewModel.m110848V((AiSynonymsResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public static final CharSequence m110848V(AiSynonymsResponse it) {
        Intrinsics.m151744j(it, "it");
        return it.getSynonyms();
    }

    /* JADX INFO: renamed from: W */
    private final void m110849W(WordTranslator translator, String text, String language) {
        m110833G(new TranslatorViewModel$receiveTranscription$1(this, translator, text, language, null), new Function1() { // from class: com.kursx.smartbook.translation.vm.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TranslatorViewModel.m110850X((AiTranscriptionResponse) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final CharSequence m110850X(AiTranscriptionResponse it) {
        Intrinsics.m151744j(it, "it");
        return it.getTranscription();
    }

    @Override // com.kursx.smartbook.shared.BaseViewModel
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public void mo103456j(TranslatorEvent event) {
        Intrinsics.m151744j(event, "event");
        if (event instanceof TranslatorEvent.ReceiveExamples) {
            TranslatorEvent.ReceiveExamples receiveExamples = (TranslatorEvent.ReceiveExamples) event;
            m110838L(receiveExamples.getTranslator(), receiveExamples.getText(), receiveExamples.getLanguage());
            return;
        }
        if (event instanceof TranslatorEvent.ReceiveSynonyms) {
            TranslatorEvent.ReceiveSynonyms receiveSynonyms = (TranslatorEvent.ReceiveSynonyms) event;
            m110847U(receiveSynonyms.getTranslator(), receiveSynonyms.getText(), receiveSynonyms.getLanguage());
            return;
        }
        if (event instanceof TranslatorEvent.ReceiveTranscription) {
            TranslatorEvent.ReceiveTranscription receiveTranscription = (TranslatorEvent.ReceiveTranscription) event;
            m110849W(receiveTranscription.getTranslator(), receiveTranscription.getText(), receiveTranscription.getLanguage());
            return;
        }
        if (event instanceof TranslatorEvent.ReceiveDefinitions) {
            TranslatorEvent.ReceiveDefinitions receiveDefinitions = (TranslatorEvent.ReceiveDefinitions) event;
            m110834H(receiveDefinitions.getTranslator(), receiveDefinitions.getText(), receiveDefinitions.getFrom(), receiveDefinitions.getTo());
            return;
        }
        if (event instanceof TranslatorEvent.ReceiveExplanation) {
            TranslatorEvent.ReceiveExplanation receiveExplanation = (TranslatorEvent.ReceiveExplanation) event;
            m110840N(receiveExplanation.getTranslator(), receiveExplanation.getText(), receiveExplanation.getContext());
            return;
        }
        if (event instanceof TranslatorEvent.ReceiveInitialForm) {
            TranslatorEvent.ReceiveInitialForm receiveInitialForm = (TranslatorEvent.ReceiveInitialForm) event;
            m110845S(receiveInitialForm.getTranslator(), receiveInitialForm.getText(), receiveInitialForm.getLanguage());
        } else if (event instanceof TranslatorEvent.ReceiveGramma) {
            TranslatorEvent.ReceiveGramma receiveGramma = (TranslatorEvent.ReceiveGramma) event;
            m110842P(receiveGramma.getTranslator(), receiveGramma.getText(), receiveGramma.getLanguage());
        } else {
            if (!(event instanceof TranslatorEvent.ReceiveEtymology)) {
                throw new NoWhenBranchMatchedException();
            }
            TranslatorEvent.ReceiveEtymology receiveEtymology = (TranslatorEvent.ReceiveEtymology) event;
            m110836J(receiveEtymology.getTranslator(), receiveEtymology.getText(), receiveEtymology.getFrom(), receiveEtymology.getTo());
        }
    }
}
