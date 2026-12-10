package com.google.firebase.perf.injection.components;

import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.FirebasePerformance_Factory;
import com.google.firebase.perf.injection.modules.C12122x3dbbb29c;
import com.google.firebase.perf.injection.modules.FirebasePerformanceModule;
import com.google.firebase.perf.injection.modules.FirebasePerformanceModule_ProvidesConfigResolverFactory;
import com.google.firebase.perf.injection.modules.FirebasePerformanceModule_ProvidesFirebaseAppFactory;
import com.google.firebase.perf.injection.modules.FirebasePerformanceModule_ProvidesFirebaseInstallationsFactory;
import com.google.firebase.perf.injection.modules.FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory;
import com.google.firebase.perf.injection.modules.FirebasePerformanceModule_ProvidesRemoteConfigManagerFactory;
import com.google.firebase.perf.injection.modules.FirebasePerformanceModule_ProvidesSessionManagerFactory;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class DaggerFirebasePerformanceComponent implements FirebasePerformanceComponent {

    /* JADX INFO: renamed from: a */
    private Provider f91458a;

    /* JADX INFO: renamed from: b */
    private Provider f91459b;

    /* JADX INFO: renamed from: c */
    private Provider f91460c;

    /* JADX INFO: renamed from: d */
    private Provider f91461d;

    /* JADX INFO: renamed from: e */
    private Provider f91462e;

    /* JADX INFO: renamed from: f */
    private Provider f91463f;

    /* JADX INFO: renamed from: g */
    private Provider f91464g;

    /* JADX INFO: renamed from: h */
    private Provider f91465h;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private FirebasePerformanceModule f91466a;

        private Builder() {
        }

        /* JADX INFO: renamed from: a */
        public FirebasePerformanceComponent m85740a() {
            Preconditions.m143816a(this.f91466a, FirebasePerformanceModule.class);
            return new DaggerFirebasePerformanceComponent(this.f91466a);
        }

        /* JADX INFO: renamed from: b */
        public Builder m85741b(FirebasePerformanceModule firebasePerformanceModule) {
            this.f91466a = (FirebasePerformanceModule) Preconditions.m143817b(firebasePerformanceModule);
            return this;
        }
    }

    private DaggerFirebasePerformanceComponent(FirebasePerformanceModule firebasePerformanceModule) {
        m85738c(firebasePerformanceModule);
    }

    /* JADX INFO: renamed from: b */
    public static Builder m85737b() {
        return new Builder();
    }

    /* JADX INFO: renamed from: c */
    private void m85738c(FirebasePerformanceModule firebasePerformanceModule) {
        this.f91458a = FirebasePerformanceModule_ProvidesFirebaseAppFactory.m85752a(firebasePerformanceModule);
        this.f91459b = FirebasePerformanceModule_ProvidesRemoteConfigComponentFactory.m85758a(firebasePerformanceModule);
        this.f91460c = FirebasePerformanceModule_ProvidesFirebaseInstallationsFactory.m85755a(firebasePerformanceModule);
        this.f91461d = C12122x3dbbb29c.m85767a(firebasePerformanceModule);
        this.f91462e = FirebasePerformanceModule_ProvidesRemoteConfigManagerFactory.m85761a(firebasePerformanceModule);
        this.f91463f = FirebasePerformanceModule_ProvidesConfigResolverFactory.m85749a(firebasePerformanceModule);
        FirebasePerformanceModule_ProvidesSessionManagerFactory firebasePerformanceModule_ProvidesSessionManagerFactoryM85764a = FirebasePerformanceModule_ProvidesSessionManagerFactory.m85764a(firebasePerformanceModule);
        this.f91464g = firebasePerformanceModule_ProvidesSessionManagerFactoryM85764a;
        this.f91465h = DoubleCheck.m143798d(FirebasePerformance_Factory.m85602a(this.f91458a, this.f91459b, this.f91460c, this.f91461d, this.f91462e, this.f91463f, firebasePerformanceModule_ProvidesSessionManagerFactoryM85764a));
    }

    @Override // com.google.firebase.perf.injection.components.FirebasePerformanceComponent
    /* JADX INFO: renamed from: a */
    public FirebasePerformance mo85739a() {
        return (FirebasePerformance) this.f91465h.get();
    }
}
