package com.kursx.smartbook;

import android.content.Context;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.hilt.work.HiltWorkerFactory;
import androidx.work.Configuration;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.messaging.FirebaseMessaging;
import com.json.C13832nb;
import com.kursx.smartbook.common.InstalledFrom;
import com.kursx.smartbook.database.p210di.DBComponent;
import com.kursx.smartbook.p214di.KoinAppComponent;
import com.kursx.smartbook.p214di.KoinInitializer;
import com.kursx.smartbook.server.FirebaseToken;
import com.kursx.smartbook.settings.ThemeLayout;
import com.kursx.smartbook.shared.SBResources;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import dagger.hilt.android.HiltAndroidApp;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes10.dex */
@StabilityInferred
@Metadata(m150670d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004R\u001b\u0010\f\u001a\u00020\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\r8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R(\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\n\u0010\u001d\u001a\u0004\b\u001c\u0010\u001f\"\u0004\b$\u0010!R(\u0010)\u001a\b\u0012\u0004\u0012\u00020&0\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b'\u0010\u001f\"\u0004\b(\u0010!R\"\u00100\u001a\u00020*8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u000f\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R(\u00104\u001a\b\u0012\u0004\u0012\u0002010\u001a8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b2\u0010\u001d\u001a\u0004\b2\u0010\u001f\"\u0004\b3\u0010!R(\u0010<\u001a\u0002058\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b'\u00106\u0012\u0004\b;\u0010\u0004\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\u0014\u0010@\u001a\u00020=8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b>\u0010?¨\u0006A"}, m150671d2 = {"Lcom/kursx/smartbook/SmartBook;", "Landroidx/multidex/MultiDexApplication;", "Landroidx/work/Configuration$Provider;", "<init>", "()V", "", "onCreate", "Lcom/kursx/smartbook/database/di/DBComponent;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lkotlin/Lazy;", "i", "()Lcom/kursx/smartbook/database/di/DBComponent;", "dbComponent", "Lcom/kursx/smartbook/di/KoinAppComponent;", "f", CampaignEx.JSON_KEY_AD_K, "()Lcom/kursx/smartbook/di/KoinAppComponent;", "koinAppComponent", "Landroidx/hilt/work/HiltWorkerFactory;", "g", "Landroidx/hilt/work/HiltWorkerFactory;", C13832nb.f102296q, "()Landroidx/hilt/work/HiltWorkerFactory;", "setWorkerFactory", "(Landroidx/hilt/work/HiltWorkerFactory;)V", "workerFactory", "Ldagger/Lazy;", "Lcom/kursx/smartbook/server/FirebaseToken;", "h", "Ldagger/Lazy;", "j", "()Ldagger/Lazy;", "setFirebaseToken", "(Ldagger/Lazy;)V", "firebaseToken", "Lcom/kursx/smartbook/AppDataLoader;", "setAppDataLoader", "appDataLoader", "Lcom/kursx/smartbook/Migrations;", "m", "setMigrations", "migrations", "Lcom/kursx/smartbook/common/InstalledFrom;", "Lcom/kursx/smartbook/common/InstalledFrom;", "getInstalledFrom", "()Lcom/kursx/smartbook/common/InstalledFrom;", "setInstalledFrom", "(Lcom/kursx/smartbook/common/InstalledFrom;)V", "installedFrom", "Lcom/kursx/smartbook/di/KoinInitializer;", "l", "setKoinInitializer", "koinInitializer", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlinx/coroutines/CoroutineScope;", "getApplicationScope", "()Lkotlinx/coroutines/CoroutineScope;", "setApplicationScope", "(Lkotlinx/coroutines/CoroutineScope;)V", "getApplicationScope$annotations", "applicationScope", "Landroidx/work/Configuration;", "a", "()Landroidx/work/Configuration;", "workManagerConfiguration", "app_googleRelease"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@HiltAndroidApp
public final class SmartBook extends Hilt_SmartBook implements Configuration.Provider {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Lazy dbComponent = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.b0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SmartBook.m100048g();
        }
    });

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy koinAppComponent = LazyKt.m150666b(new Function0() { // from class: com.kursx.smartbook.c0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return SmartBook.m100049o();
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public HiltWorkerFactory workerFactory;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public dagger.Lazy firebaseToken;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public dagger.Lazy appDataLoader;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public dagger.Lazy migrations;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public InstalledFrom installedFrom;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public dagger.Lazy koinInitializer;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public CoroutineScope applicationScope;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final DBComponent m100048g() {
        return new DBComponent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final KoinAppComponent m100049o() {
        return new KoinAppComponent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final void m100050p(SmartBook smartBook, Task task) {
        Intrinsics.m151744j(task, "task");
        if (task.isSuccessful()) {
            ((FirebaseToken) smartBook.m100053j().get()).m106060b((String) task.getResult());
        }
    }

    @Override // androidx.work.Configuration.Provider
    /* JADX INFO: renamed from: a */
    public Configuration mo41848a() {
        return new Configuration.Builder().m41847p(m100057n()).m41832a();
    }

    /* JADX INFO: renamed from: h */
    public final dagger.Lazy m100051h() {
        dagger.Lazy lazy = this.appDataLoader;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("appDataLoader");
        return null;
    }

    /* JADX INFO: renamed from: i */
    public final DBComponent m100052i() {
        return (DBComponent) this.dbComponent.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final dagger.Lazy m100053j() {
        dagger.Lazy lazy = this.firebaseToken;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("firebaseToken");
        return null;
    }

    /* JADX INFO: renamed from: k */
    public final KoinAppComponent m100054k() {
        return (KoinAppComponent) this.koinAppComponent.getValue();
    }

    /* JADX INFO: renamed from: l */
    public final dagger.Lazy m100055l() {
        dagger.Lazy lazy = this.koinInitializer;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("koinInitializer");
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final dagger.Lazy m100056m() {
        dagger.Lazy lazy = this.migrations;
        if (lazy != null) {
            return lazy;
        }
        Intrinsics.m151734B("migrations");
        return null;
    }

    /* JADX INFO: renamed from: n */
    public final HiltWorkerFactory m100057n() {
        HiltWorkerFactory hiltWorkerFactory = this.workerFactory;
        if (hiltWorkerFactory != null) {
            return hiltWorkerFactory;
        }
        Intrinsics.m151734B("workerFactory");
        return null;
    }

    @Override // com.kursx.smartbook.Hilt_SmartBook, android.app.Application
    public void onCreate() {
        super.onCreate();
        FirebaseApp.m82269q(this);
        ((KoinInitializer) m100055l().get()).m101838D(this);
        SBResources sBResources = SBResources.f117956a;
        Context applicationContext = getApplicationContext();
        Intrinsics.m151743i(applicationContext, "getApplicationContext(...)");
        sBResources.m108446g(applicationContext);
        FirebaseMessaging.m85313n().m85328q().addOnCompleteListener(new OnCompleteListener() { // from class: com.kursx.smartbook.d0
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                SmartBook.m100050p(this.f107122a, task);
            }
        });
        ThemeLayout.INSTANCE.m106762b(m100054k().m101790c());
        ((Migrations) m100056m().get()).m100038k();
        ((AppDataLoader) m100051h().get()).m99354w();
    }
}
