package com.google.firebase.database;

import com.google.firebase.database.core.Path;
import com.google.firebase.database.core.Repo;
import com.google.firebase.database.core.utilities.Pair;
import com.google.firebase.database.snapshot.Node;
import java.util.Map;

/* JADX INFO: loaded from: classes14.dex */
public class OnDisconnect {

    /* JADX INFO: renamed from: a */
    private Repo f90002a;

    /* JADX INFO: renamed from: b */
    private Path f90003b;

    /* JADX INFO: renamed from: com.google.firebase.database.OnDisconnect$1 */
    /* JADX INFO: loaded from: classes4.dex */
    class RunnableC118801 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Node f90004b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Pair f90005c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ OnDisconnect f90006d;

        @Override // java.lang.Runnable
        public void run() {
            this.f90006d.f90002a.m84249V(this.f90006d.f90003b, this.f90004b, (DatabaseReference.CompletionListener) this.f90005c.m84566b());
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.OnDisconnect$2 */
    /* JADX INFO: loaded from: classes7.dex */
    class RunnableC118812 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Map f90007b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Pair f90008c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Map f90009d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ OnDisconnect f90010f;

        @Override // java.lang.Runnable
        public void run() {
            this.f90010f.f90002a.m84250W(this.f90010f.f90003b, this.f90007b, (DatabaseReference.CompletionListener) this.f90008c.m84566b(), this.f90009d);
        }
    }

    /* JADX INFO: renamed from: com.google.firebase.database.OnDisconnect$3 */
    /* JADX INFO: loaded from: classes10.dex */
    class RunnableC118823 implements Runnable {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Pair f90011b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ OnDisconnect f90012c;

        @Override // java.lang.Runnable
        public void run() {
            this.f90012c.f90002a.m84248U(this.f90012c.f90003b, (DatabaseReference.CompletionListener) this.f90011b.m84566b());
        }
    }
}
