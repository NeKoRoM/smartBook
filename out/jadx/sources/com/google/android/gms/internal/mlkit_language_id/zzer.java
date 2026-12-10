package com.google.android.gms.internal.mlkit_language_id;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class zzer implements ObjectEncoder {
    static final zzer zza = new zzer();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("errorCode");
        zzah zzahVar = new zzah();
        zzahVar.zza(1);
        zzb = builderM84954a.m84959b(zzahVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("durationMs");
        zzah zzahVar2 = new zzah();
        zzahVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzahVar2.zzb()).m84958a();
    }

    private zzer() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
