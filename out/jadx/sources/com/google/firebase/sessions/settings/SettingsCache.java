package com.google.firebase.sessions.settings;

import android.util.Log;
import androidx.content.core.DataStore;
import androidx.content.preferences.core.Preferences;
import androidx.content.preferences.core.PreferencesKeys;
import androidx.content.preferences.core.PreferencesKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(m150670d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 32\u00020\u0001:\u00014B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\t\u0010\nJ1\u0010\u000f\u001a\u00020\b\"\u0004\b\u0000\u0010\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0000H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u001a\u001a\u0004\u0018\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0011H\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010 \u001a\u00020\b2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0016H\u0086@ø\u0001\u0000¢\u0006\u0004\b \u0010!J\u001d\u0010#\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u001d\u0010&\u001a\u00020\b2\b\u0010%\u001a\u0004\u0018\u00010\u0019H\u0086@ø\u0001\u0000¢\u0006\u0004\b&\u0010$J\u001d\u0010)\u001a\u00020\b2\b\u0010(\u001a\u0004\u0018\u00010'H\u0086@ø\u0001\u0000¢\u0006\u0004\b)\u0010*J\u0013\u0010+\u001a\u00020\bH\u0081@ø\u0001\u0000¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0016\u00102\u001a\u00020/8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b0\u00101\u0082\u0002\u0004\n\u0002\b\u0019¨\u00065"}, m150671d2 = {"Lcom/google/firebase/sessions/settings/SettingsCache;", "", "Landroidx/datastore/core/DataStore;", "Landroidx/datastore/preferences/core/Preferences;", "dataStore", "<init>", "(Landroidx/datastore/core/DataStore;)V", "preferences", "", "m", "(Landroidx/datastore/preferences/core/Preferences;)V", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Landroidx/datastore/preferences/core/Preferences$Key;", C14170v8.h.f104159W, "value", "i", "(Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "()Z", "h", "()Ljava/lang/Boolean;", "", "g", "()Ljava/lang/Double;", "", "f", "()Ljava/lang/Integer;", "enabled", "o", "(Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rate", "j", "(Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "timeoutInSeconds", C13832nb.f102296q, "(Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cacheDurationInSeconds", CampaignEx.JSON_KEY_AD_K, "", "cacheUpdatedTime", "l", "(Ljava/lang/Long;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "e", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "Landroidx/datastore/core/DataStore;", "Lcom/google/firebase/sessions/settings/SessionConfigs;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/google/firebase/sessions/settings/SessionConfigs;", "sessionConfigs", "c", "Companion", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class SettingsCache {

    /* JADX INFO: renamed from: c */
    private static final Companion f92347c = new Companion(null);

    /* JADX INFO: renamed from: d */
    private static final Preferences.Key f92348d = PreferencesKeys.m29099a("firebase_sessions_enabled");

    /* JADX INFO: renamed from: e */
    private static final Preferences.Key f92349e = PreferencesKeys.m29100b("firebase_sessions_sampling_rate");

    /* JADX INFO: renamed from: f */
    private static final Preferences.Key f92350f = PreferencesKeys.m29102d("firebase_sessions_restart_timeout");

    /* JADX INFO: renamed from: g */
    private static final Preferences.Key f92351g = PreferencesKeys.m29102d("firebase_sessions_cache_duration");

    /* JADX INFO: renamed from: h */
    private static final Preferences.Key f92352h = PreferencesKeys.m29103e("firebase_sessions_cache_updated_time");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final DataStore dataStore;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private SessionConfigs sessionConfigs;

    /* JADX INFO: renamed from: com.google.firebase.sessions.settings.SettingsCache$1 */
    /* JADX INFO: loaded from: classes4.dex */
    @Metadata(m150670d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u008a@"}, m150671d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, m150672k = 3, m150673mv = {1, 8, 0}, m150675xi = 48)
    @DebugMetadata(m151440c = "com.google.firebase.sessions.settings.SettingsCache$1", m151441f = "SettingsCache.kt", m151442l = {46}, m151443m = "invokeSuspend")
    static final class C122331 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: l */
        Object f92355l;

        /* JADX INFO: renamed from: m */
        int f92356m;

        C122331(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return SettingsCache.this.new C122331(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((C122331) create(coroutineScope, continuation)).invokeSuspend(Unit.f175455a);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            SettingsCache settingsCache;
            Object objF = IntrinsicsKt.m151432f();
            int i3 = this.f92356m;
            if (i3 == 0) {
                ResultKt.m150695b(obj);
                SettingsCache settingsCache2 = SettingsCache.this;
                Flow data = settingsCache2.dataStore.getData();
                this.f92355l = settingsCache2;
                this.f92356m = 1;
                Object objM159069A = FlowKt.m159069A(data, this);
                if (objM159069A == objF) {
                    return objF;
                }
                settingsCache = settingsCache2;
                obj = objM159069A;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                settingsCache = (SettingsCache) this.f92355l;
                ResultKt.m150695b(obj);
            }
            settingsCache.m86834m(((Preferences) obj).m29093d());
            return Unit.f175455a;
        }
    }

    /* JADX INFO: loaded from: classes14.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m150671d2 = {"Lcom/google/firebase/sessions/settings/SettingsCache$Companion;", "", "<init>", "()V", "", "TAG", "Ljava/lang/String;", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public SettingsCache(DataStore dataStore) {
        Intrinsics.m151744j(dataStore, "dataStore");
        this.dataStore = dataStore;
        BuildersKt__BuildersKt.m158290b(null, new C122331(null), 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: i */
    public final Object m86833i(Preferences.Key key, Object obj, Continuation continuation) {
        SettingsCache$updateConfigValue$1 settingsCache$updateConfigValue$1;
        if (continuation instanceof SettingsCache$updateConfigValue$1) {
            settingsCache$updateConfigValue$1 = (SettingsCache$updateConfigValue$1) continuation;
            int i3 = settingsCache$updateConfigValue$1.f92366n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                settingsCache$updateConfigValue$1.f92366n = i3 - Integer.MIN_VALUE;
            } else {
                settingsCache$updateConfigValue$1 = new SettingsCache$updateConfigValue$1(this, continuation);
            }
        } else {
            settingsCache$updateConfigValue$1 = new SettingsCache$updateConfigValue$1(this, continuation);
        }
        Object obj2 = settingsCache$updateConfigValue$1.f92364l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = settingsCache$updateConfigValue$1.f92366n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj2);
                DataStore dataStore = this.dataStore;
                SettingsCache$updateConfigValue$2 settingsCache$updateConfigValue$2 = new SettingsCache$updateConfigValue$2(obj, key, this, null);
                settingsCache$updateConfigValue$1.f92366n = 1;
                if (PreferencesKt.m29106a(dataStore, settingsCache$updateConfigValue$2, settingsCache$updateConfigValue$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj2);
            }
        } catch (IOException e3) {
            Log.w("SettingsCache", "Failed to update cache config value: " + e3);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public final void m86834m(Preferences preferences) {
        this.sessionConfigs = new SessionConfigs((Boolean) preferences.mo29081b(f92348d), (Double) preferences.mo29081b(f92349e), (Integer) preferences.mo29081b(f92350f), (Integer) preferences.mo29081b(f92351g), (Long) preferences.mo29081b(f92352h));
    }

    /* JADX INFO: renamed from: d */
    public final boolean m86835d() {
        SessionConfigs sessionConfigs = this.sessionConfigs;
        SessionConfigs sessionConfigs2 = null;
        if (sessionConfigs == null) {
            Intrinsics.m151734B("sessionConfigs");
            sessionConfigs = null;
        }
        Long cacheUpdatedTime = sessionConfigs.getCacheUpdatedTime();
        SessionConfigs sessionConfigs3 = this.sessionConfigs;
        if (sessionConfigs3 == null) {
            Intrinsics.m151734B("sessionConfigs");
        } else {
            sessionConfigs2 = sessionConfigs3;
        }
        Integer cacheDuration = sessionConfigs2.getCacheDuration();
        return cacheUpdatedTime == null || cacheDuration == null || (System.currentTimeMillis() - cacheUpdatedTime.longValue()) / ((long) 1000) >= ((long) cacheDuration.intValue());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    public final Object m86836e(Continuation continuation) {
        SettingsCache$removeConfigs$1 settingsCache$removeConfigs$1;
        if (continuation instanceof SettingsCache$removeConfigs$1) {
            settingsCache$removeConfigs$1 = (SettingsCache$removeConfigs$1) continuation;
            int i3 = settingsCache$removeConfigs$1.f92360n;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                settingsCache$removeConfigs$1.f92360n = i3 - Integer.MIN_VALUE;
            } else {
                settingsCache$removeConfigs$1 = new SettingsCache$removeConfigs$1(this, continuation);
            }
        } else {
            settingsCache$removeConfigs$1 = new SettingsCache$removeConfigs$1(this, continuation);
        }
        Object obj = settingsCache$removeConfigs$1.f92358l;
        Object objF = IntrinsicsKt.m151432f();
        int i4 = settingsCache$removeConfigs$1.f92360n;
        try {
            if (i4 == 0) {
                ResultKt.m150695b(obj);
                DataStore dataStore = this.dataStore;
                SettingsCache$removeConfigs$2 settingsCache$removeConfigs$2 = new SettingsCache$removeConfigs$2(this, null);
                settingsCache$removeConfigs$1.f92360n = 1;
                if (PreferencesKt.m29106a(dataStore, settingsCache$removeConfigs$2, settingsCache$removeConfigs$1) == objF) {
                    return objF;
                }
            } else {
                if (i4 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m150695b(obj);
            }
        } catch (IOException e3) {
            Log.w("SettingsCache", "Failed to remove config values: " + e3);
        }
        return Unit.f175455a;
    }

    /* JADX INFO: renamed from: f */
    public final Integer m86837f() {
        SessionConfigs sessionConfigs = this.sessionConfigs;
        if (sessionConfigs == null) {
            Intrinsics.m151734B("sessionConfigs");
            sessionConfigs = null;
        }
        return sessionConfigs.getSessionRestartTimeout();
    }

    /* JADX INFO: renamed from: g */
    public final Double m86838g() {
        SessionConfigs sessionConfigs = this.sessionConfigs;
        if (sessionConfigs == null) {
            Intrinsics.m151734B("sessionConfigs");
            sessionConfigs = null;
        }
        return sessionConfigs.getSessionSamplingRate();
    }

    /* JADX INFO: renamed from: h */
    public final Boolean m86839h() {
        SessionConfigs sessionConfigs = this.sessionConfigs;
        if (sessionConfigs == null) {
            Intrinsics.m151734B("sessionConfigs");
            sessionConfigs = null;
        }
        return sessionConfigs.getSessionEnabled();
    }

    /* JADX INFO: renamed from: j */
    public final Object m86840j(Double d3, Continuation continuation) {
        Object objM86833i = m86833i(f92349e, d3, continuation);
        return objM86833i == IntrinsicsKt.m151432f() ? objM86833i : Unit.f175455a;
    }

    /* JADX INFO: renamed from: k */
    public final Object m86841k(Integer num, Continuation continuation) {
        Object objM86833i = m86833i(f92351g, num, continuation);
        return objM86833i == IntrinsicsKt.m151432f() ? objM86833i : Unit.f175455a;
    }

    /* JADX INFO: renamed from: l */
    public final Object m86842l(Long l2, Continuation continuation) {
        Object objM86833i = m86833i(f92352h, l2, continuation);
        return objM86833i == IntrinsicsKt.m151432f() ? objM86833i : Unit.f175455a;
    }

    /* JADX INFO: renamed from: n */
    public final Object m86843n(Integer num, Continuation continuation) {
        Object objM86833i = m86833i(f92350f, num, continuation);
        return objM86833i == IntrinsicsKt.m151432f() ? objM86833i : Unit.f175455a;
    }

    /* JADX INFO: renamed from: o */
    public final Object m86844o(Boolean bool, Continuation continuation) {
        Object objM86833i = m86833i(f92348d, bool, continuation);
        return objM86833i == IntrinsicsKt.m151432f() ? objM86833i : Unit.f175455a;
    }
}
