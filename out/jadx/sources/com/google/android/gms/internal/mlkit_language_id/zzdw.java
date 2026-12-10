package com.google.android.gms.internal.mlkit_language_id;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
final class zzdw implements ObjectEncoder {
    static final zzdw zza = new zzdw();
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
        zzah zzahVar = new zzah();
        zzahVar.zza(1);
        zzb = builderM84954a.m84959b(zzahVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("errorCode");
        zzah zzahVar2 = new zzah();
        zzahVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzahVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("isColdCall");
        zzah zzahVar3 = new zzah();
        zzahVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzahVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("autoManageModelOnBackground");
        zzah zzahVar4 = new zzah();
        zzahVar4.zza(4);
        zze = builderM84954a4.m84959b(zzahVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("autoManageModelOnLowMemory");
        zzah zzahVar5 = new zzah();
        zzahVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzahVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("isNnApiEnabled");
        zzah zzahVar6 = new zzah();
        zzahVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzahVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("eventsCount");
        zzah zzahVar7 = new zzah();
        zzahVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzahVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("otherErrors");
        zzah zzahVar8 = new zzah();
        zzahVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzahVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("remoteConfigValueForAcceleration");
        zzah zzahVar9 = new zzah();
        zzahVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzahVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("isAccelerated");
        zzah zzahVar10 = new zzah();
        zzahVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzahVar10.zzb()).m84958a();
    }

    private zzdw() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzhn zzhnVar = (zzhn) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzhnVar.zzb());
        objectEncoderContext.add(zzc, zzhnVar.zza());
        objectEncoderContext.add(zzd, (Object) null);
        objectEncoderContext.add(zze, (Object) null);
        objectEncoderContext.add(zzf, (Object) null);
        objectEncoderContext.add(zzg, (Object) null);
        objectEncoderContext.add(zzh, (Object) null);
        objectEncoderContext.add(zzi, (Object) null);
        objectEncoderContext.add(zzj, (Object) null);
        objectEncoderContext.add(zzk, (Object) null);
    }
}
