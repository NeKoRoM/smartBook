package com.kursx.smartbook.translation;

import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.SingleShotTranslator;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.server.TranslatorImageDirtyHack;
import com.kursx.smartbook.server.google.GoogleWordTranslator;
import com.kursx.smartbook.server.oxford.OxfordTranslator;
import com.kursx.smartbook.server.p220ai.AiTextTranslatorFactory;
import com.kursx.smartbook.server.p220ai.AiWordTranslatorFactory;
import com.kursx.smartbook.server.p220ai.claude.ClaudeTextTranslator;
import com.kursx.smartbook.server.p220ai.gpt.ChatGptTextTranslator;
import com.kursx.smartbook.server.p220ai.open.router.OpenRouterTextTranslator;
import com.kursx.smartbook.server.reverso.ReversoTranslator;
import com.kursx.smartbook.server.text.deepl.DeeplTextTranslator;
import com.kursx.smartbook.server.usecase.OfflineTranslationResponseUseCase;
import com.kursx.smartbook.server.yandex.YandexWordTranslator;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes8.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class TranslationManager_Factory implements Factory<TranslationManager> {

    /* JADX INFO: renamed from: A */
    private final Provider f120060A;

    /* JADX INFO: renamed from: B */
    private final Provider f120061B;

    /* JADX INFO: renamed from: C */
    private final Provider f120062C;

    /* JADX INFO: renamed from: D */
    private final Provider f120063D;

    /* JADX INFO: renamed from: a */
    private final Provider f120064a;

    /* JADX INFO: renamed from: b */
    private final Provider f120065b;

    /* JADX INFO: renamed from: c */
    private final Provider f120066c;

    /* JADX INFO: renamed from: d */
    private final Provider f120067d;

    /* JADX INFO: renamed from: e */
    private final Provider f120068e;

    /* JADX INFO: renamed from: f */
    private final Provider f120069f;

    /* JADX INFO: renamed from: g */
    private final Provider f120070g;

    /* JADX INFO: renamed from: h */
    private final Provider f120071h;

    /* JADX INFO: renamed from: i */
    private final Provider f120072i;

    /* JADX INFO: renamed from: j */
    private final Provider f120073j;

    /* JADX INFO: renamed from: k */
    private final Provider f120074k;

    /* JADX INFO: renamed from: l */
    private final Provider f120075l;

    /* JADX INFO: renamed from: m */
    private final Provider f120076m;

    /* JADX INFO: renamed from: n */
    private final Provider f120077n;

    /* JADX INFO: renamed from: o */
    private final Provider f120078o;

    /* JADX INFO: renamed from: p */
    private final Provider f120079p;

    /* JADX INFO: renamed from: q */
    private final Provider f120080q;

    /* JADX INFO: renamed from: r */
    private final Provider f120081r;

    /* JADX INFO: renamed from: s */
    private final Provider f120082s;

    /* JADX INFO: renamed from: t */
    private final Provider f120083t;

    /* JADX INFO: renamed from: u */
    private final Provider f120084u;

    /* JADX INFO: renamed from: v */
    private final Provider f120085v;

    /* JADX INFO: renamed from: w */
    private final Provider f120086w;

    /* JADX INFO: renamed from: x */
    private final Provider f120087x;

    /* JADX INFO: renamed from: y */
    private final Provider f120088y;

    /* JADX INFO: renamed from: z */
    private final Provider f120089z;

    /* JADX INFO: renamed from: b */
    public static TranslationManager m110169b(CoroutineScope coroutineScope, OfflineTranslationRepository offlineTranslationRepository, Server server, NetworkManager networkManager, RecommendationsRepository recommendationsRepository, TranslateInspector translateInspector, Preferences preferences, EncrDataImpl encrDataImpl, Colors colors, StringResource stringResource, GoogleWordTranslator googleWordTranslator, AiWordTranslatorFactory aiWordTranslatorFactory, AiTextTranslatorFactory aiTextTranslatorFactory, YandexWordTranslator yandexWordTranslator, OxfordTranslator oxfordTranslator, ReversoTranslator reversoTranslator, UpdatesManager updatesManager, TranslatorImageDirtyHack translatorImageDirtyHack, PurchasesChecker purchasesChecker, TextTranslationRepository textTranslationRepository, SingleShotTranslator singleShotTranslator, OfflineTranslationResponseUseCase offlineTranslationResponseUseCase, GoogleOfflineTranslator googleOfflineTranslator, Router router, EncrDataImpl encrDataImpl2, RemoteConfig remoteConfig, ChatGptTextTranslator chatGptTextTranslator, ClaudeTextTranslator claudeTextTranslator, DeeplTextTranslator deeplTextTranslator, OpenRouterTextTranslator openRouterTextTranslator) {
        return new TranslationManager(coroutineScope, offlineTranslationRepository, server, networkManager, recommendationsRepository, translateInspector, preferences, encrDataImpl, colors, stringResource, googleWordTranslator, aiWordTranslatorFactory, aiTextTranslatorFactory, yandexWordTranslator, oxfordTranslator, reversoTranslator, updatesManager, translatorImageDirtyHack, purchasesChecker, textTranslationRepository, singleShotTranslator, offlineTranslationResponseUseCase, googleOfflineTranslator, router, encrDataImpl2, remoteConfig, chatGptTextTranslator, claudeTextTranslator, deeplTextTranslator, openRouterTextTranslator);
    }

    @Override // javax.inject.Provider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public TranslationManager get() {
        return m110169b((CoroutineScope) this.f120064a.get(), (OfflineTranslationRepository) this.f120065b.get(), (Server) this.f120066c.get(), (NetworkManager) this.f120067d.get(), (RecommendationsRepository) this.f120068e.get(), (TranslateInspector) this.f120069f.get(), (Preferences) this.f120070g.get(), (EncrDataImpl) this.f120071h.get(), (Colors) this.f120072i.get(), (StringResource) this.f120073j.get(), (GoogleWordTranslator) this.f120074k.get(), (AiWordTranslatorFactory) this.f120075l.get(), (AiTextTranslatorFactory) this.f120076m.get(), (YandexWordTranslator) this.f120077n.get(), (OxfordTranslator) this.f120078o.get(), (ReversoTranslator) this.f120079p.get(), (UpdatesManager) this.f120080q.get(), (TranslatorImageDirtyHack) this.f120081r.get(), (PurchasesChecker) this.f120082s.get(), (TextTranslationRepository) this.f120083t.get(), (SingleShotTranslator) this.f120084u.get(), (OfflineTranslationResponseUseCase) this.f120085v.get(), (GoogleOfflineTranslator) this.f120086w.get(), (Router) this.f120087x.get(), (EncrDataImpl) this.f120088y.get(), (RemoteConfig) this.f120089z.get(), (ChatGptTextTranslator) this.f120060A.get(), (ClaudeTextTranslator) this.f120061B.get(), (DeeplTextTranslator) this.f120062C.get(), (OpenRouterTextTranslator) this.f120063D.get());
    }
}
