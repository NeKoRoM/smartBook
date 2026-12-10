package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes12.dex */
final class zzfs implements ObjectEncoder {
    static final zzfs zza = new zzfs();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("initialImageUriCount");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        builderM84954a.m84959b(zzayVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("defaultCaptureMode");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        builderM84954a2.m84959b(zzayVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("flashModeChangeAllowed");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        builderM84954a3.m84959b(zzayVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("galleryImportAllowed");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        builderM84954a4.m84959b(zzayVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("multiPageAllowed");
        zzay zzayVar5 = new zzay();
        zzayVar5.zza(5);
        builderM84954a5.m84959b(zzayVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("filterAllowed");
        zzay zzayVar6 = new zzay();
        zzayVar6.zza(6);
        builderM84954a6.m84959b(zzayVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("targetResolutionWidth");
        zzay zzayVar7 = new zzay();
        zzayVar7.zza(7);
        builderM84954a7.m84959b(zzayVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("targetResolutionHeight");
        zzay zzayVar8 = new zzay();
        zzayVar8.zza(8);
        builderM84954a8.m84959b(zzayVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("resultFormats");
        zzay zzayVar9 = new zzay();
        zzayVar9.zza(9);
        builderM84954a9.m84959b(zzayVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("pageEditListenerSet");
        zzay zzayVar10 = new zzay();
        zzayVar10.zza(10);
        builderM84954a10.m84959b(zzayVar10.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a11 = FieldDescriptor.m84954a("shadowRemovalAllowed");
        zzay zzayVar11 = new zzay();
        zzayVar11.zza(11);
        builderM84954a11.m84959b(zzayVar11.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a12 = FieldDescriptor.m84954a("stainRemovalAllowed");
        zzay zzayVar12 = new zzay();
        zzayVar12.zza(12);
        builderM84954a12.m84959b(zzayVar12.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a13 = FieldDescriptor.m84954a("enableAllNewFeaturesByDefault");
        zzay zzayVar13 = new zzay();
        zzayVar13.zza(13);
        builderM84954a13.m84959b(zzayVar13.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a14 = FieldDescriptor.m84954a("pageLimitMax");
        zzay zzayVar14 = new zzay();
        zzayVar14.zza(14);
        builderM84954a14.m84959b(zzayVar14.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a15 = FieldDescriptor.m84954a("enableGalleryImportAutoTransform");
        zzay zzayVar15 = new zzay();
        zzayVar15.zza(15);
        builderM84954a15.m84959b(zzayVar15.zzb()).m84958a();
    }

    private zzfs() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
