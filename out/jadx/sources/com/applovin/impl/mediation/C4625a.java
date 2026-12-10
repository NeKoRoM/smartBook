package com.applovin.impl.mediation;

import android.app.Activity;
import android.os.Bundle;
import com.applovin.impl.AbstractC4815p;
import com.applovin.impl.AbstractC5325yp;
import com.applovin.impl.C4434he;
import com.applovin.impl.C4858q;
import com.applovin.impl.sdk.C5018j;
import com.applovin.impl.sdk.C5030n;

/* JADX INFO: renamed from: com.applovin.impl.mediation.a */
/* JADX INFO: loaded from: classes5.dex */
public class C4625a extends AbstractC4815p {

    /* JADX INFO: renamed from: a */
    private final C4858q f56352a;

    /* JADX INFO: renamed from: b */
    private final C5030n f56353b;

    /* JADX INFO: renamed from: c */
    private final String f56354c = AbstractC5325yp.m54287l(C5018j.m51984m());

    /* JADX INFO: renamed from: d */
    private a f56355d;

    /* JADX INFO: renamed from: e */
    private C4434he f56356e;

    /* JADX INFO: renamed from: f */
    private boolean f56357f;

    /* JADX INFO: renamed from: g */
    private int f56358g;

    /* JADX INFO: renamed from: h */
    private boolean f56359h;

    /* JADX INFO: renamed from: com.applovin.impl.mediation.a$a */
    /* JADX INFO: loaded from: classes3.dex */
    public interface a {
        /* JADX INFO: renamed from: b */
        void mo49804b(C4434he c4434he);
    }

    C4625a(C5018j c5018j) {
        this.f56353b = c5018j.m52003I();
        this.f56352a = c5018j.m52054e();
    }

    /* JADX INFO: renamed from: a */
    public void m49801a() {
        if (C5030n.m52216a()) {
            this.f56353b.m52227a("AdActivityObserver", "Cancelling...");
        }
        this.f56352a.m50755b(this);
        this.f56355d = null;
        this.f56356e = null;
        this.f56358g = 0;
        this.f56359h = false;
    }

    /* JADX INFO: renamed from: a */
    public void m49802a(C4434he c4434he, a aVar) {
        if (C5030n.m52216a()) {
            this.f56353b.m52227a("AdActivityObserver", "Starting for ad " + c4434he.getAdUnitId() + "...");
        }
        m49801a();
        this.f56355d = aVar;
        this.f56356e = c4434he;
        this.f56352a.m50753a(this);
    }

    /* JADX INFO: renamed from: a */
    public void m49803a(boolean z2) {
        this.f56357f = z2;
    }

    @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        if (activity.getClass().getName().equals(this.f56354c) && (this.f56356e.m48530t0() || this.f56357f)) {
            if (C5030n.m52216a()) {
                this.f56353b.m52227a("AdActivityObserver", "App relaunched via launcher without an ad hidden callback, manually invoking ad hidden");
            }
            if (this.f56355d != null) {
                if (C5030n.m52216a()) {
                    this.f56353b.m52227a("AdActivityObserver", "Invoking callback...");
                }
                this.f56355d.mo49804b(this.f56356e);
            }
            m49801a();
            return;
        }
        if (!this.f56359h) {
            this.f56359h = true;
        }
        this.f56358g++;
        if (C5030n.m52216a()) {
            this.f56353b.m52227a("AdActivityObserver", "Created Activity: " + activity + ", counter is " + this.f56358g);
        }
    }

    @Override // com.applovin.impl.AbstractC4815p, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.f56359h) {
            this.f56358g--;
            if (C5030n.m52216a()) {
                this.f56353b.m52227a("AdActivityObserver", "Destroyed Activity: " + activity + ", counter is " + this.f56358g);
            }
            if (this.f56358g <= 0) {
                if (C5030n.m52216a()) {
                    this.f56353b.m52227a("AdActivityObserver", "Last ad Activity destroyed");
                }
                if (this.f56355d != null) {
                    if (C5030n.m52216a()) {
                        this.f56353b.m52227a("AdActivityObserver", "Invoking callback...");
                    }
                    this.f56355d.mo49804b(this.f56356e);
                }
                m49801a();
            }
        }
    }
}
