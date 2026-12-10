package com.kursx.smartbook.translation;

import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.Scopes;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.json.C14330zk;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.UserBackgroundDrawer;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u0000Î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u008d\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0006\u00101\u001a\u000200\u0012\u0012\u00105\u001a\u000e\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020402\u0012\f\u00107\u001a\b\u0012\u0004\u0012\u00020406\u0012\f\u00108\u001a\b\u0012\u0004\u0012\u00020406\u0012\u0014\u0010:\u001a\u0010\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u000204\u0018\u000102¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u000204H\u0017¢\u0006\u0004\b=\u0010>J\u000f\u0010?\u001a\u000204H\u0016¢\u0006\u0004\b?\u0010>J\u0017\u0010B\u001a\u0002042\u0006\u0010A\u001a\u00020@H\u0016¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u000204H\u0016¢\u0006\u0004\bD\u0010>J\u000f\u0010E\u001a\u000204H\u0016¢\u0006\u0004\bE\u0010>J\u000f\u0010F\u001a\u000204H\u0016¢\u0006\u0004\bF\u0010>J\u000f\u0010G\u001a\u000204H\u0016¢\u0006\u0004\bG\u0010>R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b=\u0010H\u001a\u0004\bI\u0010JR\u001a\u0010P\u001a\u00020K8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR \u0010U\u001a\b\u0012\u0004\u0012\u0002090Q8\u0016X\u0096\u0004¢\u0006\f\n\u0004\bG\u0010R\u001a\u0004\bS\u0010T¨\u0006V"}, m150671d2 = {"Lcom/kursx/smartbook/translation/TopTranslationLayout;", "Lcom/kursx/smartbook/translation/BottomTranslationLayout;", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;", "fab", "Landroid/view/ViewGroup;", "bottomTranslationContainer", "Landroid/view/View;", "backgroundLayout", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/kursx/smartbook/db/book/ChapterModel;", "chapterModel", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "", "pagerId", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/ABTesting;", "abTesting", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/shared/IFonts;", "fonts", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "wordCardManagerButtonController", "Lkotlin/Function1;", "", "", "refreshHoldersWithWord", "Lkotlin/Function0;", "resetClickedSpan", "pauseSpeaking", "", "showBottomSheetAnimation", "<init>", "(Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Landroid/view/ViewGroup;Landroid/view/View;Landroidx/appcompat/app/AppCompatActivity;Lcom/kursx/smartbook/db/book/ChapterModel;Lcom/kursx/smartbook/common/files/FilesManager;Lcom/kursx/smartbook/shared/TTS;Lcom/kursx/smartbook/server/TranslateInspector;ILcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/translation/TranslationManager;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/shared/IFonts;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/translation/WordCardManagerButtonController;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()V", "F", "", "slideOffset", "t", "(F)V", "P", "O", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "Landroid/view/View;", "getBackgroundLayout", "()Landroid/view/View;", "Lcom/kursx/smartbook/translation/ShortTranslationController;", "H", "Lcom/kursx/smartbook/translation/ShortTranslationController;", "B", "()Lcom/kursx/smartbook/translation/ShortTranslationController;", "shortTranslationController", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "D", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "visible", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class TopTranslationLayout extends BottomTranslationLayout {

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final View backgroundLayout;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private final ShortTranslationController shortTranslationController;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private final MutableStateFlow visible;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopTranslationLayout(Profile profile, Preferences prefs, PurchasesChecker purchasesChecker, Server server, NetworkManager networkManager, ExtendedFloatingActionButton fab, ViewGroup bottomTranslationContainer, View backgroundLayout, AppCompatActivity activity, ChapterModel chapterModel, FilesManager filesManager, TTS tts, TranslateInspector translateInspector, int i3, WordsDao wordsDao, FirebaseRemoteConfig remoteConfig, RecommendationsRepository recommendationsRepository, TranslationManager translationManager, Colors colors, ABTesting abTesting, LanguageStorage languageStorage, IFonts fonts, Router router, WordCardManagerButtonController wordCardManagerButtonController, Function1 refreshHoldersWithWord, Function0 resetClickedSpan, Function0 pauseSpeaking, Function1 function1) {
        super(profile, prefs, purchasesChecker, server, networkManager, fab, bottomTranslationContainer, activity, chapterModel, tts, translateInspector, filesManager, i3, wordsDao, remoteConfig, recommendationsRepository, translationManager, colors, abTesting, languageStorage, fonts, router, wordCardManagerButtonController, refreshHoldersWithWord, resetClickedSpan, pauseSpeaking, function1);
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(fab, "fab");
        Intrinsics.m151744j(bottomTranslationContainer, "bottomTranslationContainer");
        Intrinsics.m151744j(backgroundLayout, "backgroundLayout");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(chapterModel, "chapterModel");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(abTesting, "abTesting");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(fonts, "fonts");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        Intrinsics.m151744j(refreshHoldersWithWord, "refreshHoldersWithWord");
        Intrinsics.m151744j(resetClickedSpan, "resetClickedSpan");
        Intrinsics.m151744j(pauseSpeaking, "pauseSpeaking");
        this.backgroundLayout = backgroundLayout;
        View viewFindViewById = activity.findViewById(R.id.f119823q0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById;
        View viewFindViewById2 = activity.findViewById(R.id.f119825r0);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById2;
        View viewFindViewById3 = activity.findViewById(R.id.f119831u0);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewFindViewById3;
        View viewFindViewById4 = activity.findViewById(R.id.f119833v0);
        Intrinsics.m151743i(viewFindViewById4, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById4;
        View viewFindViewById5 = activity.findViewById(R.id.f119829t0);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) viewFindViewById5;
        View viewFindViewById6 = activity.findViewById(R.id.f119837x0);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(...)");
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) viewFindViewById6;
        View viewFindViewById7 = activity.findViewById(R.id.f119827s0);
        Intrinsics.m151743i(viewFindViewById7, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) viewFindViewById7;
        View viewFindViewById8 = activity.findViewById(R.id.f119835w0);
        Intrinsics.m151743i(viewFindViewById8, "findViewById(...)");
        ProgressBar progressBar2 = (ProgressBar) viewFindViewById8;
        View viewFindViewById9 = activity.findViewById(R.id.f119815m0);
        Intrinsics.m151743i(viewFindViewById9, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById9;
        View viewFindViewById10 = activity.findViewById(R.id.f119761K);
        Intrinsics.m151743i(viewFindViewById10, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewFindViewById10;
        View viewFindViewById11 = activity.findViewById(R.id.f119817n0);
        Intrinsics.m151743i(viewFindViewById11, "findViewById(...)");
        View viewFindViewById12 = activity.findViewById(R.id.f119819o0);
        Intrinsics.m151743i(viewFindViewById12, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById12;
        View viewFindViewById13 = activity.findViewById(R.id.f119821p0);
        Intrinsics.m151743i(viewFindViewById13, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById13;
        View viewFindViewById14 = activity.findViewById(R.id.f119771P);
        Intrinsics.m151743i(viewFindViewById14, "findViewById(...)");
        this.shortTranslationController = new ShortTranslationController(activity, chapterModel, null, appCompatImageView, frameLayout, appCompatImageView2, frameLayout2, appCompatImageView3, appCompatImageView4, progressBar, progressBar2, textView, viewGroup, viewFindViewById11, textView2, textView3, viewFindViewById14, getModel().getSourceLanguage(), wordsDao, filesManager, tts, prefs, colors, abTesting, fonts, wordCardManagerButtonController, refreshHoldersWithWord, new TopTranslationLayout$shortTranslationController$1(this), pauseSpeaking);
        this.visible = StateFlowKt.m159308a(Boolean.FALSE);
        mo110023G();
        UserBackgroundDrawer.f118037a.m108581b(getShortTranslationController().getTranslationLayout(), filesManager, prefs, colors);
        getBottomSheetBehavior().m75239W0(0, false);
        ViewExtensionsKt.m108795p(ActivityExtensionsKt.m108698e(activity, R.id.f119757I));
        ViewExtensionsKt.m108795p(ActivityExtensionsKt.m108698e(activity, R.id.f119769O));
        ViewExtensionsKt.m108795p(ActivityExtensionsKt.m108698e(activity, R.id.f119767N));
        ViewExtensionsKt.m108795p(getShortTranslationController().getDivider());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final boolean m110083W(TopTranslationLayout topTranslationLayout, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return true;
        }
        if (topTranslationLayout.getBottomSheetBehavior().getState() == 3) {
            topTranslationLayout.mo110030b();
            return true;
        }
        topTranslationLayout.getBottomSheetBehavior().m75251f(3);
        return true;
    }

    @Override // com.kursx.smartbook.translation.BottomTranslationLayout
    /* JADX INFO: renamed from: B, reason: from getter */
    public ShortTranslationController getShortTranslationController() {
        return this.shortTranslationController;
    }

    @Override // com.kursx.smartbook.translation.BottomTranslationLayout
    /* JADX INFO: renamed from: D, reason: from getter */
    public MutableStateFlow getVisible() {
        return this.visible;
    }

    @Override // com.kursx.smartbook.translation.BottomTranslationLayout
    /* JADX INFO: renamed from: F */
    public void mo110022F() {
        getBottomSheetBehavior().m75249e0(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.kursx.smartbook.translation.TopTranslationLayout$initBottomSheetCallback$1

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            private float lastSlide;

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.m151744j(bottomSheet, "bottomSheet");
                if (this.lastSlide > slideOffset) {
                    double d3 = slideOffset;
                    if (d3 > 0.1d && d3 < 0.3d) {
                        this.f119921b.mo110030b();
                    }
                }
                this.lastSlide = slideOffset;
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.m151744j(bottomSheet, "bottomSheet");
            }
        });
    }

    @Override // com.kursx.smartbook.translation.BottomTranslationLayout
    /* JADX INFO: renamed from: G */
    public void mo110023G() {
        getShortTranslationController().getTranslationLayout().setOnTouchListener(new View.OnTouchListener() { // from class: com.kursx.smartbook.translation.q
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return TopTranslationLayout.m110083W(this.f120727b, view, motionEvent);
            }
        });
    }

    @Override // com.kursx.smartbook.translation.BottomTranslationLayout
    /* JADX INFO: renamed from: I */
    public void mo110024I() {
    }

    @Override // com.kursx.smartbook.translation.BottomTranslationLayout
    /* JADX INFO: renamed from: O */
    public void mo110025O() {
        ViewExtensionsKt.m108797r(this.backgroundLayout);
        getVisible().setValue(Boolean.TRUE);
    }

    @Override // com.kursx.smartbook.translation.BottomTranslationLayout
    /* JADX INFO: renamed from: P */
    public void mo110026P() {
        ViewExtensionsKt.m108797r(this.backgroundLayout);
    }

    @Override // com.kursx.smartbook.translation.BottomTranslationLayout, com.kursx.smartbook.translation.TranslationLayout
    /* JADX INFO: renamed from: b */
    public void mo110030b() {
        super.mo110030b();
        ViewExtensionsKt.m108795p(this.backgroundLayout);
        getVisible().setValue(Boolean.FALSE);
    }

    @Override // com.kursx.smartbook.translation.BottomTranslationLayout
    /* JADX INFO: renamed from: t */
    public void mo110031t(float slideOffset) {
    }
}
