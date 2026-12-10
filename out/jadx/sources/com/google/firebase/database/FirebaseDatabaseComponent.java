package com.google.firebase.database;

import com.google.firebase.FirebaseApp;
import com.google.firebase.database.android.AndroidAppCheckTokenProvider;
import com.google.firebase.database.android.AndroidAuthTokenProvider;
import com.google.firebase.database.core.DatabaseConfig;
import com.google.firebase.database.core.RepoInfo;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
class FirebaseDatabaseComponent {

    /* JADX INFO: renamed from: a */
    private final Map f89986a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final FirebaseApp f89987b;

    /* JADX INFO: renamed from: c */
    private final TokenProvider f89988c;

    /* JADX INFO: renamed from: d */
    private final TokenProvider f89989d;

    FirebaseDatabaseComponent(FirebaseApp firebaseApp, Deferred deferred, Deferred deferred2) {
        this.f89987b = firebaseApp;
        this.f89988c = new AndroidAuthTokenProvider(deferred);
        this.f89989d = new AndroidAppCheckTokenProvider(deferred2);
    }

    /* JADX INFO: renamed from: a */
    synchronized FirebaseDatabase m83717a(RepoInfo repoInfo) {
        FirebaseDatabase firebaseDatabase;
        try {
            firebaseDatabase = (FirebaseDatabase) this.f89986a.get(repoInfo);
            if (firebaseDatabase == null) {
                DatabaseConfig databaseConfig = new DatabaseConfig();
                if (!this.f89987b.m82284u()) {
                    databaseConfig.m84174M(this.f89987b.m82280m());
                }
                databaseConfig.m84173L(this.f89987b);
                databaseConfig.m84172K(this.f89988c);
                databaseConfig.m84171J(this.f89989d);
                FirebaseDatabase firebaseDatabase2 = new FirebaseDatabase(this.f89987b, repoInfo, databaseConfig);
                this.f89986a.put(repoInfo, firebaseDatabase2);
                firebaseDatabase = firebaseDatabase2;
            }
        } catch (Throwable th) {
            throw th;
        }
        return firebaseDatabase;
    }
}
