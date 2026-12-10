package com.google.android.gms.internal.ads;

import android.util.SparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes14.dex */
final class zzams {
    private final zzadx zza;
    private final SparseArray zzb = new SparseArray();
    private final SparseArray zzc = new SparseArray();
    private final byte[] zzd;
    private int zze;
    private long zzf;
    private long zzg;
    private boolean zzh;
    private long zzi;
    private long zzj;
    private boolean zzk;
    private boolean zzl;

    public zzams(zzadx zzadxVar, boolean z2, boolean z3) {
        this.zza = zzadxVar;
        byte[] bArr = new byte[128];
        this.zzd = bArr;
        new zzfq(bArr, 0, 0);
        this.zzh = false;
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
    private final void zzg(int i3) {
        long j3 = this.zzj;
        if (j3 == C16907C.TIME_UNSET) {
            return;
        }
        boolean z2 = this.zzk;
        long j4 = this.zzf - this.zzi;
        this.zza.zzs(j3, z2 ? 1 : 0, (int) j4, i3, null);
    }

    private final void zzh() {
        boolean z2 = this.zzl;
        boolean z3 = this.zzk;
        int i3 = this.zze;
        boolean z4 = true;
        if (i3 != 5 && (!z2 || i3 != 1)) {
            z4 = false;
        }
        this.zzk = z3 | z4;
    }

    public final void zza(long j3) {
        zzh();
        this.zzf = j3;
        zzg(0);
        this.zzh = false;
    }

    public final void zzb(zzfn zzfnVar) {
        this.zzc.append(zzfnVar.zza, zzfnVar);
    }

    public final void zzc(zzfo zzfoVar) {
        this.zzb.append(zzfoVar.zzd, zzfoVar);
    }

    public final void zzd() {
        this.zzh = false;
    }

    public final void zze(long j3, int i3, long j4, boolean z2) {
        this.zze = i3;
        this.zzg = j4;
        this.zzf = j3;
        this.zzl = z2;
    }

    public final boolean zzf(long j3, int i3, boolean z2) {
        if (this.zze == 9) {
            if (z2 && this.zzh) {
                zzg(i3 + ((int) (j3 - this.zzf)));
            }
            this.zzi = this.zzf;
            this.zzj = this.zzg;
            this.zzk = false;
            this.zzh = true;
        }
        zzh();
        return this.zzk;
    }
}
