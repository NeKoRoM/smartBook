package com.kursx.smartbook.home;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.os.BundleKt;
import androidx.fragment.app.Fragment;
import androidx.p504lifecycle.Lifecycle;
import androidx.p504lifecycle.LifecycleCoroutineScope;
import androidx.p504lifecycle.LifecycleOwner;
import androidx.p504lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.view.OnBackPressedCallback;
import androidx.view.result.ActivityResultCallback;
import androidx.view.result.ActivityResultLauncher;
import androidx.view.result.contract.ActivityResultContracts;
import androidx.viewbinding.ViewBinding;
import by.kirich1409.viewbindingdelegate.FragmentViewBindings;
import by.kirich1409.viewbindingdelegate.ViewBindingProperty;
import by.kirich1409.viewbindingdelegate.internal.UtilsKt;
import com.afollestad.materialdialogs.MaterialDialog;
import com.afollestad.materialdialogs.customview.DialogCustomViewExtKt;
import com.json.C13832nb;
import com.json.C14170v8;
import com.json.mediationsdk.metadata.C13781a;
import com.kursx.smartbook.common.files.FileChooserContract;
import com.kursx.smartbook.home.adapter.HomeAdapter;
import com.kursx.smartbook.home.databinding.FragmentHomeBinding;
import com.kursx.smartbook.home.p216vm.HomeViewModel;
import com.kursx.smartbook.home.p216vm.HomeViewModelEvent;
import com.kursx.smartbook.news.UpdateAppUseCase;
import com.kursx.smartbook.p211db.repository.ReadingTimeRepository;
import com.kursx.smartbook.prefs.KeyValue;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DestinationActivity;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.extensions.ActivityExtensionsKt;
import com.kursx.smartbook.shared.extensions.ExtensionsKt;
import com.kursx.smartbook.shared.extensions.KotlinExtensionsKt;
import com.kursx.smartbook.shared.routing.Router;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.AndroidEntryPoint;
import java.util.Date;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* JADX INFO: loaded from: classes9.dex */
@Metadata(m150670d1 = {"\u0000°\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\r\u0010\u0003J!\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\"\u0010\u0018\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00060\u00060\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00190\u00190\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0017R\"\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00190\u00190\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0017R\"\u0010%\u001a\u00020\u001e8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\"\u0010-\u001a\u00020&8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,R\"\u00105\u001a\u00020.8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104R\"\u0010=\u001a\u0002068\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b7\u00108\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R\"\u0010E\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\"\u0010M\u001a\u00020F8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bG\u0010H\u001a\u0004\bI\u0010J\"\u0004\bK\u0010LR\"\u0010U\u001a\u00020N8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R\"\u0004\bS\u0010TR\"\u0010]\u001a\u00020V8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R\"\u0010e\u001a\u00020^8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b_\u0010`\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010m\u001a\u00020f8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bg\u0010h\u001a\u0004\bi\u0010j\"\u0004\bk\u0010lR\"\u0010u\u001a\u00020n8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u0010}\u001a\u00020v8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\bw\u0010x\u001a\u0004\by\u0010z\"\u0004\b{\u0010|R7\u0010\u0086\u0001\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190~8\u0006@\u0006X\u0087.¢\u0006\u001e\n\u0005\b\u007f\u0010\u0080\u0001\u0012\u0005\b\u0085\u0001\u0010\u0003\u001a\u0006\b\u0081\u0001\u0010\u0082\u0001\"\u0006\b\u0083\u0001\u0010\u0084\u0001R!\u0010\u008c\u0001\u001a\u00030\u0087\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R!\u0010\u0092\u0001\u001a\u00030\u008d\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\b\u008e\u0001\u0010\u008f\u0001\u001a\u0006\b\u0090\u0001\u0010\u0091\u0001¨\u0006\u0093\u0001"}, m150671d2 = {"Lcom/kursx/smartbook/home/HomeFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "code", "", "F0", "(I)V", "D0", "G0", "w0", "i0", C14170v8.h.f104203u0, "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/activity/result/ActivityResultLauncher;", "kotlin.jvm.PlatformType", "h", "Landroidx/activity/result/ActivityResultLauncher;", "fileChooser", "", "i", "pushPermissionLauncher", "j", "pushPermissionManualLauncher", "Lcom/kursx/smartbook/prefs/Preferences;", CampaignEx.JSON_KEY_AD_K, "Lcom/kursx/smartbook/prefs/Preferences;", "p0", "()Lcom/kursx/smartbook/prefs/Preferences;", "setPrefs", "(Lcom/kursx/smartbook/prefs/Preferences;)V", "prefs", "Lcom/kursx/smartbook/shared/routing/Router;", "l", "Lcom/kursx/smartbook/shared/routing/Router;", "s0", "()Lcom/kursx/smartbook/shared/routing/Router;", "setRouter", "(Lcom/kursx/smartbook/shared/routing/Router;)V", "router", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "m", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "r0", "()Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "setRemoteConfig", "(Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;)V", "remoteConfig", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", C13832nb.f102296q, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "l0", "()Lcom/kursx/smartbook/shared/AnalyticsImpl;", "setAnalytics", "(Lcom/kursx/smartbook/shared/AnalyticsImpl;)V", "analytics", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "o", "Lcom/kursx/smartbook/shared/PurchasesChecker;", "getPurchasesChecker", "()Lcom/kursx/smartbook/shared/PurchasesChecker;", "setPurchasesChecker", "(Lcom/kursx/smartbook/shared/PurchasesChecker;)V", "purchasesChecker", "Lcom/kursx/smartbook/shared/RegionManagerImpl;", TtmlNode.TAG_P, "Lcom/kursx/smartbook/shared/RegionManagerImpl;", "getRegionManager", "()Lcom/kursx/smartbook/shared/RegionManagerImpl;", "setRegionManager", "(Lcom/kursx/smartbook/shared/RegionManagerImpl;)V", "regionManager", "Lcom/kursx/smartbook/home/RatingManager;", CampaignEx.JSON_KEY_AD_Q, "Lcom/kursx/smartbook/home/RatingManager;", "q0", "()Lcom/kursx/smartbook/home/RatingManager;", "setRatingManager", "(Lcom/kursx/smartbook/home/RatingManager;)V", "ratingManager", "Lcom/kursx/smartbook/home/adapter/HomeAdapter;", "r", "Lcom/kursx/smartbook/home/adapter/HomeAdapter;", "k0", "()Lcom/kursx/smartbook/home/adapter/HomeAdapter;", "setAdapter", "(Lcom/kursx/smartbook/home/adapter/HomeAdapter;)V", "adapter", "Lcom/kursx/smartbook/home/vm/HomeViewModel$Factory;", "s", "Lcom/kursx/smartbook/home/vm/HomeViewModel$Factory;", "o0", "()Lcom/kursx/smartbook/home/vm/HomeViewModel$Factory;", "setFactory", "(Lcom/kursx/smartbook/home/vm/HomeViewModel$Factory;)V", "factory", "Lcom/kursx/smartbook/shared/UpdatesManager;", "t", "Lcom/kursx/smartbook/shared/UpdatesManager;", "u0", "()Lcom/kursx/smartbook/shared/UpdatesManager;", "setUpdatesManager", "(Lcom/kursx/smartbook/shared/UpdatesManager;)V", "updatesManager", "Lcom/kursx/smartbook/news/UpdateAppUseCase;", "u", "Lcom/kursx/smartbook/news/UpdateAppUseCase;", "t0", "()Lcom/kursx/smartbook/news/UpdateAppUseCase;", "setUpdateApp", "(Lcom/kursx/smartbook/news/UpdateAppUseCase;)V", "updateApp", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "v", "Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "getReadingTimeRepository", "()Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;", "setReadingTimeRepository", "(Lcom/kursx/smartbook/db/repository/ReadingTimeRepository;)V", "readingTimeRepository", "Ljavax/inject/Provider;", "w", "Ljavax/inject/Provider;", "n0", "()Ljavax/inject/Provider;", "setEmail", "(Ljavax/inject/Provider;)V", "getEmail$annotations", "email", "Lcom/kursx/smartbook/home/databinding/FragmentHomeBinding;", "x", "Lby/kirich1409/viewbindingdelegate/ViewBindingProperty;", "m0", "()Lcom/kursx/smartbook/home/databinding/FragmentHomeBinding;", "binding", "Lcom/kursx/smartbook/home/vm/HomeViewModel;", "y", "Lkotlin/Lazy;", "v0", "()Lcom/kursx/smartbook/home/vm/HomeViewModel;", "viewModel", "home_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@AndroidEntryPoint
@SourceDebugExtension
public final class HomeFragment extends Hilt_HomeFragment {

    /* JADX INFO: renamed from: z */
    static final /* synthetic */ KProperty[] f109664z = {Reflection.m151775j(new PropertyReference1Impl(HomeFragment.class, "binding", "getBinding()Lcom/kursx/smartbook/home/databinding/FragmentHomeBinding;", 0))};

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final ActivityResultLauncher fileChooser;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final ActivityResultLauncher pushPermissionLauncher;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ActivityResultLauncher pushPermissionManualLauncher;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public Preferences prefs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public Router router;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public AnalyticsImpl analytics;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public PurchasesChecker purchasesChecker;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RegionManagerImpl regionManager;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RatingManager ratingManager;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public HomeAdapter adapter;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public HomeViewModel.Factory factory;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public UpdatesManager updatesManager;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public UpdateAppUseCase updateApp;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ReadingTimeRepository readingTimeRepository;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public Provider email;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private final ViewBindingProperty binding;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private final Lazy viewModel;

    /* JADX INFO: renamed from: com.kursx.smartbook.home.HomeFragment$onViewCreated$6 */
    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\u0010\u0000\u001a\u00020\u00012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00040\u0003H\n"}, m150671d2 = {"<anonymous>", "", "it", "Lkotlin/Function1;", ""}, m150672k = 3, m150673mv = {2, 0, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.kursx.smartbook.home.HomeFragment$onViewCreated$6", m151441f = "HomeFragment.kt", m151442l = {}, m151443m = "invokeSuspend")
    static final class C147746 extends SuspendLambda implements Function2<Function1<? super Integer, ? extends Unit>, Continuation<? super Integer>, Object> {

        /* JADX INFO: renamed from: l */
        int f109694l;

        C147746(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HomeFragment.this.new C147746(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Function1 function1, Continuation continuation) {
            return ((C147746) create(function1, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt.m151432f();
            if (this.f109694l != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m150695b(obj);
            int i3 = -1;
            if (Intrinsics.m151739e(HomeFragment.this.m103028p0().m104947h(SBKey.PROMOTIONAL_DIALOG.f112645c, ""), ExtensionsKt.m108731c(new Date()))) {
                return Boxing.m151437e(-1);
            }
            if (!HomeFragment.this.m103028p0().m104950k(SBKey.DEVELOPER_DIALOG.f112587c, false) && (HomeFragment.this.m103029q0().m103059d() >= 4 || HomeFragment.this.m103028p0().m104944e(SBKey.LAST_READAING_TIME.f112613c, 0) > 100)) {
                i3 = 5;
            } else if (HomeFragment.this.m103029q0().m103061g()) {
                i3 = 3;
            } else if (HomeFragment.this.m103029q0().m103057a()) {
                i3 = 4;
            }
            return Boxing.m151437e(i3);
        }
    }

    public HomeFragment() {
        super(R.layout.f109770a);
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult = registerForActivityResult(new FileChooserContract(null, 1, null), new ActivityResultCallback() { // from class: com.kursx.smartbook.home.b
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                HomeFragment.m103017j0(this.f109935b, (Uri) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult, "registerForActivityResult(...)");
        this.fileChooser = activityResultLauncherRegisterForActivityResult;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult2 = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.kursx.smartbook.home.c
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                HomeFragment.m102995B0(this.f109936b, (Boolean) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult2, "registerForActivityResult(...)");
        this.pushPermissionLauncher = activityResultLauncherRegisterForActivityResult2;
        ActivityResultLauncher activityResultLauncherRegisterForActivityResult3 = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.kursx.smartbook.home.d
            @Override // androidx.view.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                HomeFragment.m102996C0(this.f109937b, (Boolean) obj);
            }
        });
        Intrinsics.m151743i(activityResultLauncherRegisterForActivityResult3, "registerForActivityResult(...)");
        this.pushPermissionManualLauncher = activityResultLauncherRegisterForActivityResult3;
        this.binding = FragmentViewBindings.m42712e(this, new Function1<HomeFragment, FragmentHomeBinding>() { // from class: com.kursx.smartbook.home.HomeFragment$special$$inlined$viewBindingFragment$default$1
            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final ViewBinding invoke(Fragment fragment) {
                Intrinsics.m151744j(fragment, "fragment");
                return FragmentHomeBinding.m103245a(fragment.requireView());
            }
        }, UtilsKt.m42738a());
        this.viewModel = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.home.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HomeFragment.m103001H0(this.f110014b);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final boolean m102994A0(boolean z2, HomeFragment homeFragment, MenuItem menuItem, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        if (Build.VERSION.SDK_INT >= 26 && !z2) {
            homeFragment.m103028p0().m104932D(SBKey.HOME_SCREEN_SHARE_CLICKED.f112603c, true);
            menuItem.setIconTintList(ColorStateList.valueOf(ContextCompat.getColor(homeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114199k)));
        }
        Router.DefaultImpls.m108935d(homeFragment.m103031s0(), Router.BottomSheet.Sharing.f118308a, null, 2, null);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final void m102995B0(HomeFragment homeFragment, Boolean bool) {
        if (bool.booleanValue()) {
            homeFragment.m103025l0().mo101014a("POST_NOTIFICATIONS", TuplesKt.m150704a("permission", C13781a.f101796g));
        } else {
            homeFragment.m103028p0().m104932D(SBKey.NOTIFICATIONS_PERMISSION.f112634c, true);
            homeFragment.m103025l0().mo101014a("POST_NOTIFICATIONS", TuplesKt.m150704a("permission", "false"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final void m102996C0(HomeFragment homeFragment, Boolean bool) {
        if (bool.booleanValue()) {
            homeFragment.m103019v0().m108184l(HomeViewModelEvent.Refresh.f110335a);
            return;
        }
        homeFragment.m103025l0().mo101014a("POST_NOTIFICATIONS", TuplesKt.m150704a("permission", "manual"));
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        intent.setData(Uri.fromParts("package", homeFragment.requireActivity().getPackageName(), null));
        homeFragment.startActivity(intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public final void m102997D0() {
        String string = getString(com.kursx.smartbook.shared.R.string.f117510F5);
        Intrinsics.m151743i(string, "getString(...)");
        m103028p0().m104932D(SBKey.DEVELOPER_DIALOG.f112587c, true);
        AnalyticsImpl.m108162g(m103025l0(), "DEVELOPER_DIALOG", null, 2, null);
        View viewInflate = View.inflate(getContext(), com.kursx.smartbook.shared.R.layout.f117445d, null);
        ((TextView) viewInflate.findViewById(com.kursx.smartbook.shared.R.id.f117439w)).setText(string);
        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        MaterialDialog.m43401q(MaterialDialog.m43403v(DialogCustomViewExtKt.m43438b(dialogBuilder.m108233d(contextRequireContext), null, viewInflate, true, false, false, false, 57, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117724d0), null, null, 6, null), Integer.valueOf(com.kursx.smartbook.shared.R.string.f117501E5), null, new Function1() { // from class: com.kursx.smartbook.home.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeFragment.m102998E0(this.f110024b, (MaterialDialog) obj);
            }
        }, 2, null).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E0 */
    public static final Unit m102998E0(HomeFragment homeFragment, MaterialDialog it) {
        Intrinsics.m151744j(it, "it");
        AnalyticsImpl.m108162g(homeFragment.m103025l0(), "DEVELOPER_DIALOG_YES", null, 2, null);
        Router.DefaultImpls.m108933b(homeFragment.m103031s0(), homeFragment.m103030r0().mo101051a("play_store"), null, 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: F0 */
    private final void m102999F0(int code) {
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m151743i(lifecycle, "<get-lifecycle>(...)");
        KotlinExtensionsKt.m108756k(lifecycle, new HomeFragment$showMessageDialog$1(this, code, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G0 */
    public final void m103000G0() {
        m103028p0().m104932D(SBKey.BAD_RATING_DIALOG.f112575c, true);
        m103031s0().mo104102g(Router.BottomSheet.Report.f118305a, BundleKt.m27422b(TuplesKt.m150704a("NEGATIVE", "NEGATIVE")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H0 */
    public static final HomeViewModel m103001H0(HomeFragment homeFragment) {
        return homeFragment.m103027o0().mo99722a();
    }

    /* JADX INFO: renamed from: i0 */
    private final void m103016i0() {
        if (Build.VERSION.SDK_INT < 33 || m103028p0().m104950k(SBKey.NOTIFICATIONS_PERMISSION.f112634c, false) || ContextCompat.checkSelfPermission(requireActivity(), "android.permission.POST_NOTIFICATIONS") == 0) {
            return;
        }
        this.pushPermissionLauncher.m420a("android.permission.POST_NOTIFICATIONS");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j0 */
    public static final void m103017j0(HomeFragment homeFragment, Uri uri) {
        if (uri != null) {
            Router.DefaultImpls.m108934c(homeFragment.m103031s0(), DestinationActivity.Load.f117281b, null, false, false, uri, 14, null);
        }
    }

    /* JADX INFO: renamed from: m0 */
    private final FragmentHomeBinding m103018m0() {
        return (FragmentHomeBinding) this.binding.getValue(this, f109664z[0]);
    }

    /* JADX INFO: renamed from: v0 */
    private final HomeViewModel m103019v0() {
        return (HomeViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public final void m103020w0() {
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m151743i(lifecycle, "<get-lifecycle>(...)");
        KotlinExtensionsKt.m108757l(lifecycle, new HomeFragment$launchReviewFlow$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final void m103021x0(boolean z2, HomeFragment homeFragment, View view) {
        if (!z2) {
            homeFragment.m103028p0().m104932D(SBKey.HOME_SCREEN_FAQ_CLICKED.f112602c, true);
            Drawable navigationIcon = homeFragment.m103018m0().f109942e.getNavigationIcon();
            if (navigationIcon != null) {
                navigationIcon.setTint(ContextCompat.getColor(homeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114199k));
            }
        }
        Router.DefaultImpls.m108935d(homeFragment.m103031s0(), Router.BottomSheet.FAQ.f118298a, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y0 */
    public static final Unit m103022y0(HomeFragment homeFragment, Result result) {
        Object value = result.getValue();
        if (Result.m150691i(value)) {
            homeFragment.m102999F0(((Number) value).intValue());
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final boolean m103023z0(boolean z2, HomeFragment homeFragment, MenuItem menuItem, MenuItem it) {
        Intrinsics.m151744j(it, "it");
        if (Build.VERSION.SDK_INT >= 26 && !z2) {
            homeFragment.m103028p0().m104932D(SBKey.HOME_SCREEN_STATISTICS_CLICKED.f112604c, true);
            menuItem.setIconTintList(ColorStateList.valueOf(ContextCompat.getColor(homeFragment.requireContext(), com.kursx.smartbook.res.R.color.f114199k)));
        }
        if (homeFragment.m103026n0().get() == null) {
            Router.DefaultImpls.m108935d(homeFragment.m103031s0(), new Router.BottomSheet.Authorization(false), null, 2, null);
        } else {
            Router.DefaultImpls.m108934c(homeFragment.m103031s0(), DestinationActivity.Statistics.f117287b, null, false, false, null, 30, null);
        }
        return true;
    }

    /* JADX INFO: renamed from: k0 */
    public final HomeAdapter m103024k0() {
        HomeAdapter homeAdapter = this.adapter;
        if (homeAdapter != null) {
            return homeAdapter;
        }
        Intrinsics.m151734B("adapter");
        return null;
    }

    /* JADX INFO: renamed from: l0 */
    public final AnalyticsImpl m103025l0() {
        AnalyticsImpl analyticsImpl = this.analytics;
        if (analyticsImpl != null) {
            return analyticsImpl;
        }
        Intrinsics.m151734B("analytics");
        return null;
    }

    /* JADX INFO: renamed from: n0 */
    public final Provider m103026n0() {
        Provider provider = this.email;
        if (provider != null) {
            return provider;
        }
        Intrinsics.m151734B("email");
        return null;
    }

    /* JADX INFO: renamed from: o0 */
    public final HomeViewModel.Factory m103027o0() {
        HomeViewModel.Factory factory = this.factory;
        if (factory != null) {
            return factory;
        }
        Intrinsics.m151734B("factory");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m103019v0().m108184l(HomeViewModelEvent.RefreshBookmarksData.f110336a);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Drawable navigationIcon;
        Intrinsics.m151744j(view, "view");
        final Ref.LongRef longRef = new Ref.LongRef();
        requireActivity().getOnBackPressedDispatcher().m312h(new OnBackPressedCallback() { // from class: com.kursx.smartbook.home.HomeFragment.onViewCreated.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(true);
            }

            @Override // androidx.view.OnBackPressedCallback
            /* JADX INFO: renamed from: g */
            public void mo292g() {
                if (new Date().getTime() - longRef.f175968b < 1000) {
                    this.requireActivity().finishAffinity();
                }
                longRef.f175968b = new Date().getTime();
            }
        });
        m103018m0().f109941d.setLayoutManager(new LinearLayoutManager(requireContext()));
        m103018m0().f109941d.setAdapter(m103024k0());
        final MenuItem menuItemFindItem = m103018m0().f109942e.getMenu().findItem(R.id.f109745b);
        final boolean zM104950k = m103028p0().m104950k(SBKey.HOME_SCREEN_STATISTICS_CLICKED.f112604c, false);
        int i3 = Build.VERSION.SDK_INT;
        if (i3 >= 26 && !zM104950k) {
            menuItemFindItem.setIconTintList(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), com.kursx.smartbook.res.R.color.f114183H)));
        }
        menuItemFindItem.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.home.f
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return HomeFragment.m103023z0(zM104950k, this, menuItemFindItem, menuItem);
            }
        });
        final MenuItem menuItemFindItem2 = m103018m0().f109942e.getMenu().findItem(R.id.f109744a);
        final boolean zM104950k2 = m103028p0().m104950k(SBKey.HOME_SCREEN_SHARE_CLICKED.f112603c, false);
        if (i3 >= 26 && !zM104950k2) {
            menuItemFindItem2.setIconTintList(ColorStateList.valueOf(ContextCompat.getColor(requireContext(), com.kursx.smartbook.res.R.color.f114183H)));
        }
        menuItemFindItem2.setOnMenuItemClickListener(new MenuItem.OnMenuItemClickListener() { // from class: com.kursx.smartbook.home.g
            @Override // android.view.MenuItem.OnMenuItemClickListener
            public final boolean onMenuItemClick(MenuItem menuItem) {
                return HomeFragment.m102994A0(zM104950k2, this, menuItemFindItem2, menuItem);
            }
        });
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        BuildersKt__Builders_commonKt.m158294d(LifecycleOwnerKt.m31350a(viewLifecycleOwner), EmptyCoroutineContext.f175698b, null, new HomeFragment$onViewCreated$$inlined$launchAndCollect$default$1(m103019v0().getEffects(), null, this), 2, null);
        final boolean zM104950k3 = m103028p0().m104950k(SBKey.HOME_SCREEN_FAQ_CLICKED.f112602c, false);
        if (!zM104950k3 && (navigationIcon = m103018m0().f109942e.getNavigationIcon()) != null) {
            navigationIcon.setTint(ContextCompat.getColor(requireContext(), com.kursx.smartbook.res.R.color.f114183H));
        }
        m103018m0().f109942e.setNavigationOnClickListener(new View.OnClickListener() { // from class: com.kursx.smartbook.home.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                HomeFragment.m103021x0(zM104950k3, this, view2);
            }
        });
        if (Intrinsics.m151739e(requireActivity().getIntent().getAction(), "android.intent.action.MAIN") && m103028p0().m104949j(KeyValue.INSTANCE.m104912l())) {
            requireActivity().getIntent().setAction(null);
            m103019v0().m108184l(HomeViewModelEvent.OpenLastBookmark.f110334a);
        }
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.m151743i(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        LifecycleCoroutineScope lifecycleCoroutineScopeM31350a = LifecycleOwnerKt.m31350a(viewLifecycleOwner2);
        C147746 c147746 = new C147746(null);
        Function1 function1 = new Function1() { // from class: com.kursx.smartbook.home.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HomeFragment.m103022y0(this.f110023b, (Result) obj);
            }
        };
        Context contextRequireContext = requireContext();
        Intrinsics.m151743i(contextRequireContext, "requireContext(...)");
        ActivityExtensionsKt.m108697d(lifecycleCoroutineScopeM31350a, c147746, function1, contextRequireContext, false, 8, null);
        m103016i0();
    }

    /* JADX INFO: renamed from: p0 */
    public final Preferences m103028p0() {
        Preferences preferences = this.prefs;
        if (preferences != null) {
            return preferences;
        }
        Intrinsics.m151734B("prefs");
        return null;
    }

    /* JADX INFO: renamed from: q0 */
    public final RatingManager m103029q0() {
        RatingManager ratingManager = this.ratingManager;
        if (ratingManager != null) {
            return ratingManager;
        }
        Intrinsics.m151734B("ratingManager");
        return null;
    }

    /* JADX INFO: renamed from: r0 */
    public final FirebaseRemoteConfig m103030r0() {
        FirebaseRemoteConfig firebaseRemoteConfig = this.remoteConfig;
        if (firebaseRemoteConfig != null) {
            return firebaseRemoteConfig;
        }
        Intrinsics.m151734B("remoteConfig");
        return null;
    }

    /* JADX INFO: renamed from: s0 */
    public final Router m103031s0() {
        Router router = this.router;
        if (router != null) {
            return router;
        }
        Intrinsics.m151734B("router");
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    public final UpdateAppUseCase m103032t0() {
        UpdateAppUseCase updateAppUseCase = this.updateApp;
        if (updateAppUseCase != null) {
            return updateAppUseCase;
        }
        Intrinsics.m151734B("updateApp");
        return null;
    }

    /* JADX INFO: renamed from: u0 */
    public final UpdatesManager m103033u0() {
        UpdatesManager updatesManager = this.updatesManager;
        if (updatesManager != null) {
            return updatesManager;
        }
        Intrinsics.m151734B("updatesManager");
        return null;
    }
}
