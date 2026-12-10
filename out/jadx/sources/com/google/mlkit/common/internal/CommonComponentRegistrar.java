package com.google.mlkit.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_common.zzaf;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.model.CustomRemoteModel;
import com.google.mlkit.common.model.RemoteModelManager;
import com.google.mlkit.common.sdkinternal.Cleaner;
import com.google.mlkit.common.sdkinternal.CloseGuard;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.MlKitThreadPool;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import java.util.List;

/* JADX INFO: loaded from: classes13.dex */
@KeepForSdk
public class CommonComponentRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return zzaf.zzi(SharedPrefManager.f93368b, Component.m82445e(ModelFileHelper.class).m82465b(Dependency.m82528l(MlKitContext.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.common.internal.zza
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new ModelFileHelper((MlKitContext) componentContainer.mo82471a(MlKitContext.class));
            }
        }).m82467d(), Component.m82445e(MlKitThreadPool.class).m82469f(new ComponentFactory() { // from class: com.google.mlkit.common.internal.zzb
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new MlKitThreadPool();
            }
        }).m82467d(), Component.m82445e(RemoteModelManager.class).m82465b(Dependency.m82531o(RemoteModelManager.RemoteModelManagerRegistration.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.common.internal.zzc
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new RemoteModelManager(componentContainer.mo82472b(RemoteModelManager.RemoteModelManagerRegistration.class));
            }
        }).m82467d(), Component.m82445e(ExecutorSelector.class).m82465b(Dependency.m82530n(MlKitThreadPool.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.common.internal.zzd
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new ExecutorSelector(componentContainer.mo82473c(MlKitThreadPool.class));
            }
        }).m82467d(), Component.m82445e(Cleaner.class).m82469f(new ComponentFactory() { // from class: com.google.mlkit.common.internal.zze
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return Cleaner.m87734a();
            }
        }).m82467d(), Component.m82445e(CloseGuard.Factory.class).m82465b(Dependency.m82528l(Cleaner.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.common.internal.zzf
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new CloseGuard.Factory((Cleaner) componentContainer.mo82471a(Cleaner.class));
            }
        }).m82467d(), Component.m82445e(com.google.mlkit.common.internal.model.zzg.class).m82465b(Dependency.m82528l(MlKitContext.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.common.internal.zzg
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new com.google.mlkit.common.internal.model.zzg((MlKitContext) componentContainer.mo82471a(MlKitContext.class));
            }
        }).m82467d(), Component.m82448m(RemoteModelManager.RemoteModelManagerRegistration.class).m82465b(Dependency.m82530n(com.google.mlkit.common.internal.model.zzg.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.common.internal.zzh
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new RemoteModelManager.RemoteModelManagerRegistration(CustomRemoteModel.class, componentContainer.mo82473c(com.google.mlkit.common.internal.model.zzg.class));
            }
        }).m82467d());
    }
}
