package com.google.firebase.crashlytics.internal;

import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.StaticSessionData;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.io.File;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class CrashlyticsNativeComponentDeferredProxy implements CrashlyticsNativeComponent {

    /* JADX INFO: renamed from: c */
    private static final NativeSessionFileProvider f89103c = new MissingNativeSessionFileProvider();

    /* JADX INFO: renamed from: a */
    private final Deferred f89104a;

    /* JADX INFO: renamed from: b */
    private final AtomicReference f89105b = new AtomicReference(null);

    /* JADX INFO: loaded from: classes14.dex */
    private static final class MissingNativeSessionFileProvider implements NativeSessionFileProvider {
        private MissingNativeSessionFileProvider() {
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        /* JADX INFO: renamed from: a */
        public File mo82684a() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        /* JADX INFO: renamed from: b */
        public CrashlyticsReport.ApplicationExitInfo mo82685b() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        /* JADX INFO: renamed from: c */
        public File mo82686c() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        /* JADX INFO: renamed from: d */
        public File mo82687d() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        /* JADX INFO: renamed from: e */
        public File mo82688e() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        /* JADX INFO: renamed from: f */
        public File mo82689f() {
            return null;
        }

        @Override // com.google.firebase.crashlytics.internal.NativeSessionFileProvider
        /* JADX INFO: renamed from: g */
        public File mo82690g() {
            return null;
        }
    }

    public CrashlyticsNativeComponentDeferredProxy(Deferred deferred) {
        this.f89104a = deferred;
        deferred.mo82556a(new Deferred.DeferredHandler() { // from class: com.google.firebase.crashlytics.internal.b
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            /* JADX INFO: renamed from: a */
            public final void mo82570a(Provider provider) {
                this.f89129a.m82682g(provider);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public /* synthetic */ void m82682g(Provider provider) {
        Logger.m82701f().m82702b("Crashlytics native component now available.");
        this.f89105b.set((CrashlyticsNativeComponent) provider.get());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m82683h(String str, String str2, long j3, StaticSessionData staticSessionData, Provider provider) {
        ((CrashlyticsNativeComponent) provider.get()).mo82676a(str, str2, j3, staticSessionData);
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    /* JADX INFO: renamed from: a */
    public void mo82676a(final String str, final String str2, final long j3, final StaticSessionData staticSessionData) {
        Logger.m82701f().m82708i("Deferring native open session: " + str);
        this.f89104a.mo82556a(new Deferred.DeferredHandler() { // from class: com.google.firebase.crashlytics.internal.a
            @Override // com.google.firebase.inject.Deferred.DeferredHandler
            /* JADX INFO: renamed from: a */
            public final void mo82570a(Provider provider) {
                CrashlyticsNativeComponentDeferredProxy.m82683h(str, str2, j3, staticSessionData, provider);
            }
        });
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    /* JADX INFO: renamed from: b */
    public NativeSessionFileProvider mo82677b(String str) {
        CrashlyticsNativeComponent crashlyticsNativeComponent = (CrashlyticsNativeComponent) this.f89105b.get();
        return crashlyticsNativeComponent == null ? f89103c : crashlyticsNativeComponent.mo82677b(str);
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    /* JADX INFO: renamed from: c */
    public boolean mo82678c() {
        CrashlyticsNativeComponent crashlyticsNativeComponent = (CrashlyticsNativeComponent) this.f89105b.get();
        return crashlyticsNativeComponent != null && crashlyticsNativeComponent.mo82678c();
    }

    @Override // com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent
    /* JADX INFO: renamed from: d */
    public boolean mo82679d(String str) {
        CrashlyticsNativeComponent crashlyticsNativeComponent = (CrashlyticsNativeComponent) this.f89105b.get();
        return crashlyticsNativeComponent != null && crashlyticsNativeComponent.mo82679d(str);
    }
}
