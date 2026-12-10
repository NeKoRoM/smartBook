package com.google.android.gms.internal.mlkit_translate;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzfe implements ObjectEncoder {
    static final zzfe zza = new zzfe();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("errorCode");
        zzbo zzboVar = new zzbo();
        zzboVar.zza(1);
        builderM84954a.m84959b(zzboVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("imageInfo");
        zzbo zzboVar2 = new zzbo();
        zzboVar2.zza(2);
        builderM84954a2.m84959b(zzboVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("isColdCall");
        zzbo zzboVar3 = new zzbo();
        zzboVar3.zza(3);
        builderM84954a3.m84959b(zzboVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("options");
        zzbo zzboVar4 = new zzbo();
        zzboVar4.zza(4);
        builderM84954a4.m84959b(zzboVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("documentPresenceConfidence");
        zzbo zzboVar5 = new zzbo();
        zzboVar5.zza(5);
        builderM84954a5.m84959b(zzboVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a("documentCornerConfidence");
        zzbo zzboVar6 = new zzbo();
        zzboVar6.zza(6);
        builderM84954a6.m84959b(zzboVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("documentRotationSuggestionDegrees");
        zzbo zzboVar7 = new zzbo();
        zzboVar7.zza(7);
        builderM84954a7.m84959b(zzboVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a("documentRotationSuggestionConfidence");
        zzbo zzboVar8 = new zzbo();
        zzboVar8.zza(8);
        builderM84954a8.m84959b(zzboVar8.zzb()).m84958a();
    }

    private zzfe() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
