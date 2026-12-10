package com.kursx.smartbook;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.hilt.work.WorkerFactoryModule_ProvideFactoryFactory;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.work.WorkManager;
import androidx.work.WorkerParameters;
import com.google.api.Service;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.protobuf.DescriptorProtos;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.kursx.chapters.ChaptersMvpPresenter;
import com.kursx.smartbook.ads.Ads;
import com.kursx.smartbook.ads.IronSourceAds;
import com.kursx.smartbook.ads.banner.BannerAds;
import com.kursx.smartbook.ads.banner.IronSourceBannerAds;
import com.kursx.smartbook.ads.banner.YandexBannerAds;
import com.kursx.smartbook.ads.interstitial.IronSourceInterstitialAds;
import com.kursx.smartbook.ads.video.IronSourceVideoAds;
import com.kursx.smartbook.ads.video.VideoAdsManager;
import com.kursx.smartbook.auth.EmailClientLauncher;
import com.kursx.smartbook.auth.LoginViewModel;
import com.kursx.smartbook.auth.RegistrationViewModel;
import com.kursx.smartbook.auth.UserDialog;
import com.kursx.smartbook.auth.UserEmailProvider;
import com.kursx.smartbook.auth.server.AuthApi;
import com.kursx.smartbook.auth.usecase.ActivateTrialUseCaseImpl;
import com.kursx.smartbook.auth.usecase.ConfirmEmailUseCaseImpl;
import com.kursx.smartbook.auth.usecase.GoogleAuthUseCaseImpl;
import com.kursx.smartbook.auth.usecase.LoginUseCaseImpl;
import com.kursx.smartbook.auth.usecase.RefreshUserUseCaseImpl;
import com.kursx.smartbook.auth.usecase.RegistrationUseCaseImpl;
import com.kursx.smartbook.auth.usecase.ResetPasswordUseCaseImpl;
import com.kursx.smartbook.auth.usecase.SendEmailConfirmationUseCaseImpl;
import com.kursx.smartbook.auth.view.ConfirmationFragment;
import com.kursx.smartbook.auth.view.ConfirmationFragment_MembersInjector;
import com.kursx.smartbook.auth.view.LoginFragment;
import com.kursx.smartbook.auth.view.LoginFragment_MembersInjector;
import com.kursx.smartbook.auth.view.RegistrationFragment;
import com.kursx.smartbook.auth.view.RegistrationFragment_MembersInjector;
import com.kursx.smartbook.books.BookSitesInitializerImpl;
import com.kursx.smartbook.books.BookmarksActivity;
import com.kursx.smartbook.books.BookmarksActivity_MembersInjector;
import com.kursx.smartbook.books.BookmarksAdapter;
import com.kursx.smartbook.books.BooksActivity;
import com.kursx.smartbook.books.BooksActivity_MembersInjector;
import com.kursx.smartbook.books.BooksAdapter;
import com.kursx.smartbook.books.BooksMvpPresenter;
import com.kursx.smartbook.books.BooksPresenter;
import com.kursx.smartbook.books.ThumbnailDrawerImpl;
import com.kursx.smartbook.cards.WordCardManagerButtonControllerImpl;
import com.kursx.smartbook.cards.WordCreatingActivity;
import com.kursx.smartbook.cards.WordCreatingActivity_MembersInjector;
import com.kursx.smartbook.cards.WordCreatingPresenter;
import com.kursx.smartbook.chapters.ChaptersActivity;
import com.kursx.smartbook.chapters.ChaptersActivity_MembersInjector;
import com.kursx.smartbook.chapters.ChaptersAdapter;
import com.kursx.smartbook.chapters.ChaptersPresenter;
import com.kursx.smartbook.chapters.ChaptersViewModel;
import com.kursx.smartbook.chapters.Sb2BookDownloaderImpl;
import com.kursx.smartbook.chapters.TxtBookUploaderImpl;
import com.kursx.smartbook.chapters.statistics.BookStatisticsDialog;
import com.kursx.smartbook.chapters.statistics.BookStatisticsDialog_MembersInjector;
import com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog;
import com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog_MembersInjector;
import com.kursx.smartbook.colors.ColorPreferences;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.RegionManager;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.database.dao.BookStatisticsDao;
import com.kursx.smartbook.database.dao.DividingDao;
import com.kursx.smartbook.database.dao.EmphasisDao;
import com.kursx.smartbook.database.dao.KnownWordsDao;
import com.kursx.smartbook.database.dao.NotificationDao;
import com.kursx.smartbook.database.dao.OfflineTranslationDao;
import com.kursx.smartbook.database.dao.ReadingTimeDao;
import com.kursx.smartbook.database.dao.RecommendationsDao;
import com.kursx.smartbook.database.repository.KnownWordsRepository;
import com.kursx.smartbook.database.repository.NotTranslatableRepository;
import com.kursx.smartbook.database.repository.OfflineTranslationRepository;
import com.kursx.smartbook.database.repository.TextTranslationRepository;
import com.kursx.smartbook.dictionary.DictionaryActivity;
import com.kursx.smartbook.dictionary.DictionaryFragment;
import com.kursx.smartbook.dictionary.DictionaryFragment_MembersInjector;
import com.kursx.smartbook.dictionary.DictionaryModule_ProvideDictionaryAdapterFactory;
import com.kursx.smartbook.dictionary.DictionaryModule_ProvideSynchronizationPossibilitiesFactory;
import com.kursx.smartbook.dictionary.DictionaryMvpPresenter;
import com.kursx.smartbook.dictionary.DictionaryPresenter;
import com.kursx.smartbook.dictionary.ExportDialog;
import com.kursx.smartbook.dictionary.ExportDialog_MembersInjector;
import com.kursx.smartbook.dictionary.SDSynchronization;
import com.kursx.smartbook.dictionary.adapters.RecommendationsAdapter;
import com.kursx.smartbook.dictionary.adapters.WordCardsAdapter;
import com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog;
import com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog_MembersInjector;
import com.kursx.smartbook.dictionary.exportchoice.ExportChoiceViewModel;
import com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment;
import com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment_MembersInjector;
import com.kursx.smartbook.dictionary.settings.DictionarySettingsManager;
import com.kursx.smartbook.export.anki.AnkiApi;
import com.kursx.smartbook.export.anki.AnkiCardsDao;
import com.kursx.smartbook.export.anki.AnkiExport;
import com.kursx.smartbook.export.reword.ReWordApi;
import com.kursx.smartbook.export.reword.ReWordDao;
import com.kursx.smartbook.export.reword.RewordBannerFragment;
import com.kursx.smartbook.export.reword.RewordBannerFragment_MembersInjector;
import com.kursx.smartbook.export.reword.RewordPromoDialogFragment;
import com.kursx.smartbook.export.reword.RewordPromoDialogFragment_MembersInjector;
import com.kursx.smartbook.files.FilesActivity;
import com.kursx.smartbook.files.FilesActivity_MembersInjector;
import com.kursx.smartbook.files.FilesAdapter;
import com.kursx.smartbook.files.FilesMvpPresenter;
import com.kursx.smartbook.files.FilesPresenter;
import com.kursx.smartbook.home.DeviceIdsImpl;
import com.kursx.smartbook.home.HomeFragment;
import com.kursx.smartbook.home.HomeFragment_MembersInjector;
import com.kursx.smartbook.home.RatingManager;
import com.kursx.smartbook.home.Referrer;
import com.kursx.smartbook.home.ShortcutManagerController;
import com.kursx.smartbook.home.adapter.HomeAdapter;
import com.kursx.smartbook.home.onboarding.OldOnboardingFragment;
import com.kursx.smartbook.home.onboarding.OldOnboardingFragment_MembersInjector;
import com.kursx.smartbook.home.onboarding.OnboardingViewModel;
import com.kursx.smartbook.home.p216vm.HomeViewModel;
import com.kursx.smartbook.home.p216vm.mapper.BookmarkItemMapper;
import com.kursx.smartbook.home.p216vm.mapper.InnovationItemMapper;
import com.kursx.smartbook.home.p216vm.processor.RafflesProcessor;
import com.kursx.smartbook.home.raffle.DeepLinkViewModel;
import com.kursx.smartbook.home.raffle.DeepLinkViewModel_HiltModules;
import com.kursx.smartbook.home.raffle.ParticipateRaffle;
import com.kursx.smartbook.home.raffle.RafflesRepository;
import com.kursx.smartbook.home.raffle.ReceiveRaffles;
import com.kursx.smartbook.home.raffle.RemoveRaffle;
import com.kursx.smartbook.home.raffle.SavedRaffles;
import com.kursx.smartbook.imports.BookImportsDialog;
import com.kursx.smartbook.imports.BookImportsDialog_MembersInjector;
import com.kursx.smartbook.load.BookLoadedInformerUseCase;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.load.LoadActivity;
import com.kursx.smartbook.load.LoadActivity_MembersInjector;
import com.kursx.smartbook.load.epub.EpubLoader;
import com.kursx.smartbook.load.fb2.FB2Loader;
import com.kursx.smartbook.load.p217sb.SBLoader;
import com.kursx.smartbook.load.p217sb.SBZipLoader;
import com.kursx.smartbook.navigation.AppRouter;
import com.kursx.smartbook.news.UpdatesFragment;
import com.kursx.smartbook.news.UpdatesFragment_MembersInjector;
import com.kursx.smartbook.news.UpdatesPagerAdapter;
import com.kursx.smartbook.news.UpdatesPrefs;
import com.kursx.smartbook.offline.EmphasisManager;
import com.kursx.smartbook.offline.OfflineLoaderDialog;
import com.kursx.smartbook.offline.OfflineLoaderDialog_MembersInjector;
import com.kursx.smartbook.offline.TextTranslationWorker;
import com.kursx.smartbook.offline.TextTranslationWorker_AssistedFactory;
import com.kursx.smartbook.offline.WordTranslationWorker;
import com.kursx.smartbook.offline.WordTranslationWorker_AssistedFactory;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.p211db.DBHelper;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.Hacker;
import com.kursx.smartbook.p211db.PreferredLanguageUseCase;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.BookmarksDao;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.dao.WordSelector;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.dao.p212sb.SBWordsDao;
import com.kursx.smartbook.p211db.dao.p213sd.SDWordsDao;
import com.kursx.smartbook.p211db.migration.Migration99;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.p211db.repository.DividingRepository;
import com.kursx.smartbook.p211db.repository.EmphasisRepository;
import com.kursx.smartbook.p211db.repository.NotificationsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.repository.RecommendationsRepositoryImpl;
import com.kursx.smartbook.p211db.repository.WordsRepository;
import com.kursx.smartbook.p211db.repository.WordsRepositoryImpl;
import com.kursx.smartbook.p214di.KoinInitializer;
import com.kursx.smartbook.p214di.module.ActivityModule_ProvideActivityFactory;
import com.kursx.smartbook.p214di.module.ActivityModule_ProvideAdsFactory;
import com.kursx.smartbook.p214di.module.AndroidModule_ProvideContentResolverFactory;
import com.kursx.smartbook.p214di.module.ApplicationModule;
import com.kursx.smartbook.p214di.module.ApplicationModule_ProvideColorPreferencesFactory;
import com.kursx.smartbook.p214di.module.ApplicationModule_ProvideCommonRouterFactory;
import com.kursx.smartbook.p214di.module.ApplicationModule_ProvideDirectoriesManagerFactory;
import com.kursx.smartbook.p214di.module.ApplicationModule_ProvideInstalledFromFactory;
import com.kursx.smartbook.p214di.module.ApplicationModule_ProvidePreferencesFactory;
import com.kursx.smartbook.p214di.module.ApplicationModule_ProvideRemoteConfigFactory;
import com.kursx.smartbook.p214di.module.ApplicationModule_TranslatorImageDirtyHackFactory;
import com.kursx.smartbook.p214di.module.CoroutinesDispatchersModule_ProvidesCoroutineScopeFactory;
import com.kursx.smartbook.p214di.module.CoroutinesDispatchersModule_ProvidesDefaultDispatcherFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideBookStatisticsDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideBookmarksDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideBooksDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideDividingDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideEmphasisDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideEmphasisFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideEnDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideHelperFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideKnownWordDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideKnownWordsRepositoryFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideNotTranslatableRepositoryFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideNotificationDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideOfflineTranslationDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideOfflineTranslationRepositoryFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideReadingTimeDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideReadingTimeRepositoryFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideRecommendationsDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideSBEnDaoFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideSQLiteDatabaseFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideSqlDriverFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideTextTranslationRepositoryFactory;
import com.kursx.smartbook.p214di.module.DBModule_ProvideWordSelectorFactory;
import com.kursx.smartbook.p214di.module.OnyxModule_BindEInkApiFactory;
import com.kursx.smartbook.p214di.module.OnyxModule_BindOnyxApiFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideApiFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideAuthApiFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideChatGptApiFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideClaudeApiFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideDeeplApiFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideDeeplApiFreeFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideGoogleBrowserApiFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideJsonFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideOkHttpClientBuilderFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideOpenRouterApiFactory;
import com.kursx.smartbook.p214di.module.ServerModule_ProvideServerFactory;
import com.kursx.smartbook.p214di.module.WorkManagerModule_CreateFactory;
import com.kursx.smartbook.parallator.BookCreatingViewModel;
import com.kursx.smartbook.parallator.BookUpdatingViewModel;
import com.kursx.smartbook.parallator.ParallatorActivity;
import com.kursx.smartbook.parallator.ParallatorActivity_MembersInjector;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.reader.AdsOfferDialog;
import com.kursx.smartbook.reader.AdsOfferDialog_MembersInjector;
import com.kursx.smartbook.reader.ReaderActivity;
import com.kursx.smartbook.reader.ReaderActivity_MembersInjector;
import com.kursx.smartbook.reader.ReaderBackClickFragment;
import com.kursx.smartbook.reader.ReaderBackClickFragment_MembersInjector;
import com.kursx.smartbook.reader.SameLanguagesDialog;
import com.kursx.smartbook.reader.StaticWordSelector;
import com.kursx.smartbook.reader.controllers.ReaderViewController;
import com.kursx.smartbook.reader.holder.ParagraphConfigurator;
import com.kursx.smartbook.reader.provider.reader_model.EpubReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Fb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.OldFb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.Sb2ReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.SbReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.TxtReaderUIState;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModel;
import com.kursx.smartbook.reader.provider.reader_model.p218vm.ReaderViewModelFactory;
import com.kursx.smartbook.reader.provider.translation.OnlineTranslationProvider;
import com.kursx.smartbook.reader.tutors.TutorsFragment;
import com.kursx.smartbook.reader.tutors.TutorsFragment_MembersInjector;
import com.kursx.smartbook.search.SearchFragment;
import com.kursx.smartbook.search.SearchFragment_MembersInjector;
import com.kursx.smartbook.search.p219vm.SearchViewModel;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.server.FirebaseToken;
import com.kursx.smartbook.server.Interceptors;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerImpl;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.SingleShotTranslator;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.server.api.Api;
import com.kursx.smartbook.server.api.TranslatorApiProvider;
import com.kursx.smartbook.server.google.GoogleJsonTranslationReceiverImpl;
import com.kursx.smartbook.server.google.GoogleTextTranslator;
import com.kursx.smartbook.server.google.GoogleWordTranslator;
import com.kursx.smartbook.server.oxford.OxfordTranslator;
import com.kursx.smartbook.server.p220ai.AiTextTranslatorFactory;
import com.kursx.smartbook.server.p220ai.AiWordTranslatorFactory;
import com.kursx.smartbook.server.p220ai.claude.ClaudeTextTranslator;
import com.kursx.smartbook.server.p220ai.gpt.ChatGptTextTranslator;
import com.kursx.smartbook.server.p220ai.open.router.OpenRouterTextTranslator;
import com.kursx.smartbook.server.reverso.ReversoTranslator;
import com.kursx.smartbook.server.text.deepl.DeeplTextTranslator;
import com.kursx.smartbook.server.usecase.AiDefinitionsUseCase;
import com.kursx.smartbook.server.usecase.AiEtymologyUseCase;
import com.kursx.smartbook.server.usecase.AiExamplesUseCase;
import com.kursx.smartbook.server.usecase.AiExplanationUseCase;
import com.kursx.smartbook.server.usecase.AiGrammarUseCase;
import com.kursx.smartbook.server.usecase.AiInitialFormUseCase;
import com.kursx.smartbook.server.usecase.AiSynonymsUseCase;
import com.kursx.smartbook.server.usecase.AiTranscriptionUseCase;
import com.kursx.smartbook.server.usecase.BookLevelUseCase;
import com.kursx.smartbook.server.usecase.GetTranslationsUseCase;
import com.kursx.smartbook.server.yandex.YandexWordTranslator;
import com.kursx.smartbook.settings.BookSettingsActivity;
import com.kursx.smartbook.settings.BookSettingsActivity_MembersInjector;
import com.kursx.smartbook.settings.PageModeFragment;
import com.kursx.smartbook.settings.PageModeFragment_MembersInjector;
import com.kursx.smartbook.settings.QuickSettingsFragment;
import com.kursx.smartbook.settings.QuickSettingsFragment_MembersInjector;
import com.kursx.smartbook.settings.ReportFragment;
import com.kursx.smartbook.settings.ReportFragment_MembersInjector;
import com.kursx.smartbook.settings.SendFeedbackUseCase;
import com.kursx.smartbook.settings.SettingsFragment;
import com.kursx.smartbook.settings.SettingsFragment_MembersInjector;
import com.kursx.smartbook.settings.ShitStub;
import com.kursx.smartbook.settings.UnnecessaryFilesMigration;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment;
import com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment_MembersInjector;
import com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel;
import com.kursx.smartbook.settings.advanced.ExportBackupInteractor;
import com.kursx.smartbook.settings.advanced.ImportBackupInteractor;
import com.kursx.smartbook.settings.booksettings.BookSettingsFragment;
import com.kursx.smartbook.settings.booksettings.BookSettingsFragment_MembersInjector;
import com.kursx.smartbook.settings.booksettings.BookSettingsViewModel;
import com.kursx.smartbook.settings.fonts.Fonts;
import com.kursx.smartbook.settings.language.LanguagePickerFragment;
import com.kursx.smartbook.settings.language.LanguagePickerFragment_MembersInjector;
import com.kursx.smartbook.settings.language.LanguagePickerViewModel;
import com.kursx.smartbook.settings.language.OldLanguagePickerFragment;
import com.kursx.smartbook.settings.language.OldLanguagePickerFragment_MembersInjector;
import com.kursx.smartbook.settings.pronunciation.PronunciationFragment;
import com.kursx.smartbook.settings.pronunciation.PronunciationFragment_MembersInjector;
import com.kursx.smartbook.settings.pronunciation.PronunciationInnerFragment;
import com.kursx.smartbook.settings.pronunciation.PronunciationOuterFragment;
import com.kursx.smartbook.settings.pronunciation.PronunciationSettingsViewModel;
import com.kursx.smartbook.settings.pronunciation.VoicesActivity;
import com.kursx.smartbook.settings.pronunciation.VoicesActivity_MembersInjector;
import com.kursx.smartbook.settings.reader.BrightnessFragment;
import com.kursx.smartbook.settings.reader.BrightnessFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.InterfaceSettingsActivity;
import com.kursx.smartbook.settings.reader.InterfaceSettingsActivity_MembersInjector;
import com.kursx.smartbook.settings.reader.InterfaceSettingsFragment;
import com.kursx.smartbook.settings.reader.InterfaceSettingsFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.SizesFragment;
import com.kursx.smartbook.settings.reader.SizesFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.ThemeFragment;
import com.kursx.smartbook.settings.reader.ThemeFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.WallpapersFragment;
import com.kursx.smartbook.settings.reader.WallpapersFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.colors.ColorIdFragment;
import com.kursx.smartbook.settings.reader.colors.ColorIdFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.colors.ColorPicker;
import com.kursx.smartbook.settings.reader.colors.ColorWheelFragment;
import com.kursx.smartbook.settings.reader.colors.ColorWheelFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.colors.ColorsFragment;
import com.kursx.smartbook.settings.reader.colors.ColorsFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.colors.ColorsPagerFragment;
import com.kursx.smartbook.settings.reader.colors.ColorsPagerFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.fonts.FontPickerFragment;
import com.kursx.smartbook.settings.reader.fonts.FontPickerFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.fonts.FontsFragment;
import com.kursx.smartbook.settings.reader.fonts.FontsFragment_MembersInjector;
import com.kursx.smartbook.settings.reader.fonts.FontsReceiverImpl;
import com.kursx.smartbook.settings.translators.TranslatorsActivity;
import com.kursx.smartbook.settings.translators.TranslatorsAdapter;
import com.kursx.smartbook.settings.translators.TranslatorsFragment;
import com.kursx.smartbook.settings.translators.TranslatorsFragment_MembersInjector;
import com.kursx.smartbook.settings.translators.comparing.ComparingFragment;
import com.kursx.smartbook.settings.translators.comparing.ComparingFragment_MembersInjector;
import com.kursx.smartbook.settings.translators.comparing.ComparingViewModel;
import com.kursx.smartbook.settings.translators.p221vm.TranslatorsViewModel;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory;
import com.kursx.smartbook.shared.DeepLinkFlow;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FileSystemStateManager;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PdfDialog;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.QuestionLinksImpl;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.SharedViewModel;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.StringResourceImpl;
import com.kursx.smartbook.shared.SynchronizationPossibilities;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.ViewModelFactory;
import com.kursx.smartbook.shared.dto.DictionaryOrderAndFiltersDto;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import com.kursx.smartbook.shared.interfaces.RefreshUserUseCase;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.sharing.SharingFragment;
import com.kursx.smartbook.sharing.SharingFragment_MembersInjector;
import com.kursx.smartbook.statistics.StatisticsActivity;
import com.kursx.smartbook.statistics.StatisticsActivity_MembersInjector;
import com.kursx.smartbook.statistics.StatisticsMvpPresenter;
import com.kursx.smartbook.statistics.StatisticsPresenter;
import com.kursx.smartbook.statistics.StatisticsViewModel;
import com.kursx.smartbook.statistics.usecase.ReceiveTopDataUseCase;
import com.kursx.smartbook.statistics.usecase.SendTimeStatisticsToGooglePlayUseCase;
import com.kursx.smartbook.statistics.usecase.SynchronizeReadingTimeUseCaseImpl;
import com.kursx.smartbook.store.BillingManager;
import com.kursx.smartbook.store.DownloadVideosImpl;
import com.kursx.smartbook.store.PurchasesCheckerImpl;
import com.kursx.smartbook.store.RefreshPaymentTokens;
import com.kursx.smartbook.store.RefreshPaymentTokensUseCas;
import com.kursx.smartbook.store.RegisterDonate;
import com.kursx.smartbook.store.SendPaymentTokenUseCase;
import com.kursx.smartbook.store.SendPaymentsUseCase;
import com.kursx.smartbook.store.StoreActivity;
import com.kursx.smartbook.store.StoreActivity_MembersInjector;
import com.kursx.smartbook.store.StoreFragment;
import com.kursx.smartbook.store.StoreFragment_MembersInjector;
import com.kursx.smartbook.store.StoreListItems;
import com.kursx.smartbook.store.StoreVideoFragment;
import com.kursx.smartbook.store.StoreVideoFragment_MembersInjector;
import com.kursx.smartbook.store.p223vm.StoreViewModel;
import com.kursx.smartbook.translation.SharedTranslationTextReceiver;
import com.kursx.smartbook.translation.TranslationLimitFragment;
import com.kursx.smartbook.translation.TranslationLimitFragment_MembersInjector;
import com.kursx.smartbook.translation.TranslationManager;
import com.kursx.smartbook.translation.fragment.AiTranslatorFragment;
import com.kursx.smartbook.translation.fragment.AiTranslatorFragment_MembersInjector;
import com.kursx.smartbook.translation.fragment.GoogleWordTranslationFragment;
import com.kursx.smartbook.translation.fragment.GoogleWordTranslationFragment_MembersInjector;
import com.kursx.smartbook.translation.fragment.OxfordTranslatorFragment;
import com.kursx.smartbook.translation.fragment.OxfordTranslatorFragment_MembersInjector;
import com.kursx.smartbook.translation.fragment.ReversoTranslationFragment;
import com.kursx.smartbook.translation.fragment.ReversoTranslationFragment_MembersInjector;
import com.kursx.smartbook.translation.fragment.TextTranslatorFragment;
import com.kursx.smartbook.translation.fragment.TextTranslatorFragment_MembersInjector;
import com.kursx.smartbook.translation.fragment.YandexTranslationFragment;
import com.kursx.smartbook.translation.fragment.YandexTranslationFragment_MembersInjector;
import com.kursx.smartbook.translation.holder.AiContextTranslationHolderFactory;
import com.kursx.smartbook.translation.holder.AiTextTranslationHolderFactory;
import com.kursx.smartbook.translation.p224vm.TranslatorViewModel;
import com.kursx.smartbook.translation.picker.TranslationPresenter;
import com.kursx.smartbook.translation.provider.GoogleWordAdaptersProvider;
import com.kursx.smartbook.translation.provider.OxfordAdaptersProvider;
import com.kursx.smartbook.translation.provider.ReversoAdaptersProvider;
import com.kursx.smartbook.translation.provider.YandexAdaptersProvider;
import com.kursx.smartbook.translation.translator.ExternalTranslatorActivity;
import com.kursx.smartbook.translation.translator.ExternalTranslatorActivity_MembersInjector;
import com.kursx.smartbook.translation.translator.TranslatorFragment;
import com.kursx.smartbook.translation.translator.TranslatorFragment_MembersInjector;
import com.kursx.smartbook.translation.usecase.GoogleOfflineTranslator;
import com.kursx.smartbook.translation.usecase.OfflineTranslationResponseUseCaseImpl;
import com.kursx.smartbook.words.count.WordsCountViewModel;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.C23014xa054dd2f;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import dagger.internal.SingleCheck;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.Map;
import java.util.Set;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import okhttp3.OkHttpClient;

/* JADX INFO: loaded from: classes9.dex */
@DaggerGenerated
public final class DaggerSmartBook_HiltComponents_SingletonC {

    /* JADX INFO: loaded from: classes14.dex */
    private static final class ActivityCBuilder implements SmartBook_HiltComponents.ActivityC.Builder {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105163a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105164b;

        /* JADX INFO: renamed from: c */
        private Activity f105165c;

