package com.google.android.gms.internal.mlkit_translate;

import android.content.Context;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.datatransport.Encoding;
import com.google.android.datatransport.Event;
import com.google.android.datatransport.Transformer;
import com.google.android.datatransport.Transport;
import com.google.android.datatransport.TransportFactory;
import com.google.android.datatransport.cct.CCTDestination;
import com.google.android.datatransport.runtime.TransportRuntime;
import com.google.firebase.components.Lazy;
import com.google.firebase.inject.Provider;

/* JADX INFO: loaded from: classes10.dex */
public final class zzvi implements zzuq {

    @Nullable
    private Provider zza;
    private final Provider zzb;
    private final zzus zzc;

    public zzvi(Context context, zzus zzusVar) {
        this.zzc = zzusVar;
        CCTDestination cCTDestination = CCTDestination.f72746g;
        TransportRuntime.m66821f(context);
        final TransportFactory transportFactoryM66823g = TransportRuntime.m66819c().m66823g(cCTDestination);
        if (cCTDestination.mo66597a().contains(Encoding.m66585b("json"))) {
            this.zza = new Lazy(new Provider() { // from class: com.google.android.gms.internal.mlkit_translate.zzvf
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return transportFactoryM66823g.mo66594a("FIREBASE_ML_SDK", byte[].class, Encoding.m66585b("json"), new Transformer() { // from class: com.google.android.gms.internal.mlkit_translate.zzvh
                        @Override // com.google.android.datatransport.Transformer
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.zzb = new Lazy(new Provider() { // from class: com.google.android.gms.internal.mlkit_translate.zzvg
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return transportFactoryM66823g.mo66594a("FIREBASE_ML_SDK", byte[].class, Encoding.m66585b("proto"), new Transformer() { // from class: com.google.android.gms.internal.mlkit_translate.zzve
                    @Override // com.google.android.datatransport.Transformer
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    @VisibleForTesting
    static Event zzb(zzus zzusVar, zzup zzupVar) {
        return Event.m66589h(zzupVar.zze(zzusVar.zza(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_translate.zzuq
    public final void zza(zzup zzupVar) {
        if (this.zzc.zza() != 0) {
            ((Transport) this.zzb.get()).mo66593b(zzb(this.zzc, zzupVar));
            return;
        }
        Provider provider = this.zza;
        if (provider != null) {
            ((Transport) provider.get()).mo66593b(zzb(this.zzc, zzupVar));
        }
    }
}
