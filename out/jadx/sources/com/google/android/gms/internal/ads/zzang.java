package com.google.android.gms.internal.ads;

import androidx.annotation.Nullable;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes7.dex */
public final class zzang implements zzaob {
    private final zzamm zza;
    private final zzec zzb = new zzec(new byte[10], 10);
    private int zzc = 0;
    private int zzd;
    private zzek zze;
    private boolean zzf;
    private boolean zzg;
    private boolean zzh;
    private int zzi;
    private int zzj;
    private boolean zzk;

    public zzang(zzamm zzammVar) {
        this.zza = zzammVar;
    }

    private final void zze(int i3) {
        this.zzc = i3;
        this.zzd = 0;
    }

    private final boolean zzf(zzed zzedVar, @Nullable byte[] bArr, int i3) {
        int iMin = Math.min(zzedVar.zzb(), i3 - this.zzd);
        if (iMin <= 0) {
            return true;
        }
        if (bArr == null) {
            zzedVar.zzM(iMin);
        } else {
            zzedVar.zzH(bArr, this.zzd, iMin);
        }
        int i4 = this.zzd + iMin;
        this.zzd = i4;
        return i4 == i3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzaob
    public final void zza(zzed zzedVar, int i3) throws zzbh {
        int i4;
        long jZzb;
        zzdb.zzb(this.zze);
        int i5 = -1;
        int i6 = 2;
        ?? r6 = 0;
        int i7 = 1;
        if ((i3 & 1) != 0) {
            int i8 = this.zzc;
            if (i8 != 0 && i8 != 1) {
                if (i8 != 2) {
                    int i9 = this.zzj;
                    if (i9 != -1) {
                        zzdt.zzf("PesReader", "Unexpected start indicator: expected " + i9 + " more bytes");
                    }
                    this.zza.zzc(zzedVar.zze() == 0);
                } else {
                    zzdt.zzf("PesReader", "Unexpected start indicator reading extended header");
                }
            }
            zze(1);
        }
        int i10 = i3;
        while (zzedVar.zzb() > 0) {
            int i11 = this.zzc;
            if (i11 == 0) {
                zzedVar.zzM(zzedVar.zzb());
            } else if (i11 != i7) {
                if (i11 != i6) {
                    int iZzb = zzedVar.zzb();
                    int i12 = this.zzj;
                    int i13 = i12 == i5 ? 0 : iZzb - i12;
                    if (i13 > 0) {
                        iZzb -= i13;
                        zzedVar.zzK(zzedVar.zzd() + iZzb);
                    }
                    this.zza.zza(zzedVar);
                    int i14 = this.zzj;
                    if (i14 != i5) {
                        int i15 = i14 - iZzb;
                        this.zzj = i15;
                        if (i15 == 0) {
                            this.zza.zzc(r6);
                            zze(i7);
                        }
                    }
                } else {
                    if (zzf(zzedVar, this.zzb.zza, Math.min(10, this.zzi)) && zzf(zzedVar, null, this.zzi)) {
                        this.zzb.zzl(r6);
                        if (this.zzf) {
                            this.zzb.zzn(4);
                            long jZzd = this.zzb.zzd(3);
                            this.zzb.zzn(i7);
                            int iZzd = this.zzb.zzd(15) << 15;
                            this.zzb.zzn(i7);
                            long jZzd2 = this.zzb.zzd(15);
                            this.zzb.zzn(i7);
                            if (!this.zzh && this.zzg) {
                                this.zzb.zzn(4);
                                long jZzd3 = ((long) this.zzb.zzd(3)) << 30;
                                this.zzb.zzn(i7);
                                int iZzd2 = this.zzb.zzd(15) << 15;
                                this.zzb.zzn(i7);
                                long jZzd4 = this.zzb.zzd(15);
                                this.zzb.zzn(i7);
                                this.zze.zzb(jZzd3 | ((long) iZzd2) | jZzd4);
                                this.zzh = true;
                            }
                            jZzb = this.zze.zzb((jZzd << 30) | ((long) iZzd) | jZzd2);
                        } else {
                            jZzb = C16907C.TIME_UNSET;
                        }
                        i10 |= true != this.zzk ? 0 : 4;
                        this.zza.zzd(jZzb, i10);
                        zze(3);
                        i5 = -1;
                    }
                }
            } else if (zzf(zzedVar, this.zzb.zza, 9)) {
                this.zzb.zzl(0);
                int iZzd3 = this.zzb.zzd(24);
                if (iZzd3 != 1) {
                    zzdt.zzf("PesReader", "Unexpected start code prefix: " + iZzd3);
                    i5 = -1;
                    this.zzj = -1;
                    i4 = 0;
                } else {
                    this.zzb.zzn(8);
                    zzec zzecVar = this.zzb;
                    int iZzd4 = zzecVar.zzd(16);
                    zzecVar.zzn(5);
                    this.zzk = this.zzb.zzp();
                    this.zzb.zzn(2);
                    this.zzf = this.zzb.zzp();
                    this.zzg = this.zzb.zzp();
                    this.zzb.zzn(6);
                    int iZzd5 = this.zzb.zzd(8);
                    this.zzi = iZzd5;
                    if (iZzd4 == 0) {
                        this.zzj = -1;
                    } else {
                        int i16 = (iZzd4 - 3) - iZzd5;
                        this.zzj = i16;
                        if (i16 < 0) {
                            zzdt.zzf("PesReader", "Found negative packet payload size: " + i16);
                            i5 = -1;
                            this.zzj = -1;
                        }
                        i4 = 2;
                    }
                    i5 = -1;
                    i4 = 2;
                }
                zze(i4);
            } else {
                i5 = -1;
            }
            i6 = 2;
            r6 = 0;
            i7 = 1;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzaob
    public final void zzb(zzek zzekVar, zzacu zzacuVar, zzaoa zzaoaVar) {
        this.zze = zzekVar;
        this.zza.zzb(zzacuVar, zzaoaVar);
    }

    @Override // com.google.android.gms.internal.ads.zzaob
    public final void zzc() {
        this.zzc = 0;
        this.zzd = 0;
        this.zzh = false;
        this.zza.zze();
    }

    public final boolean zzd(boolean z2) {
        return this.zzc == 3 && this.zzj == -1;
    }
}
