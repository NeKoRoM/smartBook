package com.google.android.gms.internal.mlkit_language_id_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.json.C14170v8;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzgd implements ObjectEncoder {
    static final zzgd zza = new zzgd();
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
    private static final FieldDescriptor zzn;
    private static final FieldDescriptor zzo;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("appId");
        zzai zzaiVar = new zzai();
        zzaiVar.zza(1);
        zzb = builderM84954a.m84959b(zzaiVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a(C14170v8.i.f104237W);
        zzai zzaiVar2 = new zzai();
        zzaiVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzaiVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("firebaseProjectId");
        zzai zzaiVar3 = new zzai();
        zzaiVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzaiVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("mlSdkVersion");
        zzai zzaiVar4 = new zzai();
        zzaiVar4.zza(4);
        zze = builderM84954a4.m84959b(zzaiVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("tfliteSchemaVersion");
        zzai zzaiVar5 = new zzai();
        zzaiVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzaiVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("gcmSenderId");
        zzai zzaiVar6 = new zzai();
        zzaiVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzaiVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("apiKey");
        zzai zzaiVar7 = new zzai();
        zzaiVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzaiVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("languages");
        zzai zzaiVar8 = new zzai();
        zzaiVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzaiVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("mlSdkInstanceId");
        zzai zzaiVar9 = new zzai();
        zzaiVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzaiVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("isClearcutClient");
        zzai zzaiVar10 = new zzai();
        zzaiVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzaiVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a("isStandaloneMlkit");
        zzai zzaiVar11 = new zzai();
        zzaiVar11.zza(11);
        zzl = builderM84954a11.m84959b(zzaiVar11.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a12 = FieldDescriptor.m84954a("isJsonLogging");
        zzai zzaiVar12 = new zzai();
        zzaiVar12.zza(12);
        zzm = builderM84954a12.m84959b(zzaiVar12.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a13 = FieldDescriptor.m84954a("buildLevel");
        zzai zzaiVar13 = new zzai();
        zzaiVar13.zza(13);
        zzn = builderM84954a13.m84959b(zzaiVar13.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a14 = FieldDescriptor.m84954a("optionalModuleVersion");
        zzai zzaiVar14 = new zzai();
        zzaiVar14.zza(14);
        zzo = builderM84954a14.m84959b(zzaiVar14.zzb()).m84958a();
    }

    private zzgd() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzke zzkeVar = (zzke) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzkeVar.zzg());
        objectEncoderContext.add(zzc, zzkeVar.zzh());
        objectEncoderContext.add(zzd, (Object) null);
        objectEncoderContext.add(zze, zzkeVar.zzj());
        objectEncoderContext.add(zzf, zzkeVar.zzk());
        objectEncoderContext.add(zzg, (Object) null);
        objectEncoderContext.add(zzh, (Object) null);
        objectEncoderContext.add(zzi, zzkeVar.zza());
        objectEncoderContext.add(zzj, zzkeVar.zzi());
        objectEncoderContext.add(zzk, zzkeVar.zzb());
        objectEncoderContext.add(zzl, zzkeVar.zzd());
        objectEncoderContext.add(zzm, zzkeVar.zzc());
        objectEncoderContext.add(zzn, zzkeVar.zze());
        objectEncoderContext.add(zzo, zzkeVar.zzf());
    }
}
