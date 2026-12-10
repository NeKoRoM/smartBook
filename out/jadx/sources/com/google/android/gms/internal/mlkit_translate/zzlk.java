package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
final class zzlk implements ObjectEncoder {
    static final zzlk zza = new zzlk();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("languageOption");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(3);
        builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("isUsingLegacyApi");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(4);
        builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("sdkVersion");
        zzbo zzboVar3 = new zzbo();
        zzboVar3.zza(5);
        builderM84954a3.m84959b(zzboVar3.zzb()).m84958a();
    }

    private zzlk() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
