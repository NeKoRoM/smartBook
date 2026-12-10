package com.kursx.smartbook.translation.fragment;

import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.holder.AiContextTranslationHolderFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;

/* JADX INFO: loaded from: classes3.dex */
@DaggerGenerated
@QualifierMetadata
public final class AiTranslatorFragment_MembersInjector implements MembersInjector<AiTranslatorFragment> {
    /* JADX INFO: renamed from: a */
    public static void m110296a(AiTranslatorFragment aiTranslatorFragment, ABTesting aBTesting) {
        aiTranslatorFragment.abTesting = aBTesting;
    }

    /* JADX INFO: renamed from: b */
    public static void m110297b(AiTranslatorFragment aiTranslatorFragment, AiContextTranslationHolderFactory aiContextTranslationHolderFactory) {
        aiTranslatorFragment.aiContextTranslationHolderFactory = aiContextTranslationHolderFactory;
    }

    /* JADX INFO: renamed from: c */
    public static void m110298c(AiTranslatorFragment aiTranslatorFragment, Colors colors) {
        aiTranslatorFragment.colors = colors;
    }

    /* JADX INFO: renamed from: d */
    public static void m110299d(AiTranslatorFragment aiTranslatorFragment, EncrDataImpl encrDataImpl) {
        aiTranslatorFragment.encrData = encrDataImpl;
    }

    /* JADX INFO: renamed from: e */
    public static void m110300e(AiTranslatorFragment aiTranslatorFragment, IFonts iFonts) {
        aiTranslatorFragment.fonts = iFonts;
    }

    /* JADX INFO: renamed from: f */
    public static void m110301f(AiTranslatorFragment aiTranslatorFragment, KnownWordsRepository knownWordsRepository) {
        aiTranslatorFragment.knownWordsRepository = knownWordsRepository;
    }

    /* JADX INFO: renamed from: g */
    public static void m110302g(AiTranslatorFragment aiTranslatorFragment, NetworkManager networkManager) {
        aiTranslatorFragment.networkManager = networkManager;
    }

    /* JADX INFO: renamed from: h */
    public static void m110303h(AiTranslatorFragment aiTranslatorFragment, Preferences preferences) {
        aiTranslatorFragment.prefs = preferences;
    }

    /* JADX INFO: renamed from: i */
    public static void m110304i(AiTranslatorFragment aiTranslatorFragment, RemoteConfig remoteConfig) {
        aiTranslatorFragment.remoteConfig = remoteConfig;
    }

    /* JADX INFO: renamed from: j */
    public static void m110305j(AiTranslatorFragment aiTranslatorFragment, Router router) {
        aiTranslatorFragment.router = router;
    }

    /* JADX INFO: renamed from: k */
    public static void m110306k(AiTranslatorFragment aiTranslatorFragment, StringResource stringResource) {
        aiTranslatorFragment.stringResource = stringResource;
    }

    /* JADX INFO: renamed from: l */
    public static void m110307l(AiTranslatorFragment aiTranslatorFragment, UpdatesManager updatesManager) {
        aiTranslatorFragment.updatesManager = updatesManager;
    }
}
