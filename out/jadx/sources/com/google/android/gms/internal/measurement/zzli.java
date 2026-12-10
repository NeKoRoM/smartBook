package com.google.android.gms.internal.measurement;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class zzli<T> implements zzlu<T> {
    private final zzlc zza;
    private final zzmk<?, ?> zzb;
    private final boolean zzc;
    private final zzji<?> zzd;

    private zzli(zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzlc zzlcVar) {
        this.zzb = zzmkVar;
        this.zzc = zzjiVar.zza(zzlcVar);
        this.zzd = zzjiVar;
        this.zza = zzlcVar;
    }

    static <T> zzli<T> zza(zzmk<?, ?> zzmkVar, zzji<?> zzjiVar, zzlc zzlcVar) {
        return new zzli<>(zzmkVar, zzjiVar, zzlcVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zza(T t2) {
        zzmk<?, ?> zzmkVar = this.zzb;
        int iZzb = zzmkVar.zzb(zzmkVar.zzd(t2));
        return this.zzc ? iZzb + this.zzd.zza(t2).zza() : iZzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final T zza() {
        zzlc zzlcVar = this.zza;
        return zzlcVar instanceof zzjt ? (T) ((zzjt) zzlcVar).zzce() : (T) zzlcVar.zzci().zzaj();
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:54:? A[LOOP:0: B:46:0x000c->B:54:?, LOOP_END, SYNTHETIC] */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t2, zzlr zzlrVar, zzjg zzjgVar) throws IOException {
        boolean zZzt;
        zzmk<?, ?> zzmkVar = this.zzb;
        zzji<?> zzjiVar = this.zzd;
        Object objZzc = zzmkVar.zzc(t2);
        zzjm<T> zzjmVarZzb = zzjiVar.zzb(t2);
        while (zzlrVar.zzc() != Integer.MAX_VALUE) {
            try {
                int iZzd = zzlrVar.zzd();
                int iZzj = 0;
                if (iZzd != 11) {
                    if ((iZzd & 7) == 2) {
                        Object objZza = zzjiVar.zza(zzjgVar, this.zza, iZzd >>> 3);
                        if (objZza != null) {
                            zzjiVar.zza(zzlrVar, objZza, zzjgVar, zzjmVarZzb);
                        } else {
                            zZzt = zzmkVar.zza(objZzc, zzlrVar, 0);
                        }
                    } else {
                        zZzt = zzlrVar.zzt();
                    }
                    if (!zZzt) {
                        zzmkVar.zzb(t2, objZzc);
                        return;
                    }
                } else {
                    Object objZza2 = null;
                    zzik zzikVarZzp = null;
                    while (zzlrVar.zzc() != Integer.MAX_VALUE) {
                        int iZzd2 = zzlrVar.zzd();
                        if (iZzd2 == 16) {
                            iZzj = zzlrVar.zzj();
                            objZza2 = zzjiVar.zza(zzjgVar, this.zza, iZzj);
                        } else if (iZzd2 == 26) {
                            if (objZza2 != null) {
                                zzjiVar.zza(zzlrVar, objZza2, zzjgVar, zzjmVarZzb);
                            } else {
                                zzikVarZzp = zzlrVar.zzp();
                            }
                        } else if (!zzlrVar.zzt()) {
                            break;
                        }
                    }
                    if (zzlrVar.zzd() != 12) {
                        throw zzkb.zzb();
                    }
                    if (zzikVarZzp != null) {
                        if (objZza2 != null) {
                            zzjiVar.zza(zzikVarZzp, objZza2, zzjgVar, zzjmVarZzb);
                        } else {
                            zzmkVar.zza(objZzc, iZzj, zzikVarZzp);
                        }
                    }
                }
                zZzt = true;
                if (!zZzt) {
                    zzmkVar.zzb(t2, objZzc);
                    return;
                }
            } catch (Throwable th) {
                zzmkVar.zzb(t2, objZzc);
                throw th;
            }
        }
        zzmkVar.zzb(t2, objZzc);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t2, zznb zznbVar) throws IOException {
        Iterator itZzd = this.zzd.zza(t2).zzd();
        while (itZzd.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzd.next();
            zzjo zzjoVar = (zzjo) entry.getKey();
            if (zzjoVar.zzc() != zzmz.MESSAGE || zzjoVar.zze() || zzjoVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzkf) {
                zznbVar.zza(zzjoVar.zza(), (Object) ((zzkf) entry).zza().zzb());
            } else {
                zznbVar.zza(zzjoVar.zza(), entry.getValue());
            }
        }
        zzmk<?, ?> zzmkVar = this.zzb;
        zzmkVar.zza(zzmkVar.zzd(t2), zznbVar);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t2, T t3) {
        zzlw.zza(this.zzb, t2, t3);
        if (this.zzc) {
            zzlw.zza(this.zzd, t2, t3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0094  */
    /* JADX WARN: Code duplicated, block: B:56:0x0099 A[EDGE_INSN: B:56:0x0099->B:34:0x0099 BREAK  A[LOOP:1: B:18:0x0053->B:61:0x0053], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zza(T t2, byte[] bArr, int i3, int i4, zzij zzijVar) throws IOException {
        zzjt zzjtVar = (zzjt) t2;
        zzmj zzmjVarZzd = zzjtVar.zzb;
        if (zzmjVarZzd == zzmj.zzc()) {
            zzmjVarZzd = zzmj.zzd();
            zzjtVar.zzb = zzmjVarZzd;
        }
        ((zzjt.zzd) t2).zza();
        zzjt.zzf zzfVar = null;
        while (i3 < i4) {
            int iZzc = zzig.zzc(bArr, i3, zzijVar);
            int i5 = zzijVar.zza;
            if (i5 == 11) {
                int i6 = 0;
                zzik zzikVar = null;
                while (iZzc < i4) {
                    iZzc = zzig.zzc(bArr, iZzc, zzijVar);
                    int i7 = zzijVar.zza;
                    int i8 = i7 >>> 3;
                    int i9 = i7 & 7;
                    if (i8 == 2) {
                        if (i9 != 0) {
                            if (i7 != 12) {
                                break;
                                break;
                            }
                            iZzc = zzig.zza(i7, bArr, iZzc, i4, zzijVar);
                        } else {
                            iZzc = zzig.zzc(bArr, iZzc, zzijVar);
                            i6 = zzijVar.zza;
                            zzfVar = (zzjt.zzf) this.zzd.zza(zzijVar.zzd, this.zza, i6);
                        }
                    } else {
                        if (i8 == 3) {
                            if (zzfVar != null) {
                                zzlq.zza();
                                throw new NoSuchMethodError();
                            }
                            if (i9 == 2) {
                                iZzc = zzig.zza(bArr, iZzc, zzijVar);
                                zzikVar = (zzik) zzijVar.zzc;
                            }
                        }
                        if (i7 != 12) {
                            break;
                        } else {
                            iZzc = zzig.zza(i7, bArr, iZzc, i4, zzijVar);
                        }
                    }
                }
                if (zzikVar != null) {
                    zzmjVarZzd.zza((i6 << 3) | 2, zzikVar);
                }
                i3 = iZzc;
            } else if ((i5 & 7) == 2) {
                zzfVar = (zzjt.zzf) this.zzd.zza(zzijVar.zzd, this.zza, i5 >>> 3);
                if (zzfVar != null) {
                    zzlq.zza();
                    throw new NoSuchMethodError();
                }
                i3 = zzig.zza(i5, bArr, iZzc, i4, zzmjVarZzd, zzijVar);
            } else {
                i3 = zzig.zza(i5, bArr, iZzc, i4, zzijVar);
            }
        }
        if (i3 != i4) {
            throw zzkb.zzg();
        }
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final int zzb(T t2) {
        int iHashCode = this.zzb.zzd(t2).hashCode();
        return this.zzc ? (iHashCode * 53) + this.zzd.zza(t2).hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zzb(T t2, T t3) {
        if (!this.zzb.zzd(t2).equals(this.zzb.zzd(t3))) {
            return false;
        }
        if (this.zzc) {
            return this.zzd.zza(t2).equals(this.zzd.zza(t3));
        }
        return true;
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final void zzd(T t2) {
        this.zzb.zzf(t2);
        this.zzd.zzc(t2);
    }

    @Override // com.google.android.gms.internal.measurement.zzlu
    public final boolean zze(T t2) {
        return this.zzd.zza(t2).zzg();
    }
}
