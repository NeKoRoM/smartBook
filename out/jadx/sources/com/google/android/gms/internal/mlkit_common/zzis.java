package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzis implements ObjectEncoder {
    static final zzis zza = new zzis();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("inferenceCommonLogEvent");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        builderM84954a.m84959b(zzayVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("options");
        zzay zzayVar2 = new zzay();
        zzayVar2.zza(2);
        builderM84954a2.m84959b(zzayVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("identifyLanguageResult");
        zzay zzayVar3 = new zzay();
        zzayVar3.zza(3);
        builderM84954a3.m84959b(zzayVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a("identifyPossibleLanguagesResult");
        zzay zzayVar4 = new zzay();
        zzayVar4.zza(4);
        builderM84954a4.m84959b(zzayVar4.zzb()).m84958a();
    }

    private zzis() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
