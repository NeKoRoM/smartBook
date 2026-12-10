package com.google.android.gms.internal.mlkit_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import java.io.IOException;

/* JADX INFO: loaded from: classes6.dex */
final class zzhh implements ObjectEncoder {
    static final zzhh zza = new zzhh();

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("useRecognition");
        zzay zzayVar = new zzay();
        zzayVar.zza(1);
        builderM84954a.m84959b(zzayVar.zzb()).m84958a();
    }

    private zzhh() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
