package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.concurrent.FirebaseExecutors;
import com.google.firebase.heartbeatinfo.HeartBeatConsumerComponent;
import com.google.firebase.heartbeatinfo.HeartBeatController;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;

/* JADX INFO: loaded from: classes13.dex */
@Keep
public class FirebaseInstallationsRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-installations";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseInstallationsApi lambda$getComponents$0(ComponentContainer componentContainer) {
        return new FirebaseInstallations((FirebaseApp) componentContainer.mo82471a(FirebaseApp.class), componentContainer.mo82473c(HeartBeatController.class), (ExecutorService) componentContainer.mo82478h(Qualified.m82562a(Background.class, ExecutorService.class)), FirebaseExecutors.m82625c((Executor) componentContainer.mo82478h(Qualified.m82562a(Blocking.class, Executor.class))));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.m82445e(FirebaseInstallationsApi.class).m82470h(LIBRARY_NAME).m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82526j(HeartBeatController.class)).m82465b(Dependency.m82527k(Qualified.m82562a(Background.class, ExecutorService.class))).m82465b(Dependency.m82527k(Qualified.m82562a(Blocking.class, Executor.class))).m82469f(new ComponentFactory() { // from class: com.google.firebase.installations.e
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(componentContainer);
            }
        }).m82467d(), HeartBeatConsumerComponent.m85046a(), LibraryVersionComponent.m86378b(LIBRARY_NAME, "18.0.0"));
    }
}
