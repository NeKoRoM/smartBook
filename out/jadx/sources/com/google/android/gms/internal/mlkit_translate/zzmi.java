package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes13.dex */
final class zzmi implements ObjectEncoder {
    static final zzmi zza = new zzmi();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("sourceLanguage");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        zzb = builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("targetLanguage");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
    }

    private zzmi() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        zzte zzteVar = (zzte) obj;
        ObjectEncoderContext objectEncoderContext = (ObjectEncoderContext) obj2;
        objectEncoderContext.add(zzb, zzteVar.zza());
        objectEncoderContext.add(zzc, zzteVar.zzb());
    }
}
