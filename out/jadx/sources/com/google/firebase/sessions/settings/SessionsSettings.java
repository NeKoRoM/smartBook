package com.google.firebase.sessions.settings;

import android.content.Context;
import android.util.Log;
import androidx.content.core.CorruptionException;
import androidx.content.core.DataStore;
import androidx.content.core.handlers.ReplaceFileCorruptionHandler;
import androidx.content.preferences.PreferenceDataStoreDelegateKt;
import androidx.content.preferences.core.Preferences;
import androidx.content.preferences.core.PreferencesFactory;
import com.google.firebase.Firebase;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseKt;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.sessions.ApplicationInfo;
import com.google.firebase.sessions.ProcessDetailsProvider;
import com.google.firebase.sessions.SessionDataStoreConfigs;
import com.google.firebase.sessions.SessionEvents;
import com.json.C13467f5;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\r\b\u0000\u0018\u0000 '2\u00020\u0001:\u0001)B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B1\b\u0012\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0005\u0010\u0010B)\b\u0016\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0005\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001d\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u0019H\u0002ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0013\u0010\u001e\u001a\u00020\u001dH\u0086@ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0004\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010!R\u0011\u0010%\u001a\u00020\u00168F¢\u0006\u0006\u001a\u0004\b#\u0010$R\u0011\u0010\u0015\u001a\u00020\u00148F¢\u0006\u0006\u001a\u0004\b\"\u0010&R\u001a\u0010\u001a\u001a\u00020\u00198Fø\u0001\u0001ø\u0001\u0000ø\u0001\u0002¢\u0006\u0006\u001a\u0004\b'\u0010(\u0082\u0002\u000f\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0002\b!¨\u0006*"}, m150671d2 = {"Lcom/google/firebase/sessions/settings/SessionsSettings;", "", "Lcom/google/firebase/sessions/settings/SettingsProvider;", "localOverrideSettings", "remoteSettings", "<init>", "(Lcom/google/firebase/sessions/settings/SettingsProvider;Lcom/google/firebase/sessions/settings/SettingsProvider;)V", "Landroid/content/Context;", "context", "Lkotlin/coroutines/CoroutineContext;", "blockingDispatcher", "backgroundDispatcher", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "firebaseInstallationsApi", "Lcom/google/firebase/sessions/ApplicationInfo;", "appInfo", "(Landroid/content/Context;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/installations/FirebaseInstallationsApi;Lcom/google/firebase/sessions/ApplicationInfo;)V", "Lcom/google/firebase/FirebaseApp;", "firebaseApp", "(Lcom/google/firebase/FirebaseApp;Lkotlin/coroutines/CoroutineContext;Lkotlin/coroutines/CoroutineContext;Lcom/google/firebase/installations/FirebaseInstallationsApi;)V", "", "samplingRate", "", "e", "(D)Z", "Lkotlin/time/Duration;", "sessionRestartTimeout", "f", "(J)Z", "", "g", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Lcom/google/firebase/sessions/settings/SettingsProvider;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "sessionsEnabled", "()D", "c", "()J", "Companion", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SessionsSettings {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final ReadOnlyProperty f92338d = PreferenceDataStoreDelegateKt.m29020b(SessionDataStoreConfigs.f92174a.m86710b(), new ReplaceFileCorruptionHandler(new Function1<CorruptionException, Preferences>() { // from class: com.google.firebase.sessions.settings.SessionsSettings$Companion$dataStore$2
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Preferences invoke(CorruptionException ex) {
            Intrinsics.m151744j(ex, "ex");
            Log.w("SessionsSettings", "CorruptionException in settings DataStore in " + ProcessDetailsProvider.f92173a.m86708e() + '.', ex);
            return PreferencesFactory.m29097a();
        }
    }), null, null, 12, null);

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final SettingsProvider localOverrideSettings;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final SettingsProvider remoteSettings;

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0080\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R%\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005*\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u0011\u0010\u000f\u001a\u00020\f8F¢\u0006\u0006\u001a\u0004\b\r\u0010\u000eR\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m150671d2 = {"Lcom/google/firebase/sessions/settings/SessionsSettings$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore$delegate", "Lkotlin/properties/ReadOnlyProperty;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", "dataStore", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "c", "()Lcom/google/firebase/sessions/settings/SessionsSettings;", C13467f5.f100128o, "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ KProperty[] f92341a = {Reflection.m151776k(new PropertyReference2Impl(Companion.class, "dataStore", "getDataStore(Landroid/content/Context;)Landroidx/datastore/core/DataStore;", 0))};

        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final DataStore m86827b(Context context) {
            return (DataStore) SessionsSettings.f92338d.getValue(context, f92341a[0]);
        }

        /* JADX INFO: renamed from: c */
        public final SessionsSettings m86828c() {
            Object objM82278j = FirebaseKt.m82303a(Firebase.f88751a).m82278j(SessionsSettings.class);
            Intrinsics.m151743i(objM82278j, "Firebase.app[SessionsSettings::class.java]");
            return (SessionsSettings) objM82278j;
        }
    }

    private SessionsSettings(Context context, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, FirebaseInstallationsApi firebaseInstallationsApi, ApplicationInfo applicationInfo) {
        this(new LocalOverrideSettings(context), new RemoteSettings(coroutineContext2, firebaseInstallationsApi, applicationInfo, new RemoteSettingsFetcher(applicationInfo, coroutineContext, null, 4, null), INSTANCE.m86827b(context)));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SessionsSettings(FirebaseApp firebaseApp, CoroutineContext blockingDispatcher, CoroutineContext backgroundDispatcher, FirebaseInstallationsApi firebaseInstallationsApi) {
        Intrinsics.m151744j(firebaseApp, "firebaseApp");
        Intrinsics.m151744j(blockingDispatcher, "blockingDispatcher");
        Intrinsics.m151744j(backgroundDispatcher, "backgroundDispatcher");
        Intrinsics.m151744j(firebaseInstallationsApi, "firebaseInstallationsApi");
        Context contextM82279k = firebaseApp.m82279k();
        Intrinsics.m151743i(contextM82279k, "firebaseApp.applicationContext");
        this(contextM82279k, blockingDispatcher, backgroundDispatcher, firebaseInstallationsApi, SessionEvents.f92216a.m86736b(firebaseApp));
    }

    public SessionsSettings(SettingsProvider localOverrideSettings, SettingsProvider remoteSettings) {
        Intrinsics.m151744j(localOverrideSettings, "localOverrideSettings");
        Intrinsics.m151744j(remoteSettings, "remoteSettings");
        this.localOverrideSettings = localOverrideSettings;
        this.remoteSettings = remoteSettings;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m86820e(double samplingRate) {
        return 0.0d <= samplingRate && samplingRate <= 1.0d;
    }

    /* JADX INFO: renamed from: f */
    private final boolean m86821f(long sessionRestartTimeout) {
        return Duration.m158123H(sessionRestartTimeout) && Duration.m158118C(sessionRestartTimeout);
    }

    /* JADX INFO: renamed from: b */
    public final double m86822b() {
        Double dMo86802a = this.localOverrideSettings.mo86802a();
        if (dMo86802a != null) {
            double dDoubleValue = dMo86802a.doubleValue();
            if (m86820e(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double dMo86802a2 = this.remoteSettings.mo86802a();
        if (dMo86802a2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = dMo86802a2.doubleValue();
        if (m86820e(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    /* JADX INFO: renamed from: c */
    public final long m86823c() {
        Duration durationMo86805d = this.localOverrideSettings.mo86805d();
        if (durationMo86805d != null) {
            long rawValue = durationMo86805d.getRawValue();
            if (m86821f(rawValue)) {
                return rawValue;
            }
        }
        Duration durationMo86805d2 = this.remoteSettings.mo86805d();
        if (durationMo86805d2 != null) {
            long rawValue2 = durationMo86805d2.getRawValue();
            if (m86821f(rawValue2)) {
                return rawValue2;
            }
        }
        Duration.Companion companion = Duration.INSTANCE;
        return DurationKt.m158179s(30, DurationUnit.MINUTES);
    }

    /* JADX INFO: renamed from: d */
    public final boolean m86824d() {
        Boolean boolMo86804c = this.localOverrideSettings.mo86804c();
        if (boolMo86804c != null) {
            return boolMo86804c.booleanValue();
        }
        Boolean boolMo86804c2 = this.remoteSettings.mo86804c();
        if (boolMo86804c2 != null) {
            return boolMo86804c2.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: g */
    public final Object m86825g(Continuation continuation) {
        SessionsSettings$updateSettings$1 sessionsSettings$updateSettings$1;
        SessionsSettings sessionsSettings;
        if (continuation instanceof SessionsSettings$updateSettings$1) {
            sessionsSettings$updateSettings$1 = (SessionsSettings$updateSettings$1) continuation;
            int i3 = sessionsSettings$updateSettings$1.f92346o;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                sessionsSettings$updateSettings$1.f92346o = i3 - Integer.MIN_VALUE;
            } else {
                sessionsSettings$updateSettings$1 = new SessionsSettings$updateSettings$1(this, continuation);
            }
        } else {
            sessionsSettings$updateSettings$1 = new SessionsSettings$updateSettings$1(this, continuation);
        }
        Object obj = sessionsSettings$updateSettings$1.f92344m;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = sessionsSettings$updateSettings$1.f92346o;
        if (i4 != 0) {
            if (i4 == 1) {
                sessionsSettings = (SessionsSettings) sessionsSettings$updateSettings$1.f92343l;
                ResultKt.m150695b(obj);
            } else {
                if (i4 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
            return Unit.f175455a;
        }
        ResultKt.m150695b(obj);
        SettingsProvider settingsProvider = this.localOverrideSettings;
        sessionsSettings$updateSettings$1.f92343l = this;
        sessionsSettings$updateSettings$1.f92346o = 1;
        if (settingsProvider.mo86803b(sessionsSettings$updateSettings$1) == objF) {
            return objF;
        }
        sessionsSettings = this;
        SettingsProvider settingsProvider2 = sessionsSettings.remoteSettings;
        sessionsSettings$updateSettings$1.f92343l = null;
        sessionsSettings$updateSettings$1.f92346o = 2;
        if (settingsProvider2.mo86803b(sessionsSettings$updateSettings$1) == objF) {
            return objF;
        }
        return Unit.f175455a;
    }
}
