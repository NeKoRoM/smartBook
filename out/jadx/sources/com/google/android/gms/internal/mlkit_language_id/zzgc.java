package com.google.android.gms.internal.mlkit_language_id;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.json.C14170v8;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
final class zzgc implements ObjectEncoder {
    static final zzgc zza = new zzgc();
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
        zzah zzahVar = new zzah();
        zzahVar.zza(1);
        zzb = builderM84954a.m84959b(zzahVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a(C14170v8.i.f104237W);
        zzah zzahVar2 = new zzah();
        zzahVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzahVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("firebaseProjectId");
        zzah zzahVar3 = new zzah();
        zzahVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzahVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("mlSdkVersion");
        zzah zzahVar4 = new zzah();
        zzahVar4.zza(4);
        zze = builderM84954a4.m84959b(zzahVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("tfliteSchemaVersion");
        zzah zzahVar5 = new zzah();
        zzahVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzahVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("gcmSenderId");
        zzah zzahVar6 = new zzah();
        zzahVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzahVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("apiKey");
        zzah zzahVar7 = new zzah();
        zzahVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzahVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("languages");
        zzah zzahVar8 = new zzah();
        zzahVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzahVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("mlSdkInstanceId");
        zzah zzahVar9 = new zzah();
        zzahVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzahVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("isClearcutClient");
        zzah zzahVar10 = new zzah();
        zzahVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzahVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a("isStandaloneMlkit");
        zzah zzahVar11 = new zzah();
        zzahVar11.zza(11);
        zzl = builderM84954a11.m84959b(zzahVar11.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a12 = FieldDescriptor.m84954a("isJsonLogging");
        zzah zzahVar12 = new zzah();
        zzahVar12.zza(12);
        zzm = builderM84954a12.m84959b(zzahVar12.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a13 = FieldDescriptor.m84954a("buildLevel");
        zzah zzahVar13 = new zzah();
        zzahVar13.zza(13);
        zzn = builderM84954a13.m84959b(zzahVar13.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a14 = FieldDescriptor.m84954a("optionalModuleVersion");
        zzah zzahVar14 = new zzah();
        zzahVar14.zza(14);
        zzo = builderM84954a14.m84959b(zzahVar14.zzb()).m84958a();
    }

    private zzgc() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzjv zzjvVar = (zzjv) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzjvVar.zzg());
        objectEncoderContext.add(zzc, zzjvVar.zzh());
        objectEncoderContext.add(zzd, (Object) null);
        objectEncoderContext.add(zze, zzjvVar.zzj());
        objectEncoderContext.add(zzf, zzjvVar.zzk());
        objectEncoderContext.add(zzg, (Object) null);
        objectEncoderContext.add(zzh, (Object) null);
        objectEncoderContext.add(zzi, zzjvVar.zza());
        objectEncoderContext.add(zzj, zzjvVar.zzi());
        objectEncoderContext.add(zzk, zzjvVar.zzb());
        objectEncoderContext.add(zzl, zzjvVar.zzd());
        objectEncoderContext.add(zzm, zzjvVar.zzc());
        objectEncoderContext.add(zzn, zzjvVar.zze());
        objectEncoderContext.add(zzo, zzjvVar.zzf());
    }
}
