package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.json.C14170v8;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
final class zzix implements ObjectEncoder {
    static final zzix zza = new zzix();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("status");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("options");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("model");
        zzbo zzboVar3 = new zzbo();
        zzboVar3.zza(3);
        builderM84954a3.m84959b(zzboVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("language");
        zzbo zzboVar4 = new zzbo();
        zzboVar4.zza(4);
        builderM84954a4.m84959b(zzboVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("segmentationRequest");
        zzbo zzboVar5 = new zzbo();
        zzboVar5.zza(5);
        builderM84954a5.m84959b(zzboVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("segmentationResult");
        zzbo zzboVar6 = new zzbo();
        zzboVar6.zza(6);
        builderM84954a6.m84959b(zzboVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("aggregatedSegmentations");
        zzbo zzboVar7 = new zzbo();
        zzboVar7.zza(7);
        builderM84954a7.m84959b(zzboVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("durationMs");
        zzbo zzboVar8 = new zzbo();
        zzboVar8.zza(8);
        builderM84954a8.m84959b(zzboVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("nativeSegmentationException");
        zzbo zzboVar9 = new zzbo();
        zzboVar9.zza(9);
        builderM84954a9.m84959b(zzboVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("downloadErrorCodes");
        zzbo zzboVar10 = new zzbo();
        zzboVar10.zza(10);
        builderM84954a10.m84959b(zzboVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a(C14170v8.i.f104218D);
        zzbo zzboVar11 = new zzbo();
        zzboVar11.zza(11);
        builderM84954a11.m84959b(zzboVar11.zzb()).m84958a();
    }

    private zzix() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
