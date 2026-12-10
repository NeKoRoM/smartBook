package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes6.dex */
public final class zzatp extends zzgyx implements zzhaj {
    private static final zzatp zza;
    private static volatile zzhaq zzb;
    private int zzc;
    private zzgzj zzd = zzgyx.zzbK();
    private zzgxp zze = zzgxp.zzb;
    private int zzf = 1;
    private int zzg = 1;

    static {
        zzatp zzatpVar = new zzatp();
        zza = zzatpVar;
        zzgyx.zzcb(zzatp.class, zzatpVar);
    }

    private zzatp() {
    }

    public static zzato zza() {
        return (zzato) zza.zzaZ();
    }

    static /* synthetic */ void zzc(zzatp zzatpVar, zzgxp zzgxpVar) {
        zzgzj zzgzjVar = zzatpVar.zzd;
        if (!zzgzjVar.zzc()) {
            zzatpVar.zzd = zzgyx.zzbL(zzgzjVar);
        }
        zzatpVar.zzd.add(zzgxpVar);
    }

    static /* synthetic */ void zzd(zzatp zzatpVar, zzgxp zzgxpVar) {
        zzatpVar.zzc |= 1;
        zzatpVar.zze = zzgxpVar;
    }

    static /* synthetic */ void zzf(zzatp zzatpVar, int i3) {
        zzatpVar.zzg = i3 - 1;
        zzatpVar.zzc |= 4;
    }

    static /* synthetic */ void zzg(zzatp zzatpVar, int i3) {
        zzatpVar.zzf = 4;
        zzatpVar.zzc |= 2;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    protected final Object zzde(zzgyw zzgywVar, Object obj, Object obj2) {
        zzatq zzatqVar = null;
        switch (zzgywVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return zzgyx.zzbS(zza, "\u0001\u0004\u0000\u0001\u0001\u0004\u0004\u0000\u0001\u0000\u0001\u001c\u0002ည\u0000\u0003᠌\u0001\u0004᠌\u0002", new Object[]{"zzc", "zzd", "zze", "zzf", zzatj.zza, "zzg", zzatf.zza});
            case NEW_MUTABLE_INSTANCE:
                return new zzatp();
            case NEW_BUILDER:
                return new zzato(zzatqVar);
            case GET_DEFAULT_INSTANCE:
                return zza;
            case GET_PARSER:
                zzhaq zzgysVar = zzb;
                if (zzgysVar == null) {
                    synchronized (zzatp.class) {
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
