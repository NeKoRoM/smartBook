package com.google.firebase.sessions.settings;

import android.os.Build;
import android.util.Log;
import androidx.content.core.DataStore;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.ApplicationInfo;
import com.google.firebase.sessions.InstallationId;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.Regex;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.sync.Mutex;
import kotlinx.coroutines.sync.MutexKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00112\u00020\u0001:\u0001/B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\u0013H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u001b\u0010\"\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0014\u0010%\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010$R\u0016\u0010(\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010'R\u001f\u0010+\u001a\u0004\u0018\u00010)8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b\u001b\u0010*R\u0016\u0010.\u001a\u0004\u0018\u00010,8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0016\u0010-\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u00060"}, m150671d2 = {"Lcom/google/firebase/sessions/settings/RemoteSettings;", "Lcom/google/firebase/sessions/settings/SettingsProvider;", "Lkotlin/coroutines/CoroutineContext;", "backgroundDispatcher", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "firebaseInstallationsApi", "Lcom/google/firebase/sessions/ApplicationInfo;", "appInfo", "Lcom/google/firebase/sessions/settings/CrashlyticsSettingsFetcher;", "configsFetcher", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore", "<init>", "(Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/installations/FirebaseInstallationsApi;Lcom/google/firebase/sessions/ApplicationInfo;Lcom/google/firebase/sessions/settings/CrashlyticsSettingsFetcher;Landroidx/datastore/core/DataStore;)V", "", "s", "g", "(Ljava/lang/String;)Ljava/lang/String;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lkotlin/coroutines/CoroutineContext;", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "c", "Lcom/google/firebase/sessions/ApplicationInfo;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Lcom/google/firebase/sessions/settings/CrashlyticsSettingsFetcher;", "Lcom/google/firebase/sessions/settings/SettingsCache;", "e", "Lkotlin/Lazy;", "f", "()Lcom/google/firebase/sessions/settings/SettingsCache;", "settingsCache", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlinx/coroutines/sync/Mutex;", "fetchInProgress", "", "()Ljava/lang/Boolean;", "sessionEnabled", "Lkotlin/time/Duration;", "()Lkotlin/time/Duration;", "sessionRestartTimeout", "", "()Ljava/lang/Double;", "samplingRate", "Companion", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class RemoteSettings implements SettingsProvider {

    /* JADX INFO: renamed from: g */
    private static final Companion f92301g = new Companion(null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final CoroutineContext backgroundDispatcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final FirebaseInstallationsApi firebaseInstallationsApi;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ApplicationInfo appInfo;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final CrashlyticsSettingsFetcher configsFetcher;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Lazy settingsCache;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Mutex fetchInProgress;

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, m150671d2 = {"Lcom/google/firebase/sessions/settings/RemoteSettings$Companion;", "", "()V", "FORWARD_SLASH_STRING", "", "TAG", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public RemoteSettings(CoroutineContext backgroundDispatcher, FirebaseInstallationsApi firebaseInstallationsApi, ApplicationInfo appInfo, CrashlyticsSettingsFetcher configsFetcher, final DataStore dataStore) {
        Intrinsics.m151744j(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.m151744j(firebaseInstallationsApi, "firebaseInstallationsApi");
        Intrinsics.m151744j(appInfo, "appInfo");
        Intrinsics.m151744j(configsFetcher, "configsFetcher");
        Intrinsics.m151744j(dataStore, "dataStore");
        this.backgroundDispatcher = backgroundDispatcher;
        this.firebaseInstallationsApi = firebaseInstallationsApi;
        this.appInfo = appInfo;
        this.configsFetcher = configsFetcher;
        this.settingsCache = LazyKt.m150666b(new Function0<SettingsCache>() { // from class: com.google.firebase.sessions.settings.RemoteSettings$settingsCache$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final SettingsCache invoke() {
                return new SettingsCache(dataStore);
            }
        });
        this.fetchInProgress = MutexKt.m159734b(false, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final SettingsCache m86807f() {
        return (SettingsCache) this.settingsCache.getValue();
    }

    /* JADX INFO: renamed from: g */
    private final String m86808g(String s2) {
        return new Regex(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH).m157912j(s2, "");
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    /* JADX INFO: renamed from: a */
    public Double mo86802a() {
        return m86807f().m86838g();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00c1 A[Catch: all -> 0x0055, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0055, blocks: (B:21:0x0051, B:46:0x00c1, B:38:0x0097), top: B:64:0x002b }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00cc A[Catch: all -> 0x0162, TRY_ENTER, TRY_LEAVE, TryCatch #0 {all -> 0x0162, blocks: (B:44:0x00b3, B:49:0x00cc, B:36:0x008d, B:41:0x00a2), top: B:62:0x008d }] */
    /* JADX WARN: Code duplicated, block: B:51:0x0155 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:52:0x0156  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9, types: [kotlinx.coroutines.sync.Mutex] */
    /* JADX WARN: Type inference failed for: r8v0, types: [int] */
    @Override // com.google.firebase.sessions.settings.SettingsProvider
    /* JADX INFO: renamed from: b */
    public Object mo86803b(Continuation continuation) throws Throwable {
        RemoteSettings$updateSettings$1 remoteSettings$updateSettings$1;
        ?? r2;
        Object obj;
        ?? r3;
        Mutex mutex;
        RemoteSettings remoteSettings;
        ?? r4;
        String fid;
        Map mapO;
        CrashlyticsSettingsFetcher crashlyticsSettingsFetcher;
        RemoteSettings$updateSettings$2$1 remoteSettings$updateSettings$2$1;
        Object obj2;
        RemoteSettings$updateSettings$2$2 remoteSettings$updateSettings$2$2;
        if (continuation instanceof RemoteSettings$updateSettings$1) {
            remoteSettings$updateSettings$1 = (RemoteSettings$updateSettings$1) continuation;
            int i3 = remoteSettings$updateSettings$1.f92315p;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                remoteSettings$updateSettings$1.f92315p = i3 - Integer.MIN_VALUE;
            } else {
                remoteSettings$updateSettings$1 = new RemoteSettings$updateSettings$1(this, continuation);
            }
        } else {
            remoteSettings$updateSettings$1 = new RemoteSettings$updateSettings$1(this, continuation);
        }
        Object objM86698a = remoteSettings$updateSettings$1.f92313n;
        Object objF = IntrinsicsKt.m151432f();
        ?? r8 = remoteSettings$updateSettings$1.f92315p;
        try {
            try {
                if (r8 != 0) {
                    if (r8 == 1) {
                        mutex = (Mutex) remoteSettings$updateSettings$1.f92312m;
                        remoteSettings = (RemoteSettings) remoteSettings$updateSettings$1.f92311l;
                        ResultKt.m150695b(objM86698a);
                    } else if (r8 == 2) {
                        mutex = (Mutex) remoteSettings$updateSettings$1.f92312m;
                        remoteSettings = (RemoteSettings) remoteSettings$updateSettings$1.f92311l;
                        ResultKt.m150695b(objM86698a);
                        fid = ((InstallationId) objM86698a).getFid();
                        if (Intrinsics.m151739e(fid, "")) {
                            Log.w("SessionConfigFetcher", "Error getting Firebase Installation ID. Skipping this Session Event.");
                            Unit unit = Unit.f175455a;
                            mutex.mo159706e(null);
                            return unit;
                        }
                        Pair pairM150704a = TuplesKt.m150704a("X-Crashlytics-Installation-ID", fid);
                        StringCompanionObject stringCompanionObject = StringCompanionObject.f175975a;
                        String str = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                        Intrinsics.m151743i(str, "format(format, *args)");
                        Pair pairM150704a2 = TuplesKt.m150704a("X-Crashlytics-Device-Model", remoteSettings.m86808g(str));
                        String INCREMENTAL = Build.VERSION.INCREMENTAL;
                        Intrinsics.m151743i(INCREMENTAL, "INCREMENTAL");
                        Pair pairM150704a3 = TuplesKt.m150704a("X-Crashlytics-OS-Build-Version", remoteSettings.m86808g(INCREMENTAL));
                        String RELEASE = Build.VERSION.RELEASE;
                        Intrinsics.m151743i(RELEASE, "RELEASE");
                        mapO = MapsKt.m151210o(pairM150704a, pairM150704a2, pairM150704a3, TuplesKt.m150704a("X-Crashlytics-OS-Display-Version", remoteSettings.m86808g(RELEASE)), TuplesKt.m150704a("X-Crashlytics-API-Client-Version", remoteSettings.appInfo.getSessionSdkVersion()));
                        Log.d("SessionConfigFetcher", "Fetching settings from server.");
                        crashlyticsSettingsFetcher = remoteSettings.configsFetcher;
                        obj2 = null;
                        remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(remoteSettings, null);
                        remoteSettings$updateSettings$2$2 = new RemoteSettings$updateSettings$2$2(null);
                        remoteSettings$updateSettings$1.f92311l = mutex;
                        remoteSettings$updateSettings$1.f92312m = null;
                        remoteSettings$updateSettings$1.f92315p = 3;
                        if (crashlyticsSettingsFetcher.mo86801a(mapO, remoteSettings$updateSettings$2$1, remoteSettings$updateSettings$2$2, remoteSettings$updateSettings$1) == objF) {
                            return objF;
                        }
                        r4 = mutex;
                    } else {
                        if (r8 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        r2 = (Mutex) remoteSettings$updateSettings$1.f92311l;
                        try {
                            ResultKt.m150695b(objM86698a);
                            obj2 = null;
                            r4 = r2;
                        } catch (Throwable th) {
                            th = th;
                            obj = null;
                            r3 = r2;
                            r3.mo159706e(obj);
                            throw th;
                        }
                    }
                    try {
                        Unit unit2 = Unit.f175455a;
                        r4.mo159706e(obj2);
                        return Unit.f175455a;
                    } catch (Throwable th2) {
                        th = th2;
                        obj = null;
                        r3 = r4;
                        r3.mo159706e(obj);
                        throw th;
                    }
                }
                ResultKt.m150695b(objM86698a);
                if (!this.fetchInProgress.mo159704b() && !m86807f().m86835d()) {
                    return Unit.f175455a;
                }
                Mutex mutex2 = this.fetchInProgress;
                remoteSettings$updateSettings$1.f92311l = this;
                remoteSettings$updateSettings$1.f92312m = mutex2;
                remoteSettings$updateSettings$1.f92315p = 1;
                if (mutex2.mo159705d(null, remoteSettings$updateSettings$1) == objF) {
                    return objF;
                }
                mutex = mutex2;
                remoteSettings = this;
                if (!remoteSettings.m86807f().m86835d()) {
                    Log.d("SessionConfigFetcher", "Remote settings cache not expired. Using cached values.");
                    Unit unit3 = Unit.f175455a;
                    mutex.mo159706e(null);
                    return unit3;
                }
                InstallationId.Companion companion = InstallationId.INSTANCE;
                FirebaseInstallationsApi firebaseInstallationsApi = remoteSettings.firebaseInstallationsApi;
                remoteSettings$updateSettings$1.f92311l = remoteSettings;
                remoteSettings$updateSettings$1.f92312m = mutex;
                remoteSettings$updateSettings$1.f92315p = 2;
                objM86698a = companion.m86698a(firebaseInstallationsApi, remoteSettings$updateSettings$1);
                if (objM86698a == objF) {
                    return objF;
                }
                fid = ((InstallationId) objM86698a).getFid();
                if (Intrinsics.m151739e(fid, "")) {
                    Log.w("SessionConfigFetcher", "Error getting Firebase Installation ID. Skipping this Session Event.");
                    Unit unit4 = Unit.f175455a;
                    mutex.mo159706e(null);
                    return unit4;
                }
                Pair pairM150704a4 = TuplesKt.m150704a("X-Crashlytics-Installation-ID", fid);
                StringCompanionObject stringCompanionObject2 = StringCompanionObject.f175975a;
                String str2 = String.format("%s/%s", Arrays.copyOf(new Object[]{Build.MANUFACTURER, Build.MODEL}, 2));
                Intrinsics.m151743i(str2, "format(format, *args)");
                Pair pairM150704a5 = TuplesKt.m150704a("X-Crashlytics-Device-Model", remoteSettings.m86808g(str2));
                String INCREMENTAL2 = Build.VERSION.INCREMENTAL;
                Intrinsics.m151743i(INCREMENTAL2, "INCREMENTAL");
                Pair pairM150704a6 = TuplesKt.m150704a("X-Crashlytics-OS-Build-Version", remoteSettings.m86808g(INCREMENTAL2));
                String RELEASE2 = Build.VERSION.RELEASE;
                Intrinsics.m151743i(RELEASE2, "RELEASE");
                mapO = MapsKt.m151210o(pairM150704a4, pairM150704a5, pairM150704a6, TuplesKt.m150704a("X-Crashlytics-OS-Display-Version", remoteSettings.m86808g(RELEASE2)), TuplesKt.m150704a("X-Crashlytics-API-Client-Version", remoteSettings.appInfo.getSessionSdkVersion()));
                Log.d("SessionConfigFetcher", "Fetching settings from server.");
                crashlyticsSettingsFetcher = remoteSettings.configsFetcher;
                obj2 = null;
                remoteSettings$updateSettings$2$1 = new RemoteSettings$updateSettings$2$1(remoteSettings, null);
                remoteSettings$updateSettings$2$2 = new RemoteSettings$updateSettings$2$2(null);
                remoteSettings$updateSettings$1.f92311l = mutex;
                remoteSettings$updateSettings$1.f92312m = null;
                remoteSettings$updateSettings$1.f92315p = 3;
                if (crashlyticsSettingsFetcher.mo86801a(mapO, remoteSettings$updateSettings$2$1, remoteSettings$updateSettings$2$2, remoteSettings$updateSettings$1) == objF) {
                    return objF;
                }
                r4 = mutex;
                Unit unit5 = Unit.f175455a;
                r4.mo159706e(obj2);
                return Unit.f175455a;
            } catch (Throwable th3) {
                th = th3;
                r4 = mutex;
                obj = null;
                r3 = r4;
                r3.mo159706e(obj);
                throw th;
            }
        } catch (Throwable th4) {
            th = th4;
            r2 = r8;
        }
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    /* JADX INFO: renamed from: c */
    public Boolean mo86804c() {
        return m86807f().m86839h();
    }

    @Override // com.google.firebase.sessions.settings.SettingsProvider
    /* JADX INFO: renamed from: d */
    public Duration mo86805d() {
        Integer numM86837f = m86807f().m86837f();
        if (numM86837f == null) {
            return null;
        }
        Duration.Companion companion = Duration.INSTANCE;
        return Duration.m158137g(DurationKt.m158179s(numM86837f.intValue(), DurationUnit.SECONDS));
    }
}
