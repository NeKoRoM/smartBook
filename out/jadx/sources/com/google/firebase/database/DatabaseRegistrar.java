package com.google.firebase.database;

import androidx.annotation.Keep;
import androidx.annotation.RestrictTo;
import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@Keep
@RestrictTo
public class DatabaseRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-rtdb";

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ FirebaseDatabaseComponent lambda$getComponents$0(ComponentContainer componentContainer) {
        return new FirebaseDatabaseComponent((FirebaseApp) componentContainer.mo82471a(FirebaseApp.class), componentContainer.mo82479i(InternalAuthProvider.class), componentContainer.mo82479i(InteropAppCheckTokenProvider.class));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.m82445e(FirebaseDatabaseComponent.class).m82470h(LIBRARY_NAME).m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82522a(InternalAuthProvider.class)).m82465b(Dependency.m82522a(InteropAppCheckTokenProvider.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.database.f
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return DatabaseRegistrar.lambda$getComponents$0(componentContainer);
            }
        }).m82467d(), LibraryVersionComponent.m86378b(LIBRARY_NAME, "21.0.0"));
    }
}
