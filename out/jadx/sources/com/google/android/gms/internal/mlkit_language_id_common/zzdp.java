package com.google.android.gms.internal.mlkit_language_id_common;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.json.C14170v8;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
final class zzdp implements ObjectEncoder {
    static final zzdp zza = new zzdp();
    private static final FieldDescriptor zzb;
    private static final FieldDescriptor zzc;
    private static final FieldDescriptor zzd;
    private static final FieldDescriptor zze;
    private static final FieldDescriptor zzf;
    private static final FieldDescriptor zzg;
    private static final FieldDescriptor zzh;
    private static final FieldDescriptor zzi;
    private static final FieldDescriptor zzj;
    private static final FieldDescriptor zzk;

    static {
        FieldDescriptor.Builder builderM84954a = FieldDescriptor.m84954a("sdkVersion");
        zzai zzaiVar = new zzai();
        zzaiVar.zza(1);
        zzb = builderM84954a.m84959b(zzaiVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("osBuild");
        zzai zzaiVar2 = new zzai();
        zzaiVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzaiVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("brand");
        zzai zzaiVar3 = new zzai();
        zzaiVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzaiVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a(C14170v8.h.f104137G);
        zzai zzaiVar4 = new zzai();
        zzaiVar4.zza(4);
        zze = builderM84954a4.m84959b(zzaiVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("hardware");
        zzai zzaiVar5 = new zzai();
        zzaiVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzaiVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a(CommonUrlParts.MANUFACTURER);
        zzai zzaiVar6 = new zzai();
        zzaiVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzaiVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("model");
        zzai zzaiVar7 = new zzai();
        zzaiVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzaiVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a(AppLovinEventTypes.USER_VIEWED_PRODUCT);
        zzai zzaiVar8 = new zzai();
        zzaiVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzaiVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("soc");
        zzai zzaiVar9 = new zzai();
        zzaiVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzaiVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("socMetaBuildId");
        zzai zzaiVar10 = new zzai();
        zzaiVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzaiVar10.zzb()).m84958a();
    }

    private zzdp() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
