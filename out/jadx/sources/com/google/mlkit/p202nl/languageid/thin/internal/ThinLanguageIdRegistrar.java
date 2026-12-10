package com.google.mlkit.p202nl.languageid.thin.internal;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.internal.mlkit_language_id.zzs;
import com.google.firebase.components.Component;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.components.ComponentRegistrar;
import com.google.mlkit.p202nl.languageid.internal.LanguageIdentifierCreatorDelegate;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
@KeepForSdk
public class ThinLanguageIdRegistrar implements ComponentRegistrar {
    @Override // com.google.firebase.components.ComponentRegistrar
    public final List getComponents() {
        return zzs.zzi(Component.m82448m(LanguageIdentifierCreatorDelegate.class).m82469f(new ComponentFactory() { // from class: com.google.mlkit.nl.languageid.thin.internal.zza
            @Override // com.google.firebase.components.ComponentFactory
            public final Object create(ComponentContainer componentContainer) {
                return new ThinLanguageIdentifierCreator();
            }
        }).m82467d());
    }
}
