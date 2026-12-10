package com.google.android.gms.internal.mlkit_language_id_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class zzeg implements ObjectEncoder {
    static final zzeg zza = new zzeg();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;
    private static final FieldDescriptor zzi;
    private static final FieldDescriptor zzj;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("name");
        zzai zzaiVar = new zzai();
        zzaiVar.zza(1);
        zzb = builderM84954a.m84959b(zzaiVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("version");
        zzai zzaiVar2 = new zzai();
        zzaiVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzaiVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("source");
        zzai zzaiVar3 = new zzai();
        zzaiVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzaiVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("uri");
        zzai zzaiVar4 = new zzai();
        zzaiVar4.zza(4);
        zze = builderM84954a4.m84959b(zzaiVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("hash");
        zzai zzaiVar5 = new zzai();
        zzaiVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzaiVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("modelType");
        zzai zzaiVar6 = new zzai();
        zzaiVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzaiVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("size");
        zzai zzaiVar7 = new zzai();
        zzaiVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzaiVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("hasLabelMap");
        zzai zzaiVar8 = new zzai();
        zzaiVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzaiVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("isManifestModel");
        zzai zzaiVar9 = new zzai();
        zzaiVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzaiVar9.zzb()).m84958a();
    }

    private zzeg() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
