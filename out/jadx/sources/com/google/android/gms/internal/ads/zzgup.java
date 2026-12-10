package com.google.android.gms.internal.ads;

/* JADX INFO: loaded from: classes12.dex */
public final class zzgup extends zzgyx implements zzhaj {
    private static final zzgup zza;
    private static volatile zzhaq zzb;
    private String zzc = "";
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzgup zzgupVar = new zzgup();
        zza = zzgupVar;
        zzgyx.zzcb(zzgup.class, zzgupVar);
    }

    private zzgup() {
    }

    public static zzguo zza() {
        return (zzguo) zza.zzaZ();
    }

    static /* synthetic */ void zzf(zzgup zzgupVar, String str) {
        str.getClass();
        zzgupVar.zzc = str;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    protected final Object zzde(zzgyw zzgywVar, Object obj, Object obj2) {
        zzguq zzguqVar = null;
        switch (zzgywVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return zzgyx.zzbS(zza, "\u0000\u0004\u0000\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001Ȉ\u0002\f\u0003\u000b\u0004\f", new Object[]{"zzc", "zzd", "zze", "zzf"});
            case NEW_MUTABLE_INSTANCE:
                return new zzgup();
            case NEW_BUILDER:
                return new zzguo(zzguqVar);
            case GET_DEFAULT_INSTANCE:
                return zza;
            case GET_PARSER:
                zzhaq zzgysVar = zzb;
                if (zzgysVar == null) {
                    synchronized (zzgup.class) {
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
