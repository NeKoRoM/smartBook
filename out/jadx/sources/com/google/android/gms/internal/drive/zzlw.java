package com.google.android.gms.internal.drive;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
final class zzlw<T> implements zzmf<T> {
    private final zzlq zzuh;
    private final boolean zzui;
    private final zzmx<?, ?> zzur;
    private final zzjy<?> zzus;

    private zzlw(zzmx<?, ?> zzmxVar, zzjy<?> zzjyVar, zzlq zzlqVar) {
        this.zzur = zzmxVar;
        this.zzui = zzjyVar.zze(zzlqVar);
        this.zzus = zzjyVar;
        this.zzuh = zzlqVar;
    }

    static <T> zzlw<T> zza(zzmx<?, ?> zzmxVar, zzjy<?> zzjyVar, zzlq zzlqVar) {
        return new zzlw<>(zzmxVar, zzjyVar, zzlqVar);
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final boolean equals(T t2, T t3) {
        if (!this.zzur.zzr(t2).equals(this.zzur.zzr(t3))) {
            return false;
        }
        if (this.zzui) {
            return this.zzus.zzb(t2).equals(this.zzus.zzb(t3));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final int hashCode(T t2) {
        int iHashCode = this.zzur.zzr(t2).hashCode();
        return this.zzui ? (iHashCode * 53) + this.zzus.zzb(t2).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final T newInstance() {
        return (T) this.zzuh.zzcz().zzde();
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final void zza(T t2, zzns zznsVar) throws IOException {
        for (T t3 : this.zzus.zzb(t2)) {
            zzkd zzkdVar = (zzkd) t3.getKey();
            if (zzkdVar.zzcr() != zznr.MESSAGE || zzkdVar.zzcs() || zzkdVar.zzct()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (t3 instanceof zzkv) {
                zznsVar.zza(zzkdVar.zzcp(), (Object) ((zzkv) t3).zzdq().zzbl());
            } else {
                zznsVar.zza(zzkdVar.zzcp(), t3.getValue());
            }
        }
        zzmx<?, ?> zzmxVar = this.zzur;
        zzmxVar.zzc(zzmxVar.zzr(t2), zznsVar);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099 A[EDGE_INSN: B:56:0x0099->B:34:0x0099 BREAK  A[LOOP:1: B:18:0x0053->B:61:0x0053], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.drive.zzmf
    public final void zza(T t2, byte[] bArr, int i3, int i4, zziz zzizVar) throws IOException {
        zzkk zzkkVar = (zzkk) t2;
        zzmy zzmyVarZzfb = zzkkVar.zzrq;
        if (zzmyVarZzfb == zzmy.zzfa()) {
            zzmyVarZzfb = zzmy.zzfb();
            zzkkVar.zzrq = zzmyVarZzfb;
        }
        ((zzkk.zzc) t2).zzdg();
        zzkk.zzd zzdVar = null;
        while (i3 < i4) {
            int iZza = zziy.zza(bArr, i3, zzizVar);
            int i5 = zzizVar.zznk;
            if (i5 == 11) {
                int i6 = 0;
                zzjc zzjcVar = null;
                while (iZza < i4) {
                    iZza = zziy.zza(bArr, iZza, zzizVar);
                    int i7 = zzizVar.zznk;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 == 2) {
                        if (i9 != 0) {
                            if (i7 != 12) {
                                break;
                                break;
                            }
                            iZza = zziy.zza(i7, bArr, iZza, i4, zzizVar);
                        } else {
                            iZza = zziy.zza(bArr, iZza, zzizVar);
                            i6 = zzizVar.zznk;
                            zzdVar = (zzkk.zzd) this.zzus.zza(zzizVar.zznn, this.zzuh, i6);
                        }
                    } else {
                        if (i8 == 3) {
                            if (zzdVar != null) {
                                zzmd.zzej();
                                throw new NoSuchMethodError();
                            }
                            if (i9 == 2) {
                                iZza = zziy.zze(bArr, iZza, zzizVar);
                                zzjcVar = (zzjc) zzizVar.zznm;
                            }
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            iZza = zziy.zza(i7, bArr, iZza, i4, zzizVar);
                        }
                    }
                }
                if (zzjcVar != null) {
                    zzmyVarZzfb.zzb((i6 << 3) | 2, zzjcVar);
                }
                i3 = iZza;
            } else if ((i5 & 7) == 2) {
                zzdVar = (zzkk.zzd) this.zzus.zza(zzizVar.zznn, this.zzuh, i5 >>> 3);
                if (zzdVar != null) {
                    zzmd.zzej();
                    throw new NoSuchMethodError();
                }
                i3 = zziy.zza(i5, bArr, iZza, i4, zzmyVarZzfb, zzizVar);
            } else {
                i3 = zziy.zza(i5, bArr, iZza, i4, zzizVar);
            }
        }
        if (i3 != i4) {
            throw zzkq.zzdm();
        }
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final void zzc(T t2, T t3) {
        zzmh.zza(this.zzur, t2, t3);
        if (this.zzui) {
            zzmh.zza(this.zzus, t2, t3);
        }
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final void zzd(T t2) {
        this.zzur.zzd(t2);
        this.zzus.zzd(t2);
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final int zzn(T t2) {
        zzmx<?, ?> zzmxVar = this.zzur;
        int iZzs = zzmxVar.zzs(zzmxVar.zzr(t2));
        return this.zzui ? iZzs + this.zzus.zzb(t2).zzco() : iZzs;
    }

    @Override // com.google.android.gms.internal.drive.zzmf
    public final boolean zzp(T t2) {
        return this.zzus.zzb(t2).isInitialized();
    }
}
