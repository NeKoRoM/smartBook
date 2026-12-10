package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import com.json.C14170v8;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
final class zzmc implements ObjectEncoder {
    static final zzmc zza = new zzmc();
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
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        zzb = builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a(C14170v8.i.f104237W);
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("firebaseProjectId");
        zzbo zzboVar3 = new zzbo();
        zzboVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzboVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("mlSdkVersion");
        zzbo zzboVar4 = new zzbo();
        zzboVar4.zza(4);
        zze = builderM84954a4.m84959b(zzboVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("tfliteSchemaVersion");
        zzbo zzboVar5 = new zzbo();
        zzboVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzboVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("gcmSenderId");
        zzbo zzboVar6 = new zzbo();
        zzboVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzboVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("apiKey");
        zzbo zzboVar7 = new zzbo();
        zzboVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzboVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("languages");
        zzbo zzboVar8 = new zzbo();
        zzboVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzboVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("mlSdkInstanceId");
        zzbo zzboVar9 = new zzbo();
        zzboVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzboVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("isClearcutClient");
        zzbo zzboVar10 = new zzbo();
        zzboVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzboVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a("isStandaloneMlkit");
        zzbo zzboVar11 = new zzbo();
        zzboVar11.zza(11);
        zzl = builderM84954a11.m84959b(zzboVar11.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a12 = FieldDescriptor.m84954a("isJsonLogging");
        zzbo zzboVar12 = new zzbo();
        zzboVar12.zza(12);
        zzm = builderM84954a12.m84959b(zzboVar12.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a13 = FieldDescriptor.m84954a("buildLevel");
        zzbo zzboVar13 = new zzbo();
        zzboVar13.zza(13);
        zzn = builderM84954a13.m84959b(zzboVar13.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a14 = FieldDescriptor.m84954a("optionalModuleVersion");
        zzbo zzboVar14 = new zzbo();
        zzboVar14.zza(14);
        zzo = builderM84954a14.m84959b(zzboVar14.zzb()).m84958a();
    }

    private zzmc() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzsw zzswVar = (zzsw) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzswVar.zzg());
        objectEncoderContext.add(zzc, zzswVar.zzh());
        objectEncoderContext.add(zzd, (Object) null);
        objectEncoderContext.add(zze, zzswVar.zzj());
        objectEncoderContext.add(zzf, zzswVar.zzk());
        objectEncoderContext.add(zzg, (Object) null);
        objectEncoderContext.add(zzh, (Object) null);
        objectEncoderContext.add(zzi, zzswVar.zza());
        objectEncoderContext.add(zzj, zzswVar.zzi());
        objectEncoderContext.add(zzk, zzswVar.zzb());
        objectEncoderContext.add(zzl, zzswVar.zzd());
        objectEncoderContext.add(zzm, zzswVar.zzc());
        objectEncoderContext.add(zzn, zzswVar.zze());
        objectEncoderContext.add(zzo, zzswVar.zzf());
    }
}
