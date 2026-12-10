package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.FirebaseApp;
import com.google.firebase.abt.component.AbtComponent;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.remoteconfig.interop.FirebaseRemoteConfigInterop;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes13.dex */
@Keep
public class RemoteConfigRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rc";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ RemoteConfigComponent lambda$getComponents$0(Qualified qualified, ComponentContainer componentContainer) {
        return new RemoteConfigComponent((Context) componentContainer.mo82471a(Context.class), (ScheduledExecutorService) componentContainer.mo82478h(qualified), (FirebaseApp) componentContainer.mo82471a(FirebaseApp.class), (FirebaseInstallationsApi) componentContainer.mo82471a(FirebaseInstallationsApi.class), ((AbtComponent) componentContainer.mo82471a(AbtComponent.class)).m82343b("frc"), componentContainer.mo82473c(AnalyticsConnector.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        final Qualified qualifiedM82562a = Qualified.m82562a(Blocking.class, ScheduledExecutorService.class);
        return Arrays.asList(Component.m82446f(RemoteConfigComponent.class, FirebaseRemoteConfigInterop.class).m82470h(LIBRARY_NAME).m82465b(Dependency.m82528l(Context.class)).m82465b(Dependency.m82527k(qualifiedM82562a)).m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82528l(FirebaseInstallationsApi.class)).m82465b(Dependency.m82528l(AbtComponent.class)).m82465b(Dependency.m82526j(AnalyticsConnector.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.remoteconfig.j
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return RemoteConfigRegistrar.lambda$getComponents$0(qualifiedM82562a, componentContainer);
            }
        }).m82468e().m82467d(), LibraryVersionComponent.m86378b(LIBRARY_NAME, "22.0.1"));
    }
}
