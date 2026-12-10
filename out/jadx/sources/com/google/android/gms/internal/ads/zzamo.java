package com.google.android.gms.internal.ads;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.applovin.exoplayer2.common.base.Ascii;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes12.dex */
public final class zzamo implements zzamm {
    private static final double[] zza = {23.976023976023978d, 24.0d, 25.0d, 29.97002997002997d, 30.0d, 50.0d, 59.94005994005994d, 60.0d};
    private String zzb;
    private zzadx zzc;

    @Nullable
    private final zzaod zzd;

    @Nullable
    private final zzed zze;

    @Nullable
    private final zzane zzf;
    private final boolean[] zzg;
    private final zzamn zzh;
    private long zzi;
    private boolean zzj;
    private boolean zzk;
    private long zzl;
    private long zzm;
    private long zzn;
    private long zzo;
    private boolean zzp;
    private boolean zzq;

    public zzamo() {
        throw null;
    }

    zzamo(@Nullable zzaod zzaodVar) {
        zzed zzedVar;
        this.zzd = zzaodVar;
        this.zzg = new boolean[4];
        this.zzh = new zzamn(128);
        if (zzaodVar != null) {
            this.zzf = new zzane(178, 128);
            zzedVar = new zzed();
        } else {
            zzedVar = null;
            this.zzf = null;
        }
        this.zze = zzedVar;
        this.zzm = C16907C.TIME_UNSET;
        this.zzo = C16907C.TIME_UNSET;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0133  */
    /* JADX WARN: Code duplicated, block: B:57:0x0180  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zza(zzed zzedVar) {
        int i3;
        float f3;
        int i4;
        int i5;
        char c3 = 4;
        zzdb.zzb(this.zzc);
        int iZzd = zzedVar.zzd();
        int iZze = zzedVar.zze();
        byte[] bArrZzN = zzedVar.zzN();
        this.zzi += (long) zzedVar.zzb();
        this.zzc.zzq(zzedVar, zzedVar.zzb());
        while (true) {
            int iZza = zzfp.zza(bArrZzN, iZzd, iZze, this.zzg);
            if (iZza == iZze) {
                break;
            }
            int i6 = iZza + 3;
            int i7 = zzedVar.zzN()[i6] & 255;
            int i8 = iZza - iZzd;
            if (this.zzk) {
                i8 = i8;
            } else {
                if (i8 > 0) {
                    this.zzh.zza(bArrZzN, iZzd, iZza);
                }
                if (this.zzh.zzc(i7, i8 < 0 ? -i8 : 0)) {
                    zzamn zzamnVar = this.zzh;
                    String str = this.zzb;
                    str.getClass();
                    byte[] bArrCopyOf = Arrays.copyOf(zzamnVar.zzc, zzamnVar.zza);
                    int i9 = bArrCopyOf[c3] & 255;
                    byte b3 = bArrCopyOf[5];
                    int i10 = bArrCopyOf[6] & 255;
                    int i11 = ((b3 & 255) >> 4) | (i9 << 4);
                    int i12 = (bArrCopyOf[7] & 240) >> 4;
                    int i13 = i10 | ((b3 & Ascii.f52489SI) << 8);
                    if (i12 != 2) {
                        if (i12 == 3) {
                            i4 = i13 * 16;
                            i5 = i11 * 9;
                        } else if (i12 != 4) {
                            f3 = 1.0f;
                        } else {
                            i4 = i13 * 121;
                            i5 = i11 * 100;
                        }
                        f3 = i4 / i5;
                    } else {
                        f3 = (i13 * 4) / (i11 * 3);
                    }
                    zzab zzabVar = new zzab();
                    zzabVar.zzL(str);
                    zzabVar.zzZ(MimeTypes.VIDEO_MPEG2);
                    zzabVar.zzae(i11);
                    zzabVar.zzJ(i13);
                    zzabVar.zzV(f3);
                    zzabVar.zzM(Collections.singletonList(bArrCopyOf));
                    zzad zzadVarZzaf = zzabVar.zzaf();
                    int i14 = (bArrCopyOf[7] & Ascii.f52489SI) - 1;
                    long j3 = 0;
                    if (i14 < 0 || i14 >= 8) {
                        i8 = i8;
                    } else {
                        double d3 = zza[i14];
                        byte b4 = bArrCopyOf[zzamnVar.zzb + 9];
                        int i15 = (b4 & 96) >> 5;
                        int i16 = b4 & Ascii.f52492US;
                        if (i15 != i16) {
                            d3 *= (((double) i15) + 1.0d) / ((double) (i16 + 1));
                        }
                        j3 = (long) (1000000.0d / d3);
                    }
                    Pair pairCreate = Pair.create(zzadVarZzaf, Long.valueOf(j3));
                    this.zzc.zzl((zzad) pairCreate.first);
                    this.zzl = ((Long) pairCreate.second).longValue();
                    this.zzk = true;
                } else {
                    i8 = i8;
                }
            }
            zzane zzaneVar = this.zzf;
            if (zzaneVar != null) {
                if (i8 > 0) {
                    zzaneVar.zza(bArrZzN, iZzd, iZza);
                    i3 = 0;
                } else {
                    i3 = -i8;
                }
                if (this.zzf.zzd(i3)) {
                    zzane zzaneVar2 = this.zzf;
                    int iZzb = zzfp.zzb(zzaneVar2.zza, zzaneVar2.zzb);
                    zzed zzedVar2 = this.zze;
                    int i17 = zzen.zza;
                    zzedVar2.zzJ(this.zzf.zza, iZzb);
                    this.zzd.zza(this.zzo, this.zze);
                }
                if (i7 == 178) {
                    if (zzedVar.zzN()[iZza + 2] == 1) {
                        this.zzf.zzc(178);
                    }
                    i7 = 178;
                }
            }
            if (i7 == 0 || i7 == 179) {
                int i18 = iZze - iZza;
                if (this.zzq && this.zzk) {
                    long j4 = this.zzo;
                    if (j4 != C16907C.TIME_UNSET) {
                        this.zzc.zzs(j4, this.zzp ? 1 : 0, ((int) (this.zzi - this.zzn)) - i18, i18, null);
                    }
                }
                if (!this.zzj || this.zzq) {
                    this.zzn = this.zzi - ((long) i18);
                    long j5 = this.zzm;
                    if (j5 == C16907C.TIME_UNSET) {
                        long j6 = this.zzo;
                        j5 = j6 != C16907C.TIME_UNSET ? j6 + this.zzl : -9223372036854775807L;
                    }
                    this.zzo = j5;
                    this.zzp = false;
                    this.zzm = C16907C.TIME_UNSET;
                    this.zzj = true;
                }
                this.zzq = i7 == 0;
            } else if (i7 == 184) {
                this.zzp = true;
            }
            iZzd = i6;
            c3 = 4;
        }
        if (!this.zzk) {
            this.zzh.zza(bArrZzN, iZzd, iZze);
        }
        zzane zzaneVar3 = this.zzf;
        if (zzaneVar3 != null) {
            zzaneVar3.zza(bArrZzN, iZzd, iZze);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzb(zzacu zzacuVar, zzaoa zzaoaVar) {
        zzaoaVar.zzc();
        this.zzb = zzaoaVar.zzb();
        this.zzc = zzacuVar.zzw(zzaoaVar.zza(), 2);
        zzaod zzaodVar = this.zzd;
        if (zzaodVar != null) {
            zzaodVar.zzb(zzacuVar, zzaoaVar);
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzc(boolean z2) {
        zzdb.zzb(this.zzc);
        if (z2) {
            boolean z3 = this.zzp;
            long j3 = this.zzi - this.zzn;
            this.zzc.zzs(this.zzo, z3 ? 1 : 0, (int) j3, 0, null);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zzd(long j3, int i3) {
        this.zzm = j3;
    }

    @Override // com.google.android.gms.internal.ads.zzamm
    public final void zze() {
        zzfp.zzh(this.zzg);
        this.zzh.zzb();
        zzane zzaneVar = this.zzf;
        if (zzaneVar != null) {
            zzaneVar.zzb();
        }
        this.zzi = 0L;
        this.zzj = false;
        this.zzm = C16907C.TIME_UNSET;
        this.zzo = C16907C.TIME_UNSET;
    }
}
