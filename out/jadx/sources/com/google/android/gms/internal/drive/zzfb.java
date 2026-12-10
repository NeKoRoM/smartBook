package com.google.android.gms.internal.drive;

/* JADX INFO: loaded from: classes12.dex */
public final class zzfb extends zzkk<zzfb, zza> implements zzls {
    private static volatile zzmb<zzfb> zzhk;
    private static final zzfb zzhp;
    private int zzhd;
    private byte zzhi = 2;
    private int zzhe = 1;
    private String zzhm = "";
    private long zzhn = -1;
    private long zzhg = -1;
    private int zzho = -1;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class zza extends zzkk.zza<zzfb, zza> implements zzls {
        private zza() {
            super(zzfb.zzhp);
        }

        /* synthetic */ zza(zzfc zzfcVar) {
            this();
        }

        public final zza zze(String str) {
            zzdb();
            ((zzfb) this.zzru).zzd(str);
            return this;
        }

        public final zza zzg(long j3) {
            zzdb();
            ((zzfb) this.zzru).zzf(j3);
            return this;
        }

        public final zza zzh(long j3) {
            zzdb();
            ((zzfb) this.zzru).zza(j3);
            return this;
        }

        public final zza zzm(int i3) {
            zzdb();
            ((zzfb) this.zzru).zzj(1);
            return this;
        }

        public final zza zzn(int i3) {
            zzdb();
            ((zzfb) this.zzru).zzl(i3);
            return this;
        }
    }

    static {
        zzfb zzfbVar = new zzfb();
        zzhp = zzfbVar;
        zzkk.zza((Class<zzfb>) zzfb.class, zzfbVar);
    }

    private zzfb() {
    }

    public static zzfb zza(byte[] bArr, zzjx zzjxVar) throws zzkq {
        return (zzfb) zzkk.zza(zzhp, bArr, zzjxVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zza(long j3) {
        this.zzhd |= 8;
        this.zzhg = j3;
    }

    public static zza zzan() {
        return zzhp.zzcw();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzd(String str) {
        str.getClass();
        this.zzhd |= 2;
        this.zzhm = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf(long j3) {
        this.zzhd |= 4;
        this.zzhn = j3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzj(int i3) {
        this.zzhd |= 1;
        this.zzhe = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzl(int i3) {
        this.zzhd |= 16;
        this.zzho = i3;
    }

    public final String getResourceId() {
        return this.zzhm;
    }

    public final int getResourceType() {
        return this.zzho;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [com.google.android.gms.internal.drive.zzkk$zzb, com.google.android.gms.internal.drive.zzmb<com.google.android.gms.internal.drive.zzfb>] */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    @Override // com.google.android.gms.internal.drive.zzkk
    protected final Object zza(int i3, Object obj, Object obj2) {
        ?? r3;
        zzfc zzfcVar = null;
        switch (zzfc.zzhl[i3 - 1]) {
            case 1:
                return new zzfb();
            case 2:
                return new zza(zzfcVar);
            case 3:
                return zzkk.zza(zzhp, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0004\u0001Ԅ\u0000\u0002Ԉ\u0001\u0003Ԑ\u0002\u0004Ԑ\u0003\u0005\u0004\u0004", new Object[]{"zzhd", "zzhe", "zzhm", "zzhn", "zzhg", "zzho"});
            case 4:
                return zzhp;
            case 5:
                zzmb<zzfb> zzmbVar = zzhk;
                Object obj3 = zzmbVar;
                if (zzmbVar == null) {
                    synchronized (zzfb.class) {
                        try {
                            zzmb<zzfb> zzmbVar2 = zzhk;
                            r3 = zzmbVar2;
                            if (zzmbVar2 == null) {
                                ?? zzbVar = new zzkk.zzb(zzhp);
                                zzhk = zzbVar;
                                r3 = zzbVar;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                    obj3 = r3;
                }
                return obj3;
            case 6:
                return Byte.valueOf(this.zzhi);
            case 7:
                this.zzhi = (byte) (obj != null ? 1 : 0);
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public final long zzal() {
        return this.zzhn;
    }

    public final long zzam() {
        return this.zzhg;
    }
}
