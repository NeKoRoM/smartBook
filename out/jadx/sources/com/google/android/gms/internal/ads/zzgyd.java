package com.google.android.gms.internal.ads;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class zzgyd implements zzhcc {
    private final zzgyc zza;

    private zzgyd(zzgyc zzgycVar) {
        zzgzk.zzc(zzgycVar, "output");
        this.zza = zzgycVar;
        zzgycVar.zze = this;
    }

    public static zzgyd zza(zzgyc zzgycVar) {
        zzgyd zzgydVar = zzgycVar.zze;
        return zzgydVar != null ? zzgydVar : new zzgyd(zzgycVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzA(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgzx)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzj(i3, ((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Long) list.get(i6)).longValue();
                i5 += 8;
            }
            this.zza.zzu(i5);
            while (i4 < list.size()) {
                this.zza.zzk(((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        zzgzx zzgzxVar = (zzgzx) list;
        if (!z2) {
            while (i4 < zzgzxVar.size()) {
                this.zza.zzj(i3, zzgzxVar.zza(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzgzxVar.size(); i8++) {
            zzgzxVar.zza(i8);
            i7 += 8;
        }
        this.zza.zzu(i7);
        while (i4 < zzgzxVar.size()) {
            this.zza.zzk(zzgzxVar.zza(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzB(int i3, int i4) throws IOException {
        this.zza.zzt(i3, (i4 >> 31) ^ (i4 + i4));
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzC(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgyy)) {
            if (!z2) {
                while (i4 < list.size()) {
                    zzgyc zzgycVar = this.zza;
                    int iIntValue = ((Integer) list.get(i4)).intValue();
                    zzgycVar.zzt(i3, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int iZzD = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                int iIntValue2 = ((Integer) list.get(i5)).intValue();
                iZzD += zzgyc.zzD((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.zza.zzu(iZzD);
            while (i4 < list.size()) {
                zzgyc zzgycVar2 = this.zza;
                int iIntValue3 = ((Integer) list.get(i4)).intValue();
                zzgycVar2.zzu((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i4++;
            }
            return;
        }
        zzgyy zzgyyVar = (zzgyy) list;
        if (!z2) {
            while (i4 < zzgyyVar.size()) {
                zzgyc zzgycVar3 = this.zza;
                int iZzd = zzgyyVar.zzd(i4);
                zzgycVar3.zzt(i3, (iZzd >> 31) ^ (iZzd + iZzd));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int iZzD2 = 0;
        for (int i6 = 0; i6 < zzgyyVar.size(); i6++) {
            int iZzd2 = zzgyyVar.zzd(i6);
            iZzD2 += zzgyc.zzD((iZzd2 >> 31) ^ (iZzd2 + iZzd2));
        }
        this.zza.zzu(iZzD2);
        while (i4 < zzgyyVar.size()) {
            zzgyc zzgycVar4 = this.zza;
            int iZzd3 = zzgyyVar.zzd(i4);
            zzgycVar4.zzu((iZzd3 >> 31) ^ (iZzd3 + iZzd3));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzD(int i3, long j3) throws IOException {
        this.zza.zzv(i3, (j3 >> 63) ^ (j3 + j3));
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzE(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgzx)) {
            if (!z2) {
                while (i4 < list.size()) {
                    zzgyc zzgycVar = this.zza;
                    long jLongValue = ((Long) list.get(i4)).longValue();
                    zzgycVar.zzv(i3, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int iZzE = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                long jLongValue2 = ((Long) list.get(i5)).longValue();
                iZzE += zzgyc.zzE((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            this.zza.zzu(iZzE);
            while (i4 < list.size()) {
                zzgyc zzgycVar2 = this.zza;
                long jLongValue3 = ((Long) list.get(i4)).longValue();
                zzgycVar2.zzw((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i4++;
            }
            return;
        }
        zzgzx zzgzxVar = (zzgzx) list;
        if (!z2) {
            while (i4 < zzgzxVar.size()) {
                zzgyc zzgycVar3 = this.zza;
                long jZza = zzgzxVar.zza(i4);
                zzgycVar3.zzv(i3, (jZza >> 63) ^ (jZza + jZza));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int iZzE2 = 0;
        for (int i6 = 0; i6 < zzgzxVar.size(); i6++) {
            long jZza2 = zzgzxVar.zza(i6);
            iZzE2 += zzgyc.zzE((jZza2 >> 63) ^ (jZza2 + jZza2));
        }
        this.zza.zzu(iZzE2);
        while (i4 < zzgzxVar.size()) {
            zzgyc zzgycVar4 = this.zza;
            long jZza3 = zzgzxVar.zza(i4);
            zzgycVar4.zzw((jZza3 >> 63) ^ (jZza3 + jZza3));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    @Deprecated
    public final void zzF(int i3) throws IOException {
        this.zza.zzs(i3, 3);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzG(int i3, String str) throws IOException {
        this.zza.zzq(i3, str);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzH(int i3, List list) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgzu)) {
            while (i4 < list.size()) {
                this.zza.zzq(i3, (String) list.get(i4));
                i4++;
            }
            return;
        }
        zzgzu zzgzuVar = (zzgzu) list;
        while (i4 < list.size()) {
            Object objZzc = zzgzuVar.zzc();
            if (objZzc instanceof String) {
                this.zza.zzq(i3, (String) objZzc);
            } else {
                this.zza.zzN(i3, (zzgxp) objZzc);
            }
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzI(int i3, int i4) throws IOException {
        this.zza.zzt(i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzJ(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgyy)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzt(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int iZzD = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzD += zzgyc.zzD(((Integer) list.get(i5)).intValue());
            }
            this.zza.zzu(iZzD);
            while (i4 < list.size()) {
                this.zza.zzu(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzgyy zzgyyVar = (zzgyy) list;
        if (!z2) {
            while (i4 < zzgyyVar.size()) {
                this.zza.zzt(i3, zzgyyVar.zzd(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int iZzD2 = 0;
        for (int i6 = 0; i6 < zzgyyVar.size(); i6++) {
            iZzD2 += zzgyc.zzD(zzgyyVar.zzd(i6));
        }
        this.zza.zzu(iZzD2);
        while (i4 < zzgyyVar.size()) {
            this.zza.zzu(zzgyyVar.zzd(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzK(int i3, long j3) throws IOException {
        this.zza.zzv(i3, j3);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzL(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgzx)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzv(i3, ((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int iZzE = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzE += zzgyc.zzE(((Long) list.get(i5)).longValue());
            }
            this.zza.zzu(iZzE);
            while (i4 < list.size()) {
                this.zza.zzw(((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        zzgzx zzgzxVar = (zzgzx) list;
        if (!z2) {
            while (i4 < zzgzxVar.size()) {
                this.zza.zzv(i3, zzgzxVar.zza(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int iZzE2 = 0;
        for (int i6 = 0; i6 < zzgzxVar.size(); i6++) {
            iZzE2 += zzgyc.zzE(zzgzxVar.zza(i6));
        }
        this.zza.zzu(iZzE2);
        while (i4 < zzgzxVar.size()) {
            this.zza.zzw(zzgzxVar.zza(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzb(int i3, boolean z2) throws IOException {
        this.zza.zzM(i3, z2);
    }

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
    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzc(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgxf)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzM(i3, ((Boolean) list.get(i4)).booleanValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Boolean) list.get(i6)).booleanValue();
                i5++;
            }
            this.zza.zzu(i5);
            while (i4 < list.size()) {
                this.zza.zzL(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                i4++;
            }
            return;
        }
        zzgxf zzgxfVar = (zzgxf) list;
        if (!z2) {
            while (i4 < zzgxfVar.size()) {
                this.zza.zzM(i3, zzgxfVar.zzh(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzgxfVar.size(); i8++) {
            zzgxfVar.zzh(i8);
            i7++;
        }
        this.zza.zzu(i7);
        while (i4 < zzgxfVar.size()) {
            this.zza.zzL(zzgxfVar.zzh(i4) ? (byte) 1 : (byte) 0);
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzd(int i3, zzgxp zzgxpVar) throws IOException {
        this.zza.zzN(i3, zzgxpVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zze(int i3, List list) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.zza.zzN(i3, (zzgxp) list.get(i4));
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzf(int i3, double d3) throws IOException {
        this.zza.zzj(i3, Double.doubleToRawLongBits(d3));
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzg(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgye)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzj(i3, Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Double) list.get(i6)).doubleValue();
                i5 += 8;
            }
            this.zza.zzu(i5);
            while (i4 < list.size()) {
                this.zza.zzk(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
                i4++;
            }
            return;
        }
        zzgye zzgyeVar = (zzgye) list;
        if (!z2) {
            while (i4 < zzgyeVar.size()) {
                this.zza.zzj(i3, Double.doubleToRawLongBits(zzgyeVar.zzd(i4)));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzgyeVar.size(); i8++) {
            zzgyeVar.zzd(i8);
            i7 += 8;
        }
        this.zza.zzu(i7);
        while (i4 < zzgyeVar.size()) {
            this.zza.zzk(Double.doubleToRawLongBits(zzgyeVar.zzd(i4)));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    @Deprecated
    public final void zzh(int i3) throws IOException {
        this.zza.zzs(i3, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzi(int i3, int i4) throws IOException {
        this.zza.zzl(i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzj(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgyy)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzl(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int iZzE = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzE += zzgyc.zzE(((Integer) list.get(i5)).intValue());
            }
            this.zza.zzu(iZzE);
            while (i4 < list.size()) {
                this.zza.zzm(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzgyy zzgyyVar = (zzgyy) list;
        if (!z2) {
            while (i4 < zzgyyVar.size()) {
                this.zza.zzl(i3, zzgyyVar.zzd(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int iZzE2 = 0;
        for (int i6 = 0; i6 < zzgyyVar.size(); i6++) {
            iZzE2 += zzgyc.zzE(zzgyyVar.zzd(i6));
        }
        this.zza.zzu(iZzE2);
        while (i4 < zzgyyVar.size()) {
            this.zza.zzm(zzgyyVar.zzd(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzk(int i3, int i4) throws IOException {
        this.zza.zzh(i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzl(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgyy)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzh(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Integer) list.get(i6)).intValue();
                i5 += 4;
            }
            this.zza.zzu(i5);
            while (i4 < list.size()) {
                this.zza.zzi(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzgyy zzgyyVar = (zzgyy) list;
        if (!z2) {
            while (i4 < zzgyyVar.size()) {
                this.zza.zzh(i3, zzgyyVar.zzd(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzgyyVar.size(); i8++) {
            zzgyyVar.zzd(i8);
            i7 += 4;
        }
        this.zza.zzu(i7);
        while (i4 < zzgyyVar.size()) {
            this.zza.zzi(zzgyyVar.zzd(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzm(int i3, long j3) throws IOException {
        this.zza.zzj(i3, j3);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzn(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgzx)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzj(i3, ((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Long) list.get(i6)).longValue();
                i5 += 8;
            }
            this.zza.zzu(i5);
            while (i4 < list.size()) {
                this.zza.zzk(((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        zzgzx zzgzxVar = (zzgzx) list;
        if (!z2) {
            while (i4 < zzgzxVar.size()) {
                this.zza.zzj(i3, zzgzxVar.zza(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzgzxVar.size(); i8++) {
            zzgzxVar.zza(i8);
            i7 += 8;
        }
        this.zza.zzu(i7);
        while (i4 < zzgzxVar.size()) {
            this.zza.zzk(zzgzxVar.zza(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzo(int i3, float f3) throws IOException {
        this.zza.zzh(i3, Float.floatToRawIntBits(f3));
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzp(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgyo)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzh(i3, Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Float) list.get(i6)).floatValue();
                i5 += 4;
            }
            this.zza.zzu(i5);
            while (i4 < list.size()) {
                this.zza.zzi(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
                i4++;
            }
            return;
        }
        zzgyo zzgyoVar = (zzgyo) list;
        if (!z2) {
            while (i4 < zzgyoVar.size()) {
                this.zza.zzh(i3, Float.floatToRawIntBits(zzgyoVar.zzd(i4)));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzgyoVar.size(); i8++) {
            zzgyoVar.zzd(i8);
            i7 += 4;
        }
        this.zza.zzu(i7);
        while (i4 < zzgyoVar.size()) {
            this.zza.zzi(Float.floatToRawIntBits(zzgyoVar.zzd(i4)));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzq(int i3, Object obj, zzhbb zzhbbVar) throws IOException {
        zzgyc zzgycVar = this.zza;
        zzgycVar.zzs(i3, 3);
        zzhbbVar.zzj((zzhai) obj, zzgycVar.zze);
        zzgycVar.zzs(i3, 4);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzr(int i3, int i4) throws IOException {
        this.zza.zzl(i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzs(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgyy)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzl(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int iZzE = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzE += zzgyc.zzE(((Integer) list.get(i5)).intValue());
            }
            this.zza.zzu(iZzE);
            while (i4 < list.size()) {
                this.zza.zzm(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzgyy zzgyyVar = (zzgyy) list;
        if (!z2) {
            while (i4 < zzgyyVar.size()) {
                this.zza.zzl(i3, zzgyyVar.zzd(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int iZzE2 = 0;
        for (int i6 = 0; i6 < zzgyyVar.size(); i6++) {
            iZzE2 += zzgyc.zzE(zzgyyVar.zzd(i6));
        }
        this.zza.zzu(iZzE2);
        while (i4 < zzgyyVar.size()) {
            this.zza.zzm(zzgyyVar.zzd(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzt(int i3, long j3) throws IOException {
        this.zza.zzv(i3, j3);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzu(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgzx)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzv(i3, ((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int iZzE = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzE += zzgyc.zzE(((Long) list.get(i5)).longValue());
            }
            this.zza.zzu(iZzE);
            while (i4 < list.size()) {
                this.zza.zzw(((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        zzgzx zzgzxVar = (zzgzx) list;
        if (!z2) {
            while (i4 < zzgzxVar.size()) {
                this.zza.zzv(i3, zzgzxVar.zza(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int iZzE2 = 0;
        for (int i6 = 0; i6 < zzgzxVar.size(); i6++) {
            iZzE2 += zzgyc.zzE(zzgzxVar.zza(i6));
        }
        this.zza.zzu(iZzE2);
        while (i4 < zzgzxVar.size()) {
            this.zza.zzw(zzgzxVar.zza(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzv(int i3, Object obj, zzhbb zzhbbVar) throws IOException {
        this.zza.zzn(i3, (zzhai) obj, zzhbbVar);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzw(int i3, Object obj) throws IOException {
        if (obj instanceof zzgxp) {
            this.zza.zzp(i3, (zzgxp) obj);
        } else {
            this.zza.zzo(i3, (zzhai) obj);
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzx(int i3, int i4) throws IOException {
        this.zza.zzh(i3, i4);
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzy(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgyy)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzh(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzs(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Integer) list.get(i6)).intValue();
                i5 += 4;
            }
            this.zza.zzu(i5);
            while (i4 < list.size()) {
                this.zza.zzi(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzgyy zzgyyVar = (zzgyy) list;
        if (!z2) {
            while (i4 < zzgyyVar.size()) {
                this.zza.zzh(i3, zzgyyVar.zzd(i4));
                i4++;
            }
            return;
        }
        this.zza.zzs(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzgyyVar.size(); i8++) {
            zzgyyVar.zzd(i8);
            i7 += 4;
        }
        this.zza.zzu(i7);
        while (i4 < zzgyyVar.size()) {
            this.zza.zzi(zzgyyVar.zzd(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzhcc
    public final void zzz(int i3, long j3) throws IOException {
        this.zza.zzj(i3, j3);
    }
}
