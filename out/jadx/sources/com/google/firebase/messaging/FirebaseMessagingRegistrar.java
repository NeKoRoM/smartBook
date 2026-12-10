package com.google.firebase.messaging;

import androidx.annotation.Keep;
import com.google.android.datatransport.TransportFactory;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.FirebaseApp;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.datatransport.TransportBackend;
import com.google.firebase.events.Subscriber;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.google.firebase.iid.internal.FirebaseInstanceIdInternal;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.platforminfo.UserAgentPublisher;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
@KeepForSdk
public class FirebaseMessagingRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-fcm";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseMessaging lambda$getComponents$0(Qualified qualified, ComponentContainer componentContainer) {
        return new FirebaseMessaging((FirebaseApp) componentContainer.mo82471a(FirebaseApp.class), (FirebaseInstanceIdInternal) componentContainer.mo82471a(FirebaseInstanceIdInternal.class), componentContainer.mo82473c(UserAgentPublisher.class), componentContainer.mo82473c(HeartBeatInfo.class), (FirebaseInstallationsApi) componentContainer.mo82471a(FirebaseInstallationsApi.class), componentContainer.mo82475e(qualified), (Subscriber) componentContainer.mo82471a(Subscriber.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @Keep
    public List<Component<?>> getComponents() {
        final Qualified qualifiedM82562a = Qualified.m82562a(TransportBackend.class, TransportFactory.class);
        return Arrays.asList(Component.m82445e(FirebaseMessaging.class).m82470h(LIBRARY_NAME).m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82524h(FirebaseInstanceIdInternal.class)).m82465b(Dependency.m82526j(UserAgentPublisher.class)).m82465b(Dependency.m82526j(HeartBeatInfo.class)).m82465b(Dependency.m82528l(FirebaseInstallationsApi.class)).m82465b(Dependency.m82525i(qualifiedM82562a)).m82465b(Dependency.m82528l(Subscriber.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.messaging.t
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebaseMessagingRegistrar.lambda$getComponents$0(qualifiedM82562a, componentContainer);
            }
        }).m82466c().m82467d(), LibraryVersionComponent.m86378b(LIBRARY_NAME, "24.1.0"));
    }
}
