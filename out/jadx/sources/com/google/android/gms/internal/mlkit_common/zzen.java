package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
final class zzen implements ObjectEncoder {
    static final zzen zza = new zzen();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("inferenceCommonLogEvent");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        builderM84954a.m84959b(zzayVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("options");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        builderM84954a2.m84959b(zzayVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("modelInitializationMs");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        builderM84954a3.m84959b(zzayVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("confidenceThreshold");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        builderM84954a4.m84959b(zzayVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("imageInfo");
        zzay zzayVar5 = new zzay();
        zzayVar5.zza(5);
        builderM84954a5.m84959b(zzayVar5.zzb()).m84958a();
    }

    private zzen() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
