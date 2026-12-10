package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes.dex */
public final class zzhcn extends zzgyx implements zzhaj {
    private static final zzhcn zza;
    private static volatile zzhaq zzb;
    private int zzc;
    private int zzd;
    private long zze;
    private zzgxp zzf = zzgxp.zzb;

    static {
        zzhcn zzhcnVar = new zzhcn();
        zza = zzhcnVar;
        zzgyx.zzcb(zzhcn.class, zzhcnVar);
    }

    private zzhcn() {
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    protected final Object zzde(zzgyw zzgywVar, Object obj, Object obj2) {
        zzhfd zzhfdVar = null;
        switch (zzgywVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return zzgyx.zzbS(zza, "\u0001\u0003\u0000\u0001\u0001\u0003\u0003\u0000\u0000\u0000\u0001᠌\u0000\u0002ဂ\u0001\u0003ည\u0002", new Object[]{"zzc", "zzd", zzhcm.zza, "zze", "zzf"});
            case NEW_MUTABLE_INSTANCE:
                return new zzhcn();
            case NEW_BUILDER:
                return new zzhcl(zzhfdVar);
            case GET_DEFAULT_INSTANCE:
                return zza;
            case GET_PARSER:
                zzhaq zzgysVar = zzb;
                if (zzgysVar == null) {
                    synchronized (zzhcn.class) {
                        try {
                            zzgysVar = zzb;
                            if (zzgysVar == null) {
                                zzgysVar = new zzgys(zza);
                                zzb = zzgysVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                return zzgysVar;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
