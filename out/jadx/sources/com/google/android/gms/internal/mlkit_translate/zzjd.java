package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class zzjd implements ObjectEncoder {
    static final zzjd zza = new zzjd();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("totalStrokeCount");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("totalPointCount");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("addedStrokeCount");
        zzbo zzboVar3 = new zzbo();
        zzboVar3.zza(3);
        builderM84954a3.m84959b(zzboVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("addedPointCount");
        zzbo zzboVar4 = new zzbo();
        zzboVar4.zza(4);
        builderM84954a4.m84959b(zzboVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("removedStrokeCount");
        zzbo zzboVar5 = new zzbo();
        zzboVar5.zza(5);
        builderM84954a5.m84959b(zzboVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("removedPointCount");
        zzbo zzboVar6 = new zzbo();
        zzboVar6.zza(6);
        builderM84954a6.m84959b(zzboVar6.zzb()).m84958a();
    }

    private zzjd() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
