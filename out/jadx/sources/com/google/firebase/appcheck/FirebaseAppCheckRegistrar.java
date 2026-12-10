package com.google.firebase.appcheck;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.appcheck.FirebaseAppCheckRegistrar;
import com.google.firebase.appcheck.internal.DefaultFirebaseAppCheck;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.heartbeatinfo.HeartBeatConsumerComponent;
import com.google.firebase.heartbeatinfo.HeartBeatController;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes13.dex */
@KeepForSdk
public class FirebaseAppCheckRegistrar implements ComponentRegistrar {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static /* synthetic */ FirebaseAppCheck m82380b(Qualified qualified, Qualified qualified2, Qualified qualified3, Qualified qualified4, ComponentContainer componentContainer) {
        return new DefaultFirebaseAppCheck((FirebaseApp) componentContainer.mo82471a(FirebaseApp.class), componentContainer.mo82473c(HeartBeatController.class), (Executor) componentContainer.mo82478h(qualified), (Executor) componentContainer.mo82478h(qualified2), (Executor) componentContainer.mo82478h(qualified3), (ScheduledExecutorService) componentContainer.mo82478h(qualified4));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List getComponents() {
        final Qualified qualifiedM82562a = Qualified.m82562a(UiThread.class, Executor.class);
        final Qualified qualifiedM82562a2 = Qualified.m82562a(Lightweight.class, Executor.class);
        final Qualified qualifiedM82562a3 = Qualified.m82562a(Background.class, Executor.class);
        final Qualified qualifiedM82562a4 = Qualified.m82562a(Blocking.class, ScheduledExecutorService.class);
        return Arrays.asList(Component.m82446f(FirebaseAppCheck.class, InteropAppCheckTokenProvider.class).m82470h("fire-app-check").m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82527k(qualifiedM82562a)).m82465b(Dependency.m82527k(qualifiedM82562a2)).m82465b(Dependency.m82527k(qualifiedM82562a3)).m82465b(Dependency.m82527k(qualifiedM82562a4)).m82465b(Dependency.m82526j(HeartBeatController.class)).m82469f(new ComponentFactory() { // from class: u.a
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebaseAppCheckRegistrar.m82380b(qualifiedM82562a, qualifiedM82562a2, qualifiedM82562a3, qualifiedM82562a4, componentContainer);
            }
        }).m82466c().m82467d(), HeartBeatConsumerComponent.m85046a(), LibraryVersionComponent.m86378b("fire-app-check", "18.0.0"));
    }
}
