package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes10.dex */
public final class zzgua extends zzgyx implements zzhaj {
    private static final zzgua zza;
    private static volatile zzhaq zzb;
    private String zzc = "";
    private zzgxp zzd = zzgxp.zzb;
    private int zze;

    static {
        zzgua zzguaVar = new zzgua();
        zza = zzguaVar;
        zzgyx.zzcb(zzgua.class, zzguaVar);
    }

    private zzgua() {
    }

    public static zzgtx zza() {
        return (zzgtx) zza.zzaZ();
    }

    public static zzgua zzd() {
        return zza;
    }

    static /* synthetic */ void zzi(zzgua zzguaVar, String str) {
        str.getClass();
        zzguaVar.zzc = str;
    }

    static /* synthetic */ void zzj(zzgua zzguaVar, zzgxp zzgxpVar) {
        zzgxpVar.getClass();
        zzguaVar.zzd = zzgxpVar;
    }

    public final zzgty zzb() {
        zzgty zzgtyVar;
        int i3 = this.zze;
        if (i3 == 0) {
            zzgtyVar = zzgty.UNKNOWN_KEYMATERIAL;
        } else if (i3 == 1) {
            zzgtyVar = zzgty.SYMMETRIC;
        } else if (i3 == 2) {
            zzgtyVar = zzgty.ASYMMETRIC_PRIVATE;
        } else if (i3 != 3) {
            zzgtyVar = i3 != 4 ? null : zzgty.REMOTE;
        } else {
            zzgtyVar = zzgty.ASYMMETRIC_PUBLIC;
        }
        return zzgtyVar == null ? zzgty.UNRECOGNIZED : zzgtyVar;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    protected final Object zzde(zzgyw zzgywVar, Object obj, Object obj2) {
        zzgtz zzgtzVar = null;
        switch (zzgywVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return zzgyx.zzbS(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzc", "zzd", "zze"});
            case NEW_MUTABLE_INSTANCE:
                return new zzgua();
            case NEW_BUILDER:
                return new zzgtx(zzgtzVar);
            case GET_DEFAULT_INSTANCE:
                return zza;
            case GET_PARSER:
                zzhaq zzgysVar = zzb;
                if (zzgysVar == null) {
                    synchronized (zzgua.class) {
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

    public final zzgxp zzf() {
        return this.zzd;
    }

    public final String zzg() {
        return this.zzc;
    }
}
