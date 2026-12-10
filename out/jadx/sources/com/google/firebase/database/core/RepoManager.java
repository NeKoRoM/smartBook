package com.google.firebase.database.core;

import com.google.firebase.database.FirebaseDatabase;
import com.unity3d.services.UnityAdsConstants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes11.dex */
public class RepoManager {

    /* JADX INFO: renamed from: b */
    private static final RepoManager f90445b = new RepoManager();

    /* JADX INFO: renamed from: a */
    private final Map f90446a = new HashMap();

    /* JADX INFO: renamed from: com.google.firebase.database.core.RepoManager$1 */
    /* JADX INFO: loaded from: classes2.dex */
    class RunnableC119621 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Repo f90447b;

        @Override // java.lang.Runnable
        public void run() {
            this.f90447b.m84245Q();
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.core.RepoManager$3 */
    /* JADX INFO: loaded from: classes3.dex */
    class RunnableC119643 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f90449b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ RepoManager f90450c;

        @Override // java.lang.Runnable
        public void run() {
            boolean z2;
            synchronized (this.f90450c.f90446a) {
                try {
                    if (this.f90450c.f90446a.containsKey(this.f90449b)) {
                        Iterator it = ((Map) this.f90450c.f90446a.get(this.f90449b)).values().iterator();
                        loop0: while (true) {
                            while (true) {
                                if (!it.hasNext()) {
                                    break loop0;
                                }
                                Repo repo = (Repo) it.next();
                                repo.m84245Q();
                                z2 = z2 && !repo.m84244P();
                            }
                        }
                        if (z2) {
                            this.f90449b.m84152H();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.core.RepoManager$4 */
    /* JADX INFO: loaded from: classes9.dex */
    class RunnableC119654 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Context f90451b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ RepoManager f90452c;

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f90452c.f90446a) {
                try {
                    if (this.f90452c.f90446a.containsKey(this.f90451b)) {
                        Iterator it = ((Map) this.f90452c.f90446a.get(this.f90451b)).values().iterator();
                        while (it.hasNext()) {
                            ((Repo) it.next()).m84255g0();
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private Repo m84294b(Context context, RepoInfo repoInfo, FirebaseDatabase firebaseDatabase) {
        Repo repo;
        context.m84154k();
        String str = "https://" + repoInfo.f90441a + UnityAdsConstants.DefaultUrls.AD_ASSET_PATH + repoInfo.f90443c;
        synchronized (this.f90446a) {
            try {
                if (!this.f90446a.containsKey(context)) {
                    this.f90446a.put(context, new HashMap());
                }
                Map map = (Map) this.f90446a.get(context);
                if (map.containsKey(str)) {
                    throw new IllegalStateException("createLocalRepo() called for existing repo.");
                }
                repo = new Repo(repoInfo, context, firebaseDatabase);
                map.put(str, repo);
            } catch (Throwable th) {
                throw th;
            }
        }
        return repo;
    }

    /* JADX INFO: renamed from: c */
    public static Repo m84295c(Context context, RepoInfo repoInfo, FirebaseDatabase firebaseDatabase) {
        return f90445b.m84294b(context, repoInfo, firebaseDatabase);
    }

    /* JADX INFO: renamed from: d */
    public static void m84296d(final Repo repo) {
        repo.m84257j0(new Runnable() { // from class: com.google.firebase.database.core.RepoManager.2
            @Override // java.lang.Runnable
            public void run() {
                repo.m84255g0();
            }
        });
    }
}
