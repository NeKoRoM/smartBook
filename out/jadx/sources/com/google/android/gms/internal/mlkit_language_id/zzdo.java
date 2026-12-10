package com.google.android.gms.internal.mlkit_language_id;

import com.applovin.sdk.AppLovinEventTypes;
import com.google.firebase.encoders.FieldDescriptor;
import com.google.firebase.encoders.ObjectEncoder;
import com.json.C14170v8;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
final class zzdo implements ObjectEncoder {
    static final zzdo zza = new zzdo();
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
        zzah zzahVar = new zzah();
        zzahVar.zza(1);
        zzb = builderM84954a.m84959b(zzahVar.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a2 = FieldDescriptor.m84954a("osBuild");
        zzah zzahVar2 = new zzah();
        zzahVar2.zza(2);
        zzc = builderM84954a2.m84959b(zzahVar2.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a3 = FieldDescriptor.m84954a("brand");
        zzah zzahVar3 = new zzah();
        zzahVar3.zza(3);
        zzd = builderM84954a3.m84959b(zzahVar3.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a4 = FieldDescriptor.m84954a(C14170v8.h.f104137G);
        zzah zzahVar4 = new zzah();
        zzahVar4.zza(4);
        zze = builderM84954a4.m84959b(zzahVar4.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a5 = FieldDescriptor.m84954a("hardware");
        zzah zzahVar5 = new zzah();
        zzahVar5.zza(5);
        zzf = builderM84954a5.m84959b(zzahVar5.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a6 = FieldDescriptor.m84954a(CommonUrlParts.MANUFACTURER);
        zzah zzahVar6 = new zzah();
        zzahVar6.zza(6);
        zzg = builderM84954a6.m84959b(zzahVar6.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a7 = FieldDescriptor.m84954a("model");
        zzah zzahVar7 = new zzah();
        zzahVar7.zza(7);
        zzh = builderM84954a7.m84959b(zzahVar7.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a8 = FieldDescriptor.m84954a(AppLovinEventTypes.USER_VIEWED_PRODUCT);
        zzah zzahVar8 = new zzah();
        zzahVar8.zza(8);
        zzi = builderM84954a8.m84959b(zzahVar8.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a9 = FieldDescriptor.m84954a("soc");
        zzah zzahVar9 = new zzah();
        zzahVar9.zza(9);
        zzj = builderM84954a9.m84959b(zzahVar9.zzb()).m84958a();
        FieldDescriptor.Builder builderM84954a10 = FieldDescriptor.m84954a("socMetaBuildId");
        zzah zzahVar10 = new zzah();
        zzahVar10.zza(10);
        zzk = builderM84954a10.m84959b(zzahVar10.zzb()).m84958a();
    }

    private zzdo() {
    }

    @Override // com.google.firebase.encoders.ObjectEncoder
    public final /* bridge */ /* synthetic */ void encode(Object obj, Object obj2) throws IOException {
        throw null;
    }
}
