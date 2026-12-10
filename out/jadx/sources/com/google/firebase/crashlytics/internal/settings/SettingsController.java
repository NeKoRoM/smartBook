package com.google.firebase.crashlytics.internal.settings;

import android.content.Context;
import android.content.SharedPreferences;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.DeliveryMechanism;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.common.SystemCurrentTimeProvider;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class SettingsController implements SettingsProvider {

    /* JADX INFO: renamed from: a */
    private final Context f89895a;

    /* JADX INFO: renamed from: b */
    private final SettingsRequest f89896b;

    /* JADX INFO: renamed from: c */
    private final SettingsJsonParser f89897c;

    /* JADX INFO: renamed from: d */
    private final CurrentTimeProvider f89898d;

    /* JADX INFO: renamed from: e */
    private final CachedSettingsIo f89899e;

    /* JADX INFO: renamed from: f */
    private final SettingsSpiCall f89900f;

    /* JADX INFO: renamed from: g */
    private final DataCollectionArbiter f89901g;

    /* JADX INFO: renamed from: h */
    private final AtomicReference f89902h;

    /* JADX INFO: renamed from: i */
    private final AtomicReference f89903i;

    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.settings.SettingsController$1 */
    /* JADX INFO: loaded from: classes13.dex */
    class C118641 implements SuccessContinuation<Void, Void> {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CrashlyticsWorkers f89904a;

        C118641(CrashlyticsWorkers crashlyticsWorkers) {
            this.f89904a = crashlyticsWorkers;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public /* synthetic */ JSONObject m83660b() {
            return SettingsController.this.f89900f.mo83635a(SettingsController.this.f89896b, true);
        }

        @Override // com.google.android.gms.tasks.SuccessContinuation
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public Task then(Void r5) throws Throwable {
            JSONObject jSONObject = (JSONObject) this.f89904a.network.m83005c().submit(new Callable() { // from class: com.google.firebase.crashlytics.internal.settings.a
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.f89916b.m83660b();
                }
            }).get();
            if (jSONObject != null) {
                Settings settingsM83663b = SettingsController.this.f89897c.m83663b(jSONObject);
                SettingsController.this.f89899e.m83628c(settingsM83663b.f89880c, jSONObject);
                SettingsController.this.m83652q(jSONObject, "Loaded settings: ");
                SettingsController settingsController = SettingsController.this;
                settingsController.m83653r(settingsController.f89896b.f89912f);
                SettingsController.this.f89902h.set(settingsM83663b);
                ((TaskCompletionSource) SettingsController.this.f89903i.get()).trySetResult(settingsM83663b);
            }
            return Tasks.forResult(null);
        }
    }

    SettingsController(Context context, SettingsRequest settingsRequest, CurrentTimeProvider currentTimeProvider, SettingsJsonParser settingsJsonParser, CachedSettingsIo cachedSettingsIo, SettingsSpiCall settingsSpiCall, DataCollectionArbiter dataCollectionArbiter) {
        AtomicReference atomicReference = new AtomicReference();
        this.f89902h = atomicReference;
        this.f89903i = new AtomicReference(new TaskCompletionSource());
        this.f89895a = context;
        this.f89896b = settingsRequest;
        this.f89898d = currentTimeProvider;
        this.f89897c = settingsJsonParser;
        this.f89899e = cachedSettingsIo;
        this.f89900f = settingsSpiCall;
        this.f89901g = dataCollectionArbiter;
        atomicReference.set(DefaultSettingsJsonTransform.m83629b(currentTimeProvider));
    }

    /* JADX INFO: renamed from: l */
    public static SettingsController m83649l(Context context, String str, IdManager idManager, HttpRequestFactory httpRequestFactory, String str2, String str3, FileStore fileStore, DataCollectionArbiter dataCollectionArbiter) {
        String strM82947g = idManager.m82947g();
        SystemCurrentTimeProvider systemCurrentTimeProvider = new SystemCurrentTimeProvider();
        return new SettingsController(context, new SettingsRequest(str, idManager.m82948h(), idManager.m82949i(), idManager.m82950j(), idManager, CommonUtils.m82759h(CommonUtils.m82764m(context), str, str3, str2), str3, str2, DeliveryMechanism.m82927b(strM82947g).m82928c()), systemCurrentTimeProvider, new SettingsJsonParser(systemCurrentTimeProvider), new CachedSettingsIo(fileStore), new DefaultSettingsSpiCall(String.format(Locale.US, "https://firebase-settings.crashlytics.com/spi/v2/platforms/android/gmp/%s/settings", str), httpRequestFactory), dataCollectionArbiter);
    }

    /* JADX INFO: renamed from: m */
    private Settings m83650m(SettingsCacheBehavior settingsCacheBehavior) throws Throwable {
        Settings settings = null;
        try {
            if (!SettingsCacheBehavior.SKIP_CACHE_LOOKUP.equals(settingsCacheBehavior)) {
                JSONObject jSONObjectM83627b = this.f89899e.m83627b();
                if (jSONObjectM83627b != null) {
                    Settings settingsM83663b = this.f89897c.m83663b(jSONObjectM83627b);
                    if (settingsM83663b != null) {
                        m83652q(jSONObjectM83627b, "Loaded cached settings: ");
                        long currentTimeMillis = this.f89898d.getCurrentTimeMillis();
                        if (SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION.equals(settingsCacheBehavior) || !settingsM83663b.m83639a(currentTimeMillis)) {
                            try {
                                Logger.m82701f().m82708i("Returning cached settings.");
                                settings = settingsM83663b;
                            } catch (Exception e3) {
                                e = e3;
                                settings = settingsM83663b;
                                Logger.m82701f().m82705e("Failed to get cached settings", e);
                            }
                        } else {
                            Logger.m82701f().m82708i("Cached settings have expired.");
                        }
                    } else {
                        Logger.m82701f().m82705e("Failed to parse cached settings data.", null);
                    }
                } else {
                    Logger.m82701f().m82702b("No cached settings data found.");
                }
            }
        } catch (Exception e4) {
            e = e4;
        }
        return settings;
    }

    /* JADX INFO: renamed from: n */
    private String m83651n() {
        return CommonUtils.m82768q(this.f89895a).getString("existing_instance_identifier", "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public void m83652q(JSONObject jSONObject, String str) {
        Logger.m82701f().m82702b(str + jSONObject.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public boolean m83653r(String str) {
        SharedPreferences.Editor editorEdit = CommonUtils.m82768q(this.f89895a).edit();
        editorEdit.putString("existing_instance_identifier", str);
        editorEdit.apply();
        return true;
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsProvider
    /* JADX INFO: renamed from: a */
    public Settings mo83654a() {
        return (Settings) this.f89902h.get();
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsProvider
    /* JADX INFO: renamed from: b */
    public Task mo83655b() {
        return ((TaskCompletionSource) this.f89903i.get()).getTask();
    }

    /* JADX INFO: renamed from: k */
    boolean m83656k() {
        return !m83651n().equals(this.f89896b.f89912f);
    }

    /* JADX INFO: renamed from: o */
    public Task m83657o(CrashlyticsWorkers crashlyticsWorkers) {
        return m83658p(SettingsCacheBehavior.USE_CACHE, crashlyticsWorkers);
    }

    /* JADX INFO: renamed from: p */
    public Task m83658p(SettingsCacheBehavior settingsCacheBehavior, CrashlyticsWorkers crashlyticsWorkers) throws Throwable {
        Settings settingsM83650m;
        if (!m83656k() && (settingsM83650m = m83650m(settingsCacheBehavior)) != null) {
            this.f89902h.set(settingsM83650m);
            ((TaskCompletionSource) this.f89903i.get()).trySetResult(settingsM83650m);
            return Tasks.forResult(null);
        }
        Settings settingsM83650m2 = m83650m(SettingsCacheBehavior.IGNORE_CACHE_EXPIRATION);
        if (settingsM83650m2 != null) {
            this.f89902h.set(settingsM83650m2);
            ((TaskCompletionSource) this.f89903i.get()).trySetResult(settingsM83650m2);
        }
        return this.f89901g.m82925k().onSuccessTask(crashlyticsWorkers.common, new C118641(crashlyticsWorkers));
    }
}
