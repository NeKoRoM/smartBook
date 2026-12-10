package com.google.firebase.database;

import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.database.core.DatabaseConfig;
import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.RepoInfo;
import com.google.firebase.database.core.RepoManager;
import com.google.firebase.database.core.utilities.ParsedUrl;
import com.google.firebase.database.core.utilities.Utilities;
import com.google.firebase.database.core.utilities.Validation;
import com.google.firebase.emulators.EmulatedServiceSettings;

/* JADX INFO: loaded from: classes12.dex */
public class FirebaseDatabase {

    /* JADX INFO: renamed from: a */
    private final FirebaseApp f89980a;

    /* JADX INFO: renamed from: b */
    private final RepoInfo f89981b;

    /* JADX INFO: renamed from: c */
    private final DatabaseConfig f89982c;

    /* JADX INFO: renamed from: d */
    private EmulatedServiceSettings f89983d;

    /* JADX INFO: renamed from: e */
    private Repo f89984e;

    /* JADX INFO: renamed from: com.google.firebase.database.FirebaseDatabase$1 */
    /* JADX INFO: loaded from: classes5.dex */
    class RunnableC118771 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ FirebaseDatabase f89985b;

        @Override // java.lang.Runnable
        public void run() {
            this.f89985b.f89984e.m84253b0();
        }
    }

    FirebaseDatabase(FirebaseApp firebaseApp, RepoInfo repoInfo, DatabaseConfig databaseConfig) {
        this.f89980a = firebaseApp;
        this.f89981b = repoInfo;
        this.f89982c = databaseConfig;
    }

    /* JADX INFO: renamed from: b */
    private synchronized void m83710b() {
        if (this.f89984e == null) {
            this.f89981b.m84292a(this.f89983d);
            this.f89984e = RepoManager.m84295c(this.f89982c, this.f89981b, this);
        }
    }

    /* JADX INFO: renamed from: c */
    public static FirebaseDatabase m83711c() {
        FirebaseApp firebaseAppM82267l = FirebaseApp.m82267l();
        if (firebaseAppM82267l != null) {
            return m83712d(firebaseAppM82267l);
        }
        throw new DatabaseException("You must call FirebaseApp.initialize() first.");
    }

    /* JADX INFO: renamed from: d */
    public static FirebaseDatabase m83712d(FirebaseApp firebaseApp) {
        String strM82308d = firebaseApp.m82281n().m82308d();
        if (strM82308d == null) {
            if (firebaseApp.m82281n().m82310f() == null) {
                throw new DatabaseException("Failed to get FirebaseDatabase instance: Can't determine Firebase Database URL. Be sure to include a Project ID in your configuration.");
            }
            strM82308d = "https://" + firebaseApp.m82281n().m82310f() + "-default-rtdb.firebaseio.com";
        }
        return m83713e(firebaseApp, strM82308d);
    }

    /* JADX INFO: renamed from: e */
    public static synchronized FirebaseDatabase m83713e(FirebaseApp firebaseApp, String str) {
        FirebaseDatabaseComponent firebaseDatabaseComponent;
        ParsedUrl parsedUrlM84589h;
        if (TextUtils.isEmpty(str)) {
            throw new DatabaseException("Failed to get FirebaseDatabase instance: Specify DatabaseURL within FirebaseApp or from your getInstance() call.");
        }
        Preconditions.checkNotNull(firebaseApp, "Provided FirebaseApp must not be null.");
        firebaseDatabaseComponent = (FirebaseDatabaseComponent) firebaseApp.m82278j(FirebaseDatabaseComponent.class);
        Preconditions.checkNotNull(firebaseDatabaseComponent, "Firebase Database component is not present.");
        parsedUrlM84589h = Utilities.m84589h(str);
        if (!parsedUrlM84589h.f90647b.isEmpty()) {
            throw new DatabaseException("Specified Database URL '" + str + "' is invalid. It should point to the root of a Firebase Database but it includes a path: " + parsedUrlM84589h.f90647b.toString());
        }
        return firebaseDatabaseComponent.m83717a(parsedUrlM84589h.f90646a);
    }

    /* JADX INFO: renamed from: g */
    public static String m83714g() {
        return "21.0.0";
    }

    /* JADX INFO: renamed from: f */
    public DatabaseReference m83715f(String str) {
        m83710b();
        if (str == null) {
            throw new NullPointerException("Can't pass null for argument 'pathString' in FirebaseDatabase.getReference()");
        }
        Validation.m84599f(str);
        return new DatabaseReference(this.f89984e, new Path(str));
    }

    /* JADX INFO: renamed from: h */
    public void m83716h() {
        m83710b();
        RepoManager.m84296d(this.f89984e);
    }
}
