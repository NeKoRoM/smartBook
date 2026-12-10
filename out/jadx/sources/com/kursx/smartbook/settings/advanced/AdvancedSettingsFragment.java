package com.kursx.smartbook.settings.advanced;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p507navigation.fragment.FragmentKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.json.C13832nb;
import com.json.C14330zk;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.common.files.FileChooserContract;
import com.kursx.smartbook.common.files.FilesManager;
import com.kursx.smartbook.entities.Region;
import com.kursx.smartbook.onyx.EInkApi;
import com.kursx.smartbook.p211db.DatabaseHelper;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.server.Backends;
import com.kursx.smartbook.server.EmphasisM;
import com.kursx.smartbook.server.Server;
import com.kursx.smartbook.server.TranslateInspector;
import com.kursx.smartbook.settings.adapter.SettingsAdapter;
import com.kursx.smartbook.settings.databinding.FragmentExtendedSettingsBinding;
import com.kursx.smartbook.settings.p222vm.effect.AdvancedSettingsEffect;
import com.kursx.smartbook.settings.p222vm.event.AdvancedSettingsEvent;
import com.kursx.smartbook.shared.ABTesting;
import com.kursx.smartbook.shared.BaseActivity;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LanguageStorage;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.StringExtensionsKt;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.OnItemSelectedListener;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.shared.view.DropDown;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u001a\u001a\u00020\u00138\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\"\u0010B\u001a\u00020;8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010J\u001a\u00020C8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\"\u0010R\u001a\u00020K8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\"\u0010Z\u001a\u00020S8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\"\u0010b\u001a\u00020[8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010_\"\u0004\b`\u0010aR\"\u0010j\u001a\u00020c8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bd\u0010e\u001a\u0004\bf\u0010g\"\u0004\bh\u0010iR\"\u0010r\u001a\u00020k8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bl\u0010m\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR\"\u0010z\u001a\u00020s8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bt\u0010u\u001a\u0004\bv\u0010w\"\u0004\bx\u0010yR%\u0010\u0082\u0001\u001a\u00020{8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0004\b|\u0010}\u001a\u0004\b~\u0010\u007f\"\u0006\b\u0080\u0001\u0010\u0081\u0001R*\u0010\u008a\u0001\u001a\u00030\u0083\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0084\u0001\u0010\u0085\u0001\u001a\u0006\b\u0086\u0001\u0010\u0087\u0001\"\u0006\b\u0088\u0001\u0010\u0089\u0001R*\u0010\u0092\u0001\u001a\u00030\u008b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001\"\u0006\b\u0090\u0001\u0010\u0091\u0001R*\u0010\u009a\u0001\u001a\u00030\u0093\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0094\u0001\u0010\u0095\u0001\u001a\u0006\b\u0096\u0001\u0010\u0097\u0001\"\u0006\b\u0098\u0001\u0010\u0099\u0001R*\u0010¢\u0001\u001a\u00030\u009b\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u009c\u0001\u0010\u009d\u0001\u001a\u0006\b\u009e\u0001\u0010\u009f\u0001\"\u0006\b \u0001\u0010¡\u0001R!\u0010¨\u0001\u001a\u00030£\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R!\u0010®\u0001\u001a\u00030©\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bª\u0001\u0010«\u0001\u001a\u0006\b¬\u0001\u0010\u00ad\u0001R\u001c\u0010²\u0001\u001a\u0005\u0018\u00010¯\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b°\u0001\u0010±\u0001R\u001a\u0010¶\u0001\u001a\u00030³\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b´\u0001\u0010µ\u0001R'\u0010»\u0001\u001a\u0012\u0012\r\u0012\u000b ¸\u0001*\u0004\u0018\u00010\u00060\u00060·\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¹\u0001\u0010º\u0001R\u001a\u0010¿\u0001\u001a\u00030¼\u00018\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001¨\u0006À\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", NotificationCompat.CATEGORY_PROGRESS, "", "t0", "(I)V", "Landroid/net/Uri;", "uri", "s0", "(Landroid/net/Uri;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lcom/kursx/smartbook/prefs/Preferences;", "h", "Lcom/kursx/smartbook/prefs/Preferences;", "k0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/routing/Router;", "i", "Lcom/kursx/smartbook/shared/routing/Router;", "n0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/server/TranslateInspector;", "j", "Lcom/kursx/smartbook/server/TranslateInspector;", "getTranslateInspector", "()Lcom/kursx/smartbook/server/TranslateInspector;", "setTranslateInspector", "(Lcom/kursx/smartbook/server/TranslateInspector;)V", "translateInspector", "Lcom/kursx/smartbook/common/files/FilesManager;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/common/files/FilesManager;", "getFilesManager", "()Lcom/kursx/smartbook/common/files/FilesManager;", "setFilesManager", "(Lcom/kursx/smartbook/common/files/FilesManager;)V", "filesManager", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "l", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "h0", "()Lcom/kursx/smartbook/common/files/DirectoriesManager;", "setDirectoriesManager", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "directoriesManager", "Lcom/kursx/smartbook/db/DatabaseHelper;", "m", "Lcom/kursx/smartbook/db/DatabaseHelper;", "getDbHelper", "()Lcom/kursx/smartbook/db/DatabaseHelper;", "setDbHelper", "(Lcom/kursx/smartbook/db/DatabaseHelper;)V", "dbHelper", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "m0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/server/Server;", "o", "Lcom/kursx/smartbook/server/Server;", "getServer", "()Lcom/kursx/smartbook/server/Server;", "setServer", "(Lcom/kursx/smartbook/server/Server;)V", C14330zk.f104882a, "Lcom/kursx/smartbook/server/EmphasisM;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/server/EmphasisM;", "getEmphasisM", "()Lcom/kursx/smartbook/server/EmphasisM;", "setEmphasisM", "(Lcom/kursx/smartbook/server/EmphasisM;)V", "emphasisM", "Lcom/kursx/smartbook/shared/ABTesting;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/ABTesting;", "getAbTesting", "()Lcom/kursx/smartbook/shared/ABTesting;", "setAbTesting", "(Lcom/kursx/smartbook/shared/ABTesting;)V", "abTesting", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "r", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "l0", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "setRegionManager", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "regionManager", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "s", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/server/Backends;", "t", "Lcom/kursx/smartbook/server/Backends;", "f0", "()Lcom/kursx/smartbook/server/Backends;", "setBackends", "(Lcom/kursx/smartbook/server/Backends;)V", "backends", "Lcom/kursx/smartbook/common/InstalledFrom;", "u", "Lcom/kursx/smartbook/common/InstalledFrom;", "j0", "()Lcom/kursx/smartbook/common/InstalledFrom;", "setInstalledFrom", "(Lcom/kursx/smartbook/common/InstalledFrom;)V", "installedFrom", "Lcom/kursx/smartbook/shared/LanguageStorage;", "v", "Lcom/kursx/smartbook/shared/LanguageStorage;", "getLanguageStorage", "()Lcom/kursx/smartbook/shared/LanguageStorage;", "setLanguageStorage", "(Lcom/kursx/smartbook/shared/LanguageStorage;)V", "languageStorage", "Lcom/kursx/smartbook/onyx/EInkApi;", "w", "Lcom/kursx/smartbook/onyx/EInkApi;", "getEInkApi", "()Lcom/kursx/smartbook/onyx/EInkApi;", "setEInkApi", "(Lcom/kursx/smartbook/onyx/EInkApi;)V", "eInkApi", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "x", "Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "o0", "()Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;", "setSettingsAdapter", "(Lcom/kursx/smartbook/settings/adapter/SettingsAdapter;)V", "settingsAdapter", "Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel$Factory;", "y", "Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel$Factory;", "i0", "()Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel$Factory;", "setFactory", "(Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel$Factory;)V", "factory", "Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel;", "z", "Lkotlin/Lazy;", "p0", "()Lcom/kursx/smartbook/settings/advanced/AdvancedSettingsViewModel;", "viewModel", "Lcom/kursx/smartbook/settings/databinding/FragmentExtendedSettingsBinding;", "A", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "g0", "()Lcom/kursx/smartbook/settings/databinding/FragmentExtendedSettingsBinding;", "binding", "Lcom/afollestad/materialdialogs/MaterialDialog;", "B", "Lcom/afollestad/materialdialogs/MaterialDialog;", "waitingDialog", "", "C", "Ljava/lang/String;", "lastTitle", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "D", "Landroidx/activity/result/ActivityResultLauncher;", "backupChooser", "Landroidx/recyclerview/widget/RecyclerView;", "E", "Landroidx/recyclerview/widget/RecyclerView;", "list", "settings_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class AdvancedSettingsFragment extends Hilt_AdvancedSettingsFragment {

    /* JADX INFO: renamed from: F */
    static final /* synthetic */ KProperty[] f115676F = {Reflection.m151775j(new PropertyReference1Impl(AdvancedSettingsFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/settings/databinding/FragmentExtendedSettingsBinding;", 0))};

    /* JADX INFO: renamed from: G */
    public static final int f115677G = 8;

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private MaterialDialog waitingDialog;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private String lastTitle;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    private final ActivityResultLauncher backupChooser;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    private RecyclerView list;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public TranslateInspector translateInspector;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public FilesManager filesManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public DatabaseHelper dbHelper;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Server server;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public EmphasisM emphasisM;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ABTesting abTesting;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public Backends backends;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public InstalledFrom installedFrom;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public LanguageStorage languageStorage;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public EInkApi eInkApi;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public SettingsAdapter settingsAdapter;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public AdvancedSettingsViewModel.Factory factory;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$onViewCreated$2 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$onViewCreated$2", m151441f = "AdvancedSettingsFragment.kt", m151442l = {155}, m151443m = "invokeSuspend")
    static final class C153672 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f115705l;

        C153672(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AdvancedSettingsFragment.this.new C153672(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C153672) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f115705l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Backends backendsM106943f0 = AdvancedSettingsFragment.this.m106943f0();
                this.f115705l = 1;
                if (backendsM106943f0.m106042j(this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$onViewCreated$5 */
    /* JADX INFO: loaded from: classes8.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$onViewCreated$5", m151441f = "AdvancedSettingsFragment.kt", m151442l = {225}, m151443m = "invokeSuspend")
    static final class C153685 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f115711l;

        /* JADX INFO: renamed from: com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$onViewCreated$5$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes5.dex */
        @Metadata(m150670d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m150671d2 = {"<anonymous>", "", "effect", "Lcom/kursx/smartbook/settings/vm/effect/AdvancedSettingsEffect;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        @DebugMetadata(m151440c = "com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$onViewCreated$5$1", m151441f = "AdvancedSettingsFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
        static final class AnonymousClass1 extends SuspendLambda implements Function2<AdvancedSettingsEffect, Continuation<? super Unit>, Object> {

            /* JADX INFO: renamed from: l */
            int f115713l;

            /* JADX INFO: renamed from: m */
            /* synthetic */ Object f115714m;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ AdvancedSettingsFragment f115715n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(AdvancedSettingsFragment advancedSettingsFragment, Continuation continuation) {
                super(2, continuation);
                this.f115715n = advancedSettingsFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: k */
            public static final Unit m106955k(AdvancedSettingsFragment advancedSettingsFragment, MaterialDialog materialDialog) {
                advancedSettingsFragment.m106936p0().m108184l(AdvancedSettingsEvent.ResetSettings.f117170a);
                return Unit.f175455a;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.f115715n, continuation);
                anonymousClass1.f115714m = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AdvancedSettingsEffect advancedSettingsEffect, Continuation continuation) {
                return ((AnonymousClass1) create(advancedSettingsEffect, continuation)).invokeSuspend(Unit.f175455a);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt.m151432f();
                if (this.f115713l != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
                AdvancedSettingsEffect advancedSettingsEffect = (AdvancedSettingsEffect) this.f115714m;
                if (advancedSettingsEffect instanceof AdvancedSettingsEffect.OpenLink) {
                    Router.DefaultImpls.m108933b(this.f115715n.m106950n0(), ((AdvancedSettingsEffect.OpenLink) advancedSettingsEffect).getLink(), null, 2, null);
                } else if (advancedSettingsEffect instanceof AdvancedSettingsEffect.ShareBackupIntent) {
                    this.f115715n.m106939s0(((AdvancedSettingsEffect.ShareBackupIntent) advancedSettingsEffect).getUri());
                } else if (advancedSettingsEffect instanceof AdvancedSettingsEffect.ShowToast) {
                    Context contextRequireContext = this.f115715n.requireContext();
                    Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                    ContextExtensionsKt.m101033e(contextRequireContext, ((AdvancedSettingsEffect.ShowToast) advancedSettingsEffect).getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), 0, 2, null);
                } else if (advancedSettingsEffect instanceof AdvancedSettingsEffect.ShowToastMessage) {
                    Context contextRequireContext2 = this.f115715n.requireContext();
                    Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                    ContextExtensionsKt.m101034f(contextRequireContext2, ((AdvancedSettingsEffect.ShowToastMessage) advancedSettingsEffect).getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String(), 0, 2, null);
                } else if (advancedSettingsEffect instanceof AdvancedSettingsEffect.ImportBackup) {
                    this.f115715n.backupChooser.m420a(Unit.f175455a);
                } else if (advancedSettingsEffect instanceof AdvancedSettingsEffect.HideProgressDialog) {
                    MaterialDialog materialDialog = this.f115715n.waitingDialog;
                    if (materialDialog != null) {
                        materialDialog.dismiss();
                    }
                } else if (advancedSettingsEffect instanceof AdvancedSettingsEffect.ShowProgressDialog) {
                    this.f115715n.m106940t0(((AdvancedSettingsEffect.ShowProgressDialog) advancedSettingsEffect).getAndroidx.core.app.NotificationCompat.CATEGORY_PROGRESS java.lang.String());
                } else if (advancedSettingsEffect instanceof AdvancedSettingsEffect.ShowResultDialog) {
                    MaterialDialog materialDialog2 = this.f115715n.waitingDialog;
                    if (materialDialog2 != null) {
                        materialDialog2.dismiss();
                    }
                    DialogBuilder dialogBuilder = DialogBuilder.f117290a;
                    Context contextRequireContext3 = this.f115715n.requireContext();
                    Intrinsics.m151743i(contextRequireContext3, "requireContext(...)");
                    dialogBuilder.m108238l(contextRequireContext3, ((AdvancedSettingsEffect.ShowResultDialog) advancedSettingsEffect).getCom.bytedance.sdk.component.pglcrypt.PglCryptUtils.KEY_MESSAGE java.lang.String());
                } else if (advancedSettingsEffect instanceof AdvancedSettingsEffect.OpenStoreWithExport) {
                    Router.DefaultImpls.m108934c(this.f115715n.m106950n0(), new DestinationActivity.Store(Product.EXPORT), null, false, false, null, 30, null);
                } else {
                    if (!(advancedSettingsEffect instanceof AdvancedSettingsEffect.ShowResetDialog)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    DialogBuilder dialogBuilder2 = DialogBuilder.f117290a;
                    Context contextRequireContext4 = this.f115715n.requireContext();
                    Intrinsics.m151743i(contextRequireContext4, "requireContext(...)");
                    MaterialDialog materialDialogM108234e = dialogBuilder2.m108234e(contextRequireContext4, R.string.f117582N5, R.string.f117832p);
                    Integer numM151437e = Boxing.m151437e(R.string.f117712b8);
                    final AdvancedSettingsFragment advancedSettingsFragment = this.f115715n;
                    MaterialDialog.m43403v(materialDialogM108234e, numM151437e, null, new Function1() { // from class: com.kursx.smartbook.settings.advanced.g
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AdvancedSettingsFragment.C153685.AnonymousClass1.m106955k(advancedSettingsFragment, (MaterialDialog) obj2);
                        }
                    }, 2, null).show();
                }
                return Unit.f175455a;
            }
        }

        C153685(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return AdvancedSettingsFragment.this.new C153685(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C153685) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f115711l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                Flow effects = AdvancedSettingsFragment.this.m106936p0().getEffects();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(AdvancedSettingsFragment.this, null);
                this.f115711l = 1;
                if (FlowKt.m159110k(effects, anonymousClass1, this) == objF) {
                    return objF;
                }
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
    }

    public AdvancedSettingsFragment() {
        super(com.kursx.smartbook.settings.R.layout.f115422i);
        this.viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.settings.advanced.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AdvancedSettingsFragment.m106942v0(this.f115886b);
            }
        });
        this.binding = FragmentViewBindings.m42712e(this, new Function1<AdvancedSettingsFragment, FragmentExtendedSettingsBinding>() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentExtendedSettingsBinding.m107204a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.lastTitle = "";
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new FileChooserContract("*/*"), new ActivityResultCallback() { // from class: com.kursx.smartbook.settings.advanced.b
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                AdvancedSettingsFragment.m106934e0(this.f115888b, (Uri) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.backupChooser = activityResultLauncherRegisterForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public static final void m106934e0(AdvancedSettingsFragment advancedSettingsFragment, Uri uri) {
        if (uri != null) {
            advancedSettingsFragment.m106940t0(0);
            LifecycleOwner viewLifecycleOwner = advancedSettingsFragment.getViewLifecycleOwner();
            Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new AdvancedSettingsFragment$backupChooser$1$1(uri, advancedSettingsFragment, null), 3, null);
        }
    }

    /* JADX INFO: renamed from: g0 */
    private final FragmentExtendedSettingsBinding m106935g0() {
        return (FragmentExtendedSettingsBinding) this.binding.getValue(this, f115676F[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p0 */
    public final AdvancedSettingsViewModel m106936p0() {
        return (AdvancedSettingsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final void m106937q0(AdvancedSettingsFragment advancedSettingsFragment, View view) {
        FragmentKt.m39021a(advancedSettingsFragment).m38631X();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final void m106938r0(DropDown dropDown, Region[] regionArr, AdvancedSettingsFragment advancedSettingsFragment) {
        dropDown.getSpinner().setSelection(ArraysKt.m150928D0(regionArr, advancedSettingsFragment.m106948l0().mo101050a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s0 */
    public final void m106939s0(Uri uri) {
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("message/partial");
            intent.putExtra("android.intent.extra.EMAIL", new String[]{m106949m0().mo101051a("mail")});
            intent.putExtra("android.intent.extra.STREAM", uri);
            startActivity(Intent.createChooser(intent, getString(R.string.f117684Z)));
        } catch (ActivityNotFoundException unused) {
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            ContextExtensionsKt.m101033e(contextRequireContext, R.string.f117814n, 0, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public final void m106940t0(final int progress) {
        MaterialDialog materialDialog = this.waitingDialog;
        if (materialDialog != null) {
            Intrinsics.m151741g(materialDialog);
            if (materialDialog.isShowing()) {
                final MaterialDialog materialDialog2 = this.waitingDialog;
                if (materialDialog2 != null) {
                    final String string = requireContext().getString(R.string.f117847q5);
                    Intrinsics.m151743i(string, "getString(...)");
                    if (Intrinsics.m151739e(this.lastTitle, string + " " + progress + "%")) {
                        return;
                    }
                    this.lastTitle = string + " " + progress + "%";
                    materialDialog2.getCom.mbridge.msdk.MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW java.lang.String().post(new Runnable() { // from class: com.kursx.smartbook.settings.advanced.e
                        @Override // java.lang.Runnable
                        public final void run() {
                            AdvancedSettingsFragment.m106941u0(materialDialog2, string, progress);
                        }
                    });
                    return;
                }
                return;
            }
        }
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.m151742h(fragmentActivityRequireActivity, "null cannot be cast to non-null type com.kursx.smartbook.shared.BaseActivity");
        this.waitingDialog = ActivityExtensionsKt.m108703j((BaseActivity) fragmentActivityRequireActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final void m106941u0(MaterialDialog materialDialog, String str, int i3) {
        materialDialog.setTitle(str + " " + i3 + "%");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public static final AdvancedSettingsViewModel m106942v0(AdvancedSettingsFragment advancedSettingsFragment) {
        return advancedSettingsFragment.m106945i0().mo99725a();
    }

    /* JADX INFO: renamed from: f0 */
    public final Backends m106943f0() {
        Backends backends = this.backends;
        if (backends != null) {
            return backends;
        }
        Intrinsics.m151734B("backends");
        return null;
    }

    /* JADX INFO: renamed from: h0 */
    public final DirectoriesManager m106944h0() {
        DirectoriesManager directoriesManager = this.directoriesManager;
        if (directoriesManager != null) {
            return directoriesManager;
        }
        Intrinsics.m151734B("directoriesManager");
        return null;
    }

    /* JADX INFO: renamed from: i0 */
    public final AdvancedSettingsViewModel.Factory m106945i0() {
        AdvancedSettingsViewModel.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    /* JADX INFO: renamed from: j0 */
    public final InstalledFrom m106946j0() {
        InstalledFrom installedFrom = this.installedFrom;
        if (installedFrom != null) {
            return installedFrom;
        }
        Intrinsics.m151734B("installedFrom");
        return null;
    }

    /* JADX INFO: renamed from: k0 */
    public final Preferences m106947k0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final RegionManagerImpl m106948l0() {
        RegionManagerImpl regionManagerImpl = this.regionManager;
        if (regionManagerImpl != null) {
            return regionManagerImpl;
        }
        Intrinsics.m151734B("regionManager");
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    public final FirebaseRemoteConfig m106949m0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public final Router m106950n0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public final SettingsAdapter m106951o0() {
        SettingsAdapter settingsAdapter = this.settingsAdapter;
        if (settingsAdapter != null) {
            return settingsAdapter;
        }
        Intrinsics.m151734B("settingsAdapter");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0131  */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        int iIndexOf;
        String str;
        Intrinsics.m151744j(view, "view");
        RecyclerView recyclerView = (RecyclerView) view.findViewById(com.kursx.smartbook.settings.R.id.f115319P0);
        this.list = recyclerView;
        if (recyclerView == null) {
            Intrinsics.m151734B("list");
            recyclerView = null;
        }
        recyclerView.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView2 = this.list;
        if (recyclerView2 == null) {
            Intrinsics.m151734B("list");
            recyclerView2 = null;
        }
        recyclerView2.setAdapter(m106951o0());
        m106935g0().f116045h.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.settings.advanced.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                AdvancedSettingsFragment.m106937q0(this.f115889b, view2);
            }
        });
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C153672(null), 3, null);
        final List listM106040f = m106943f0().m106040f();
        View viewFindViewById = view.findViewById(com.kursx.smartbook.settings.R.id.f115401y0);
        Intrinsics.m151743i(viewFindViewById, "findViewById(...)");
        DropDown dropDown = (DropDown) viewFindViewById;
        View viewFindViewById2 = view.findViewById(com.kursx.smartbook.settings.R.id.f115395v0);
        Intrinsics.m151743i(viewFindViewById2, "findViewById(...)");
        final DropDown dropDown2 = (DropDown) viewFindViewById2;
        if (m106946j0().invoke() != InstalledFrom.Store.Rustore) {
            final Region[] regionArrM108434p = m106948l0().m108434p();
            Spinner spinner = dropDown2.getSpinner();
            Context context = dropDown2.getContext();
            int i3 = R.layout.f117453l;
            ArrayList arrayList = new ArrayList(regionArrM108434p.length);
            for (Region region : regionArrM108434p) {
                arrayList.add(StringExtensionsKt.m108767f(region.getId()));
            }
            spinner.setAdapter((SpinnerAdapter) new ArrayAdapter(context, i3, arrayList.toArray(new String[0])));
            dropDown2.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$onViewCreated$3$2
                @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
                public void onItemSelected(AdapterView parent, View view2, int position, long id) {
                    Intrinsics.m151744j(parent, "parent");
                    this.f115707b.m106947k0().m104931C(SBKey.REGION.f112659c, regionArrM108434p[position].getId());
                }
            });
            dropDown2.getSpinner().post(new Runnable() { // from class: com.kursx.smartbook.settings.advanced.d
                @Override // java.lang.Runnable
                public final void run() {
                    AdvancedSettingsFragment.m106938r0(dropDown2, regionArrM108434p, this);
                }
            });
        } else {
            ViewExtensionsKt.m108795p(dropDown2);
        }
        Spinner spinner2 = dropDown.getSpinner();
        Context context2 = dropDown.getContext();
        int i4 = R.layout.f117453l;
        String[] strArr = {dropDown.getContext().getString(R.string.f117859s)};
        List<String> list = listM106040f;
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m151055y(list, 10));
        for (String str2 : list) {
            Long lM106041i = m106943f0().m106041i(str2);
            if (lM106041i != null) {
                String str3 = str2 + " ping: " + lM106041i.longValue();
                if (str3 == null) {
                    str = str2;
                } else {
                    str = str3;
                }
            } else {
                str = str2;
            }
            arrayList2.add(StringsKt.m157963J(str, "https://", "", false, 4, null));
        }
        spinner2.setAdapter((SpinnerAdapter) new ArrayAdapter(context2, i4, ArraysKt.m150856K(strArr, arrayList2)));
        String strM104958u = m106947k0().m104958u(SBKey.TRANSLATION_DOMAIN.f112730c);
        if (strM104958u != null && (iIndexOf = listM106040f.indexOf(strM104958u)) != -1) {
            dropDown.getSpinner().setSelection(iIndexOf + 1);
        }
        dropDown.setOnItemSelectedListener(new OnItemSelectedListener() { // from class: com.kursx.smartbook.settings.advanced.AdvancedSettingsFragment$onViewCreated$4$4
            @Override // com.kursx.smartbook.shared.interfaces.OnItemSelectedListener, android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView parent, View view2, int position, long id) {
                Intrinsics.m151744j(parent, "parent");
                if (position == 0) {
                    this.f115709b.m106947k0().m104937I(SBKey.TRANSLATION_DOMAIN.f112730c);
                } else {
                    this.f115709b.m106947k0().m104931C(SBKey.TRANSLATION_DOMAIN.f112730c, (String) listM106040f.get(position - 1));
                }
            }
        });
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(this), null, null, new C153685(null), 3, null);
    }
}
