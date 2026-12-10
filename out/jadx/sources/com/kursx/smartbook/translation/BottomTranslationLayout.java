package com.kursx.smartbook.translation;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentResultListener;
import androidx.fragment.app.FragmentTransaction;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.gms.common.Scopes;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.gson.Gson;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.entities.Direction;
import com.kursx.smartbook.entities.Translator;
import com.kursx.smartbook.p211db.book.ChapterModel;
import com.kursx.smartbook.p211db.dao.WordsDao;
import com.kursx.smartbook.p211db.repository.RecommendationsRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.PronunciationPreferences;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.ServerTranslation;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.IFonts;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.SBResources;
import com.kursx.smartbook.shared.TTS;
import com.kursx.smartbook.shared.UserBackgroundDrawer;
import com.kursx.smartbook.shared.extensions.AndroidExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.preferences.Colors;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.translation.fragment.TranslationFragment;
import com.kursx.smartbook.translation.picker.TranslationPresenter;
import com.kursx.smartbook.translation.screen.BottomTranslatorHolder;
import com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u0090\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\bH\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u0089\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\b\b\u0001\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$\u0012\u0006\u0010'\u001a\u00020&\u0012\u0006\u0010)\u001a\u00020(\u0012\u0006\u0010+\u001a\u00020*\u0012\u0006\u0010-\u001a\u00020,\u0012\u0006\u0010/\u001a\u00020.\u0012\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u000201\u0012\u0004\u0012\u00020200\u0012\f\u00105\u001a\b\u0012\u0004\u0012\u00020204\u0012\f\u00106\u001a\b\u0012\u0004\u0012\u00020204\u0012\u0016\b\u0002\u00108\u001a\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000202\u0018\u000100¢\u0006\u0004\b9\u0010:J\u000f\u0010;\u001a\u000202H\u0002¢\u0006\u0004\b;\u0010<J\"\u0010?\u001a\u0002022\u0006\u0010=\u001a\u0002012\b\u0010>\u001a\u0004\u0018\u000101H\u0082@¢\u0006\u0004\b?\u0010@J!\u0010C\u001a\u0002022\u0006\u0010B\u001a\u00020A2\b\u0010>\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\bC\u0010DJ!\u0010F\u001a\u0002022\u0006\u0010B\u001a\u00020A2\b\u0010E\u001a\u0004\u0018\u000101H\u0002¢\u0006\u0004\bF\u0010DJ\u000f\u0010G\u001a\u000202H\u0016¢\u0006\u0004\bG\u0010<J\u000f\u0010H\u001a\u000202H\u0016¢\u0006\u0004\bH\u0010<J\u000f\u0010I\u001a\u000202H\u0016¢\u0006\u0004\bI\u0010<J\u0017\u0010L\u001a\u0002022\u0006\u0010K\u001a\u00020JH\u0016¢\u0006\u0004\bL\u0010MJ\u000f\u0010N\u001a\u000202H\u0016¢\u0006\u0004\bN\u0010<J\u000f\u0010O\u001a\u000202H\u0016¢\u0006\u0004\bO\u0010<J\u000f\u0010P\u001a\u000202H\u0016¢\u0006\u0004\bP\u0010<J3\u0010V\u001a\u0002022\u0006\u0010R\u001a\u00020Q2\u0006\u0010S\u001a\u0002012\b\u0010E\u001a\u0004\u0018\u0001012\b\u0010U\u001a\u0004\u0018\u00010TH\u0004¢\u0006\u0004\bV\u0010WJ*\u0010X\u001a\u0002022\u0006\u0010S\u001a\u0002012\b\u0010>\u001a\u0004\u0018\u0001012\u0006\u0010B\u001a\u00020AH\u0096@¢\u0006\u0004\bX\u0010YJ+\u0010\\\u001a\u0004\u0018\u00010[2\u0006\u0010S\u001a\u0002012\b\u0010>\u001a\u0004\u0018\u0001012\u0006\u0010Z\u001a\u000207H\u0016¢\u0006\u0004\b\\\u0010]R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\\\u0010^\u001a\u0004\b_\u0010`R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bN\u0010a\u001a\u0004\bb\u0010cR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\bh\u0010i\u001a\u0004\bj\u0010kR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\bl\u0010m\u001a\u0004\bn\u0010oR\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bp\u0010qR\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\br\u0010s\u001a\u0004\bt\u0010uR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bv\u0010w\u001a\u0004\bx\u0010yR\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}R\u0019\u0010\u0015\u001a\u00020\u00148\u0006¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R\u001b\u0010\u0017\u001a\u00020\u00168\u0006¢\u0006\u0010\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001R\u001b\u0010\u0019\u001a\u00020\u00188\u0006¢\u0006\u0010\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001R\u001a\u0010\u001b\u001a\u00020\u001a8\u0006¢\u0006\u000f\n\u0005\b\u008a\u0001\u0010H\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001R\u001b\u0010\u001f\u001a\u00020\u001e8\u0006¢\u0006\u0010\n\u0006\b\u008d\u0001\u0010\u008e\u0001\u001a\u0006\b\u008f\u0001\u0010\u0090\u0001R\u001b\u0010!\u001a\u00020 8\u0006¢\u0006\u0010\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001R\u001b\u0010#\u001a\u00020\"8\u0006¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001R\u001b\u0010%\u001a\u00020$8\u0006¢\u0006\u0010\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001R\u0016\u0010'\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R\u0016\u0010-\u001a\u00020,8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009f\u0001\u0010 \u0001R\u001b\u00105\u001a\b\u0012\u0004\u0012\u000202048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bL\u0010¡\u0001R\u001b\u00106\u001a\b\u0012\u0004\u0012\u000202048\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bF\u0010¡\u0001R$\u00108\u001a\u0010\u0012\u0004\u0012\u000207\u0012\u0004\u0012\u000202\u0018\u0001008\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¢\u0001\u0010£\u0001R\u0017\u0010¦\u0001\u001a\u00030¤\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bx\u0010¥\u0001R\u001b\u0010©\u0001\u001a\u0004\u0018\u00010[8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b§\u0001\u0010¨\u0001R\u001a\u0010«\u0001\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bt\u0010ª\u0001R\u0016\u0010\u00ad\u0001\u001a\u0002078\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010¬\u0001R\u001c\u0010²\u0001\u001a\u00030®\u00018\u0006¢\u0006\u000f\n\u0005\bb\u0010¯\u0001\u001a\u0006\b°\u0001\u0010±\u0001R\u001d\u0010¸\u0001\u001a\u00030³\u00018\u0006¢\u0006\u0010\n\u0006\b´\u0001\u0010µ\u0001\u001a\u0006\b¶\u0001\u0010·\u0001R\u0018\u0010»\u0001\u001a\u00030¹\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010º\u0001R \u0010À\u0001\u001a\u00030¼\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b½\u0001\u0010¾\u0001\u001a\u0006\b´\u0001\u0010¿\u0001R,\u0010Æ\u0001\u001a\u0012\u0012\r\u0012\u000b Â\u0001*\u0004\u0018\u00010\u000e0\u000e0Á\u00018\u0006¢\u0006\u0010\n\u0006\bÃ\u0001\u0010Ä\u0001\u001a\u0006\b§\u0001\u0010Å\u0001R%\u0010Ê\u0001\u001a\t\u0012\u0004\u0012\u0002070Ç\u00018\u0016X\u0096\u0004¢\u0006\u000f\n\u0005\bI\u0010È\u0001\u001a\u0006\b½\u0001\u0010É\u0001¨\u0006Ë\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/translation/BottomTranslationLayout;", "Lcom/kursx/smartbook/translation/TranslationLayout;", "Lcom/kursx/smartbook/shared/Profile;", Scopes.PROFILE, "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Lcom/kursx/smartbook/server/Server;", C14330zk.f104882a, "Lcom/kursx/smartbook/shared/NetworkManager;", "networkManager", "Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;", "fab", "Landroid/view/ViewGroup;", "bottomTranslationContainer", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/kursx/smartbook/db/book/ChapterModel;", "model", "Lcom/kursx/smartbook/shared/TTS;", "tts", "Lcom/kursx/smartbook/server/TranslateInspector;", "translateInspector", "Lcom/kursx/smartbook/common/files/FilesManager;", "filesManager", "", "pagerId", "Lcom/kursx/smartbook/db/dao/WordsDao;", "wordsDao", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "recommendationsRepository", "Lcom/kursx/smartbook/translation/TranslationManager;", "translationManager", "Lcom/kursx/smartbook/shared/preferences/Colors;", "colors", "Lcom/kursx/smartbook/shared/ABTesting;", "settings", "Lcom/kursx/smartbook/shared/LanguageStorage;", "languageStorage", "Lcom/kursx/smartbook/shared/IFonts;", "fonts", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/translation/WordCardManagerButtonController;", "wordCardManagerButtonController", "Lkotlin/Function1;", "", "", "refreshHoldersWithWord", "Lkotlin/Function0;", "resetClickedSpan", "pauseSpeaking", "", "showBottomSheetAnimation", "<init>", "(Lcom/kursx/smartbook/shared/Profile;Lcom/kursx/smartbook/prefs/Preferences;Lcom/kursx/smartbook/shared/PurchasesChecker;Lcom/kursx/smartbook/server/Server;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;Landroid/view/ViewGroup;Landroidx/appcompat/app/AppCompatActivity;Lcom/kursx/smartbook/db/book/ChapterModel;Lcom/kursx/smartbook/shared/TTS;Lcom/kursx/smartbook/server/TranslateInspector;Lcom/kursx/smartbook/common/files/FilesManager;ILcom/kursx/smartbook/db/dao/WordsDao;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/db/repository/RecommendationsRepository;Lcom/kursx/smartbook/translation/TranslationManager;Lcom/kursx/smartbook/shared/preferences/Colors;Lcom/kursx/smartbook/shared/ABTesting;Lcom/kursx/smartbook/shared/LanguageStorage;Lcom/kursx/smartbook/shared/IFonts;Lcom/kursx/smartbook/shared/routing/Router;Lcom/kursx/smartbook/translation/WordCardManagerButtonController;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "R", "()V", "newWord", "context", "Q", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/server/ServerTranslation;", "serverTranslation", "K", "(Lcom/kursx/smartbook/server/ServerTranslation;Ljava/lang/String;)V", "bookContext", "u", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "I", "F", "", "slideOffset", "t", "(F)V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "O", "P", "Lcom/kursx/smartbook/entities/Translator;", "inputTranslator", "text", "Lcom/kursx/smartbook/translation/screen/BottomTranslatorHolder;", "holder", "U", "(Lcom/kursx/smartbook/entities/Translator;Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/translation/screen/BottomTranslatorHolder;)V", "S", "(Ljava/lang/String;Ljava/lang/String;Lcom/kursx/smartbook/server/ServerTranslation;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "word", "Lkotlinx/coroutines/Job;", "a", "(Ljava/lang/String;Ljava/lang/String;Z)Lkotlinx/coroutines/Job;", "Lcom/kursx/smartbook/shared/Profile;", "getProfile", "()Lcom/kursx/smartbook/shared/Profile;", "Lcom/kursx/smartbook/prefs/Preferences;", "A", "()Lcom/kursx/smartbook/prefs/Preferences;", "c", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/server/Server;", "getServer", "()Lcom/kursx/smartbook/server/Server;", "e", "Lcom/kursx/smartbook/shared/NetworkManager;", "getNetworkManager", "()Lcom/kursx/smartbook/shared/NetworkManager;", "f", "Lcom/google/android/material/floatingactionbutton/ExtendedFloatingActionButton;", "g", "Landroid/view/ViewGroup;", "y", "()Landroid/view/ViewGroup;", "h", "Landroidx/appcompat/app/AppCompatActivity;", "w", "()Landroidx/appcompat/app/AppCompatActivity;", "i", "Lcom/kursx/smartbook/db/book/ChapterModel;", "z", "()Lcom/kursx/smartbook/db/book/ChapterModel;", "j", "Lcom/kursx/smartbook/shared/TTS;", "getTts", "()Lcom/kursx/smartbook/shared/TTS;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/server/TranslateInspector;", "getTranslateInspector", "()Lcom/kursx/smartbook/server/TranslateInspector;", "l", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "m", "getPagerId", "()I", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "o", "Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", "getRecommendationsRepository", "()Lcom/kursx/smartbook/db/repository/RecommendationsRepository;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/translation/TranslationManager;", "C", "()Lcom/kursx/smartbook/translation/TranslationManager;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/preferences/Colors;", "getColors", "()Lcom/kursx/smartbook/shared/preferences/Colors;", "r", "Lcom/kursx/smartbook/shared/ABTesting;", "s", "Lcom/kursx/smartbook/shared/routing/Router;", "Lkotlin/jvm/functions/Function0;", "v", "Lkotlin/jvm/functions/Function1;", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "Lcom/kursx/smartbook/prefs/PronunciationPreferences;", "pronunciationPreferences", "x", "Lkotlinx/coroutines/Job;", "currentTranslationJob", "Lcom/kursx/smartbook/entities/Translator;", "lastTranslator", "Z", "translationInTop", "Landroidx/recyclerview/widget/RecyclerView;", "Landroidx/recyclerview/widget/RecyclerView;", "getTranslators", "()Landroidx/recyclerview/widget/RecyclerView;", "translators", "Landroid/widget/FrameLayout;", "B", "Landroid/widget/FrameLayout;", "getTranslationLayout", "()Landroid/widget/FrameLayout;", "translationLayout", "Landroid/widget/TextView;", "Landroid/widget/TextView;", "translatorsDescription", "Lcom/kursx/smartbook/translation/ShortTranslationController;", "D", "Lcom/kursx/smartbook/translation/ShortTranslationController;", "()Lcom/kursx/smartbook/translation/ShortTranslationController;", "shortTranslationController", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "kotlin.jvm.PlatformType", "E", "Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "()Lcom/google/android/material/bottomsheet/BottomSheetBehavior;", "bottomSheetBehavior", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "()Lkotlinx/coroutines/flow/MutableStateFlow;", "visible", "translation_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public class BottomTranslationLayout implements TranslationLayout {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final RecyclerView translators;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final FrameLayout translationLayout;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final TextView translatorsDescription;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final ShortTranslationController shortTranslationController;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private final BottomSheetBehavior bottomSheetBehavior;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    private final MutableStateFlow visible;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Profile profile;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Server server;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final NetworkManager networkManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final ExtendedFloatingActionButton fab;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final ViewGroup bottomTranslationContainer;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final AppCompatActivity activity;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ChapterModel model;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final TTS tts;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final TranslateInspector translateInspector;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final FilesManager filesManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final int pagerId;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final RecommendationsRepository recommendationsRepository;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final TranslationManager translationManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final Colors colors;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final ABTesting settings;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final Router router;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private final Function0 resetClickedSpan;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private final Function0 pauseSpeaking;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Function1 showBottomSheetAnimation;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final PronunciationPreferences pronunciationPreferences;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private Job currentTranslationJob;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private Translator lastTranslator;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final boolean translationInTop;

    public BottomTranslationLayout(Profile profile, Preferences prefs, PurchasesChecker purchasesChecker, Server server, NetworkManager networkManager, ExtendedFloatingActionButton fab, ViewGroup bottomTranslationContainer, AppCompatActivity activity, ChapterModel model, TTS tts, TranslateInspector translateInspector, FilesManager filesManager, int i3, WordsDao wordsDao, FirebaseRemoteConfig remoteConfig, RecommendationsRepository recommendationsRepository, TranslationManager translationManager, Colors colors, ABTesting settings, LanguageStorage languageStorage, IFonts fonts, Router router, WordCardManagerButtonController wordCardManagerButtonController, Function1 refreshHoldersWithWord, Function0 resetClickedSpan, Function0 pauseSpeaking, Function1 function1) {
        Intrinsics.m151744j(profile, "profile");
        Intrinsics.m151744j(prefs, "prefs");
        Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
        Intrinsics.m151744j(server, "server");
        Intrinsics.m151744j(networkManager, "networkManager");
        Intrinsics.m151744j(fab, "fab");
        Intrinsics.m151744j(bottomTranslationContainer, "bottomTranslationContainer");
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(model, "model");
        Intrinsics.m151744j(tts, "tts");
        Intrinsics.m151744j(translateInspector, "translateInspector");
        Intrinsics.m151744j(filesManager, "filesManager");
        Intrinsics.m151744j(wordsDao, "wordsDao");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(recommendationsRepository, "recommendationsRepository");
        Intrinsics.m151744j(translationManager, "translationManager");
        Intrinsics.m151744j(colors, "colors");
        Intrinsics.m151744j(settings, "settings");
        Intrinsics.m151744j(languageStorage, "languageStorage");
        Intrinsics.m151744j(fonts, "fonts");
        Intrinsics.m151744j(router, "router");
        Intrinsics.m151744j(wordCardManagerButtonController, "wordCardManagerButtonController");
        Intrinsics.m151744j(refreshHoldersWithWord, "refreshHoldersWithWord");
        Intrinsics.m151744j(resetClickedSpan, "resetClickedSpan");
        Intrinsics.m151744j(pauseSpeaking, "pauseSpeaking");
        this.profile = profile;
        this.prefs = prefs;
        this.purchasesChecker = purchasesChecker;
        this.server = server;
        this.networkManager = networkManager;
        this.fab = fab;
        this.bottomTranslationContainer = bottomTranslationContainer;
        this.activity = activity;
        this.model = model;
        this.tts = tts;
        this.translateInspector = translateInspector;
        this.filesManager = filesManager;
        this.pagerId = i3;
        this.remoteConfig = remoteConfig;
        this.recommendationsRepository = recommendationsRepository;
        this.translationManager = translationManager;
        this.colors = colors;
        this.settings = settings;
        this.router = router;
        this.resetClickedSpan = resetClickedSpan;
        this.pauseSpeaking = pauseSpeaking;
        this.showBottomSheetAnimation = function1;
        this.pronunciationPreferences = new PronunciationPreferences(prefs, model.getBookEntity().getFilename());
        this.translationInTop = prefs.m104949j(KeyValue.INSTANCE.m104920t());
        View viewFindViewById = activity.findViewById(R.id.f119794c);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        this.translators = recyclerView;
        View viewFindViewById2 = activity.findViewById(R.id.f119759J);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewFindViewById2;
        this.translationLayout = frameLayout;
        View viewFindViewById3 = activity.findViewById(R.id.f119778S0);
        Intrinsics.m151743i(viewFindViewById3, "findViewById(...)");
        this.translatorsDescription = (TextView) viewFindViewById3;
        View viewFindViewById4 = activity.findViewById(R.id.f119834w);
        View viewFindViewById5 = activity.findViewById(R.id.f119754G0);
        Intrinsics.m151743i(viewFindViewById5, "findViewById(...)");
        AppCompatImageView appCompatImageView = (AppCompatImageView) viewFindViewById5;
        View viewFindViewById6 = activity.findViewById(R.id.f119756H0);
        Intrinsics.m151743i(viewFindViewById6, "findViewById(...)");
        FrameLayout frameLayout2 = (FrameLayout) viewFindViewById6;
        View viewFindViewById7 = activity.findViewById(R.id.f119762K0);
        Intrinsics.m151743i(viewFindViewById7, "findViewById(...)");
        AppCompatImageView appCompatImageView2 = (AppCompatImageView) viewFindViewById7;
        View viewFindViewById8 = activity.findViewById(R.id.f119764L0);
        Intrinsics.m151743i(viewFindViewById8, "findViewById(...)");
        FrameLayout frameLayout3 = (FrameLayout) viewFindViewById8;
        View viewFindViewById9 = activity.findViewById(R.id.f119760J0);
        Intrinsics.m151743i(viewFindViewById9, "findViewById(...)");
        AppCompatImageView appCompatImageView3 = (AppCompatImageView) viewFindViewById9;
        View viewFindViewById10 = activity.findViewById(R.id.f119768N0);
        Intrinsics.m151743i(viewFindViewById10, "findViewById(...)");
        AppCompatImageView appCompatImageView4 = (AppCompatImageView) viewFindViewById10;
        View viewFindViewById11 = activity.findViewById(R.id.f119758I0);
        Intrinsics.m151743i(viewFindViewById11, "findViewById(...)");
        ProgressBar progressBar = (ProgressBar) viewFindViewById11;
        View viewFindViewById12 = activity.findViewById(R.id.f119766M0);
        Intrinsics.m151743i(viewFindViewById12, "findViewById(...)");
        ProgressBar progressBar2 = (ProgressBar) viewFindViewById12;
        View viewFindViewById13 = activity.findViewById(R.id.f119763L);
        Intrinsics.m151743i(viewFindViewById13, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById13;
        View viewFindViewById14 = activity.findViewById(R.id.f119765M);
        Intrinsics.m151743i(viewFindViewById14, "findViewById(...)");
        View viewFindViewById15 = activity.findViewById(R.id.f119767N);
        Intrinsics.m151743i(viewFindViewById15, "findViewById(...)");
        TextView textView2 = (TextView) viewFindViewById15;
        View viewFindViewById16 = activity.findViewById(R.id.f119773Q);
        Intrinsics.m151743i(viewFindViewById16, "findViewById(...)");
        TextView textView3 = (TextView) viewFindViewById16;
        View viewFindViewById17 = activity.findViewById(R.id.f119769O);
        Intrinsics.m151743i(viewFindViewById17, "findViewById(...)");
        this.shortTranslationController = new ShortTranslationController(activity, model, viewFindViewById4, appCompatImageView, frameLayout2, appCompatImageView2, frameLayout3, appCompatImageView3, appCompatImageView4, progressBar, progressBar2, textView, frameLayout, viewFindViewById14, textView2, textView3, viewFindViewById17, model.getSourceLanguage(), wordsDao, filesManager, tts, prefs, colors, settings, fonts, wordCardManagerButtonController, refreshHoldersWithWord, new BottomTranslationLayout$shortTranslationController$1(this), pauseSpeaking);
        BottomSheetBehavior bottomSheetBehaviorM75218s0 = BottomSheetBehavior.m75218s0(bottomTranslationContainer);
        Intrinsics.m151743i(bottomSheetBehaviorM75218s0, "from(...)");
        this.bottomSheetBehavior = bottomSheetBehaviorM75218s0;
        this.visible = StateFlowKt.m159308a(Boolean.FALSE);
        ViewExtensionsKt.m108797r(bottomTranslationContainer);
        SBResources sBResources = SBResources.f117956a;
        Resources resources = recyclerView.getContext().getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        if (sBResources.m108447h(resources, prefs)) {
            UserBackgroundDrawer.f118037a.m108583f(frameLayout, filesManager.m101110e(activity), false);
        } else {
            Resources resources2 = recyclerView.getContext().getResources();
            Intrinsics.m151743i(resources2, "getResources(...)");
            if (sBResources.m108441b(resources2, prefs) == 0) {
                Context context = frameLayout.getContext();
                Intrinsics.m151743i(context, "getContext(...)");
                frameLayout.setBackgroundColor(colors.m108902g(context));
            } else {
                UserBackgroundDrawer userBackgroundDrawer = UserBackgroundDrawer.f118037a;
                Resources resources3 = frameLayout.getContext().getResources();
                Intrinsics.m151743i(resources3, "getResources(...)");
                userBackgroundDrawer.m108582d(frameLayout, sBResources.m108441b(resources3, prefs), false);
            }
        }
        ViewGroup.LayoutParams layoutParams = fab.getLayoutParams();
        Intrinsics.m151742h(layoutParams, "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
        CoordinatorLayout.Behavior behaviorM26304f = ((CoordinatorLayout.LayoutParams) layoutParams).m26304f();
        Intrinsics.m151742h(behaviorM26304f, "null cannot be cast to non-null type com.kursx.smartbook.translation.FloatingButtonBehavior");
        ((FloatingButtonBehavior) behaviorM26304f).m110038K(this, i3);
        recyclerView.setAdapter(new BottomTranslatorsAdapter(colors, settings, profile, router, prefs, purchasesChecker, languageStorage, new Function0() { // from class: com.kursx.smartbook.translation.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BottomTranslationLayout.m110009m(this.f120276b);
            }
        }, new Function0() { // from class: com.kursx.smartbook.translation.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return BottomTranslationLayout.m110010n(this.f120396b);
            }
        }));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(activity);
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        bottomSheetBehaviorM75218s0.m75251f(5);
        recyclerView.post(new Runnable() { // from class: com.kursx.smartbook.translation.h
            @Override // java.lang.Runnable
            public final void run() {
                BottomTranslationLayout.m110011o(this.f120446b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final void m109989E(BottomTranslationLayout bottomTranslationLayout) {
        ViewExtensionsKt.m108797r(bottomTranslationLayout.bottomTranslationContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final void m109990H(BottomTranslationLayout bottomTranslationLayout, View view) {
        if (bottomTranslationLayout.bottomSheetBehavior.getState() == 4) {
            bottomTranslationLayout.m109997R();
        } else if (bottomTranslationLayout.bottomSheetBehavior.getState() == 3) {
            bottomTranslationLayout.mo110030b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final void m109991J(TextView textView, Ref.ObjectRef objectRef, int i3, BottomTranslationLayout bottomTranslationLayout, View view, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11) {
        if (Intrinsics.m151739e(objectRef.f175969b, ViewExtensionsKt.m108775H(textView))) {
            return;
        }
        bottomTranslationLayout.bottomSheetBehavior.m75239W0(textView.getBottom() + i3, !bottomTranslationLayout.settings.getEInkApi().mo104684a());
        bottomTranslationLayout.getShortTranslationController().m110075u(textView.getHeight());
        objectRef.f175969b = ViewExtensionsKt.m108775H(textView);
    }

    /* JADX INFO: renamed from: K */
    private final void m109992K(final ServerTranslation serverTranslation, final String context) {
        this.translators.post(new Runnable() { // from class: com.kursx.smartbook.translation.a
            @Override // java.lang.Runnable
            public final void run() {
                BottomTranslationLayout.m109993L(serverTranslation, this, context);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static final void m109993L(ServerTranslation serverTranslation, final BottomTranslationLayout bottomTranslationLayout, final String str) {
        Translator.Companion companion = Translator.INSTANCE;
        Translator translatorM102627a = companion.m102627a(serverTranslation.getTranslator());
        final String text = serverTranslation.getText();
        bottomTranslationLayout.activity.getSupportFragmentManager().m30965I1("RESPONSE", bottomTranslationLayout.activity, new FragmentResultListener() { // from class: com.kursx.smartbook.translation.c
            @Override // androidx.fragment.app.FragmentResultListener
            /* JADX INFO: renamed from: a */
            public final void mo31049a(String str2, Bundle bundle) {
                BottomTranslationLayout.m109995N(this.f120189a, str, str2, bundle);
            }
        });
        bottomTranslationLayout.m110016u(serverTranslation, str);
        SBResources sBResources = SBResources.f117956a;
        Resources resources = bottomTranslationLayout.translators.getContext().getResources();
        Intrinsics.m151743i(resources, "getResources(...)");
        if (sBResources.m108441b(resources, bottomTranslationLayout.prefs) == 0 && !CollectionsKt.m151126j0(companion.m102633g(), translatorM102627a) && !bottomTranslationLayout.translationInTop) {
            bottomTranslationLayout.m109997R();
        }
        RecyclerView.Adapter adapter = bottomTranslationLayout.translators.getAdapter();
        Intrinsics.m151742h(adapter, "null cannot be cast to non-null type com.kursx.smartbook.translation.screen.BottomTranslatorsAdapter");
        ((BottomTranslatorsAdapter) adapter).m110629o(text, translatorM102627a, new Function2() { // from class: com.kursx.smartbook.translation.d
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return BottomTranslationLayout.m109994M(this.f120202b, text, str, (BottomTranslatorHolder) obj, (Translator) obj2);
            }
        });
        bottomTranslationLayout.lastTranslator = translatorM102627a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static final Unit m109994M(BottomTranslationLayout bottomTranslationLayout, String str, String str2, BottomTranslatorHolder holder, Translator nextTranslator) {
        Intrinsics.m151744j(holder, "holder");
        Intrinsics.m151744j(nextTranslator, "nextTranslator");
        bottomTranslationLayout.m110028U(nextTranslator, str, str2, holder);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N */
    public static final void m109995N(BottomTranslationLayout bottomTranslationLayout, String str, String str2, Bundle bundle) {
        Intrinsics.m151744j(str2, "<unused var>");
        Intrinsics.m151744j(bundle, "bundle");
        Translator.Companion companion = Translator.INSTANCE;
        String string = bundle.getString("TRANSLATOR");
        Intrinsics.m151741g(string);
        Translator translatorM102627a = companion.m102627a(string);
        String string2 = bundle.getString("TEXT");
        Intrinsics.m151741g(string2);
        bottomTranslationLayout.m110028U(translatorM102627a, string2, str, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: Q */
    public final Object m109996Q(String str, String str2, Continuation continuation) {
        BottomTranslationLayout$showEmptyLayout$1 bottomTranslationLayout$showEmptyLayout$1;
        BottomTranslationLayout bottomTranslationLayout;
        if (continuation instanceof BottomTranslationLayout$showEmptyLayout$1) {
            bottomTranslationLayout$showEmptyLayout$1 = (BottomTranslationLayout$showEmptyLayout$1) continuation;
            int i3 = bottomTranslationLayout$showEmptyLayout$1.f119683o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bottomTranslationLayout$showEmptyLayout$1.f119683o = i3 - Integer.MIN_VALUE;
            } else {
                bottomTranslationLayout$showEmptyLayout$1 = new BottomTranslationLayout$showEmptyLayout$1(this, continuation);
            }
        } else {
            bottomTranslationLayout$showEmptyLayout$1 = new BottomTranslationLayout$showEmptyLayout$1(this, continuation);
        }
        Object obj = bottomTranslationLayout$showEmptyLayout$1.f119681m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bottomTranslationLayout$showEmptyLayout$1.f119683o;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            FragmentManager supportFragmentManager = this.activity.getSupportFragmentManager();
            Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
            Fragment fragmentM31016m0 = supportFragmentManager.m31016m0("TranslationFragment");
            if (fragmentM31016m0 != null) {
                FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
                Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
                fragmentTransactionM31024q.mo30765r(fragmentM31016m0);
                fragmentTransactionM31024q.mo30758j();
            }
            getShortTranslationController().m110068n();
            ShortTranslationController shortTranslationController = getShortTranslationController();
            BottomTranslationLayout$showEmptyLayout$3 bottomTranslationLayout$showEmptyLayout$3 = new BottomTranslationLayout$showEmptyLayout$3(this);
            bottomTranslationLayout$showEmptyLayout$1.f119680l = this;
            bottomTranslationLayout$showEmptyLayout$1.f119683o = 1;
            if (shortTranslationController.m110077x(str, str2, bottomTranslationLayout$showEmptyLayout$3, bottomTranslationLayout$showEmptyLayout$1) == objF) {
                return objF;
            }
            bottomTranslationLayout = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            bottomTranslationLayout = (BottomTranslationLayout) bottomTranslationLayout$showEmptyLayout$1.f119680l;
            ResultKt.m150695b(obj);
        }
        bottomTranslationLayout.getShortTranslationController().m110066A();
        bottomTranslationLayout.mo110026P();
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: R */
    private final void m109997R() {
        if (this.bottomSheetBehavior.getState() != 3) {
            if (this.settings.getEInkApi().mo104684a()) {
                ViewExtensionsKt.m108796q(this.bottomTranslationContainer);
            }
            this.bottomSheetBehavior.m75251f(3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    /* JADX INFO: renamed from: T */
    static /* synthetic */ Object m109998T(BottomTranslationLayout bottomTranslationLayout, String str, String str2, ServerTranslation serverTranslation, Continuation continuation) {
        BottomTranslationLayout$showWordTranslation$1 bottomTranslationLayout$showWordTranslation$1;
        if (continuation instanceof BottomTranslationLayout$showWordTranslation$1) {
            bottomTranslationLayout$showWordTranslation$1 = (BottomTranslationLayout$showWordTranslation$1) continuation;
            int i3 = bottomTranslationLayout$showWordTranslation$1.f119689q;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                bottomTranslationLayout$showWordTranslation$1.f119689q = i3 - Integer.MIN_VALUE;
            } else {
                bottomTranslationLayout$showWordTranslation$1 = new BottomTranslationLayout$showWordTranslation$1(bottomTranslationLayout, continuation);
            }
        } else {
            bottomTranslationLayout$showWordTranslation$1 = new BottomTranslationLayout$showWordTranslation$1(bottomTranslationLayout, continuation);
        }
        BottomTranslationLayout$showWordTranslation$1 bottomTranslationLayout$showWordTranslation$2 = bottomTranslationLayout$showWordTranslation$1;
        Object obj = bottomTranslationLayout$showWordTranslation$2.f119687o;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = bottomTranslationLayout$showWordTranslation$2.f119689q;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            ShortTranslationController shortTranslationController = bottomTranslationLayout.getShortTranslationController();
            bottomTranslationLayout$showWordTranslation$2.f119684l = bottomTranslationLayout;
            bottomTranslationLayout$showWordTranslation$2.f119685m = str2;
            bottomTranslationLayout$showWordTranslation$2.f119686n = serverTranslation;
            bottomTranslationLayout$showWordTranslation$2.f119689q = 1;
            if (shortTranslationController.m110076v(str, serverTranslation, str2, bottomTranslationLayout, bottomTranslationLayout$showWordTranslation$2) == objF) {
                return objF;
            }
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            serverTranslation = (ServerTranslation) bottomTranslationLayout$showWordTranslation$2.f119686n;
            str2 = (String) bottomTranslationLayout$showWordTranslation$2.f119685m;
            bottomTranslationLayout = (BottomTranslationLayout) bottomTranslationLayout$showWordTranslation$2.f119684l;
            ResultKt.m150695b(obj);
        }
        if (bottomTranslationLayout.bottomSheetBehavior.getState() != 3) {
            bottomTranslationLayout.mo110025O();
        }
        bottomTranslationLayout.m109992K(serverTranslation, str2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m110009m(BottomTranslationLayout bottomTranslationLayout) {
        ViewExtensionsKt.m108795p(bottomTranslationLayout.fab);
        Router.DefaultImpls.m108934c(bottomTranslationLayout.router, new DestinationActivity.Translators(false, 1, null), null, false, false, null, 30, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final Direction m110010n(BottomTranslationLayout bottomTranslationLayout) {
        return new Direction(bottomTranslationLayout.model.getSourceLanguage(), bottomTranslationLayout.prefs.m104959v());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m110011o(BottomTranslationLayout bottomTranslationLayout) {
        bottomTranslationLayout.mo110022F();
        bottomTranslationLayout.mo110023G();
        bottomTranslationLayout.mo110024I();
    }

    /* JADX INFO: renamed from: u */
    private final void m110016u(ServerTranslation serverTranslation, String bookContext) {
        TranslationFragment translationFragmentM110544a = TranslationPresenter.INSTANCE.m110544a(serverTranslation, true);
        BookEntity bookEntity = this.model.getBookEntity();
        FragmentManager supportFragmentManager = this.activity.getSupportFragmentManager();
        Intrinsics.m151743i(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionM31024q = supportFragmentManager.m31024q();
        Intrinsics.m151743i(fragmentTransactionM31024q, "beginTransaction()");
        Pair pairM150704a = TuplesKt.m150704a("RESPONSE", new Gson().m87090v(serverTranslation));
        Pair pairM150704a2 = TuplesKt.m150704a("CONTEXT_EXTRA", bookContext);
        Pair pairM150704a3 = TuplesKt.m150704a("SHORT", Boolean.TRUE);
        String string = this.activity.getString(com.kursx.smartbook.shared.R.string.f117907x2);
        Intrinsics.m151743i(string, "getString(...)");
        translationFragmentM110544a.setArguments(BundleKt.m27422b(pairM150704a, pairM150704a2, pairM150704a3, TuplesKt.m150704a("BOOK_EXTRA", bookEntity.m101709n(string)), TuplesKt.m150704a("CHAPTER_EXTRA", bookEntity.m101702e(this.model.getBookmark().m101751d())), TuplesKt.m150704a("LANG_EXTRA", this.model.getSourceLanguage()), TuplesKt.m150704a("FILE_NAME", bookEntity.getFilename())));
        fragmentTransactionM31024q.m31142t(R.id.f119752F0, translationFragmentM110544a, "TranslationFragment");
        if (this.prefs.m104949j(KeyValue.INSTANCE.m104911k())) {
            this.translationLayout.postDelayed(new Runnable() { // from class: com.kursx.smartbook.translation.e
                @Override // java.lang.Runnable
                public final void run() {
                    BottomTranslationLayout.m110017v(this.f120275b);
                }
            }, 100L);
        }
        fragmentTransactionM31024q.mo30759k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final void m110017v(BottomTranslationLayout bottomTranslationLayout) {
        bottomTranslationLayout.m109997R();
    }

    /* JADX INFO: renamed from: A, reason: from getter */
    public final Preferences getPrefs() {
        return this.prefs;
    }

    /* JADX INFO: renamed from: B, reason: from getter */
    public ShortTranslationController getShortTranslationController() {
        return this.shortTranslationController;
    }

    /* JADX INFO: renamed from: C, reason: from getter */
    public final TranslationManager getTranslationManager() {
        return this.translationManager;
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public MutableStateFlow getVisible() {
        return this.visible;
    }

    /* JADX INFO: renamed from: F */
    public void mo110022F() {
        this.bottomSheetBehavior.m75249e0(new BottomSheetBehavior.BottomSheetCallback() { // from class: com.kursx.smartbook.translation.BottomTranslationLayout$initBottomSheetCallback$1
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onSlide(View bottomSheet, float slideOffset) {
                Intrinsics.m151744j(bottomSheet, "bottomSheet");
                this.f119679a.mo110031t(slideOffset);
            }

            /* JADX WARN: Code duplicated, block: B:10:0x0023  */
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public void onStateChanged(View bottomSheet, int newState) {
                Intrinsics.m151744j(bottomSheet, "bottomSheet");
                if (this.f119679a.showBottomSheetAnimation != null) {
                    BottomTranslationLayout bottomTranslationLayout = this.f119679a;
                    if (newState == 3) {
                        bottomTranslationLayout.showBottomSheetAnimation.invoke(Boolean.FALSE);
                    } else if (newState == 4) {
                        bottomTranslationLayout.showBottomSheetAnimation.invoke(Boolean.TRUE);
                    } else if (newState == 5) {
                        bottomTranslationLayout.showBottomSheetAnimation.invoke(Boolean.FALSE);
                    }
                }
                if (this.f119679a.settings.getEInkApi().mo104684a() && (newState == 4 || newState == 3)) {
                    ViewExtensionsKt.m108797r(this.f119679a.getBottomTranslationContainer());
                }
                if (newState == 3) {
                    BottomPanelHandle.f119645a.m109988b(this.f119679a.getPrefs());
                    this.f119679a.getBottomSheetBehavior().m75239W0(0, false);
                    this.f119679a.getShortTranslationController().m110067m(1.0f);
                    bottomSheet.requestLayout();
                } else if (newState == 5) {
                    this.f119679a.resetClickedSpan.invoke();
                    if (this.f119679a.settings.getEInkApi().mo104684a()) {
                        ViewExtensionsKt.m108797r(this.f119679a.getBottomTranslationContainer());
                    }
                }
                this.f119679a.getVisible().setValue(Boolean.valueOf(this.f119679a.getBottomSheetBehavior().getState() != 5));
            }
        });
    }

    /* JADX INFO: renamed from: G */
    public void mo110023G() {
        View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.kursx.smartbook.translation.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                BottomTranslationLayout.m109990H(this.f120579b, view);
            }
        };
        getShortTranslationController().getTranslationLayout().setOnClickListener(onClickListener);
        getShortTranslationController().getTranslationLabel().setOnClickListener(onClickListener);
    }

    /* JADX INFO: renamed from: I */
    public void mo110024I() {
        final TextView textViewM110071q = getShortTranslationController().getTranslationLabel();
        final int iM108711c = AndroidExtensionsKt.m108711c(8);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        textViewM110071q.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.kursx.smartbook.translation.j
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
                BottomTranslationLayout.m109991J(textViewM110071q, objectRef, iM108711c, this, view, i3, i4, i5, i6, i7, i8, i9, i10);
            }
        });
    }

    /* JADX INFO: renamed from: O */
    public void mo110025O() {
        if (this.settings.getEInkApi().mo104684a()) {
            ViewExtensionsKt.m108797r(this.bottomTranslationContainer);
        }
        if (this.bottomSheetBehavior.getState() != 4) {
            if (this.settings.getEInkApi().mo104684a()) {
                ViewExtensionsKt.m108796q(this.bottomTranslationContainer);
            }
            this.bottomSheetBehavior.m75251f(4);
        }
    }

    /* JADX INFO: renamed from: P */
    public void mo110026P() {
        if (this.bottomSheetBehavior.getState() == 4 || this.bottomSheetBehavior.getState() == 3) {
            return;
        }
        if (this.settings.getEInkApi().mo104684a()) {
            ViewExtensionsKt.m108796q(this.bottomTranslationContainer);
        }
        this.bottomSheetBehavior.m75251f(4);
    }

    /* JADX INFO: renamed from: S */
    public Object m110027S(String str, String str2, ServerTranslation serverTranslation, Continuation continuation) {
        return m109998T(this, str, str2, serverTranslation, continuation);
    }

    /* JADX INFO: renamed from: U */
    protected final void m110028U(Translator inputTranslator, String text, String bookContext, BottomTranslatorHolder holder) {
        Intrinsics.m151744j(inputTranslator, "inputTranslator");
        Intrinsics.m151744j(text, "text");
        Job job = this.currentTranslationJob;
        if (job != null) {
            Job.DefaultImpls.m158513a(job, null, 1, null);
        }
        this.currentTranslationJob = BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this.activity), null, null, new BottomTranslationLayout$startTranslation$1(this, text, bookContext, holder, inputTranslator, null), 3, null);
    }

    @Override // com.kursx.smartbook.translation.TranslationLayout
    /* JADX INFO: renamed from: a */
    public Job mo110029a(String text, String context, boolean word) {
        Intrinsics.m151744j(text, "text");
        if (word && this.pronunciationPreferences.m104977h()) {
            this.pauseSpeaking.invoke();
            TTS.m108533v(this.tts, text, this.model.getSourceLanguage(), this.pronunciationPreferences.m104983q(), null, this.router, 8, null);
        } else if (!word && this.pronunciationPreferences.m104976g()) {
            this.pauseSpeaking.invoke();
            TTS.m108533v(this.tts, text, this.model.getSourceLanguage(), this.pronunciationPreferences.m104983q(), null, this.router, 8, null);
        }
        if (text.length() <= 0 || new Regex("^[ .,!?<>+*=:;]+$").m157911i(text)) {
            return null;
        }
        return BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this.activity), null, null, new BottomTranslationLayout$translate$1(this, text, context, this.model.m101399a(), word, null), 3, null);
    }

    @Override // com.kursx.smartbook.translation.TranslationLayout
    /* JADX INFO: renamed from: b */
    public void mo110030b() {
        if (((Boolean) getVisible().getValue()).booleanValue()) {
            if (this.settings.getEInkApi().mo104684a()) {
                ViewExtensionsKt.m108795p(this.bottomTranslationContainer);
            }
            this.bottomSheetBehavior.m75251f(5);
            if (this.settings.getEInkApi().mo104684a()) {
                this.bottomTranslationContainer.postDelayed(new Runnable() { // from class: com.kursx.smartbook.translation.b
                    @Override // java.lang.Runnable
                    public final void run() {
                        BottomTranslationLayout.m109989E(this.f120188b);
                    }
                }, 1000L);
            }
        }
    }

    /* JADX INFO: renamed from: t */
    public void mo110031t(float slideOffset) {
        if (this.bottomSheetBehavior.m75258w0() != 0) {
            if (this.bottomSheetBehavior.getState() == 1 || this.bottomSheetBehavior.getState() == 2) {
                getShortTranslationController().m110067m(slideOffset);
            }
        }
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final AppCompatActivity getActivity() {
        return this.activity;
    }

    /* JADX INFO: renamed from: x, reason: from getter */
    public final BottomSheetBehavior getBottomSheetBehavior() {
        return this.bottomSheetBehavior;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final ViewGroup getBottomTranslationContainer() {
        return this.bottomTranslationContainer;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final ChapterModel getModel() {
        return this.model;
    }
}
