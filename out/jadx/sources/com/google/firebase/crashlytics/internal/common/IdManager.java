package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.InstallationTokenResult;
import com.unity3d.services.UnityAdsConstants;
import java.util.Locale;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes14.dex */
public class IdManager implements InstallIdProvider {

    /* JADX INFO: renamed from: g */
    private static final Pattern f89269g = Pattern.compile("[^\\p{Alnum}]");

    /* JADX INFO: renamed from: h */
    private static final String f89270h = Pattern.quote(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH);

    /* JADX INFO: renamed from: a */
    private final InstallerPackageNameProvider f89271a;

    /* JADX INFO: renamed from: b */
    private final Context f89272b;

    /* JADX INFO: renamed from: c */
    private final String f89273c;

    /* JADX INFO: renamed from: d */
    private final FirebaseInstallationsApi f89274d;

    /* JADX INFO: renamed from: e */
    private final DataCollectionArbiter f89275e;

    /* JADX INFO: renamed from: f */
    private InstallIdProvider.InstallIds f89276f;

    public IdManager(Context context, String str, FirebaseInstallationsApi firebaseInstallationsApi, DataCollectionArbiter dataCollectionArbiter) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f89272b = context;
        this.f89273c = str;
        this.f89274d = firebaseInstallationsApi;
        this.f89275e = dataCollectionArbiter;
        this.f89271a = new InstallerPackageNameProvider();
    }

    /* JADX INFO: renamed from: b */
    private synchronized String m82937b(String str, SharedPreferences sharedPreferences) {
        String strM82939e;
        strM82939e = m82939e(UUID.randomUUID().toString());
        Logger.m82701f().m82708i("Created new Crashlytics installation ID: " + strM82939e + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strM82939e).putString("firebase.installation.id", str).apply();
        return strM82939e;
    }

    /* JADX INFO: renamed from: c */
    static String m82938c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    /* JADX INFO: renamed from: e */
    private static String m82939e(String str) {
        return f89269g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    /* JADX INFO: renamed from: k */
    static boolean m82940k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    /* JADX INFO: renamed from: l */
    private String m82941l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    /* JADX INFO: renamed from: m */
    private String m82942m(String str) {
        return str.replaceAll(f89270h, "");
    }

    /* JADX INFO: renamed from: n */
    private boolean m82943n() {
        InstallIdProvider.InstallIds installIds = this.f89276f;
        return installIds == null || (installIds.mo82731e() == null && this.f89275e.m82922d());
    }

    @Override // com.google.firebase.crashlytics.internal.common.InstallIdProvider
    /* JADX INFO: renamed from: a */
    public synchronized InstallIdProvider.InstallIds mo82944a() {
        if (!m82943n()) {
            return this.f89276f;
        }
        Logger.m82701f().m82708i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesM82768q = CommonUtils.m82768q(this.f89272b);
        String string = sharedPreferencesM82768q.getString("firebase.installation.id", null);
        Logger.m82701f().m82708i("Cached Firebase Installation ID: " + string);
        if (this.f89275e.m82922d()) {
            FirebaseInstallationId firebaseInstallationIdM82945d = m82945d(false);
            Logger.m82701f().m82708i("Fetched Firebase Installation ID: " + firebaseInstallationIdM82945d.getFid());
            if (firebaseInstallationIdM82945d.getFid() == null) {
                firebaseInstallationIdM82945d = new FirebaseInstallationId(string == null ? m82938c() : string, null);
            }
            if (Objects.equals(firebaseInstallationIdM82945d.getFid(), string)) {
                this.f89276f = InstallIdProvider.InstallIds.m82951a(m82941l(sharedPreferencesM82768q), firebaseInstallationIdM82945d);
            } else {
                this.f89276f = InstallIdProvider.InstallIds.m82951a(m82937b(firebaseInstallationIdM82945d.getFid(), sharedPreferencesM82768q), firebaseInstallationIdM82945d);
            }
        } else if (m82940k(string)) {
            this.f89276f = InstallIdProvider.InstallIds.m82952b(m82941l(sharedPreferencesM82768q));
        } else {
            this.f89276f = InstallIdProvider.InstallIds.m82952b(m82937b(m82938c(), sharedPreferencesM82768q));
        }
        Logger.m82701f().m82708i("Install IDs: " + this.f89276f);
        return this.f89276f;
    }

    /* JADX INFO: renamed from: d */
    public FirebaseInstallationId m82945d(boolean z2) {
        String strMo85072b;
        CrashlyticsWorkers.m83012e();
        String str = null;
        if (z2) {
            try {
                strMo85072b = ((InstallationTokenResult) Tasks.await(this.f89274d.mo85109a(false), 10000L, TimeUnit.MILLISECONDS)).mo85072b();
            } catch (Exception e3) {
                Logger.m82701f().m82711l("Error getting Firebase authentication token.", e3);
                strMo85072b = null;
            }
        } else {
            strMo85072b = null;
        }
        try {
            str = (String) Tasks.await(this.f89274d.getId(), 10000L, TimeUnit.MILLISECONDS);
        } catch (Exception e4) {
            Logger.m82701f().m82711l("Error getting Firebase installation id.", e4);
        }
        return new FirebaseInstallationId(str, strMo85072b);
    }

    /* JADX INFO: renamed from: f */
    public String m82946f() {
        return this.f89273c;
    }

    /* JADX INFO: renamed from: g */
    public String m82947g() {
        return this.f89271a.m82954a(this.f89272b);
    }

    /* JADX INFO: renamed from: h */
    public String m82948h() {
        return String.format(Locale.US, "%s/%s", m82942m(Build.MANUFACTURER), m82942m(Build.MODEL));
    }

    /* JADX INFO: renamed from: i */
    public String m82949i() {
        return m82942m(Build.VERSION.INCREMENTAL);
    }

    /* JADX INFO: renamed from: j */
    public String m82950j() {
        return m82942m(Build.VERSION.RELEASE);
    }
}
