package com.google.android.gms.internal.mlkit_language_id_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzdx implements ObjectEncoder {
    static final zzdx zza = new zzdx();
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
        zzai zzaiVar = new zzai();
        zzaiVar.zza(1);
        zzb = builderM84954a.m84959b(zzaiVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("errorCode");
        zzai zzaiVar2 = new zzai();
        zzaiVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzaiVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("isColdCall");
        zzai zzaiVar3 = new zzai();
        zzaiVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzaiVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("autoManageModelOnBackground");
        zzai zzaiVar4 = new zzai();
        zzaiVar4.zza(4);
        zze = builderM84954a4.m84959b(zzaiVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("autoManageModelOnLowMemory");
        zzai zzaiVar5 = new zzai();
        zzaiVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzaiVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("isNnApiEnabled");
        zzai zzaiVar6 = new zzai();
        zzaiVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzaiVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("eventsCount");
        zzai zzaiVar7 = new zzai();
        zzaiVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzaiVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("otherErrors");
        zzai zzaiVar8 = new zzai();
        zzaiVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzaiVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("remoteConfigValueForAcceleration");
        zzai zzaiVar9 = new zzai();
        zzaiVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzaiVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("isAccelerated");
        zzai zzaiVar10 = new zzai();
        zzaiVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzaiVar10.zzb()).m84958a();
    }

    private zzdx() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzho zzhoVar = (zzho) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzhoVar.zzc());
        objectEncoderContext.add(zzc, zzhoVar.zza());
        objectEncoderContext.add(zzd, zzhoVar.zzb());
        objectEncoderContext.add(zze, (Object) null);
        objectEncoderContext.add(zzf, (Object) null);
        objectEncoderContext.add(zzg, (Object) null);
        objectEncoderContext.add(zzh, (Object) null);
        objectEncoderContext.add(zzi, (Object) null);
        objectEncoderContext.add(zzj, (Object) null);
        objectEncoderContext.add(zzk, (Object) null);
    }
}
