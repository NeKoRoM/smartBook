package com.google.android.gms.internal.mlkit_language_id_common;

import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.google.firebase.encoders.ObjectEncoderContext;
import java.io.IOException;

/* JADX INFO: loaded from: classes11.dex */
final class zzfb implements ObjectEncoder {
    static final zzfb zza = new zzfb();
    private static final FieldDescriptor zzb;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("identifiedLanguage");
        zzai zzaiVar = new zzai();
        zzaiVar.zza(1);
        zzb = builderM84954a.m84959b(zzaiVar.zzb()).m84958a();
    }

    private zzfb() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        ((ObjectEncoderContext) obj2).add(zzb, ((zzja) obj).zza());
    }
}
