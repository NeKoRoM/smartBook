package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.json.C14170v8;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
final class zzkh implements ObjectEncoder {
    static final zzkh zza = new zzkh();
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
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = builderM84954a.m84959b(zzayVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a(C14170v8.i.f104237W);
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzayVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("firebaseProjectId");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzayVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("mlSdkVersion");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        zze = builderM84954a4.m84959b(zzayVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("tfliteSchemaVersion");
        zzay zzayVar5 = new zzay();
        zzayVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzayVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("gcmSenderId");
        zzay zzayVar6 = new zzay();
        zzayVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzayVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("apiKey");
        zzay zzayVar7 = new zzay();
        zzayVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzayVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("languages");
        zzay zzayVar8 = new zzay();
        zzayVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzayVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("mlSdkInstanceId");
        zzay zzayVar9 = new zzay();
        zzayVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzayVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("isClearcutClient");
        zzay zzayVar10 = new zzay();
        zzayVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzayVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a("isStandaloneMlkit");
        zzay zzayVar11 = new zzay();
        zzayVar11.zza(11);
        zzl = builderM84954a11.m84959b(zzayVar11.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a12 = FieldDescriptor.m84954a("isJsonLogging");
        zzay zzayVar12 = new zzay();
        zzayVar12.zza(12);
        zzm = builderM84954a12.m84959b(zzayVar12.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a13 = FieldDescriptor.m84954a("buildLevel");
        zzay zzayVar13 = new zzay();
        zzayVar13.zza(13);
        zzn = builderM84954a13.m84959b(zzayVar13.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a14 = FieldDescriptor.m84954a("optionalModuleVersion");
        zzay zzayVar14 = new zzay();
        zzayVar14.zza(14);
        zzo = builderM84954a14.m84959b(zzayVar14.zzb()).m84958a();
    }

    private zzkh() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzqv zzqvVar = (zzqv) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzqvVar.zzg());
        objectEncoderContext.add(zzc, zzqvVar.zzh());
        objectEncoderContext.add(zzd, (Object) null);
        objectEncoderContext.add(zze, zzqvVar.zzj());
        objectEncoderContext.add(zzf, zzqvVar.zzk());
        objectEncoderContext.add(zzg, (Object) null);
        objectEncoderContext.add(zzh, (Object) null);
        objectEncoderContext.add(zzi, zzqvVar.zza());
        objectEncoderContext.add(zzj, zzqvVar.zzi());
        objectEncoderContext.add(zzk, zzqvVar.zzb());
        objectEncoderContext.add(zzl, zzqvVar.zzd());
        objectEncoderContext.add(zzm, zzqvVar.zzc());
        objectEncoderContext.add(zzn, zzqvVar.zze());
        objectEncoderContext.add(zzo, zzqvVar.zzf());
    }
}