        private ActivityCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.f105163a = singletonCImpl;
            this.f105164b = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public ActivityCBuilder mo99400a(Activity activity) {
            this.f105165c = (Activity) Preconditions.m143817b(activity);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityComponentBuilder
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SmartBook_HiltComponents.ActivityC build() {
            Preconditions.m143816a(this.f105165c, Activity.class);
            return new ActivityCImpl(this.f105163a, this.f105164b, this.f105165c);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static final class ActivityCImpl extends SmartBook_HiltComponents.ActivityC {

        /* JADX INFO: renamed from: A */
        private Provider f105166A;

        /* JADX INFO: renamed from: B */
        private Provider f105167B;

        /* JADX INFO: renamed from: C */
        private Provider f105168C;

        /* JADX INFO: renamed from: D */
        private Provider f105169D;

        /* JADX INFO: renamed from: E */
        private Provider f105170E;

        /* JADX INFO: renamed from: F */
        private Provider f105171F;

        /* JADX INFO: renamed from: G */
        private Provider f105172G;

        /* JADX INFO: renamed from: H */
        private Provider f105173H;

        /* JADX INFO: renamed from: I */
        private Provider f105174I;

        /* JADX INFO: renamed from: J */
        private Provider f105175J;

        /* JADX INFO: renamed from: K */
        private Provider f105176K;

        /* JADX INFO: renamed from: L */
        private Provider f105177L;

        /* JADX INFO: renamed from: M */
        private Provider f105178M;

        /* JADX INFO: renamed from: N */
        private Provider f105179N;

        /* JADX INFO: renamed from: O */
        private Provider f105180O;

        /* JADX INFO: renamed from: P */
        private Provider f105181P;

        /* JADX INFO: renamed from: Q */
        private Provider f105182Q;

        /* JADX INFO: renamed from: R */
        private Provider f105183R;

        /* JADX INFO: renamed from: S */
        private Provider f105184S;

        /* JADX INFO: renamed from: T */
        private Provider f105185T;

        /* JADX INFO: renamed from: U */
        private Provider f105186U;

        /* JADX INFO: renamed from: a */
        private final Activity f105187a;

        /* JADX INFO: renamed from: b */
        private final SingletonCImpl f105188b;

        /* JADX INFO: renamed from: c */
        private final ActivityRetainedCImpl f105189c;

        /* JADX INFO: renamed from: d */
        private final ActivityCImpl f105190d;

        /* JADX INFO: renamed from: e */
        private Provider f105191e;

        /* JADX INFO: renamed from: f */
        private Provider f105192f;

        /* JADX INFO: renamed from: g */
        private Provider f105193g;

        /* JADX INFO: renamed from: h */
        private Provider f105194h;

        /* JADX INFO: renamed from: i */
        private Provider f105195i;

        /* JADX INFO: renamed from: j */
        private Provider f105196j;

        /* JADX INFO: renamed from: k */
        private Provider f105197k;

        /* JADX INFO: renamed from: l */
        private Provider f105198l;

        /* JADX INFO: renamed from: m */
        private Provider f105199m;

        /* JADX INFO: renamed from: n */
        private Provider f105200n;

        /* JADX INFO: renamed from: o */
        private Provider f105201o;

        /* JADX INFO: renamed from: p */
        private Provider f105202p;

        /* JADX INFO: renamed from: q */
        private Provider f105203q;

        /* JADX INFO: renamed from: r */
        private Provider f105204r;

        /* JADX INFO: renamed from: s */
        private Provider f105205s;

        /* JADX INFO: renamed from: t */
        private Provider f105206t;

        /* JADX INFO: renamed from: u */
        private Provider f105207u;

        /* JADX INFO: renamed from: v */
        private Provider f105208v;

        /* JADX INFO: renamed from: w */
        private Provider f105209w;

        /* JADX INFO: renamed from: x */
        private Provider f105210x;

        /* JADX INFO: renamed from: y */
        private Provider f105211y;

        /* JADX INFO: renamed from: z */
        private Provider f105212z;

        /* JADX INFO: loaded from: classes7.dex */
        @IdentifierNameString
        private static final class LazyClassKeyProvider {

            /* JADX INFO: renamed from: a */
            static String f105213a = "com.kursx.smartbook.home.raffle.DeepLinkViewModel";
        }

        /* JADX INFO: loaded from: classes13.dex */
        private static final class SwitchingProvider<T> implements Provider<T> {

            /* JADX INFO: renamed from: a */
            private final SingletonCImpl f105214a;

            /* JADX INFO: renamed from: b */
            private final ActivityRetainedCImpl f105215b;

            /* JADX INFO: renamed from: c */
            private final ActivityCImpl f105216c;

            /* JADX INFO: renamed from: d */
            private final int f105217d;

            SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, int i3) {
                this.f105214a = singletonCImpl;
                this.f105215b = activityRetainedCImpl;
                this.f105216c = activityCImpl;
                this.f105217d = i3;
            }

            @Override // javax.inject.Provider
            public Object get() {
                switch (this.f105217d) {
                    case 0:
                        return new InjectingSavedStateViewModelFactory(this.f105216c.m99493q1(), this.f105216c.m99495r1());
                    case 1:
                        return new ReaderViewModelFactory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.1
                            @Override // com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public ReaderViewModel mo99540a(SavedStateHandle savedStateHandle) {
                                return new ReaderViewModel(savedStateHandle, (SbReaderUIState.Factory) SwitchingProvider.this.f105216c.f105195i.get(), (Sb2ReaderUIState.Factory) SwitchingProvider.this.f105216c.f105196j.get(), (TxtReaderUIState.Factory) SwitchingProvider.this.f105216c.f105197k.get(), (OldFb2ReaderUIState.Factory) SwitchingProvider.this.f105216c.f105198l.get(), (Fb2ReaderUIState.Factory) SwitchingProvider.this.f105216c.f105199m.get(), (EpubReaderUIState.Factory) SwitchingProvider.this.f105216c.f105200n.get(), SwitchingProvider.this.f105214a.mo99380c(), SwitchingProvider.this.f105214a.mo99384h(), (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), (RecommendationsRepository) SwitchingProvider.this.f105214a.f105310Q.get(), (KnownWordsRepository) SwitchingProvider.this.f105214a.f105308O.get(), (WordsRepository) SwitchingProvider.this.f105214a.f105311R.get(), SwitchingProvider.this.f105216c.m99455X0(), (ColorPreferences) SwitchingProvider.this.f105214a.f105314U.get(), (ReadingTimeRepository) SwitchingProvider.this.f105214a.f105304K.get());
                            }
                        };
                    case 2:
                        return new SbReaderUIState.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.2
                            @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public SbReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
                                return new SbReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), (TranslateInspector) SwitchingProvider.this.f105216c.f105192f.get(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.mo99380c(), SwitchingProvider.this.f105214a.mo99384h(), (TTS) SwitchingProvider.this.f105214a.f105307N.get(), SwitchingProvider.this.f105214a.m99812b2(), (NetworkManager) SwitchingProvider.this.f105214a.f105339l.get(), SwitchingProvider.this.f105214a.m99841k2(), SwitchingProvider.this.f105214a.m99872u1(), (RecommendationsRepository) SwitchingProvider.this.f105214a.f105310Q.get(), SwitchingProvider.this.f105214a.m99840k1(), (FirebaseRemoteConfig) SwitchingProvider.this.f105214a.f105344q.get(), (ReWordApi) SwitchingProvider.this.f105214a.f105353z.get(), SwitchingProvider.this.f105216c.m99499t1(), SwitchingProvider.this.f105216c.m99515z0(), (TranslationManager) SwitchingProvider.this.f105216c.f105194h.get(), (Router) SwitchingProvider.this.f105216c.f105191e.get(), (ReadingTimeRepository) SwitchingProvider.this.f105214a.f105304K.get(), SwitchingProvider.this.f105214a.m99824f2(), (KnownWordsRepository) SwitchingProvider.this.f105214a.f105308O.get(), (WordsRepository) SwitchingProvider.this.f105214a.f105311R.get());
                            }
                        };
                    case 3:
                        return new TranslateInspector((Preferences) this.f105214a.f105326d.get(), (PurchasesChecker) this.f105214a.f105345r.get(), (FirebaseRemoteConfig) this.f105214a.f105344q.get(), (AnalyticsImpl) this.f105214a.f105294A.get(), (Router) this.f105216c.f105191e.get());
                    case 4:
                        return new AppRouter(this.f105216c.m99404A0(), (CoroutineScope) this.f105214a.f105324c.get(), (FirebaseRemoteConfig) this.f105214a.f105344q.get(), (DBHelper) this.f105214a.f105338k.get(), (FilesManager) this.f105214a.f105330f.get(), (PurchasesChecker) this.f105214a.f105345r.get(), (Preferences) this.f105214a.f105326d.get(), this.f105216c.m99442Q0(), this.f105216c.m99444R0());
                    case 5:
                        return new TranslationManager((CoroutineScope) this.f105214a.f105324c.get(), this.f105214a.m99758J1(), this.f105214a.m99812b2(), (NetworkManager) this.f105214a.f105339l.get(), (RecommendationsRepository) this.f105214a.f105310Q.get(), (TranslateInspector) this.f105216c.f105192f.get(), (Preferences) this.f105214a.f105326d.get(), (EncrDataImpl) this.f105214a.f105340m.get(), this.f105214a.m99840k1(), this.f105214a.m99824f2(), (GoogleWordTranslator) this.f105214a.f105297D.get(), this.f105216c.m99430K0(), this.f105216c.m99426I0(), this.f105216c.m99420F1(), this.f105216c.m99501u1(), this.f105214a.m99785S1(), (UpdatesManager) this.f105216c.f105193g.get(), ApplicationModule_TranslatorImageDirtyHackFactory.m101895b(), (PurchasesChecker) this.f105214a.f105345r.get(), (TextTranslationRepository) this.f105214a.f105346s.get(), this.f105214a.m99821e2(), this.f105214a.m99761K1(), this.f105216c.m99455X0(), (Router) this.f105216c.f105191e.get(), (EncrDataImpl) this.f105214a.f105340m.get(), (RemoteConfig) this.f105214a.f105299F.get(), this.f105214a.m99832i1(), this.f105214a.m99836j1(), this.f105214a.m99857p1(), this.f105214a.m99764L1());
                    case 6:
                        return new UpdatesManager(this.f105216c.m99404A0(), (AnalyticsImpl) this.f105214a.f105294A.get(), (FirebaseRemoteConfig) this.f105214a.f105344q.get(), (InstalledFrom) this.f105214a.f105342o.get(), (Preferences) this.f105214a.f105326d.get());
                    case 7:
                        return new Sb2ReaderUIState.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.3
                            @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public Sb2ReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
                                return new Sb2ReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), (TranslateInspector) SwitchingProvider.this.f105216c.f105192f.get(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.mo99380c(), SwitchingProvider.this.f105214a.mo99384h(), (TTS) SwitchingProvider.this.f105214a.f105307N.get(), SwitchingProvider.this.f105214a.m99812b2(), (NetworkManager) SwitchingProvider.this.f105214a.f105339l.get(), SwitchingProvider.this.f105214a.m99841k2(), SwitchingProvider.this.f105214a.m99872u1(), (RecommendationsRepository) SwitchingProvider.this.f105214a.f105310Q.get(), SwitchingProvider.this.f105214a.m99840k1(), (FirebaseRemoteConfig) SwitchingProvider.this.f105214a.f105344q.get(), (ReWordApi) SwitchingProvider.this.f105214a.f105353z.get(), SwitchingProvider.this.f105216c.m99499t1(), SwitchingProvider.this.f105216c.m99515z0(), (TranslationManager) SwitchingProvider.this.f105216c.f105194h.get(), (Router) SwitchingProvider.this.f105216c.f105191e.get(), (ReadingTimeRepository) SwitchingProvider.this.f105214a.f105304K.get(), SwitchingProvider.this.f105214a.m99824f2(), (KnownWordsRepository) SwitchingProvider.this.f105214a.f105308O.get(), (WordsRepository) SwitchingProvider.this.f105214a.f105311R.get());
                            }
                        };
                    case 8:
                        return new TxtReaderUIState.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.4
                            @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public TxtReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
                                return new TxtReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), (TranslateInspector) SwitchingProvider.this.f105216c.f105192f.get(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.mo99380c(), SwitchingProvider.this.f105214a.mo99384h(), (TTS) SwitchingProvider.this.f105214a.f105307N.get(), SwitchingProvider.this.f105214a.m99812b2(), (NetworkManager) SwitchingProvider.this.f105214a.f105339l.get(), SwitchingProvider.this.f105214a.m99841k2(), SwitchingProvider.this.f105214a.m99872u1(), (RecommendationsRepository) SwitchingProvider.this.f105214a.f105310Q.get(), SwitchingProvider.this.f105214a.m99840k1(), (FirebaseRemoteConfig) SwitchingProvider.this.f105214a.f105344q.get(), (ReWordApi) SwitchingProvider.this.f105214a.f105353z.get(), SwitchingProvider.this.f105216c.m99499t1(), SwitchingProvider.this.f105216c.m99515z0(), (TranslationManager) SwitchingProvider.this.f105216c.f105194h.get(), (Router) SwitchingProvider.this.f105216c.f105191e.get(), (ReadingTimeRepository) SwitchingProvider.this.f105214a.f105304K.get(), SwitchingProvider.this.f105214a.m99824f2(), (KnownWordsRepository) SwitchingProvider.this.f105214a.f105308O.get(), (WordsRepository) SwitchingProvider.this.f105214a.f105311R.get());
                            }
                        };
                    case 9:
                        return new OldFb2ReaderUIState.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.5
                            @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public OldFb2ReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
                                return new OldFb2ReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, ApplicationContextModule_ProvideContextFactory.m143782b(SwitchingProvider.this.f105214a.f105320a), (CoroutineScope) SwitchingProvider.this.f105214a.f105324c.get(), (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), (TranslateInspector) SwitchingProvider.this.f105216c.f105192f.get(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.mo99380c(), SwitchingProvider.this.f105214a.mo99384h(), (TTS) SwitchingProvider.this.f105214a.f105307N.get(), SwitchingProvider.this.f105214a.m99812b2(), (NetworkManager) SwitchingProvider.this.f105214a.f105339l.get(), SwitchingProvider.this.f105214a.m99841k2(), SwitchingProvider.this.f105214a.m99872u1(), (RecommendationsRepository) SwitchingProvider.this.f105214a.f105310Q.get(), SwitchingProvider.this.f105214a.m99840k1(), (FirebaseRemoteConfig) SwitchingProvider.this.f105214a.f105344q.get(), (ReWordApi) SwitchingProvider.this.f105214a.f105353z.get(), SwitchingProvider.this.f105216c.m99499t1(), SwitchingProvider.this.f105216c.m99515z0(), (TranslationManager) SwitchingProvider.this.f105216c.f105194h.get(), (Router) SwitchingProvider.this.f105216c.f105191e.get(), (ReadingTimeRepository) SwitchingProvider.this.f105214a.f105304K.get(), SwitchingProvider.this.f105214a.m99824f2(), (KnownWordsRepository) SwitchingProvider.this.f105214a.f105308O.get(), (WordsRepository) SwitchingProvider.this.f105214a.f105311R.get(), SwitchingProvider.this.f105216c.m99444R0());
                            }
                        };
                    case 10:
                        return new Fb2ReaderUIState.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.6
                            @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public Fb2ReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
                                return new Fb2ReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, ApplicationContextModule_ProvideContextFactory.m143782b(SwitchingProvider.this.f105214a.f105320a), (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), (TranslateInspector) SwitchingProvider.this.f105216c.f105192f.get(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.mo99380c(), SwitchingProvider.this.f105214a.mo99384h(), (TTS) SwitchingProvider.this.f105214a.f105307N.get(), SwitchingProvider.this.f105214a.m99812b2(), (NetworkManager) SwitchingProvider.this.f105214a.f105339l.get(), SwitchingProvider.this.f105214a.m99841k2(), SwitchingProvider.this.f105214a.m99872u1(), (RecommendationsRepository) SwitchingProvider.this.f105214a.f105310Q.get(), SwitchingProvider.this.f105214a.m99840k1(), (FirebaseRemoteConfig) SwitchingProvider.this.f105214a.f105344q.get(), (ReWordApi) SwitchingProvider.this.f105214a.f105353z.get(), SwitchingProvider.this.f105216c.m99499t1(), SwitchingProvider.this.f105216c.m99515z0(), (TranslationManager) SwitchingProvider.this.f105216c.f105194h.get(), (Router) SwitchingProvider.this.f105216c.f105191e.get(), (ReadingTimeRepository) SwitchingProvider.this.f105214a.f105304K.get(), SwitchingProvider.this.f105214a.m99824f2(), (KnownWordsRepository) SwitchingProvider.this.f105214a.f105308O.get(), (WordsRepository) SwitchingProvider.this.f105214a.f105311R.get());
                            }
                        };
                    case 11:
                        return new EpubReaderUIState.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.7
                            @Override // com.kursx.smartbook.reader.provider.reader_model.BaseFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public EpubReaderUIState mo99549a(ChapterModel chapterModel, MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
                                return new EpubReaderUIState(chapterModel, mutableSharedFlow, coroutineScope, ApplicationContextModule_ProvideContextFactory.m143782b(SwitchingProvider.this.f105214a.f105320a), (CoroutineScope) SwitchingProvider.this.f105214a.f105324c.get(), (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), (TranslateInspector) SwitchingProvider.this.f105216c.f105192f.get(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.mo99380c(), SwitchingProvider.this.f105214a.mo99384h(), (TTS) SwitchingProvider.this.f105214a.f105307N.get(), SwitchingProvider.this.f105214a.m99812b2(), (NetworkManager) SwitchingProvider.this.f105214a.f105339l.get(), SwitchingProvider.this.f105214a.m99841k2(), SwitchingProvider.this.f105214a.m99872u1(), (RecommendationsRepository) SwitchingProvider.this.f105214a.f105310Q.get(), SwitchingProvider.this.f105214a.m99840k1(), (FirebaseRemoteConfig) SwitchingProvider.this.f105214a.f105344q.get(), (ReWordApi) SwitchingProvider.this.f105214a.f105353z.get(), SwitchingProvider.this.f105216c.m99499t1(), SwitchingProvider.this.f105216c.m99515z0(), (TranslationManager) SwitchingProvider.this.f105216c.f105194h.get(), (Router) SwitchingProvider.this.f105216c.f105191e.get(), (ReadingTimeRepository) SwitchingProvider.this.f105214a.f105304K.get(), SwitchingProvider.this.f105214a.m99824f2(), (KnownWordsRepository) SwitchingProvider.this.f105214a.f105308O.get(), (WordsRepository) SwitchingProvider.this.f105214a.f105311R.get(), SwitchingProvider.this.f105216c.m99444R0());
                            }
                        };
                    case 12:
                        return new StoreViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.8
                            @Override // com.kursx.smartbook.shared.ViewModelFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public StoreViewModel mo99542a() {
                                return new StoreViewModel((RefreshPaymentTokens) SwitchingProvider.this.f105214a.f105303J.get(), SwitchingProvider.this.f105214a.m99806Z1(), (RefreshUserUseCase) SwitchingProvider.this.f105214a.f105301H.get(), (RegionManagerImpl) SwitchingProvider.this.f105214a.f105343p.get(), (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), (AnalyticsImpl) SwitchingProvider.this.f105214a.f105294A.get(), (PurchasesChecker) SwitchingProvider.this.f105214a.f105345r.get(), (FirebaseRemoteConfig) SwitchingProvider.this.f105214a.f105344q.get(), SwitchingProvider.this.f105214a.m99824f2(), (BillingManager) SwitchingProvider.this.f105216c.f105202p.get(), (InstalledFrom) SwitchingProvider.this.f105214a.f105342o.get(), (Router) SwitchingProvider.this.f105216c.f105191e.get(), (EncrDataImpl) SwitchingProvider.this.f105214a.f105340m.get(), (Profile) SwitchingProvider.this.f105214a.f105341n.get(), (TranslateInspector) SwitchingProvider.this.f105216c.f105192f.get(), ApplicationContextModule_ProvideContextFactory.m143782b(SwitchingProvider.this.f105214a.f105320a));
                            }
                        };
                    case 13:
                        return new BillingManager(this.f105216c.m99404A0(), (CoroutineScope) this.f105214a.f105324c.get(), (EncrDataImpl) this.f105214a.f105340m.get(), (AnalyticsImpl) this.f105214a.f105294A.get(), this.f105214a.m99824f2(), (InstalledFrom) this.f105214a.f105342o.get(), (FirebaseRemoteConfig) this.f105214a.f105344q.get(), (SendPaymentsUseCase) this.f105214a.f105312S.get(), (RegionManagerImpl) this.f105214a.f105343p.get(), (Profile) this.f105214a.f105341n.get(), (NetworkManager) this.f105214a.f105339l.get(), (Router) this.f105216c.f105191e.get(), (PurchasesChecker) this.f105214a.f105345r.get());
                    case 14:
                        return new SharedViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.9
                            @Override // com.kursx.smartbook.shared.ViewModelFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public SharedViewModel mo99542a() {
                                return new SharedViewModel();
                            }
                        };
                    case 15:
                        return new LanguagePickerViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.10
                            @Override // com.kursx.smartbook.shared.ViewModelFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public LanguagePickerViewModel mo99542a() {
                                return new LanguagePickerViewModel();
                            }
                        };
                    case 16:
                        return new WordsCountViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.11
                            @Override // com.kursx.smartbook.shared.ViewModelFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public WordsCountViewModel mo99542a() {
                                return new WordsCountViewModel((FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.m99854o1(), ServerModule_ProvideJsonFactory.m102020b());
                            }
                        };
                    case 17:
                        return new TranslatorViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.12
                            @Override // com.kursx.smartbook.shared.ViewModelFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public TranslatorViewModel mo99542a() {
                                return new TranslatorViewModel(SwitchingProvider.this.f105216c.m99407B0(), SwitchingProvider.this.f105216c.m99413D0(), SwitchingProvider.this.f105216c.m99424H0(), SwitchingProvider.this.f105216c.m99428J0(), SwitchingProvider.this.f105216c.m99416E0(), SwitchingProvider.this.f105216c.m99422G0(), SwitchingProvider.this.f105216c.m99419F0(), SwitchingProvider.this.f105216c.m99410C0(), SwitchingProvider.this.f105214a.m99824f2());
                            }
                        };
                    case 18:
                        return ActivityModule_ProvideAdsFactory.m101864b((FirebaseRemoteConfig) this.f105214a.f105344q.get(), (IronSourceBannerAds) this.f105216c.f105211y.get(), (YandexBannerAds) this.f105216c.f105210x.get());
                    case 19:
                        return new IronSourceBannerAds(this.f105216c.m99404A0(), (Ads) this.f105214a.f105331f0.get(), (NetworkManager) this.f105214a.f105339l.get(), (Preferences) this.f105214a.f105326d.get(), (PurchasesChecker) this.f105214a.f105345r.get(), (FirebaseRemoteConfig) this.f105214a.f105344q.get(), (IronSourceAds) this.f105216c.f105209w.get(), (YandexBannerAds) this.f105216c.f105210x.get());
                    case 20:
                        return new IronSourceAds(this.f105216c.m99404A0(), (Ads) this.f105214a.f105331f0.get());
                    case 21:
                        return new YandexBannerAds(this.f105216c.m99404A0(), (Ads) this.f105214a.f105331f0.get(), (NetworkManager) this.f105214a.f105339l.get(), (Preferences) this.f105214a.f105326d.get(), (PurchasesChecker) this.f105214a.f105345r.get(), (FirebaseRemoteConfig) this.f105214a.f105344q.get(), (AnalyticsImpl) this.f105214a.f105294A.get());
                    case 22:
                        return new BooksAdapter((Preferences) this.f105214a.f105326d.get(), this.f105214a.m99827g2(), (BooksMvpPresenter) this.f105216c.f105166A.get(), this.f105216c.m99432L0(), this.f105214a.mo99384h(), (CoroutineScope) this.f105214a.f105324c.get());
                    case 23:
                        return new BooksPresenter((Preferences) this.f105214a.f105326d.get(), this.f105214a.mo99380c(), (BookStatisticsRepository) this.f105214a.f105334h.get(), this.f105214a.mo99384h(), (FilesManager) this.f105214a.f105330f.get(), (DirectoriesManager) this.f105214a.f105328e.get(), this.f105214a.m99854o1(), (Router) this.f105216c.f105191e.get(), this.f105214a.m99812b2(), (AnalyticsImpl) this.f105214a.f105294A.get(), (ReadingTimeRepository) this.f105214a.f105304K.get());
                    case 24:
                        return new WordCreatingPresenter(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105214a.f105320a), (CoroutineScope) this.f105214a.f105324c.get(), this.f105214a.m99845l2(), (TTS) this.f105214a.f105307N.get(), this.f105214a.m99841k2(), this.f105214a.m99824f2(), (WordsRepository) this.f105214a.f105311R.get());
                    case 25:
                        return new IronSourceInterstitialAds(this.f105216c.m99404A0(), (Ads) this.f105214a.f105331f0.get(), (IronSourceAds) this.f105216c.f105209w.get());
                    case 26:
                        return new ChaptersPresenter();
                    case 27:
                        return new ChaptersAdapter((ChaptersMvpPresenter) this.f105216c.f105170E.get());
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        return new ChaptersViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.13
                            @Override // com.kursx.smartbook.chapters.ChaptersViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public ChaptersViewModel mo99546a() {
                                return new ChaptersViewModel(SwitchingProvider.this.f105214a.m99830h2(), SwitchingProvider.this.f105214a.m99800X1(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), (FirebaseRemoteConfig) SwitchingProvider.this.f105214a.f105344q.get());
                            }
                        };
                    case 29:
                        return new FilesPresenter((Preferences) this.f105214a.f105326d.get(), this.f105214a.m99824f2());
                    case 30:
                        return new BookCreatingViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.14
                            @Override // com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory
                            /* JADX INFO: renamed from: a */
                            public BookCreatingViewModel mo99540a(SavedStateHandle savedStateHandle) {
                                return new BookCreatingViewModel(savedStateHandle, SwitchingProvider.this.f105214a.m99824f2(), (LanguageStorage) SwitchingProvider.this.f105214a.f105295B.get(), (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), SwitchingProvider.this.f105214a.m99854o1(), SwitchingProvider.this.f105216c.m99438O0(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.m99767M1(), SwitchingProvider.this.f105214a.mo99380c());
                            }
                        };
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        return new BookUpdatingViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.15
                            @Override // com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory
                            /* JADX INFO: renamed from: a */
                            public BookUpdatingViewModel mo99540a(SavedStateHandle savedStateHandle) {
                                return new BookUpdatingViewModel(savedStateHandle, SwitchingProvider.this.f105214a.m99824f2(), (LanguageStorage) SwitchingProvider.this.f105214a.f105295B.get(), (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), SwitchingProvider.this.f105214a.m99854o1(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.m99767M1(), SwitchingProvider.this.f105214a.mo99380c());
                            }
                        };
                    case 32:
                        return new VideoAdsManager((IronSourceVideoAds) this.f105216c.f105176K.get());
                    case 33:
                        return new IronSourceVideoAds(this.f105216c.m99404A0(), (Ads) this.f105214a.f105331f0.get(), (IronSourceAds) this.f105216c.f105209w.get());
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        return new ReaderViewController.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.16
                            @Override // com.kursx.smartbook.reader.controllers.ReaderViewController.Factory
                            /* JADX INFO: renamed from: a */
                            public ReaderViewController mo99547a(AppCompatActivity appCompatActivity, ReaderViewModel readerViewModel, ChapterModel chapterModel) {
                                return new ReaderViewController(appCompatActivity, readerViewModel, chapterModel, (Profile) SwitchingProvider.this.f105214a.f105341n.get(), (ParagraphConfigurator) SwitchingProvider.this.f105216c.f105178M.get(), (Preferences) SwitchingProvider.this.f105214a.f105326d.get(), (EncrDataImpl) SwitchingProvider.this.f105214a.f105340m.get(), (PurchasesChecker) SwitchingProvider.this.f105214a.f105345r.get(), (TTS) SwitchingProvider.this.f105214a.f105307N.get(), (TranslateInspector) SwitchingProvider.this.f105216c.f105192f.get(), (FilesManager) SwitchingProvider.this.f105214a.f105330f.get(), SwitchingProvider.this.f105214a.m99812b2(), (NetworkManager) SwitchingProvider.this.f105214a.f105339l.get(), (FirebaseRemoteConfig) SwitchingProvider.this.f105214a.f105344q.get(), SwitchingProvider.this.f105214a.m99840k1(), (RecommendationsRepository) SwitchingProvider.this.f105214a.f105310Q.get(), (TranslationManager) SwitchingProvider.this.f105216c.f105194h.get(), SwitchingProvider.this.f105214a.m99824f2(), SwitchingProvider.this.f105216c.m99515z0(), (Router) SwitchingProvider.this.f105216c.f105191e.get(), SwitchingProvider.this.f105216c.m99452V0(), SwitchingProvider.this.f105214a.mo99380c(), (LanguageStorage) SwitchingProvider.this.f105214a.f105295B.get(), SwitchingProvider.this.f105214a.m99845l2(), (SameLanguagesDialog) SwitchingProvider.this.f105216c.f105179N.get(), (WordCardManagerButtonControllerImpl) SwitchingProvider.this.f105216c.f105180O.get());
                            }
                        };
                    case C24020c9.f164483J /* 35 */:
                        return new ParagraphConfigurator(this.f105216c.f105187a, (Preferences) this.f105214a.f105326d.get(), this.f105214a.m99840k1(), this.f105216c.m99515z0(), this.f105216c.m99452V0(), (ColorPreferences) this.f105214a.f105314U.get());
                    case 36:
                        return new SameLanguagesDialog(this.f105216c.m99404A0(), (Router) this.f105216c.f105191e.get(), (LanguageStorage) this.f105214a.f105295B.get(), this.f105214a.mo99384h(), (Preferences) this.f105214a.f105326d.get());
                    case 37:
                        return new WordCardManagerButtonControllerImpl(this.f105216c.m99404A0(), ApplicationContextModule_ProvideContextFactory.m143782b(this.f105214a.f105320a), (CoroutineScope) this.f105214a.f105324c.get(), this.f105214a.m99845l2(), (WordsRepository) this.f105214a.f105311R.get(), this.f105214a.m99840k1(), this.f105214a.m99824f2(), (FilesManager) this.f105214a.f105330f.get(), (Preferences) this.f105214a.f105326d.get(), this.f105214a.m99841k2(), (Router) this.f105216c.f105191e.get(), (TranslationManager) this.f105216c.f105194h.get());
                    case C24020c9.f164484K /* 38 */:
                        return new StatisticsPresenter(this.f105216c.f105187a, (ReadingTimeRepository) this.f105214a.f105304K.get(), this.f105214a.mo99384h(), (BookStatisticsRepository) this.f105214a.f105334h.get());
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        return new StatisticsViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.ActivityCImpl.SwitchingProvider.17
                            @Override // com.kursx.smartbook.statistics.StatisticsViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public StatisticsViewModel mo99548a() {
                                return new StatisticsViewModel(SwitchingProvider.this.f105214a.m99776P1());
                            }
                        };
                    case 40:
                        return new DictionaryPresenter(this.f105214a.m99845l2(), (TTS) this.f105214a.f105307N.get(), this.f105214a.m99854o1(), (RecommendationsRepository) this.f105214a.f105310Q.get(), (DictionarySettingsManager) this.f105216c.f105184S.get());
                    case 41:
                        return new DictionarySettingsManager((Preferences) this.f105214a.f105326d.get());
                    case 42:
                        return new ColorPicker(this.f105216c.f105187a, (Preferences) this.f105214a.f105326d.get(), this.f105214a.m99840k1(), (ColorPreferences) this.f105214a.f105314U.get());
                    default:
                        throw new AssertionError(this.f105217d);
                }
            }
        }

        private ActivityCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, Activity activity) {
            this.f105190d = this;
            this.f105188b = singletonCImpl;
            this.f105189c = activityRetainedCImpl;
            this.f105187a = activity;
            m99459Z0(activity);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A0 */
        public FragmentActivity m99404A0() {
            return ActivityModule_ProvideActivityFactory.m101862b(this.f105187a);
        }

        /* JADX INFO: renamed from: A1 */
        private SBLoader m99405A1() {
            return new SBLoader((Router) this.f105191e.get(), (NetworkManager) this.f105188b.f105339l.get(), (FilesManager) this.f105188b.f105330f.get(), (FirebaseRemoteConfig) this.f105188b.f105344q.get(), this.f105188b.m99812b2(), this.f105188b.m99824f2(), (BookStatisticsRepository) this.f105188b.f105334h.get(), (Backends) this.f105188b.f105348u.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: B0 */
        public AiDefinitionsUseCase m99407B0() {
            return new AiDefinitionsUseCase((TranslatorApiProvider) this.f105188b.f105352y.get(), (Preferences) this.f105188b.f105326d.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: renamed from: B1 */
        private SBZipLoader m99408B1() {
            return new SBZipLoader((Router) this.f105191e.get(), (NetworkManager) this.f105188b.f105339l.get(), (FilesManager) this.f105188b.f105330f.get(), (FirebaseRemoteConfig) this.f105188b.f105344q.get(), this.f105188b.m99812b2(), this.f105188b.m99824f2(), (BookStatisticsRepository) this.f105188b.f105334h.get(), (Backends) this.f105188b.f105348u.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C0 */
        public AiEtymologyUseCase m99410C0() {
            return new AiEtymologyUseCase((TranslatorApiProvider) this.f105188b.f105352y.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C1 */
        public SynchronizationPossibilities m99411C1() {
            return DictionaryModule_ProvideSynchronizationPossibilitiesFactory.m102148b((Preferences) this.f105188b.f105326d.get(), this.f105188b.m99791U1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D0 */
        public AiExamplesUseCase m99413D0() {
            return new AiExamplesUseCase((TranslatorApiProvider) this.f105188b.f105352y.get(), (Preferences) this.f105188b.f105326d.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D1 */
        public UserDialog m99414D1() {
            return new UserDialog((Router) this.f105191e.get(), (Profile) this.f105188b.f105341n.get(), (RefreshUserUseCase) this.f105188b.f105301H.get(), (PurchasesChecker) this.f105188b.f105345r.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E0 */
        public AiExplanationUseCase m99416E0() {
            return new AiExplanationUseCase((TranslatorApiProvider) this.f105188b.f105352y.get(), (Preferences) this.f105188b.f105326d.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E1 */
        public WordCardsAdapter m99417E1() {
            return DictionaryModule_ProvideDictionaryAdapterFactory.m102146b((Preferences) this.f105188b.f105326d.get(), (DictionaryMvpPresenter) this.f105185T.get(), this.f105188b.m99854o1(), this.f105188b.m99826g1(), this.f105188b.m99770N1(), this.f105188b.m99845l2(), this.f105188b.m99791U1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: F0 */
        public AiGrammarUseCase m99419F0() {
            return new AiGrammarUseCase((TranslatorApiProvider) this.f105188b.f105352y.get(), (Preferences) this.f105188b.f105326d.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: F1 */
        public YandexWordTranslator m99420F1() {
            return new YandexWordTranslator((CoroutineScope) this.f105188b.f105324c.get(), this.f105188b.m99758J1(), this.f105188b.m99812b2(), (NetworkManager) this.f105188b.f105339l.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: G0 */
        public AiInitialFormUseCase m99422G0() {
            return new AiInitialFormUseCase((TranslatorApiProvider) this.f105188b.f105352y.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: H0 */
        public AiSynonymsUseCase m99424H0() {
            return new AiSynonymsUseCase((TranslatorApiProvider) this.f105188b.f105352y.get(), (Preferences) this.f105188b.f105326d.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: I0 */
        public AiTextTranslatorFactory m99426I0() {
            return new AiTextTranslatorFactory(this.f105188b.m99812b2(), (NetworkManager) this.f105188b.f105339l.get(), (PurchasesChecker) this.f105188b.f105345r.get(), (EncrDataImpl) this.f105188b.f105340m.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: J0 */
        public AiTranscriptionUseCase m99428J0() {
            return new AiTranscriptionUseCase((TranslatorApiProvider) this.f105188b.f105352y.get(), (Preferences) this.f105188b.f105326d.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: K0 */
        public AiWordTranslatorFactory m99430K0() {
            return new AiWordTranslatorFactory(this.f105188b.m99812b2(), (NetworkManager) this.f105188b.f105339l.get(), (Preferences) this.f105188b.f105326d.get(), (PurchasesChecker) this.f105188b.f105345r.get(), (EncrDataImpl) this.f105188b.f105340m.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: L0 */
        public BookLevelUseCase m99432L0() {
            return new BookLevelUseCase((Api) this.f105188b.f105302I.get(), (AnalyticsImpl) this.f105188b.f105294A.get(), (EncrDataImpl) this.f105188b.f105340m.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: M0 */
        public BookSitesInitializerImpl m99434M0() {
            return new BookSitesInitializerImpl((RegionManagerImpl) this.f105188b.f105343p.get(), (FileSystemStateManager) this.f105188b.f105333g0.get(), (Preferences) this.f105188b.f105326d.get(), (FirebaseRemoteConfig) this.f105188b.f105344q.get(), (Backends) this.f105188b.f105348u.get(), (AnalyticsImpl) this.f105188b.f105294A.get(), (PurchasesChecker) this.f105188b.f105345r.get(), (Router) this.f105191e.get());
        }

        /* JADX INFO: renamed from: N0 */
        private BookmarksAdapter m99436N0() {
            return new BookmarksAdapter(this.f105188b.mo99384h(), this.f105188b.mo99380c(), (Router) this.f105191e.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: O0 */
        public BooksRepository m99438O0() {
            return new BooksRepository(this.f105188b.m99854o1());
        }

        /* JADX INFO: renamed from: P0 */
        private DeepLinkHandler m99440P0() {
            return new DeepLinkHandler((DeepLinkFlow) this.f105188b.f105329e0.get(), this.f105188b.mo99380c(), (Router) this.f105191e.get(), (RegionManagerImpl) this.f105188b.f105343p.get(), m99510x1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Q0 */
        public DefaultBooks m99442Q0() {
            return new DefaultBooks((FirebaseRemoteConfig) this.f105188b.f105344q.get(), (Preferences) this.f105188b.f105326d.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: R0 */
        public DividingRepository m99444R0() {
            return new DividingRepository((CoroutineScope) this.f105188b.f105324c.get(), this.f105188b.m99860q1());
        }

        /* JADX INFO: renamed from: S0 */
        private EpubLoader m99446S0() {
            return new EpubLoader((Router) this.f105191e.get(), (FilesManager) this.f105188b.f105330f.get(), m99438O0(), this.f105188b.m99829h1(), (LanguageStorage) this.f105188b.f105295B.get(), m99442Q0(), m99444R0());
        }

        /* JADX INFO: renamed from: T0 */
        private FB2Loader m99448T0() {
            return new FB2Loader((Router) this.f105191e.get(), (FilesManager) this.f105188b.f105330f.get(), m99438O0(), this.f105188b.m99829h1(), (LanguageStorage) this.f105188b.f105295B.get(), m99442Q0(), m99444R0());
        }

        /* JADX INFO: renamed from: U0 */
        private FilesAdapter m99450U0() {
            return new FilesAdapter((FilesPresenter) this.f105173H.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: V0 */
        public Fonts m99452V0() {
            return new Fonts((DirectoriesManager) this.f105188b.f105328e.get(), (Preferences) this.f105188b.f105326d.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: X0 */
        public GoogleOfflineTranslator m99455X0() {
            return new GoogleOfflineTranslator((PurchasesChecker) this.f105188b.f105345r.get(), (EncrDataImpl) this.f105188b.f105340m.get());
        }

        /* JADX INFO: renamed from: Y0 */
        private Hacker m99457Y0() {
            return new Hacker((CoroutineScope) this.f105188b.f105324c.get(), this.f105188b.f105349v, this.f105188b.m99854o1(), (AnalyticsImpl) this.f105188b.f105294A.get(), (BookStatisticsRepository) this.f105188b.f105334h.get());
        }

        /* JADX INFO: renamed from: Z0 */
        private void m99459Z0(Activity activity) {
            this.f105191e = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 4));
            this.f105192f = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 3));
            this.f105193g = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 6));
            this.f105194h = new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 5);
            this.f105195i = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 2));
            this.f105196j = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 7));
            this.f105197k = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 8));
            this.f105198l = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 9));
            this.f105199m = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 10));
            this.f105200n = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 11));
            this.f105201o = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 1));
            this.f105202p = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 13));
            this.f105203q = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 12));
            this.f105204r = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 14));
            this.f105205s = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 15));
            this.f105206t = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 16));
            this.f105207u = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 17));
            this.f105208v = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 0));
            this.f105209w = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 20));
            this.f105210x = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 21));
            this.f105211y = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 19));
            this.f105212z = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 18));
            this.f105166A = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 23));
            this.f105167B = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 22));
            this.f105168C = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 24));
            this.f105169D = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 25));
            this.f105170E = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 26));
            this.f105171F = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 27));
            this.f105172G = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 28));
            this.f105173H = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 29));
            this.f105174I = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 30));
            this.f105175J = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 31));
            this.f105176K = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 33));
            this.f105177L = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 32));
            this.f105178M = new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 35);
            this.f105179N = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 36));
            this.f105180O = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 37));
            this.f105181P = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 34));
            this.f105182Q = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 38));
            this.f105183R = SingleCheck.m143824a(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 39));
            this.f105184S = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 41));
            this.f105185T = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 40));
            this.f105186U = DoubleCheck.m143797c(new SwitchingProvider(this.f105188b, this.f105189c, this.f105190d, 42));
        }

        /* JADX INFO: renamed from: a1 */
        private BookSettingsActivity m99461a1(BookSettingsActivity bookSettingsActivity) {
            BookSettingsActivity_MembersInjector.m106612c(bookSettingsActivity, (Router) this.f105191e.get());
            BookSettingsActivity_MembersInjector.m106610a(bookSettingsActivity, this.f105188b.m99848m1());
            BookSettingsActivity_MembersInjector.m106611b(bookSettingsActivity, DoubleCheck.m143795a(this.f105208v));
            return bookSettingsActivity;
        }

        /* JADX INFO: renamed from: b1 */
        private BookmarksActivity m99463b1(BookmarksActivity bookmarksActivity) {
            BookmarksActivity_MembersInjector.m100403b(bookmarksActivity, (BannerAds) this.f105212z.get());
            BookmarksActivity_MembersInjector.m100404c(bookmarksActivity, (FilesManager) this.f105188b.f105330f.get());
            BookmarksActivity_MembersInjector.m100406e(bookmarksActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            BookmarksActivity_MembersInjector.m100405d(bookmarksActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            BookmarksActivity_MembersInjector.m100402a(bookmarksActivity, m99436N0());
            BookmarksActivity_MembersInjector.m100407f(bookmarksActivity, (Router) this.f105191e.get());
            return bookmarksActivity;
        }

        /* JADX INFO: renamed from: c1 */
        private BooksActivity m99465c1(BooksActivity booksActivity) {
            BooksActivity_MembersInjector.m100511k(booksActivity, m99504v1());
            BooksActivity_MembersInjector.m100502b(booksActivity, (BannerAds) this.f105212z.get());
            BooksActivity_MembersInjector.m100508h(booksActivity, this.f105188b.m99854o1());
            BooksActivity_MembersInjector.m100510j(booksActivity, (FilesManager) this.f105188b.f105330f.get());
            BooksActivity_MembersInjector.m100512l(booksActivity, (Preferences) this.f105188b.f105326d.get());
            BooksActivity_MembersInjector.m100520t(booksActivity, this.f105188b.m99827g2());
            BooksActivity_MembersInjector.m100501a(booksActivity, (BooksAdapter) this.f105167B.get());
            BooksActivity_MembersInjector.m100517q(booksActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            BooksActivity_MembersInjector.m100513m(booksActivity, (BooksMvpPresenter) this.f105166A.get());
            BooksActivity_MembersInjector.m100507g(booksActivity, (BookStatisticsRepository) this.f105188b.f105334h.get());
            BooksActivity_MembersInjector.m100514n(booksActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            BooksActivity_MembersInjector.m100509i(booksActivity, (FileSystemStateManager) this.f105188b.f105333g0.get());
            BooksActivity_MembersInjector.m100519s(booksActivity, this.f105188b.m99812b2());
            BooksActivity_MembersInjector.m100505e(booksActivity, (Backends) this.f105188b.f105348u.get());
            BooksActivity_MembersInjector.m100503c(booksActivity, (AnalyticsImpl) this.f105188b.f105294A.get());
            BooksActivity_MembersInjector.m100518r(booksActivity, (Router) this.f105191e.get());
            BooksActivity_MembersInjector.m100516p(booksActivity, (RegionManagerImpl) this.f105188b.f105343p.get());
            BooksActivity_MembersInjector.m100504d(booksActivity, this.f105188b.m99823f1());
            BooksActivity_MembersInjector.m100506f(booksActivity, m99434M0());
            BooksActivity_MembersInjector.m100515o(booksActivity, (ReadingTimeRepository) this.f105188b.f105304K.get());
            return booksActivity;
        }

        /* JADX INFO: renamed from: d1 */
        private ChaptersActivity m99467d1(ChaptersActivity chaptersActivity) {
            ChaptersActivity_MembersInjector.m100811h(chaptersActivity, DoubleCheck.m143795a(this.f105208v));
            ChaptersActivity_MembersInjector.m100809f(chaptersActivity, this.f105188b.m99854o1());
            ChaptersActivity_MembersInjector.m100813j(chaptersActivity, (LanguageStorage) this.f105188b.f105295B.get());
            ChaptersActivity_MembersInjector.m100810g(chaptersActivity, m99442Q0());
            ChaptersActivity_MembersInjector.m100806c(chaptersActivity, (Backends) this.f105188b.f105348u.get());
            ChaptersActivity_MembersInjector.m100818o(chaptersActivity, (ChaptersMvpPresenter) this.f105170E.get());
            ChaptersActivity_MembersInjector.m100804a(chaptersActivity, (ChaptersAdapter) this.f105171F.get());
            ChaptersActivity_MembersInjector.m100825v(chaptersActivity, (TranslateInspector) this.f105192f.get());
            ChaptersActivity_MembersInjector.m100812i(chaptersActivity, (FilesManager) this.f105188b.f105330f.get());
            ChaptersActivity_MembersInjector.m100817n(chaptersActivity, (Preferences) this.f105188b.f105326d.get());
            ChaptersActivity_MembersInjector.m100822s(chaptersActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            ChaptersActivity_MembersInjector.m100824u(chaptersActivity, this.f105188b.m99812b2());
            ChaptersActivity_MembersInjector.m100820q(chaptersActivity, (ReadingTimeRepository) this.f105188b.f105304K.get());
            ChaptersActivity_MembersInjector.m100808e(chaptersActivity, this.f105188b.mo99384h());
            ChaptersActivity_MembersInjector.m100816m(chaptersActivity, this.f105188b.m99767M1());
            ChaptersActivity_MembersInjector.m100815l(chaptersActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            ChaptersActivity_MembersInjector.m100814k(chaptersActivity, (NetworkManager) this.f105188b.f105339l.get());
            ChaptersActivity_MembersInjector.m100823t(chaptersActivity, (Router) this.f105191e.get());
            ChaptersActivity_MembersInjector.m100805b(chaptersActivity, (AnalyticsImpl) this.f105188b.f105294A.get());
            ChaptersActivity_MembersInjector.m100807d(chaptersActivity, (BookStatisticsRepository) this.f105188b.f105334h.get());
            ChaptersActivity_MembersInjector.m100821r(chaptersActivity, (RegionManagerImpl) this.f105188b.f105343p.get());
            ChaptersActivity_MembersInjector.m100819p(chaptersActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            ChaptersActivity_MembersInjector.m100826w(chaptersActivity, (ChaptersViewModel.Factory) this.f105172G.get());
            return chaptersActivity;
        }

        /* JADX INFO: renamed from: e1 */
        private ContextMenuActivity m99469e1(ContextMenuActivity contextMenuActivity) {
            ContextMenuActivity_MembersInjector.m99398b(contextMenuActivity, (SharedTranslationTextReceiver) this.f105188b.f105327d0.get());
            ContextMenuActivity_MembersInjector.m99397a(contextMenuActivity, this.f105188b.mo99384h());
            return contextMenuActivity;
        }

        /* JADX INFO: renamed from: f1 */
        private ExternalTranslatorActivity m99471f1(ExternalTranslatorActivity externalTranslatorActivity) {
            ExternalTranslatorActivity_MembersInjector.m110665a(externalTranslatorActivity, DoubleCheck.m143795a(this.f105208v));
            return externalTranslatorActivity;
        }

        /* JADX INFO: renamed from: g1 */
        private FilesActivity m99473g1(FilesActivity filesActivity) {
            FilesActivity_MembersInjector.m102946a(filesActivity, m99450U0());
            FilesActivity_MembersInjector.m102948c(filesActivity, (FilesMvpPresenter) this.f105173H.get());
            FilesActivity_MembersInjector.m102947b(filesActivity, (FilesManager) this.f105188b.f105330f.get());
            FilesActivity_MembersInjector.m102949d(filesActivity, (Router) this.f105191e.get());
            return filesActivity;
        }

        /* JADX INFO: renamed from: h1 */
        private InterfaceSettingsActivity m99475h1(InterfaceSettingsActivity interfaceSettingsActivity) {
            InterfaceSettingsActivity_MembersInjector.m107503g(interfaceSettingsActivity, (Preferences) this.f105188b.f105326d.get());
            InterfaceSettingsActivity_MembersInjector.m107498b(interfaceSettingsActivity, (FilesManager) this.f105188b.f105330f.get());
            InterfaceSettingsActivity_MembersInjector.m107514r(interfaceSettingsActivity, (TTS) this.f105188b.f105307N.get());
            InterfaceSettingsActivity_MembersInjector.m107509m(interfaceSettingsActivity, this.f105188b.m99812b2());
            InterfaceSettingsActivity_MembersInjector.m107497a(interfaceSettingsActivity, this.f105188b.m99840k1());
            InterfaceSettingsActivity_MembersInjector.m107507k(interfaceSettingsActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            InterfaceSettingsActivity_MembersInjector.m107512p(interfaceSettingsActivity, (TranslateInspector) this.f105192f.get());
            InterfaceSettingsActivity_MembersInjector.m107501e(interfaceSettingsActivity, m99499t1());
            InterfaceSettingsActivity_MembersInjector.m107510n(interfaceSettingsActivity, m99515z0());
            InterfaceSettingsActivity_MembersInjector.m107504h(interfaceSettingsActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            InterfaceSettingsActivity_MembersInjector.m107515s(interfaceSettingsActivity, this.f105188b.m99841k2());
            InterfaceSettingsActivity_MembersInjector.m107506j(interfaceSettingsActivity, (RecommendationsRepository) this.f105188b.f105310Q.get());
            InterfaceSettingsActivity_MembersInjector.m107499c(interfaceSettingsActivity, (KnownWordsRepository) this.f105188b.f105308O.get());
            InterfaceSettingsActivity_MembersInjector.m107513q(interfaceSettingsActivity, (TranslationManager) this.f105194h.get());
            InterfaceSettingsActivity_MembersInjector.m107502f(interfaceSettingsActivity, this.f105178M);
            InterfaceSettingsActivity_MembersInjector.m107508l(interfaceSettingsActivity, (Router) this.f105191e.get());
            InterfaceSettingsActivity_MembersInjector.m107511o(interfaceSettingsActivity, this.f105188b.m99824f2());
            InterfaceSettingsActivity_MembersInjector.m107505i(interfaceSettingsActivity, (ReadingTimeRepository) this.f105188b.f105304K.get());
            InterfaceSettingsActivity_MembersInjector.m107500d(interfaceSettingsActivity, (NetworkManager) this.f105188b.f105339l.get());
            return interfaceSettingsActivity;
        }

        /* JADX INFO: renamed from: i1 */
        private LoadActivity m99477i1(LoadActivity loadActivity) {
            LoadActivity_MembersInjector.m104009l(loadActivity, m99504v1());
            LoadActivity_MembersInjector.m104001d(loadActivity, this.f105188b.m99854o1());
            LoadActivity_MembersInjector.m104007j(loadActivity, (NetworkManager) this.f105188b.f105339l.get());
            LoadActivity_MembersInjector.m104006i(loadActivity, (FilesManager) this.f105188b.f105330f.get());
            LoadActivity_MembersInjector.m104000c(loadActivity, m99438O0());
            LoadActivity_MembersInjector.m104013p(loadActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            LoadActivity_MembersInjector.m104017t(loadActivity, this.f105188b.m99812b2());
            LoadActivity_MembersInjector.m103999b(loadActivity, this.f105188b.mo99384h());
            LoadActivity_MembersInjector.m104008k(loadActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            LoadActivity_MembersInjector.m104010m(loadActivity, this.f105188b.m99767M1());
            LoadActivity_MembersInjector.m104002e(loadActivity, (DirectoriesManager) this.f105188b.f105328e.get());
            LoadActivity_MembersInjector.m104005h(loadActivity, (FileSystemStateManager) this.f105188b.f105333g0.get());
            LoadActivity_MembersInjector.m104014q(loadActivity, (Router) this.f105191e.get());
            LoadActivity_MembersInjector.m104018u(loadActivity, this.f105188b.m99824f2());
            LoadActivity_MembersInjector.m104011n(loadActivity, (Preferences) this.f105188b.f105326d.get());
            LoadActivity_MembersInjector.m104012o(loadActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            LoadActivity_MembersInjector.m103998a(loadActivity, (Backends) this.f105188b.f105348u.get());
            LoadActivity_MembersInjector.m104004g(loadActivity, m99448T0());
            LoadActivity_MembersInjector.m104003f(loadActivity, m99446S0());
            LoadActivity_MembersInjector.m104015r(loadActivity, m99405A1());
            LoadActivity_MembersInjector.m104016s(loadActivity, m99408B1());
            return loadActivity;
        }

        /* JADX INFO: renamed from: j1 */
        private MainActivity m99479j1(MainActivity mainActivity) {
            MainActivity_MembersInjector.m99985d(mainActivity, DoubleCheck.m143795a(this.f105208v));
            MainActivity_MembersInjector.m99997p(mainActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            MainActivity_MembersInjector.m99983b(mainActivity, (CoroutineScope) this.f105188b.f105324c.get());
            MainActivity_MembersInjector.m100000s(mainActivity, (UpdatesManager) this.f105193g.get());
            MainActivity_MembersInjector.m99991j(mainActivity, (Preferences) this.f105188b.f105326d.get());
            MainActivity_MembersInjector.m99998q(mainActivity, (Router) this.f105191e.get());
            MainActivity_MembersInjector.m99982a(mainActivity, (AnalyticsImpl) this.f105188b.f105294A.get());
            MainActivity_MembersInjector.m99995n(mainActivity, m99513y1());
            MainActivity_MembersInjector.m99993l(mainActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            MainActivity_MembersInjector.m100002u(mainActivity, this.f105188b.m99837j2());
            MainActivity_MembersInjector.m99987f(mainActivity, (NetworkManager) this.f105188b.f105339l.get());
            MainActivity_MembersInjector.m99986e(mainActivity, m99457Y0());
            MainActivity_MembersInjector.m99994m(mainActivity, (RecommendationsRepository) this.f105188b.f105310Q.get());
            MainActivity_MembersInjector.m99989h(mainActivity, (OfflineTranslationDao) this.f105188b.f105336i.get());
            MainActivity_MembersInjector.m99988g(mainActivity, m99497s1());
            MainActivity_MembersInjector.m99984c(mainActivity, m99440P0());
            MainActivity_MembersInjector.m99990i(mainActivity, OnyxModule_BindOnyxApiFactory.m101988a());
            MainActivity_MembersInjector.m99992k(mainActivity, (Profile) this.f105188b.f105341n.get());
            MainActivity_MembersInjector.m100001t(mainActivity, m99414D1());
            MainActivity_MembersInjector.m99999r(mainActivity, this.f105188b.m99809a2());
            MainActivity_MembersInjector.m99996o(mainActivity, m99516z1());
            return mainActivity;
        }

        /* JADX INFO: renamed from: k1 */
        private ParallatorActivity m99481k1(ParallatorActivity parallatorActivity) {
            ParallatorActivity_MembersInjector.m104819h(parallatorActivity, (LanguageStorage) this.f105188b.f105295B.get());
            ParallatorActivity_MembersInjector.m104820i(parallatorActivity, (Preferences) this.f105188b.f105326d.get());
            ParallatorActivity_MembersInjector.m104816e(parallatorActivity, this.f105188b.m99854o1());
            ParallatorActivity_MembersInjector.m104814c(parallatorActivity, m99438O0());
            ParallatorActivity_MembersInjector.m104817f(parallatorActivity, (FilesManager) this.f105188b.f105330f.get());
            ParallatorActivity_MembersInjector.m104813b(parallatorActivity, this.f105188b.mo99384h());
            ParallatorActivity_MembersInjector.m104812a(parallatorActivity, (AnalyticsImpl) this.f105188b.f105294A.get());
            ParallatorActivity_MembersInjector.m104821j(parallatorActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            ParallatorActivity_MembersInjector.m104823l(parallatorActivity, (Router) this.f105191e.get());
            ParallatorActivity_MembersInjector.m104824m(parallatorActivity, this.f105188b.m99824f2());
            ParallatorActivity_MembersInjector.m104818g(parallatorActivity, (IronSourceInterstitialAds) this.f105169D.get());
            ParallatorActivity_MembersInjector.m104822k(parallatorActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            ParallatorActivity_MembersInjector.m104815d(parallatorActivity, (BookCreatingViewModel.Factory) this.f105174I.get());
            ParallatorActivity_MembersInjector.m104825n(parallatorActivity, (BookUpdatingViewModel.Factory) this.f105175J.get());
            return parallatorActivity;
        }

        /* JADX INFO: renamed from: l1 */
        private ReaderActivity m99483l1(ReaderActivity readerActivity) {
            ReaderActivity_MembersInjector.m105140h(readerActivity, DoubleCheck.m143795a(this.f105208v));
            ReaderActivity_MembersInjector.m105135c(readerActivity, (CoroutineScope) this.f105188b.f105324c.get());
            ReaderActivity_MembersInjector.m105136d(readerActivity, (BannerAds) this.f105212z.get());
            ReaderActivity_MembersInjector.m105137e(readerActivity, (ColorPreferences) this.f105188b.f105314U.get());
            ReaderActivity_MembersInjector.m105144l(readerActivity, (PurchasesChecker) this.f105188b.f105345r.get());
            ReaderActivity_MembersInjector.m105146n(readerActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            ReaderActivity_MembersInjector.m105145m(readerActivity, (RecommendationsRepository) this.f105188b.f105310Q.get());
            ReaderActivity_MembersInjector.m105139g(readerActivity, this.f105188b.m99854o1());
            ReaderActivity_MembersInjector.m105143k(readerActivity, (Preferences) this.f105188b.f105326d.get());
            ReaderActivity_MembersInjector.m105134b(readerActivity, (AnalyticsImpl) this.f105188b.f105294A.get());
            ReaderActivity_MembersInjector.m105151s(readerActivity, (VideoAdsManager) this.f105177L.get());
            ReaderActivity_MembersInjector.m105148p(readerActivity, (SharedTranslationTextReceiver) this.f105188b.f105327d0.get());
            ReaderActivity_MembersInjector.m105147o(readerActivity, (Router) this.f105191e.get());
            ReaderActivity_MembersInjector.m105149q(readerActivity, this.f105188b.m99818d2());
            ReaderActivity_MembersInjector.m105133a(readerActivity, (Ads) this.f105188b.f105331f0.get());
            ReaderActivity_MembersInjector.m105142j(readerActivity, (FilesManager) this.f105188b.f105330f.get());
            ReaderActivity_MembersInjector.m105138f(readerActivity, this.f105188b.m99840k1());
            ReaderActivity_MembersInjector.m105141i(readerActivity, (EncrDataImpl) this.f105188b.f105340m.get());
            ReaderActivity_MembersInjector.m105150r(readerActivity, (UpdatesManager) this.f105193g.get());
            ReaderActivity_MembersInjector.m105152t(readerActivity, (ReaderViewController.Factory) this.f105181P.get());
            return readerActivity;
        }

        /* JADX INFO: renamed from: m1 */
        private StatisticsActivity m99485m1(StatisticsActivity statisticsActivity) {
            StatisticsActivity_MembersInjector.m109167b(statisticsActivity, this.f105188b.m99854o1());
            StatisticsActivity_MembersInjector.m109172g(statisticsActivity, (KnownWordsRepository) this.f105188b.f105308O.get());
            StatisticsActivity_MembersInjector.m109169d(statisticsActivity, (StatisticsMvpPresenter) this.f105182Q.get());
            StatisticsActivity_MembersInjector.m109168c(statisticsActivity, (FilesManager) this.f105188b.f105330f.get());
            StatisticsActivity_MembersInjector.m109171f(statisticsActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            StatisticsActivity_MembersInjector.m109170e(statisticsActivity, (ReadingTimeRepository) this.f105188b.f105304K.get());
            StatisticsActivity_MembersInjector.m109166a(statisticsActivity, (BookStatisticsRepository) this.f105188b.f105334h.get());
            StatisticsActivity_MembersInjector.m109173h(statisticsActivity, (Router) this.f105191e.get());
            StatisticsActivity_MembersInjector.m109175j(statisticsActivity, (StatisticsViewModel.Factory) this.f105183R.get());
            StatisticsActivity_MembersInjector.m109174i(statisticsActivity, this.f105188b.m99809a2());
            return statisticsActivity;
        }

        /* JADX INFO: renamed from: n1 */
        private StoreActivity m99487n1(StoreActivity storeActivity) {
            StoreActivity_MembersInjector.m109383a(storeActivity, DoubleCheck.m143795a(this.f105208v));
            return storeActivity;
        }

        /* JADX INFO: renamed from: o1 */
        private VoicesActivity m99489o1(VoicesActivity voicesActivity) {
            VoicesActivity_MembersInjector.m107414e(voicesActivity, (TTS) this.f105188b.f105307N.get());
            VoicesActivity_MembersInjector.m107410a(voicesActivity, m99515z0());
            VoicesActivity_MembersInjector.m107413d(voicesActivity, (Preferences) this.f105188b.f105326d.get());
            VoicesActivity_MembersInjector.m107412c(voicesActivity, (LanguageStorage) this.f105188b.f105295B.get());
            VoicesActivity_MembersInjector.m107411b(voicesActivity, this.f105188b.mo99384h());
            return voicesActivity;
        }

        /* JADX INFO: renamed from: p1 */
        private WordCreatingActivity m99491p1(WordCreatingActivity wordCreatingActivity) {
            WordCreatingActivity_MembersInjector.m100693g(wordCreatingActivity, (WordCreatingPresenter) this.f105168C.get());
            WordCreatingActivity_MembersInjector.m100700n(wordCreatingActivity, (TTS) this.f105188b.f105307N.get());
            WordCreatingActivity_MembersInjector.m100690d(wordCreatingActivity, (LanguageStorage) this.f105188b.f105295B.get());
            WordCreatingActivity_MembersInjector.m100691e(wordCreatingActivity, (NetworkManager) this.f105188b.f105339l.get());
            WordCreatingActivity_MembersInjector.m100697k(wordCreatingActivity, this.f105188b.m99812b2());
            WordCreatingActivity_MembersInjector.m100692f(wordCreatingActivity, (Preferences) this.f105188b.f105326d.get());
            WordCreatingActivity_MembersInjector.m100696j(wordCreatingActivity, (Router) this.f105191e.get());
            WordCreatingActivity_MembersInjector.m100698l(wordCreatingActivity, m99411C1());
            WordCreatingActivity_MembersInjector.m100695i(wordCreatingActivity, (FirebaseRemoteConfig) this.f105188b.f105344q.get());
            WordCreatingActivity_MembersInjector.m100688b(wordCreatingActivity, (FilesManager) this.f105188b.f105330f.get());
            WordCreatingActivity_MembersInjector.m100687a(wordCreatingActivity, this.f105188b.m99840k1());
            WordCreatingActivity_MembersInjector.m100694h(wordCreatingActivity, (RecommendationsRepository) this.f105188b.f105310Q.get());
            WordCreatingActivity_MembersInjector.m100699m(wordCreatingActivity, (TranslationManager) this.f105194h.get());
            WordCreatingActivity_MembersInjector.m100689c(wordCreatingActivity, (IronSourceInterstitialAds) this.f105169D.get());
            return wordCreatingActivity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q1 */
        public Map m99493q1() {
            return ImmutableMap.m80235q(ReaderViewModel.class, (AssistedSavedStateViewModelFactory) this.f105201o.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: r1 */
        public Map m99495r1() {
            return ImmutableMap.m80237t(StoreViewModel.class, (ViewModelFactory) this.f105203q.get(), SharedViewModel.class, (ViewModelFactory) this.f105204r.get(), LanguagePickerViewModel.class, (ViewModelFactory) this.f105205s.get(), WordsCountViewModel.class, (ViewModelFactory) this.f105206t.get(), TranslatorViewModel.class, (ViewModelFactory) this.f105207u.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s1 */
        public NotificationsRepository m99497s1() {
            return new NotificationsRepository(this.f105188b.m99755I1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t1 */
        public OnlineTranslationProvider m99499t1() {
            return new OnlineTranslationProvider((TranslateInspector) this.f105192f.get(), this.f105188b.m99812b2(), (NetworkManager) this.f105188b.f105339l.get(), (FirebaseRemoteConfig) this.f105188b.f105344q.get(), (RecommendationsRepository) this.f105188b.f105310Q.get(), (TranslationManager) this.f105194h.get(), this.f105188b.m99824f2());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u1 */
        public OxfordTranslator m99501u1() {
            return new OxfordTranslator((CoroutineScope) this.f105188b.f105324c.get(), this.f105188b.m99758J1(), this.f105188b.m99812b2(), (NetworkManager) this.f105188b.f105339l.get(), (PurchasesChecker) this.f105188b.f105345r.get(), (Preferences) this.f105188b.f105326d.get(), (EncrDataImpl) this.f105188b.f105340m.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v1 */
        public PdfDialog m99504v1() {
            return new PdfDialog((Router) this.f105191e.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w1 */
        public RafflesRepository m99507w1() {
            return new RafflesRepository((Api) this.f105188b.f105302I.get(), (Preferences) this.f105188b.f105326d.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: x1 */
        public ReceiveRaffles m99510x1() {
            return new ReceiveRaffles((Preferences) this.f105188b.f105326d.get(), m99507w1(), this.f105188b.f105349v);
        }

        /* JADX INFO: renamed from: y1 */
        private Referrer m99513y1() {
            return new Referrer((CoroutineScope) this.f105188b.f105324c.get(), ApplicationContextModule_ProvideContextFactory.m143782b(this.f105188b.f105320a), (Api) this.f105188b.f105302I.get(), (Preferences) this.f105188b.f105326d.get(), (DeviceIds) this.f105188b.f105351x.get(), (InstalledFrom) this.f105188b.f105342o.get(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z0 */
        public ABTesting m99515z0() {
            return new ABTesting(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105188b.f105320a), (Preferences) this.f105188b.f105326d.get(), (FirebaseRemoteConfig) this.f105188b.f105344q.get(), (PurchasesChecker) this.f105188b.f105345r.get(), (EInkApi) this.f105188b.f105323b0.get(), OnyxModule_BindOnyxApiFactory.m101988a(), (AnalyticsImpl) this.f105188b.f105294A.get());
        }

        /* JADX INFO: renamed from: z1 */
        private RegisterDonate m99516z1() {
            return new RegisterDonate((Api) this.f105188b.f105302I.get(), (AnalyticsImpl) this.f105188b.f105294A.get(), (String) this.f105188b.f105349v.get(), (CoroutineScope) this.f105188b.f105324c.get());
        }

        /* JADX INFO: renamed from: W0 */
        public Map m99517W0() {
            return LazyClassKeyMap.m143803a(ImmutableMap.m80235q(LazyClassKeyProvider.f105213a, Boolean.valueOf(DeepLinkViewModel_HiltModules.KeyModule.m103327a())));
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.ActivityEntryPoint
        /* JADX INFO: renamed from: a */
        public DefaultViewModelFactories.InternalFactoryFactory mo99518a() {
            return DefaultViewModelFactories_InternalFactoryFactory_Factory.m143739b(m99517W0(), new ViewModelCBuilder(this.f105188b, this.f105189c));
        }

        @Override // com.kursx.smartbook.ContextMenuActivity_GeneratedInjector
        /* JADX INFO: renamed from: b */
        public void mo99396b(ContextMenuActivity contextMenuActivity) {
            m99469e1(contextMenuActivity);
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewComponentBuilderEntryPoint
        /* JADX INFO: renamed from: c */
        public ViewComponentBuilder mo99519c() {
            return new ViewCBuilder(this.f105188b, this.f105189c, this.f105190d);
        }

        @Override // com.kursx.smartbook.reader.ReaderActivity_GeneratedInjector
        /* JADX INFO: renamed from: d */
        public void mo99520d(ReaderActivity readerActivity) {
            m99483l1(readerActivity);
        }

        @Override // com.kursx.smartbook.chapters.ChaptersActivity_GeneratedInjector
        /* JADX INFO: renamed from: e */
        public void mo99521e(ChaptersActivity chaptersActivity) {
            m99467d1(chaptersActivity);
        }

        @Override // com.kursx.smartbook.settings.translators.TranslatorsActivity_GeneratedInjector
        /* JADX INFO: renamed from: f */
        public void mo99522f(TranslatorsActivity translatorsActivity) {
        }

        @Override // com.kursx.smartbook.store.StoreActivity_GeneratedInjector
        /* JADX INFO: renamed from: g */
        public void mo99523g(StoreActivity storeActivity) {
            m99487n1(storeActivity);
        }

        @Override // com.kursx.smartbook.parallator.ParallatorActivity_GeneratedInjector
        /* JADX INFO: renamed from: h */
        public void mo99524h(ParallatorActivity parallatorActivity) {
            m99481k1(parallatorActivity);
        }

        @Override // com.kursx.smartbook.books.BookmarksActivity_GeneratedInjector
        /* JADX INFO: renamed from: i */
        public void mo99525i(BookmarksActivity bookmarksActivity) {
            m99463b1(bookmarksActivity);
        }

        @Override // dagger.hilt.android.internal.managers.FragmentComponentManager.FragmentComponentBuilderEntryPoint
        /* JADX INFO: renamed from: j */
        public FragmentComponentBuilder mo99526j() {
            return new FragmentCBuilder(this.f105188b, this.f105189c, this.f105190d);
        }

        @Override // com.kursx.smartbook.files.FilesActivity_GeneratedInjector
        /* JADX INFO: renamed from: k */
        public void mo99527k(FilesActivity filesActivity) {
            m99473g1(filesActivity);
        }

        @Override // com.kursx.smartbook.dictionary.DictionaryActivity_GeneratedInjector
        /* JADX INFO: renamed from: l */
        public void mo99528l(DictionaryActivity dictionaryActivity) {
        }

        @Override // com.kursx.smartbook.settings.reader.InterfaceSettingsActivity_GeneratedInjector
        /* JADX INFO: renamed from: m */
        public void mo99529m(InterfaceSettingsActivity interfaceSettingsActivity) {
            m99475h1(interfaceSettingsActivity);
        }

        @Override // com.kursx.smartbook.settings.BookSettingsActivity_GeneratedInjector
        /* JADX INFO: renamed from: n */
        public void mo99530n(BookSettingsActivity bookSettingsActivity) {
            m99461a1(bookSettingsActivity);
        }

        @Override // com.kursx.smartbook.translation.translator.ExternalTranslatorActivity_GeneratedInjector
        /* JADX INFO: renamed from: o */
        public void mo99531o(ExternalTranslatorActivity externalTranslatorActivity) {
            m99471f1(externalTranslatorActivity);
        }

        @Override // com.kursx.smartbook.settings.pronunciation.VoicesActivity_GeneratedInjector
        /* JADX INFO: renamed from: p */
        public void mo99532p(VoicesActivity voicesActivity) {
            m99489o1(voicesActivity);
        }

        @Override // com.kursx.smartbook.books.BooksActivity_GeneratedInjector
        /* JADX INFO: renamed from: q */
        public void mo99533q(BooksActivity booksActivity) {
            m99465c1(booksActivity);
        }

        @Override // com.kursx.smartbook.MainActivity_GeneratedInjector
        /* JADX INFO: renamed from: r */
        public void mo99534r(MainActivity mainActivity) {
            m99479j1(mainActivity);
        }

        @Override // com.kursx.smartbook.load.LoadActivity_GeneratedInjector
        /* JADX INFO: renamed from: s */
        public void mo99535s(LoadActivity loadActivity) {
            m99477i1(loadActivity);
        }

        @Override // com.kursx.smartbook.statistics.StatisticsActivity_GeneratedInjector
        /* JADX INFO: renamed from: t */
        public void mo99536t(StatisticsActivity statisticsActivity) {
            m99485m1(statisticsActivity);
        }

        @Override // com.kursx.smartbook.cards.WordCreatingActivity_GeneratedInjector
        /* JADX INFO: renamed from: u */
        public void mo99537u(WordCreatingActivity wordCreatingActivity) {
            m99491p1(wordCreatingActivity);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class ActivityRetainedCBuilder implements SmartBook_HiltComponents.ActivityRetainedC.Builder {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105235a;

        /* JADX INFO: renamed from: b */
        private SavedStateHandleHolder f105236b;

        private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
            this.f105235a = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartBook_HiltComponents.ActivityRetainedC build() {
            Preconditions.m143816a(this.f105236b, SavedStateHandleHolder.class);
            return new ActivityRetainedCImpl(this.f105235a, this.f105236b);
        }

        @Override // dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ActivityRetainedCBuilder mo99558a(SavedStateHandleHolder savedStateHandleHolder) {
            this.f105236b = (SavedStateHandleHolder) Preconditions.m143817b(savedStateHandleHolder);
            return this;
        }
    }

    private static final class ActivityRetainedCImpl extends SmartBook_HiltComponents.ActivityRetainedC {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105237a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105238b;

        /* JADX INFO: renamed from: c */
        private Provider f105239c;

        /* JADX INFO: loaded from: classes8.dex */
        private static final class SwitchingProvider<T> implements Provider<T> {

            /* JADX INFO: renamed from: a */
            private final SingletonCImpl f105240a;

            /* JADX INFO: renamed from: b */
            private final ActivityRetainedCImpl f105241b;

            /* JADX INFO: renamed from: c */
            private final int f105242c;

            SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, int i3) {
                this.f105240a = singletonCImpl;
                this.f105241b = activityRetainedCImpl;
                this.f105242c = i3;
            }

            @Override // javax.inject.Provider
            public Object get() {
                if (this.f105242c == 0) {
                    return C23014xa054dd2f.m143752b();
                }
                throw new AssertionError(this.f105242c);
            }
        }

        private ActivityRetainedCImpl(SingletonCImpl singletonCImpl, SavedStateHandleHolder savedStateHandleHolder) {
            this.f105238b = this;
            this.f105237a = singletonCImpl;
            m99561c(savedStateHandleHolder);
        }

        /* JADX INFO: renamed from: c */
        private void m99561c(SavedStateHandleHolder savedStateHandleHolder) {
            this.f105239c = DoubleCheck.m143797c(new SwitchingProvider(this.f105237a, this.f105238b, 0));
        }

        @Override // dagger.hilt.android.internal.managers.ActivityComponentManager.ActivityComponentBuilderEntryPoint
        /* JADX INFO: renamed from: a */
        public ActivityComponentBuilder mo99562a() {
            return new ActivityCBuilder(this.f105237a, this.f105238b);
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedLifecycleEntryPoint
        /* JADX INFO: renamed from: b */
        public ActivityRetainedLifecycle mo99563b() {
            return (ActivityRetainedLifecycle) this.f105239c.get();
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private ApplicationContextModule f105243a;

        private Builder() {
        }

        /* JADX INFO: renamed from: a */
        public Builder m99564a(ApplicationContextModule applicationContextModule) {
            this.f105243a = (ApplicationContextModule) Preconditions.m143817b(applicationContextModule);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public SmartBook_HiltComponents.SingletonC m99565b() {
            Preconditions.m143816a(this.f105243a, ApplicationContextModule.class);
            return new SingletonCImpl(this.f105243a);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    private static final class FragmentCBuilder implements SmartBook_HiltComponents.FragmentC.Builder {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105244a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105245b;

        /* JADX INFO: renamed from: c */
        private final ActivityCImpl f105246c;

        /* JADX INFO: renamed from: d */
        private Fragment f105247d;

        private FragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.f105244a = singletonCImpl;
            this.f105245b = activityRetainedCImpl;
            this.f105246c = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartBook_HiltComponents.FragmentC build() {
            Preconditions.m143816a(this.f105247d, Fragment.class);
            return new FragmentCImpl(this.f105244a, this.f105245b, this.f105246c, this.f105247d);
        }

        @Override // dagger.hilt.android.internal.builders.FragmentComponentBuilder
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public FragmentCBuilder mo99566a(Fragment fragment) {
            this.f105247d = (Fragment) Preconditions.m143817b(fragment);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class FragmentCImpl extends SmartBook_HiltComponents.FragmentC {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105248a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105249b;

        /* JADX INFO: renamed from: c */
        private final ActivityCImpl f105250c;

        /* JADX INFO: renamed from: d */
        private final FragmentCImpl f105251d;

        /* JADX INFO: renamed from: e */
        private Provider f105252e;

        /* JADX INFO: renamed from: f */
        private Provider f105253f;

        /* JADX INFO: renamed from: g */
        private Provider f105254g;

        /* JADX INFO: renamed from: h */
        private Provider f105255h;

        /* JADX INFO: renamed from: i */
        private Provider f105256i;

        /* JADX INFO: renamed from: j */
        private Provider f105257j;

        /* JADX INFO: renamed from: k */
        private Provider f105258k;

        /* JADX INFO: renamed from: l */
        private Provider f105259l;

        /* JADX INFO: renamed from: m */
        private Provider f105260m;

        /* JADX INFO: renamed from: n */
        private Provider f105261n;

        /* JADX INFO: renamed from: o */
        private Provider f105262o;

        /* JADX INFO: renamed from: p */
        private Provider f105263p;

        /* JADX INFO: renamed from: q */
        private Provider f105264q;

        /* JADX INFO: renamed from: r */
        private Provider f105265r;

        /* JADX INFO: renamed from: s */
        private Provider f105266s;

        /* JADX INFO: renamed from: t */
        private Provider f105267t;

        /* JADX INFO: renamed from: u */
        private Provider f105268u;

        /* JADX INFO: renamed from: v */
        private Provider f105269v;

        /* JADX INFO: loaded from: classes8.dex */
        private static final class SwitchingProvider<T> implements Provider<T> {

            /* JADX INFO: renamed from: a */
            private final SingletonCImpl f105270a;

            /* JADX INFO: renamed from: b */
            private final ActivityRetainedCImpl f105271b;

            /* JADX INFO: renamed from: c */
            private final ActivityCImpl f105272c;

            /* JADX INFO: renamed from: d */
            private final FragmentCImpl f105273d;

            /* JADX INFO: renamed from: e */
            private final int f105274e;

            SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl, int i3) {
                this.f105270a = singletonCImpl;
                this.f105271b = activityRetainedCImpl;
                this.f105272c = activityCImpl;
                this.f105273d = fragmentCImpl;
                this.f105274e = i3;
            }

            @Override // javax.inject.Provider
            public Object get() {
                switch (this.f105274e) {
                    case 0:
                        return new LoginViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.1
                            @Override // com.kursx.smartbook.auth.LoginViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public LoginViewModel mo99713a() {
                                return new LoginViewModel(SwitchingProvider.this.f105270a.m99881x1(), SwitchingProvider.this.f105270a.m99746F1(), SwitchingProvider.this.f105270a.m99782R1());
                            }
                        };
                    case 1:
                        return new RegistrationViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.2
                            @Override // com.kursx.smartbook.auth.RegistrationViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public RegistrationViewModel mo99720a() {
                                return new RegistrationViewModel(SwitchingProvider.this.f105270a.m99779Q1());
                            }
                        };
                    case 2:
                        return new ExportChoiceViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.3
                            @Override // com.kursx.smartbook.dictionary.exportchoice.ExportChoiceViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public ExportChoiceViewModel mo99721a(DictionaryOrderAndFiltersDto dictionaryOrderAndFiltersDto) {
                                return new ExportChoiceViewModel(dictionaryOrderAndFiltersDto, SwitchingProvider.this.f105270a.m99854o1(), SwitchingProvider.this.f105270a.m99845l2());
                            }
                        };
                    case 3:
                        return new HomeAdapter(this.f105270a.m99827g2(), this.f105272c.m99434M0(), (PurchasesChecker) this.f105270a.f105345r.get(), this.f105270a.m99824f2());
                    case 4:
                        return new HomeViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.4
                            @Override // com.kursx.smartbook.home.vm.HomeViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public HomeViewModel mo99722a() {
                                return new HomeViewModel(ApplicationContextModule_ProvideContextFactory.m143782b(SwitchingProvider.this.f105270a.f105320a), SwitchingProvider.this.f105270a.mo99380c(), SwitchingProvider.this.f105270a.mo99384h(), (ReadingTimeRepository) SwitchingProvider.this.f105270a.f105304K.get(), (HomeAdapter) SwitchingProvider.this.f105273d.f105255h.get(), SwitchingProvider.this.f105272c.m99442Q0(), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), (Router) SwitchingProvider.this.f105272c.f105191e.get(), SwitchingProvider.this.f105270a.m99824f2(), SwitchingProvider.this.f105270a.m99854o1(), SwitchingProvider.this.f105272c.m99497s1(), (UpdatesPrefs) SwitchingProvider.this.f105270a.f105315V.get(), (FirebaseRemoteConfig) SwitchingProvider.this.f105270a.f105344q.get(), (Backends) SwitchingProvider.this.f105270a.f105348u.get(), (PurchasesChecker) SwitchingProvider.this.f105270a.f105345r.get(), (UpdatesManager) SwitchingProvider.this.f105272c.f105193g.get(), (NetworkManager) SwitchingProvider.this.f105270a.f105339l.get(), SwitchingProvider.this.f105270a.m99837j2(), (Ads) SwitchingProvider.this.f105270a.f105331f0.get(), SwitchingProvider.this.f105273d.m99584H1(), SwitchingProvider.this.f105273d.m99639t0(), SwitchingProvider.this.f105273d.m99652z1(), (AnalyticsImpl) SwitchingProvider.this.f105270a.f105294A.get(), (BookStatisticsRepository) SwitchingProvider.this.f105270a.f105334h.get(), SwitchingProvider.this.f105273d.m99574C1(), SwitchingProvider.this.f105273d.m99572B1(), (RegionManager) SwitchingProvider.this.f105270a.f105343p.get(), (Profile) SwitchingProvider.this.f105270a.f105341n.get(), (DeepLinkFlow) SwitchingProvider.this.f105270a.f105329e0.get());
                            }
                        };
                    case 5:
                        return new OnboardingViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.5
                            @Override // com.kursx.smartbook.home.onboarding.OnboardingViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public OnboardingViewModel mo99723a() {
                                return new OnboardingViewModel((FirebaseRemoteConfig) SwitchingProvider.this.f105270a.f105344q.get(), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), (UpdatesPrefs) SwitchingProvider.this.f105270a.f105315V.get(), (RegionManagerImpl) SwitchingProvider.this.f105270a.f105343p.get(), (LanguageStorage) SwitchingProvider.this.f105270a.f105295B.get(), (AnalyticsImpl) SwitchingProvider.this.f105270a.f105294A.get(), (DeviceIds) SwitchingProvider.this.f105270a.f105351x.get(), (EInkApi) SwitchingProvider.this.f105270a.f105323b0.get(), (EncrDataImpl) SwitchingProvider.this.f105270a.f105340m.get(), SwitchingProvider.this.f105270a.m99844l1());
                            }
                        };
                    case 6:
                        return new SearchViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.6
                            @Override // com.kursx.smartbook.search.vm.SearchViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public SearchViewModel mo99724a() {
                                return new SearchViewModel(SwitchingProvider.this.f105270a.mo99380c(), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), (SbReaderUIState.Factory) SwitchingProvider.this.f105272c.f105195i.get(), (Sb2ReaderUIState.Factory) SwitchingProvider.this.f105272c.f105196j.get(), (TxtReaderUIState.Factory) SwitchingProvider.this.f105272c.f105197k.get(), (OldFb2ReaderUIState.Factory) SwitchingProvider.this.f105272c.f105198l.get(), (Fb2ReaderUIState.Factory) SwitchingProvider.this.f105272c.f105199m.get(), (EpubReaderUIState.Factory) SwitchingProvider.this.f105272c.f105200n.get());
                            }
                        };
                    case 7:
                        return new SettingsAdapter((PurchasesChecker) this.f105270a.f105345r.get(), (Router) this.f105272c.f105191e.get(), (EncrDataImpl) this.f105270a.f105340m.get());
                    case 8:
                        return new AdvancedSettingsViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.7
                            @Override // com.kursx.smartbook.settings.advanced.AdvancedSettingsViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public AdvancedSettingsViewModel mo99725a() {
                                return new AdvancedSettingsViewModel(ApplicationContextModule_ProvideContextFactory.m143782b(SwitchingProvider.this.f105270a.f105320a), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), (EncrDataImpl) SwitchingProvider.this.f105270a.f105340m.get(), (SettingsAdapter) SwitchingProvider.this.f105273d.f105259l.get(), SwitchingProvider.this.f105272c.m99515z0(), SwitchingProvider.this.f105270a.m99824f2(), (PurchasesChecker) SwitchingProvider.this.f105270a.f105345r.get(), (EInkApi) SwitchingProvider.this.f105270a.f105323b0.get(), (UnnecessaryFilesMigration) SwitchingProvider.this.f105270a.f105317X.get(), SwitchingProvider.this.f105272c.m99444R0(), SwitchingProvider.this.f105273d.m99641u0(), SwitchingProvider.this.f105273d.m99645w0(), (QuestionLinksImpl) SwitchingProvider.this.f105270a.f105319Z.get());
                            }
                        };
                    case 9:
                        return new BookSettingsViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.8
                            @Override // com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory
                            /* JADX INFO: renamed from: a */
                            public BookSettingsViewModel mo99540a(SavedStateHandle savedStateHandle) {
                                return new BookSettingsViewModel(ApplicationContextModule_ProvideContextFactory.m143782b(SwitchingProvider.this.f105270a.f105320a), (PurchasesChecker) SwitchingProvider.this.f105270a.f105345r.get(), SwitchingProvider.this.f105270a.m99824f2(), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), (SettingsAdapter) SwitchingProvider.this.f105273d.f105259l.get(), (FilesManager) SwitchingProvider.this.f105270a.f105330f.get(), (QuestionLinksImpl) SwitchingProvider.this.f105270a.f105319Z.get(), SwitchingProvider.this.f105270a.m99854o1(), savedStateHandle);
                            }
                        };
                    case 10:
                        return new PronunciationSettingsViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.9
                            @Override // com.kursx.smartbook.shared.AssistedSavedStateViewModelFactory
                            /* JADX INFO: renamed from: a */
                            public PronunciationSettingsViewModel mo99540a(SavedStateHandle savedStateHandle) {
                                return new PronunciationSettingsViewModel(ApplicationContextModule_ProvideContextFactory.m143782b(SwitchingProvider.this.f105270a.f105320a), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), (SettingsAdapter) SwitchingProvider.this.f105273d.f105259l.get(), SwitchingProvider.this.f105270a.m99824f2(), (PurchasesChecker) SwitchingProvider.this.f105270a.f105345r.get(), (TTS) SwitchingProvider.this.f105270a.f105307N.get(), (QuestionLinksImpl) SwitchingProvider.this.f105270a.f105319Z.get(), savedStateHandle);
                            }
                        };
                    case 11:
                        return new TranslatorsAdapter((RemoteConfig) this.f105270a.f105299F.get(), (Preferences) this.f105270a.f105326d.get(), (PurchasesChecker) this.f105270a.f105345r.get(), (LanguageStorage) this.f105270a.f105295B.get(), (EncrDataImpl) this.f105270a.f105340m.get());
                    case 12:
                        return new TranslatorsViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.10
                            @Override // com.kursx.smartbook.settings.translators.vm.TranslatorsViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public TranslatorsViewModel mo99714a() {
                                return new TranslatorsViewModel((Preferences) SwitchingProvider.this.f105270a.f105326d.get(), (EncrDataImpl) SwitchingProvider.this.f105270a.f105340m.get(), (PurchasesChecker) SwitchingProvider.this.f105270a.f105345r.get(), (TranslatorsAdapter) SwitchingProvider.this.f105273d.f105263p.get(), SwitchingProvider.this.f105270a.m99824f2(), (FirebaseRemoteConfig) SwitchingProvider.this.f105270a.f105344q.get());
                            }
                        };
                    case 13:
                        return new ComparingViewModel.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.11
                            @Override // com.kursx.smartbook.settings.translators.comparing.ComparingViewModel.Factory
                            /* JADX INFO: renamed from: a */
                            public ComparingViewModel mo99715a() {
                                return new ComparingViewModel(SwitchingProvider.this.f105270a.m99824f2(), (TranslatorApiProvider) SwitchingProvider.this.f105270a.f105352y.get(), SwitchingProvider.this.f105270a.m99767M1(), SwitchingProvider.this.f105270a.m99824f2(), (NetworkManager) SwitchingProvider.this.f105270a.f105339l.get(), (FirebaseRemoteConfig) SwitchingProvider.this.f105270a.f105344q.get(), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), SwitchingProvider.this.f105273d.m99643v0(), (AnalyticsImpl) SwitchingProvider.this.f105270a.f105294A.get(), (EncrDataImpl) SwitchingProvider.this.f105270a.f105340m.get());
                            }
                        };
                    case 14:
                        return new GoogleWordAdaptersProvider.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.12
                            @Override // com.kursx.smartbook.translation.provider.GoogleWordAdaptersProvider.Factory
                            /* JADX INFO: renamed from: a */
                            public GoogleWordAdaptersProvider mo99716a(Context context, Bundle bundle, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel) {
                                return new GoogleWordAdaptersProvider(context, serverTranslation, bundle, wordsCountViewModel, (CoroutineScope) SwitchingProvider.this.f105270a.f105324c.get(), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), SwitchingProvider.this.f105272c.m99452V0(), SwitchingProvider.this.f105270a.m99840k1(), (Router) SwitchingProvider.this.f105272c.f105191e.get(), (KnownWordsRepository) SwitchingProvider.this.f105270a.f105308O.get(), SwitchingProvider.this.f105272c.f105180O);
                            }
                        };
                    case 15:
                        return new OxfordAdaptersProvider.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.13
                            @Override // com.kursx.smartbook.translation.provider.OxfordAdaptersProvider.Factory
                            /* JADX INFO: renamed from: a */
                            public OxfordAdaptersProvider mo99717a(Context context, Bundle bundle, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel) {
                                return new OxfordAdaptersProvider(context, serverTranslation, bundle, wordsCountViewModel, (CoroutineScope) SwitchingProvider.this.f105270a.f105324c.get(), SwitchingProvider.this.f105270a.m99840k1(), SwitchingProvider.this.f105270a.m99812b2(), SwitchingProvider.this.f105272c.m99452V0(), (Router) SwitchingProvider.this.f105272c.f105191e.get(), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), SwitchingProvider.this.f105272c.f105180O, (KnownWordsRepository) SwitchingProvider.this.f105270a.f105308O.get());
                            }
                        };
                    case 16:
                        return new ReversoAdaptersProvider.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.14
                            @Override // com.kursx.smartbook.translation.provider.ReversoAdaptersProvider.Factory
                            /* JADX INFO: renamed from: a */
                            public ReversoAdaptersProvider mo99718a(Context context, Bundle bundle, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel) {
                                return new ReversoAdaptersProvider(context, serverTranslation, bundle, wordsCountViewModel, (CoroutineScope) SwitchingProvider.this.f105270a.f105324c.get(), SwitchingProvider.this.f105272c.m99452V0(), SwitchingProvider.this.f105270a.m99840k1(), (Router) SwitchingProvider.this.f105272c.f105191e.get(), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), SwitchingProvider.this.f105272c.f105180O, (KnownWordsRepository) SwitchingProvider.this.f105270a.f105308O.get());
                            }
                        };
                    case 17:
                        return new YandexAdaptersProvider.Factory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.FragmentCImpl.SwitchingProvider.15
                            @Override // com.kursx.smartbook.translation.provider.YandexAdaptersProvider.Factory
                            /* JADX INFO: renamed from: a */
                            public YandexAdaptersProvider mo99719a(Context context, Bundle bundle, ServerTranslation serverTranslation, WordsCountViewModel wordsCountViewModel) {
                                return new YandexAdaptersProvider(context, serverTranslation, bundle, wordsCountViewModel, (CoroutineScope) SwitchingProvider.this.f105270a.f105324c.get(), (Preferences) SwitchingProvider.this.f105270a.f105326d.get(), SwitchingProvider.this.f105272c.m99452V0(), SwitchingProvider.this.f105270a.m99840k1(), (Router) SwitchingProvider.this.f105272c.f105191e.get(), SwitchingProvider.this.f105272c.f105180O, (KnownWordsRepository) SwitchingProvider.this.f105270a.f105308O.get());
                            }
                        };
                    default:
                        throw new AssertionError(this.f105274e);
                }
            }
        }

        private FragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, Fragment fragment) {
            this.f105251d = this;
            this.f105248a = singletonCImpl;
            this.f105249b = activityRetainedCImpl;
            this.f105250c = activityCImpl;
            m99647x0(fragment);
        }

        /* JADX INFO: renamed from: A0 */
        private AiTranslatorFragment m99569A0(AiTranslatorFragment aiTranslatorFragment) {
            AiTranslatorFragment_MembersInjector.m110298c(aiTranslatorFragment, this.f105248a.m99840k1());
            AiTranslatorFragment_MembersInjector.m110303h(aiTranslatorFragment, (Preferences) this.f105248a.f105326d.get());
            AiTranslatorFragment_MembersInjector.m110300e(aiTranslatorFragment, this.f105250c.m99452V0());
            AiTranslatorFragment_MembersInjector.m110296a(aiTranslatorFragment, this.f105250c.m99515z0());
            AiTranslatorFragment_MembersInjector.m110305j(aiTranslatorFragment, (Router) this.f105250c.f105191e.get());
            AiTranslatorFragment_MembersInjector.m110301f(aiTranslatorFragment, (KnownWordsRepository) this.f105248a.f105308O.get());
            AiTranslatorFragment_MembersInjector.m110297b(aiTranslatorFragment, m99633q0());
            AiTranslatorFragment_MembersInjector.m110306k(aiTranslatorFragment, this.f105248a.m99824f2());
            AiTranslatorFragment_MembersInjector.m110302g(aiTranslatorFragment, (NetworkManager) this.f105248a.f105339l.get());
            AiTranslatorFragment_MembersInjector.m110304i(aiTranslatorFragment, (RemoteConfig) this.f105248a.f105299F.get());
            AiTranslatorFragment_MembersInjector.m110307l(aiTranslatorFragment, (UpdatesManager) this.f105250c.f105193g.get());
            AiTranslatorFragment_MembersInjector.m110299d(aiTranslatorFragment, (EncrDataImpl) this.f105248a.f105340m.get());
            return aiTranslatorFragment;
        }

        /* JADX INFO: renamed from: A1 */
        private ParticipateRaffle m99570A1() {
            return new ParticipateRaffle(this.f105250c.m99507w1());
        }

        /* JADX INFO: renamed from: B0 */
        private BookImportsDialog m99571B0(BookImportsDialog bookImportsDialog) {
            BookImportsDialog_MembersInjector.m103642d(bookImportsDialog, this.f105250c.m99504v1());
            BookImportsDialog_MembersInjector.m103647i(bookImportsDialog, (Router) this.f105250c.f105191e.get());
            BookImportsDialog_MembersInjector.m103645g(bookImportsDialog, (RegionManagerImpl) this.f105248a.f105343p.get());
            BookImportsDialog_MembersInjector.m103639a(bookImportsDialog, (AnalyticsImpl) this.f105248a.f105294A.get());
            BookImportsDialog_MembersInjector.m103641c(bookImportsDialog, (FileSystemStateManager) this.f105248a.f105333g0.get());
            BookImportsDialog_MembersInjector.m103644f(bookImportsDialog, (PurchasesChecker) this.f105248a.f105345r.get());
            BookImportsDialog_MembersInjector.m103643e(bookImportsDialog, (Preferences) this.f105248a.f105326d.get());
            BookImportsDialog_MembersInjector.m103646h(bookImportsDialog, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            BookImportsDialog_MembersInjector.m103640b(bookImportsDialog, (Backends) this.f105248a.f105348u.get());
            return bookImportsDialog;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: B1 */
        public RafflesProcessor m99572B1() {
            return new RafflesProcessor(m99580F1(), m99570A1(), m99578E1(), this.f105250c.m99510x1(), (Preferences) this.f105248a.f105326d.get(), (RemoteConfig) this.f105248a.f105299F.get(), (RegionManagerImpl) this.f105248a.f105343p.get(), (PurchasesChecker) this.f105248a.f105345r.get(), (Router) this.f105250c.f105191e.get(), (Profile) this.f105248a.f105341n.get());
        }

        /* JADX INFO: renamed from: C0 */
        private BookSettingsFragment m99573C0(BookSettingsFragment bookSettingsFragment) {
            BookSettingsFragment_MembersInjector.m107120c(bookSettingsFragment, (Router) this.f105250c.f105191e.get());
            BookSettingsFragment_MembersInjector.m107118a(bookSettingsFragment, this.f105248a.m99872u1());
            BookSettingsFragment_MembersInjector.m107121d(bookSettingsFragment, (SettingsAdapter) this.f105259l.get());
            BookSettingsFragment_MembersInjector.m107119b(bookSettingsFragment, (BookSettingsViewModel.Factory) this.f105261n.get());
            return bookSettingsFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C1 */
        public RatingManager m99574C1() {
            return new RatingManager((Preferences) this.f105248a.f105326d.get(), (ReadingTimeRepository) this.f105248a.f105304K.get(), (AnalyticsImpl) this.f105248a.f105294A.get());
        }

        /* JADX INFO: renamed from: D0 */
        private BookStatisticsDialog m99575D0(BookStatisticsDialog bookStatisticsDialog) {
            BookStatisticsDialog_MembersInjector.m100895f(bookStatisticsDialog, (ReadingTimeRepository) this.f105248a.f105304K.get());
            BookStatisticsDialog_MembersInjector.m100891b(bookStatisticsDialog, this.f105248a.mo99384h());
            BookStatisticsDialog_MembersInjector.m100896g(bookStatisticsDialog, (Router) this.f105250c.f105191e.get());
            BookStatisticsDialog_MembersInjector.m100892c(bookStatisticsDialog, this.f105248a.m99854o1());
            BookStatisticsDialog_MembersInjector.m100893d(bookStatisticsDialog, (FilesManager) this.f105248a.f105330f.get());
            BookStatisticsDialog_MembersInjector.m100894e(bookStatisticsDialog, (PurchasesChecker) this.f105248a.f105345r.get());
            BookStatisticsDialog_MembersInjector.m100890a(bookStatisticsDialog, (BookStatisticsRepository) this.f105248a.f105334h.get());
            return bookStatisticsDialog;
        }

        /* JADX INFO: renamed from: D1 */
        private RecommendationsAdapter m99576D1() {
            return new RecommendationsAdapter((DictionaryMvpPresenter) this.f105250c.f105185T.get());
        }

        /* JADX INFO: renamed from: E0 */
        private BrightnessFragment m99577E0(BrightnessFragment brightnessFragment) {
            BrightnessFragment_MembersInjector.m107446b(brightnessFragment, (Preferences) this.f105248a.f105326d.get());
            BrightnessFragment_MembersInjector.m107445a(brightnessFragment, this.f105248a.m99840k1());
            return brightnessFragment;
        }

        /* JADX INFO: renamed from: E1 */
        private RemoveRaffle m99578E1() {
            return new RemoveRaffle(this.f105250c.m99507w1());
        }

        /* JADX INFO: renamed from: F0 */
        private ColorIdFragment m99579F0(ColorIdFragment colorIdFragment) {
            ColorIdFragment_MembersInjector.m107591a(colorIdFragment, (ColorPicker) this.f105250c.f105186U.get());
            ColorIdFragment_MembersInjector.m107592b(colorIdFragment, this.f105248a.m99840k1());
            return colorIdFragment;
        }

        /* JADX INFO: renamed from: F1 */
        private SavedRaffles m99580F1() {
            return new SavedRaffles((Preferences) this.f105248a.f105326d.get());
        }

        /* JADX INFO: renamed from: G0 */
        private ColorWheelFragment m99581G0(ColorWheelFragment colorWheelFragment) {
            ColorWheelFragment_MembersInjector.m107617c(colorWheelFragment, (Preferences) this.f105248a.f105326d.get());
            ColorWheelFragment_MembersInjector.m107616b(colorWheelFragment, this.f105248a.m99840k1());
            ColorWheelFragment_MembersInjector.m107615a(colorWheelFragment, (ColorPicker) this.f105250c.f105186U.get());
            return colorWheelFragment;
        }

        /* JADX INFO: renamed from: G1 */
        private SendFeedbackUseCase m99582G1() {
            return new SendFeedbackUseCase((Api) this.f105248a.f105302I.get(), (AnalyticsImpl) this.f105248a.f105294A.get(), this.f105250c.f105187a);
        }

        /* JADX INFO: renamed from: H0 */
        private ColorsFragment m99583H0(ColorsFragment colorsFragment) {
            ColorsFragment_MembersInjector.m107643b(colorsFragment, this.f105248a.m99840k1());
            ColorsFragment_MembersInjector.m107642a(colorsFragment, (ColorPreferences) this.f105248a.f105314U.get());
            ColorsFragment_MembersInjector.m107645d(colorsFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            ColorsFragment_MembersInjector.m107644c(colorsFragment, (Preferences) this.f105248a.f105326d.get());
            return colorsFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: H1 */
        public ShortcutManagerController m99584H1() {
            return new ShortcutManagerController(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105248a.f105320a), (FilesManager) this.f105248a.f105330f.get());
        }

        /* JADX INFO: renamed from: I0 */
        private ColorsPagerFragment m99585I0(ColorsPagerFragment colorsPagerFragment) {
            ColorsPagerFragment_MembersInjector.m107653c(colorsPagerFragment, (Preferences) this.f105248a.f105326d.get());
            ColorsPagerFragment_MembersInjector.m107652b(colorsPagerFragment, this.f105248a.m99840k1());
            ColorsPagerFragment_MembersInjector.m107651a(colorsPagerFragment, (ColorPicker) this.f105250c.f105186U.get());
            return colorsPagerFragment;
        }

        /* JADX INFO: renamed from: I1 */
        private StoreListItems m99586I1() {
            return new StoreListItems((Preferences) this.f105248a.f105326d.get(), this.f105248a.m99824f2(), (DirectoriesManager) this.f105248a.f105328e.get(), (RegionManagerImpl) this.f105248a.f105343p.get(), (PurchasesChecker) this.f105248a.f105345r.get(), (QuestionLinksImpl) this.f105248a.f105319Z.get());
        }

        /* JADX INFO: renamed from: J0 */
        private ComparingFragment m99587J0(ComparingFragment comparingFragment) {
            ComparingFragment_MembersInjector.m107826c(comparingFragment, (LanguageStorage) this.f105248a.f105295B.get());
            ComparingFragment_MembersInjector.m107825b(comparingFragment, (ComparingViewModel.Factory) this.f105265r.get());
            ComparingFragment_MembersInjector.m107824a(comparingFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            return comparingFragment;
        }

        /* JADX INFO: renamed from: J1 */
        private TranslationPresenter m99588J1() {
            return new TranslationPresenter((TTS) this.f105248a.f105307N.get(), (TranslationManager) this.f105250c.f105194h.get(), (Router) this.f105250c.f105191e.get(), (Preferences) this.f105248a.f105326d.get());
        }

        /* JADX INFO: renamed from: K0 */
        private ConfirmationFragment m99589K0(ConfirmationFragment confirmationFragment) {
            ConfirmationFragment_MembersInjector.m100212b(confirmationFragment, new EmailClientLauncher());
            ConfirmationFragment_MembersInjector.m100213c(confirmationFragment, this.f105248a.m99837j2());
            ConfirmationFragment_MembersInjector.m100211a(confirmationFragment, this.f105248a.m99803Y1());
            return confirmationFragment;
        }

        /* JADX INFO: renamed from: K1 */
        private UpdatesPagerAdapter m99590K1() {
            return new UpdatesPagerAdapter(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105248a.f105320a), (RegionManagerImpl) this.f105248a.f105343p.get(), (UpdatesPrefs) this.f105248a.f105315V.get(), (Router) this.f105250c.f105191e.get(), (Preferences) this.f105248a.f105326d.get());
        }

        /* JADX INFO: renamed from: L0 */
        private DictionaryFragment m99591L0(DictionaryFragment dictionaryFragment) {
            DictionaryFragment_MembersInjector.m102141t(dictionaryFragment, (TTS) this.f105248a.f105307N.get());
            DictionaryFragment_MembersInjector.m102134m(dictionaryFragment, m99576D1());
            DictionaryFragment_MembersInjector.m102128g(dictionaryFragment, (DirectoriesManager) this.f105248a.f105328e.get());
            DictionaryFragment_MembersInjector.m102131j(dictionaryFragment, (DictionaryMvpPresenter) this.f105250c.f105185T.get());
            DictionaryFragment_MembersInjector.m102122a(dictionaryFragment, this.f105250c.m99417E1());
            DictionaryFragment_MembersInjector.m102137p(dictionaryFragment, this.f105248a.m99791U1());
            DictionaryFragment_MembersInjector.m102143v(dictionaryFragment, this.f105248a.m99845l2());
            DictionaryFragment_MembersInjector.m102139r(dictionaryFragment, this.f105248a.m99812b2());
            DictionaryFragment_MembersInjector.m102127f(dictionaryFragment, this.f105248a.m99854o1());
            DictionaryFragment_MembersInjector.m102130i(dictionaryFragment, (Preferences) this.f105248a.f105326d.get());
            DictionaryFragment_MembersInjector.m102125d(dictionaryFragment, this.f105248a.m99826g1());
            DictionaryFragment_MembersInjector.m102138q(dictionaryFragment, this.f105248a.m99794V1());
            DictionaryFragment_MembersInjector.m102133l(dictionaryFragment, this.f105248a.m99770N1());
            DictionaryFragment_MembersInjector.m102123b(dictionaryFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            DictionaryFragment_MembersInjector.m102124c(dictionaryFragment, this.f105248a.m99823f1());
            DictionaryFragment_MembersInjector.m102142u(dictionaryFragment, this.f105248a.m99841k2());
            DictionaryFragment_MembersInjector.m102135n(dictionaryFragment, (RecommendationsRepository) this.f105248a.f105310Q.get());
            DictionaryFragment_MembersInjector.m102129h(dictionaryFragment, this.f105248a.m99767M1());
            DictionaryFragment_MembersInjector.m102132k(dictionaryFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            DictionaryFragment_MembersInjector.m102126e(dictionaryFragment, this.f105248a.m99840k1());
            DictionaryFragment_MembersInjector.m102136o(dictionaryFragment, (Router) this.f105250c.f105191e.get());
            DictionaryFragment_MembersInjector.m102140s(dictionaryFragment, this.f105250c.m99411C1());
            return dictionaryFragment;
        }

        /* JADX INFO: renamed from: M0 */
        private DictionarySettingsFragment m99592M0(DictionarySettingsFragment dictionarySettingsFragment) {
            DictionarySettingsFragment_MembersInjector.m102431d(dictionarySettingsFragment, this.f105248a.m99845l2());
            DictionarySettingsFragment_MembersInjector.m102429b(dictionarySettingsFragment, (LanguageStorage) this.f105248a.f105295B.get());
            DictionarySettingsFragment_MembersInjector.m102428a(dictionarySettingsFragment, (DictionarySettingsManager) this.f105250c.f105184S.get());
            DictionarySettingsFragment_MembersInjector.m102430c(dictionarySettingsFragment, this.f105250c.m99411C1());
            return dictionarySettingsFragment;
        }

        /* JADX INFO: renamed from: N0 */
        private ExportChoiceDialog m99593N0(ExportChoiceDialog exportChoiceDialog) {
            ExportChoiceDialog_MembersInjector.m102362c(exportChoiceDialog, (PurchasesChecker) this.f105248a.f105345r.get());
            ExportChoiceDialog_MembersInjector.m102363d(exportChoiceDialog, (Router) this.f105250c.f105191e.get());
            ExportChoiceDialog_MembersInjector.m102360a(exportChoiceDialog, this.f105248a.m99823f1());
            ExportChoiceDialog_MembersInjector.m102361b(exportChoiceDialog, (Preferences) this.f105248a.f105326d.get());
            ExportChoiceDialog_MembersInjector.m102364e(exportChoiceDialog, (ExportChoiceViewModel.Factory) this.f105254g.get());
            return exportChoiceDialog;
        }

        /* JADX INFO: renamed from: O0 */
        private ExportDialog m99594O0(ExportDialog exportDialog) {
            ExportDialog_MembersInjector.m102224j(exportDialog, this.f105248a.m99791U1());
            ExportDialog_MembersInjector.m102218d(exportDialog, this.f105248a.m99854o1());
            ExportDialog_MembersInjector.m102219e(exportDialog, (Preferences) this.f105248a.f105326d.get());
            ExportDialog_MembersInjector.m102215a(exportDialog, this.f105248a.m99823f1());
            ExportDialog_MembersInjector.m102221g(exportDialog, this.f105248a.m99770N1());
            ExportDialog_MembersInjector.m102223i(exportDialog, this.f105248a.m99788T1());
            ExportDialog_MembersInjector.m102216b(exportDialog, m99637s0());
            ExportDialog_MembersInjector.m102220f(exportDialog, (PurchasesChecker) this.f105248a.f105345r.get());
            ExportDialog_MembersInjector.m102225k(exportDialog, this.f105248a.m99841k2());
            ExportDialog_MembersInjector.m102222h(exportDialog, (Router) this.f105250c.f105191e.get());
            ExportDialog_MembersInjector.m102217c(exportDialog, (CoroutineScope) this.f105248a.f105324c.get());
            return exportDialog;
        }

        /* JADX INFO: renamed from: P0 */
        private FontPickerFragment m99595P0(FontPickerFragment fontPickerFragment) {
            FontPickerFragment_MembersInjector.m107688c(fontPickerFragment, (Preferences) this.f105248a.f105326d.get());
            FontPickerFragment_MembersInjector.m107687b(fontPickerFragment, this.f105250c.m99452V0());
            FontPickerFragment_MembersInjector.m107686a(fontPickerFragment, (DirectoriesManager) this.f105248a.f105328e.get());
            return fontPickerFragment;
        }

        /* JADX INFO: renamed from: Q0 */
        private FontsFragment m99596Q0(FontsFragment fontsFragment) {
            FontsFragment_MembersInjector.m107712a(fontsFragment, (Preferences) this.f105248a.f105326d.get());
            return fontsFragment;
        }

        /* JADX INFO: renamed from: R0 */
        private GoogleWordTranslationFragment m99597R0(GoogleWordTranslationFragment googleWordTranslationFragment) {
            GoogleWordTranslationFragment_MembersInjector.m110323c(googleWordTranslationFragment, this.f105250c.m99452V0());
            GoogleWordTranslationFragment_MembersInjector.m110324d(googleWordTranslationFragment, (Preferences) this.f105248a.f105326d.get());
            GoogleWordTranslationFragment_MembersInjector.m110321a(googleWordTranslationFragment, this.f105248a.m99840k1());
            GoogleWordTranslationFragment_MembersInjector.m110322b(googleWordTranslationFragment, (GoogleWordAdaptersProvider.Factory) this.f105266s.get());
            return googleWordTranslationFragment;
        }

        /* JADX INFO: renamed from: S0 */
        private HomeFragment m99598S0(HomeFragment homeFragment) {
            HomeFragment_MembersInjector.m103045e(homeFragment, (Preferences) this.f105248a.f105326d.get());
            HomeFragment_MembersInjector.m103051k(homeFragment, (Router) this.f105250c.f105191e.get());
            HomeFragment_MembersInjector.m103050j(homeFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            HomeFragment_MembersInjector.m103042b(homeFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            HomeFragment_MembersInjector.m103046f(homeFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            HomeFragment_MembersInjector.m103049i(homeFragment, (RegionManagerImpl) this.f105248a.f105343p.get());
            HomeFragment_MembersInjector.m103047g(homeFragment, m99574C1());
            HomeFragment_MembersInjector.m103041a(homeFragment, (HomeAdapter) this.f105255h.get());
            HomeFragment_MembersInjector.m103044d(homeFragment, (HomeViewModel.Factory) this.f105256i.get());
            HomeFragment_MembersInjector.m103053m(homeFragment, (UpdatesManager) this.f105250c.f105193g.get());
            HomeFragment_MembersInjector.m103052l(homeFragment, this.f105248a.m99833i2());
            HomeFragment_MembersInjector.m103048h(homeFragment, (ReadingTimeRepository) this.f105248a.f105304K.get());
            HomeFragment_MembersInjector.m103043c(homeFragment, this.f105248a.f105349v);
            return homeFragment;
        }

        /* JADX INFO: renamed from: T0 */
        private InterfaceSettingsFragment m99599T0(InterfaceSettingsFragment interfaceSettingsFragment) {
            InterfaceSettingsFragment_MembersInjector.m107525c(interfaceSettingsFragment, (Preferences) this.f105248a.f105326d.get());
            InterfaceSettingsFragment_MembersInjector.m107529g(interfaceSettingsFragment, this.f105250c.m99515z0());
            InterfaceSettingsFragment_MembersInjector.m107526d(interfaceSettingsFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            InterfaceSettingsFragment_MembersInjector.m107528f(interfaceSettingsFragment, (Router) this.f105250c.f105191e.get());
            InterfaceSettingsFragment_MembersInjector.m107524b(interfaceSettingsFragment, (LanguageStorage) this.f105248a.f105295B.get());
            InterfaceSettingsFragment_MembersInjector.m107527e(interfaceSettingsFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            InterfaceSettingsFragment_MembersInjector.m107523a(interfaceSettingsFragment, this.f105250c.m99515z0());
            return interfaceSettingsFragment;
        }

        /* JADX INFO: renamed from: U0 */
        private LanguagePickerFragment m99600U0(LanguagePickerFragment languagePickerFragment) {
            LanguagePickerFragment_MembersInjector.m107289a(languagePickerFragment, (LanguageStorage) this.f105248a.f105295B.get());
            LanguagePickerFragment_MembersInjector.m107290b(languagePickerFragment, (Preferences) this.f105248a.f105326d.get());
            return languagePickerFragment;
        }

        /* JADX INFO: renamed from: V0 */
        private LoginFragment m99601V0(LoginFragment loginFragment) {
            LoginFragment_MembersInjector.m100256d(loginFragment, this.f105248a.m99824f2());
            LoginFragment_MembersInjector.m100254b(loginFragment, (NetworkManager) this.f105248a.f105339l.get());
            LoginFragment_MembersInjector.m100255c(loginFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            LoginFragment_MembersInjector.m100253a(loginFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            LoginFragment_MembersInjector.m100257e(loginFragment, (LoginViewModel.Factory) this.f105252e.get());
            return loginFragment;
        }

        /* JADX INFO: renamed from: W0 */
        private OfflineLoaderDialog m99602W0(OfflineLoaderDialog offlineLoaderDialog) {
            OfflineLoaderDialog_MembersInjector.m104362i(offlineLoaderDialog, this.f105250c.m99455X0());
            OfflineLoaderDialog_MembersInjector.m104367n(offlineLoaderDialog, (Preferences) this.f105248a.f105326d.get());
            OfflineLoaderDialog_MembersInjector.m104369p(offlineLoaderDialog, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            OfflineLoaderDialog_MembersInjector.m104373t(offlineLoaderDialog, this.f105248a.m99812b2());
            OfflineLoaderDialog_MembersInjector.m104356c(offlineLoaderDialog, this.f105248a.m99854o1());
            OfflineLoaderDialog_MembersInjector.m104368o(offlineLoaderDialog, (PurchasesChecker) this.f105248a.f105345r.get());
            OfflineLoaderDialog_MembersInjector.m104370q(offlineLoaderDialog, (Router) this.f105250c.f105191e.get());
            OfflineLoaderDialog_MembersInjector.m104374u(offlineLoaderDialog, this.f105248a.m99824f2());
            OfflineLoaderDialog_MembersInjector.m104363j(offlineLoaderDialog, (NetworkManager) this.f105248a.f105339l.get());
            OfflineLoaderDialog_MembersInjector.m104361h(offlineLoaderDialog, (FilesManager) this.f105248a.f105330f.get());
            OfflineLoaderDialog_MembersInjector.m104357d(offlineLoaderDialog, (DirectoriesManager) this.f105248a.f105328e.get());
            OfflineLoaderDialog_MembersInjector.m104364k(offlineLoaderDialog, this.f105248a.m99752H1());
            OfflineLoaderDialog_MembersInjector.m104375v(offlineLoaderDialog, (TextTranslationRepository) this.f105248a.f105346s.get());
            OfflineLoaderDialog_MembersInjector.m104365l(offlineLoaderDialog, this.f105248a.m99758J1());
            OfflineLoaderDialog_MembersInjector.m104355b(offlineLoaderDialog, (CoroutineScope) this.f105248a.f105324c.get());
            OfflineLoaderDialog_MembersInjector.m104378y(offlineLoaderDialog, (WorkManager) this.f105248a.f105335h0.get());
            OfflineLoaderDialog_MembersInjector.m104359f(offlineLoaderDialog, (EpubReaderUIState.Factory) this.f105250c.f105200n.get());
            OfflineLoaderDialog_MembersInjector.m104377x(offlineLoaderDialog, (TxtReaderUIState.Factory) this.f105250c.f105197k.get());
            OfflineLoaderDialog_MembersInjector.m104372s(offlineLoaderDialog, (SbReaderUIState.Factory) this.f105250c.f105195i.get());
            OfflineLoaderDialog_MembersInjector.m104371r(offlineLoaderDialog, (Sb2ReaderUIState.Factory) this.f105250c.f105196j.get());
            OfflineLoaderDialog_MembersInjector.m104366m(offlineLoaderDialog, (OldFb2ReaderUIState.Factory) this.f105250c.f105198l.get());
            OfflineLoaderDialog_MembersInjector.m104360g(offlineLoaderDialog, (Fb2ReaderUIState.Factory) this.f105250c.f105199m.get());
            OfflineLoaderDialog_MembersInjector.m104354a(offlineLoaderDialog, (AnalyticsImpl) this.f105248a.f105294A.get());
            OfflineLoaderDialog_MembersInjector.m104358e(offlineLoaderDialog, (EncrDataImpl) this.f105248a.f105340m.get());
            OfflineLoaderDialog_MembersInjector.m104376w(offlineLoaderDialog, (TranslatorApiProvider) this.f105248a.f105352y.get());
            return offlineLoaderDialog;
        }

        /* JADX INFO: renamed from: X0 */
        private OldLanguagePickerFragment m99603X0(OldLanguagePickerFragment oldLanguagePickerFragment) {
            OldLanguagePickerFragment_MembersInjector.m107312a(oldLanguagePickerFragment, (LanguageStorage) this.f105248a.f105295B.get());
            OldLanguagePickerFragment_MembersInjector.m107313b(oldLanguagePickerFragment, (Preferences) this.f105248a.f105326d.get());
            return oldLanguagePickerFragment;
        }

        /* JADX INFO: renamed from: Y0 */
        private OldOnboardingFragment m99604Y0(OldOnboardingFragment oldOnboardingFragment) {
            OldOnboardingFragment_MembersInjector.m103315c(oldOnboardingFragment, (LanguageStorage) this.f105248a.f105295B.get());
            OldOnboardingFragment_MembersInjector.m103316d(oldOnboardingFragment, (Preferences) this.f105248a.f105326d.get());
            OldOnboardingFragment_MembersInjector.m103313a(oldOnboardingFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            OldOnboardingFragment_MembersInjector.m103319g(oldOnboardingFragment, (Router) this.f105250c.f105191e.get());
            OldOnboardingFragment_MembersInjector.m103317e(oldOnboardingFragment, (RegionManager) this.f105248a.f105343p.get());
            OldOnboardingFragment_MembersInjector.m103314b(oldOnboardingFragment, (OnboardingViewModel.Factory) this.f105257j.get());
            OldOnboardingFragment_MembersInjector.m103318f(oldOnboardingFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            return oldOnboardingFragment;
        }

        /* JADX INFO: renamed from: Z0 */
        private OxfordTranslatorFragment m99605Z0(OxfordTranslatorFragment oxfordTranslatorFragment) {
            OxfordTranslatorFragment_MembersInjector.m110359a(oxfordTranslatorFragment, this.f105248a.m99840k1());
            OxfordTranslatorFragment_MembersInjector.m110362d(oxfordTranslatorFragment, (Preferences) this.f105248a.f105326d.get());
            OxfordTranslatorFragment_MembersInjector.m110360b(oxfordTranslatorFragment, (OxfordAdaptersProvider.Factory) this.f105267t.get());
            OxfordTranslatorFragment_MembersInjector.m110361c(oxfordTranslatorFragment, this.f105250c.m99452V0());
            return oxfordTranslatorFragment;
        }

        /* JADX INFO: renamed from: a1 */
        private PageModeFragment m99606a1(PageModeFragment pageModeFragment) {
            PageModeFragment_MembersInjector.m106661a(pageModeFragment, (Preferences) this.f105248a.f105326d.get());
            return pageModeFragment;
        }

        /* JADX INFO: renamed from: b1 */
        private PronunciationFragment m99607b1(PronunciationFragment pronunciationFragment) {
            PronunciationFragment_MembersInjector.m107345d(pronunciationFragment, (TTS) this.f105248a.f105307N.get());
            PronunciationFragment_MembersInjector.m107343b(pronunciationFragment, (Router) this.f105250c.f105191e.get());
            PronunciationFragment_MembersInjector.m107344c(pronunciationFragment, (SettingsAdapter) this.f105259l.get());
            PronunciationFragment_MembersInjector.m107342a(pronunciationFragment, (PronunciationSettingsViewModel.Factory) this.f105262o.get());
            return pronunciationFragment;
        }

        /* JADX INFO: renamed from: c1 */
        private QuickSettingsFragment m99608c1(QuickSettingsFragment quickSettingsFragment) {
            QuickSettingsFragment_MembersInjector.m106685b(quickSettingsFragment, (Ads) this.f105248a.f105331f0.get());
            QuickSettingsFragment_MembersInjector.m106692i(quickSettingsFragment, (RemoteConfig) this.f105248a.f105299F.get());
            QuickSettingsFragment_MembersInjector.m106686c(quickSettingsFragment, (Analytics) this.f105248a.f105294A.get());
            QuickSettingsFragment_MembersInjector.m106689f(quickSettingsFragment, (LanguageStorage) this.f105248a.f105295B.get());
            QuickSettingsFragment_MembersInjector.m106694k(quickSettingsFragment, (VideoAdsManager) this.f105250c.f105177L.get());
            QuickSettingsFragment_MembersInjector.m106690g(quickSettingsFragment, (Preferences) this.f105248a.f105326d.get());
            QuickSettingsFragment_MembersInjector.m106688e(quickSettingsFragment, (FilesManager) this.f105248a.f105330f.get());
            QuickSettingsFragment_MembersInjector.m106687d(quickSettingsFragment, this.f105248a.m99840k1());
            QuickSettingsFragment_MembersInjector.m106693j(quickSettingsFragment, (Router) this.f105250c.f105191e.get());
            QuickSettingsFragment_MembersInjector.m106684a(quickSettingsFragment, (SettingsAdapter) this.f105259l.get());
            QuickSettingsFragment_MembersInjector.m106691h(quickSettingsFragment, (QuestionLinksImpl) this.f105248a.f105319Z.get());
            return quickSettingsFragment;
        }

        /* JADX INFO: renamed from: d1 */
        private ReaderBackClickFragment m99609d1(ReaderBackClickFragment readerBackClickFragment) {
            ReaderBackClickFragment_MembersInjector.m105194d(readerBackClickFragment, (Router) this.f105250c.f105191e.get());
            ReaderBackClickFragment_MembersInjector.m105191a(readerBackClickFragment, this.f105248a.m99840k1());
            ReaderBackClickFragment_MembersInjector.m105193c(readerBackClickFragment, (Preferences) this.f105248a.f105326d.get());
            ReaderBackClickFragment_MembersInjector.m105192b(readerBackClickFragment, (FilesManager) this.f105248a.f105330f.get());
            return readerBackClickFragment;
        }

        /* JADX INFO: renamed from: e1 */
        private RegistrationFragment m99610e1(RegistrationFragment registrationFragment) {
            RegistrationFragment_MembersInjector.m100288c(registrationFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            RegistrationFragment_MembersInjector.m100290e(registrationFragment, this.f105248a.m99824f2());
            RegistrationFragment_MembersInjector.m100287b(registrationFragment, (NetworkManager) this.f105248a.f105339l.get());
            RegistrationFragment_MembersInjector.m100289d(registrationFragment, (Router) this.f105250c.f105191e.get());
            RegistrationFragment_MembersInjector.m100286a(registrationFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            RegistrationFragment_MembersInjector.m100291f(registrationFragment, (RegistrationViewModel.Factory) this.f105253f.get());
            return registrationFragment;
        }

        /* JADX INFO: renamed from: f1 */
        private ReportFragment m99612f1(ReportFragment reportFragment) {
            ReportFragment_MembersInjector.m106709d(reportFragment, (CoroutineScope) this.f105248a.f105324c.get());
            ReportFragment_MembersInjector.m106706a(reportFragment, m99582G1());
            ReportFragment_MembersInjector.m106707b(reportFragment, (Preferences) this.f105248a.f105326d.get());
            ReportFragment_MembersInjector.m106708c(reportFragment, (Profile) this.f105248a.f105341n.get());
            return reportFragment;
        }

        /* JADX INFO: renamed from: g1 */
        private ReversoTranslationFragment m99614g1(ReversoTranslationFragment reversoTranslationFragment) {
            ReversoTranslationFragment_MembersInjector.m110370a(reversoTranslationFragment, this.f105248a.m99840k1());
            ReversoTranslationFragment_MembersInjector.m110372c(reversoTranslationFragment, this.f105250c.m99452V0());
            ReversoTranslationFragment_MembersInjector.m110371b(reversoTranslationFragment, (ReversoAdaptersProvider.Factory) this.f105268u.get());
            return reversoTranslationFragment;
        }

        /* JADX INFO: renamed from: h1 */
        private RewordBannerFragment m99616h1(RewordBannerFragment rewordBannerFragment) {
            RewordBannerFragment_MembersInjector.m102781b(rewordBannerFragment, (Preferences) this.f105248a.f105326d.get());
            RewordBannerFragment_MembersInjector.m102780a(rewordBannerFragment, this.f105248a.m99823f1());
            return rewordBannerFragment;
        }

        /* JADX INFO: renamed from: i1 */
        private RewordPromoDialogFragment m99618i1(RewordPromoDialogFragment rewordPromoDialogFragment) {
            RewordPromoDialogFragment_MembersInjector.m102794b(rewordPromoDialogFragment, this.f105248a.m99854o1());
            RewordPromoDialogFragment_MembersInjector.m102793a(rewordPromoDialogFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            RewordPromoDialogFragment_MembersInjector.m102795c(rewordPromoDialogFragment, (Preferences) this.f105248a.f105326d.get());
            RewordPromoDialogFragment_MembersInjector.m102796d(rewordPromoDialogFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            RewordPromoDialogFragment_MembersInjector.m102797e(rewordPromoDialogFragment, (RegionManagerImpl) this.f105248a.f105343p.get());
            return rewordPromoDialogFragment;
        }

        /* JADX INFO: renamed from: j1 */
        private SearchFragment m99620j1(SearchFragment searchFragment) {
            SearchFragment_MembersInjector.m105968b(searchFragment, this.f105248a.mo99380c());
            SearchFragment_MembersInjector.m105969c(searchFragment, this.f105248a.m99840k1());
            SearchFragment_MembersInjector.m105971e(searchFragment, (FilesManager) this.f105248a.f105330f.get());
            SearchFragment_MembersInjector.m105973g(searchFragment, (Preferences) this.f105248a.f105326d.get());
            SearchFragment_MembersInjector.m105972f(searchFragment, this.f105250c.m99452V0());
            SearchFragment_MembersInjector.m105967a(searchFragment, this.f105250c.m99515z0());
            SearchFragment_MembersInjector.m105974h(searchFragment, (Router) this.f105250c.f105191e.get());
            SearchFragment_MembersInjector.m105970d(searchFragment, (SearchViewModel.Factory) this.f105258k.get());
            return searchFragment;
        }

        /* JADX INFO: renamed from: k1 */
        private SettingsFragment m99622k1(SettingsFragment settingsFragment) {
            SettingsFragment_MembersInjector.m106743c(settingsFragment, (Preferences) this.f105248a.f105326d.get());
            SettingsFragment_MembersInjector.m106742b(settingsFragment, (LanguageStorage) this.f105248a.f105295B.get());
            SettingsFragment_MembersInjector.m106748h(settingsFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            SettingsFragment_MembersInjector.m106744d(settingsFragment, (Profile) this.f105248a.f105341n.get());
            SettingsFragment_MembersInjector.m106749i(settingsFragment, (Router) this.f105250c.f105191e.get());
            SettingsFragment_MembersInjector.m106750j(settingsFragment, (UpdatesManager) this.f105250c.f105193g.get());
            SettingsFragment_MembersInjector.m106745e(settingsFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            SettingsFragment_MembersInjector.m106751k(settingsFragment, this.f105250c.m99414D1());
            SettingsFragment_MembersInjector.m106741a(settingsFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            SettingsFragment_MembersInjector.m106747g(settingsFragment, (RegionManagerImpl) this.f105248a.f105343p.get());
            SettingsFragment_MembersInjector.m106746f(settingsFragment, (ReadingTimeRepository) this.f105248a.f105304K.get());
            return settingsFragment;
        }

        /* JADX INFO: renamed from: l1 */
        private SharingFragment m99624l1(SharingFragment sharingFragment) {
            SharingFragment_MembersInjector.m109095e(sharingFragment, (Preferences) this.f105248a.f105326d.get());
            SharingFragment_MembersInjector.m109099i(sharingFragment, this.f105248a.m99812b2());
            SharingFragment_MembersInjector.m109098h(sharingFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            SharingFragment_MembersInjector.m109097g(sharingFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            SharingFragment_MembersInjector.m109094d(sharingFragment, (EncrDataImpl) this.f105248a.f105340m.get());
            SharingFragment_MembersInjector.m109092b(sharingFragment, (Api) this.f105248a.f105302I.get());
            SharingFragment_MembersInjector.m109096f(sharingFragment, (Profile) this.f105248a.f105341n.get());
            SharingFragment_MembersInjector.m109091a(sharingFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            SharingFragment_MembersInjector.m109093c(sharingFragment, (Backends) this.f105248a.f105348u.get());
            return sharingFragment;
        }

        /* JADX INFO: renamed from: m1 */
        private SizesFragment m99626m1(SizesFragment sizesFragment) {
            SizesFragment_MembersInjector.m107556b(sizesFragment, (Preferences) this.f105248a.f105326d.get());
            SizesFragment_MembersInjector.m107555a(sizesFragment, this.f105250c.m99515z0());
            return sizesFragment;
        }

        /* JADX INFO: renamed from: n1 */
        private StoreFragment m99628n1(StoreFragment storeFragment) {
            StoreFragment_MembersInjector.m109490i(storeFragment, (RegionManagerImpl) this.f105248a.f105343p.get());
            StoreFragment_MembersInjector.m109488g(storeFragment, (Preferences) this.f105248a.f105326d.get());
            StoreFragment_MembersInjector.m109489h(storeFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            StoreFragment_MembersInjector.m109487f(storeFragment, (EncrDataImpl) this.f105248a.f105340m.get());
            StoreFragment_MembersInjector.m109482a(storeFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            StoreFragment_MembersInjector.m109491j(storeFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            StoreFragment_MembersInjector.m109492k(storeFragment, (Router) this.f105250c.f105191e.get());
            StoreFragment_MembersInjector.m109495n(storeFragment, this.f105250c.m99414D1());
            StoreFragment_MembersInjector.m109484c(storeFragment, (DirectoriesManager) this.f105248a.f105328e.get());
            StoreFragment_MembersInjector.m109483b(storeFragment, (DeviceIds) this.f105248a.f105351x.get());
            StoreFragment_MembersInjector.m109493l(storeFragment, m99586I1());
            StoreFragment_MembersInjector.m109485d(storeFragment, this.f105248a.m99866s1());
            StoreFragment_MembersInjector.m109494m(storeFragment, (DeepLinkFlow) this.f105248a.f105329e0.get());
            StoreFragment_MembersInjector.m109486e(storeFragment, this.f105248a.f105349v);
            return storeFragment;
        }

        /* JADX INFO: renamed from: o1 */
        private StoreVideoFragment m99630o1(StoreVideoFragment storeVideoFragment) {
            StoreVideoFragment_MembersInjector.m109535b(storeVideoFragment, (DeviceIds) this.f105248a.f105351x.get());
            StoreVideoFragment_MembersInjector.m109537d(storeVideoFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            StoreVideoFragment_MembersInjector.m109536c(storeVideoFragment, (DirectoriesManager) this.f105248a.f105328e.get());
            StoreVideoFragment_MembersInjector.m109534a(storeVideoFragment, (Backends) this.f105248a.f105348u.get());
            return storeVideoFragment;
        }

        /* JADX INFO: renamed from: p1 */
        private TextTranslatorFragment m99632p1(TextTranslatorFragment textTranslatorFragment) {
            TextTranslatorFragment_MembersInjector.m110402c(textTranslatorFragment, this.f105248a.m99840k1());
            TextTranslatorFragment_MembersInjector.m110403d(textTranslatorFragment, this.f105250c.m99452V0());
            TextTranslatorFragment_MembersInjector.m110400a(textTranslatorFragment, this.f105250c.m99515z0());
            TextTranslatorFragment_MembersInjector.m110406g(textTranslatorFragment, (Router) this.f105250c.f105191e.get());
            TextTranslatorFragment_MembersInjector.m110405f(textTranslatorFragment, (Preferences) this.f105248a.f105326d.get());
            TextTranslatorFragment_MembersInjector.m110404e(textTranslatorFragment, (KnownWordsRepository) this.f105248a.f105308O.get());
            TextTranslatorFragment_MembersInjector.m110401b(textTranslatorFragment, m99635r0());
            return textTranslatorFragment;
        }

        /* JADX INFO: renamed from: q0 */
        private AiContextTranslationHolderFactory m99633q0() {
            return new AiContextTranslationHolderFactory(this.f105248a.m99824f2(), (NetworkManager) this.f105248a.f105339l.get(), (RemoteConfig) this.f105248a.f105299F.get(), (UpdatesManager) this.f105250c.f105193g.get(), (EncrDataImpl) this.f105248a.f105340m.get(), (Router) this.f105250c.f105191e.get(), this.f105248a.m99840k1(), (Preferences) this.f105248a.f105326d.get());
        }

        /* JADX INFO: renamed from: q1 */
        private ThemeFragment m99634q1(ThemeFragment themeFragment) {
            ThemeFragment_MembersInjector.m107570a(themeFragment, (Preferences) this.f105248a.f105326d.get());
            return themeFragment;
        }

        /* JADX INFO: renamed from: r0 */
        private AiTextTranslationHolderFactory m99635r0() {
            return new AiTextTranslationHolderFactory(this.f105248a.m99824f2(), (NetworkManager) this.f105248a.f105339l.get(), (RemoteConfig) this.f105248a.f105299F.get(), (UpdatesManager) this.f105250c.f105193g.get(), (EncrDataImpl) this.f105248a.f105340m.get(), (Router) this.f105250c.f105191e.get(), this.f105248a.m99840k1(), (Preferences) this.f105248a.f105326d.get());
        }

        /* JADX INFO: renamed from: r1 */
        private TranslationLimitFragment m99636r1(TranslationLimitFragment translationLimitFragment) {
            TranslationLimitFragment_MembersInjector.m110105e(translationLimitFragment, (VideoAdsManager) this.f105250c.f105177L.get());
            TranslationLimitFragment_MembersInjector.m110101a(translationLimitFragment, (Preferences) this.f105248a.f105326d.get());
            TranslationLimitFragment_MembersInjector.m110104d(translationLimitFragment, (TranslateInspector) this.f105250c.f105192f.get());
            TranslationLimitFragment_MembersInjector.m110102b(translationLimitFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            TranslationLimitFragment_MembersInjector.m110103c(translationLimitFragment, (Router) this.f105250c.f105191e.get());
            return translationLimitFragment;
        }

        /* JADX INFO: renamed from: s0 */
        private AnkiExport m99637s0() {
            return new AnkiExport(this.f105248a.m99854o1(), (Preferences) this.f105248a.f105326d.get(), this.f105248a.m99823f1());
        }

        /* JADX INFO: renamed from: s1 */
        private TranslatorFragment m99638s1(TranslatorFragment translatorFragment) {
            TranslatorFragment_MembersInjector.m110772h(translatorFragment, m99588J1());
            TranslatorFragment_MembersInjector.m110771g(translatorFragment, (Preferences) this.f105248a.f105326d.get());
            TranslatorFragment_MembersInjector.m110774j(translatorFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            TranslatorFragment_MembersInjector.m110769e(translatorFragment, (LanguageStorage) this.f105248a.f105295B.get());
            TranslatorFragment_MembersInjector.m110770f(translatorFragment, this.f105248a.m99767M1());
            TranslatorFragment_MembersInjector.m110776l(translatorFragment, DoubleCheck.m143795a(this.f105250c.f105194h));
            TranslatorFragment_MembersInjector.m110777m(translatorFragment, DoubleCheck.m143795a(this.f105250c.f105180O));
            TranslatorFragment_MembersInjector.m110775k(translatorFragment, (Router) this.f105250c.f105191e.get());
            TranslatorFragment_MembersInjector.m110773i(translatorFragment, (Profile) this.f105248a.f105341n.get());
            TranslatorFragment_MembersInjector.m110766b(translatorFragment, this.f105248a.m99840k1());
            TranslatorFragment_MembersInjector.m110767c(translatorFragment, (EncrDataImpl) this.f105248a.f105340m.get());
            TranslatorFragment_MembersInjector.m110765a(translatorFragment, this.f105250c.m99515z0());
            TranslatorFragment_MembersInjector.m110768d(translatorFragment, DoubleCheck.m143795a(this.f105248a.f105297D));
            return translatorFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: t0 */
        public BookmarkItemMapper m99639t0() {
            return new BookmarkItemMapper(this.f105248a.mo99384h(), this.f105248a.m99824f2(), this.f105248a.m99854o1(), (FilesManager) this.f105248a.f105330f.get(), (BookStatisticsRepository) this.f105248a.f105334h.get(), (ReadingTimeRepository) this.f105248a.f105304K.get());
        }

        /* JADX INFO: renamed from: t1 */
        private TranslatorsFragment m99640t1(TranslatorsFragment translatorsFragment) {
            TranslatorsFragment_MembersInjector.m107791a(translatorsFragment, (TranslatorsAdapter) this.f105263p.get());
            TranslatorsFragment_MembersInjector.m107797g(translatorsFragment, (Router) this.f105250c.f105191e.get());
            TranslatorsFragment_MembersInjector.m107796f(translatorsFragment, (QuestionLinksImpl) this.f105248a.f105319Z.get());
            TranslatorsFragment_MembersInjector.m107794d(translatorsFragment, (Preferences) this.f105248a.f105326d.get());
            TranslatorsFragment_MembersInjector.m107792b(translatorsFragment, (EncrDataImpl) this.f105248a.f105340m.get());
            TranslatorsFragment_MembersInjector.m107795e(translatorsFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            TranslatorsFragment_MembersInjector.m107793c(translatorsFragment, (TranslatorsViewModel.Factory) this.f105264q.get());
            return translatorsFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u0 */
        public ExportBackupInteractor m99641u0() {
            return new ExportBackupInteractor((CoroutineScope) this.f105248a.f105324c.get(), ApplicationContextModule_ProvideContextFactory.m143782b(this.f105248a.f105320a), (UnnecessaryFilesMigration) this.f105248a.f105317X.get(), (FilesManager) this.f105248a.f105330f.get(), (DirectoriesManager) this.f105248a.f105328e.get(), (BookStatisticsRepository) this.f105248a.f105334h.get(), (KnownWordsRepository) this.f105248a.f105308O.get(), (RecommendationsRepository) this.f105248a.f105310Q.get(), (PurchasesChecker) this.f105248a.f105345r.get(), (Profile) this.f105248a.f105341n.get(), (EncrDataImpl) this.f105248a.f105340m.get(), ServerModule_ProvideJsonFactory.m102020b(), (Ads) this.f105248a.f105331f0.get());
        }

        /* JADX INFO: renamed from: u1 */
        private TutorsFragment m99642u1(TutorsFragment tutorsFragment) {
            TutorsFragment_MembersInjector.m105922a(tutorsFragment, (RemoteConfig) this.f105248a.f105299F.get());
            return tutorsFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: v0 */
        public GetTranslationsUseCase m99643v0() {
            return new GetTranslationsUseCase((TranslatorApiProvider) this.f105248a.f105352y.get(), (Preferences) this.f105248a.f105326d.get(), (AnalyticsImpl) this.f105248a.f105294A.get());
        }

        /* JADX INFO: renamed from: v1 */
        private UpdatesFragment m99644v1(UpdatesFragment updatesFragment) {
            UpdatesFragment_MembersInjector.m104154a(updatesFragment, m99590K1());
            UpdatesFragment_MembersInjector.m104159f(updatesFragment, (UpdatesManager) this.f105250c.f105193g.get());
            UpdatesFragment_MembersInjector.m104157d(updatesFragment, (UpdatesPrefs) this.f105248a.f105315V.get());
            UpdatesFragment_MembersInjector.m104156c(updatesFragment, (Preferences) this.f105248a.f105326d.get());
            UpdatesFragment_MembersInjector.m104155b(updatesFragment, (AnalyticsImpl) this.f105248a.f105294A.get());
            UpdatesFragment_MembersInjector.m104158e(updatesFragment, this.f105248a.m99833i2());
            return updatesFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: w0 */
        public ImportBackupInteractor m99645w0() {
            return new ImportBackupInteractor(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105248a.f105320a), this.f105248a.m99854o1(), (Preferences) this.f105248a.f105326d.get(), this.f105248a.mo99384h(), (DirectoriesManager) this.f105248a.f105328e.get(), (BookStatisticsRepository) this.f105248a.f105334h.get(), (KnownWordsRepository) this.f105248a.f105308O.get(), (RecommendationsRepository) this.f105248a.f105310Q.get());
        }

        /* JADX INFO: renamed from: w1 */
        private WallpapersFragment m99646w1(WallpapersFragment wallpapersFragment) {
            WallpapersFragment_MembersInjector.m107584c(wallpapersFragment, (FilesManager) this.f105248a.f105330f.get());
            WallpapersFragment_MembersInjector.m107583b(wallpapersFragment, (DirectoriesManager) this.f105248a.f105328e.get());
            WallpapersFragment_MembersInjector.m107585d(wallpapersFragment, (Preferences) this.f105248a.f105326d.get());
            WallpapersFragment_MembersInjector.m107582a(wallpapersFragment, this.f105248a.m99840k1());
            return wallpapersFragment;
        }

        /* JADX INFO: renamed from: x0 */
        private void m99647x0(Fragment fragment) {
            this.f105252e = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 0));
            this.f105253f = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 1));
            this.f105254g = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 2));
            this.f105255h = DoubleCheck.m143797c(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 3));
            this.f105256i = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 4));
            this.f105257j = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 5));
            this.f105258k = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 6));
            this.f105259l = DoubleCheck.m143797c(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 7));
            this.f105260m = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 8));
            this.f105261n = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 9));
            this.f105262o = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 10));
            this.f105263p = DoubleCheck.m143797c(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 11));
            this.f105264q = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 12));
            this.f105265r = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 13));
            this.f105266s = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 14));
            this.f105267t = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 15));
            this.f105268u = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 16));
            this.f105269v = SingleCheck.m143824a(new SwitchingProvider(this.f105248a, this.f105249b, this.f105250c, this.f105251d, 17));
        }

        /* JADX INFO: renamed from: x1 */
        private WordStatisticsDialog m99648x1(WordStatisticsDialog wordStatisticsDialog) {
            WordStatisticsDialog_MembersInjector.m100996d(wordStatisticsDialog, this.f105248a.m99854o1());
            WordStatisticsDialog_MembersInjector.m100999g(wordStatisticsDialog, (Preferences) this.f105248a.f105326d.get());
            WordStatisticsDialog_MembersInjector.m100997e(wordStatisticsDialog, (FilesManager) this.f105248a.f105330f.get());
            WordStatisticsDialog_MembersInjector.m100994b(wordStatisticsDialog, (AnalyticsImpl) this.f105248a.f105294A.get());
            WordStatisticsDialog_MembersInjector.m101002j(wordStatisticsDialog, (Router) this.f105250c.f105191e.get());
            WordStatisticsDialog_MembersInjector.m101000h(wordStatisticsDialog, (PurchasesChecker) this.f105248a.f105345r.get());
            WordStatisticsDialog_MembersInjector.m101001i(wordStatisticsDialog, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            WordStatisticsDialog_MembersInjector.m100993a(wordStatisticsDialog, this.f105250c.m99515z0());
            WordStatisticsDialog_MembersInjector.m100995c(wordStatisticsDialog, (ColorPreferences) this.f105248a.f105314U.get());
            WordStatisticsDialog_MembersInjector.m100998f(wordStatisticsDialog, (KnownWordsRepository) this.f105248a.f105308O.get());
            WordStatisticsDialog_MembersInjector.m101003k(wordStatisticsDialog, this.f105250c.f105180O);
            return wordStatisticsDialog;
        }

        /* JADX INFO: renamed from: y0 */
        private AdsOfferDialog m99649y0(AdsOfferDialog adsOfferDialog) {
            AdsOfferDialog_MembersInjector.m105017g(adsOfferDialog, (VideoAdsManager) this.f105250c.f105177L.get());
            AdsOfferDialog_MembersInjector.m105013c(adsOfferDialog, (Preferences) this.f105248a.f105326d.get());
            AdsOfferDialog_MembersInjector.m105016f(adsOfferDialog, (Router) this.f105250c.f105191e.get());
            AdsOfferDialog_MembersInjector.m105015e(adsOfferDialog, (RemoteConfig) this.f105248a.f105299F.get());
            AdsOfferDialog_MembersInjector.m105014d(adsOfferDialog, (RegionManagerImpl) this.f105248a.f105343p.get());
            AdsOfferDialog_MembersInjector.m105012b(adsOfferDialog, (AnalyticsImpl) this.f105248a.f105294A.get());
            AdsOfferDialog_MembersInjector.m105011a(adsOfferDialog, (Ads) this.f105248a.f105331f0.get());
            return adsOfferDialog;
        }

        /* JADX INFO: renamed from: y1 */
        private YandexTranslationFragment m99650y1(YandexTranslationFragment yandexTranslationFragment) {
            YandexTranslationFragment_MembersInjector.m110430a(yandexTranslationFragment, this.f105248a.m99840k1());
            YandexTranslationFragment_MembersInjector.m110431b(yandexTranslationFragment, (YandexAdaptersProvider.Factory) this.f105269v.get());
            YandexTranslationFragment_MembersInjector.m110432c(yandexTranslationFragment, this.f105250c.m99452V0());
            return yandexTranslationFragment;
        }

        /* JADX INFO: renamed from: z0 */
        private AdvancedSettingsFragment m99651z0(AdvancedSettingsFragment advancedSettingsFragment) {
            AdvancedSettingsFragment_MembersInjector.m106968k(advancedSettingsFragment, (Preferences) this.f105248a.f105326d.get());
            AdvancedSettingsFragment_MembersInjector.m106972o(advancedSettingsFragment, (Router) this.f105250c.f105191e.get());
            AdvancedSettingsFragment_MembersInjector.m106975r(advancedSettingsFragment, (TranslateInspector) this.f105250c.f105192f.get());
            AdvancedSettingsFragment_MembersInjector.m106965h(advancedSettingsFragment, (FilesManager) this.f105248a.f105330f.get());
            AdvancedSettingsFragment_MembersInjector.m106961d(advancedSettingsFragment, (DirectoriesManager) this.f105248a.f105328e.get());
            AdvancedSettingsFragment_MembersInjector.m106960c(advancedSettingsFragment, this.f105248a.m99854o1());
            AdvancedSettingsFragment_MembersInjector.m106971n(advancedSettingsFragment, (FirebaseRemoteConfig) this.f105248a.f105344q.get());
            AdvancedSettingsFragment_MembersInjector.m106973p(advancedSettingsFragment, this.f105248a.m99812b2());
            AdvancedSettingsFragment_MembersInjector.m106963f(advancedSettingsFragment, this.f105248a.m99872u1());
            AdvancedSettingsFragment_MembersInjector.m106958a(advancedSettingsFragment, this.f105250c.m99515z0());
            AdvancedSettingsFragment_MembersInjector.m106970m(advancedSettingsFragment, (RegionManagerImpl) this.f105248a.f105343p.get());
            AdvancedSettingsFragment_MembersInjector.m106969l(advancedSettingsFragment, (PurchasesChecker) this.f105248a.f105345r.get());
            AdvancedSettingsFragment_MembersInjector.m106959b(advancedSettingsFragment, (Backends) this.f105248a.f105348u.get());
            AdvancedSettingsFragment_MembersInjector.m106966i(advancedSettingsFragment, (InstalledFrom) this.f105248a.f105342o.get());
            AdvancedSettingsFragment_MembersInjector.m106967j(advancedSettingsFragment, (LanguageStorage) this.f105248a.f105295B.get());
            AdvancedSettingsFragment_MembersInjector.m106962e(advancedSettingsFragment, (EInkApi) this.f105248a.f105323b0.get());
            AdvancedSettingsFragment_MembersInjector.m106974q(advancedSettingsFragment, (SettingsAdapter) this.f105259l.get());
            AdvancedSettingsFragment_MembersInjector.m106964g(advancedSettingsFragment, (AdvancedSettingsViewModel.Factory) this.f105260m.get());
            return advancedSettingsFragment;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z1 */
        public InnovationItemMapper m99652z1() {
            return new InnovationItemMapper(this.f105248a.m99824f2(), (RegionManagerImpl) this.f105248a.f105343p.get(), (Preferences) this.f105248a.f105326d.get());
        }

        @Override // com.kursx.smartbook.settings.pronunciation.PronunciationInnerFragment_GeneratedInjector
        /* JADX INFO: renamed from: A */
        public void mo99653A(PronunciationInnerFragment pronunciationInnerFragment) {
        }

        @Override // com.kursx.smartbook.settings.QuickSettingsFragment_GeneratedInjector
        /* JADX INFO: renamed from: B */
        public void mo99654B(QuickSettingsFragment quickSettingsFragment) {
            m99608c1(quickSettingsFragment);
        }

        @Override // com.kursx.smartbook.dictionary.ExportDialog_GeneratedInjector
        /* JADX INFO: renamed from: C */
        public void mo99655C(ExportDialog exportDialog) {
            m99594O0(exportDialog);
        }

        @Override // com.kursx.smartbook.chapters.statistics.BookStatisticsDialog_GeneratedInjector
        /* JADX INFO: renamed from: D */
        public void mo99656D(BookStatisticsDialog bookStatisticsDialog) {
            m99575D0(bookStatisticsDialog);
        }

        @Override // com.kursx.smartbook.settings.language.OldLanguagePickerFragment_GeneratedInjector
        /* JADX INFO: renamed from: E */
        public void mo99657E(OldLanguagePickerFragment oldLanguagePickerFragment) {
            m99603X0(oldLanguagePickerFragment);
        }

        @Override // com.kursx.smartbook.settings.reader.colors.ColorWheelFragment_GeneratedInjector
        /* JADX INFO: renamed from: F */
        public void mo99658F(ColorWheelFragment colorWheelFragment) {
            m99581G0(colorWheelFragment);
        }

        @Override // com.kursx.smartbook.settings.translators.TranslatorsFragment_GeneratedInjector
        /* JADX INFO: renamed from: G */
        public void mo99659G(TranslatorsFragment translatorsFragment) {
            m99640t1(translatorsFragment);
        }

        @Override // com.kursx.smartbook.home.onboarding.OldOnboardingFragment_GeneratedInjector
        /* JADX INFO: renamed from: H */
        public void mo99660H(OldOnboardingFragment oldOnboardingFragment) {
            m99604Y0(oldOnboardingFragment);
        }

        @Override // com.kursx.smartbook.reader.tutors.TutorsFragment_GeneratedInjector
        /* JADX INFO: renamed from: I */
        public void mo99661I(TutorsFragment tutorsFragment) {
            m99642u1(tutorsFragment);
        }

        @Override // com.kursx.smartbook.dictionary.DictionaryFragment_GeneratedInjector
        /* JADX INFO: renamed from: J */
        public void mo99662J(DictionaryFragment dictionaryFragment) {
            m99591L0(dictionaryFragment);
        }

        @Override // com.kursx.smartbook.reader.AdsOfferDialog_GeneratedInjector
        /* JADX INFO: renamed from: K */
        public void mo99663K(AdsOfferDialog adsOfferDialog) {
            m99649y0(adsOfferDialog);
        }

        @Override // com.kursx.smartbook.settings.reader.ThemeFragment_GeneratedInjector
        /* JADX INFO: renamed from: L */
        public void mo99664L(ThemeFragment themeFragment) {
            m99634q1(themeFragment);
        }

        @Override // com.kursx.smartbook.sharing.SharingFragment_GeneratedInjector
        /* JADX INFO: renamed from: M */
        public void mo99665M(SharingFragment sharingFragment) {
            m99624l1(sharingFragment);
        }

        @Override // com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog_GeneratedInjector
        /* JADX INFO: renamed from: N */
        public void mo99666N(ExportChoiceDialog exportChoiceDialog) {
            m99593N0(exportChoiceDialog);
        }

        @Override // com.kursx.smartbook.translation.fragment.GoogleWordTranslationFragment_GeneratedInjector
        /* JADX INFO: renamed from: O */
        public void mo99667O(GoogleWordTranslationFragment googleWordTranslationFragment) {
            m99597R0(googleWordTranslationFragment);
        }

        @Override // com.kursx.smartbook.reader.ReaderBackClickFragment_GeneratedInjector
        /* JADX INFO: renamed from: P */
        public void mo99668P(ReaderBackClickFragment readerBackClickFragment) {
            m99609d1(readerBackClickFragment);
        }

        @Override // com.kursx.smartbook.translation.TranslationLimitFragment_GeneratedInjector
        /* JADX INFO: renamed from: Q */
        public void mo99669Q(TranslationLimitFragment translationLimitFragment) {
            m99636r1(translationLimitFragment);
        }

        @Override // com.kursx.smartbook.settings.pronunciation.PronunciationFragment_GeneratedInjector
        /* JADX INFO: renamed from: R */
        public void mo99670R(PronunciationFragment pronunciationFragment) {
            m99607b1(pronunciationFragment);
        }

        @Override // com.kursx.smartbook.auth.view.ConfirmationFragment_GeneratedInjector
        /* JADX INFO: renamed from: S */
        public void mo99671S(ConfirmationFragment confirmationFragment) {
            m99589K0(confirmationFragment);
        }

        @Override // com.kursx.smartbook.settings.reader.colors.ColorIdFragment_GeneratedInjector
        /* JADX INFO: renamed from: T */
        public void mo99672T(ColorIdFragment colorIdFragment) {
            m99579F0(colorIdFragment);
        }

        @Override // com.kursx.smartbook.store.StoreVideoFragment_GeneratedInjector
        /* JADX INFO: renamed from: U */
        public void mo99673U(StoreVideoFragment storeVideoFragment) {
            m99630o1(storeVideoFragment);
        }

        @Override // com.kursx.smartbook.offline.OfflineLoaderDialog_GeneratedInjector
        /* JADX INFO: renamed from: V */
        public void mo99674V(OfflineLoaderDialog offlineLoaderDialog) {
            m99602W0(offlineLoaderDialog);
        }

        @Override // com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog_GeneratedInjector
        /* JADX INFO: renamed from: W */
        public void mo99675W(WordStatisticsDialog wordStatisticsDialog) {
            m99648x1(wordStatisticsDialog);
        }

        @Override // com.kursx.smartbook.settings.translators.comparing.ComparingFragment_GeneratedInjector
        /* JADX INFO: renamed from: X */
        public void mo99676X(ComparingFragment comparingFragment) {
            m99587J0(comparingFragment);
        }

        @Override // com.kursx.smartbook.settings.PageModeFragment_GeneratedInjector
        /* JADX INFO: renamed from: Y */
        public void mo99677Y(PageModeFragment pageModeFragment) {
            m99606a1(pageModeFragment);
        }

        @Override // com.kursx.smartbook.settings.language.LanguagePickerFragment_GeneratedInjector
        /* JADX INFO: renamed from: Z */
        public void mo99678Z(LanguagePickerFragment languagePickerFragment) {
            m99600U0(languagePickerFragment);
        }

        @Override // dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories.FragmentEntryPoint
        /* JADX INFO: renamed from: a */
        public DefaultViewModelFactories.InternalFactoryFactory mo99679a() {
            return this.f105250c.mo99518a();
        }

        @Override // com.kursx.smartbook.translation.translator.TranslatorFragment_GeneratedInjector
        /* JADX INFO: renamed from: a0 */
        public void mo99680a0(TranslatorFragment translatorFragment) {
            m99638s1(translatorFragment);
        }

        @Override // com.kursx.smartbook.settings.reader.SizesFragment_GeneratedInjector
        /* JADX INFO: renamed from: b */
        public void mo99681b(SizesFragment sizesFragment) {
            m99626m1(sizesFragment);
        }

        @Override // com.kursx.smartbook.export.reword.RewordPromoDialogFragment_GeneratedInjector
        /* JADX INFO: renamed from: b0 */
        public void mo99682b0(RewordPromoDialogFragment rewordPromoDialogFragment) {
            m99618i1(rewordPromoDialogFragment);
        }

        @Override // com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment_GeneratedInjector
        /* JADX INFO: renamed from: c */
        public void mo99683c(DictionarySettingsFragment dictionarySettingsFragment) {
            m99592M0(dictionarySettingsFragment);
        }

        @Override // com.kursx.smartbook.settings.reader.fonts.FontPickerFragment_GeneratedInjector
        /* JADX INFO: renamed from: c0 */
        public void mo99684c0(FontPickerFragment fontPickerFragment) {
            m99595P0(fontPickerFragment);
        }

        @Override // com.kursx.smartbook.export.reword.RewordBannerFragment_GeneratedInjector
        /* JADX INFO: renamed from: d */
        public void mo99685d(RewordBannerFragment rewordBannerFragment) {
            m99616h1(rewordBannerFragment);
        }

        @Override // com.kursx.smartbook.store.StoreFragment_GeneratedInjector
        /* JADX INFO: renamed from: d0 */
        public void mo99686d0(StoreFragment storeFragment) {
            m99628n1(storeFragment);
        }

        @Override // com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment_GeneratedInjector
        /* JADX INFO: renamed from: e */
        public void mo99687e(AdvancedSettingsFragment advancedSettingsFragment) {
            m99651z0(advancedSettingsFragment);
        }

        @Override // com.kursx.smartbook.news.UpdatesFragment_GeneratedInjector
        /* JADX INFO: renamed from: e0 */
        public void mo99688e0(UpdatesFragment updatesFragment) {
            m99644v1(updatesFragment);
        }

        @Override // com.kursx.smartbook.home.HomeFragment_GeneratedInjector
        /* JADX INFO: renamed from: f */
        public void mo99689f(HomeFragment homeFragment) {
            m99598S0(homeFragment);
        }

        @Override // com.kursx.smartbook.settings.reader.BrightnessFragment_GeneratedInjector
        /* JADX INFO: renamed from: g */
        public void mo99690g(BrightnessFragment brightnessFragment) {
            m99577E0(brightnessFragment);
        }

        @Override // com.kursx.smartbook.settings.reader.colors.ColorsPagerFragment_GeneratedInjector
        /* JADX INFO: renamed from: h */
        public void mo99691h(ColorsPagerFragment colorsPagerFragment) {
            m99585I0(colorsPagerFragment);
        }

        @Override // com.kursx.smartbook.settings.booksettings.BookSettingsFragment_GeneratedInjector
        /* JADX INFO: renamed from: i */
        public void mo99692i(BookSettingsFragment bookSettingsFragment) {
            m99573C0(bookSettingsFragment);
        }

        @Override // com.kursx.smartbook.auth.view.RegistrationFragment_GeneratedInjector
        /* JADX INFO: renamed from: j */
        public void mo99693j(RegistrationFragment registrationFragment) {
            m99610e1(registrationFragment);
        }

        @Override // com.kursx.smartbook.translation.fragment.ReversoTranslationFragment_GeneratedInjector
        /* JADX INFO: renamed from: k */
        public void mo99694k(ReversoTranslationFragment reversoTranslationFragment) {
            m99614g1(reversoTranslationFragment);
        }

        @Override // com.kursx.smartbook.translation.fragment.AiTranslatorFragment_GeneratedInjector
        /* JADX INFO: renamed from: l */
        public void mo99695l(AiTranslatorFragment aiTranslatorFragment) {
            m99569A0(aiTranslatorFragment);
        }

        @Override // com.kursx.smartbook.imports.BookImportsDialog_GeneratedInjector
        /* JADX INFO: renamed from: m */
        public void mo99696m(BookImportsDialog bookImportsDialog) {
            m99571B0(bookImportsDialog);
        }

        @Override // com.kursx.smartbook.translation.fragment.TextTranslatorFragment_GeneratedInjector
        /* JADX INFO: renamed from: n */
        public void mo99697n(TextTranslatorFragment textTranslatorFragment) {
            m99632p1(textTranslatorFragment);
        }

        @Override // com.kursx.smartbook.settings.pronunciation.PronunciationOuterFragment_GeneratedInjector
        /* JADX INFO: renamed from: o */
        public void mo99698o(PronunciationOuterFragment pronunciationOuterFragment) {
        }

        @Override // com.kursx.smartbook.auth.view.LoginFragment_GeneratedInjector
        /* JADX INFO: renamed from: p */
        public void mo99699p(LoginFragment loginFragment) {
            m99601V0(loginFragment);
        }

        @Override // dagger.hilt.android.internal.managers.ViewComponentManager.ViewWithFragmentComponentBuilderEntryPoint
        /* JADX INFO: renamed from: q */
        public ViewWithFragmentComponentBuilder mo99700q() {
            return new ViewWithFragmentCBuilder(this.f105248a, this.f105249b, this.f105250c, this.f105251d);
        }

        @Override // com.kursx.smartbook.settings.reader.InterfaceSettingsFragment_GeneratedInjector
        /* JADX INFO: renamed from: r */
        public void mo99701r(InterfaceSettingsFragment interfaceSettingsFragment) {
            m99599T0(interfaceSettingsFragment);
        }

        @Override // com.kursx.smartbook.translation.fragment.YandexTranslationFragment_GeneratedInjector
        /* JADX INFO: renamed from: s */
        public void mo99702s(YandexTranslationFragment yandexTranslationFragment) {
            m99650y1(yandexTranslationFragment);
        }

        @Override // com.kursx.smartbook.translation.fragment.OxfordTranslatorFragment_GeneratedInjector
        /* JADX INFO: renamed from: t */
        public void mo99703t(OxfordTranslatorFragment oxfordTranslatorFragment) {
            m99605Z0(oxfordTranslatorFragment);
        }

        @Override // com.kursx.smartbook.settings.reader.fonts.FontsFragment_GeneratedInjector
        /* JADX INFO: renamed from: u */
        public void mo99704u(FontsFragment fontsFragment) {
            m99596Q0(fontsFragment);
        }

        @Override // com.kursx.smartbook.settings.reader.colors.ColorsFragment_GeneratedInjector
        /* JADX INFO: renamed from: v */
        public void mo99705v(ColorsFragment colorsFragment) {
            m99583H0(colorsFragment);
        }

        @Override // com.kursx.smartbook.search.SearchFragment_GeneratedInjector
        /* JADX INFO: renamed from: w */
        public void mo99706w(SearchFragment searchFragment) {
            m99620j1(searchFragment);
        }

        @Override // com.kursx.smartbook.settings.ReportFragment_GeneratedInjector
        /* JADX INFO: renamed from: x */
        public void mo99707x(ReportFragment reportFragment) {
            m99612f1(reportFragment);
        }

        @Override // com.kursx.smartbook.settings.reader.WallpapersFragment_GeneratedInjector
        /* JADX INFO: renamed from: y */
        public void mo99708y(WallpapersFragment wallpapersFragment) {
            m99646w1(wallpapersFragment);
        }

        @Override // com.kursx.smartbook.settings.SettingsFragment_GeneratedInjector
        /* JADX INFO: renamed from: z */
        public void mo99709z(SettingsFragment settingsFragment) {
            m99622k1(settingsFragment);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class ServiceCBuilder implements SmartBook_HiltComponents.ServiceC.Builder {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105290a;

        /* JADX INFO: renamed from: b */
        private android.app.Service f105291b;

        private ServiceCBuilder(SingletonCImpl singletonCImpl) {
            this.f105290a = singletonCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartBook_HiltComponents.ServiceC build() {
            Preconditions.m143816a(this.f105291b, android.app.Service.class);
            return new ServiceCImpl(this.f105290a, this.f105291b);
        }

        @Override // dagger.hilt.android.internal.builders.ServiceComponentBuilder
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ServiceCBuilder mo99726a(android.app.Service service) {
            this.f105291b = (android.app.Service) Preconditions.m143817b(service);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class ServiceCImpl extends SmartBook_HiltComponents.ServiceC {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105292a;

        /* JADX INFO: renamed from: b */
        private final ServiceCImpl f105293b;

        private ServiceCImpl(SingletonCImpl singletonCImpl, android.app.Service service) {
            this.f105293b = this;
            this.f105292a = singletonCImpl;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class SingletonCImpl extends SmartBook_HiltComponents.SingletonC {

        /* JADX INFO: renamed from: A */
        private Provider f105294A;

        /* JADX INFO: renamed from: B */
        private Provider f105295B;

        /* JADX INFO: renamed from: C */
        private Provider f105296C;

        /* JADX INFO: renamed from: D */
        private Provider f105297D;

        /* JADX INFO: renamed from: E */
        private Provider f105298E;

        /* JADX INFO: renamed from: F */
        private Provider f105299F;

        /* JADX INFO: renamed from: G */
        private Provider f105300G;

        /* JADX INFO: renamed from: H */
        private Provider f105301H;

        /* JADX INFO: renamed from: I */
        private Provider f105302I;

        /* JADX INFO: renamed from: J */
        private Provider f105303J;

        /* JADX INFO: renamed from: K */
        private Provider f105304K;

        /* JADX INFO: renamed from: L */
        private Provider f105305L;

        /* JADX INFO: renamed from: M */
        private Provider f105306M;

        /* JADX INFO: renamed from: N */
        private Provider f105307N;

        /* JADX INFO: renamed from: O */
        private Provider f105308O;

        /* JADX INFO: renamed from: P */
        private Provider f105309P;

        /* JADX INFO: renamed from: Q */
        private Provider f105310Q;

        /* JADX INFO: renamed from: R */
        private Provider f105311R;

        /* JADX INFO: renamed from: S */
        private Provider f105312S;

        /* JADX INFO: renamed from: T */
        private Provider f105313T;

        /* JADX INFO: renamed from: U */
        private Provider f105314U;

        /* JADX INFO: renamed from: V */
        private Provider f105315V;

        /* JADX INFO: renamed from: W */
        private Provider f105316W;

        /* JADX INFO: renamed from: X */
        private Provider f105317X;

        /* JADX INFO: renamed from: Y */
        private Provider f105318Y;

        /* JADX INFO: renamed from: Z */
        private Provider f105319Z;

        /* JADX INFO: renamed from: a */
        private final ApplicationContextModule f105320a;

        /* JADX INFO: renamed from: a0 */
        private Provider f105321a0;

        /* JADX INFO: renamed from: b */
        private final SingletonCImpl f105322b;

        /* JADX INFO: renamed from: b0 */
        private Provider f105323b0;

        /* JADX INFO: renamed from: c */
        private Provider f105324c;

        /* JADX INFO: renamed from: c0 */
        private Provider f105325c0;

        /* JADX INFO: renamed from: d */
        private Provider f105326d;

        /* JADX INFO: renamed from: d0 */
        private Provider f105327d0;

        /* JADX INFO: renamed from: e */
        private Provider f105328e;

        /* JADX INFO: renamed from: e0 */
        private Provider f105329e0;

        /* JADX INFO: renamed from: f */
        private Provider f105330f;

        /* JADX INFO: renamed from: f0 */
        private Provider f105331f0;

        /* JADX INFO: renamed from: g */
        private Provider f105332g;

        /* JADX INFO: renamed from: g0 */
        private Provider f105333g0;

        /* JADX INFO: renamed from: h */
        private Provider f105334h;

        /* JADX INFO: renamed from: h0 */
        private Provider f105335h0;

        /* JADX INFO: renamed from: i */
        private Provider f105336i;

        /* JADX INFO: renamed from: j */
        private Provider f105337j;

        /* JADX INFO: renamed from: k */
        private Provider f105338k;

        /* JADX INFO: renamed from: l */
        private Provider f105339l;

        /* JADX INFO: renamed from: m */
        private Provider f105340m;

        /* JADX INFO: renamed from: n */
        private Provider f105341n;

        /* JADX INFO: renamed from: o */
        private Provider f105342o;

        /* JADX INFO: renamed from: p */
        private Provider f105343p;

        /* JADX INFO: renamed from: q */
        private Provider f105344q;

        /* JADX INFO: renamed from: r */
        private Provider f105345r;

        /* JADX INFO: renamed from: s */
        private Provider f105346s;

        /* JADX INFO: renamed from: t */
        private Provider f105347t;

        /* JADX INFO: renamed from: u */
        private Provider f105348u;

        /* JADX INFO: renamed from: v */
        private Provider f105349v;

        /* JADX INFO: renamed from: w */
        private Provider f105350w;

        /* JADX INFO: renamed from: x */
        private Provider f105351x;

        /* JADX INFO: renamed from: y */
        private Provider f105352y;

        /* JADX INFO: renamed from: z */
        private Provider f105353z;

        /* JADX INFO: loaded from: classes.dex */
        private static final class SwitchingProvider<T> implements Provider<T> {

            /* JADX INFO: renamed from: a */
            private final SingletonCImpl f105354a;

            /* JADX INFO: renamed from: b */
            private final int f105355b;

            SwitchingProvider(SingletonCImpl singletonCImpl, int i3) {
                this.f105354a = singletonCImpl;
                this.f105355b = i3;
            }

            @Override // javax.inject.Provider
            public Object get() {
                switch (this.f105355b) {
                    case 0:
                        return new DBHelper(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (CoroutineScope) this.f105354a.f105324c.get(), this.f105354a.f105328e, this.f105354a.f105330f, (Preferences) this.f105354a.f105326d.get(), this.f105354a.f105332g, this.f105354a.f105334h, this.f105354a.f105336i, this.f105354a.f105337j);
                    case 1:
                        return CoroutinesDispatchersModule_ProvidesCoroutineScopeFactory.m101901b(CoroutinesDispatchersModule_ProvidesDefaultDispatcherFactory.m101903b());
                    case 2:
                        return ApplicationModule_ProvideDirectoriesManagerFactory.m101885b((Preferences) this.f105354a.f105326d.get(), ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case 3:
                        return ApplicationModule_ProvidePreferencesFactory.m101889b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case 4:
                        return new FilesManager((DirectoriesManager) this.f105354a.f105328e.get());
                    case 5:
                        return new Migration99(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (Preferences) this.f105354a.f105326d.get(), (FilesManager) this.f105354a.f105330f.get());
                    case 6:
                        return new BookStatisticsRepository(this.f105354a.mo99382e());
                    case 7:
                        return DBModule_ProvideOfflineTranslationDaoFactory.m101960b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case 8:
                        return DBModule_ProvideRecommendationsDaoFactory.m101968b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case 9:
                        return new TextTranslationWorker_AssistedFactory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.SingletonCImpl.SwitchingProvider.1
                            @Override // androidx.hilt.work.WorkerAssistedFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public TextTranslationWorker mo31278a(Context context, WorkerParameters workerParameters) {
                                return new TextTranslationWorker(context, workerParameters, SwitchingProvider.this.f105354a.m99821e2(), (TextTranslationRepository) SwitchingProvider.this.f105354a.f105346s.get(), SwitchingProvider.this.f105354a.mo99380c(), (Preferences) SwitchingProvider.this.f105354a.f105326d.get(), (PurchasesChecker) SwitchingProvider.this.f105354a.f105345r.get(), (EncrDataImpl) SwitchingProvider.this.f105354a.f105340m.get(), (NetworkManager) SwitchingProvider.this.f105354a.f105339l.get(), SwitchingProvider.this.f105354a.m99812b2(), SwitchingProvider.this.f105354a.m99758J1(), SwitchingProvider.this.f105354a.mo99384h(), SwitchingProvider.this.f105354a.m99824f2(), SwitchingProvider.this.f105354a.m99761K1(), SwitchingProvider.this.f105354a.m99832i1(), SwitchingProvider.this.f105354a.m99857p1(), SwitchingProvider.this.f105354a.m99836j1(), SwitchingProvider.this.f105354a.m99764L1(), (CoroutineScope) SwitchingProvider.this.f105354a.f105324c.get());
                            }
                        };
                    case 10:
                        return new NetworkManager(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (CoroutineScope) this.f105354a.f105324c.get());
                    case 11:
                        return new EncrDataImpl(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case 12:
                        return new PurchasesCheckerImpl((CoroutineScope) this.f105354a.f105324c.get(), ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (EncrDataImpl) this.f105354a.f105340m.get(), (Profile) this.f105354a.f105341n.get(), (Preferences) this.f105354a.f105326d.get(), (RegionManagerImpl) this.f105354a.f105343p.get(), (FirebaseRemoteConfig) this.f105354a.f105344q.get());
                    case 13:
                        return new Profile((EncrDataImpl) this.f105354a.f105340m.get(), ServerModule_ProvideJsonFactory.m102020b());
                    case 14:
                        return new RegionManagerImpl(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (Preferences) this.f105354a.f105326d.get(), (InstalledFrom) this.f105354a.f105342o.get());
                    case 15:
                        return ApplicationModule_ProvideInstalledFromFactory.m101887b();
                    case 16:
                        return new FirebaseRemoteConfig(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (InstalledFrom) this.f105354a.f105342o.get());
                    case 17:
                        return DBModule_ProvideTextTranslationRepositoryFactory.m101980b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case 18:
                        return new Backends((FirebaseRemoteConfig) this.f105354a.f105344q.get(), (Preferences) this.f105354a.f105326d.get(), (RegionManagerImpl) this.f105354a.f105343p.get(), this.f105354a.f105347t);
                    case 19:
                        return ServerModule_ProvideOkHttpClientBuilderFactory.m102022b();
                    case 20:
                        return new TranslatorApiProvider((FirebaseRemoteConfig) this.f105354a.f105344q.get(), (Backends) this.f105354a.f105348u.get(), this.f105354a.m99740D1(), this.f105354a.f105347t);
                    case 21:
                        return ApplicationModule.f108372a.m101877g(this.f105354a.m99837j2());
                    case 22:
                        return new FirebaseToken();
                    case 23:
                        return new DeviceIdsImpl(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (CoroutineScope) this.f105354a.f105324c.get(), (Preferences) this.f105354a.f105326d.get());
                    case 24:
                        return new AnalyticsImpl(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (CoroutineScope) this.f105354a.f105324c.get(), (Preferences) this.f105354a.f105326d.get(), (FirebaseRemoteConfig) this.f105354a.f105344q.get(), (PurchasesChecker) this.f105354a.f105345r.get(), this.f105354a.m99767M1(), (InstalledFrom) this.f105354a.f105342o.get());
                    case 25:
                        return new ReWordApi(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (Preferences) this.f105354a.f105326d.get());
                    case 26:
                        return new LanguageStorage(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (AnalyticsImpl) this.f105354a.f105294A.get());
                    case 27:
                        return new WordTranslationWorker_AssistedFactory() { // from class: com.kursx.smartbook.DaggerSmartBook_HiltComponents_SingletonC.SingletonCImpl.SwitchingProvider.2
                            @Override // androidx.hilt.work.WorkerAssistedFactory
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public WordTranslationWorker mo31278a(Context context, WorkerParameters workerParameters) {
                                return new WordTranslationWorker(context, workerParameters, SwitchingProvider.this.f105354a.m99812b2(), SwitchingProvider.this.f105354a.m99758J1(), SwitchingProvider.this.f105354a.mo99384h(), SwitchingProvider.this.f105354a.m99824f2(), (FirebaseRemoteConfig) SwitchingProvider.this.f105354a.f105344q.get(), SwitchingProvider.this.f105354a.m99752H1(), (GoogleWordTranslator) SwitchingProvider.this.f105354a.f105297D.get(), SwitchingProvider.this.f105354a.m99785S1(), (CoroutineScope) SwitchingProvider.this.f105354a.f105324c.get(), (FilesManager) SwitchingProvider.this.f105354a.f105330f.get(), SwitchingProvider.this.f105354a.m99854o1(), ServerModule_ProvideJsonFactory.m102020b());
                            }
                        };
                    case Service.MONITORING_FIELD_NUMBER /* 28 */:
                        return new GoogleWordTranslator((CoroutineScope) this.f105354a.f105324c.get(), (TranslatorApiProvider) this.f105354a.f105352y.get(), (FirebaseRemoteConfig) this.f105354a.f105344q.get(), (NetworkManager) this.f105354a.f105339l.get(), this.f105354a.m99884y1(), this.f105354a.m99812b2(), this.f105354a.m99758J1(), (AnalyticsImpl) this.f105354a.f105294A.get(), (EncrDataImpl) this.f105354a.f105340m.get());
                    case 29:
                        return new AppDataLoader((CoroutineScope) this.f105354a.f105324c.get(), this.f105354a.m99854o1(), this.f105354a.f105326d, this.f105354a.f105299F, this.f105354a.f105301H, this.f105354a.f105303J, this.f105354a.f105305L, this.f105354a.f105348u, this.f105354a.f105294A, this.f105354a.f105306M, this.f105354a.f105304K, this.f105354a.f105346s, this.f105354a.f105307N, this.f105354a.f105351x, this.f105354a.f105308O, this.f105354a.f105310Q, this.f105354a.f105311R, this.f105354a.f105345r, this.f105354a.f105340m, this.f105354a.f105312S, this.f105354a.f105328e, this.f105354a.f105341n, (InstalledFrom) this.f105354a.f105342o.get());
                    case 30:
                        return ApplicationModule_ProvideRemoteConfigFactory.m101891b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                        return new RefreshUserUseCaseImpl(this.f105354a.f105300G, (Profile) this.f105354a.f105341n.get());
                    case 32:
                        return ServerModule_ProvideAuthApiFactory.m102008b((FirebaseRemoteConfig) this.f105354a.f105344q.get(), this.f105354a.m99740D1(), (OkHttpClient.Builder) this.f105354a.f105347t.get(), ServerModule_ProvideJsonFactory.m102020b());
                    case 33:
                        return new RefreshPaymentTokensUseCas(this.f105354a.f105302I, (Preferences) this.f105354a.f105326d.get(), (AnalyticsImpl) this.f105354a.f105294A.get());
                    case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                        return ServerModule_ProvideApiFactory.m102006b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (FirebaseRemoteConfig) this.f105354a.f105344q.get(), this.f105354a.m99740D1(), (Preferences) this.f105354a.f105326d.get(), (OkHttpClient.Builder) this.f105354a.f105347t.get());
                    case C24020c9.f164483J /* 35 */:
                        return new SynchronizeReadingTimeUseCaseImpl((Api) this.f105354a.f105302I.get(), (ReadingTimeRepository) this.f105354a.f105304K.get(), (AnalyticsImpl) this.f105354a.f105294A.get(), (DirectoriesManager) this.f105354a.f105328e.get(), (InstalledFrom) this.f105354a.f105342o.get(), (String) this.f105354a.f105349v.get(), (CoroutineScope) this.f105354a.f105324c.get());
                    case 36:
                        return DBModule_ProvideReadingTimeRepositoryFactory.m101966b(this.f105354a.m99797W1(), this.f105354a.m99773O1(), (BookStatisticsRepository) this.f105354a.f105334h.get(), (Preferences) this.f105354a.f105326d.get());
                    case 37:
                        return new FontsReceiverImpl((DirectoriesManager) this.f105354a.f105328e.get(), (CoroutineScope) this.f105354a.f105324c.get(), (FirebaseRemoteConfig) this.f105354a.f105344q.get(), (TranslatorApiProvider) this.f105354a.f105352y.get());
                    case C24020c9.f164484K /* 38 */:
                        return new TTS(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (Preferences) this.f105354a.f105326d.get());
                    case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                        return DBModule_ProvideKnownWordsRepositoryFactory.m101952b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case 40:
                        return new RecommendationsRepositoryImpl((CoroutineScope) this.f105354a.f105324c.get(), (RecommendationsDao) this.f105354a.f105337j.get(), (Preferences) this.f105354a.f105326d.get(), this.f105354a.m99841k2(), (PurchasesChecker) this.f105354a.f105345r.get(), this.f105354a.m99743E1());
                    case 41:
                        return new StaticWordSelector((CoroutineScope) this.f105354a.f105324c.get(), this.f105354a.m99845l2());
                    case 42:
                        return new WordsRepositoryImpl(this.f105354a.m99845l2(), this.f105354a.m99841k2(), (Preferences) this.f105354a.f105326d.get(), this.f105354a.m99840k1(), ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (CoroutineScope) this.f105354a.f105324c.get());
                    case 43:
                        return new SendPaymentsUseCase((Preferences) this.f105354a.f105326d.get(), this.f105354a.f105300G, (Profile) this.f105354a.f105341n.get(), (AnalyticsImpl) this.f105354a.f105294A.get());
                    case 44:
                        return new Migrations((CoroutineScope) this.f105354a.f105324c.get(), ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (Preferences) this.f105354a.f105326d.get(), this.f105354a.f105314U, this.f105354a.f105344q, this.f105354a.f105328e, this.f105354a.f105340m, this.f105354a.f105315V, this.f105354a.f105316W, this.f105354a.f105341n, this.f105354a.f105308O, this.f105354a.f105317X);
                    case 45:
                        return ApplicationModule_ProvideColorPreferencesFactory.m101881b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case 46:
                        return new UpdatesPrefs(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (FirebaseRemoteConfig) this.f105354a.f105344q.get(), (RegionManagerImpl) this.f105354a.f105343p.get(), this.f105354a.m99767M1(), (PurchasesChecker) this.f105354a.f105345r.get(), this.f105354a.mo99384h(), ServerModule_ProvideJsonFactory.m102020b());
                    case 47:
                        return DBModule_ProvideSqlDriverFactory.m101976b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    case 48:
                        return new UnnecessaryFilesMigration(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (DirectoriesManager) this.f105354a.f105328e.get(), this.f105354a.mo99384h(), (BookStatisticsRepository) this.f105354a.f105334h.get());
                    case 49:
                        return new KoinInitializer((CoroutineScope) this.f105354a.f105324c.get(), (EncrDataImpl) this.f105354a.f105340m.get(), DoubleCheck.m143795a(this.f105354a.f105342o), DoubleCheck.m143795a(this.f105354a.f105319Z), DoubleCheck.m143795a(this.f105354a.f105341n), DoubleCheck.m143795a(this.f105354a.f105321a0), DoubleCheck.m143795a(this.f105354a.f105326d), DoubleCheck.m143795a(this.f105354a.f105315V), DoubleCheck.m143795a(this.f105354a.f105343p), DoubleCheck.m143795a(this.f105354a.f105323b0), DoubleCheck.m143795a(this.f105354a.f105295B), DoubleCheck.m143795a(this.f105354a.f105351x), DoubleCheck.m143795a(this.f105354a.f105294A), DoubleCheck.m143795a(this.f105354a.f105345r), DoubleCheck.m143795a(this.f105354a.f105344q), DoubleCheck.m143795a(this.f105354a.f105302I));
                    case 50:
                        return new QuestionLinksImpl((RemoteConfig) this.f105354a.f105299F.get(), ServerModule_ProvideJsonFactory.m102020b());
                    case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                        return new ActivateTrialUseCaseImpl((Profile) this.f105354a.f105341n.get(), (AuthApi) this.f105354a.f105300G.get());
                    case IronSourceConstants.SET_USER_ID /* 52 */:
                        return OnyxModule_BindEInkApiFactory.m101986a(OnyxModule_BindOnyxApiFactory.m101988a());
                    case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                        return new SharedTranslationTextReceiver();
                    case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                        return new DeepLinkFlow((CoroutineScope) this.f105354a.f105324c.get());
                    case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                        return new Ads(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a), (Preferences) this.f105354a.f105326d.get(), (PurchasesChecker) this.f105354a.f105345r.get(), (FirebaseRemoteConfig) this.f105354a.f105344q.get(), (EInkApi) this.f105354a.f105323b0.get(), (Profile) this.f105354a.f105341n.get());
                    case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                        return new FileSystemStateManager((CoroutineScope) this.f105354a.f105324c.get(), (Preferences) this.f105354a.f105326d.get());
                    case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                        return WorkManagerModule_CreateFactory.m102031b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105354a.f105320a));
                    default:
                        throw new AssertionError(this.f105355b);
                }
            }
        }

        private SingletonCImpl(ApplicationContextModule applicationContextModule) {
            this.f105322b = this;
            this.f105320a = applicationContextModule;
            m99734B1(applicationContextModule);
        }

        /* JADX INFO: renamed from: A1 */
        private HiltWorkerFactory m99731A1() {
            return WorkerFactoryModule_ProvideFactoryFactory.m31280b(m99749G1());
        }

        /* JADX INFO: renamed from: B1 */
        private void m99734B1(ApplicationContextModule applicationContextModule) {
            this.f105324c = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 1));
            this.f105326d = new SwitchingProvider(this.f105322b, 3);
            this.f105328e = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 2));
            this.f105330f = new SwitchingProvider(this.f105322b, 4);
            this.f105332g = new SwitchingProvider(this.f105322b, 5);
            this.f105334h = new SwitchingProvider(this.f105322b, 6);
            this.f105336i = new SwitchingProvider(this.f105322b, 7);
            this.f105337j = new SwitchingProvider(this.f105322b, 8);
            this.f105338k = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 0));
            this.f105339l = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 10));
            this.f105340m = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 11));
            this.f105341n = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 13));
            this.f105342o = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 15));
            this.f105343p = new SwitchingProvider(this.f105322b, 14);
            this.f105344q = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 16));
            this.f105345r = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 12));
            this.f105346s = new SwitchingProvider(this.f105322b, 17);
            this.f105347t = new SwitchingProvider(this.f105322b, 19);
            this.f105348u = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 18));
            this.f105349v = new SwitchingProvider(this.f105322b, 21);
            this.f105350w = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 22));
            this.f105351x = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 23));
            this.f105352y = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 20));
            this.f105353z = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 25));
            this.f105294A = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 24));
            this.f105295B = new SwitchingProvider(this.f105322b, 26);
            this.f105296C = SingleCheck.m143824a(new SwitchingProvider(this.f105322b, 9));
            this.f105297D = new SwitchingProvider(this.f105322b, 28);
            this.f105298E = SingleCheck.m143824a(new SwitchingProvider(this.f105322b, 27));
            this.f105299F = new SwitchingProvider(this.f105322b, 30);
            this.f105300G = new SwitchingProvider(this.f105322b, 32);
            this.f105301H = new SwitchingProvider(this.f105322b, 31);
            this.f105302I = new SwitchingProvider(this.f105322b, 34);
            this.f105303J = new SwitchingProvider(this.f105322b, 33);
            this.f105304K = new SwitchingProvider(this.f105322b, 36);
            this.f105305L = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 35));
            this.f105306M = new SwitchingProvider(this.f105322b, 37);
            this.f105307N = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 38));
            this.f105308O = new SwitchingProvider(this.f105322b, 39);
            this.f105309P = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 41));
            this.f105310Q = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 40));
            this.f105311R = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 42));
            this.f105312S = new SwitchingProvider(this.f105322b, 43);
            this.f105313T = new SwitchingProvider(this.f105322b, 29);
            this.f105314U = new SwitchingProvider(this.f105322b, 45);
            this.f105315V = new SwitchingProvider(this.f105322b, 46);
            this.f105316W = new SwitchingProvider(this.f105322b, 47);
            this.f105317X = new SwitchingProvider(this.f105322b, 48);
            this.f105318Y = new SwitchingProvider(this.f105322b, 44);
            this.f105319Z = new SwitchingProvider(this.f105322b, 50);
            this.f105321a0 = new SwitchingProvider(this.f105322b, 51);
            this.f105323b0 = new SwitchingProvider(this.f105322b, 52);
            this.f105325c0 = new SwitchingProvider(this.f105322b, 49);
            this.f105327d0 = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 53));
            this.f105329e0 = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 54));
            this.f105331f0 = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 55));
            this.f105333g0 = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 56));
            this.f105335h0 = DoubleCheck.m143797c(new SwitchingProvider(this.f105322b, 57));
        }

        /* JADX INFO: renamed from: C1 */
        private SmartBook m99737C1(SmartBook smartBook) {
            SmartBook_MembersInjector.m100064g(smartBook, m99731A1());
            SmartBook_MembersInjector.m100060c(smartBook, DoubleCheck.m143795a(this.f105350w));
            SmartBook_MembersInjector.m100058a(smartBook, DoubleCheck.m143795a(this.f105313T));
            SmartBook_MembersInjector.m100063f(smartBook, DoubleCheck.m143795a(this.f105318Y));
            SmartBook_MembersInjector.m100061d(smartBook, (InstalledFrom) this.f105342o.get());
            SmartBook_MembersInjector.m100062e(smartBook, DoubleCheck.m143795a(this.f105325c0));
            SmartBook_MembersInjector.m100059b(smartBook, (CoroutineScope) this.f105324c.get());
            return smartBook;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D1 */
        public Interceptors m99740D1() {
            return new Interceptors(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a), this.f105349v, (Preferences) this.f105326d.get(), (EncrDataImpl) this.f105340m.get(), (FirebaseToken) this.f105350w.get(), (DeviceIds) this.f105351x.get(), (InstalledFrom) this.f105342o.get(), (PurchasesChecker) this.f105345r.get(), (RegionManagerImpl) this.f105343p.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E1 */
        public KnownWordsDao m99743E1() {
            return DBModule_ProvideKnownWordDaoFactory.m101950b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: F1 */
        public LoginUseCaseImpl m99746F1() {
            return new LoginUseCaseImpl((AuthApi) this.f105300G.get(), (Profile) this.f105341n.get());
        }

        /* JADX INFO: renamed from: G1 */
        private Map m99749G1() {
            return ImmutableMap.m80236r("com.kursx.smartbook.offline.TextTranslationWorker", this.f105296C, "com.kursx.smartbook.offline.WordTranslationWorker", this.f105298E);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: H1 */
        public NotTranslatableRepository m99752H1() {
            return DBModule_ProvideNotTranslatableRepositoryFactory.m101956b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: I1 */
        public NotificationDao m99755I1() {
            return DBModule_ProvideNotificationDaoFactory.m101958b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: J1 */
        public OfflineTranslationRepository m99758J1() {
            return DBModule_ProvideOfflineTranslationRepositoryFactory.m101962b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: K1 */
        public OfflineTranslationResponseUseCaseImpl m99761K1() {
            return new OfflineTranslationResponseUseCaseImpl(m99758J1(), (TextTranslationRepository) this.f105346s.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: L1 */
        public OpenRouterTextTranslator m99764L1() {
            return new OpenRouterTextTranslator(ServerModule_ProvideOpenRouterApiFactory.m102024b(), (EncrDataImpl) this.f105340m.get(), (Analytics) this.f105294A.get(), (NetworkManager) this.f105339l.get(), (Preferences) this.f105326d.get(), (PurchasesChecker) this.f105345r.get(), (TextTranslationRepository) this.f105346s.get(), (LanguageStorage) this.f105295B.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: M1 */
        public PreferredLanguageUseCase m99767M1() {
            return new PreferredLanguageUseCase(m99845l2(), m99854o1(), (Preferences) this.f105326d.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: N1 */
        public ReWordDao m99770N1() {
            return new ReWordDao(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a), (Preferences) this.f105326d.get(), (ReWordApi) this.f105353z.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: O1 */
        public ReadingTimeDao m99773O1() {
            return DBModule_ProvideReadingTimeDaoFactory.m101964b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: P1 */
        public ReceiveTopDataUseCase m99776P1() {
            return new ReceiveTopDataUseCase((Api) this.f105302I.get(), (String) this.f105349v.get(), (AnalyticsImpl) this.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Q1 */
        public RegistrationUseCaseImpl m99779Q1() {
            return new RegistrationUseCaseImpl((AuthApi) this.f105300G.get(), (Profile) this.f105341n.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: R1 */
        public ResetPasswordUseCaseImpl m99782R1() {
            return new ResetPasswordUseCaseImpl((AuthApi) this.f105300G.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: S1 */
        public ReversoTranslator m99785S1() {
            return new ReversoTranslator((CoroutineScope) this.f105324c.get(), (TranslatorApiProvider) this.f105352y.get(), m99758J1(), m99812b2(), (LanguageStorage) this.f105295B.get(), (NetworkManager) this.f105339l.get(), m99824f2(), m99752H1(), (PurchasesChecker) this.f105345r.get(), (EncrDataImpl) this.f105340m.get(), (Preferences) this.f105326d.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: T1 */
        public SBWordsDao m99788T1() {
            return DBModule_ProvideSBEnDaoFactory.m101972b((DBHelper) this.f105338k.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: U1 */
        public SDSynchronization m99791U1() {
            return new SDSynchronization(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a), (Preferences) this.f105326d.get(), m99794V1(), m99788T1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: V1 */
        public SDWordsDao m99794V1() {
            return new SDWordsDao(m99851n1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: W1 */
        public SQLiteDatabase m99797W1() {
            return DBModule_ProvideSQLiteDatabaseFactory.m101974b((DBHelper) this.f105338k.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: X1 */
        public Sb2BookDownloaderImpl m99800X1() {
            return new Sb2BookDownloaderImpl((Api) this.f105302I.get(), (Preferences) this.f105326d.get(), (DirectoriesManager) this.f105328e.get(), (AnalyticsImpl) this.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Y1 */
        public SendEmailConfirmationUseCaseImpl m99803Y1() {
            return new SendEmailConfirmationUseCaseImpl((AuthApi) this.f105300G.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Z1 */
        public SendPaymentTokenUseCase m99806Z1() {
            return new SendPaymentTokenUseCase((Api) this.f105302I.get(), this.f105349v, (AnalyticsImpl) this.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a2 */
        public SendTimeStatisticsToGooglePlayUseCase m99809a2() {
            return new SendTimeStatisticsToGooglePlayUseCase((ReadingTimeRepository) this.f105304K.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b2 */
        public Server m99812b2() {
            return ServerModule_ProvideServerFactory.m102026b(m99815c2());
        }

        /* JADX INFO: renamed from: c2 */
        private ServerImpl m99815c2() {
            return new ServerImpl(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a), m99824f2(), (NetworkManager) this.f105339l.get(), (Preferences) this.f105326d.get(), (Backends) this.f105348u.get(), (TranslatorApiProvider) this.f105352y.get(), (AnalyticsImpl) this.f105294A.get(), (FirebaseRemoteConfig) this.f105344q.get(), (PurchasesChecker) this.f105345r.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d2 */
        public ShitStub m99818d2() {
            return new ShitStub((Preferences) this.f105326d.get(), (NetworkManager) this.f105339l.get(), m99837j2(), (BookStatisticsRepository) this.f105334h.get(), m99854o1(), (ReadingTimeRepository) this.f105304K.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e2 */
        public SingleShotTranslator m99821e2() {
            return new SingleShotTranslator(m99887z1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f1 */
        public AnkiApi m99823f1() {
            return new AnkiApi(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a), m99824f2(), (Preferences) this.f105326d.get(), (Profile) this.f105341n.get(), (FirebaseRemoteConfig) this.f105344q.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f2 */
        public StringResourceImpl m99824f2() {
            return new StringResourceImpl(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g1 */
        public AnkiCardsDao m99826g1() {
            return new AnkiCardsDao(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a), m99823f1(), (Preferences) this.f105326d.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g2 */
        public ThumbnailDrawerImpl m99827g2() {
            return new ThumbnailDrawerImpl((FilesManager) this.f105330f.get(), (Backends) this.f105348u.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h1 */
        public BookLoadedInformerUseCase m99829h1() {
            return new BookLoadedInformerUseCase((Api) this.f105302I.get(), (CoroutineScope) this.f105324c.get(), (AnalyticsImpl) this.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h2 */
        public TxtBookUploaderImpl m99830h2() {
            return new TxtBookUploaderImpl((DirectoriesManager) this.f105328e.get(), (FilesManager) this.f105330f.get(), (Api) this.f105302I.get(), (AnalyticsImpl) this.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i1 */
        public ChatGptTextTranslator m99832i1() {
            return new ChatGptTextTranslator(ServerModule_ProvideChatGptApiFactory.m102010b(), (EncrDataImpl) this.f105340m.get(), (Analytics) this.f105294A.get(), (NetworkManager) this.f105339l.get(), (Preferences) this.f105326d.get(), (PurchasesChecker) this.f105345r.get(), (TextTranslationRepository) this.f105346s.get(), (LanguageStorage) this.f105295B.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i2 */
        public UpdateAppUseCaseImpl m99833i2() {
            return new UpdateAppUseCaseImpl((RemoteConfig) this.f105299F.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j1 */
        public ClaudeTextTranslator m99836j1() {
            return new ClaudeTextTranslator(ServerModule_ProvideClaudeApiFactory.m102012b(), (EncrDataImpl) this.f105340m.get(), (Analytics) this.f105294A.get(), (NetworkManager) this.f105339l.get(), (Preferences) this.f105326d.get(), (PurchasesChecker) this.f105345r.get(), (TextTranslationRepository) this.f105346s.get(), (LanguageStorage) this.f105295B.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j2 */
        public UserEmailProvider m99837j2() {
            return new UserEmailProvider((Profile) this.f105341n.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k1 */
        public Colors m99840k1() {
            return new Colors((Preferences) this.f105326d.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k2 */
        public WordSelector m99841k2() {
            return DBModule_ProvideWordSelectorFactory.m101982b((StaticWordSelector) this.f105309P.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l1 */
        public CommonRouter m99844l1() {
            return ApplicationModule_ProvideCommonRouterFactory.m101883b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: l2 */
        public WordsDao m99845l2() {
            return DBModule_ProvideEnDaoFactory.m101946b((Preferences) this.f105326d.get(), (DBHelper) this.f105338k.get(), m99826g1(), m99794V1(), m99770N1(), m99791U1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: m1 */
        public ConfirmEmailUseCaseImpl m99848m1() {
            return new ConfirmEmailUseCaseImpl((AuthApi) this.f105300G.get(), (Profile) this.f105341n.get(), (Preferences) this.f105326d.get());
        }

        /* JADX INFO: renamed from: n1 */
        private ContentResolver m99851n1() {
            return AndroidModule_ProvideContentResolverFactory.m101869b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: o1 */
        public DatabaseHelper m99854o1() {
            return DBModule_ProvideHelperFactory.m101948b((DBHelper) this.f105338k.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: p1 */
        public DeeplTextTranslator m99857p1() {
            return new DeeplTextTranslator(ServerModule_ProvideDeeplApiFactory.m102014b(), ServerModule_ProvideDeeplApiFreeFactory.m102016b(), (EncrDataImpl) this.f105340m.get(), (Analytics) this.f105294A.get(), (NetworkManager) this.f105339l.get(), (Preferences) this.f105326d.get(), (PurchasesChecker) this.f105345r.get(), (TextTranslationRepository) this.f105346s.get(), (LanguageStorage) this.f105295B.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q1 */
        public DividingDao m99860q1() {
            return DBModule_ProvideDividingDaoFactory.m101940b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: renamed from: r1 */
        private DividingRepository m99863r1() {
            return new DividingRepository((CoroutineScope) this.f105324c.get(), m99860q1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: s1 */
        public DownloadVideosImpl m99866s1() {
            return new DownloadVideosImpl((TranslatorApiProvider) this.f105352y.get(), (DirectoriesManager) this.f105328e.get(), (FirebaseRemoteConfig) this.f105344q.get(), (AnalyticsImpl) this.f105294A.get(), (QuestionLinksImpl) this.f105319Z.get());
        }

        /* JADX INFO: renamed from: t1 */
        private EmphasisDao m99869t1() {
            return DBModule_ProvideEmphasisDaoFactory.m101942b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u1 */
        public EmphasisM m99872u1() {
            return DBModule_ProvideEmphasisFactory.m101944b(m99875v1());
        }

        /* JADX INFO: renamed from: v1 */
        private EmphasisManager m99875v1() {
            return new EmphasisManager((Api) this.f105302I.get(), (AnalyticsImpl) this.f105294A.get(), (FilesManager) this.f105330f.get(), m99854o1(), (Preferences) this.f105326d.get(), m99878w1(), m99863r1());
        }

        /* JADX INFO: renamed from: w1 */
        private EmphasisRepository m99878w1() {
            return new EmphasisRepository((CoroutineScope) this.f105324c.get(), m99869t1());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: x1 */
        public GoogleAuthUseCaseImpl m99881x1() {
            return new GoogleAuthUseCaseImpl((AuthApi) this.f105300G.get(), (Profile) this.f105341n.get(), (Preferences) this.f105326d.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y1 */
        public GoogleJsonTranslationReceiverImpl m99884y1() {
            return new GoogleJsonTranslationReceiverImpl(ServerModule_ProvideGoogleBrowserApiFactory.m102018b(), (NetworkManager) this.f105339l.get(), (EncrDataImpl) this.f105340m.get());
        }

        /* JADX INFO: renamed from: z1 */
        private GoogleTextTranslator m99887z1() {
            return new GoogleTextTranslator((NetworkManager) this.f105339l.get(), m99884y1(), (PurchasesChecker) this.f105345r.get(), (TextTranslationRepository) this.f105346s.get());
        }

        @Override // dagger.hilt.android.internal.managers.ServiceComponentManager.ServiceComponentBuilderEntryPoint
        /* JADX INFO: renamed from: a */
        public ServiceComponentBuilder mo99888a() {
            return new ServiceCBuilder(this.f105322b);
        }

        @Override // com.kursx.smartbook.SmartBook_GeneratedInjector
        /* JADX INFO: renamed from: b */
        public void mo99889b(SmartBook smartBook) {
            m99737C1(smartBook);
        }

        @Override // com.kursx.smartbook.ContentProvider.ContentProviderEntryPoint
        /* JADX INFO: renamed from: c */
        public BookmarksDao mo99380c() {
            return DBModule_ProvideBookmarksDaoFactory.m101936b((DBHelper) this.f105338k.get());
        }

        @Override // com.kursx.smartbook.ContentProvider.ContentProviderEntryPoint
        /* JADX INFO: renamed from: d */
        public FilesManager mo99381d() {
            return (FilesManager) this.f105330f.get();
        }

        @Override // com.kursx.smartbook.ContentProvider.ContentProviderEntryPoint
        /* JADX INFO: renamed from: e */
        public BookStatisticsDao mo99382e() {
            return DBModule_ProvideBookStatisticsDaoFactory.m101934b(ApplicationContextModule_ProvideContextFactory.m143782b(this.f105320a));
        }

        @Override // dagger.hilt.android.flags.FragmentGetContextFix.FragmentGetContextFixEntryPoint
        /* JADX INFO: renamed from: f */
        public Set mo99890f() {
            return ImmutableSet.m80298A();
        }

        @Override // com.kursx.smartbook.ContentProvider.ContentProviderEntryPoint
        /* JADX INFO: renamed from: g */
        public StringResource mo99383g() {
            return m99824f2();
        }

        @Override // com.kursx.smartbook.ContentProvider.ContentProviderEntryPoint
        /* JADX INFO: renamed from: h */
        public BooksDao mo99384h() {
            return DBModule_ProvideBooksDaoFactory.m101938b((DBHelper) this.f105338k.get());
        }

        @Override // dagger.hilt.android.internal.managers.ActivityRetainedComponentManager.ActivityRetainedComponentBuilderEntryPoint
        /* JADX INFO: renamed from: i */
        public ActivityRetainedComponentBuilder mo99891i() {
            return new ActivityRetainedCBuilder(this.f105322b);
        }
    }

    private static final class ViewCBuilder implements SmartBook_HiltComponents.ViewC.Builder {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105358a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105359b;

        /* JADX INFO: renamed from: c */
        private final ActivityCImpl f105360c;

        /* JADX INFO: renamed from: d */
        private View f105361d;

        private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
            this.f105358a = singletonCImpl;
            this.f105359b = activityRetainedCImpl;
            this.f105360c = activityCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartBook_HiltComponents.ViewC build() {
            Preconditions.m143816a(this.f105361d, View.class);
            return new ViewCImpl(this.f105358a, this.f105359b, this.f105360c, this.f105361d);
        }

        @Override // dagger.hilt.android.internal.builders.ViewComponentBuilder
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ViewCBuilder mo99895a(View view) {
            this.f105361d = (View) Preconditions.m143817b(view);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class ViewCImpl extends SmartBook_HiltComponents.ViewC {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105362a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105363b;

        /* JADX INFO: renamed from: c */
        private final ActivityCImpl f105364c;

        /* JADX INFO: renamed from: d */
        private final ViewCImpl f105365d;

        private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, View view) {
            this.f105365d = this;
            this.f105362a = singletonCImpl;
            this.f105363b = activityRetainedCImpl;
            this.f105364c = activityCImpl;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    private static final class ViewModelCBuilder implements SmartBook_HiltComponents.ViewModelC.Builder {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105366a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105367b;

        /* JADX INFO: renamed from: c */
        private SavedStateHandle f105368c;

        /* JADX INFO: renamed from: d */
        private ViewModelLifecycle f105369d;

        private ViewModelCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl) {
            this.f105366a = singletonCImpl;
            this.f105367b = activityRetainedCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public SmartBook_HiltComponents.ViewModelC build() {
            Preconditions.m143816a(this.f105368c, SavedStateHandle.class);
            Preconditions.m143816a(this.f105369d, ViewModelLifecycle.class);
            return new ViewModelCImpl(this.f105366a, this.f105367b, this.f105368c, this.f105369d);
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public ViewModelCBuilder mo99898a(SavedStateHandle savedStateHandle) {
            this.f105368c = (SavedStateHandle) Preconditions.m143817b(savedStateHandle);
            return this;
        }

        @Override // dagger.hilt.android.internal.builders.ViewModelComponentBuilder
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public ViewModelCBuilder mo99899b(ViewModelLifecycle viewModelLifecycle) {
            this.f105369d = (ViewModelLifecycle) Preconditions.m143817b(viewModelLifecycle);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes5.dex */
    private static final class ViewModelCImpl extends SmartBook_HiltComponents.ViewModelC {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105370a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105371b;

        /* JADX INFO: renamed from: c */
        private final ViewModelCImpl f105372c;

        /* JADX INFO: renamed from: d */
        private Provider f105373d;

        @IdentifierNameString
        private static final class LazyClassKeyProvider {

            /* JADX INFO: renamed from: a */
            static String f105374a = "com.kursx.smartbook.home.raffle.DeepLinkViewModel";
        }

        /* JADX INFO: loaded from: classes7.dex */
        private static final class SwitchingProvider<T> implements Provider<T> {

            /* JADX INFO: renamed from: a */
            private final SingletonCImpl f105375a;

            /* JADX INFO: renamed from: b */
            private final ActivityRetainedCImpl f105376b;

            /* JADX INFO: renamed from: c */
            private final ViewModelCImpl f105377c;

            /* JADX INFO: renamed from: d */
            private final int f105378d;

            SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ViewModelCImpl viewModelCImpl, int i3) {
                this.f105375a = singletonCImpl;
                this.f105376b = activityRetainedCImpl;
                this.f105377c = viewModelCImpl;
                this.f105378d = i3;
            }

            @Override // javax.inject.Provider
            public Object get() {
                if (this.f105378d == 0) {
                    return new DeepLinkViewModel(this.f105377c.m99906f());
                }
                throw new AssertionError(this.f105378d);
            }
        }

        private ViewModelCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandle, ViewModelLifecycle viewModelLifecycle) {
            this.f105372c = this;
            this.f105370a = singletonCImpl;
            this.f105371b = activityRetainedCImpl;
            m99904d(savedStateHandle, viewModelLifecycle);
        }

        /* JADX INFO: renamed from: d */
        private void m99904d(SavedStateHandle savedStateHandle, ViewModelLifecycle viewModelLifecycle) {
            this.f105373d = new SwitchingProvider(this.f105370a, this.f105371b, this.f105372c, 0);
        }

        /* JADX INFO: renamed from: e */
        private RafflesRepository m99905e() {
            return new RafflesRepository((Api) this.f105370a.f105302I.get(), (Preferences) this.f105370a.f105326d.get(), (AnalyticsImpl) this.f105370a.f105294A.get());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public ReceiveRaffles m99906f() {
            return new ReceiveRaffles((Preferences) this.f105370a.f105326d.get(), m99905e(), this.f105370a.f105349v);
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        /* JADX INFO: renamed from: a */
        public Map mo99907a() {
            return LazyClassKeyMap.m143803a(ImmutableMap.m80235q(LazyClassKeyProvider.f105374a, this.f105373d));
        }

        @Override // dagger.hilt.android.internal.lifecycle.HiltViewModelFactory.ViewModelFactoriesEntryPoint
        /* JADX INFO: renamed from: b */
        public Map mo99908b() {
            return ImmutableMap.m80234p();
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    private static final class ViewWithFragmentCBuilder implements SmartBook_HiltComponents.ViewWithFragmentC.Builder {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105379a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105380b;

        /* JADX INFO: renamed from: c */
        private final ActivityCImpl f105381c;

        /* JADX INFO: renamed from: d */
        private final FragmentCImpl f105382d;

        /* JADX INFO: renamed from: e */
        private View f105383e;

        private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl) {
            this.f105379a = singletonCImpl;
            this.f105380b = activityRetainedCImpl;
            this.f105381c = activityCImpl;
            this.f105382d = fragmentCImpl;
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SmartBook_HiltComponents.ViewWithFragmentC build() {
            Preconditions.m143816a(this.f105383e, View.class);
            return new ViewWithFragmentCImpl(this.f105379a, this.f105380b, this.f105381c, this.f105382d, this.f105383e);
        }

        @Override // dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public ViewWithFragmentCBuilder mo99909a(View view) {
            this.f105383e = (View) Preconditions.m143817b(view);
            return this;
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    private static final class ViewWithFragmentCImpl extends SmartBook_HiltComponents.ViewWithFragmentC {

        /* JADX INFO: renamed from: a */
        private final SingletonCImpl f105384a;

        /* JADX INFO: renamed from: b */
        private final ActivityRetainedCImpl f105385b;

        /* JADX INFO: renamed from: c */
        private final ActivityCImpl f105386c;

        /* JADX INFO: renamed from: d */
        private final FragmentCImpl f105387d;

        /* JADX INFO: renamed from: e */
        private final ViewWithFragmentCImpl f105388e;

        private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl, FragmentCImpl fragmentCImpl, View view) {
            this.f105388e = this;
            this.f105384a = singletonCImpl;
            this.f105385b = activityRetainedCImpl;
            this.f105386c = activityCImpl;
            this.f105387d = fragmentCImpl;
        }
    }

    /* JADX INFO: renamed from: a */
    public static Builder m99399a() {
        return new Builder();
    }
}
