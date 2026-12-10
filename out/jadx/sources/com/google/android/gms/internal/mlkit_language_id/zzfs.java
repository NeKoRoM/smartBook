package com.google.android.gms.internal.mlkit_language_id;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes14.dex */
final class zzfs implements ObjectEncoder {
    static final zzfs zza = new zzfs();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("languageOption");
        zzah zzahVar = new zzah();
        zzahVar.zza(3);
        zzb = builderM84954a.m84959b(zzahVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("isUsingLegacyApi");
        zzah zzahVar2 = new zzah();
        zzahVar2.zza(4);
        zzc = builderM84954a2.m84959b(zzahVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("sdkVersion");
        zzah zzahVar3 = new zzah();
        zzahVar3.zza(5);
        zzd = builderM84954a3.m84959b(zzahVar3.zzb()).m84958a();
    }

    private zzfs() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
