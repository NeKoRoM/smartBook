package com.kursx.smartbook.chapters;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.C14330zk;
import com.kursx.chapters.ChaptersMvpPresenter;
import com.kursx.chapters.ChaptersMvpView;
import com.kursx.smartbook.common.PreferredLanguage;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.load.BookDescriptionView;
import com.kursx.smartbook.load.DefaultBooks;
import com.kursx.smartbook.p211db.BookException;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BookStatisticsRepository;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.p211db.table.BookStatisticsEntity;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.InjectingSavedStateViewModelFactory;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.model.ChapterConfig;
import com.kursx.smartbook.shared.mvp.MvpView;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000\u0098\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000e\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0010\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b\u0010\u0010\u000fJ\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\u001a\u0010\rJ\u000f\u0010\u001b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001b\u0010\u0004J\u000f\u0010\u001c\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001c\u0010\u0004J\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001f\u0010 R(\u0010)\u001a\b\u0012\u0004\u0012\u00020\"0!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u00101\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u00109\u001a\u0002028\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108R\"\u0010A\u001a\u00020:8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010I\u001a\u00020B8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR(\u0010Q\u001a\b\u0012\u0004\u0012\u00020\u00020J8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bK\u0010L\u001a\u0004\bM\u0010N\"\u0004\bO\u0010PR\"\u0010Y\u001a\u00020R8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bS\u0010T\u001a\u0004\bU\u0010V\"\u0004\bW\u0010XR\"\u0010a\u001a\u00020Z8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^\"\u0004\b_\u0010`R\"\u0010i\u001a\u00020b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bc\u0010d\u001a\u0004\be\u0010f\"\u0004\bg\u0010hR\"\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010w\u001a\u00020p8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bq\u0010r\u001a\u0004\bs\u0010t\"\u0004\bu\u0010vR\"\u0010\u007f\u001a\u00020x8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\by\u0010z\u001a\u0004\b{\u0010|\"\u0004\b}\u0010~R*\u0010\u0087\u0001\u001a\u00030\u0080\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0081\u0001\u0010\u0082\u0001\u001a\u0006\b\u0083\u0001\u0010\u0084\u0001\"\u0006\b\u0085\u0001\u0010\u0086\u0001R*\u0010\u008f\u0001\u001a\u00030\u0088\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0089\u0001\u0010\u008a\u0001\u001a\u0006\b\u008b\u0001\u0010\u008c\u0001\"\u0006\b\u008d\u0001\u0010\u008e\u0001R*\u0010\u0097\u0001\u001a\u00030\u0090\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0091\u0001\u0010\u0092\u0001\u001a\u0006\b\u0093\u0001\u0010\u0094\u0001\"\u0006\b\u0095\u0001\u0010\u0096\u0001R*\u0010\u009f\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0099\u0001\u0010\u009a\u0001\u001a\u0006\b\u009b\u0001\u0010\u009c\u0001\"\u0006\b\u009d\u0001\u0010\u009e\u0001R*\u0010§\u0001\u001a\u00030 \u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¡\u0001\u0010¢\u0001\u001a\u0006\b£\u0001\u0010¤\u0001\"\u0006\b¥\u0001\u0010¦\u0001R*\u0010¯\u0001\u001a\u00030¨\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b©\u0001\u0010ª\u0001\u001a\u0006\b«\u0001\u0010¬\u0001\"\u0006\b\u00ad\u0001\u0010®\u0001R*\u0010·\u0001\u001a\u00030°\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b±\u0001\u0010²\u0001\u001a\u0006\b³\u0001\u0010´\u0001\"\u0006\bµ\u0001\u0010¶\u0001R*\u0010¿\u0001\u001a\u00030¸\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b¹\u0001\u0010º\u0001\u001a\u0006\b»\u0001\u0010¼\u0001\"\u0006\b½\u0001\u0010¾\u0001R*\u0010Ç\u0001\u001a\u00030À\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÁ\u0001\u0010Â\u0001\u001a\u0006\bÃ\u0001\u0010Ä\u0001\"\u0006\bÅ\u0001\u0010Æ\u0001R*\u0010Ë\u0001\u001a\u00030\u0098\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÈ\u0001\u0010\u009a\u0001\u001a\u0006\bÉ\u0001\u0010\u009c\u0001\"\u0006\bÊ\u0001\u0010\u009e\u0001R*\u0010Ó\u0001\u001a\u00030Ì\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0006\bÏ\u0001\u0010Ð\u0001\"\u0006\bÑ\u0001\u0010Ò\u0001R!\u0010Ù\u0001\u001a\u00030Ô\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÕ\u0001\u0010Ö\u0001\u001a\u0006\b×\u0001\u0010Ø\u0001R \u0010Ý\u0001\u001a\t\u0012\u0004\u0012\u00020\u001d0Ú\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bÛ\u0001\u0010Ü\u0001R\u001a\u0010á\u0001\u001a\u00030Þ\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bß\u0001\u0010à\u0001R\u001a\u0010å\u0001\u001a\u00030â\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\bã\u0001\u0010ä\u0001R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bæ\u0001\u0010ç\u0001R\u0019\u0010ê\u0001\u001a\u00020\u00138\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bè\u0001\u0010é\u0001R\u0018\u0010î\u0001\u001a\u00030ë\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bì\u0001\u0010í\u0001¨\u0006ï\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/chapters/ChaptersActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "Lcom/kursx/chapters/ChaptersMvpView;", "<init>", "()V", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "", "o1", "(Lcom/kursx/smartbook/db/table/BookEntity;)V", "Landroid/content/Intent;", "intent", "k1", "(Landroid/content/Intent;)V", "m1", "(Lcom/kursx/smartbook/db/table/BookEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "n1", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "", "b1", "(Lcom/kursx/smartbook/db/table/BookEntity;Lcom/kursx/smartbook/prefs/Preferences;)Z", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onNewIntent", C14170v8.h.f104203u0, "j0", "", C14170v8.h.f104147L, "a", "(I)V", "Ldagger/Lazy;", "Lcom/kursx/smartbook/shared/InjectingSavedStateViewModelFactory;", "j", "Ldagger/Lazy;", "O0", "()Ldagger/Lazy;", "setDefaultViewModelFactory", "(Ldagger/Lazy;)V", "defaultViewModelFactory", "Lcom/kursx/smartbook/db/DatabaseHelper;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/db/DatabaseHelper;", "M0", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDbHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "dbHelper", "Lcom/kursx/smartbook/shared/LanguageStorage;", "l", "Lcom/kursx/smartbook/shared/LanguageStorage;", "Q0", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/load/DefaultBooks;", "m", "Lcom/kursx/smartbook/load/DefaultBooks;", "N0", "()Lcom/kursx/smartbook/load/DefaultBooks;", "setDefaultBooks", "(Lcom/kursx/smartbook/load/DefaultBooks;)V", "defaultBooks", "Lcom/kursx/smartbook/server/Backends;", C13832nb.f102296q, "Lcom/kursx/smartbook/server/Backends;", "K0", "()Lcom/kursx/smartbook/server/Backends;", "setBackends", "(Lcom/kursx/smartbook/server/Backends;)V", "backends", "Lcom/kursx/chapters/ChaptersMvpPresenter;", "o", "Lcom/kursx/chapters/ChaptersMvpPresenter;", "U0", "()Lcom/kursx/chapters/ChaptersMvpPresenter;", "setPresenter", "(Lcom/kursx/chapters/ChaptersMvpPresenter;)V", "presenter", "Lcom/kursx/smartbook/chapters/ChaptersAdapter;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/chapters/ChaptersAdapter;", "J0", "()Lcom/kursx/smartbook/chapters/ChaptersAdapter;", "setAdapter", "(Lcom/kursx/smartbook/chapters/ChaptersAdapter;)V", "adapter", "Lcom/kursx/smartbook/server/TranslateInspector;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/server/TranslateInspector;", "getTranslateInspector", "()Lcom/kursx/smartbook/server/TranslateInspector;", "setTranslateInspector", "(Lcom/kursx/smartbook/server/TranslateInspector;)V", "translateInspector", "Lcom/kursx/smartbook/common/files/FilesManager;", "r", "Lcom/kursx/smartbook/common/files/FilesManager;", "P0", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "s", "Lcom/kursx/smartbook/prefs/Preferences;", "T0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "t", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "W0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/server/Server;", "u", "Lcom/kursx/smartbook/server/Server;", "Y0", "()Lcom/kursx/smartbook/server/Server;", "setServer", "(Lcom/kursx/smartbook/server/Server;)V", C14330zk.f104882a, "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "v", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "V0", "()Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "setReadingTimeRepository", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "readingTimeRepository", "Lcom/kursx/smartbook/db/dao/BooksDao;", "w", "Lcom/kursx/smartbook/db/dao/BooksDao;", "getBooksDao", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "setBooksDao", "(Lcom/kursx/smartbook/db/dao/BooksDao;)V", "booksDao", "Lcom/kursx/smartbook/common/PreferredLanguage;", "x", "Lcom/kursx/smartbook/common/PreferredLanguage;", "S0", "()Lcom/kursx/smartbook/common/PreferredLanguage;", "setPreferredLanguage", "(Lcom/kursx/smartbook/common/PreferredLanguage;)V", "preferredLanguage", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "y", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "pChecker", "Lcom/kursx/smartbook/shared/NetworkManager;", "z", "Lcom/kursx/smartbook/shared/NetworkManager;", "R0", "()Lcom/kursx/smartbook/shared/NetworkManager;", "setNetworkManager", "(Lcom/kursx/smartbook/shared/NetworkManager;)V", "networkManager", "Lcom/kursx/smartbook/shared/routing/Router;", "A", "Lcom/kursx/smartbook/shared/routing/Router;", "X0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "B", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "getAnalytics", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "C", "Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "L0", "()Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;", "setBookStatisticsRepository", "(Lcom/kursx/smartbook/db/repository/BookStatisticsRepository;)V", "bookStatisticsRepository", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "D", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "getRegionManager", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "setRegionManager", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "regionManager", "E", "getPurchasesChecker", "setPurchasesChecker", "purchasesChecker", "Lcom/kursx/smartbook/chapters/ChaptersViewModel$Factory;", "F", "Lcom/kursx/smartbook/chapters/ChaptersViewModel$Factory;", "a1", "()Lcom/kursx/smartbook/chapters/ChaptersViewModel$Factory;", "setViewModelFactory", "(Lcom/kursx/smartbook/chapters/ChaptersViewModel$Factory;)V", "viewModelFactory", "Lcom/kursx/smartbook/chapters/ChaptersViewModel;", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "Lkotlin/Lazy;", "Z0", "()Lcom/kursx/smartbook/chapters/ChaptersViewModel;", "viewModel", "Ljava/util/ArrayList;", "H", "Ljava/util/ArrayList;", "chaptersPath", "Landroidx/recyclerview/widget/RecyclerView;", "I", "Landroidx/recyclerview/widget/RecyclerView;", "listView", "Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "J", "Lcom/kursx/smartbook/db/table/BookStatisticsEntity;", "statistics", "K", "Lcom/kursx/smartbook/db/table/BookEntity;", "L", "Z", "editStarted", "Landroidx/lifecycle/ViewModelProvider$Factory;", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "defaultViewModelProviderFactory", "chapters_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
public final class ChaptersActivity extends Hilt_ChaptersActivity implements ChaptersMvpView {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public BookStatisticsRepository bookStatisticsRepository;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public ChaptersViewModel.Factory viewModelFactory;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    private final Lazy viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.chapters.g
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return ChaptersActivity.m100777p1(this.f106861b);
        }
    });

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    private ArrayList chaptersPath;

    /* JADX INFO: renamed from: I, reason: from kotlin metadata */
    private RecyclerView listView;

    /* JADX INFO: renamed from: J, reason: from kotlin metadata */
    private BookStatisticsEntity statistics;

    /* JADX INFO: renamed from: K, reason: from kotlin metadata */
    private BookEntity bookEntity;

    /* JADX INFO: renamed from: L, reason: from kotlin metadata */
    private boolean editStarted;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public dagger.Lazy defaultViewModelFactory;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DefaultBooks defaultBooks;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Backends backends;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ChaptersMvpPresenter presenter;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ChaptersAdapter adapter;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public TranslateInspector translateInspector;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Server server;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public BooksDao booksDao;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public PreferredLanguage preferredLanguage;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public PurchasesChecker pChecker;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public NetworkManager networkManager;

    /* JADX INFO: renamed from: Z0 */
    private final ChaptersViewModel m100762Z0() {
        return (ChaptersViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: b1 */
    private final boolean m100763b1(BookEntity bookEntity, Preferences prefs) {
        return (Intrinsics.m151739e(bookEntity.getLanguage(), prefs.m104959v()) || prefs.m104949j(new KeyValue(SBKey.SETTINGS_REVERSE_READING.f112698c.m104992b(bookEntity.getFilename()), Boolean.FALSE))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public static final boolean m100764c1(final ChaptersActivity chaptersActivity, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        try {
            BookDescriptionView.Companion companion = BookDescriptionView.INSTANCE;
            Router routerM100799X0 = chaptersActivity.m100799X0();
            DatabaseHelper databaseHelperM100788M0 = chaptersActivity.m100788M0();
            BookEntity bookEntity = chaptersActivity.bookEntity;
            Intrinsics.m151741g(bookEntity);
            BookDescriptionView bookDescriptionViewM103932a = companion.m103932a(routerM100799X0, databaseHelperM100788M0, chaptersActivity, bookEntity, chaptersActivity.m100798W0(), (String) chaptersActivity.m100794S0().invoke(), chaptersActivity.m100791P0(), chaptersActivity.m100792Q0(), chaptersActivity.m100789N0(), chaptersActivity.m100786K0());
            if (bookDescriptionViewM103932a != null) {
                MaterialDialog.m43403v(DialogCustomViewExtKt.m43438b(DialogBuilder.f117290a.m108233d(chaptersActivity), null, bookDescriptionViewM103932a.getView(), false, false, false, false, 61, null), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.chapters.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChaptersActivity.m100765d1(this.f106866b, (MaterialDialog) obj);
                    }
                }, 2, null).show();
            }
            chaptersActivity.editStarted = true;
        } catch (BookException e3) {
            e3.printStackTrace();
            chaptersActivity.mo102099r(e3.getErrorMessage());
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static final Unit m100765d1(ChaptersActivity chaptersActivity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        BookEntity bookEntity = chaptersActivity.bookEntity;
        Intrinsics.m151741g(bookEntity);
        chaptersActivity.m100776o1(bookEntity);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static final boolean m100766e1(ChaptersActivity chaptersActivity, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        ChaptersViewModel chaptersViewModelM100762Z0 = chaptersActivity.m100762Z0();
        BookEntity bookEntity = chaptersActivity.bookEntity;
        Intrinsics.m151741g(bookEntity);
        chaptersViewModelM100762Z0.m100848n(chaptersActivity, bookEntity);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static final boolean m100767f1(final ChaptersActivity chaptersActivity, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        final BookEntity bookEntity = chaptersActivity.bookEntity;
        Intrinsics.m151741g(bookEntity);
        MaterialDialog.m43403v(MaterialDialog.m43401q(MaterialDialog.m43400o(MaterialDialog.m43405y(DialogBuilder.f117290a.m108233d(chaptersActivity), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117875t6), null, 2, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117884u6), null, null, 6, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117621S), null, null, 6, null), Integer.valueOf(android.R.string.ok), null, new Function1() { // from class: com.kursx.smartbook.chapters.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChaptersActivity.m100768g1(this.f106864b, bookEntity, (MaterialDialog) obj);
            }
        }, 2, null).show();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public static final Unit m100768g1(final ChaptersActivity chaptersActivity, final BookEntity bookEntity, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        MvpView.DefaultImpls.m108891d(chaptersActivity, new ChaptersActivity$onCreate$1$3$1$1(chaptersActivity, bookEntity, null), new Function1() { // from class: com.kursx.smartbook.chapters.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChaptersActivity.m100769h1(this.f106867b, bookEntity, ((Integer) obj).intValue());
            }
        }, false, 4, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static final Unit m100769h1(ChaptersActivity chaptersActivity, BookEntity bookEntity, int i3) {
        Intent intent = new Intent(chaptersActivity, (Class<?>) ChaptersActivity.class);
        intent.putIntegerArrayListExtra("CHAPTERS_PATH", chaptersActivity.m100785J0().getChaptersPath());
        intent.putExtra("BOOK_ID", bookEntity.getId());
        chaptersActivity.startActivity(intent);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static final void m100770i1(ChaptersActivity chaptersActivity, View view) {
        chaptersActivity.mo100492j0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static final Unit m100771j1(ChaptersActivity chaptersActivity, View it) {
        Intrinsics.m151744j(it, "it");
        Router routerM100799X0 = chaptersActivity.m100799X0();
        BookEntity bookEntity = chaptersActivity.bookEntity;
        Intrinsics.m151741g(bookEntity);
        String filename = bookEntity.getFilename();
        BookEntity bookEntity2 = chaptersActivity.bookEntity;
        Intrinsics.m151741g(bookEntity2);
        Router.DefaultImpls.m108935d(routerM100799X0, new Router.BottomSheet.BookStatistics(filename, bookEntity2.m101713r()), null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: k1 */
    private final void m100772k1(Intent intent) {
        int intExtra = intent.getIntExtra("BOOK_ID", 0);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        BookEntity bookEntity = this.bookEntity;
        objectRef.f175969b = bookEntity;
        if (bookEntity == null || bookEntity.getId() != intExtra) {
            BookEntity bookEntityMo101440f = m100788M0().getBooksDao().mo101440f(intExtra);
            if (bookEntityMo101440f == null) {
                mo102079B(com.kursx.smartbook.shared.R.string.f117495E);
                finish();
                return;
            }
            objectRef.f175969b = bookEntityMo101440f;
            this.bookEntity = bookEntityMo101440f;
            Toolbar toolbar = (Toolbar) findViewById(R.id.f106753I);
            BookEntity bookEntity2 = (BookEntity) objectRef.f175969b;
            Intrinsics.m151741g(toolbar);
            toolbar.setTitle(bookEntity2.m101709n(ViewExtensionsKt.m108793n(toolbar, com.kursx.smartbook.shared.R.string.f117907x2)));
            if (((BookEntity) objectRef.f175969b).m101674G() || ((BookEntity) objectRef.f175969b).m101675H()) {
                toolbar.getMenu().findItem(R.id.f106759b).setVisible(false);
            }
            if (((BookEntity) objectRef.f175969b).m101675H() && ((BookEntity) objectRef.f175969b).getHash().length() == 0) {
                toolbar.getMenu().findItem(R.id.f106760c).setVisible(false);
            }
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), Dispatchers.m158454b(), null, new ChaptersActivity$processIntent$3(this, objectRef, null), 2, null);
            if (m100763b1((BookEntity) objectRef.f175969b, m100795T0())) {
                ActivityExtensionsKt.m108700g(this, R.id.f106766i, new Function1() { // from class: com.kursx.smartbook.chapters.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChaptersActivity.m100773l1(this.f106862b, objectRef, (View) obj);
                    }
                });
            } else {
                ActivityExtensionsKt.m108698e(this, R.id.f106766i).getLayoutParams().height = 0;
            }
        }
        ArrayList<Integer> integerArrayListExtra = intent.getIntegerArrayListExtra("CHAPTERS_PATH");
        if (integerArrayListExtra == null) {
            integerArrayListExtra = new ArrayList<>();
        }
        this.chaptersPath = integerArrayListExtra;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public static final Unit m100773l1(ChaptersActivity chaptersActivity, Ref.ObjectRef objectRef, View it) {
        Intrinsics.m151744j(it, "it");
        Router.DefaultImpls.m108935d(chaptersActivity.m100799X0(), new Router.BottomSheet.Offline(((BookEntity) objectRef.f175969b).getFilename()), null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: m1 */
    public final Object m100774m1(BookEntity bookEntity, Continuation continuation) {
        ChaptersActivity$redrawStatistics$1 chaptersActivity$redrawStatistics$1;
        DateTime dateTime;
        ChaptersActivity chaptersActivity;
        if (continuation instanceof ChaptersActivity$redrawStatistics$1) {
            chaptersActivity$redrawStatistics$1 = (ChaptersActivity$redrawStatistics$1) continuation;
            int i3 = chaptersActivity$redrawStatistics$1.f106689p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                chaptersActivity$redrawStatistics$1.f106689p = i3 - Integer.MIN_VALUE;
            } else {
                chaptersActivity$redrawStatistics$1 = new ChaptersActivity$redrawStatistics$1(this, continuation);
            }
        } else {
            chaptersActivity$redrawStatistics$1 = new ChaptersActivity$redrawStatistics$1(this, continuation);
        }
        Object obj = chaptersActivity$redrawStatistics$1.f106687n;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = chaptersActivity$redrawStatistics$1.f106689p;
        BookStatisticsEntity bookStatisticsEntity = null;
        if (i4 == 0) {
            ResultKt.m150695b(obj);
            DateTime dateTime2 = DateTime.f117260a;
            BookStatisticsEntity bookStatisticsEntity2 = this.statistics;
            if (bookStatisticsEntity2 == null) {
                Intrinsics.m151734B("statistics");
                bookStatisticsEntity2 = null;
            }
            ReadingTimeRepository readingTimeRepositoryM100797V0 = m100797V0();
            chaptersActivity$redrawStatistics$1.f106685l = this;
            chaptersActivity$redrawStatistics$1.f106686m = dateTime2;
            chaptersActivity$redrawStatistics$1.f106689p = 1;
            Object objM101723b = bookStatisticsEntity2.m101723b(readingTimeRepositoryM100797V0, chaptersActivity$redrawStatistics$1);
            if (objM101723b == objF) {
                return objF;
            }
            dateTime = dateTime2;
            obj = objM101723b;
            chaptersActivity = this;
        } else {
            if (i4 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            dateTime = (DateTime) chaptersActivity$redrawStatistics$1.f106686m;
            chaptersActivity = (ChaptersActivity) chaptersActivity$redrawStatistics$1.f106685l;
            ResultKt.m150695b(obj);
        }
        ViewExtensionsKt.m108771D(chaptersActivity, R.id.f106768k, dateTime.m108203c(((Number) obj).longValue() * 1000));
        int i5 = R.id.f106767j;
        BookStatisticsEntity bookStatisticsEntity3 = chaptersActivity.statistics;
        if (bookStatisticsEntity3 == null) {
            Intrinsics.m151734B("statistics");
        } else {
            bookStatisticsEntity = bookStatisticsEntity3;
        }
        ViewExtensionsKt.m108771D(chaptersActivity, i5, bookStatisticsEntity.getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String() + "%");
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public final Object m100775n1(BookEntity bookEntity, Continuation continuation) {
        return BuildersKt.m158288g(Dispatchers.m158454b(), new ChaptersActivity$refresh$2(this, bookEntity, null), continuation);
    }

    /* JADX INFO: renamed from: o1 */
    private final void m100776o1(BookEntity bookEntity) {
        ArrayList arrayList;
        String filename = bookEntity.getFilename();
        ArrayList arrayList2 = this.chaptersPath;
        if (arrayList2 == null) {
            Intrinsics.m151734B("chaptersPath");
            arrayList = null;
        } else {
            arrayList = arrayList2;
        }
        LoggerKt.m108354a(filename + ": " + CollectionsKt.m151091E0(arrayList, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null));
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new ChaptersActivity$showChapters$1(this, bookEntity, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p1 */
    public static final ChaptersViewModel m100777p1(ChaptersActivity chaptersActivity) {
        return chaptersActivity.m100801a1().mo99546a();
    }

    /* JADX INFO: renamed from: J0 */
    public final ChaptersAdapter m100785J0() {
        ChaptersAdapter chaptersAdapter = this.adapter;
        if (chaptersAdapter != null) {
            return chaptersAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public final Backends m100786K0() {
        Backends backends = this.backends;
        if (backends != null) {
            return backends;
        }
        Intrinsics.m151734B("backends");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final BookStatisticsRepository m100787L0() {
        BookStatisticsRepository bookStatisticsRepository = this.bookStatisticsRepository;
        if (bookStatisticsRepository != null) {
            return bookStatisticsRepository;
        }
        Intrinsics.m151734B("bookStatisticsRepository");
        return null;
    }

    /* JADX INFO: renamed from: M0 */
    public final DatabaseHelper m100788M0() {
        DatabaseHelper databaseHelper = this.dbHelper;
        if (databaseHelper != null) {
            return databaseHelper;
        }
        Intrinsics.m151734B("dbHelper");
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public final DefaultBooks m100789N0() {
        DefaultBooks defaultBooks = this.defaultBooks;
        if (defaultBooks != null) {
            return defaultBooks;
        }
        Intrinsics.m151734B("defaultBooks");
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public final dagger.Lazy m100790O0() {
        dagger.Lazy lazy = this.defaultViewModelFactory;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("defaultViewModelFactory");
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public final FilesManager m100791P0() {
        FilesManager filesManager = this.filesManager;
        if (filesManager != null) {
            return filesManager;
        }
        Intrinsics.m151734B("filesManager");
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public final LanguageStorage m100792Q0() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    public final NetworkManager m100793R0() {
        NetworkManager networkManager = this.networkManager;
        if (networkManager != null) {
            return networkManager;
        }
        Intrinsics.m151734B("networkManager");
        return null;
    }

    /* JADX INFO: renamed from: S0 */
    public final PreferredLanguage m100794S0() {
        PreferredLanguage preferredLanguage = this.preferredLanguage;
        if (preferredLanguage != null) {
            return preferredLanguage;
        }
        Intrinsics.m151734B("preferredLanguage");
        return null;
    }

    /* JADX INFO: renamed from: T0 */
    public final Preferences m100795T0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: U0 */
    public final ChaptersMvpPresenter m100796U0() {
        ChaptersMvpPresenter chaptersMvpPresenter = this.presenter;
        if (chaptersMvpPresenter != null) {
            return chaptersMvpPresenter;
        }
        Intrinsics.m151734B("presenter");
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    public final ReadingTimeRepository m100797V0() {
        ReadingTimeRepository readingTimeRepository = this.readingTimeRepository;
        if (readingTimeRepository != null) {
            return readingTimeRepository;
        }
        Intrinsics.m151734B("readingTimeRepository");
        return null;
    }

    /* JADX INFO: renamed from: W0 */
    public final FirebaseRemoteConfig m100798W0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: X0 */
    public final Router m100799X0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: Y0 */
    public final Server m100800Y0() {
        Server server = this.server;
        if (server != null) {
            return server;
        }
        Intrinsics.m151734B(C14330zk.f104882a);
        return null;
    }

    @Override // com.kursx.chapters.ChaptersMvpView
    /* JADX INFO: renamed from: a */
    public void mo99276a(int position) {
        ChapterConfig chapterConfig = (ChapterConfig) CollectionsKt.m151154x0(m100785J0().getChapters(), position);
        if (chapterConfig == null) {
            return;
        }
        ArrayList arrayList = this.chaptersPath;
        if (arrayList == null) {
            Intrinsics.m151734B("chaptersPath");
            arrayList = null;
        }
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList2.add(Integer.valueOf(position));
        if (chapterConfig.m108848h()) {
            this.chaptersPath = arrayList2;
            BookEntity bookEntity = this.bookEntity;
            Intrinsics.m151741g(bookEntity);
            m100776o1(bookEntity);
            return;
        }
        Router routerM100799X0 = m100799X0();
        BookEntity bookEntity2 = this.bookEntity;
        Intrinsics.m151741g(bookEntity2);
        Router.DefaultImpls.m108932a(routerM100799X0, bookEntity2.getFilename(), false, true, arrayList2, null, 16, null);
    }

    /* JADX INFO: renamed from: a1 */
    public final ChaptersViewModel.Factory m100801a1() {
        ChaptersViewModel.Factory factory = this.viewModelFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("viewModelFactory");
        return null;
    }

    @Override // com.kursx.smartbook.chapters.Hilt_ChaptersActivity, androidx.view.ComponentActivity, androidx.p504lifecycle.HasDefaultViewModelProviderFactory
    public ViewModelProvider.Factory getDefaultViewModelProviderFactory() {
        return ((InjectingSavedStateViewModelFactory) m100790O0().get()).m108307c(this, getIntent().getExtras());
    }

    @Override // com.kursx.smartbook.shared.BaseActivity
    /* JADX INFO: renamed from: j0 */
    public void mo100492j0() {
        ArrayList arrayList = this.chaptersPath;
        ArrayList arrayList2 = null;
        if (arrayList == null) {
            Intrinsics.m151734B("chaptersPath");
            arrayList = null;
        }
        if (arrayList.size() <= 0) {
            Router.DefaultImpls.m108934c(m100799X0(), DestinationActivity.Books.f117273b, null, true, false, null, 26, null);
            return;
        }
        ArrayList arrayList3 = this.chaptersPath;
        if (arrayList3 == null) {
            Intrinsics.m151734B("chaptersPath");
            arrayList3 = null;
        }
        ArrayList arrayList4 = this.chaptersPath;
        if (arrayList4 == null) {
            Intrinsics.m151734B("chaptersPath");
        } else {
            arrayList2 = arrayList4;
        }
        arrayList3.remove(arrayList2.size() - 1);
        BookEntity bookEntity = this.bookEntity;
        Intrinsics.m151741g(bookEntity);
        m100776o1(bookEntity);
    }

    @Override // com.kursx.smartbook.chapters.Hilt_ChaptersActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f106784a);
        m100796U0().mo108886l(this);
        SoftKeysPanel.f117961a.m108477m(this, ActivityExtensionsKt.m108698e(this, R.id.f106749E));
        Toolbar toolbar = (Toolbar) findViewById(R.id.f106753I);
        toolbar.getMenu().findItem(R.id.f106759b).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.chapters.b
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return ChaptersActivity.m100764c1(this.f106817a, menuItem);
            }
        });
        toolbar.getMenu().findItem(R.id.f106760c).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.chapters.c
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return ChaptersActivity.m100766e1(this.f106818a, menuItem);
            }
        });
        toolbar.getMenu().findItem(R.id.f106758a).setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.chapters.d
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return ChaptersActivity.m100767f1(this.f106819a, menuItem);
            }
        });
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.chapters.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChaptersActivity.m100770i1(this.f106859b, view);
            }
        });
        RecyclerView recyclerView = (RecyclerView) findViewById(R.id.f106765h);
        this.listView = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            Intrinsics.m151734B("listView");
            recyclerView = null;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView3 = this.listView;
        if (recyclerView3 == null) {
            Intrinsics.m151734B("listView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setAdapter(m100785J0());
        Intent intent = getIntent();
        Intrinsics.m151743i(intent, "getIntent(...)");
        m100772k1(intent);
        ActivityExtensionsKt.m108700g(this, R.id.f106764g, new Function1() { // from class: com.kursx.smartbook.chapters.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChaptersActivity.m100771j1(this.f106860b, (View) obj);
            }
        });
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        if (intent == null) {
            return;
        }
        m100772k1(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        BookEntity bookEntityMo101444j = this.bookEntity;
        if (bookEntityMo101444j == null) {
            return;
        }
        if (this.editStarted) {
            bookEntityMo101444j = m100788M0().getBooksDao().mo101444j(bookEntityMo101444j.getId());
            Toolbar toolbar = (Toolbar) findViewById(R.id.f106753I);
            String string = getString(com.kursx.smartbook.shared.R.string.f117907x2);
            Intrinsics.m151743i(string, "getString(...)");
            toolbar.setTitle(bookEntityMo101444j.m101709n(string));
            this.bookEntity = bookEntityMo101444j;
            this.editStarted = false;
        }
        m100776o1(bookEntityMo101444j);
    }
}
