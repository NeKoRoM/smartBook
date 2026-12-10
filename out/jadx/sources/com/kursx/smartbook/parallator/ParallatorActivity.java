package com.kursx.smartbook.parallator;

import android.content.ActivityNotFoundException;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.constraintlayout.widget.Group;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.AbstractSavedStateViewModelFactory;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.SavedStateHandle;
import androidx.p504lifecycle.ViewModel;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.view.ComponentActivity;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.ActivityViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.ads.interstitial.IronSourceInterstitialAds;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.FileChooserContract;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.p211db.dao.BooksDao;
import com.kursx.smartbook.p211db.repository.BooksRepository;
import com.kursx.smartbook.p211db.table.BookEntity;
import com.kursx.smartbook.parallator.databinding.ActivityParallatorBinding;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageSpinnerAdapter;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.Splitter;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J%\u0010\n\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00070\u00070\u00062\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00042\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cR\"\u0010$\u001a\u00020\u001d8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010,\u001a\u00020%8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\"\u00104\u001a\u00020-8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\"\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010D\u001a\u00020=8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\"\u0010L\u001a\u00020E8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bF\u0010G\u001a\u0004\bH\u0010I\"\u0004\bJ\u0010KR\"\u0010T\u001a\u00020M8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bN\u0010O\u001a\u0004\bP\u0010Q\"\u0004\bR\u0010SR\"\u0010\\\u001a\u00020U8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bV\u0010W\u001a\u0004\bX\u0010Y\"\u0004\bZ\u0010[R\"\u0010d\u001a\u00020]8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b^\u0010_\u001a\u0004\b`\u0010a\"\u0004\bb\u0010cR\"\u0010l\u001a\u00020e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bf\u0010g\u001a\u0004\bh\u0010i\"\u0004\bj\u0010kR\"\u0010t\u001a\u00020m8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR\"\u0010|\u001a\u00020u8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bv\u0010w\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{R'\u0010\u0084\u0001\u001a\u00020}8\u0006@\u0006X\u0087.¢\u0006\u0016\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R*\u0010\u008c\u0001\u001a\u00030\u0085\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0086\u0001\u0010\u0087\u0001\u001a\u0006\b\u0088\u0001\u0010\u0089\u0001\"\u0006\b\u008a\u0001\u0010\u008b\u0001R*\u0010\u0094\u0001\u001a\u00030\u008d\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001\"\u0006\b\u0092\u0001\u0010\u0093\u0001R!\u0010\u009a\u0001\u001a\u00030\u0095\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u0096\u0001\u0010\u0097\u0001\u001a\u0006\b\u0098\u0001\u0010\u0099\u0001R!\u0010 \u0001\u001a\u00030\u009b\u00018FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001R%\u0010£\u0001\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00070\u00070\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010¢\u0001R%\u0010¥\u0001\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00070\u00070\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¤\u0001\u0010¢\u0001R%\u0010§\u0001\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\u00040\u00040\u00068\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¦\u0001\u0010¢\u0001R\u0019\u0010ª\u0001\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¨\u0001\u0010©\u0001¨\u0006«\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/parallator/ParallatorActivity;", "Lcom/kursx/smartbook/shared/BaseActivity;", "<init>", "()V", "", "e1", "Landroidx/activity/result/ActivityResultLauncher;", "", "chooser", C14170v8.h.f104147L, "c1", "(Landroidx/activity/result/ActivityResultLauncher;I)V", "", "source", "kotlin.jvm.PlatformType", "H0", "(Z)Landroidx/activity/result/ActivityResultLauncher;", "Lcom/kursx/smartbook/db/table/BookEntity;", "bookEntity", "b1", "(Lcom/kursx/smartbook/db/table/BookEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/parallator/ChapterItem;", "item", "G0", "(Lcom/kursx/smartbook/parallator/ChapterItem;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/parallator/ParallatorAdapter;", "j", "Lcom/kursx/smartbook/parallator/ParallatorAdapter;", "J0", "()Lcom/kursx/smartbook/parallator/ParallatorAdapter;", "d1", "(Lcom/kursx/smartbook/parallator/ParallatorAdapter;)V", "adapter", "Lcom/kursx/smartbook/shared/LanguageStorage;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/LanguageStorage;", "O0", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/prefs/Preferences;", "l", "Lcom/kursx/smartbook/prefs/Preferences;", "getPrefs", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/db/DatabaseHelper;", "m", "Lcom/kursx/smartbook/db/DatabaseHelper;", "getDbHelper", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDbHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "dbHelper", "Lcom/kursx/smartbook/db/repository/BooksRepository;", C13832nb.f102296q, "Lcom/kursx/smartbook/db/repository/BooksRepository;", "getBooksRepository", "()Lcom/kursx/smartbook/db/repository/BooksRepository;", "setBooksRepository", "(Lcom/kursx/smartbook/db/repository/BooksRepository;)V", "booksRepository", "Lcom/kursx/smartbook/common/files/FilesManager;", "o", "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/db/dao/BooksDao;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/db/dao/BooksDao;", "getBooksDao", "()Lcom/kursx/smartbook/db/dao/BooksDao;", "setBooksDao", "(Lcom/kursx/smartbook/db/dao/BooksDao;)V", "booksDao", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "K0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "r", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/routing/Router;", "s", "Lcom/kursx/smartbook/shared/routing/Router;", "P0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/StringResource;", "t", "Lcom/kursx/smartbook/shared/StringResource;", "getStringResource", "()Lcom/kursx/smartbook/shared/StringResource;", "setStringResource", "(Lcom/kursx/smartbook/shared/StringResource;)V", "stringResource", "Lcom/kursx/smartbook/ads/interstitial/IronSourceInterstitialAds;", "u", "Lcom/kursx/smartbook/ads/interstitial/IronSourceInterstitialAds;", "N0", "()Lcom/kursx/smartbook/ads/interstitial/IronSourceInterstitialAds;", "setIronSourceInterstitialAds", "(Lcom/kursx/smartbook/ads/interstitial/IronSourceInterstitialAds;)V", "ironSourceInterstitialAds", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "v", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "getRemoteConfig", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/parallator/BookCreatingViewModel$Factory;", "w", "Lcom/kursx/smartbook/parallator/BookCreatingViewModel$Factory;", "M0", "()Lcom/kursx/smartbook/parallator/BookCreatingViewModel$Factory;", "setCreatingViewModelAssistedFactory", "(Lcom/kursx/smartbook/parallator/BookCreatingViewModel$Factory;)V", "creatingViewModelAssistedFactory", "Lcom/kursx/smartbook/parallator/BookUpdatingViewModel$Factory;", "x", "Lcom/kursx/smartbook/parallator/BookUpdatingViewModel$Factory;", "Q0", "()Lcom/kursx/smartbook/parallator/BookUpdatingViewModel$Factory;", "setUpdatingViewModelAssistedFactory", "(Lcom/kursx/smartbook/parallator/BookUpdatingViewModel$Factory;)V", "updatingViewModelAssistedFactory", "Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "y", "Lkotlin/Lazy;", "R0", "()Lcom/kursx/smartbook/parallator/ParallatorViewModel;", "viewModel", "Lcom/kursx/smartbook/parallator/databinding/ActivityParallatorBinding;", "z", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "L0", "()Lcom/kursx/smartbook/parallator/databinding/ActivityParallatorBinding;", "binding", "A", "Landroidx/activity/result/ActivityResultLauncher;", "sourceChooser", "B", "translationChooser", "C", "thumbnailChooser", "D", "Z", "settingsExpanded", "parallator_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class ParallatorActivity extends Hilt_ParallatorActivity {

    /* JADX INFO: renamed from: E */
    static final /* synthetic */ KProperty[] f112292E = {Reflection.m151775j(new PropertyReference1Impl(ParallatorActivity.class, "binding", "getBinding()Lcom/kursx/smartbook/parallator/databinding/ActivityParallatorBinding;", 0))};

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private final ActivityResultLauncher thumbnailChooser;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private boolean settingsExpanded;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public ParallatorAdapter adapter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public BooksRepository booksRepository;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public BooksDao booksDao;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public StringResource stringResource;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public IronSourceInterstitialAds ironSourceInterstitialAds;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public BookCreatingViewModel.Factory creatingViewModelAssistedFactory;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public BookUpdatingViewModel.Factory updatingViewModelAssistedFactory;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final ViewBindingProperty binding = ActivityViewBindings.m42689a(this, UtilsKt.m42738a(), new Function1<ParallatorActivity, ActivityParallatorBinding>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$special$$inlined$viewBindingActivity$default$1
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final ViewBinding invoke(ComponentActivity activity) {
            Intrinsics.m151744j(activity, "activity");
            return ActivityParallatorBinding.m104849a(UtilsKt.m42739b(activity));
        }
    });

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final ActivityResultLauncher sourceChooser = m104767H0(true);

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private final ActivityResultLauncher translationChooser = m104767H0(false);

    public ParallatorActivity() {
        final Function0 function0 = null;
        this.viewModel = new ViewModelLazy(Reflection.m151767b(ParallatorViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$special$$inlined$assistedViewModel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return this.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$special$$inlined$assistedViewModel$1
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewModelProvider.Factory invoke() {
                FragmentActivity fragmentActivity = this;
                Bundle extras = fragmentActivity.getIntent().getExtras();
                if (extras == null) {
                    extras = new Bundle();
                }
                FragmentActivity fragmentActivity2 = this;
                extras.putString("ACTION", fragmentActivity2.getIntent().getAction());
                extras.putString("data", fragmentActivity2.getIntent().getDataString());
                final ParallatorActivity parallatorActivity = this;
                return new AbstractSavedStateViewModelFactory(fragmentActivity, extras) { // from class: com.kursx.smartbook.parallator.ParallatorActivity$special$$inlined$assistedViewModel$1.1
                    @Override // androidx.p504lifecycle.AbstractSavedStateViewModelFactory
                    /* JADX INFO: renamed from: a */
                    protected ViewModel mo31282a(String key, Class modelClass, SavedStateHandle handle) {
                        Intrinsics.m151744j(key, "key");
                        Intrinsics.m151744j(modelClass, "modelClass");
                        Intrinsics.m151744j(handle, "handle");
                        ViewModel viewModelMo99540a = parallatorActivity.getIntent().hasExtra("BOOK_ID") ? parallatorActivity.m104796Q0().mo99540a(handle) : parallatorActivity.m104792M0().mo99540a(handle);
                        Intrinsics.m151742h(viewModelMo99540a, "null cannot be cast to non-null type T of com.kursx.smartbook.shared.extensions.ActivityExtensionsKt.assistedViewModel.<no name provided>.invoke.<no name provided>.create");
                        return viewModelMo99540a;
                    }
                };
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$special$$inlined$assistedViewModel$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? this.getDefaultViewModelCreationExtras() : creationExtras;
            }
        });
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new FileChooserContract("image/*"), new ActivityResultCallback() { // from class: com.kursx.smartbook.parallator.x
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ParallatorActivity.m104781f1(this.f112483b, (Uri) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.thumbnailChooser = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final void m104766G0(ChapterItem item) {
        m104797R0().mo104687q().getItems().add(item);
        int size = m104797R0().mo104687q().getItems().size();
        m104789J0().notifyItemInserted(size - 1);
        if (size > 1) {
            m104789J0().notifyItemChanged(size - 2);
        }
    }

    /* JADX INFO: renamed from: H0 */
    private final ActivityResultLauncher m104767H0(final boolean source) {
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ChapterChooserContract(), new ActivityResultCallback() { // from class: com.kursx.smartbook.parallator.n
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                ParallatorActivity.m104768I0(this.f112473b, source, (List) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        return activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public static final void m104768I0(ParallatorActivity parallatorActivity, boolean z2, List list) {
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(parallatorActivity), null, null, new ParallatorActivity$chooser$1$1(list, parallatorActivity, z2, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public static final void m104769S0(ParallatorActivity parallatorActivity, View view) {
        parallatorActivity.settingsExpanded = !parallatorActivity.settingsExpanded;
        parallatorActivity.m104780e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public static final Unit m104770T0(ParallatorActivity parallatorActivity, int i3) {
        Object obj = parallatorActivity.m104797R0().mo104687q().getItems().get(i3);
        Intrinsics.m151743i(obj, "get(...)");
        ChapterItem chapterItem = (ChapterItem) obj;
        if (chapterItem.getNew()) {
            parallatorActivity.m104797R0().mo104687q().getItems().remove(i3);
            parallatorActivity.m104789J0().notifyItemRemoved(i3);
        } else {
            chapterItem.m104708k(true);
            parallatorActivity.m104789J0().notifyItemChanged(i3);
        }
        if (i3 > 0) {
            parallatorActivity.m104789J0().notifyItemChanged(i3 - 1);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public static final Unit m104771U0(ParallatorActivity parallatorActivity, int i3, boolean z2) {
        if (z2) {
            parallatorActivity.m104779c1(parallatorActivity.sourceChooser, i3);
        } else {
            parallatorActivity.m104779c1(parallatorActivity.translationChooser, i3);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public static final Unit m104772V0(ParallatorActivity parallatorActivity, int i3, boolean z2) {
        CreateChapterDialog.INSTANCE.m104753a(parallatorActivity.m104795P0(), i3, z2);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W0 */
    public static final Unit m104773W0(ParallatorActivity parallatorActivity, int i3, boolean z2) {
        Object obj = parallatorActivity.m104797R0().mo104687q().getItems().get(i3);
        Intrinsics.m151743i(obj, "get(...)");
        ChapterItem chapterItem = (ChapterItem) obj;
        if (z2) {
            if (chapterItem.m104703f() != null) {
                parallatorActivity.m104779c1(parallatorActivity.sourceChooser, i3);
            } else if (chapterItem.getSource() != null) {
                CreateChapterDialog.INSTANCE.m104753a(parallatorActivity.m104795P0(), i3, true);
            }
        } else if (chapterItem.m104705h() != null) {
            parallatorActivity.m104779c1(parallatorActivity.translationChooser, i3);
        } else if (chapterItem.getTranslation() != null) {
            CreateChapterDialog.INSTANCE.m104753a(parallatorActivity.m104795P0(), i3, false);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X0 */
    public static final Unit m104774X0(ParallatorActivity parallatorActivity, String language) {
        Intrinsics.m151744j(language, "language");
        parallatorActivity.m104797R0().m104845w(language);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:61:0x0152  */
    /* JADX WARN: Code duplicated, block: B:75:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:87:0x01eb  */
    /* JADX INFO: renamed from: Y0 */
    public static final void m104775Y0(ParallatorActivity parallatorActivity, View view) {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String subscriptionEnd;
        String email;
        MutableStateFlow[] mutableStateFlowArr = {parallatorActivity.m104797R0().getAuthor(), parallatorActivity.m104797R0().getEncoding()};
        for (int i3 = 0; i3 < 2; i3++) {
            if (((CharSequence) mutableStateFlowArr[i3].getValue()).length() <= 0) {
                parallatorActivity.mo102079B(com.kursx.smartbook.shared.R.string.f117593O7);
            }
        }
        if (parallatorActivity.m104797R0().getBookName().length() > 0) {
            ArrayList items = parallatorActivity.m104797R0().mo104687q().getItems();
            if (!(items instanceof Collection) || !items.isEmpty()) {
                Iterator it = items.iterator();
                while (it.hasNext()) {
                    if (!((ChapterItem) it.next()).getDeleted()) {
                        ArrayList items2 = parallatorActivity.m104797R0().mo104687q().getItems();
                        if (!(items2 instanceof Collection) || !items2.isEmpty()) {
                            Iterator it2 = items2.iterator();
                            while (it2.hasNext()) {
                                if (!((ChapterItem) it2.next()).m104706i()) {
                                    break;
                                }
                            }
                        }
                        AnalyticsImpl analyticsImplM104790K0 = parallatorActivity.m104790K0();
                        PurchasesChecker purchasesCheckerM104798d = parallatorActivity.m104798d();
                        Profile profile = purchasesCheckerM104798d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        UserDto userDto = (UserDto) profile.getUser().getValue();
                        if (userDto == null || (subscriptionEnd = userDto.getSubscriptionEnd()) == null) {
                            zAfter = false;
                        } else {
                            try {
                                zAfter = DateTime.f117260a.m108210k(subscriptionEnd).after(new Date());
                            } catch (NumberFormatException e3) {
                                UserDto userDto2 = (UserDto) profile.getUser().getValue();
                                if (userDto2 == null || (email = userDto2.getEmail()) == null) {
                                    email = "email";
                                }
                                LoggerKt.m108355b(e3, email);
                                zAfter = false;
                            }
                        }
                        if (zAfter) {
                            z2 = true;
                        } else {
                            final Product product = Product.SUBSCRIPTION;
                            final EncrDataImpl encrDataImplMo108403b = purchasesCheckerM104798d.getSecretPrefs();
                            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$lambda$23$$inlined$isPremium$1
                                @Override // kotlin.jvm.functions.Function1
                                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                    Intrinsics.m151744j(purchasesChecker, "<this>");
                                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                                }
                            }.invoke(purchasesCheckerM104798d)).booleanValue()) {
                                z2 = true;
                            } else {
                                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                                final EncrDataImpl encrDataImplMo108403b2 = purchasesCheckerM104798d.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$lambda$23$$inlined$isPremium$2
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM104798d)).booleanValue()) {
                                    z2 = true;
                                } else {
                                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                                    final EncrDataImpl encrDataImplMo108403b3 = purchasesCheckerM104798d.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$lambda$23$$inlined$isPremium$3
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM104798d)).booleanValue()) {
                                        z2 = true;
                                    } else {
                                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                                        final EncrDataImpl encrDataImplMo108403b4 = purchasesCheckerM104798d.getSecretPrefs();
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$lambda$23$$inlined$isPremium$4
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                                            }
                                        }.invoke(purchasesCheckerM104798d)).booleanValue()) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                    }
                                }
                            }
                        }
                        if (z2) {
                            z3 = true;
                        } else {
                            final Product product5 = Product.PREMIUM;
                            Product product6 = Product.OFFLINE;
                            if (product5 == product6 && purchasesCheckerM104798d.getRegionManager().m108431m()) {
                                z4 = true;
                            } else {
                                final EncrDataImpl encrDataImplMo108403b5 = purchasesCheckerM104798d.getSecretPrefs();
                                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$lambda$23$$inlined$isPremium$5
                                    @Override // kotlin.jvm.functions.Function1
                                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                        Intrinsics.m151744j(purchasesChecker, "<this>");
                                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                                    }
                                }.invoke(purchasesCheckerM104798d)).booleanValue() || ((Boolean) purchasesCheckerM104798d.getSecretPrefs().m108259n(product5).invoke(purchasesCheckerM104798d)).booleanValue()) {
                                    z4 = true;
                                } else {
                                    final Profile profile2 = purchasesCheckerM104798d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$lambda$23$$inlined$isPremium$6
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            String purchases;
                                            List listO0;
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                                        }
                                    }.invoke(purchasesCheckerM104798d)).booleanValue()) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                }
                            }
                            if (z4) {
                                z3 = true;
                            } else {
                                final Product product7 = Product.REWORD_PREMIUM;
                                if (product7 == product6 && purchasesCheckerM104798d.getRegionManager().m108431m()) {
                                    z5 = true;
                                } else {
                                    final EncrDataImpl encrDataImplMo108403b6 = purchasesCheckerM104798d.getSecretPrefs();
                                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$lambda$23$$inlined$isPremium$7
                                        @Override // kotlin.jvm.functions.Function1
                                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                            Intrinsics.m151744j(purchasesChecker, "<this>");
                                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                                        }
                                    }.invoke(purchasesCheckerM104798d)).booleanValue() || ((Boolean) purchasesCheckerM104798d.getSecretPrefs().m108259n(product7).invoke(purchasesCheckerM104798d)).booleanValue()) {
                                        z5 = true;
                                    } else {
                                        final Profile profile3 = purchasesCheckerM104798d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$lambda$23$$inlined$isPremium$8
                                            @Override // kotlin.jvm.functions.Function1
                                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                                String purchases;
                                                List listO0;
                                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                                            }
                                        }.invoke(purchasesCheckerM104798d)).booleanValue()) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                    }
                                }
                                if (z5) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                            }
                        }
                        analyticsImplM104790K0.mo101014a("CREATE_BOOK", TuplesKt.m150704a("premium", Boolean.valueOf(z3)));
                        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(parallatorActivity), null, null, new ParallatorActivity$onCreate$16$3(parallatorActivity, null), 3, null);
                        return;
                    }
                }
            }
        }
        parallatorActivity.mo102079B(com.kursx.smartbook.shared.R.string.f117593O7);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z0 */
    public static final void m104776Z0(ParallatorActivity parallatorActivity, View view) {
        parallatorActivity.m104766G0(new ChapterItem(true, "", null, null, null, null, false, MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES, null));
        ExtensionsKt.m108738j(parallatorActivity.m104789J0());
        parallatorActivity.m104791L0().f112438k.scrollToPosition(parallatorActivity.m104797R0().mo104687q().getItems().size() - 1);
        parallatorActivity.settingsExpanded = false;
        parallatorActivity.m104780e1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final void m104777a1(ParallatorActivity parallatorActivity, View view) {
        parallatorActivity.thumbnailChooser.m420a(Unit.f175455a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public final Object m104778b1(BookEntity bookEntity, Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158455c(), new ParallatorActivity$openBook$2(this, bookEntity, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: renamed from: c1 */
    private final void m104779c1(ActivityResultLauncher chooser, int position) {
        try {
            chooser.m420a(Integer.valueOf(position));
        } catch (ActivityNotFoundException e3) {
            e3.printStackTrace();
            Toast.makeText(this, com.kursx.smartbook.shared.R.string.f117676Y0, 0).show();
        }
    }

    /* JADX INFO: renamed from: e1 */
    private final void m104780e1() {
        if (this.settingsExpanded) {
            Group settingsGroup = m104791L0().f112443p;
            Intrinsics.m151743i(settingsGroup, "settingsGroup");
            ViewExtensionsKt.m108797r(settingsGroup);
            m104791L0().f112442o.setImageResource(com.kursx.smartbook.res.R.drawable.f114249i);
            EditText regex = m104791L0().f112440m;
            Intrinsics.m151743i(regex, "regex");
            ViewExtensionsKt.m108798s(regex, !ArraysKt.m150978h0(Splitter.INSTANCE.m108505a(m104797R0().getLanguage()), m104797R0().getSplitter().getValue()));
            return;
        }
        Group settingsGroup2 = m104791L0().f112443p;
        Intrinsics.m151743i(settingsGroup2, "settingsGroup");
        ViewExtensionsKt.m108795p(settingsGroup2);
        EditText regex2 = m104791L0().f112440m;
        Intrinsics.m151743i(regex2, "regex");
        ViewExtensionsKt.m108795p(regex2);
        m104791L0().f112442o.setImageResource(com.kursx.smartbook.res.R.drawable.f114227H);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static final void m104781f1(ParallatorActivity parallatorActivity, Uri uri) {
        parallatorActivity.m104797R0().getThumbnail().setValue(uri);
    }

    /* JADX INFO: renamed from: J0 */
    public final ParallatorAdapter m104789J0() {
        ParallatorAdapter parallatorAdapter = this.adapter;
        if (parallatorAdapter != null) {
            return parallatorAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public final AnalyticsImpl m104790K0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final ActivityParallatorBinding m104791L0() {
        return (ActivityParallatorBinding) this.binding.getValue(this, f112292E[0]);
    }

    /* JADX INFO: renamed from: M0 */
    public final BookCreatingViewModel.Factory m104792M0() {
        BookCreatingViewModel.Factory factory = this.creatingViewModelAssistedFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("creatingViewModelAssistedFactory");
        return null;
    }

    /* JADX INFO: renamed from: N0 */
    public final IronSourceInterstitialAds m104793N0() {
        IronSourceInterstitialAds ironSourceInterstitialAds = this.ironSourceInterstitialAds;
        if (ironSourceInterstitialAds != null) {
            return ironSourceInterstitialAds;
        }
        Intrinsics.m151734B("ironSourceInterstitialAds");
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public final LanguageStorage m104794O0() {
        LanguageStorage languageStorage = this.languageStorage;
        if (languageStorage != null) {
            return languageStorage;
        }
        Intrinsics.m151734B("languageStorage");
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public final Router m104795P0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: Q0 */
    public final BookUpdatingViewModel.Factory m104796Q0() {
        BookUpdatingViewModel.Factory factory = this.updatingViewModelAssistedFactory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("updatingViewModelAssistedFactory");
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    public final ParallatorViewModel m104797R0() {
        return (ParallatorViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m104798d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    /* JADX INFO: renamed from: d1 */
    public final void m104799d1(ParallatorAdapter parallatorAdapter) {
        Intrinsics.m151744j(parallatorAdapter, "<set-?>");
        this.adapter = parallatorAdapter;
    }

    @Override // com.kursx.smartbook.parallator.Hilt_ParallatorActivity, com.kursx.smartbook.shared.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        String string;
        super.onCreate(savedInstanceState);
        setContentView(R.layout.f112416a);
        this.settingsExpanded = !getIntent().hasExtra("BOOK_ID");
        SoftKeysPanel.m108463o(SoftKeysPanel.f117961a, this, R.id.f112394e, R.id.f112388B, 0, 8, null);
        m104791L0().f112431d.setText((CharSequence) m104797R0().getAuthor().getValue());
        EditText author = m104791L0().f112431d;
        Intrinsics.m151743i(author, "author");
        author.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$$inlined$addTextChangedListener$default$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                String string2;
                MutableStateFlow author2 = this.f112323b.m104797R0().getAuthor();
                if (s2 == null || (string2 = s2.toString()) == null) {
                    string2 = "";
                }
                author2.setValue(string2);
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), EmptyCoroutineContext.f175698b, null, new ParallatorActivity$onCreate$$inlined$launchAndCollect$default$1(m104797R0().getThumbnail(), null, this), 2, null);
        m104791L0().f112447t.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.m
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ParallatorActivity.m104777a1(this.f112472b, view);
            }
        });
        m104791L0().f112435h.setText((CharSequence) m104797R0().getEncoding().getValue());
        EditText encoding = m104791L0().f112435h;
        Intrinsics.m151743i(encoding, "encoding");
        encoding.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$$inlined$addTextChangedListener$default$2
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                Object objM150685b;
                try {
                    Result.Companion companion = Result.INSTANCE;
                    objM150685b = Result.m150685b(Charset.forName(s2 != null ? s2.toString() : null));
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM150685b = Result.m150685b(ResultKt.m150694a(th));
                }
                if (Result.m150691i(objM150685b)) {
                    this.f112324b.m104791L0().f112435h.setTextColor(ContextCompat.getColor(this.f112324b, com.kursx.smartbook.res.R.color.f114208t));
                    this.f112324b.m104797R0().getEncoding().setValue(((Charset) objM150685b).name());
                }
                if (Result.m150688e(objM150685b) != null) {
                    this.f112324b.m104791L0().f112435h.setTextColor(-65536);
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        m104791L0().f112440m.setText((CharSequence) m104797R0().getSplitter().getValue());
        EditText regex = m104791L0().f112440m;
        Intrinsics.m151743i(regex, "regex");
        regex.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$$inlined$addTextChangedListener$default$3
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                if ((s2 != null ? s2 : "").length() > 0) {
                    this.f112325b.m104797R0().getSplitter().setValue(String.valueOf(s2));
                }
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        Object[] objArrJ = ArraysKt.m150855J(Splitter.INSTANCE.m108505a(m104797R0().getLanguage()), "");
        ArrayList arrayList = new ArrayList(objArrJ.length);
        for (Object obj : objArrJ) {
            arrayList.add(new Splitter((String) obj));
        }
        m104791L0().f112442o.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ParallatorActivity.m104769S0(this.f112475b, view);
            }
        });
        Spinner spinner = m104791L0().f112445r.getSpinner();
        int i3 = com.kursx.smartbook.shared.R.layout.f117454m;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String regex2 = ((Splitter) it.next()).getRegex();
            if (Intrinsics.m151739e(regex2, "(\n\n|\r\n\r\n)")) {
                string = getString(com.kursx.smartbook.shared.R.string.f117568M0);
            } else if (Intrinsics.m151739e(regex2, "(\n|\r\n)")) {
                string = getString(com.kursx.smartbook.shared.R.string.f117900w4);
            } else {
                string = Intrinsics.m151739e(regex2, Splitter.INSTANCE.m108506b(m104797R0().getLanguage())) ? getString(com.kursx.smartbook.shared.R.string.f117700a6) : getString(com.kursx.smartbook.shared.R.string.f117528H5);
            }
            arrayList2.add(string);
        }
        spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(this, i3, arrayList2));
        Spinner spinner2 = m104791L0().f112445r.getSpinner();
        ArrayList arrayList3 = new ArrayList(CollectionsKt.m151055y(arrayList, 10));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((Splitter) it2.next()).getRegex());
        }
        int iIndexOf = arrayList3.indexOf(m104797R0().getSplitter().getValue());
        if (iIndexOf == -1) {
            iIndexOf = arrayList.size() - 1;
        }
        spinner2.setSelection(iIndexOf);
        m104791L0().f112445r.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.parallator.ParallatorActivity.onCreate.10
            @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView parent, View view, int position, long id) {
                Intrinsics.m151744j(parent, "parent");
                Splitter.Companion companion = Splitter.INSTANCE;
                boolean z2 = position < companion.m108505a(ParallatorActivity.this.m104797R0().getLanguage()).length;
                if (z2) {
                    ParallatorActivity.this.m104797R0().getSplitter().setValue(companion.m108505a(ParallatorActivity.this.m104797R0().getLanguage())[position]);
                } else if (ArraysKt.m150978h0(companion.m108505a(ParallatorActivity.this.m104797R0().getLanguage()), ParallatorActivity.this.m104797R0().getSplitter().getValue())) {
                    ParallatorActivity.this.m104791L0().f112440m.setText("");
                }
                EditText regex3 = ParallatorActivity.this.m104791L0().f112440m;
                Intrinsics.m151743i(regex3, "regex");
                ViewExtensionsKt.m108798s(regex3, !z2);
            }
        });
        m104799d1(new ParallatorAdapter(m104797R0(), new Function1() { // from class: com.kursx.smartbook.parallator.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ParallatorActivity.m104770T0(this.f112476b, ((Integer) obj2).intValue());
            }
        }, new Function2() { // from class: com.kursx.smartbook.parallator.q
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return ParallatorActivity.m104771U0(this.f112477b, ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }
        }, new Function2() { // from class: com.kursx.smartbook.parallator.s
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return ParallatorActivity.m104772V0(this.f112478b, ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }
        }, new Function2() { // from class: com.kursx.smartbook.parallator.t
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj2, Object obj3) {
                return ParallatorActivity.m104773W0(this.f112479b, ((Integer) obj2).intValue(), ((Boolean) obj3).booleanValue());
            }
        }));
        LanguageSpinnerAdapter.Companion companion = LanguageSpinnerAdapter.INSTANCE;
        Router routerM104795P0 = m104795P0();
        DropDown language = m104791L0().f112437j;
        Intrinsics.m151743i(language, "language");
        LanguageSpinnerAdapter.Companion.m108321m(companion, routerM104795P0, language, m104797R0().getLanguage(), m104794O0(), 0, new Function1() { // from class: com.kursx.smartbook.parallator.u
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return ParallatorActivity.m104774X0(this.f112480b, (String) obj2);
            }
        }, 16, null);
        m104791L0().f112441n.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ParallatorActivity.m104775Y0(this.f112481b, view);
            }
        });
        m104791L0().f112439l.setText(m104797R0().getBookName());
        EditText name = m104791L0().f112439l;
        Intrinsics.m151743i(name, "name");
        name.addTextChangedListener(new TextWatcher() { // from class: com.kursx.smartbook.parallator.ParallatorActivity$onCreate$$inlined$addTextChangedListener$default$4
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s2) {
                ParallatorViewModel parallatorViewModelM104797R0 = this.f112326b.m104797R0();
                Intrinsics.m151741g(s2);
                parallatorViewModelM104797R0.m104844v(s2.toString());
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
            }
        });
        m104791L0().f112430c.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.parallator.w
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ParallatorActivity.m104776Z0(this.f112482b, view);
            }
        });
        m104791L0().f112438k.setLayoutManager(new LinearLayoutManager(this));
        m104791L0().f112438k.setAdapter(m104789J0());
        m104780e1();
        m104793N0().m100104b(1);
    }
}
