package com.google.mlkit.p202nl.languageid.internal;

import android.content.Context;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.mlkit_language_id_common.zzu;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.firebase.components.Dependency;
import com.google.mlkit.common.sdkinternal.ExecutorSelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class LanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return zzu.zzi(Component.m82445e(zzg.class).m82465b(Dependency.m82528l(Context.class)).m82465b(Dependency.m82531o(LanguageIdentifierCreatorDelegate.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.languageid.internal.zza
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                ArrayList arrayList = new ArrayList(componentContainer.mo82472b(LanguageIdentifierCreatorDelegate.class));
                Preconditions.checkState(!arrayList.isEmpty(), "No delegate creator registered.");
                Collections.sort(arrayList, new Comparator() { // from class: com.google.mlkit.nl.languageid.internal.zzc
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return ((LanguageIdentifierCreatorDelegate) obj2).mo87859K() - ((LanguageIdentifierCreatorDelegate) obj).mo87859K();
                    }
                });
                return new zzg((Context) componentContainer.mo82471a(Context.class), (LanguageIdentifierCreatorDelegate) arrayList.get(0));
            }
        }).m82467d(), Component.m82445e(LanguageIdentifierImpl.Factory.class).m82465b(Dependency.m82528l(zzg.class)).m82465b(Dependency.m82528l(ExecutorSelector.class)).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.languageid.internal.zzb
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new LanguageIdentifierImpl.Factory((zzg) componentContainer.mo82471a(zzg.class), (ExecutorSelector) componentContainer.mo82471a(ExecutorSelector.class));
            }
        }).m82467d());
    }
}
