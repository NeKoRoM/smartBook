package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import io.appmetrica.analytics.logger.appmetrica.internal.PublicLogger;

/* JADX INFO: renamed from: io.appmetrica.analytics.impl.dd */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC24051dd implements InterfaceC23980an, InterfaceC24201j2 {

    /* JADX INFO: renamed from: a */
    public final String f164592a;

    /* JADX INFO: renamed from: b */
    public final int f164593b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC24352on f164594c;

    /* JADX INFO: renamed from: d */
    public final AbstractC23743R2 f164595d;

    /* JADX INFO: renamed from: e */
    public PublicLogger f164596e = PublicLogger.getAnonymousInstance();

    public AbstractC24051dd(int i3, String str, InterfaceC24352on interfaceC24352on, AbstractC23743R2 abstractC23743R2) {
        this.f164593b = i3;
        this.f164592a = str;
        this.f164594c = interfaceC24352on;
        this.f164595d = abstractC23743R2;
    }

    @NonNull
    /* JADX INFO: renamed from: a */
    public final C24007bn m145032a() {
        C24007bn c24007bn = new C24007bn();
        c24007bn.f164447b = this.f164593b;
        c24007bn.f164446a = this.f164592a.getBytes();
        c24007bn.f164449d = new C24061dn();
        c24007bn.f164448c = new C24034cn();
        return c24007bn;
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC23980an
    /* JADX INFO: renamed from: a */
    public abstract /* synthetic */ void mo144207a(@NonNull C23955Zm c23955Zm);

    /* JADX INFO: renamed from: a */
    public final void m145033a(@NonNull PublicLogger publicLogger) {
        this.f164596e = publicLogger;
    }

    @NonNull
    /* JADX INFO: renamed from: b */
    public final AbstractC23743R2 m145034b() {
        return this.f164595d;
    }

    @NonNull
    /* JADX INFO: renamed from: c */
    public final String m145035c() {
        return this.f164592a;
    }

    @NonNull
    @VisibleForTesting
    /* JADX INFO: renamed from: d */
    public final InterfaceC24352on m145036d() {
        return this.f164594c;
    }

    /* JADX INFO: renamed from: e */
    public final int m145037e() {
        return this.f164593b;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m145038f() {
        C24300mn c24300mnMo143960a = this.f164594c.mo143960a(this.f164592a);
        if (c24300mnMo143960a.f165360a) {
            return true;
        }
        this.f164596e.warning("Attribute " + this.f164592a + " of type " + ((String) AbstractC23596Km.f163509a.get(this.f164593b)) + " is skipped because " + c24300mnMo143960a.f165361b, new Object[0]);
        return false;
    }
}
