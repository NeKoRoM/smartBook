package com.applovin.impl.mediation;

import com.applovin.impl.C4434he;
import com.applovin.impl.C5264x1;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;

/* JADX INFO: renamed from: com.applovin.impl.mediation.c */
/* JADX INFO: loaded from: classes8.dex */
public class C4663c {

    /* JADX INFO: renamed from: a */
    private final C5018j f56498a;

    /* JADX INFO: renamed from: b */
    private final C5030n f56499b;

    /* JADX INFO: renamed from: c */
    private final a f56500c;

    /* JADX INFO: renamed from: d */
    private C5264x1 f56501d;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.c$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo49918a(C4434he c4434he);
    }

    C4663c(C5018j c5018j, a aVar) {
        this.f56498a = c5018j;
        this.f56499b = c5018j.m52003I();
        this.f56500c = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void m49920a(C4434he c4434he) {
        if (C5030n.m52216a()) {
            this.f56499b.m52227a("AdHiddenCallbackTimeoutManager", "Timing out...");
        }
        this.f56500c.mo49918a(c4434he);
    }

    /* JADX INFO: renamed from: a */
    public void m49922a() {
        if (C5030n.m52216a()) {
            this.f56499b.m52227a("AdHiddenCallbackTimeoutManager", "Cancelling timeout");
        }
        C5264x1 c5264x1 = this.f56501d;
        if (c5264x1 != null) {
            c5264x1.m53667a();
            this.f56501d = null;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m49923a(final C4434he c4434he, long j3) {
        if (C5030n.m52216a()) {
            this.f56499b.m52227a("AdHiddenCallbackTimeoutManager", "Scheduling in " + j3 + "ms...");
        }
        this.f56501d = C5264x1.m53663a(j3, this.f56498a, new Runnable() { // from class: com.applovin.impl.mediation.r
            @Override // java.lang.Runnable
            public final void run() {
                this.f56735b.m49920a(c4434he);
            }
        });
    }
}
