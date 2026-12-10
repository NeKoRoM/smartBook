package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zziw implements ObjectEncoder {
    static final zziw zza = new zziw();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("sampledSegmentations");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("actualCount");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
    }

    private zziw() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
