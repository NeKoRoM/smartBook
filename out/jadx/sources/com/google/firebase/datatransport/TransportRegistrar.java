package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.datatransport.TransportRegistrar;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes10.dex */
@Keep
public class TransportRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-transport";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TransportFactory lambda$getComponents$0(ComponentContainer componentContainer) {
        TransportRuntime.m66821f((Context) componentContainer.mo82471a(Context.class));
        return TransportRuntime.m66819c().m66823g(CCTDestination.f72747h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TransportFactory lambda$getComponents$1(ComponentContainer componentContainer) {
        TransportRuntime.m66821f((Context) componentContainer.mo82471a(Context.class));
        return TransportRuntime.m66819c().m66823g(CCTDestination.f72747h);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ TransportFactory lambda$getComponents$2(ComponentContainer componentContainer) {
        TransportRuntime.m66821f((Context) componentContainer.mo82471a(Context.class));
        return TransportRuntime.m66819c().m66823g(CCTDestination.f72746g);
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    @NonNull
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.m82445e(TransportFactory.class).m82470h(LIBRARY_NAME).m82465b(Dependency.m82528l(Context.class)).m82469f(new ComponentFactory() { // from class: w.a
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return TransportRegistrar.lambda$getComponents$0(componentContainer);
            }
        }).m82467d(), Component.m82443c(Qualified.m82562a(LegacyTransportBackend.class, TransportFactory.class)).m82465b(Dependency.m82528l(Context.class)).m82469f(new ComponentFactory() { // from class: w.b
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return TransportRegistrar.lambda$getComponents$1(componentContainer);
            }
        }).m82467d(), Component.m82443c(Qualified.m82562a(TransportBackend.class, TransportFactory.class)).m82465b(Dependency.m82528l(Context.class)).m82469f(new ComponentFactory() { // from class: w.c
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return TransportRegistrar.lambda$getComponents$2(componentContainer);
            }
        }).m82467d(), LibraryVersionComponent.m86378b(LIBRARY_NAME, "19.0.0"));
    }
}
