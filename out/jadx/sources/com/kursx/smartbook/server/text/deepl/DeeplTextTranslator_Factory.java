package com.kursx.smartbook.server.text.deepl;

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

/* JADX INFO: loaded from: classes11.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class DeeplTextTranslator_Factory implements Factory<DeeplTextTranslator> {

    /* JADX INFO: renamed from: a */
    private final Provider f115059a;

    /* JADX INFO: renamed from: b */
    private final Provider f115060b;

    /* JADX INFO: renamed from: c */
    private final Provider f115061c;

    /* JADX INFO: renamed from: d */
    private final Provider f115062d;

    /* JADX INFO: renamed from: e */
    private final Provider f115063e;

    /* JADX INFO: renamed from: f */
    private final Provider f115064f;

    /* JADX INFO: renamed from: g */
    private final Provider f115065g;

    /* JADX INFO: renamed from: h */
    private final Provider f115066h;

    /* JADX INFO: renamed from: i */
    private final Provider f115067i;

    /* JADX INFO: renamed from: b */
    public static DeeplTextTranslator m106541b(DeeplApi deeplApi, DeeplApi deeplApi2, EncrDataImpl encrDataImpl, Analytics analytics, NetworkManager networkManager, Preferences preferences, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, LanguageStorage languageStorage) {
        return new DeeplTextTranslator(deeplApi, deeplApi2, encrDataImpl, analytics, networkManager, preferences, purchasesChecker, textTranslationRepository, languageStorage);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public DeeplTextTranslator get() {
        return m106541b((DeeplApi) this.f115059a.get(), (DeeplApi) this.f115060b.get(), (EncrDataImpl) this.f115061c.get(), (Analytics) this.f115062d.get(), (NetworkManager) this.f115063e.get(), (Preferences) this.f115064f.get(), (PurchasesChecker) this.f115065g.get(), (TextTranslationRepository) this.f115066h.get(), (LanguageStorage) this.f115067i.get());
    }
}
