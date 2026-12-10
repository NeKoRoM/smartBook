package com.kursx.smartbook.reader.controllers;

import androidx.appcompat.app.AppCompatActivity;
import com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.SameLanguagesDialog;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.TranslationManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

/* JADX INFO: renamed from: com.kursx.smartbook.reader.controllers.ReaderViewController_Factory, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@ScopeMetadata
@DaggerGenerated
@QualifierMetadata
public final class C28445ReaderViewController_Factory {

    /* JADX INFO: renamed from: a */
    private final Provider f113144a;

    /* JADX INFO: renamed from: b */
    private final Provider f113145b;

    /* JADX INFO: renamed from: c */
    private final Provider f113146c;

    /* JADX INFO: renamed from: d */
    private final Provider f113147d;

    /* JADX INFO: renamed from: e */
    private final Provider f113148e;

    /* JADX INFO: renamed from: f */
    private final Provider f113149f;

    /* JADX INFO: renamed from: g */
    private final Provider f113150g;

    /* JADX INFO: renamed from: h */
    private final Provider f113151h;

    /* JADX INFO: renamed from: i */
    private final Provider f113152i;

    /* JADX INFO: renamed from: j */
    private final Provider f113153j;

    /* JADX INFO: renamed from: k */
    private final Provider f113154k;

    /* JADX INFO: renamed from: l */
    private final Provider f113155l;

    /* JADX INFO: renamed from: m */
    private final Provider f113156m;

    /* JADX INFO: renamed from: n */
    private final Provider f113157n;

    /* JADX INFO: renamed from: o */
    private final Provider f113158o;

    /* JADX INFO: renamed from: p */
    private final Provider f113159p;

    /* JADX INFO: renamed from: q */
    private final Provider f113160q;

    /* JADX INFO: renamed from: r */
    private final Provider f113161r;

    /* JADX INFO: renamed from: s */
    private final Provider f113162s;

    /* JADX INFO: renamed from: t */
    private final Provider f113163t;

    /* JADX INFO: renamed from: u */
    private final Provider f113164u;

    /* JADX INFO: renamed from: v */
    private final Provider f113165v;

    /* JADX INFO: renamed from: w */
    private final Provider f113166w;

    /* JADX INFO: renamed from: b */
    public static ReaderViewController m105349b(AppCompatActivity appCompatActivity, ReaderViewModel readerViewModel, ChapterModel chapterModel, Profile profile, ParagraphConfigurator paragraphConfigurator, Preferences preferences, EncrDataImpl encrDataImpl, PurchasesChecker purchasesChecker, TTS tts, TranslateInspector translateInspector, FilesManager filesManager, Server server, NetworkManager networkManager, FirebaseRemoteConfig firebaseRemoteConfig, Colors colors, RecommendationsRepository recommendationsRepository, TranslationManager translationManager, StringResource stringResource, ABTesting aBTesting, Router router, IFonts iFonts, BookmarksDao bookmarksDao, LanguageStorage languageStorage, WordsDao wordsDao, SameLanguagesDialog sameLanguagesDialog, WordCardManagerButtonControllerImpl wordCardManagerButtonControllerImpl) {
        return new ReaderViewController(appCompatActivity, readerViewModel, chapterModel, profile, paragraphConfigurator, preferences, encrDataImpl, purchasesChecker, tts, translateInspector, filesManager, server, networkManager, firebaseRemoteConfig, colors, recommendationsRepository, translationManager, stringResource, aBTesting, router, iFonts, bookmarksDao, languageStorage, wordsDao, sameLanguagesDialog, wordCardManagerButtonControllerImpl);
    }

    /* JADX INFO: renamed from: a */
    public ReaderViewController m105350a(AppCompatActivity appCompatActivity, ReaderViewModel readerViewModel, ChapterModel chapterModel) {
        return m105349b(appCompatActivity, readerViewModel, chapterModel, (Profile) this.f113144a.get(), (ParagraphConfigurator) this.f113145b.get(), (Preferences) this.f113146c.get(), (EncrDataImpl) this.f113147d.get(), (PurchasesChecker) this.f113148e.get(), (TTS) this.f113149f.get(), (TranslateInspector) this.f113150g.get(), (FilesManager) this.f113151h.get(), (Server) this.f113152i.get(), (NetworkManager) this.f113153j.get(), (FirebaseRemoteConfig) this.f113154k.get(), (Colors) this.f113155l.get(), (RecommendationsRepository) this.f113156m.get(), (TranslationManager) this.f113157n.get(), (StringResource) this.f113158o.get(), (ABTesting) this.f113159p.get(), (Router) this.f113160q.get(), (IFonts) this.f113161r.get(), (BookmarksDao) this.f113162s.get(), (LanguageStorage) this.f113163t.get(), (WordsDao) this.f113164u.get(), (SameLanguagesDialog) this.f113165v.get(), (WordCardManagerButtonControllerImpl) this.f113166w.get());
    }
}
