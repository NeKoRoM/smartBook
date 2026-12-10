package com.kursx.smartbook.translation.p224vm;

import com.kursx.smartbook.server.usecase.AiDefinitionsUseCase;
import com.kursx.smartbook.server.usecase.AiEtymologyUseCase;
import com.kursx.smartbook.server.usecase.AiExamplesUseCase;
import com.kursx.smartbook.server.usecase.AiExplanationUseCase;
import com.kursx.smartbook.server.usecase.AiGrammarUseCase;
import com.kursx.smartbook.server.usecase.AiInitialFormUseCase;
import com.kursx.smartbook.server.usecase.AiSynonymsUseCase;
import com.kursx.smartbook.server.usecase.AiTranscriptionUseCase;
import com.kursx.smartbook.shared.StringResource;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.translation.vm.TranslatorViewModel_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28466TranslatorViewModel_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f121045a;

    /* JADX INFO: renamed from: b */
    private final Provider f121046b;

    /* JADX INFO: renamed from: c */
    private final Provider f121047c;

    /* JADX INFO: renamed from: d */
    private final Provider f121048d;

    /* JADX INFO: renamed from: e */
    private final Provider f121049e;

    /* JADX INFO: renamed from: f */
    private final Provider f121050f;

    /* JADX INFO: renamed from: g */
    private final Provider f121051g;

    /* JADX INFO: renamed from: h */
    private final Provider f121052h;

    /* JADX INFO: renamed from: i */
    private final Provider f121053i;

    /* JADX INFO: renamed from: b */
    public static TranslatorViewModel m110869b(AiDefinitionsUseCase aiDefinitionsUseCase, AiExamplesUseCase aiExamplesUseCase, AiSynonymsUseCase aiSynonymsUseCase, AiTranscriptionUseCase aiTranscriptionUseCase, AiExplanationUseCase aiExplanationUseCase, AiInitialFormUseCase aiInitialFormUseCase, AiGrammarUseCase aiGrammarUseCase, AiEtymologyUseCase aiEtymologyUseCase, StringResource stringResource) {
        return new TranslatorViewModel(aiDefinitionsUseCase, aiExamplesUseCase, aiSynonymsUseCase, aiTranscriptionUseCase, aiExplanationUseCase, aiInitialFormUseCase, aiGrammarUseCase, aiEtymologyUseCase, stringResource);
    }

    /* JADX INFO: renamed from: a */
    public TranslatorViewModel m110870a() {
        return m110869b((AiDefinitionsUseCase) this.f121045a.get(), (AiExamplesUseCase) this.f121046b.get(), (AiSynonymsUseCase) this.f121047c.get(), (AiTranscriptionUseCase) this.f121048d.get(), (AiExplanationUseCase) this.f121049e.get(), (AiInitialFormUseCase) this.f121050f.get(), (AiGrammarUseCase) this.f121051g.get(), (AiEtymologyUseCase) this.f121052h.get(), (StringResource) this.f121053i.get());
    }
}
