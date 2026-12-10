package com.google.mlkit.common.sdkinternal;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskExecutors;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentDiscovery;
import com.google.firebase.components.ComponentRuntime;
import com.google.mlkit.common.internal.MlKitComponentDiscoveryService;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
@KeepForSdk
public class MlKitContext {

    /* JADX INFO: renamed from: b */
    private static final Object f93318b = new Object();

    /* JADX INFO: renamed from: c */
    private static MlKitContext f93319c;

    /* JADX INFO: renamed from: a */
    private ComponentRuntime f93320a;

    private MlKitContext() {
    }

    /* JADX INFO: renamed from: c */
    public static MlKitContext m87749c() {
        MlKitContext mlKitContext;
        synchronized (f93318b) {
            Preconditions.checkState(f93319c != null, "MlKitContext has not been initialized");
            mlKitContext = (MlKitContext) Preconditions.checkNotNull(f93319c);
        }
        return mlKitContext;
    }

    /* JADX INFO: renamed from: d */
    public static MlKitContext m87750d(Context context) {
        MlKitContext mlKitContextM87751e;
        synchronized (f93318b) {
            mlKitContextM87751e = m87751e(context, TaskExecutors.MAIN_THREAD);
        }
        return mlKitContextM87751e;
    }

    /* JADX INFO: renamed from: e */
    public static MlKitContext m87751e(Context context, Executor executor) {
        MlKitContext mlKitContext;
        synchronized (f93318b) {
            Preconditions.checkState(f93319c == null, "MlKitContext is already initialized");
            MlKitContext mlKitContext2 = new MlKitContext();
            f93319c = mlKitContext2;
            Context contextM87752f = m87752f(context);
            ComponentRuntime componentRuntimeM82509e = ComponentRuntime.m82492m(executor).m82508d(ComponentDiscovery.m82481c(contextM87752f, MlKitComponentDiscoveryService.class).m82484b()).m82506b(Component.m82451s(contextM87752f, Context.class, new Class[0])).m82506b(Component.m82451s(mlKitContext2, MlKitContext.class, new Class[0])).m82509e();
            mlKitContext2.f93320a = componentRuntimeM82509e;
            componentRuntimeM82509e.m82503p(true);
            mlKitContext = f93319c;
        }
        return mlKitContext;
    }

    /* JADX INFO: renamed from: f */
    private static Context m87752f(Context context) {
        Context applicationContext = context.getApplicationContext();
        return applicationContext != null ? applicationContext : context;
    }

    /* JADX INFO: renamed from: a */
    public Object m87753a(Class cls) {
        Preconditions.checkState(f93319c == this, "MlKitContext has been deleted");
        Preconditions.checkNotNull(this.f93320a);
        return this.f93320a.mo82471a(cls);
    }

    /* JADX INFO: renamed from: b */
    public Context m87754b() {
        return (Context) m87753a(Context.class);
    }
}
