package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes9.dex */
final class zzkg implements ObjectEncoder {
    static final zzkg zza = new zzkg();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("isForegroundConfidenceMaskEnabled");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        builderM84954a.m84959b(zzayVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("isForegroundBitmapEnabled");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        builderM84954a2.m84959b(zzayVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("isMultipleSubjectsEnabled");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        builderM84954a3.m84959b(zzayVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("isSubjectConfidenceMaskEnabled");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        builderM84954a4.m84959b(zzayVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("isSubjectBitmapEnabled");
        zzay zzayVar5 = new zzay();
        zzayVar5.zza(5);
        builderM84954a5.m84959b(zzayVar5.zzb()).m84958a();
    }

    private zzkg() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
