package com.google.firebase.storage;

import androidx.annotation.Keep;
import androidx.annotation.RestrictTo;
import com.google.firebase.FirebaseApp;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.appcheck.interop.InteropAppCheckTokenProvider;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes13.dex */
@Keep
@RestrictTo
public class StorageRegistrar implements ComponentRegistrar {
    private static final String LIBRARY_NAME = "fire-gcs";
    Qualified<Executor> blockingExecutor = Qualified.m82562a(Blocking.class, Executor.class);
    Qualified<Executor> uiExecutor = Qualified.m82562a(UiThread.class, Executor.class);

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ FirebaseStorageComponent lambda$getComponents$0(ComponentContainer componentContainer) {
        return new FirebaseStorageComponent((FirebaseApp) componentContainer.mo82471a(FirebaseApp.class), componentContainer.mo82473c(InternalAuthProvider.class), componentContainer.mo82473c(InteropAppCheckTokenProvider.class), (Executor) componentContainer.mo82478h(this.blockingExecutor), (Executor) componentContainer.mo82478h(this.uiExecutor));
    }

    @Override // com.google.firebase.components.ComponentRegistrar
    public List<Component<?>> getComponents() {
        return Arrays.asList(Component.m82445e(FirebaseStorageComponent.class).m82470h(LIBRARY_NAME).m82465b(Dependency.m82528l(FirebaseApp.class)).m82465b(Dependency.m82527k(this.blockingExecutor)).m82465b(Dependency.m82527k(this.uiExecutor)).m82465b(Dependency.m82526j(InternalAuthProvider.class)).m82465b(Dependency.m82526j(InteropAppCheckTokenProvider.class)).m82469f(new ComponentFactory() { // from class: com.google.firebase.storage.d
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return this.f92520a.lambda$getComponents$0(componentContainer);
            }
        }).m82467d(), LibraryVersionComponent.m86378b(LIBRARY_NAME, "21.0.1"));
    }
}
