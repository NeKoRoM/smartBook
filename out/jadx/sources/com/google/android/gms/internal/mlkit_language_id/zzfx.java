package com.google.android.gms.internal.mlkit_language_id;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
final class zzfx implements ObjectEncoder {
    static final zzfx zza = new zzfx();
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
        zzah zzahVar = new zzah();
        zzahVar.zza(1);
        zzb = builderM84954a.m84959b(zzahVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("nnapiInfo");
        zzah zzahVar2 = new zzah();
        zzahVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzahVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("gpuInfo");
        zzah zzahVar3 = new zzah();
        zzahVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzahVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("pipelineIdentifier");
        zzah zzahVar4 = new zzah();
        zzahVar4.zza(4);
        zze = builderM84954a4.m84959b(zzahVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("acceptedConfigurations");
        zzah zzahVar5 = new zzah();
        zzahVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzahVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("action");
        zzah zzahVar6 = new zzah();
        zzahVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzahVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("status");
        zzah zzahVar7 = new zzah();
        zzahVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzahVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("customErrors");
        zzah zzahVar8 = new zzah();
        zzahVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzahVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("benchmarkStatus");
        zzah zzahVar9 = new zzah();
        zzahVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzahVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("validationTestResult");
        zzah zzahVar10 = new zzah();
        zzahVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzahVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a("timestampUs");
        zzah zzahVar11 = new zzah();
        zzahVar11.zza(11);
        zzl = builderM84954a11.m84959b(zzahVar11.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a12 = FieldDescriptor.m84954a("elapsedUs");
        zzah zzahVar12 = new zzah();
        zzahVar12.zza(12);
        zzm = builderM84954a12.m84959b(zzahVar12.zzb()).m84958a();
    }

    private zzfx() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
