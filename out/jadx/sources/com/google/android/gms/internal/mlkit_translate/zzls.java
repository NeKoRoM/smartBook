package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzls implements ObjectEncoder {
    static final zzls zza = new zzls();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("durationMs");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        zzb = builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("handledErrors");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("partiallyHandledErrors");
        zzbo zzboVar3 = new zzbo();
        zzboVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzboVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("unhandledErrors");
        zzbo zzboVar4 = new zzbo();
        zzboVar4.zza(4);
        zze = builderM84954a4.m84959b(zzboVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("httpResponseCode");
        zzbo zzboVar5 = new zzbo();
        zzboVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzboVar5.zzb()).m84958a();
    }

    private zzls() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzsk zzskVar = (zzsk) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzskVar.zze());
        objectEncoderContext.add(zzc, zzskVar.zza());
        objectEncoderContext.add(zzd, zzskVar.zzb());
        objectEncoderContext.add(zze, zzskVar.zzc());
        objectEncoderContext.add(zzf, zzskVar.zzd());
    }
}
