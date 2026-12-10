package com.google.android.gms.internal.ads;

import com.json.mediationsdk.metadata.C13781a;
import okhttp3.internal.http2.Http2;
import okio.Segment;

/* JADX INFO: loaded from: classes5.dex */
public final class zzasx extends zzgyx implements zzhaj {
    private static final zzasx zza;
    private static volatile zzhaq zzb;
    private int zzc;
    private long zzw;
    private long zzx;
    private long zzd = -1;
    private long zze = -1;
    private long zzf = -1;
    private long zzg = -1;
    private long zzh = -1;
    private long zzi = -1;
    private int zzj = 1000;
    private long zzk = -1;
    private long zzl = -1;
    private long zzm = -1;
    private int zzn = 1000;
    private long zzo = -1;
    private long zzp = -1;
    private long zzu = -1;
    private long zzv = -1;
    private long zzy = -1;
    private long zzz = -1;
    private long zzA = -1;
    private long zzB = -1;

    static {
        zzasx zzasxVar = new zzasx();
        zza = zzasxVar;
        zzgyx.zzcb(zzasx.class, zzasxVar);
    }

    private zzasx() {
    }

    public static zzasw zza() {
        return (zzasw) zza.zzaZ();
    }

    static /* synthetic */ void zzc(zzasx zzasxVar) {
        zzasxVar.zzc &= -9;
        zzasxVar.zzg = -1L;
    }

    static /* synthetic */ void zzd(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 8;
        zzasxVar.zzg = j3;
    }

    static /* synthetic */ void zzf(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 32;
        zzasxVar.zzi = j3;
    }

    static /* synthetic */ void zzg(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 4096;
        zzasxVar.zzp = j3;
    }

    static /* synthetic */ void zzh(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 512;
        zzasxVar.zzm = j3;
    }

    static /* synthetic */ void zzi(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= C13781a.f101803n;
        zzasxVar.zzo = j3;
    }

    static /* synthetic */ void zzj(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 4;
        zzasxVar.zzf = j3;
    }

    static /* synthetic */ void zzk(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 16;
        zzasxVar.zzh = j3;
    }

    static /* synthetic */ void zzl(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 128;
        zzasxVar.zzk = j3;
    }

    static /* synthetic */ void zzm(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 131072;
        zzasxVar.zzy = j3;
    }

    static /* synthetic */ void zzn(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 1;
        zzasxVar.zzd = j3;
    }

    static /* synthetic */ void zzo(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 262144;
        zzasxVar.zzz = j3;
    }

    static /* synthetic */ void zzp(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 2;
        zzasxVar.zze = j3;
    }

    static /* synthetic */ void zzq(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 256;
        zzasxVar.zzl = j3;
    }

    static /* synthetic */ void zzr(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 32768;
        zzasxVar.zzw = j3;
    }

    static /* synthetic */ void zzs(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= 65536;
        zzasxVar.zzx = j3;
    }

    static /* synthetic */ void zzt(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= Segment.SIZE;
        zzasxVar.zzu = j3;
    }

    static /* synthetic */ void zzu(zzasx zzasxVar, long j3) {
        zzasxVar.zzc |= Http2.INITIAL_MAX_FRAME_SIZE;
        zzasxVar.zzv = j3;
    }

    static /* synthetic */ void zzv(zzasx zzasxVar, int i3) {
        zzasxVar.zzn = i3 - 1;
        zzasxVar.zzc |= 1024;
    }

    static /* synthetic */ void zzw(zzasx zzasxVar, int i3) {
        zzasxVar.zzj = i3 - 1;
        zzasxVar.zzc |= 64;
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
                zzgzd zzgzdVar = zzatg.zza;
                return zzgyx.zzbS(zza, "\u0001\u0015\u0000\u0001\u0001\u0015\u0015\u0000\u0000\u0000\u0001ဂ\u0000\u0002ဂ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005ဂ\u0004\u0006ဂ\u0005\u0007᠌\u0006\bဂ\u0007\tဂ\b\nဂ\t\u000b᠌\n\fဂ\u000b\rဂ\f\u000eဂ\r\u000fဂ\u000e\u0010ဂ\u000f\u0011ဂ\u0010\u0012ဂ\u0011\u0013ဂ\u0012\u0014ဂ\u0013\u0015ဂ\u0014", new Object[]{"zzc", "zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", zzgzdVar, "zzk", "zzl", "zzm", "zzn", zzgzdVar, "zzo", "zzp", "zzu", "zzv", "zzw", "zzx", "zzy", "zzz", "zzA", "zzB"});
            case NEW_MUTABLE_INSTANCE:
                return new zzasx();
            case NEW_BUILDER:
                return new zzasw(zzatqVar);
            case GET_DEFAULT_INSTANCE:
                return zza;
            case GET_PARSER:
                zzhaq zzgysVar = zzb;
                if (zzgysVar == null) {
                    synchronized (zzasx.class) {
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
