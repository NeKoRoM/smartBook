package com.google.android.gms.internal.mlkit_language_id;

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

/* JADX INFO: loaded from: classes9.dex */
public final class zzln implements zzlg {

    @Nullable
    private Provider zza;
    private final Provider zzb;
    private final zzlb zzc;

    public zzln(Context context, zzlb zzlbVar) {
        this.zzc = zzlbVar;
        CCTDestination cCTDestination = CCTDestination.f72746g;
        TransportRuntime.m66821f(context);
        final TransportFactory transportFactoryM66823g = TransportRuntime.m66819c().m66823g(cCTDestination);
        if (cCTDestination.mo66597a().contains(Encoding.m66585b("json"))) {
            this.zza = new Lazy(new Provider() { // from class: com.google.android.gms.internal.mlkit_language_id.zzlk
                @Override // com.google.firebase.inject.Provider
                public final Object get() {
                    return transportFactoryM66823g.mo66594a("FIREBASE_ML_SDK", byte[].class, Encoding.m66585b("json"), new Transformer() { // from class: com.google.android.gms.internal.mlkit_language_id.zzlm
                        @Override // com.google.android.datatransport.Transformer
                        public final Object apply(Object obj) {
                            return (byte[]) obj;
                        }
                    });
                }
            });
        }
        this.zzb = new Lazy(new Provider() { // from class: com.google.android.gms.internal.mlkit_language_id.zzll
            @Override // com.google.firebase.inject.Provider
            public final Object get() {
                return transportFactoryM66823g.mo66594a("FIREBASE_ML_SDK", byte[].class, Encoding.m66585b("proto"), new Transformer() { // from class: com.google.android.gms.internal.mlkit_language_id.zzlj
                    @Override // com.google.android.datatransport.Transformer
                    public final Object apply(Object obj) {
                        return (byte[]) obj;
                    }
                });
            }
        });
    }

    @VisibleForTesting
    static Event zzb(zzlb zzlbVar, zzkz zzkzVar) {
        return Event.m66589h(zzkzVar.zzd(zzlbVar.zza(), false));
    }

    @Override // com.google.android.gms.internal.mlkit_language_id.zzlg
    public final void zza(zzkz zzkzVar) {
        if (this.zzc.zza() != 0) {
            ((Transport) this.zzb.get()).mo66593b(zzb(this.zzc, zzkzVar));
            return;
        }
        Provider provider = this.zza;
        if (provider != null) {
            ((Transport) provider.get()).mo66593b(zzb(this.zzc, zzkzVar));
        }
    }
}
