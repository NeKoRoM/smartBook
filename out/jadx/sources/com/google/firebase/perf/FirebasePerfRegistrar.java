package com.google.firebase.perf;

import androidx.annotation.Keep;
import com.google.android.datatransport.TransportFactory;
import com.google.firebase.FirebaseApp;
import com.google.firebase.StartupTime;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.perf.injection.components.DaggerFirebasePerformanceComponent;
import com.google.firebase.perf.injection.modules.FirebasePerformanceModule;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.remoteconfig.RemoteConfigComponent;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
@Keep
public class FirebasePerfRegistrar implements ComponentRegistrar {
    private static final String EARLY_LIBRARY_NAME = "fire-perf-early";
    private static final String LIBRARY_NAME = "fire-perf";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebasePerfEarly lambda$getComponents$0(Qualified qualified, ComponentContainer componentContainer) {
        return new FirebasePerfEarly((FirebaseApp) componentContainer.mo82471a(FirebaseApp.class), (StartupTime) componentContainer.mo82473c(StartupTime.class).get(), (Executor) componentContainer.mo82478h(qualified));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static FirebasePerformance providesFirebasePerformance(ComponentContainer componentContainer) {
        componentContainer.mo82471a(FirebasePerfEarly.class);
        return DaggerFirebasePerformanceComponent.m85737b().m85741b(new FirebasePerformanceModule((FirebaseApp) componentContainer.mo82471a(FirebaseApp.class), (FirebaseInstallationsApi) componentContainer.mo82471a(FirebaseInstallationsApi.class), componentContainer.mo82473c(RemoteConfigComponent.class), componentContainer.mo82473c(TransportFactory.class))).m85740a().mo85739a();
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<Component<?>> getComponents() {
        final Qualified qualifiedM82562a = Qualified.m82562a(UiThread.class, Executor.class);
        return Arrays.asList(Component.m82445e(FirebasePerformance.class).m82470h(LIBRARY_NAME).m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82530n(RemoteConfigComponent.class)).m82465b(Dependency.m82528l(FirebaseInstallationsApi.class)).m82465b(Dependency.m82530n(TransportFactory.class)).m82465b(Dependency.m82528l(FirebasePerfEarly.class)).m82469f(new ComponentFactory() { // from class: x.a
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebasePerfRegistrar.providesFirebasePerformance(componentContainer);
            }
        }).m82467d(), Component.m82445e(FirebasePerfEarly.class).m82470h(EARLY_LIBRARY_NAME).m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82526j(StartupTime.class)).m82465b(Dependency.m82527k(qualifiedM82562a)).m82468e().m82469f(new ComponentFactory() { // from class: x.b
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebasePerfRegistrar.lambda$getComponents$0(qualifiedM82562a, componentContainer);
            }
        }).m82467d(), LibraryVersionComponent.m86378b(LIBRARY_NAME, "21.0.2"));
    }
}
