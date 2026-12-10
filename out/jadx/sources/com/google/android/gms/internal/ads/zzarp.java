package com.google.android.gms.internal.ads;

import com.json.mediationsdk.metadata.C13781a;

/* JADX INFO: loaded from: classes4.dex */
public final class zzarp extends zzgyx implements zzhaj {
    private static final zzarp zza;
    private static volatile zzhaq zzb;
    private int zzc;
    private long zze;
    private long zzi;
    private long zzj;
    private long zzl;
    private int zzp;
    private String zzd = "";
    private String zzf = "";
    private String zzg = "";
    private String zzh = "";
    private String zzk = "";
    private String zzm = "";
    private String zzn = "";
    private zzgzj zzo = zzgyx.zzbK();

    static {
        zzarp zzarpVar = new zzarp();
        zza = zzarpVar;
        zzgyx.zzcb(zzarp.class, zzarpVar);
    }

    private zzarp() {
    }

    public static zzarl zza() {
        return (zzarl) zza.zzaZ();
    }

    static /* synthetic */ void zzc(zzarp zzarpVar, String str) {
        str.getClass();
        zzarpVar.zzc |= 1;
        zzarpVar.zzd = str;
    }

    static /* synthetic */ void zzd(zzarp zzarpVar, String str) {
        zzarpVar.zzc |= 16;
        zzarpVar.zzh = str;
    }

    static /* synthetic */ void zzf(zzarp zzarpVar, String str) {
        zzarpVar.zzc |= 1024;
        zzarpVar.zzn = str;
    }

    static /* synthetic */ void zzg(zzarp zzarpVar, String str) {
        str.getClass();
        zzarpVar.zzc |= 8;
        zzarpVar.zzg = str;
    }

    static /* synthetic */ void zzh(zzarp zzarpVar, long j3) {
        zzarpVar.zzc |= 2;
        zzarpVar.zze = j3;
    }

    static /* synthetic */ void zzi(zzarp zzarpVar, String str) {
        str.getClass();
        zzarpVar.zzc |= 4;
        zzarpVar.zzf = str;
    }

    static /* synthetic */ void zzj(zzarp zzarpVar, int i3) {
        zzarpVar.zzp = i3 - 1;
        zzarpVar.zzc |= C13781a.f101803n;
    }

    @Override // com.google.android.gms.internal.ads.zzgyx
    protected final Object zzde(zzgyw zzgywVar, Object obj, Object obj2) {
        zzarq zzarqVar = null;
        switch (zzgywVar) {
            case GET_MEMOIZED_IS_INITIALIZED:
                return (byte) 1;
            case SET_MEMOIZED_IS_INITIALIZED:
                return null;
            case BUILD_MESSAGE_INFO:
                return zzgyx.zzbS(zza, "\u0004\r\u0000\u0001\u0001\r\r\u0000\u0001\u0000\u0001ဈ\u0000\u0002ဂ\u0001\u0003ဈ\u0002\u0004ဈ\u0003\u0005ဈ\u0004\u0006ဂ\u0005\u0007ဂ\u0006\bဈ\u0007\tဂ\b\nဈ\t\u000bဈ\n\f\u001b\r᠌\u000b", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo", zzarn.class, "zzp", zzaro.zza});
            case NEW_MUTABLE_INSTANCE:
                return new zzarp();
            case NEW_BUILDER:
                return new zzarl(zzarqVar);
            case GET_DEFAULT_INSTANCE:
                return zza;
            case GET_PARSER:
                zzhaq zzgysVar = zzb;
                if (zzgysVar == null) {
                    synchronized (zzarp.class) {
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
