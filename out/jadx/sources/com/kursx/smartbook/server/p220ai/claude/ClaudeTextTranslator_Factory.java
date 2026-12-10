package com.kursx.smartbook.server.p220ai.claude;

import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class ClaudeTextTranslator_Factory implements Factory<ClaudeTextTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f114699a;

    /* JADX INFO: renamed from: b */
    private final Provider f114700b;

    /* JADX INFO: renamed from: c */
    private final Provider f114701c;

    /* JADX INFO: renamed from: d */
    private final Provider f114702d;

    /* JADX INFO: renamed from: e */
    private final Provider f114703e;

    /* JADX INFO: renamed from: f */
    private final Provider f114704f;

    /* JADX INFO: renamed from: g */
    private final Provider f114705g;

    /* JADX INFO: renamed from: h */
    private final Provider f114706h;

    /* JADX INFO: renamed from: b */
    public static ClaudeTextTranslator m106182b(ClaudeApi claudeApi, EncrDataImpl encrDataImpl, Analytics analytics, NetworkManager networkManager, Preferences preferences, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, LanguageStorage languageStorage) {
        return new ClaudeTextTranslator(claudeApi, encrDataImpl, analytics, networkManager, preferences, purchasesChecker, textTranslationRepository, languageStorage);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public ClaudeTextTranslator get() {
        return m106182b((ClaudeApi) this.f114699a.get(), (EncrDataImpl) this.f114700b.get(), (Analytics) this.f114701c.get(), (NetworkManager) this.f114702d.get(), (Preferences) this.f114703e.get(), (PurchasesChecker) this.f114704f.get(), (TextTranslationRepository) this.f114705g.get(), (LanguageStorage) this.f114706h.get());
    }
}
