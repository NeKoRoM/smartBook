package com.google.android.gms.internal.mlkit_language_id;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.json.C14170v8;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzfy implements ObjectEncoder {
    static final zzfy zza = new zzfy();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("stageId");
        zzah zzahVar = new zzah();
        zzahVar.zza(1);
        zzb = builderM84954a.m84959b(zzahVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a(C14170v8.h.f104137G);
        zzah zzahVar2 = new zzah();
        zzahVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzahVar2.zzb()).m84958a();
    }

    private zzfy() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
