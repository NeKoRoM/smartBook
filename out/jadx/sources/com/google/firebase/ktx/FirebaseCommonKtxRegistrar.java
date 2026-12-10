package com.google.firebase.ktx;

import androidx.annotation.Keep;
import com.google.firebase.annotations.concurrent.Background;
import com.google.firebase.annotations.concurrent.Blocking;
import com.google.firebase.annotations.concurrent.Lightweight;
import com.google.firebase.annotations.concurrent.UiThread;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.firebase.components.Qualified;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.ExecutorsKt;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes11.dex */
@Keep
@Metadata(m150670d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004H\u0016¨\u0006\u0006"}, m150671d2 = {"Lcom/google/firebase/ktx/FirebaseCommonKtxRegistrar;", "Lcom/google/firebase/components/ComponentRegistrar;", "()V", "getComponents", "", "Lcom/google/firebase/components/Component;", "com.google.firebase-firebase-common"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@Deprecated
@SourceDebugExtension
public final class FirebaseCommonKtxRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    @NotNull
    public List<Component<?>> getComponents() {
        Component componentM82467d = Component.m82443c(Qualified.m82562a(Background.class, CoroutineDispatcher.class)).m82465b(Dependency.m82527k(Qualified.m82562a(Background.class, Executor.class))).m82469f(new ComponentFactory() { // from class: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$1
            @Override // com.google.firebase.components.ComponentFactory
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CoroutineDispatcher create(ComponentContainer componentContainer) {
                Object objMo82478h = componentContainer.mo82478h(Qualified.m82562a(Background.class, Executor.class));
                Intrinsics.m151743i(objMo82478h, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return ExecutorsKt.m158506b((Executor) objMo82478h);
            }
        }).m82467d();
        Intrinsics.m151743i(componentM82467d, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        Component componentM82467d2 = Component.m82443c(Qualified.m82562a(Lightweight.class, CoroutineDispatcher.class)).m82465b(Dependency.m82527k(Qualified.m82562a(Lightweight.class, Executor.class))).m82469f(new ComponentFactory() { // from class: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$2
            @Override // com.google.firebase.components.ComponentFactory
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CoroutineDispatcher create(ComponentContainer componentContainer) {
                Object objMo82478h = componentContainer.mo82478h(Qualified.m82562a(Lightweight.class, Executor.class));
                Intrinsics.m151743i(objMo82478h, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return ExecutorsKt.m158506b((Executor) objMo82478h);
            }
        }).m82467d();
        Intrinsics.m151743i(componentM82467d2, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        Component componentM82467d3 = Component.m82443c(Qualified.m82562a(Blocking.class, CoroutineDispatcher.class)).m82465b(Dependency.m82527k(Qualified.m82562a(Blocking.class, Executor.class))).m82469f(new ComponentFactory() { // from class: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$3
            @Override // com.google.firebase.components.ComponentFactory
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CoroutineDispatcher create(ComponentContainer componentContainer) {
                Object objMo82478h = componentContainer.mo82478h(Qualified.m82562a(Blocking.class, Executor.class));
                Intrinsics.m151743i(objMo82478h, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return ExecutorsKt.m158506b((Executor) objMo82478h);
            }
        }).m82467d();
        Intrinsics.m151743i(componentM82467d3, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        Component componentM82467d4 = Component.m82443c(Qualified.m82562a(UiThread.class, CoroutineDispatcher.class)).m82465b(Dependency.m82527k(Qualified.m82562a(UiThread.class, Executor.class))).m82469f(new ComponentFactory() { // from class: com.google.firebase.ktx.FirebaseCommonKtxRegistrar$getComponents$$inlined$coroutineDispatcher$4
            @Override // com.google.firebase.components.ComponentFactory
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CoroutineDispatcher create(ComponentContainer componentContainer) {
                Object objMo82478h = componentContainer.mo82478h(Qualified.m82562a(UiThread.class, Executor.class));
                Intrinsics.m151743i(objMo82478h, "c.get(Qualified.qualifie…a, Executor::class.java))");
                return ExecutorsKt.m158506b((Executor) objMo82478h);
            }
        }).m82467d();
        Intrinsics.m151743i(componentM82467d4, "builder(Qualified.qualif…cher()\n    }\n    .build()");
        return CollectionsKt.m151045q(componentM82467d, componentM82467d2, componentM82467d3, componentM82467d4);
    }
}
