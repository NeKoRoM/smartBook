package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
final class zzil implements ObjectEncoder {
    static final zzil zza = new zzil();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("options");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        zzb = builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("roughDownloadDurationMs");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("errorCode");
        zzbo zzboVar3 = new zzbo();
        zzboVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzboVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("exactDownloadDurationMs");
        zzbo zzboVar4 = new zzbo();
        zzboVar4.zza(4);
        zze = builderM84954a4.m84959b(zzboVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("downloadStatus");
        zzbo zzboVar5 = new zzbo();
        zzboVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzboVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("downloadFailureStatus");
        zzbo zzboVar6 = new zzbo();
        zzboVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzboVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("mddDownloadErrorCodes");
        zzbo zzboVar7 = new zzbo();
        zzboVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzboVar7.zzb()).m84958a();
    }

    private zzil() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzox zzoxVar = (zzox) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzoxVar.zzc());
        objectEncoderContext.add(zzc, zzoxVar.zze());
        objectEncoderContext.add(zzd, zzoxVar.zza());
        objectEncoderContext.add(zze, (Object) null);
        objectEncoderContext.add(zzf, zzoxVar.zzb());
        objectEncoderContext.add(zzg, zzoxVar.zzd());
        objectEncoderContext.add(zzh, (Object) null);
    }
}
