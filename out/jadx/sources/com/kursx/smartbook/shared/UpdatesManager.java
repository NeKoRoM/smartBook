package com.kursx.smartbook.shared;

import android.content.IntentSender;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.appupdate.AppUpdateInfo;
import com.google.android.play.core.appupdate.AppUpdateManager;
import com.google.android.play.core.appupdate.AppUpdateManagerFactory;
import com.google.android.play.core.appupdate.AppUpdateOptions;
import com.kursx.smartbook.common.ContextExtensionsKt;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.prefs.Preferences;
import com.kursx.smartbook.prefs.SBKey;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import dagger.hilt.android.scopes.ActivityScoped;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@ActivityScoped
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B3\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\b\u0001\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0015\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0010H\u0086@¢\u0006\u0004\b\u0016\u0010\u0014J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001c\u001a\u00020\u00172\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00170\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00100\u001e¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m150671d2 = {"Lcom/kursx/smartbook/shared/UpdatesManager;", "", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "analytics", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", "remoteConfig", "Lcom/kursx/smartbook/common/InstalledFrom;", "installedFrom", "Lcom/kursx/smartbook/prefs/Preferences;", "prefs", "<init>", "(Landroidx/fragment/app/FragmentActivity;Lcom/kursx/smartbook/shared/AnalyticsImpl;Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;Lcom/kursx/smartbook/common/InstalledFrom;Lcom/kursx/smartbook/prefs/Preferences;)V", "", "updateType", "", "j", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", CampaignEx.JSON_KEY_AD_K, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "h", "i", "", "l", "()V", "Lkotlin/Function0;", "notShownCallback", TtmlNode.TAG_P, "(Lkotlin/jvm/functions/Function0;)V", "Lkotlin/Pair;", "v", "()Lkotlin/Pair;", "a", "Landroidx/fragment/app/FragmentActivity;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/kursx/smartbook/shared/AnalyticsImpl;", "c", "Lcom/kursx/smartbook/shared/FirebaseRemoteConfig;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/kursx/smartbook/common/InstalledFrom;", "e", "Lcom/kursx/smartbook/prefs/Preferences;", "Lcom/google/android/play/core/appupdate/AppUpdateManager;", "f", "Lcom/google/android/play/core/appupdate/AppUpdateManager;", "appUpdateManager", "shared_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class UpdatesManager {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final FragmentActivity activity;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final AnalyticsImpl analytics;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final FirebaseRemoteConfig remoteConfig;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final InstalledFrom installedFrom;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Preferences prefs;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final AppUpdateManager appUpdateManager;

    public UpdatesManager(FragmentActivity activity, AnalyticsImpl analytics, FirebaseRemoteConfig remoteConfig, InstalledFrom installedFrom, Preferences prefs) {
        Intrinsics.m151744j(activity, "activity");
        Intrinsics.m151744j(analytics, "analytics");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        Intrinsics.m151744j(installedFrom, "installedFrom");
        Intrinsics.m151744j(prefs, "prefs");
        this.activity = activity;
        this.analytics = analytics;
        this.remoteConfig = remoteConfig;
        this.installedFrom = installedFrom;
        this.prefs = prefs;
        AppUpdateManager appUpdateManagerM78917a = AppUpdateManagerFactory.m78917a(activity);
        Intrinsics.m151743i(appUpdateManagerM78917a, "create(...)");
        this.appUpdateManager = appUpdateManagerM78917a;
    }

    /* JADX INFO: renamed from: j */
    private final Object m108555j(final int i3, Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        Task taskMo78913a = this.appUpdateManager.mo78913a();
        Intrinsics.m151743i(taskMo78913a, "getAppUpdateInfo(...)");
        taskMo78913a.addOnSuccessListener(new C15606x1b02c7ef(new Function1<AppUpdateInfo, Unit>() { // from class: com.kursx.smartbook.shared.UpdatesManager$isUpdateAvailable$2$1
            /* JADX INFO: renamed from: b */
            public final void m108570b(AppUpdateInfo appUpdateInfo) {
                boolean z2 = appUpdateInfo.m78907c(i3) && appUpdateInfo.m78909e() == 2;
                if (!z2 || i3 != 0) {
                    safeContinuation.resumeWith(kotlin.Result.m150685b(Boolean.valueOf(z2)));
                    return;
                }
                Integer numM78905a = appUpdateInfo.m78905a();
                if ((numM78905a != null ? numM78905a.intValue() : -1) > 30) {
                    Continuation continuation2 = safeContinuation;
                    kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                    continuation2.resumeWith(kotlin.Result.m150685b(Boolean.TRUE));
                } else {
                    Continuation continuation3 = safeContinuation;
                    kotlin.Result.Companion companion2 = kotlin.Result.INSTANCE;
                    continuation3.resumeWith(kotlin.Result.m150685b(Boolean.FALSE));
                }
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m108570b((AppUpdateInfo) obj);
                return Unit.f175455a;
            }
        })).addOnFailureListener(new OnFailureListener() { // from class: com.kursx.smartbook.shared.UpdatesManager$isUpdateAvailable$2$2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception it) {
                Intrinsics.m151744j(it, "it");
                Continuation continuation2 = safeContinuation;
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                continuation2.resumeWith(kotlin.Result.m150685b(Boolean.FALSE));
            }
        });
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final Unit m108556m(UpdatesManager updatesManager, AppUpdateInfo appUpdateInfo) {
        boolean zMo78914b = false;
        try {
            zMo78914b = updatesManager.appUpdateManager.mo78914b(appUpdateInfo, updatesManager.activity, AppUpdateOptions.m78919d(0).mo78922a(), 0);
        } catch (IntentSender.SendIntentException unused) {
        }
        if (zMo78914b) {
            AnalyticsImpl.m108162g(updatesManager.analytics, "FLEXIBLE_UPDATE_DIALOG", null, 2, null);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final void m108557n(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final void m108558o(Exception e3) {
        Intrinsics.m151744j(e3, "e");
        e3.printStackTrace();
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ void m108559q(UpdatesManager updatesManager, Function0 function0, int i3, Object obj) {
        if ((i3 & 1) != 0) {
            function0 = new Function0() { // from class: com.kursx.smartbook.shared.b1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return UpdatesManager.m108560r();
                }
            };
        }
        updatesManager.m108568p(function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final Unit m108560r() {
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final Unit m108561s(UpdatesManager updatesManager, Function0 function0, AppUpdateInfo appUpdateInfo) {
        boolean zMo78914b = false;
        try {
            zMo78914b = updatesManager.appUpdateManager.mo78914b(appUpdateInfo, updatesManager.activity, AppUpdateOptions.m78919d(1).mo78922a(), 0);
        } catch (IntentSender.SendIntentException unused) {
        }
        if (zMo78914b) {
            AnalyticsImpl.m108162g(updatesManager.analytics, "IMMEDIATE_UPDATE_DIALOG", null, 2, null);
        } else {
            function0.invoke();
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final void m108562t(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final void m108563u(Exception e3) {
        Intrinsics.m151744j(e3, "e");
        e3.printStackTrace();
    }

    /* JADX INFO: renamed from: h */
    public final Object m108564h(Continuation continuation) {
        return m108555j(0, continuation);
    }

    /* JADX INFO: renamed from: i */
    public final Object m108565i(Continuation continuation) {
        return m108555j(1, continuation);
    }

    /* JADX INFO: renamed from: k */
    public final Object m108566k(Continuation continuation) {
        final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt.m151429c(continuation));
        Task taskMo78913a = this.appUpdateManager.mo78913a();
        Intrinsics.m151743i(taskMo78913a, "getAppUpdateInfo(...)");
        taskMo78913a.addOnSuccessListener(new C15606x1b02c7ef(new Function1<AppUpdateInfo, Unit>() { // from class: com.kursx.smartbook.shared.UpdatesManager$isUpdateAvailable$4$1
            /* JADX INFO: renamed from: b */
            public final void m108571b(AppUpdateInfo appUpdateInfo) {
                boolean z2 = false;
                if (appUpdateInfo.m78907c(0) && appUpdateInfo.m78909e() == 2) {
                    z2 = true;
                }
                safeContinuation.resumeWith(kotlin.Result.m150685b(Boolean.valueOf(z2)));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                m108571b((AppUpdateInfo) obj);
                return Unit.f175455a;
            }
        })).addOnFailureListener(new OnFailureListener() { // from class: com.kursx.smartbook.shared.UpdatesManager$isUpdateAvailable$4$2
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception it) {
                Intrinsics.m151744j(it, "it");
                Continuation continuation2 = safeContinuation;
                kotlin.Result.Companion companion = kotlin.Result.INSTANCE;
                continuation2.resumeWith(kotlin.Result.m150685b(Boolean.FALSE));
            }
        });
        Object objM151425a = safeContinuation.m151425a();
        if (objM151425a == IntrinsicsKt.m151432f()) {
            DebugProbesKt.m151451c(continuation);
        }
        return objM151425a;
    }

    /* JADX INFO: renamed from: l */
    public final void m108567l() {
        Task taskMo78913a = this.appUpdateManager.mo78913a();
        final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.shared.y0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpdatesManager.m108556m(this.f118449b, (AppUpdateInfo) obj);
            }
        };
        taskMo78913a.addOnSuccessListener(new OnSuccessListener() { // from class: com.kursx.smartbook.shared.z0
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                UpdatesManager.m108557n(function1, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.kursx.smartbook.shared.a1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                UpdatesManager.m108558o(exc);
            }
        });
    }

    /* JADX INFO: renamed from: p */
    public final void m108568p(final Function0 notShownCallback) {
        Intrinsics.m151744j(notShownCallback, "notShownCallback");
        Task taskMo78913a = this.appUpdateManager.mo78913a();
        final Function1 function1 = new Function1() { // from class: com.kursx.smartbook.shared.c1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UpdatesManager.m108561s(this.f118052b, notShownCallback, (AppUpdateInfo) obj);
            }
        };
        taskMo78913a.addOnSuccessListener(new OnSuccessListener() { // from class: com.kursx.smartbook.shared.d1
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                UpdatesManager.m108562t(function1, obj);
            }
        }).addOnFailureListener(new OnFailureListener() { // from class: com.kursx.smartbook.shared.e1
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                UpdatesManager.m108563u(exc);
            }
        });
    }

    /* JADX INFO: renamed from: v */
    public final Pair m108569v() {
        String strMo101051a = this.remoteConfig.mo101051a("actual_version");
        int iMo101052b = this.remoteConfig.mo101052b("actual_version_code");
        return TuplesKt.m150704a(Boolean.valueOf(this.installedFrom.invoke() == InstalledFrom.Store.Apk && iMo101052b != 0 && iMo101052b != this.prefs.m104944e(SBKey.NEW_VERSION_CODE.f112618c, 0) && ContextExtensionsKt.m101035g(this.activity) < iMo101052b), Boolean.valueOf((Intrinsics.m151739e(strMo101051a, Preferences.m104927l(this.prefs, SBKey.NEW_VERSION_NAME.f112619c, null, 2, null)) || this.remoteConfig.m108299i("actual_version").contains(ContextExtensionsKt.m101036h(this.activity))) ? false : true));
    }
}
