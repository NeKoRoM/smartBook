package com.google.android.gms.internal.mlkit_language_id;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
final class zzen implements ObjectEncoder {
    static final zzen zza = new zzen();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("inferenceCommonLogEvent");
        zzah zzahVar = new zzah();
        zzahVar.zza(1);
        zzb = builderM84954a.m84959b(zzahVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("options");
        zzah zzahVar2 = new zzah();
        zzahVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzahVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("detectedBarcodeFormats");
        zzah zzahVar3 = new zzah();
        zzahVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzahVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("detectedBarcodeValueTypes");
        zzah zzahVar4 = new zzah();
        zzahVar4.zza(4);
        zze = builderM84954a4.m84959b(zzahVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("imageInfo");
        zzah zzahVar5 = new zzah();
        zzahVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzahVar5.zzb()).m84958a();
    }

    private zzen() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
