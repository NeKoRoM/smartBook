package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
final class zzhn implements ObjectEncoder {
    static final zzhn zza = new zzhn();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("initialImageUriCount");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("defaultCaptureMode");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("flashModeChangeAllowed");
        zzbo zzboVar3 = new zzbo();
        zzboVar3.zza(3);
        builderM84954a3.m84959b(zzboVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("galleryImportAllowed");
        zzbo zzboVar4 = new zzbo();
        zzboVar4.zza(4);
        builderM84954a4.m84959b(zzboVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("multiPageAllowed");
        zzbo zzboVar5 = new zzbo();
        zzboVar5.zza(5);
        builderM84954a5.m84959b(zzboVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("filterAllowed");
        zzbo zzboVar6 = new zzbo();
        zzboVar6.zza(6);
        builderM84954a6.m84959b(zzboVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("targetResolutionWidth");
        zzbo zzboVar7 = new zzbo();
        zzboVar7.zza(7);
        builderM84954a7.m84959b(zzboVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("targetResolutionHeight");
        zzbo zzboVar8 = new zzbo();
        zzboVar8.zza(8);
        builderM84954a8.m84959b(zzboVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("resultFormats");
        zzbo zzboVar9 = new zzbo();
        zzboVar9.zza(9);
        builderM84954a9.m84959b(zzboVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("pageEditListenerSet");
        zzbo zzboVar10 = new zzbo();
        zzboVar10.zza(10);
        builderM84954a10.m84959b(zzboVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a("shadowRemovalAllowed");
        zzbo zzboVar11 = new zzbo();
        zzboVar11.zza(11);
        builderM84954a11.m84959b(zzboVar11.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a12 = FieldDescriptor.m84954a("stainRemovalAllowed");
        zzbo zzboVar12 = new zzbo();
        zzboVar12.zza(12);
        builderM84954a12.m84959b(zzboVar12.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a13 = FieldDescriptor.m84954a("enableAllNewFeaturesByDefault");
        zzbo zzboVar13 = new zzbo();
        zzboVar13.zza(13);
        builderM84954a13.m84959b(zzboVar13.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a14 = FieldDescriptor.m84954a("pageLimitMax");
        zzbo zzboVar14 = new zzbo();
        zzboVar14.zza(14);
        builderM84954a14.m84959b(zzboVar14.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a15 = FieldDescriptor.m84954a("enableGalleryImportAutoTransform");
        zzbo zzboVar15 = new zzbo();
        zzboVar15.zza(15);
        builderM84954a15.m84959b(zzboVar15.zzb()).m84958a();
    }

    private zzhn() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
