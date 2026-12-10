package com.google.mlkit.p202nl.translate;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_translate.zzt;
import com.google.android.gms.internal.mlkit_translate.zzvy;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.model.RemoteModelManager;
import com.google.mlkit.common.sdkinternal.CloseGuard;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import com.google.mlkit.common.sdkinternal.MlKitContext;
import com.google.mlkit.common.sdkinternal.SharedPrefManager;
import com.google.mlkit.common.sdkinternal.model.ModelFileHelper;
import com.google.mlkit.p202nl.translate.internal.TranslatorImpl;
import com.google.mlkit.p202nl.translate.internal.zzad;
import com.google.mlkit.p202nl.translate.internal.zzae;
import com.google.mlkit.p202nl.translate.internal.zzam;
import com.google.mlkit.p202nl.translate.internal.zzg;
import com.google.mlkit.p202nl.translate.internal.zzi;
import com.google.mlkit.p202nl.translate.internal.zzp;
import com.google.mlkit.p202nl.translate.internal.zzq;
import com.google.mlkit.p202nl.translate.internal.zzy;
import com.google.mlkit.p202nl.translate.internal.zzz;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@KeepForSdk
public class NaturalLanguageTranslateRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return zzt.zzm(Component.m82445e(zzam.class).m82465b(Dependency.m82528l(zzz.class)).m82465b(Dependency.m82528l(zzp.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zza
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new zzam((zzz) componentContainer.mo82471a(zzz.class), (zzp) componentContainer.mo82471a(zzp.class));
            }
        }).m82467d(), Component.m82448m(RemoteModelManager.RemoteModelManagerRegistration.class).m82465b(Dependency.m82530n(zzam.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zzb
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new RemoteModelManager.RemoteModelManagerRegistration(TranslateRemoteModel.class, componentContainer.mo82473c(zzam.class));
            }
        }).m82467d(), Component.m82445e(zzp.class).m82465b(Dependency.m82528l(Context.class)).m82465b(Dependency.m82528l(ModelFileHelper.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zzc
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                zzp zzpVar = new zzp((Context) componentContainer.mo82471a(Context.class), (ModelFileHelper) componentContainer.mo82471a(ModelFileHelper.class));
                zzpVar.m87805h();
                return zzpVar;
            }
        }).m82466c().m82467d(), Component.m82445e(zzi.class).m82465b(Dependency.m82528l(zzae.class)).m82465b(Dependency.m82528l(ModelFileHelper.class)).m82465b(Dependency.m82528l(zzq.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zzd
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new zzi((zzae) componentContainer.mo82471a(zzae.class), (ModelFileHelper) componentContainer.mo82471a(ModelFileHelper.class), (zzq) componentContainer.mo82471a(zzq.class));
            }
        }).m82467d(), Component.m82445e(TranslatorImpl.Factory.class).m82465b(Dependency.m82530n(zzz.class)).m82465b(Dependency.m82528l(zzi.class)).m82465b(Dependency.m82528l(zzq.class)).m82465b(Dependency.m82528l(zzae.class)).m82465b(Dependency.m82528l(ExecutorSelector.class)).m82465b(Dependency.m82528l(zzp.class)).m82465b(Dependency.m82528l(CloseGuard.Factory.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zze
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new TranslatorImpl.Factory(componentContainer.mo82473c(zzz.class), (zzi) componentContainer.mo82471a(zzi.class), (zzq) componentContainer.mo82471a(zzq.class), (zzae) componentContainer.mo82471a(zzae.class), (ExecutorSelector) componentContainer.mo82471a(ExecutorSelector.class), (zzp) componentContainer.mo82471a(zzp.class), (CloseGuard.Factory) componentContainer.mo82471a(CloseGuard.Factory.class));
            }
        }).m82467d(), Component.m82445e(zzq.class).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zzf
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new zzq();
            }
        }).m82467d(), Component.m82445e(zzae.class).m82465b(Dependency.m82528l(Context.class)).m82465b(Dependency.m82528l(zzq.class)).m82465b(Dependency.m82528l(ModelFileHelper.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zzg
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new zzae(zzvy.zze((Context) componentContainer.mo82471a(Context.class)), new zzad(zzvy.zze((Context) componentContainer.mo82471a(Context.class))), (zzq) componentContainer.mo82471a(zzq.class), (ModelFileHelper) componentContainer.mo82471a(ModelFileHelper.class));
            }
        }).m82467d(), Component.m82445e(zzy.class).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zzh
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new zzy();
            }
        }).m82467d(), Component.m82445e(zzg.class).m82465b(Dependency.m82528l(MlKitContext.class)).m82465b(Dependency.m82528l(Context.class)).m82465b(Dependency.m82528l(zzq.class)).m82465b(Dependency.m82528l(zzae.class)).m82465b(Dependency.m82528l(ModelFileHelper.class)).m82465b(Dependency.m82528l(SharedPrefManager.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zzi
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new zzg((MlKitContext) componentContainer.mo82471a(MlKitContext.class), (Context) componentContainer.mo82471a(Context.class), (zzq) componentContainer.mo82471a(zzq.class), (zzae) componentContainer.mo82471a(zzae.class), (ModelFileHelper) componentContainer.mo82471a(ModelFileHelper.class), (SharedPrefManager) componentContainer.mo82471a(SharedPrefManager.class));
            }
        }).m82467d(), Component.m82445e(zzz.class).m82465b(Dependency.m82528l(zzg.class)).m82465b(Dependency.m82528l(zzy.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.translate.zzj
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new zzz((zzy) componentContainer.mo82471a(zzy.class), (zzg) componentContainer.mo82471a(zzg.class));
            }
        }).m82467d());
    }
}
