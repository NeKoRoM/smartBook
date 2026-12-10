package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.io.EOFException;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.List;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class zzahw implements zzacr {
    private final zzed zza;
    private final zzadj zzb;
    private final zzadf zzc;
    private final zzadh zzd;
    private final zzadx zze;
    private zzacu zzf;
    private zzadx zzg;
    private zzadx zzh;
    private int zzi;

    @Nullable
    private zzbd zzj;
    private long zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private int zzo;
    private zzahy zzp;
    private boolean zzq;

    public zzahw() {
        throw null;
    }

    public zzahw(int i3) {
        this.zza = new zzed(10);
        this.zzb = new zzadj();
        this.zzc = new zzadf();
        this.zzk = C16907C.TIME_UNSET;
        this.zzd = new zzadh();
        zzacm zzacmVar = new zzacm();
        this.zze = zzacmVar;
        this.zzh = zzacmVar;
        this.zzn = -1L;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0066  */
    /* JADX WARN: Code duplicated, block: B:26:0x006e  */
    /* JADX WARN: Code duplicated, block: B:28:0x0077  */
    /* JADX WARN: Code duplicated, block: B:29:0x007b  */
    /* JADX WARN: Code duplicated, block: B:34:0x0085  */
    /* JADX WARN: Code duplicated, block: B:36:0x009f  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:52:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x010b  */
    /* JADX WARN: Code duplicated, block: B:56:0x0119  */
    /* JADX WARN: Code duplicated, block: B:58:0x011f  */
    /* JADX WARN: Code duplicated, block: B:60:0x012a  */
    /* JADX WARN: Code duplicated, block: B:62:0x012e  */
    /* JADX WARN: Instruction removed from duplicated block: B:49:0x00d6, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    @RequiresNonNull
    private final int zzg(zzacs zzacsVar) throws IOException {
        int iZzg;
        zzaia zzaiaVarZzb;
        zzadf zzadfVar;
        long jZzf;
        long jZzd;
        long jZza;
        long j3;
        int i3;
        zzahy zzahtVar;
        long j4;
        long j5;
        int i4;
        int i5;
        zzahv zzahvVarZzb;
        long jZzs;
        if (this.zzi == 0) {
            try {
                zzm(zzacsVar, false);
            } catch (EOFException unused) {
                return -1;
            }
        }
        if (this.zzp == null) {
            zzed zzedVar = new zzed(this.zzb.zzc);
            zzacsVar.zzh(zzedVar.zzN(), 0, this.zzb.zzc);
            zzadj zzadjVar = this.zzb;
            int i6 = 21;
            if ((zzadjVar.zza & 1) != 0) {
                if (zzadjVar.zze != 1) {
                    i6 = 36;
                }
            } else if (zzadjVar.zze == 1) {
                i6 = 13;
            }
            if (zzedVar.zze() >= i6 + 4) {
                zzedVar.zzL(i6);
                iZzg = zzedVar.zzg();
                if (iZzg != 1483304551) {
                    if (iZzg == 1231971951) {
                        iZzg = 1231971951;
                    } else if (zzedVar.zze() >= 40) {
                        zzedVar.zzL(36);
                        if (zzedVar.zzg() == 1447187017) {
                            iZzg = 1447187017;
                        } else {
                            iZzg = 0;
                        }
                    } else {
                        iZzg = 0;
                    }
                }
            } else if (zzedVar.zze() >= 40) {
                zzedVar.zzL(36);
                if (zzedVar.zzg() == 1447187017) {
                    iZzg = 1447187017;
                } else {
                    iZzg = 0;
                }
            } else {
                iZzg = 0;
            }
            if (iZzg == 1231971951) {
                zzaiaVarZzb = zzaia.zzb(this.zzb, zzedVar);
                zzadfVar = this.zzc;
                if (!zzadfVar.zza() && (i4 = zzaiaVarZzb.zzd) != -1 && (i5 = zzaiaVarZzb.zze) != -1) {
                    zzadfVar.zza = i4;
                    zzadfVar.zzb = i5;
                }
                jZzf = zzacsVar.zzf();
                if (zzacsVar.zzd() != -1) {
                    j4 = zzaiaVarZzb.zzc;
                    if (j4 != -1) {
                        j5 = j4 + jZzf;
                        if (zzacsVar.zzd() != j5) {
                            zzdt.zze("Mp3Extractor", "Data size mismatch between stream (" + zzacsVar.zzd() + ") and Xing frame (" + j5 + "), using Xing value.");
                        }
                    }
                }
                zzacsVar.zzk(this.zzb.zzc);
                if (iZzg == 1483304551) {
                    zzahtVar = zzaib.zzb(zzaiaVarZzb, jZzf);
                } else {
                    jZzd = zzacsVar.zzd();
                    jZza = zzaiaVarZzb.zza();
                    if (jZza != C16907C.TIME_UNSET) {
                        zzahtVar = null;
                    } else {
                        j3 = zzaiaVarZzb.zzc;
                        if (j3 != -1) {
                            jZzd = jZzf + j3;
                            i3 = zzaiaVarZzb.zza.zzc;
                        } else if (jZzd != -1) {
                            j3 = jZzd - jZzf;
                            i3 = zzaiaVarZzb.zza.zzc;
                        } else {
                            zzahtVar = null;
                        }
                        long j6 = j3 - ((long) i3);
                        long j7 = jZzd;
                        RoundingMode roundingMode = RoundingMode.HALF_UP;
                        zzahtVar = new zzaht(j7, jZzf + ((long) zzaiaVarZzb.zza.zzc), zzgcr.zzb(zzen.zzu(j6, 8000000L, jZza, roundingMode)), zzgcr.zzb(zzgcm.zzb(j6, zzaiaVarZzb.zzb, roundingMode)), false);
                    }
                }
            } else if (iZzg != 1447187017) {
                if (iZzg != 1483304551) {
                    zzacsVar.zzj();
                } else {
                    zzaiaVarZzb = zzaia.zzb(this.zzb, zzedVar);
                    zzadfVar = this.zzc;
                    if (!zzadfVar.zza()) {
                        zzadfVar.zza = i4;
                        zzadfVar.zzb = i5;
                    }
                    jZzf = zzacsVar.zzf();
                    if (zzacsVar.zzd() != -1) {
                        j4 = zzaiaVarZzb.zzc;
                        if (j4 != -1) {
                            j5 = j4 + jZzf;
                            if (zzacsVar.zzd() != j5) {
                                zzdt.zze("Mp3Extractor", "Data size mismatch between stream (" + zzacsVar.zzd() + ") and Xing frame (" + j5 + "), using Xing value.");
                            }
                        }
                    }
                    zzacsVar.zzk(this.zzb.zzc);
                    if (iZzg == 1483304551) {
                        zzahtVar = zzaib.zzb(zzaiaVarZzb, jZzf);
                    } else {
                        jZzd = zzacsVar.zzd();
                        jZza = zzaiaVarZzb.zza();
                        if (jZza != C16907C.TIME_UNSET) {
                            j3 = zzaiaVarZzb.zzc;
                            if (j3 != -1) {
                                jZzd = jZzf + j3;
                                i3 = zzaiaVarZzb.zza.zzc;
                            } else if (jZzd != -1) {
                                j3 = jZzd - jZzf;
                                i3 = zzaiaVarZzb.zza.zzc;
                            }
                            long j8 = j3 - ((long) i3);
                            long j9 = jZzd;
                            RoundingMode roundingMode2 = RoundingMode.HALF_UP;
                            zzahtVar = new zzaht(j9, jZzf + ((long) zzaiaVarZzb.zza.zzc), zzgcr.zzb(zzen.zzu(j8, 8000000L, jZza, roundingMode2)), zzgcr.zzb(zzgcm.zzb(j8, zzaiaVarZzb.zzb, roundingMode2)), false);
                        }
                    }
                }
                zzahtVar = null;
            } else {
                zzahtVar = zzahz.zzb(zzacsVar.zzd(), zzacsVar.zzf(), this.zzb, zzedVar);
                zzacsVar.zzk(this.zzb.zzc);
            }
            zzbd zzbdVar = this.zzj;
            long jZzf2 = zzacsVar.zzf();
            if (zzbdVar == null) {
                zzahvVarZzb = null;
                break;
            }
            int iZza = zzbdVar.zza();
            int i7 = 0;
            while (true) {
                if (i7 >= iZza) {
                    zzahvVarZzb = null;
                    break;
                }
                zzbc zzbcVarZzb = zzbdVar.zzb(i7);
                if (zzbcVarZzb instanceof zzagq) {
                    zzagq zzagqVar = (zzagq) zzbcVarZzb;
                    int iZza2 = zzbdVar.zza();
                    int i8 = 0;
                    while (true) {
                        if (i8 >= iZza2) {
                            jZzs = -9223372036854775807L;
                            break;
                        }
                        zzbc zzbcVarZzb2 = zzbdVar.zzb(i8);
                        if (zzbcVarZzb2 instanceof zzagu) {
                            zzagu zzaguVar = (zzagu) zzbcVarZzb2;
                            if (zzaguVar.zzf.equals("TLEN")) {
                                jZzs = zzen.zzs(Long.parseLong((String) zzaguVar.zzb.get(0)));
                                break;
                            }
                        }
                        i8++;
                    }
                    zzahvVarZzb = zzahv.zzb(jZzf2, zzagqVar, jZzs);
                    break;
                }
                i7++;
            }
            if (this.zzq) {
                zzahtVar = new zzahx();
            } else {
                if (zzahvVarZzb != null) {
                    zzahtVar = zzahvVarZzb;
                } else if (zzahtVar == null) {
                    zzahtVar = null;
                }
                if (zzahtVar != null) {
                    zzahtVar.zzh();
                } else {
                    zzacsVar.zzh(this.zza.zzN(), 0, 4);
                    this.zza.zzL(0);
                    this.zzb.zza(this.zza.zzg());
                    long jZzd2 = zzacsVar.zzd();
                    long jZzf3 = zzacsVar.zzf();
                    zzadj zzadjVar2 = this.zzb;
                    zzahtVar = new zzaht(jZzd2, jZzf3, zzadjVar2.zzf, zzadjVar2.zzc, false);
                }
            }
            this.zzp = zzahtVar;
            this.zzf.zzO(zzahtVar);
            zzab zzabVar = new zzab();
            zzabVar.zzZ(this.zzb.zzb);
            zzabVar.zzQ(4096);
            zzabVar.zzz(this.zzb.zze);
            zzabVar.zzaa(this.zzb.zzd);
            zzabVar.zzG(this.zzc.zza);
            zzabVar.zzH(this.zzc.zzb);
            zzabVar.zzS(this.zzj);
            if (this.zzp.zzc() != -2147483647) {
                zzabVar.zzy(this.zzp.zzc());
            }
            this.zzh.zzl(zzabVar.zzaf());
            this.zzm = zzacsVar.zzf();
        } else {
            long j10 = this.zzm;
            if (j10 != 0) {
                long jZzf4 = zzacsVar.zzf();
                if (jZzf4 < j10) {
                    zzacsVar.zzk((int) (j10 - jZzf4));
                }
            }
        }
        int i9 = this.zzo;
        if (i9 == 0) {
            zzacsVar.zzj();
            if (!zzl(zzacsVar)) {
                this.zza.zzL(0);
                int iZzg2 = this.zza.zzg();
                if (!zzk(iZzg2, this.zzi) || zzadk.zzb(iZzg2) == -1) {
                    zzacsVar.zzk(1);
                    this.zzi = 0;
                } else {
                    this.zzb.zza(iZzg2);
                    if (this.zzk == C16907C.TIME_UNSET) {
                        this.zzk = this.zzp.zze(zzacsVar.zzf());
                    }
                    zzadj zzadjVar3 = this.zzb;
                    int i10 = zzadjVar3.zzc;
                    this.zzo = i10;
                    this.zzn = zzacsVar.zzf() + ((long) i10);
                    if (this.zzp instanceof zzahu) {
                        zzh(this.zzl + ((long) zzadjVar3.zzg));
                        throw null;
                    }
                    i9 = i10;
                }
                return 0;
            }
            return -1;
        }
        int iZzf = this.zzh.zzf(zzacsVar, i9, true);
        if (iZzf != -1) {
            int i11 = this.zzo - iZzf;
            this.zzo = i11;
            if (i11 <= 0) {
                this.zzh.zzs(zzh(this.zzl), 1, this.zzb.zzc, 0, null);
                this.zzl += (long) this.zzb.zzg;
                this.zzo = 0;
                return 0;
            }
            return 0;
        }
        return -1;
    }

    private final long zzh(long j3) {
        return this.zzk + ((j3 * 1000000) / ((long) this.zzb.zzd));
    }

    private final void zzj() {
        zzahy zzahyVar = this.zzp;
        if ((zzahyVar instanceof zzaht) && zzahyVar.zzh()) {
            long j3 = this.zzn;
            if (j3 == -1 || j3 == this.zzp.zzd()) {
                return;
            }
            this.zzp = ((zzaht) this.zzp).zzf(this.zzn);
            zzacu zzacuVar = this.zzf;
            zzacuVar.getClass();
            zzacuVar.zzO(this.zzp);
        }
    }

    private static boolean zzk(int i3, long j3) {
        return ((long) (i3 & (-128000))) == (j3 & (-128000));
    }

    private final boolean zzl(zzacs zzacsVar) throws IOException {
        zzahy zzahyVar = this.zzp;
        if (zzahyVar != null) {
            long jZzd = zzahyVar.zzd();
            if (jZzd != -1 && zzacsVar.zze() > jZzd - 4) {
                return true;
            }
        }
        try {
            return !zzacsVar.zzm(this.zza.zzN(), 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    private final boolean zzm(zzacs zzacsVar, boolean z2) throws IOException {
        int i3;
        int iZze;
        int iZzb;
        zzacsVar.zzj();
        if (zzacsVar.zzf() == 0) {
            zzbd zzbdVarZza = this.zzd.zza(zzacsVar, null);
            this.zzj = zzbdVarZza;
            if (zzbdVarZza != null) {
                this.zzc.zzb(zzbdVarZza);
            }
            iZze = (int) zzacsVar.zze();
            if (!z2) {
                zzacsVar.zzk(iZze);
            }
            i3 = 0;
        } else {
            i3 = 0;
            iZze = 0;
        }
        int i4 = 0;
        int i5 = 0;
        while (true) {
            if (zzl(zzacsVar)) {
                if (i4 > 0) {
                    break;
                }
                zzj();
                throw new EOFException();
            }
            this.zza.zzL(0);
            int iZzg = this.zza.zzg();
            if ((i3 == 0 || zzk(iZzg, i3)) && (iZzb = zzadk.zzb(iZzg)) != -1) {
                i4++;
                if (i4 != 1) {
                    if (i4 == 4) {
                        break;
                    }
                } else {
                    this.zzb.zza(iZzg);
                    i3 = iZzg;
                }
                zzacsVar.zzg(iZzb - 4);
            } else {
                int i6 = i5 + 1;
                if (i5 == (true != z2 ? 131072 : 32768)) {
                    if (z2) {
                        return false;
                    }
                    zzj();
                    throw new EOFException();
                }
                if (z2) {
                    zzacsVar.zzj();
                    zzacsVar.zzg(iZze + i6);
                } else {
                    zzacsVar.zzk(1);
                }
                i5 = i6;
                i3 = 0;
                i4 = 0;
            }
        }
        if (z2) {
            zzacsVar.zzk(iZze + i5);
        } else {
            zzacsVar.zzj();
        }
        this.zzi = i3;
        return true;
    }

    public final void zza() {
        this.zzq = true;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final int zzb(zzacs zzacsVar, zzadn zzadnVar) throws IOException {
        zzdb.zzb(this.zzg);
        int i3 = zzen.zza;
        int iZzg = zzg(zzacsVar);
        if (iZzg == -1 && (this.zzp instanceof zzahu)) {
            if (this.zzp.zza() != zzh(this.zzl)) {
                throw null;
            }
        }
        return iZzg;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ zzacr zzc() {
        return this;
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final /* synthetic */ List zzd() {
        return zzfzo.zzn();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zze(zzacu zzacuVar) {
        this.zzf = zzacuVar;
        zzadx zzadxVarZzw = zzacuVar.zzw(0, 1);
        this.zzg = zzadxVarZzw;
        this.zzh = zzadxVarZzw;
        this.zzf.zzD();
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final void zzf(long j3, long j4) {
        this.zzi = 0;
        this.zzk = C16907C.TIME_UNSET;
        this.zzl = 0L;
        this.zzo = 0;
        if (this.zzp instanceof zzahu) {
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzacr
    public final boolean zzi(zzacs zzacsVar) throws IOException {
        return zzm(zzacsVar, true);
    }
}
