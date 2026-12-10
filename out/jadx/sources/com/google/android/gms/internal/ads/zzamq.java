package com.google.android.gms.internal.ads;

import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes9.dex */
final class zzamq {
    private final zzadx zza;
    private boolean zzb;
    private boolean zzc;
    private boolean zzd;
    private int zze;
    private int zzf;
    private long zzg;
    private long zzh;

    public zzamq(zzadx zzadxVar) {
        this.zza = zzadxVar;
    }

    public final void zza(byte[] bArr, int i3, int i4) {
        if (this.zzc) {
            int i5 = this.zzf;
            int i6 = (i3 + 1) - i5;
            if (i6 >= i4) {
                this.zzf = i5 + (i4 - i3);
            } else {
                this.zzd = ((bArr[i6] & 192) >> 6) == 0;
                this.zzc = false;
            }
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
    public final void zzb(long j3, int i3, boolean z2) {
        zzdb.zzf(this.zzh != C16907C.TIME_UNSET);
        if (this.zze == 182 && z2 && this.zzb) {
            this.zza.zzs(this.zzh, this.zzd ? 1 : 0, (int) (j3 - this.zzg), i3, null);
        }
        if (this.zze != 179) {
            this.zzg = j3;
        }
    }

    public final void zzc(int i3, long j3) {
        boolean z2;
        this.zze = i3;
        this.zzd = false;
        if (i3 == 182) {
            z2 = true;
        } else if (i3 == 179) {
            i3 = 179;
            z2 = true;
        } else {
            z2 = false;
        }
        this.zzb = z2;
        this.zzc = i3 == 182;
        this.zzf = 0;
        this.zzh = j3;
    }

    public final void zzd() {
        this.zzb = false;
        this.zzc = false;
        this.zzd = false;
        this.zze = -1;
    }
}
