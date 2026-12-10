package com.google.firebase.sessions;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.TransportFactory;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.sessions.settings.SessionsSettings;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes13.dex */
@Keep
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0001\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0005¢\u0006\u0002\u0010\u0002J6\u0010\u0003\u001a0\u0012,\u0012*\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006 \u0007*\u0014\u0012\u000e\b\u0001\u0012\n \u0007*\u0004\u0018\u00010\u00060\u0006\u0018\u00010\u00050\u00050\u0004H\u0016¨\u0006\t"}, m150671d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "()V", "getComponents", "", "Lcom/google/firebase/components/Component;", "", "kotlin.jvm.PlatformType", "Companion", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
public final class FirebaseSessionsRegistrar implements ComponentRegistrar {

    @NotNull
    private static final Companion Companion = new Companion(null);

    @NotNull
    private static final String LIBRARY_NAME = "fire-sessions";

    @NotNull
    private static final Qualified<CoroutineDispatcher> backgroundDispatcher;

    @NotNull
    private static final Qualified<CoroutineDispatcher> blockingDispatcher;

    @NotNull
    private static final Qualified<FirebaseApp> firebaseApp;

    @NotNull
    private static final Qualified<FirebaseInstallationsApi> firebaseInstallationsApi;

    @NotNull
    private static final Qualified<SessionLifecycleServiceBinder> sessionLifecycleServiceBinder;

    @NotNull
    private static final Qualified<SessionsSettings> sessionsSettings;

    @NotNull
    private static final Qualified<TransportFactory> transportFactory;

