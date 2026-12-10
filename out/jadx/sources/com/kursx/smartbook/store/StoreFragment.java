package com.kursx.smartbook.store;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.applovin.sdk.AppLovinEventParameters;
import com.applovin.sdk.AppLovinEventTypes;
import com.google.gson.Gson;
import com.json.C13832nb;
import com.kursx.smartbook.auth.UserDialog;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.UserDto;
import com.kursx.smartbook.common.files.DirectoriesManager;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.server.response.PaymentResponse;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DateTime;
import com.kursx.smartbook.shared.DeepLinkFlow;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.DisplayManager;
import com.kursx.smartbook.shared.Email;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.SoftKeysPanel;
import com.kursx.smartbook.shared.extensions.ViewExtensionsKt;
import com.kursx.smartbook.shared.interfaces.DeviceIds;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.store.databinding.FragmentStoreBinding;
import com.kursx.smartbook.store.p223vm.StoreViewModel;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.File;
import java.util.Date;
import java.util.List;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import ru.yoomoney.sdk.kassa.payments.Checkout;
import ru.yoomoney.sdk.kassa.payments.TokenizationResult;
import ru.yoomoney.sdk.kassa.payments.checkoutParameters.PaymentMethodType;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000Þ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0007\u0018\u0000 ®\u00012\u00020\u00012\u00020\u0002:\u0002¯\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0007H\u0082@¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\u0011\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0013\u0010\u0004J\u000f\u0010\u0014\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0014\u0010\u0004J%\u0010\u0016\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u0019\u0010\u0018\u001a\u00020\u00072\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\tJ!\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u00192\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u001f\u0010\u0004J\u000f\u0010 \u001a\u00020\u0007H\u0016¢\u0006\u0004\b \u0010\u0004R\"\u0010(\u001a\u00020!8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R\"\u00100\u001a\u00020)8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\"\u00108\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u00103\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\"\u0010@\u001a\u0002098\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?R\"\u0010H\u001a\u00020A8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E\"\u0004\bF\u0010GR\"\u0010P\u001a\u00020I8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR\"\u0010X\u001a\u00020Q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bR\u0010S\u001a\u0004\bT\u0010U\"\u0004\bV\u0010WR\"\u0010`\u001a\u00020Y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]\"\u0004\b^\u0010_R\"\u0010h\u001a\u00020a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bb\u0010c\u001a\u0004\bd\u0010e\"\u0004\bf\u0010gR\"\u0010p\u001a\u00020i8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bj\u0010k\u001a\u0004\bl\u0010m\"\u0004\bn\u0010oR\"\u0010x\u001a\u00020q8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\br\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010wR#\u0010\u0080\u0001\u001a\u00020y8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bz\u0010{\u001a\u0004\b|\u0010}\"\u0004\b~\u0010\u007fR*\u0010\u0088\u0001\u001a\u00030\u0081\u00018\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0006\b\u0082\u0001\u0010\u0083\u0001\u001a\u0006\b\u0084\u0001\u0010\u0085\u0001\"\u0006\b\u0086\u0001\u0010\u0087\u0001R9\u0010\u0091\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0089\u00018\u0006@\u0006X\u0087.¢\u0006\u001f\n\u0006\b\u008a\u0001\u0010\u008b\u0001\u0012\u0005\b\u0090\u0001\u0010\u0004\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001\"\u0006\b\u008e\u0001\u0010\u008f\u0001R!\u0010\u0097\u0001\u001a\u00030\u0092\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0093\u0001\u0010\u0094\u0001\u001a\u0006\b\u0095\u0001\u0010\u0096\u0001R\u0018\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082.¢\u0006\b\n\u0006\b\u0098\u0001\u0010\u0099\u0001R)\u0010\u009f\u0001\u001a\u0014\u0012\u000f\u0012\r \u009c\u0001*\u0005\u0018\u00010\u009b\u00010\u009b\u00010\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u009d\u0001\u0010\u009e\u0001R)\u0010¢\u0001\u001a\u0014\u0012\u000f\u0012\r \u009c\u0001*\u0005\u0018\u00010 \u00010 \u00010\u009a\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¡\u0001\u0010\u009e\u0001R!\u0010¨\u0001\u001a\u00030£\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b¤\u0001\u0010¥\u0001\u001a\u0006\b¦\u0001\u0010§\u0001R\u001f\u0010\u00ad\u0001\u001a\n\u0012\u0005\u0012\u00030ª\u00010©\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b«\u0001\u0010¬\u0001¨\u0006°\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreFragment;", "Landroidx/fragment/app/Fragment;", "Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;", "<init>", "()V", "", AppLovinEventParameters.PRODUCT_IDENTIFIER, "", "J0", "(Ljava/lang/String;)V", "H0", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lcom/kursx/smartbook/store/StoreAdapter;", "listAdapter", "", "Lcom/kursx/smartbook/store/StoreItem;", "premiumItems", "K0", "(Lcom/kursx/smartbook/store/StoreAdapter;Ljava/util/List;)V", "G0", "I0", "subscriptionItems", "L0", AppLovinEventTypes.USER_VIEWED_PRODUCT, "M0", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onGlobalLayout", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "h", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "v0", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "setRegionManager", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "regionManager", "Lcom/kursx/smartbook/prefs/Preferences;", "i", "Lcom/kursx/smartbook/prefs/Preferences;", "u0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "j", "Lcom/kursx/smartbook/shared/PurchasesChecker;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/EncrDataImpl;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/shared/EncrDataImpl;", "getEncrData", "()Lcom/kursx/smartbook/shared/EncrDataImpl;", "setEncrData", "(Lcom/kursx/smartbook/shared/EncrDataImpl;)V", "encrData", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "l", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "q0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "m", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "w0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/routing/Router;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/routing/Router;", "x0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/auth/UserDialog;", "o", "Lcom/kursx/smartbook/auth/UserDialog;", "z0", "()Lcom/kursx/smartbook/auth/UserDialog;", "setUserDialog", "(Lcom/kursx/smartbook/auth/UserDialog;)V", "userDialog", "Lcom/kursx/smartbook/common/files/DirectoriesManager;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/common/files/DirectoriesManager;", "getDirectoriesManager", "()Lcom/kursx/smartbook/common/files/DirectoriesManager;", "setDirectoriesManager", "(Lcom/kursx/smartbook/common/files/DirectoriesManager;)V", "directoriesManager", "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "getDeviceIds", "()Lcom/kursx/smartbook/shared/interfaces/DeviceIds;", "setDeviceIds", "(Lcom/kursx/smartbook/shared/interfaces/DeviceIds;)V", "deviceIds", "Lcom/kursx/smartbook/store/StoreListItems;", "r", "Lcom/kursx/smartbook/store/StoreListItems;", "y0", "()Lcom/kursx/smartbook/store/StoreListItems;", "setStoreListItems", "(Lcom/kursx/smartbook/store/StoreListItems;)V", "storeListItems", "Lcom/kursx/smartbook/store/DownloadVideos;", "s", "Lcom/kursx/smartbook/store/DownloadVideos;", "s0", "()Lcom/kursx/smartbook/store/DownloadVideos;", "setDownloadVideos", "(Lcom/kursx/smartbook/store/DownloadVideos;)V", "downloadVideos", "Lcom/kursx/smartbook/shared/DeepLinkFlow;", "t", "Lcom/kursx/smartbook/shared/DeepLinkFlow;", "getSuccessPaymentFlow", "()Lcom/kursx/smartbook/shared/DeepLinkFlow;", "setSuccessPaymentFlow", "(Lcom/kursx/smartbook/shared/DeepLinkFlow;)V", "successPaymentFlow", "Ljavax/inject/Provider;", "u", "Ljavax/inject/Provider;", "t0", "()Ljavax/inject/Provider;", "setEmailProvider", "(Ljavax/inject/Provider;)V", "getEmailProvider$annotations", "emailProvider", "Lcom/kursx/smartbook/store/vm/StoreViewModel;", "v", "Lkotlin/Lazy;", "A0", "()Lcom/kursx/smartbook/store/vm/StoreViewModel;", "viewModel", "w", "Lcom/kursx/smartbook/store/StoreAdapter;", "Landroidx/activity/result/ActivityResultLauncher;", "Lcom/kursx/smartbook/store/ConfirmationContract$Dto;", "kotlin.jvm.PlatformType", "x", "Landroidx/activity/result/ActivityResultLauncher;", "yooMoneyConfirmationLauncher", "Lcom/kursx/smartbook/store/YooMoneyContract$Dto;", "y", "yooMoneyContract", "Lcom/kursx/smartbook/store/databinding/FragmentStoreBinding;", "z", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "r0", "()Lcom/kursx/smartbook/store/databinding/FragmentStoreBinding;", "binding", "Lkotlinx/coroutines/flow/MutableStateFlow;", "", "A", "Lkotlinx/coroutines/flow/MutableStateFlow;", "restrictedAccessFlow", "B", "Companion", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class StoreFragment extends Hilt_StoreFragment implements ViewTreeObserver.OnGlobalLayoutListener {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private final MutableStateFlow restrictedAccessFlow;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public EncrDataImpl encrData;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public UserDialog userDialog;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public DirectoriesManager directoriesManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public DeviceIds deviceIds;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public StoreListItems storeListItems;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public DownloadVideos downloadVideos;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public DeepLinkFlow successPaymentFlow;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public Provider emailProvider;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private StoreAdapter listAdapter;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final ActivityResultLauncher yooMoneyConfirmationLauncher;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final ActivityResultLauncher yooMoneyContract;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: C */
    static final /* synthetic */ KProperty[] f119134C = {Reflection.m151775j(new PropertyReference1Impl(StoreFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/store/databinding/FragmentStoreBinding;", 0))};

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: loaded from: classes13.dex */
    @Metadata(m150670d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Jw\u0010\u0014\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u0013\u0018\u00010\u00120\u00112\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00042\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00042\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00042\u000e\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00042\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0004¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m150671d2 = {"Lcom/kursx/smartbook/store/StoreFragment$Companion;", "", "<init>", "()V", "Lkotlin/Lazy;", "Landroid/content/Context;", "context", "Lcom/kursx/smartbook/store/vm/StoreViewModel;", "viewModel", "Lcom/kursx/smartbook/shared/routing/Router;", "router", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "", "email", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "purchasesChecker", "Landroidx/activity/result/ActivityResultCallback;", "Lkotlin/Pair;", "Lru/yoomoney/sdk/kassa/payments/TokenizationResult;", "f", "(Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;Lkotlin/Lazy;)Landroidx/activity/result/ActivityResultCallback;", "store_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: loaded from: classes7.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f119155a;

            static {
                int[] iArr = new int[PaymentMethodType.values().length];
                try {
                    iArr[PaymentMethodType.GOOGLE_PAY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[PaymentMethodType.YOO_MONEY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[PaymentMethodType.BANK_CARD.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[PaymentMethodType.SBP.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[PaymentMethodType.SBERBANK.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f119155a = iArr;
            }
        }

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final void m109450g(Lazy lazy, final Lazy lazy2, final Lazy lazy3, final Lazy lazy4, final Lazy lazy5, final Lazy lazy6, final Pair pair) {
            if (pair == null) {
                return;
            }
            ((StoreViewModel) lazy.getValue()).m109606I(((TokenizationResult) pair.m150682f()).getPaymentMethodType(), ((TokenizationResult) pair.m150682f()).getPaymentToken(), (String) pair.m150681e(), new Function1() { // from class: com.kursx.smartbook.store.b0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StoreFragment.Companion.m109451h(pair, lazy2, lazy3, lazy4, lazy5, (PaymentResponse) obj);
                }
            }, new Function1() { // from class: com.kursx.smartbook.store.c0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StoreFragment.Companion.m109454k(lazy3, pair, lazy2, lazy4, lazy6, (Throwable) obj);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX INFO: renamed from: h */
        public static final Unit m109451h(Pair pair, Lazy lazy, final Lazy lazy2, final Lazy lazy3, final Lazy lazy4, PaymentResponse response) {
            String str;
            MaterialDialog materialDialogM108236g;
            MaterialDialog materialDialogM43401q;
            MaterialDialog materialDialogM43401q2;
            PaymentResponse.Response.CancellationDetails cancellationDetails;
            PaymentResponse.Response.Confirmation confirmation;
            Intrinsics.m151744j(response, "response");
            try {
                PaymentResponse.Response response2 = (PaymentResponse.Response) new Gson().m87082m(response.getResponse(), PaymentResponse.Response.class);
                String confirmationUrl = (response2 == null || (confirmation = response2.getConfirmation()) == null) ? null : confirmation.getConfirmationUrl();
                String reason = (response2 == null || (cancellationDetails = response2.getCancellationDetails()) == null) ? null : cancellationDetails.getReason();
                if (reason != null) {
                    switch (reason.hashCode()) {
                        case -1865964022:
                            str = !reason.equals("canceled_by_merchant") ? "Причина: " + new Gson().m87090v(response2.getCancellationDetails()) : "Платеж отменен по API при оплате в две стадии";
                            break;
                        case -1705166633:
                            if (reason.equals("3d_secure_failed")) {
                                str = "Не пройдена аутентификация по 3-D Secure";
                            }
                            break;
                        case -1282555461:
                            if (reason.equals("fraud_suspected")) {
                                str = "Платеж заблокирован из-за подозрения в мошенничестве";
                            }
                            break;
                        case -952840277:
                            if (reason.equals("invalid_csc")) {
                                str = "Неправильно указан код CVV2 (CVC2, CID)";
                            }
                            break;
                        case -548786246:
                            if (reason.equals("call_issuer")) {
                                str = "Оплата данным платежным средством отклонена по неизвестным причинам";
                            }
                            break;
                        case -120457648:
                            if (reason.equals("identification_required")) {
                                str = "Превышены ограничения на платежи для кошелька ЮMoney";
                            }
                            break;
                        case -595312:
                            if (reason.equals("country_forbidden")) {
                                str = "Нельзя заплатить банковской картой, выпущенной в этой стране. Так как на экране Настройки - Расширенные настройки у вас выбран российский регион - вам доступны только российские карты";
                            }
                            break;
                        case 187827452:
                            if (reason.equals("payment_method_limit_exceeded")) {
                                str = "Исчерпан лимит платежей для данного платежного средства или магазина";
                            }
                            break;
                        case 450371154:
                            if (reason.equals("deal_expired")) {
                                str = "Закончился срок жизни сделки";
                            }
                            break;
                        case 473148063:
                            if (reason.equals("general_decline")) {
                                str = "Причина не детализирована";
                            }
                            break;
                        case 662004288:
                            if (reason.equals("expired_on_capture")) {
                                str = "Истек срок списания оплаты";
                            }
                            break;
                        case 759357712:
                            if (reason.equals("invalid_card_number")) {
                                str = "Неправильно указан номер карты";
                            }
                            break;
                        case 793693591:
                            if (reason.equals("unsupported_mobile_operator")) {
                                str = " Нельзя заплатить с номера телефона этого мобильного оператора";
                            }
                            break;
                        case 916766075:
                            if (reason.equals("expired_on_confirmation")) {
                                str = "Истек срок подтверждения";
                            }
                            break;
                        case 1191768110:
                            if (reason.equals("permission_revoked")) {
                                str = "Нельзя провести безакцептное списание: пользователь отозвал разрешение на автоплатежи";
                            }
                            break;
                        case 1208900554:
                            if (reason.equals("issuer_unavailable")) {
                                str = "Организация, выпустившая платежное средство, недоступна";
                            }
                            break;
                        case 1436462559:
                            if (reason.equals("internal_timeout")) {
                                str = "Технические неполадки на стороне ЮKassa";
                            }
                            break;
                        case 1448130806:
                            if (reason.equals("card_expired")) {
                                str = "Истек срок действия банковской карты";
                            }
                            break;
                        case 1705388818:
                            if (reason.equals("insufficient_funds")) {
                                str = "Не хватает денег для оплаты";
                            }
                            break;
                        case 2105199744:
                            if (reason.equals("payment_method_restricted")) {
                                str = "Запрещены операции данным платежным средством";
                            }
                            break;
                        default:
                            break;
                    }
                } else {
                    str = "";
                }
                String str2 = "Платеж отменен: " + str;
                int i3 = WhenMappings.f119155a[((TokenizationResult) pair.m150682f()).getPaymentMethodType().ordinal()];
                if (i3 != 1) {
                    if (i3 != 2 && i3 != 3 && i3 != 4) {
                        if (i3 != 5) {
                            throw new NoWhenBranchMatchedException();
                        }
                        if (confirmationUrl != null) {
                            Router.DefaultImpls.m108933b((Router) lazy.getValue(), confirmationUrl, null, 2, null);
                        } else if ((response2 != null ? response2.getCancellationDetails() : null) != null) {
                            MaterialDialog materialDialogM108236g2 = DialogBuilder.f117290a.m108236g((Context) lazy2.getValue(), str2);
                            if (materialDialogM108236g2 != null && (materialDialogM43401q2 = MaterialDialog.m43401q(materialDialogM108236g2, Integer.valueOf(com.kursx.smartbook.shared.R.string.f117564L5), null, new Function1() { // from class: com.kursx.smartbook.store.e0
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return StoreFragment.Companion.m109453j(lazy2, lazy3, lazy4, (MaterialDialog) obj);
                                }
                            }, 2, null)) != null) {
                                materialDialogM43401q2.show();
                            }
                        } else {
                            DialogBuilder.f117290a.m108238l((Context) lazy2.getValue(), "Подтвердите платеж в приложении Сбербанк Онлайн. После этого перезагрузите Smart Book. Если у вас возникнут проблемы или вопросы - напишите на kursxinc@gmail.com");
                        }
                    } else if (confirmationUrl != null) {
                        Router.DefaultImpls.m108933b((Router) lazy.getValue(), confirmationUrl, null, 2, null);
                    } else if ((response2 != null ? response2.getCancellationDetails() : null) != null && (materialDialogM108236g = DialogBuilder.f117290a.m108236g((Context) lazy2.getValue(), str2)) != null && (materialDialogM43401q = MaterialDialog.m43401q(materialDialogM108236g, Integer.valueOf(com.kursx.smartbook.shared.R.string.f117564L5), null, new Function1() { // from class: com.kursx.smartbook.store.d0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return StoreFragment.Companion.m109452i(lazy2, lazy3, lazy4, (MaterialDialog) obj);
                        }
                    }, 2, null)) != null) {
                        materialDialogM43401q.show();
                    }
                }
            } catch (Throwable th) {
                LoggerKt.m108356c(th, null, 2, null);
            }
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: i */
        public static final Unit m109452i(Lazy lazy, Lazy lazy2, Lazy lazy3, MaterialDialog it) {
            Intrinsics.m151744j(it, "it");
            Email.m108243b(Email.f117299a, (Context) lazy.getValue(), (FirebaseRemoteConfig) lazy2.getValue(), (PurchasesChecker) lazy3.getValue(), null, 8, null);
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: j */
        public static final Unit m109453j(Lazy lazy, Lazy lazy2, Lazy lazy3, MaterialDialog it) {
            Intrinsics.m151744j(it, "it");
            Email.m108243b(Email.f117299a, (Context) lazy.getValue(), (FirebaseRemoteConfig) lazy2.getValue(), (PurchasesChecker) lazy3.getValue(), null, 8, null);
            return Unit.f175455a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: k */
        public static final Unit m109454k(Lazy lazy, Pair pair, Lazy lazy2, Lazy lazy3, Lazy lazy4, Throwable e3) {
            String str;
            Intrinsics.m151744j(e3, "e");
            Context context = (Context) lazy.getValue();
            String message = e3.getMessage();
            if (message == null) {
                message = "Payment Error";
            }
            ContextExtensionsKt.m101034f(context, message, 0, 2, null);
            String str2 = (String) pair.m150681e();
            if (Intrinsics.m151739e(str2, Product.SUBSCRIPTION.mo108386d())) {
                str = "subscription/month";
            } else if (Intrinsics.m151739e(str2, Product.YEAR_SUBSCRIPTION.mo108386d()) || Intrinsics.m151739e(str2, Product.YEAR_SUBSCRIPTION_1.mo108386d())) {
                str = "subscription/year";
            } else if (Intrinsics.m151739e(str2, Product.PREMIUM.mo108386d())) {
                str = "premium";
            } else {
                str = Intrinsics.m151739e(str2, Product.REWORD_PREMIUM.mo108386d()) ? "premium/reword" : null;
            }
            if (str != null) {
                Router.DefaultImpls.m108933b((Router) lazy2.getValue(), ((FirebaseRemoteConfig) lazy3.getValue()).getUrl() + "/payments/" + str + "?email=" + lazy4.getValue(), null, 2, null);
            }
            return Unit.f175455a;
        }

        /* JADX INFO: renamed from: f */
        public final ActivityResultCallback m109455f(final Lazy context, final Lazy viewModel, final Lazy router, final Lazy remoteConfig, final Lazy email, final Lazy purchasesChecker) {
            Intrinsics.m151744j(context, "context");
            Intrinsics.m151744j(viewModel, "viewModel");
            Intrinsics.m151744j(router, "router");
            Intrinsics.m151744j(remoteConfig, "remoteConfig");
            Intrinsics.m151744j(email, "email");
            Intrinsics.m151744j(purchasesChecker, "purchasesChecker");
            return new ActivityResultCallback() { // from class: com.kursx.smartbook.store.a0
                @Override // androidx.view.result.ActivityResultCallback
                public final void onActivityResult(Object obj) {
                    StoreFragment.Companion.m109450g(viewModel, router, context, remoteConfig, purchasesChecker, email, (Pair) obj);
                }
            };
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f119156a;

        static {
            int[] iArr = new int[PaymentMethodType.values().length];
            try {
                iArr[PaymentMethodType.GOOGLE_PAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PaymentMethodType.YOO_MONEY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PaymentMethodType.BANK_CARD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PaymentMethodType.SBP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PaymentMethodType.SBERBANK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f119156a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.kursx.smartbook.store.StoreFragment$onViewCreated$10 */
    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.store.StoreFragment$onViewCreated$10", m151441f = "StoreFragment.kt", m151442l = {376}, m151443m = "invokeSuspend")
    static final class C1577910 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f119179l;

        /* JADX INFO: renamed from: com.kursx.smartbook.store.StoreFragment$onViewCreated$10$1, reason: invalid class name */
        /* JADX INFO: loaded from: classes12.dex */
        @Metadata(m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
        /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<Continuation<? super Unit>, Object>, SuspendFunction {
            AnonymousClass1(Object obj) {
                super(1, obj, StoreFragment.class, "refreshScreen", "refreshScreen(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Continuation continuation) {
                return ((StoreFragment) this.receiver).m109400H0(continuation);
            }
        }

        C1577910(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StoreFragment.this.new C1577910(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C1577910) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f119179l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                PurchasesChecker purchasesCheckerM109435d = StoreFragment.this.m109435d();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(StoreFragment.this);
                this.f119179l = 1;
                if (purchasesCheckerM109435d.mo108406e(anonymousClass1, this) == objF) {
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

    /* JADX INFO: renamed from: com.kursx.smartbook.store.StoreFragment$onViewCreated$9 */
    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.store.StoreFragment$onViewCreated$9", m151441f = "StoreFragment.kt", m151442l = {372}, m151443m = "invokeSuspend")
    static final class C157809 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        int f119183l;

        C157809(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return StoreFragment.this.new C157809(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C157809) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f119183l;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                DownloadVideos downloadVideosM109437s0 = StoreFragment.this.m109437s0();
                this.f119183l = 1;
                if (downloadVideosM109437s0.invoke(this) == objF) {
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

    public StoreFragment() {
        super(R.layout.f119066a);
        final Function0 function0 = null;
        this.viewModel = FragmentViewModelLazyKt.m31182c(this, Reflection.m151767b(StoreViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.store.StoreFragment$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                ViewModelStore viewModelStore = this.requireActivity().getViewModelStore();
                Intrinsics.m151743i(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.store.StoreFragment$special$$inlined$activityViewModels$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                if (function1 != null && (creationExtras = (CreationExtras) function1.invoke()) != null) {
                    return creationExtras;
                }
                CreationExtras defaultViewModelCreationExtras = this.requireActivity().getDefaultViewModelCreationExtras();
                Intrinsics.m151743i(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
                return defaultViewModelCreationExtras;
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.store.StoreFragment$special$$inlined$activityViewModels$default$3
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                ViewModelProvider.Factory defaultViewModelProviderFactory = this.requireActivity().getDefaultViewModelProviderFactory();
                Intrinsics.m151743i(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new ConfirmationContract(), new ActivityResultCallback() { // from class: com.kursx.smartbook.store.o
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                StoreFragment.m109406N0(this.f119424b, (Triple) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.yooMoneyConfirmationLauncher = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new YooMoneyContract(), new ActivityResultCallback() { // from class: com.kursx.smartbook.store.q
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                StoreFragment.m109407O0(this.f119426b, (Pair) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.yooMoneyContract = activityResultLauncherRegisterForActivityResult2;
        this.binding = FragmentViewBindings.m42712e(this, new Function1<StoreFragment, FragmentStoreBinding>() { // from class: com.kursx.smartbook.store.StoreFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentStoreBinding.m109549a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.restrictedAccessFlow = StateFlowKt.m159308a(Boolean.FALSE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public final StoreViewModel m109393A0() {
        return (StoreViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final Unit m109394B0(StoreFragment storeFragment) {
        storeFragment.restrictedAccessFlow.setValue(Boolean.TRUE);
        storeFragment.m109434r0().f119346f.smoothScrollToPosition(0);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final void m109395C0(StoreFragment storeFragment, View view) {
        if (((Boolean) storeFragment.restrictedAccessFlow.getValue()).booleanValue()) {
            StoreViewModel.m109583D(storeFragment.m109393A0(), Product.PREMIUM, null, storeFragment.yooMoneyContract, 2, null);
        } else {
            StoreViewModel.m109583D(storeFragment.m109393A0(), storeFragment.m109393A0().m109607J(), null, storeFragment.yooMoneyContract, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public static final Unit m109396D0(StoreFragment storeFragment, int i3) {
        if (storeFragment.isAdded()) {
            storeFragment.m109434r0().f119344d.getLayoutParams().height = i3;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static final Unit m109397E0(StoreFragment storeFragment, int i3) {
        if (storeFragment.isAdded()) {
            storeFragment.m109434r0().f119349i.getLayoutParams().height = i3;
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F0 */
    public static final Unit m109398F0(StoreFragment storeFragment, StoreItem.PageItem item) {
        Intrinsics.m151744j(item, "item");
        String videoLink = item.getVideoLink();
        if (videoLink != null) {
            Router.DefaultImpls.m108933b(storeFragment.m109442x0(), videoLink, null, 2, null);
        } else {
            File video = item.getVideo();
            if (video != null) {
                Router routerM109442x0 = storeFragment.m109442x0();
                String string = storeFragment.getString(item.getTitle());
                Intrinsics.m151743i(string, "getString(...)");
                String description = item.getDescription();
                String name = video.getName();
                Intrinsics.m151743i(name, "getName(...)");
                Router.DefaultImpls.m108935d(routerM109442x0, new Router.BottomSheet.StoreVideo(string, description, name), null, 2, null);
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:28:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:34:0x00da  */
    /* JADX WARN: Code duplicated, block: B:48:0x012c  */
    /* JADX INFO: renamed from: G0 */
    public final void m109399G0() {
        boolean zAfter;
        boolean z2;
        boolean z3;
        boolean z4;
        String subscriptionEnd;
        String email;
        m109434r0().f119343c.setBackgroundColor(ContextCompat.getColor(requireContext(), com.kursx.smartbook.res.R.color.f114190b));
        TextView subscriptionTrial = m109434r0().f119347g;
        Intrinsics.m151743i(subscriptionTrial, "subscriptionTrial");
        ViewExtensionsKt.m108795p(subscriptionTrial);
        PurchasesChecker purchasesCheckerM109435d = m109435d();
        Profile profile = purchasesCheckerM109435d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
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
        boolean z5 = true;
        if (zAfter) {
            z2 = true;
        } else {
            final Product product = Product.SUBSCRIPTION;
            final EncrDataImpl encrDataImplMo108403b = purchasesCheckerM109435d.getSecretPrefs();
            if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$refreshPremiumButton$$inlined$isPremium$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(PurchasesChecker purchasesChecker) {
                    Intrinsics.m151744j(purchasesChecker, "<this>");
                    return Boolean.valueOf(encrDataImplMo108403b.getPreferences().m119168p(product.mo108387e(), false));
                }
            }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                z2 = true;
            } else {
                final Product product2 = Product.HALF_YEAR_SUBSCRIPTION;
                final EncrDataImpl encrDataImplMo108403b2 = purchasesCheckerM109435d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$refreshPremiumButton$$inlined$isPremium$2
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b2.getPreferences().m119168p(product2.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                    z2 = true;
                } else {
                    final Product product3 = Product.YEAR_SUBSCRIPTION;
                    final EncrDataImpl encrDataImplMo108403b3 = purchasesCheckerM109435d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$refreshPremiumButton$$inlined$isPremium$3
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b3.getPreferences().m119168p(product3.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                        z2 = true;
                    } else {
                        final Product product4 = Product.YEAR_SUBSCRIPTION_1;
                        final EncrDataImpl encrDataImplMo108403b4 = purchasesCheckerM109435d.getSecretPrefs();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$refreshPremiumButton$$inlined$isPremium$4
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                return Boolean.valueOf(encrDataImplMo108403b4.getPreferences().m119168p(product4.mo108387e(), false));
                            }
                        }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                    }
                }
            }
        }
        if (!z2) {
            final Product product5 = Product.PREMIUM;
            Product product6 = Product.OFFLINE;
            if (product5 == product6 && purchasesCheckerM109435d.getRegionManager().m108431m()) {
                z3 = true;
            } else {
                final EncrDataImpl encrDataImplMo108403b5 = purchasesCheckerM109435d.getSecretPrefs();
                if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$refreshPremiumButton$$inlined$isPremium$5
                    @Override // kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(PurchasesChecker purchasesChecker) {
                        Intrinsics.m151744j(purchasesChecker, "<this>");
                        return Boolean.valueOf(encrDataImplMo108403b5.getPreferences().m119168p(product5.mo108387e(), false));
                    }
                }.invoke(purchasesCheckerM109435d)).booleanValue() || ((Boolean) purchasesCheckerM109435d.getSecretPrefs().m108259n(product5).invoke(purchasesCheckerM109435d)).booleanValue()) {
                    z3 = true;
                } else {
                    final Profile profile2 = purchasesCheckerM109435d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$refreshPremiumButton$$inlined$isPremium$6
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            String purchases;
                            List listO0;
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            UserDto userDto3 = (UserDto) profile2.getUser().getValue();
                            return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product5.mo108386d()));
                        }
                    }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                }
            }
            if (!z3) {
                final Product product7 = Product.REWORD_PREMIUM;
                if (product7 == product6 && purchasesCheckerM109435d.getRegionManager().m108431m()) {
                    z4 = true;
                } else {
                    final EncrDataImpl encrDataImplMo108403b6 = purchasesCheckerM109435d.getSecretPrefs();
                    if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$refreshPremiumButton$$inlined$isPremium$7
                        @Override // kotlin.jvm.functions.Function1
                        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                        public final Boolean invoke(PurchasesChecker purchasesChecker) {
                            Intrinsics.m151744j(purchasesChecker, "<this>");
                            return Boolean.valueOf(encrDataImplMo108403b6.getPreferences().m119168p(product7.mo108387e(), false));
                        }
                    }.invoke(purchasesCheckerM109435d)).booleanValue() || ((Boolean) purchasesCheckerM109435d.getSecretPrefs().m108259n(product7).invoke(purchasesCheckerM109435d)).booleanValue()) {
                        z4 = true;
                    } else {
                        final Profile profile3 = purchasesCheckerM109435d.getCom.google.android.gms.common.Scopes.PROFILE java.lang.String();
                        if (((Boolean) new Function1<PurchasesChecker, Boolean>() { // from class: com.kursx.smartbook.store.StoreFragment$refreshPremiumButton$$inlined$isPremium$8
                            @Override // kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(PurchasesChecker purchasesChecker) {
                                String purchases;
                                List listO0;
                                Intrinsics.m151744j(purchasesChecker, "<this>");
                                UserDto userDto3 = (UserDto) profile3.getUser().getValue();
                                return Boolean.valueOf((userDto3 == null || (purchases = userDto3.getPurchases()) == null || (listO0 = StringsKt.m157995O0(purchases, new String[]{StringUtils.COMMA}, false, 0, 6, null)) == null) ? false : listO0.contains(product7.mo108386d()));
                            }
                        }.invoke(purchasesCheckerM109435d)).booleanValue()) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                    }
                }
                if (!z4) {
                    z5 = false;
                }
            }
        }
        if (z5) {
            m109434r0().f119343c.getLayoutParams().height = 0;
            m109434r0().f119345e.setText(getString(com.kursx.smartbook.shared.R.string.f117612R));
            return;
        }
        m109434r0().f119343c.getLayoutParams().height = -2;
        m109434r0().f119345e.setText(getString(com.kursx.smartbook.shared.R.string.f117612R) + " " + m109393A0().m109612P(Product.PREMIUM));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public final Object m109400H0(Continuation continuation) {
        Object objM158288g = BuildersKt.m158288g(Dispatchers.m158455c(), new StoreFragment$refreshScreen$2(this, null), continuation);
        return objM158288g == IntrinsicsKt.m151432f() ? objM158288g : Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I0 */
    public final void m109401I0() {
        m109434r0().f119343c.getLayoutParams().height = -2;
        m109434r0().f119343c.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.f119031a));
        m109434r0().f119345e.setText(m109393A0().m109614S());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J0 */
    public final void m109402J0(String sku) {
        String str;
        if (Intrinsics.m151739e(sku, Product.SUBSCRIPTION.mo108386d())) {
            str = "subscription/month";
        } else if (Intrinsics.m151739e(sku, Product.YEAR_SUBSCRIPTION.mo108386d()) || Intrinsics.m151739e(sku, Product.YEAR_SUBSCRIPTION_1.mo108386d())) {
            str = "subscription/year";
        } else if (Intrinsics.m151739e(sku, Product.PREMIUM.mo108386d())) {
            str = "premium";
        } else {
            str = Intrinsics.m151739e(sku, Product.REWORD_PREMIUM.mo108386d()) ? "premium/reword" : null;
        }
        if (str != null) {
            Router.DefaultImpls.m108933b(m109442x0(), m109441w0().getUrl() + "/payments/" + str + "?email=" + m109438t0().get(), null, 2, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K0 */
    public final void m109403K0(StoreAdapter listAdapter, List premiumItems) {
        listAdapter.m109392p(premiumItems);
        m109399G0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L0 */
    public final void m109404L0(StoreAdapter listAdapter, List subscriptionItems) {
        listAdapter.m109392p(subscriptionItems);
        m109401I0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:8:0x002c  */
    /* JADX INFO: renamed from: M0 */
    public final void m109405M0(String product) {
        String str;
        if (isAdded()) {
            DialogBuilder dialogBuilder = DialogBuilder.f117290a;
            Context contextRequireContext = requireContext();
            Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
            String string = getString(com.kursx.smartbook.shared.R.string.f117919y5);
            if (product != null) {
                str = ": " + product;
                if (str == null) {
                    str = "";
                }
            } else {
                str = "";
            }
            dialogBuilder.m108238l(contextRequireContext, string + str);
            LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), null, null, new StoreFragment$showSuccess$2(this, null), 3, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N0 */
    public static final void m109406N0(StoreFragment storeFragment, Triple triple) {
        String str = (String) triple.getFirst();
        int iIntValue = ((Number) triple.getSecond()).intValue();
        Intent intent = (Intent) triple.getThird();
        if (iIntValue == -1) {
            storeFragment.m109393A0().m109613R();
            return;
        }
        if (iIntValue == 0) {
            storeFragment.m109393A0().m109613R();
            return;
        }
        String str2 = null;
        if (iIntValue != 1) {
            LoggerKt.m108356c(new YooException(String.valueOf(iIntValue)), null, 2, null);
            storeFragment.m109402J0(str);
            return;
        }
        if (intent != null) {
            str2 = intent.getIntExtra(Checkout.EXTRA_ERROR_CODE, -123) + intent.getStringExtra(Checkout.EXTRA_ERROR_DESCRIPTION) + intent.getStringExtra(Checkout.EXTRA_ERROR_FAILING_URL);
        }
        YooException yooException = new YooException("1");
        if (str2 == null) {
            str2 = "null";
        }
        LoggerKt.m108355b(yooException, str2);
        storeFragment.m109402J0(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O0 */
    public static final void m109407O0(final StoreFragment storeFragment, final Pair pair) {
        if (pair == null) {
            return;
        }
        final PaymentMethodType paymentMethodType = ((TokenizationResult) pair.m150682f()).getPaymentMethodType();
        storeFragment.m109393A0().m109606I(paymentMethodType, ((TokenizationResult) pair.m150682f()).getPaymentToken(), (String) pair.m150681e(), new Function1() { // from class: com.kursx.smartbook.store.x
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StoreFragment.m109408P0(this.f119506b, pair, paymentMethodType, (PaymentResponse) obj);
            }
        }, new Function1() { // from class: com.kursx.smartbook.store.y
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StoreFragment.m109411S0(this.f119509b, pair, (Throwable) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:97:0x0170  */
    /* JADX WARN: Instruction removed from duplicated block: B:97:0x0170, please report this as an issue */
    /* JADX INFO: renamed from: P0 */
    public static final Unit m109408P0(final StoreFragment storeFragment, Pair pair, PaymentMethodType paymentMethodType, PaymentResponse response) {
        String str;
        MaterialDialog materialDialogM43401q;
        MaterialDialog materialDialogM43401q2;
        PaymentResponse.Response.CancellationDetails cancellationDetails;
        PaymentResponse.Response.Confirmation confirmation;
        Intrinsics.m151744j(response, "response");
        PaymentResponse.Response response2 = (PaymentResponse.Response) new Gson().m87082m(response.getResponse(), PaymentResponse.Response.class);
        String confirmationUrl = (response2 == null || (confirmation = response2.getConfirmation()) == null) ? null : confirmation.getConfirmationUrl();
        if (confirmationUrl != null) {
            storeFragment.yooMoneyConfirmationLauncher.m420a(new ConfirmationContract.Dto((String) pair.m150681e(), storeFragment.m109441w0().mo101051a("auth_client_id"), storeFragment.m109441w0().mo101051a("shop_id"), confirmationUrl, paymentMethodType));
        } else {
            String reason = (response2 == null || (cancellationDetails = response2.getCancellationDetails()) == null) ? null : cancellationDetails.getReason();
            if (reason != null) {
                switch (reason) {
                    case "canceled_by_merchant":
                        str = "Платеж отменен по API при оплате в две стадии";
                        break;
                    case "3d_secure_failed":
                        str = "Не пройдена аутентификация по 3-D Secure";
                        break;
                    case "fraud_suspected":
                        str = "Платеж заблокирован из-за подозрения в мошенничестве";
                        break;
                    case "invalid_csc":
                        str = "Неправильно указан код CVV2 (CVC2, CID)";
                        break;
                    case "call_issuer":
                        str = "Оплата данным платежным средством отклонена по неизвестным причинам";
                        break;
                    case "identification_required":
                        str = "Превышены ограничения на платежи для кошелька ЮMoney";
                        break;
                    case "country_forbidden":
                        str = "Нельзя заплатить банковской картой, выпущенной в этой стране. Так как на экране Настройки - Расширенные настройки у вас выбран российский регион - вам доступны только российские карты";
                        break;
                    case "payment_method_limit_exceeded":
                        str = "Исчерпан лимит платежей для данного платежного средства или магазина";
                        break;
                    case "deal_expired":
                        str = "Закончился срок жизни сделки";
                        break;
                    case "general_decline":
                        str = "Причина не детализирована";
                        break;
                    case "expired_on_capture":
                        str = "Истек срок списания оплаты";
                        break;
                    case "invalid_card_number":
                        str = "Неправильно указан номер карты";
                        break;
                    case "unsupported_mobile_operator":
                        str = " Нельзя заплатить с номера телефона этого мобильного оператора";
                        break;
                    case "expired_on_confirmation":
                        str = "Истек срок подтверждения";
                        break;
                    case "permission_revoked":
                        str = "Нельзя провести безакцептное списание: пользователь отозвал разрешение на автоплатежи";
                        break;
                    case "issuer_unavailable":
                        str = "Организация, выпустившая платежное средство, недоступна";
                        break;
                    case "internal_timeout":
                        str = "Технические неполадки на стороне ЮKassa";
                        break;
                    case "card_expired":
                        str = "Истек срок действия банковской карты";
                        break;
                    case "insufficient_funds":
                        str = "Не хватает денег для оплаты";
                        break;
                    case "payment_method_restricted":
                        str = "Запрещены операции данным платежным средством";
                        break;
                    default:
                        str = "Причина: " + new Gson().m87090v(response2.getCancellationDetails());
                        break;
                }
            } else {
                str = "";
            }
            String str2 = "Платеж отменен: " + str;
            int i3 = WhenMappings.f119156a[((TokenizationResult) pair.m150682f()).getPaymentMethodType().ordinal()];
            if (i3 != 1) {
                if (i3 == 2 || i3 == 3 || i3 == 4) {
                    if ((response2 != null ? response2.getCancellationDetails() : null) != null) {
                        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
                        Context contextRequireContext = storeFragment.requireContext();
                        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
                        MaterialDialog materialDialogM108236g = dialogBuilder.m108236g(contextRequireContext, str2);
                        if (materialDialogM108236g != null && (materialDialogM43401q = MaterialDialog.m43401q(materialDialogM108236g, Integer.valueOf(com.kursx.smartbook.shared.R.string.f117564L5), null, new Function1() { // from class: com.kursx.smartbook.store.z
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return StoreFragment.m109409Q0(this.f119511b, (MaterialDialog) obj);
                            }
                        }, 2, null)) != null) {
                            materialDialogM43401q.show();
                        }
                    } else {
                        YooException yooException = new YooException(((TokenizationResult) pair.m150682f()).getPaymentMethodType().toString());
                        String response3 = response.getResponse();
                        if (response3 == null) {
                            response3 = "null";
                        }
                        LoggerKt.m108355b(yooException, response3);
                        storeFragment.m109402J0((String) pair.m150681e());
                    }
                } else {
                    if (i3 != 5) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if ((response2 != null ? response2.getCancellationDetails() : null) != null) {
                        DialogBuilder dialogBuilder2 = DialogBuilder.f117290a;
                        Context contextRequireContext2 = storeFragment.requireContext();
                        Intrinsics.m151743i(contextRequireContext2, "requireContext(...)");
                        MaterialDialog materialDialogM108236g2 = dialogBuilder2.m108236g(contextRequireContext2, str2);
                        if (materialDialogM108236g2 != null && (materialDialogM43401q2 = MaterialDialog.m43401q(materialDialogM108236g2, Integer.valueOf(com.kursx.smartbook.shared.R.string.f117564L5), null, new Function1() { // from class: com.kursx.smartbook.store.p
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return StoreFragment.m109410R0(this.f119425b, (MaterialDialog) obj);
                            }
                        }, 2, null)) != null) {
                            materialDialogM43401q2.show();
                        }
                    } else {
                        DialogBuilder dialogBuilder3 = DialogBuilder.f117290a;
                        Context contextRequireContext3 = storeFragment.requireContext();
                        Intrinsics.m151743i(contextRequireContext3, "requireContext(...)");
                        dialogBuilder3.m108238l(contextRequireContext3, "Подтвердите платеж в приложении Сбербанк Онлайн. После этого перезагрузите Smart Book. Если у вас возникнут проблемы или вопросы - напишите на kursxinc@gmail.com");
                    }
                }
            }
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q0 */
    public static final Unit m109409Q0(StoreFragment storeFragment, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        Email email = Email.f117299a;
        FragmentActivity fragmentActivityRequireActivity = storeFragment.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        Email.m108243b(email, fragmentActivityRequireActivity, storeFragment.m109441w0(), storeFragment.m109435d(), null, 8, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public static final Unit m109410R0(StoreFragment storeFragment, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        Email email = Email.f117299a;
        FragmentActivity fragmentActivityRequireActivity = storeFragment.requireActivity();
        Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
        Email.m108243b(email, fragmentActivityRequireActivity, storeFragment.m109441w0(), storeFragment.m109435d(), null, 8, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public static final Unit m109411S0(StoreFragment storeFragment, Pair pair, Throwable it) {
        Intrinsics.m151744j(it, "it");
        storeFragment.m109402J0((String) pair.m150681e());
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public final FragmentStoreBinding m109434r0() {
        return (FragmentStoreBinding) this.binding.getValue(this, f119134C[0]);
    }

    /* JADX INFO: renamed from: d */
    public final PurchasesChecker m109435d() {
        PurchasesChecker purchasesChecker = this.purchasesChecker;
        if (purchasesChecker != null) {
            return purchasesChecker;
        }
        Intrinsics.m151734B("purchasesChecker");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        m109434r0().f119343c.getViewTreeObserver().removeOnGlobalLayoutListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        if (isAdded()) {
            m109434r0().f119346f.setPadding(m109434r0().f119346f.getPaddingLeft(), m109434r0().f119346f.getPaddingTop(), m109434r0().f119346f.getPaddingRight(), m109434r0().f119343c.getHeight() + DisplayManager.f117298a.m108240b(8));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m151744j(view, "view");
        m109436q0().mo101015b("StoreFragment");
        StoreListItems storeListItemsM109443y0 = m109443y0();
        Bundle arguments = getArguments();
        List listM109507d = storeListItemsM109443y0.m109507d(arguments != null ? arguments.getString("PRODUCT") : null);
        StoreListItems storeListItemsM109443y1 = m109443y0();
        Bundle arguments2 = getArguments();
        List listM109508f = storeListItemsM109443y1.m109508f(arguments2 != null ? arguments2.getString("PRODUCT") : null);
        this.listAdapter = new StoreAdapter(m109393A0(), m109439u0(), new Function1() { // from class: com.kursx.smartbook.store.s
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return StoreFragment.m109398F0(this.f119427b, (StoreItem.PageItem) obj);
            }
        }, new Function0() { // from class: com.kursx.smartbook.store.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StoreFragment.m109394B0(this.f119428b);
            }
        });
        m109434r0().f119346f.setLayoutManager(new LinearLayoutManager(requireContext()));
        RecyclerView recyclerView = m109434r0().f119346f;
        StoreAdapter storeAdapter = this.listAdapter;
        if (storeAdapter == null) {
            Intrinsics.m151734B("listAdapter");
            storeAdapter = null;
        }
        recyclerView.setAdapter(storeAdapter);
        StoreAdapter storeAdapter2 = this.listAdapter;
        if (storeAdapter2 == null) {
            Intrinsics.m151734B("listAdapter");
            storeAdapter2 = null;
        }
        m109404L0(storeAdapter2, listM109508f);
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(viewLifecycleOwner);
        MutableStateFlow isAnnualSubscription = m109393A0().getIsAnnualSubscription();
        EmptyCoroutineContext emptyCoroutineContext = EmptyCoroutineContext.f175698b;
        BuildersKt__Builders_commonKt.m158294d(lifecycleCoroutineScopeM31350a, emptyCoroutineContext, null, new StoreFragment$onViewCreated$$inlined$launchAndCollect$default$1(isAnnualSubscription, null, this), 2, null);
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner2), emptyCoroutineContext, null, new StoreFragment$onViewCreated$$inlined$launchAndCollect$default$2(m109393A0().getEffects(), null, this), 2, null);
        LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner3), emptyCoroutineContext, null, new StoreFragment$onViewCreated$$inlined$launchAndCollect$default$3(this.restrictedAccessFlow, null, this, listM109507d, listM109508f), 2, null);
        m109434r0().f119345e.setOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.store.u
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                StoreFragment.m109395C0(this.f119429b, view2);
            }
        });
        m109434r0().f119343c.getViewTreeObserver().addOnGlobalLayoutListener(this);
        if (requireActivity() instanceof StoreActivity) {
            SoftKeysPanel softKeysPanel = SoftKeysPanel.f117961a;
            FragmentActivity fragmentActivityRequireActivity = requireActivity();
            Intrinsics.m151743i(fragmentActivityRequireActivity, "requireActivity(...)");
            SoftKeysPanel.m108464p(softKeysPanel, fragmentActivityRequireActivity, new Function1() { // from class: com.kursx.smartbook.store.v
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StoreFragment.m109396D0(this.f119430b, ((Integer) obj).intValue());
                }
            }, new Function1() { // from class: com.kursx.smartbook.store.w
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return StoreFragment.m109397E0(this.f119505b, ((Integer) obj).intValue());
                }
            }, null, null, 24, null);
        } else {
            m109434r0().f119349i.getLayoutParams().height = 0;
            m109434r0().f119344d.getLayoutParams().height = 0;
        }
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner4), null, null, new C157809(null), 3, null);
        LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner5), null, null, new C1577910(null), 3, null);
    }

    /* JADX INFO: renamed from: q0 */
    public final AnalyticsImpl m109436q0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: s0 */
    public final DownloadVideos m109437s0() {
        DownloadVideos downloadVideos = this.downloadVideos;
        if (downloadVideos != null) {
            return downloadVideos;
        }
        Intrinsics.m151734B("downloadVideos");
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    public final Provider m109438t0() {
        Provider provider = this.emailProvider;
        if (provider != null) {
            return provider;
        }
        Intrinsics.m151734B("emailProvider");
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public final Preferences m109439u0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: v0 */
    public final RegionManagerImpl m109440v0() {
        RegionManagerImpl regionManagerImpl = this.regionManager;
        if (regionManagerImpl != null) {
            return regionManagerImpl;
        }
        Intrinsics.m151734B("regionManager");
        return null;
    }

    /* JADX INFO: renamed from: w0 */
    public final FirebaseRemoteConfig m109441w0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: x0 */
    public final Router m109442x0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: y0 */
    public final StoreListItems m109443y0() {
        StoreListItems storeListItems = this.storeListItems;
        if (storeListItems != null) {
            return storeListItems;
        }
        Intrinsics.m151734B("storeListItems");
        return null;
    }

    /* JADX INFO: renamed from: z0 */
    public final UserDialog m109444z0() {
        UserDialog userDialog = this.userDialog;
        if (userDialog != null) {
            return userDialog;
        }
        Intrinsics.m151734B("userDialog");
        return null;
    }
}
