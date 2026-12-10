package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzju implements ObjectEncoder {
    static final zzju zza = new zzju();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("deviceInfo");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        builderM84954a.m84959b(zzayVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("nnapiInfo");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        builderM84954a2.m84959b(zzayVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("gpuInfo");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        builderM84954a3.m84959b(zzayVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("pipelineIdentifier");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        builderM84954a4.m84959b(zzayVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("acceptedConfigurations");
        zzay zzayVar5 = new zzay();
        zzayVar5.zza(5);
        builderM84954a5.m84959b(zzayVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("action");
        zzay zzayVar6 = new zzay();
        zzayVar6.zza(6);
        builderM84954a6.m84959b(zzayVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("status");
        zzay zzayVar7 = new zzay();
        zzayVar7.zza(7);
        builderM84954a7.m84959b(zzayVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("customErrors");
        zzay zzayVar8 = new zzay();
        zzayVar8.zza(8);
        builderM84954a8.m84959b(zzayVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("benchmarkStatus");
        zzay zzayVar9 = new zzay();
        zzayVar9.zza(9);
        builderM84954a9.m84959b(zzayVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("validationTestResult");
        zzay zzayVar10 = new zzay();
        zzayVar10.zza(10);
        builderM84954a10.m84959b(zzayVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a("timestampUs");
        zzay zzayVar11 = new zzay();
        zzayVar11.zza(11);
        builderM84954a11.m84959b(zzayVar11.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a12 = FieldDescriptor.m84954a("elapsedUs");
        zzay zzayVar12 = new zzay();
        zzayVar12.zza(12);
        builderM84954a12.m84959b(zzayVar12.zzb()).m84958a();
    }

    private zzju() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
