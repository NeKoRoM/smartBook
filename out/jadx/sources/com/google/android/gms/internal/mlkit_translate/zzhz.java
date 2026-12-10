package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class zzhz implements ObjectEncoder {
    static final zzhz zza = new zzhz();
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

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("durationMs");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        zzb = builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("errorCode");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("isColdCall");
        zzbo zzboVar3 = new zzbo();
        zzboVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzboVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("autoManageModelOnBackground");
        zzbo zzboVar4 = new zzbo();
        zzboVar4.zza(4);
        zze = builderM84954a4.m84959b(zzboVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("autoManageModelOnLowMemory");
        zzbo zzboVar5 = new zzbo();
        zzboVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzboVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("isNnApiEnabled");
        zzbo zzboVar6 = new zzbo();
        zzboVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzboVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("eventsCount");
        zzbo zzboVar7 = new zzbo();
        zzboVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzboVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("otherErrors");
        zzbo zzboVar8 = new zzbo();
        zzboVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzboVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("remoteConfigValueForAcceleration");
        zzbo zzboVar9 = new zzbo();
        zzboVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzboVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("isAccelerated");
        zzbo zzboVar10 = new zzbo();
        zzboVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzboVar10.zzb()).m84958a();
    }

    private zzhz() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzoc zzocVar = (zzoc) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzocVar.zzc());
        objectEncoderContext.add(zzc, zzocVar.zza());
        objectEncoderContext.add(zzd, zzocVar.zzb());
        objectEncoderContext.add(zze, (Object) null);
        objectEncoderContext.add(zzf, (Object) null);
        objectEncoderContext.add(zzg, (Object) null);
        objectEncoderContext.add(zzh, (Object) null);
        objectEncoderContext.add(zzi, (Object) null);
        objectEncoderContext.add(zzj, (Object) null);
        objectEncoderContext.add(zzk, (Object) null);
    }
}
