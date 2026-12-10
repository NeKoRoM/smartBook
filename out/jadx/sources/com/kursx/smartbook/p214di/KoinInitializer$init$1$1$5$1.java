package com.kursx.smartbook.p214di;

import android.content.Intent;
import android.net.Uri;
import androidx.core.os.BundleKt;
import androidx.fragment.app.FragmentActivity;
import androidx.p504lifecycle.ViewModelLazy;
import androidx.p504lifecycle.ViewModelProvider;
import androidx.p504lifecycle.ViewModelStore;
import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p507navigation.Navigation;
import com.google.android.gms.drive.DriveFile;
import com.kursx.smartbook.MainActivity;
import com.kursx.smartbook.R;
import com.kursx.smartbook.SmartBook;
import com.kursx.smartbook.common.Analytics;
import com.kursx.smartbook.common.CommonRouter;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.navigation.BottomSheetManagerImpl;
import com.kursx.smartbook.news.UpdatesPrefs;
import com.kursx.smartbook.onboarding.SharedMethods_androidKt;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.kursx.smartbook.settings.FeedbackView;
import com.kursx.smartbook.shared.AnalyticsImpl;
import com.kursx.smartbook.shared.DialogBuilder;
import com.kursx.smartbook.shared.Email;
import com.kursx.smartbook.shared.EncrDataImpl;
import com.kursx.smartbook.shared.FirebaseRemoteConfig;
import com.kursx.smartbook.shared.LoggerKt;
import com.kursx.smartbook.shared.Product;
import com.kursx.smartbook.shared.Profile;
import com.kursx.smartbook.shared.PurchasesChecker;
import com.kursx.smartbook.shared.RegionManagerImpl;
import com.kursx.smartbook.shared.UpdatesManager;
import com.kursx.smartbook.shared.Util;
import com.kursx.smartbook.shared.routing.BottomSheetManager;
import com.kursx.smartbook.shared.routing.Router;
import com.kursx.smartbook.store.StoreActivity;
import com.kursx.smartbook.store.p223vm.StoreViewModel;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0096@¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000e\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000f\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u000bJ\u0017\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0015\u0010\rJ\u000f\u0010\u0016\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0016\u0010\r¨\u0006\u0017"}, m150671d2 = {"com/kursx/smartbook/di/KoinInitializer$init$1$1$5$1", "Lcom/kursx/smartbook/common/CommonRouter;", "", "", "languages", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "activity", "a", "(Ljava/lang/Object;)V", "g", "()V", "h", "c", "e", "f", "url", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)V", "j", "i", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class KoinInitializer$init$1$1$5$1 implements CommonRouter {

    /* JADX INFO: renamed from: a */
    final /* synthetic */ KoinInitializer f108305a;

    /* JADX INFO: renamed from: b */
    final /* synthetic */ SmartBook f108306b;

    KoinInitializer$init$1$1$5$1(KoinInitializer koinInitializer, SmartBook smartBook) {
        this.f108305a = koinInitializer;
        this.f108306b = smartBook;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Unit m101844p(KoinInitializer koinInitializer, List list, List it) {
        Intrinsics.m151744j(it, "it");
        BuildersKt__Builders_commonKt.m158294d(koinInitializer.applicationScope, null, null, new KoinInitializer$init$1$1$5$1$initOnboarding$2$1(list, koinInitializer, null), 3, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Unit m101845q(KoinInitializer koinInitializer) {
        ((UpdatesPrefs) koinInitializer.newsPrefs.get()).m104166d();
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m101846r(SmartBook smartBook, KoinInitializer koinInitializer) {
        Util.f118038a.m108595j(smartBook, Uri.parse(((FirebaseRemoteConfig) koinInitializer.remoteConfig.get()).mo101051a("play_store")));
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m101847s(KoinInitializer koinInitializer, Object obj, StoreViewModel storeViewModel) {
        AnalyticsImpl.m108162g((AnalyticsImpl) koinInitializer.analytics.get(), "DONATION", null, 2, null);
        ((Preferences) koinInitializer.prefs.get()).m104932D(SBKey.GOOD_USER.f112599c, true);
        if (((Profile) koinInitializer.com.google.android.gms.common.Scopes.PROFILE java.lang.String.get()).getUser().getValue() == null) {
            BottomSheetManager.DefaultImpls.m108916a(new BottomSheetManagerImpl(), (FragmentActivity) obj, new Router.BottomSheet.Authorization(false), null, 4, null);
            return Unit.f175455a;
        }
        Product product = Product.DONATION;
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type com.kursx.smartbook.MainActivity");
        StoreViewModel.m109583D(storeViewModel, product, null, ((MainActivity) obj).getYooMoneyContract(), 2, null);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Unit m101848t(Object obj) {
        BottomSheetManagerImpl bottomSheetManagerImpl = new BottomSheetManagerImpl();
        Intrinsics.m151742h(obj, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        BottomSheetManager.DefaultImpls.m108916a(bottomSheetManagerImpl, (FragmentActivity) obj, Router.BottomSheet.News.f118301a, null, 4, null);
        return Unit.f175455a;
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: a */
    public void mo101018a(Object activity) {
        Intrinsics.m151744j(activity, "activity");
        try {
            Navigation.m38971b((FragmentActivity) activity, R.id.f105577k).m38627Q(R.id.f105567a);
        } catch (IllegalArgumentException e3) {
            LoggerKt.m108356c(e3, null, 2, null);
        }
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: b */
    public Object mo101019b(final List list, Continuation continuation) {
        Object obj = this.f108305a.analytics.get();
        Intrinsics.m151743i(obj, "get(...)");
        Analytics analytics = (Analytics) obj;
        final KoinInitializer koinInitializer = this.f108305a;
        Function1 function1 = new Function1() { // from class: com.kursx.smartbook.di.r
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return KoinInitializer$init$1$1$5$1.m101844p(koinInitializer, list, (List) obj2);
            }
        };
        Object obj2 = this.f108305a.prefs.get();
        Intrinsics.m151743i(obj2, "get(...)");
        Preferences preferences = (Preferences) obj2;
        EncrDataImpl encrDataImpl = this.f108305a.encrData;
        final KoinInitializer koinInitializer2 = this.f108305a;
        Object objM104604c = SharedMethods_androidKt.m104604c(list, analytics, function1, preferences, encrDataImpl, 15, new Function0() { // from class: com.kursx.smartbook.di.s
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return KoinInitializer$init$1$1$5$1.m101845q(koinInitializer2);
            }
        }, continuation);
        return objM104604c == IntrinsicsKt.m151432f() ? objM104604c : Unit.f175455a;
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: c */
    public void mo101020c(Object activity) {
        Intrinsics.m151744j(activity, "activity");
        BottomSheetManager.DefaultImpls.m108916a(new BottomSheetManagerImpl(), (FragmentActivity) activity, new Router.BottomSheet.ColorPicker("LEARNT"), null, 4, null);
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: d */
    public void mo101021d(String url) {
        Intrinsics.m151744j(url, "url");
        Util.f118038a.m108595j(this.f108306b, Uri.parse(url));
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: e */
    public void mo101022e(final Object activity) {
        Intrinsics.m151744j(activity, "activity");
        final FragmentActivity fragmentActivity = (FragmentActivity) activity;
        final Function0 function0 = null;
        final StoreViewModel storeViewModel = (StoreViewModel) new ViewModelLazy(Reflection.m151767b(StoreViewModel.class), new Function0<ViewModelStore>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$5$1$showAbout$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelStore invoke() {
                return fragmentActivity.getViewModelStore();
            }
        }, new Function0<ViewModelProvider.Factory>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$5$1$showAbout$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final ViewModelProvider.Factory invoke() {
                return fragmentActivity.getDefaultViewModelProviderFactory();
            }
        }, new Function0<CreationExtras>() { // from class: com.kursx.smartbook.di.KoinInitializer$init$1$1$5$1$showAbout$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final CreationExtras invoke() {
                CreationExtras creationExtras;
                Function0 function1 = function0;
                return (function1 == null || (creationExtras = (CreationExtras) function1.invoke()) == null) ? fragmentActivity.getDefaultViewModelCreationExtras() : creationExtras;
            }
        }).getValue();
        Object obj = this.f108305a.analytics.get();
        Intrinsics.m151743i(obj, "get(...)");
        AnalyticsImpl analyticsImpl = (AnalyticsImpl) obj;
        Object obj2 = this.f108305a.remoteConfig.get();
        Intrinsics.m151743i(obj2, "get(...)");
        FirebaseRemoteConfig firebaseRemoteConfig = (FirebaseRemoteConfig) obj2;
        Object obj3 = this.f108305a.installedFrom.get();
        Intrinsics.m151743i(obj3, "get(...)");
        InstalledFrom installedFrom = (InstalledFrom) obj3;
        Object obj4 = this.f108305a.prefs.get();
        Intrinsics.m151743i(obj4, "get(...)");
        UpdatesManager updatesManager = new UpdatesManager(fragmentActivity, analyticsImpl, firebaseRemoteConfig, installedFrom, (Preferences) obj4);
        DialogBuilder dialogBuilder = DialogBuilder.f117290a;
        CoroutineScope coroutineScope = this.f108305a.applicationScope;
        Object obj5 = this.f108305a.prefs.get();
        Intrinsics.m151743i(obj5, "get(...)");
        Preferences preferences = (Preferences) obj5;
        String strM109612P = storeViewModel.m109612P(Product.DONATION);
        Object obj6 = this.f108305a.purchasesChecker.get();
        Intrinsics.m151743i(obj6, "get(...)");
        PurchasesChecker purchasesChecker = (PurchasesChecker) obj6;
        Object obj7 = this.f108305a.regionManager.get();
        Intrinsics.m151743i(obj7, "get(...)");
        final SmartBook smartBook = this.f108306b;
        final KoinInitializer koinInitializer = this.f108305a;
        Function0 function1 = new Function0() { // from class: com.kursx.smartbook.di.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return KoinInitializer$init$1$1$5$1.m101846r(smartBook, koinInitializer);
            }
        };
        final KoinInitializer koinInitializer2 = this.f108305a;
        dialogBuilder.m108237h((RegionManagerImpl) obj7, fragmentActivity, updatesManager, coroutineScope, preferences, strM109612P, purchasesChecker, function1, new Function0() { // from class: com.kursx.smartbook.di.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return KoinInitializer$init$1$1$5$1.m101847s(koinInitializer2, activity, storeViewModel);
            }
        }, new Function0() { // from class: com.kursx.smartbook.di.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return KoinInitializer$init$1$1$5$1.m101848t(activity);
            }
        });
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: f */
    public void mo101023f(Object activity) {
        Intrinsics.m151744j(activity, "activity");
        BottomSheetManager.DefaultImpls.m108916a(new BottomSheetManagerImpl(), (FragmentActivity) activity, Router.BottomSheet.Report.f118305a, null, 4, null);
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: g */
    public void mo101024g() {
        Intent intent = new Intent(this.f108306b, (Class<?>) StoreActivity.class);
        intent.putExtras(BundleKt.m27422b(TuplesKt.m150704a("PRODUCT", Product.EXPORT)));
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        this.f108306b.startActivity(intent);
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: h */
    public void mo101025h() {
        Intent intent = new Intent(this.f108306b, (Class<?>) StoreActivity.class);
        intent.putExtras(BundleKt.m27422b(TuplesKt.m150704a("PRODUCT", Product.TRANSLATION)));
        intent.addFlags(DriveFile.MODE_READ_ONLY);
        this.f108306b.startActivity(intent);
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: i */
    public void mo101026i() {
        FeedbackView feedbackView = FeedbackView.f115209a;
        SmartBook smartBook = this.f108306b;
        Object obj = this.f108305a.remoteConfig.get();
        Intrinsics.m151743i(obj, "get(...)");
        Object obj2 = this.f108305a.regionManager.get();
        Intrinsics.m151743i(obj2, "get(...)");
        feedbackView.m106614b(smartBook, (FirebaseRemoteConfig) obj, (RegionManagerImpl) obj2);
    }

    @Override // com.kursx.smartbook.common.CommonRouter
    /* JADX INFO: renamed from: j */
    public void mo101027j() {
        Email email = Email.f117299a;
        SmartBook smartBook = this.f108306b;
        Object obj = this.f108305a.remoteConfig.get();
        Intrinsics.m151743i(obj, "get(...)");
        Object obj2 = this.f108305a.purchasesChecker.get();
        Intrinsics.m151743i(obj2, "get(...)");
        Email.m108243b(email, smartBook, (FirebaseRemoteConfig) obj, (PurchasesChecker) obj2, null, 8, null);
    }
}