    /* JADX INFO: loaded from: classes12.dex */
    @Metadata(m150670d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u001c\u0010\u0005\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\t\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00070\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\n\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u000b0\u000b0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\r0\r0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u000f0\u000f0\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00110\u00110\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \b*\u0004\u0018\u00010\u00130\u00130\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m150671d2 = {"Lcom/google/firebase/sessions/FirebaseSessionsRegistrar$Companion;", "", "()V", "LIBRARY_NAME", "", "backgroundDispatcher", "Lcom/google/firebase/components/Qualified;", "Lkotlinx/coroutines/CoroutineDispatcher;", "kotlin.jvm.PlatformType", "blockingDispatcher", "firebaseApp", "Lcom/google/firebase/FirebaseApp;", "firebaseInstallationsApi", "Lcom/google/firebase/installations/FirebaseInstallationsApi;", "sessionLifecycleServiceBinder", "Lcom/google/firebase/sessions/SessionLifecycleServiceBinder;", "sessionsSettings", "Lcom/google/firebase/sessions/settings/SessionsSettings;", "transportFactory", "Lcom/google/android/datatransport/TransportFactory;", "com.google.firebase-firebase-sessions"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        Qualified<FirebaseApp> qualifiedM82563b = Qualified.m82563b(FirebaseApp.class);
        Intrinsics.m151743i(qualifiedM82563b, "unqualified(FirebaseApp::class.java)");
        firebaseApp = qualifiedM82563b;
        Qualified<FirebaseInstallationsApi> qualifiedM82563b2 = Qualified.m82563b(FirebaseInstallationsApi.class);
        Intrinsics.m151743i(qualifiedM82563b2, "unqualified(FirebaseInstallationsApi::class.java)");
        firebaseInstallationsApi = qualifiedM82563b2;
        Qualified<CoroutineDispatcher> qualifiedM82562a = Qualified.m82562a(Background.class, CoroutineDispatcher.class);
        Intrinsics.m151743i(qualifiedM82562a, "qualified(Background::cl…neDispatcher::class.java)");
        backgroundDispatcher = qualifiedM82562a;
        Qualified<CoroutineDispatcher> qualifiedM82562a2 = Qualified.m82562a(Blocking.class, CoroutineDispatcher.class);
        Intrinsics.m151743i(qualifiedM82562a2, "qualified(Blocking::clas…neDispatcher::class.java)");
        blockingDispatcher = qualifiedM82562a2;
        Qualified<TransportFactory> qualifiedM82563b3 = Qualified.m82563b(TransportFactory.class);
        Intrinsics.m151743i(qualifiedM82563b3, "unqualified(TransportFactory::class.java)");
        transportFactory = qualifiedM82563b3;
        Qualified<SessionsSettings> qualifiedM82563b4 = Qualified.m82563b(SessionsSettings.class);
        Intrinsics.m151743i(qualifiedM82563b4, "unqualified(SessionsSettings::class.java)");
        sessionsSettings = qualifiedM82563b4;
        Qualified<SessionLifecycleServiceBinder> qualifiedM82563b5 = Qualified.m82563b(SessionLifecycleServiceBinder.class);
        Intrinsics.m151743i(qualifiedM82563b5, "unqualified(SessionLifec…erviceBinder::class.java)");
        sessionLifecycleServiceBinder = qualifiedM82563b5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FirebaseSessions getComponents$lambda$0(ComponentContainer componentContainer) {
        Object objMo82478h = componentContainer.mo82478h(firebaseApp);
        Intrinsics.m151743i(objMo82478h, "container[firebaseApp]");
        Object objMo82478h2 = componentContainer.mo82478h(sessionsSettings);
        Intrinsics.m151743i(objMo82478h2, "container[sessionsSettings]");
        Object objMo82478h3 = componentContainer.mo82478h(backgroundDispatcher);
        Intrinsics.m151743i(objMo82478h3, "container[backgroundDispatcher]");
        Object objMo82478h4 = componentContainer.mo82478h(sessionLifecycleServiceBinder);
        Intrinsics.m151743i(objMo82478h4, "container[sessionLifecycleServiceBinder]");
        return new FirebaseSessions((FirebaseApp) objMo82478h, (SessionsSettings) objMo82478h2, (CoroutineContext) objMo82478h3, (SessionLifecycleServiceBinder) objMo82478h4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionGenerator getComponents$lambda$1(ComponentContainer componentContainer) {
        return new SessionGenerator(WallClock.f92279a, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionFirelogPublisher getComponents$lambda$2(ComponentContainer componentContainer) {
        Object objMo82478h = componentContainer.mo82478h(firebaseApp);
        Intrinsics.m151743i(objMo82478h, "container[firebaseApp]");
        FirebaseApp firebaseApp2 = (FirebaseApp) objMo82478h;
        Object objMo82478h2 = componentContainer.mo82478h(firebaseInstallationsApi);
        Intrinsics.m151743i(objMo82478h2, "container[firebaseInstallationsApi]");
        FirebaseInstallationsApi firebaseInstallationsApi2 = (FirebaseInstallationsApi) objMo82478h2;
        Object objMo82478h3 = componentContainer.mo82478h(sessionsSettings);
        Intrinsics.m151743i(objMo82478h3, "container[sessionsSettings]");
        SessionsSettings sessionsSettings2 = (SessionsSettings) objMo82478h3;
        Provider providerMo82475e = componentContainer.mo82475e(transportFactory);
        Intrinsics.m151743i(providerMo82475e, "container.getProvider(transportFactory)");
        EventGDTLogger eventGDTLogger = new EventGDTLogger(providerMo82475e);
        Object objMo82478h4 = componentContainer.mo82478h(backgroundDispatcher);
        Intrinsics.m151743i(objMo82478h4, "container[backgroundDispatcher]");
        return new SessionFirelogPublisherImpl(firebaseApp2, firebaseInstallationsApi2, sessionsSettings2, eventGDTLogger, (CoroutineContext) objMo82478h4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionsSettings getComponents$lambda$3(ComponentContainer componentContainer) {
        Object objMo82478h = componentContainer.mo82478h(firebaseApp);
        Intrinsics.m151743i(objMo82478h, "container[firebaseApp]");
        Object objMo82478h2 = componentContainer.mo82478h(blockingDispatcher);
        Intrinsics.m151743i(objMo82478h2, "container[blockingDispatcher]");
        Object objMo82478h3 = componentContainer.mo82478h(backgroundDispatcher);
        Intrinsics.m151743i(objMo82478h3, "container[backgroundDispatcher]");
        Object objMo82478h4 = componentContainer.mo82478h(firebaseInstallationsApi);
        Intrinsics.m151743i(objMo82478h4, "container[firebaseInstallationsApi]");
        return new SessionsSettings((FirebaseApp) objMo82478h, (CoroutineContext) objMo82478h2, (CoroutineContext) objMo82478h3, (FirebaseInstallationsApi) objMo82478h4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionDatastore getComponents$lambda$4(ComponentContainer componentContainer) {
        Context contextM82279k = ((FirebaseApp) componentContainer.mo82478h(firebaseApp)).m82279k();
        Intrinsics.m151743i(contextM82279k, "container[firebaseApp].applicationContext");
        Object objMo82478h = componentContainer.mo82478h(backgroundDispatcher);
        Intrinsics.m151743i(objMo82478h, "container[backgroundDispatcher]");
        return new SessionDatastoreImpl(contextM82279k, (CoroutineContext) objMo82478h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SessionLifecycleServiceBinder getComponents$lambda$5(ComponentContainer componentContainer) {
        Object objMo82478h = componentContainer.mo82478h(firebaseApp);
        Intrinsics.m151743i(objMo82478h, "container[firebaseApp]");
        return new SessionLifecycleServiceBinderImpl((FirebaseApp) objMo82478h);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<Component<? extends Object>> getComponents() {
        Component.Builder builderM82470h = Component.m82445e(FirebaseSessions.class).m82470h(LIBRARY_NAME);
        Qualified<FirebaseApp> qualified = firebaseApp;
        Component.Builder builderM82465b = builderM82470h.m82465b(Dependency.m82527k(qualified));
        Qualified<SessionsSettings> qualified2 = sessionsSettings;
        Component.Builder builderM82465b2 = builderM82465b.m82465b(Dependency.m82527k(qualified2));
        Qualified<CoroutineDispatcher> qualified3 = backgroundDispatcher;
        Component componentM82467d = builderM82465b2.m82465b(Dependency.m82527k(qualified3)).m82465b(Dependency.m82527k(sessionLifecycleServiceBinder)).m82469f(new ComponentFactory() { // from class: com.google.firebase.sessions.c
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebaseSessionsRegistrar.getComponents$lambda$0(componentContainer);
            }
        }).m82468e().m82467d();
        Component componentM82467d2 = Component.m82445e(SessionGenerator.class).m82470h("session-generator").m82469f(new ComponentFactory() { // from class: com.google.firebase.sessions.d
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebaseSessionsRegistrar.getComponents$lambda$1(componentContainer);
            }
        }).m82467d();
        Component.Builder builderM82465b3 = Component.m82445e(SessionFirelogPublisher.class).m82470h("session-publisher").m82465b(Dependency.m82527k(qualified));
        Qualified<FirebaseInstallationsApi> qualified4 = firebaseInstallationsApi;
        return CollectionsKt.m151045q(componentM82467d, componentM82467d2, builderM82465b3.m82465b(Dependency.m82527k(qualified4)).m82465b(Dependency.m82527k(qualified2)).m82465b(Dependency.m82529m(transportFactory)).m82465b(Dependency.m82527k(qualified3)).m82469f(new ComponentFactory() { // from class: com.google.firebase.sessions.e
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebaseSessionsRegistrar.getComponents$lambda$2(componentContainer);
            }
        }).m82467d(), Component.m82445e(SessionsSettings.class).m82470h("sessions-settings").m82465b(Dependency.m82527k(qualified)).m82465b(Dependency.m82527k(blockingDispatcher)).m82465b(Dependency.m82527k(qualified3)).m82465b(Dependency.m82527k(qualified4)).m82469f(new ComponentFactory() { // from class: com.google.firebase.sessions.f
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebaseSessionsRegistrar.getComponents$lambda$3(componentContainer);
            }
        }).m82467d(), Component.m82445e(SessionDatastore.class).m82470h("sessions-datastore").m82465b(Dependency.m82527k(qualified)).m82465b(Dependency.m82527k(qualified3)).m82469f(new ComponentFactory() { // from class: com.google.firebase.sessions.g
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebaseSessionsRegistrar.getComponents$lambda$4(componentContainer);
            }
        }).m82467d(), Component.m82445e(SessionLifecycleServiceBinder.class).m82470h("sessions-service-binder").m82465b(Dependency.m82527k(qualified)).m82469f(new ComponentFactory() { // from class: com.google.firebase.sessions.h
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return FirebaseSessionsRegistrar.getComponents$lambda$5(componentContainer);
            }
        }).m82467d(), LibraryVersionComponent.m86378b(LIBRARY_NAME, "2.0.6"));
    }
}
