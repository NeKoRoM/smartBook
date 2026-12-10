package com.google.android.gms.internal.mlkit_language_id_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class zzfy implements ObjectEncoder {
    static final zzfy zza = new zzfy();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;
    private static final FieldDescriptor zzi;
    private static final FieldDescriptor zzj;
    private static final FieldDescriptor zzk;
    private static final FieldDescriptor zzl;
    private static final FieldDescriptor zzm;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("deviceInfo");
        zzai zzaiVar = new zzai();
        zzaiVar.zza(1);
        zzb = builderM84954a.m84959b(zzaiVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("nnapiInfo");
        zzai zzaiVar2 = new zzai();
        zzaiVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzaiVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("gpuInfo");
        zzai zzaiVar3 = new zzai();
        zzaiVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzaiVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("pipelineIdentifier");
        zzai zzaiVar4 = new zzai();
        zzaiVar4.zza(4);
        zze = builderM84954a4.m84959b(zzaiVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("acceptedConfigurations");
        zzai zzaiVar5 = new zzai();
        zzaiVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzaiVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("action");
        zzai zzaiVar6 = new zzai();
        zzaiVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzaiVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("status");
        zzai zzaiVar7 = new zzai();
        zzaiVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzaiVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("customErrors");
        zzai zzaiVar8 = new zzai();
        zzaiVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzaiVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("benchmarkStatus");
        zzai zzaiVar9 = new zzai();
        zzaiVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzaiVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("validationTestResult");
        zzai zzaiVar10 = new zzai();
        zzaiVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzaiVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a("timestampUs");
        zzai zzaiVar11 = new zzai();
        zzaiVar11.zza(11);
        zzl = builderM84954a11.m84959b(zzaiVar11.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a12 = FieldDescriptor.m84954a("elapsedUs");
        zzai zzaiVar12 = new zzai();
        zzaiVar12.zza(12);
        zzm = builderM84954a12.m84959b(zzaiVar12.zzb()).m84958a();
    }

    private zzfy() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
