package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class zzgq implements ObjectEncoder {
    static final zzgq zza = new zzgq();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("options");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        zzb = builderM84954a.m84959b(zzayVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("roughDownloadDurationMs");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzayVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("errorCode");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzayVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("exactDownloadDurationMs");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        zze = builderM84954a4.m84959b(zzayVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("downloadStatus");
        zzay zzayVar5 = new zzay();
        zzayVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzayVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("downloadFailureStatus");
        zzay zzayVar6 = new zzay();
        zzayVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzayVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("mddDownloadErrorCodes");
        zzay zzayVar7 = new zzay();
        zzayVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzayVar7.zzb()).m84958a();
    }

    private zzgq() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zznc zzncVar = (zznc) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzncVar.zzc());
        objectEncoderContext.add(zzc, zzncVar.zzf());
        objectEncoderContext.add(zzd, zzncVar.zza());
        objectEncoderContext.add(zze, zzncVar.zze());
        objectEncoderContext.add(zzf, zzncVar.zzb());
        objectEncoderContext.add(zzg, zzncVar.zzd());
        objectEncoderContext.add(zzh, (Object) null);
    }
}
