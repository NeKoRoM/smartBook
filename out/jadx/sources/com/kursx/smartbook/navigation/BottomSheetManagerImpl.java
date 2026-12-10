package com.kursx.smartbook.navigation;

import android.os.Bundle;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.os.BundleKt;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.Lifecycle;
import com.kursx.smartbook.auth.view.AuthorizationFragment;
import com.kursx.smartbook.auth.view.ConfirmationFragment;
import com.kursx.smartbook.chapters.statistics.BookStatisticsDialog;
import com.kursx.smartbook.chapters.statistics.word.WordStatisticsDialog;
import com.kursx.smartbook.dictionary.ExportDialog;
import com.kursx.smartbook.dictionary.exportchoice.ExportChoiceDialog;
import com.kursx.smartbook.dictionary.settings.DictionarySettingsFragment;
import com.kursx.smartbook.export.reword.RewordPromoDialogFragment;
import com.kursx.smartbook.known.words.BottomSheetKnownWordsFragment;
import com.kursx.smartbook.news.UpdatesFragment;
import com.kursx.smartbook.offline.OfflineLoaderDialog;
import com.kursx.smartbook.parallator.CreateChapterDialog;
import com.kursx.smartbook.reader.AdsOfferDialog;
import com.kursx.smartbook.search.SearchFragment;
import com.kursx.smartbook.settings.QuickSettingsFragment;
import com.kursx.smartbook.settings.ReportFragment;
import com.kursx.smartbook.settings.language.OldLanguagePickerFragment;
import com.kursx.smartbook.settings.pronunciation.PronunciationOuterFragment;
import com.kursx.smartbook.settings.reader.colors.ColorPickerBottomSheetFragment;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.routing.BottomSheetManager;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.sharing.SharingFragment;
import com.kursx.smartbook.store.StoreVideoFragment;
import com.kursx.smartbook.translation.TranslationLimitFragment;
import com.kursx.smartbook.trial.FaqFragment;
import com.kursx.smartbook.trial.TrialFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes14.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m150671d2 = {"Lcom/kursx/smartbook/navigation/BottomSheetManagerImpl;", "Lcom/kursx/smartbook/shared/routing/BottomSheetManager;", "<init>", "()V", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;", "type", "Landroid/os/Bundle;", "arguments", "", "a", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/shared/routing/Router$BottomSheet;Landroid/os/Bundle;)V", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class BottomSheetManagerImpl implements BottomSheetManager {
    @Override // com.kursx.smartbook.shared.routing.BottomSheetManager
    /* JADX INFO: renamed from: a */
    public void mo104118a(FragmentActivity activity, Router.BottomSheet type, Bundle arguments) {
        DialogFragment dialogFragmentM109532a;
        DialogFragment wordStatisticsDialog;
        DialogFragment quickSettingsFragment;
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(type, "type");
        if (type instanceof Router.BottomSheet.KnownWords) {
            dialogFragmentM109532a = BottomSheetKnownWordsFragment.INSTANCE.m103689a(((Router.BottomSheet.KnownWords) type).getLanguage());
        } else if (type instanceof Router.BottomSheet.ColorPicker) {
            dialogFragmentM109532a = ColorPickerBottomSheetFragment.INSTANCE.m107601a(((Router.BottomSheet.ColorPicker) type).getCom.ironsource.v8.h.W java.lang.String());
        } else if (type instanceof Router.BottomSheet.AdsOffer) {
            dialogFragmentM109532a = new AdsOfferDialog();
        } else if (type instanceof Router.BottomSheet.Reword) {
            dialogFragmentM109532a = new RewordPromoDialogFragment();
        } else if (type instanceof Router.BottomSheet.LanguagePicker) {
            dialogFragmentM109532a = new OldLanguagePickerFragment();
        } else if (type instanceof Router.BottomSheet.Authorization) {
            dialogFragmentM109532a = AuthorizationFragment.INSTANCE.m100201a(((Router.BottomSheet.Authorization) type).getRequirement());
        } else if (type instanceof Router.BottomSheet.TranslationLimit) {
            dialogFragmentM109532a = new TranslationLimitFragment();
        } else if (type instanceof Router.BottomSheet.EmailConfirmation) {
            dialogFragmentM109532a = new ConfirmationFragment();
        } else if (type instanceof Router.BottomSheet.News) {
            dialogFragmentM109532a = new UpdatesFragment();
        } else if (type instanceof Router.BottomSheet.Pronunciation) {
            dialogFragmentM109532a = new PronunciationOuterFragment();
        } else if (type instanceof Router.BottomSheet.DictionarySettings) {
            dialogFragmentM109532a = new DictionarySettingsFragment();
        } else if (type instanceof Router.BottomSheet.CreateChapter) {
            dialogFragmentM109532a = new CreateChapterDialog();
        } else if (type instanceof Router.BottomSheet.Report) {
            dialogFragmentM109532a = new ReportFragment();
        } else if (type instanceof Router.BottomSheet.Search) {
            dialogFragmentM109532a = new SearchFragment();
        } else if (type instanceof Router.BottomSheet.Sharing) {
            dialogFragmentM109532a = new SharingFragment();
        } else if (type instanceof Router.BottomSheet.Trial) {
            dialogFragmentM109532a = new TrialFragment();
        } else if (type instanceof Router.BottomSheet.FAQ) {
            dialogFragmentM109532a = new FaqFragment();
        } else {
            if (type instanceof Router.BottomSheet.BookStatistics) {
                wordStatisticsDialog = new BookStatisticsDialog();
                Router.BottomSheet.BookStatistics bookStatistics = (Router.BottomSheet.BookStatistics) type;
                wordStatisticsDialog.setArguments(BundleKt.m27422b(TuplesKt.m150704a("FILE_NAME", bookStatistics.getCom.ironsource.fc.c.b java.lang.String()), TuplesKt.m150704a("BOOK_NAME_ID", bookStatistics.getNameId())));
            } else if (type instanceof Router.BottomSheet.WordsExport) {
                wordStatisticsDialog = new ExportChoiceDialog();
                Router.BottomSheet.WordsExport wordsExport = (Router.BottomSheet.WordsExport) type;
                wordStatisticsDialog.setArguments(BundleKt.m27422b(TuplesKt.m150704a("type_arg_key", wordsExport.getType()), TuplesKt.m150704a("SETTINGS_EXTRA", wordsExport.getSettings())));
            } else {
                if (type instanceof Router.BottomSheet.Export) {
                    quickSettingsFragment = new ExportDialog();
                    quickSettingsFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("SETTINGS_EXTRA", ((Router.BottomSheet.Export) type).getSettings())));
                } else if (type instanceof Router.BottomSheet.Offline) {
                    quickSettingsFragment = new OfflineLoaderDialog();
                    quickSettingsFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("FILE_NAME", ((Router.BottomSheet.Offline) type).getCom.ironsource.fc.c.b java.lang.String())));
                } else if (type instanceof Router.BottomSheet.QuickSettings) {
                    quickSettingsFragment = new QuickSettingsFragment();
                    quickSettingsFragment.setArguments(BundleKt.m27422b(TuplesKt.m150704a("FILE_NAME", ((Router.BottomSheet.QuickSettings) type).getCom.ironsource.fc.c.b java.lang.String())));
                } else if (type instanceof Router.BottomSheet.WordStatistics) {
                    wordStatisticsDialog = new WordStatisticsDialog();
                    Router.BottomSheet.WordStatistics wordStatistics = (Router.BottomSheet.WordStatistics) type;
                    wordStatisticsDialog.setArguments(BundleKt.m27422b(TuplesKt.m150704a("FILE_NAME", wordStatistics.getCom.ironsource.fc.c.b java.lang.String()), TuplesKt.m150704a("TEXT", wordStatistics.getWord())));
                } else {
                    if (!(type instanceof Router.BottomSheet.StoreVideo)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    Router.BottomSheet.StoreVideo storeVideo = (Router.BottomSheet.StoreVideo) type;
                    dialogFragmentM109532a = StoreVideoFragment.INSTANCE.m109532a(storeVideo.getTitle(), storeVideo.getDescription(), storeVideo.getVideo());
                }
                dialogFragmentM109532a = quickSettingsFragment;
            }
            dialogFragmentM109532a = wordStatisticsDialog;
        }
        Lifecycle lifecycle = activity.getLifecycle();
        Intrinsics.m151743i(lifecycle, "<get-lifecycle>(...)");
        KotlinExtensionsKt.m108757l(lifecycle, new BottomSheetManagerImpl$showBottomSheetFragment$7$1(dialogFragmentM109532a, arguments, activity, null));
    }
}
