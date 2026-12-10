package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.json.C14170v8;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class zzlq implements ObjectEncoder {
    static final zzlq zza = new zzlq();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("stageId");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a(C14170v8.h.f104137G);
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
    }

    private zzlq() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
