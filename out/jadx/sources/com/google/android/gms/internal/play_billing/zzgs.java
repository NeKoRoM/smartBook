package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
final class zzgs implements zzjw {
    private final zzgr zza;

    private zzgs(zzgr zzgrVar) {
        byte[] bArr = zzhp.zzb;
        this.zza = zzgrVar;
        zzgrVar.zza = this;
    }

    public static zzgs zza(zzgr zzgrVar) {
        zzgs zzgsVar = zzgrVar.zza;
        return zzgsVar != null ? zzgsVar : new zzgs(zzgrVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzA(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzib)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzh(i3, ((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Long) list.get(i6)).longValue();
                i5 += 8;
            }
            this.zza.zzt(i5);
            while (i4 < list.size()) {
                this.zza.zzi(((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z2) {
            while (i4 < zzibVar.size()) {
                this.zza.zzh(i3, zzibVar.zze(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzibVar.size(); i8++) {
            zzibVar.zze(i8);
            i7 += 8;
        }
        this.zza.zzt(i7);
        while (i4 < zzibVar.size()) {
            this.zza.zzi(zzibVar.zze(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzB(int i3, int i4) throws IOException {
        this.zza.zzs(i3, (i4 >> 31) ^ (i4 + i4));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzC(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzhl)) {
            if (!z2) {
                while (i4 < list.size()) {
                    zzgr zzgrVar = this.zza;
                    int iIntValue = ((Integer) list.get(i4)).intValue();
                    zzgrVar.zzs(i3, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int iZzz = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                int iIntValue2 = ((Integer) list.get(i5)).intValue();
                iZzz += zzgr.zzz((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.zza.zzt(iZzz);
            while (i4 < list.size()) {
                zzgr zzgrVar2 = this.zza;
                int iIntValue3 = ((Integer) list.get(i4)).intValue();
                zzgrVar2.zzt((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i4++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z2) {
            while (i4 < zzhlVar.size()) {
                zzgr zzgrVar3 = this.zza;
                int iZze = zzhlVar.zze(i4);
                zzgrVar3.zzs(i3, (iZze >> 31) ^ (iZze + iZze));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int iZzz2 = 0;
        for (int i6 = 0; i6 < zzhlVar.size(); i6++) {
            int iZze2 = zzhlVar.zze(i6);
            iZzz2 += zzgr.zzz((iZze2 >> 31) ^ (iZze2 + iZze2));
        }
        this.zza.zzt(iZzz2);
        while (i4 < zzhlVar.size()) {
            zzgr zzgrVar4 = this.zza;
            int iZze3 = zzhlVar.zze(i4);
            zzgrVar4.zzt((iZze3 >> 31) ^ (iZze3 + iZze3));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzD(int i3, long j3) throws IOException {
        this.zza.zzu(i3, (j3 >> 63) ^ (j3 + j3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzE(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzib)) {
            if (!z2) {
                while (i4 < list.size()) {
                    zzgr zzgrVar = this.zza;
                    long jLongValue = ((Long) list.get(i4)).longValue();
                    zzgrVar.zzu(i3, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int iZzA = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                long jLongValue2 = ((Long) list.get(i5)).longValue();
                iZzA += zzgr.zzA((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            this.zza.zzt(iZzA);
            while (i4 < list.size()) {
                zzgr zzgrVar2 = this.zza;
                long jLongValue3 = ((Long) list.get(i4)).longValue();
                zzgrVar2.zzv((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i4++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z2) {
            while (i4 < zzibVar.size()) {
                zzgr zzgrVar3 = this.zza;
                long jZze = zzibVar.zze(i4);
                zzgrVar3.zzu(i3, (jZze >> 63) ^ (jZze + jZze));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int iZzA2 = 0;
        for (int i6 = 0; i6 < zzibVar.size(); i6++) {
            long jZze2 = zzibVar.zze(i6);
            iZzA2 += zzgr.zzA((jZze2 >> 63) ^ (jZze2 + jZze2));
        }
        this.zza.zzt(iZzA2);
        while (i4 < zzibVar.size()) {
            zzgr zzgrVar4 = this.zza;
            long jZze3 = zzibVar.zze(i4);
            zzgrVar4.zzv((jZze3 >> 63) ^ (jZze3 + jZze3));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    @Deprecated
    public final void zzF(int i3) throws IOException {
        this.zza.zzr(i3, 3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzG(int i3, String str) throws IOException {
        this.zza.zzp(i3, str);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzH(int i3, List list) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzhy)) {
            while (i4 < list.size()) {
                this.zza.zzp(i3, (String) list.get(i4));
                i4++;
            }
            return;
        }
        zzhy zzhyVar = (zzhy) list;
        while (i4 < list.size()) {
            Object objZzc = zzhyVar.zzc();
            if (objZzc instanceof String) {
                this.zza.zzp(i3, (String) objZzc);
            } else {
                this.zza.zze(i3, (zzgk) objZzc);
            }
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzI(int i3, int i4) throws IOException {
        this.zza.zzs(i3, i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzJ(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzhl)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzs(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int iZzz = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzz += zzgr.zzz(((Integer) list.get(i5)).intValue());
            }
            this.zza.zzt(iZzz);
            while (i4 < list.size()) {
                this.zza.zzt(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z2) {
            while (i4 < zzhlVar.size()) {
                this.zza.zzs(i3, zzhlVar.zze(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int iZzz2 = 0;
        for (int i6 = 0; i6 < zzhlVar.size(); i6++) {
            iZzz2 += zzgr.zzz(zzhlVar.zze(i6));
        }
        this.zza.zzt(iZzz2);
        while (i4 < zzhlVar.size()) {
            this.zza.zzt(zzhlVar.zze(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzK(int i3, long j3) throws IOException {
        this.zza.zzu(i3, j3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzL(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzib)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzu(i3, ((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int iZzA = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzA += zzgr.zzA(((Long) list.get(i5)).longValue());
            }
            this.zza.zzt(iZzA);
            while (i4 < list.size()) {
                this.zza.zzv(((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z2) {
            while (i4 < zzibVar.size()) {
                this.zza.zzu(i3, zzibVar.zze(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int iZzA2 = 0;
        for (int i6 = 0; i6 < zzibVar.size(); i6++) {
            iZzA2 += zzgr.zzA(zzibVar.zze(i6));
        }
        this.zza.zzt(iZzA2);
        while (i4 < zzibVar.size()) {
            this.zza.zzv(zzibVar.zze(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzb(int i3, boolean z2) throws IOException {
        this.zza.zzd(i3, z2);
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
    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzc(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgb)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzd(i3, ((Boolean) list.get(i4)).booleanValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Boolean) list.get(i6)).booleanValue();
                i5++;
            }
            this.zza.zzt(i5);
            while (i4 < list.size()) {
                this.zza.zzb(((Boolean) list.get(i4)).booleanValue() ? (byte) 1 : (byte) 0);
                i4++;
            }
            return;
        }
        zzgb zzgbVar = (zzgb) list;
        if (!z2) {
            while (i4 < zzgbVar.size()) {
                this.zza.zzd(i3, zzgbVar.zzf(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzgbVar.size(); i8++) {
            zzgbVar.zzf(i8);
            i7++;
        }
        this.zza.zzt(i7);
        while (i4 < zzgbVar.size()) {
            this.zza.zzb(zzgbVar.zzf(i4) ? (byte) 1 : (byte) 0);
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzd(int i3, zzgk zzgkVar) throws IOException {
        this.zza.zze(i3, zzgkVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zze(int i3, List list) throws IOException {
        for (int i4 = 0; i4 < list.size(); i4++) {
            this.zza.zze(i3, (zzgk) list.get(i4));
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzf(int i3, double d3) throws IOException {
        this.zza.zzh(i3, Double.doubleToRawLongBits(d3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzg(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzgt)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzh(i3, Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Double) list.get(i6)).doubleValue();
                i5 += 8;
            }
            this.zza.zzt(i5);
            while (i4 < list.size()) {
                this.zza.zzi(Double.doubleToRawLongBits(((Double) list.get(i4)).doubleValue()));
                i4++;
            }
            return;
        }
        zzgt zzgtVar = (zzgt) list;
        if (!z2) {
            while (i4 < zzgtVar.size()) {
                this.zza.zzh(i3, Double.doubleToRawLongBits(zzgtVar.zze(i4)));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzgtVar.size(); i8++) {
            zzgtVar.zze(i8);
            i7 += 8;
        }
        this.zza.zzt(i7);
        while (i4 < zzgtVar.size()) {
            this.zza.zzi(Double.doubleToRawLongBits(zzgtVar.zze(i4)));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    @Deprecated
    public final void zzh(int i3) throws IOException {
        this.zza.zzr(i3, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzi(int i3, int i4) throws IOException {
        this.zza.zzj(i3, i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzj(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzhl)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzj(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int iZzA = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzA += zzgr.zzA(((Integer) list.get(i5)).intValue());
            }
            this.zza.zzt(iZzA);
            while (i4 < list.size()) {
                this.zza.zzk(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z2) {
            while (i4 < zzhlVar.size()) {
                this.zza.zzj(i3, zzhlVar.zze(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int iZzA2 = 0;
        for (int i6 = 0; i6 < zzhlVar.size(); i6++) {
            iZzA2 += zzgr.zzA(zzhlVar.zze(i6));
        }
        this.zza.zzt(iZzA2);
        while (i4 < zzhlVar.size()) {
            this.zza.zzk(zzhlVar.zze(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzk(int i3, int i4) throws IOException {
        this.zza.zzf(i3, i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzl(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzhl)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzf(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Integer) list.get(i6)).intValue();
                i5 += 4;
            }
            this.zza.zzt(i5);
            while (i4 < list.size()) {
                this.zza.zzg(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z2) {
            while (i4 < zzhlVar.size()) {
                this.zza.zzf(i3, zzhlVar.zze(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzhlVar.size(); i8++) {
            zzhlVar.zze(i8);
            i7 += 4;
        }
        this.zza.zzt(i7);
        while (i4 < zzhlVar.size()) {
            this.zza.zzg(zzhlVar.zze(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzm(int i3, long j3) throws IOException {
        this.zza.zzh(i3, j3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzn(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzib)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzh(i3, ((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Long) list.get(i6)).longValue();
                i5 += 8;
            }
            this.zza.zzt(i5);
            while (i4 < list.size()) {
                this.zza.zzi(((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z2) {
            while (i4 < zzibVar.size()) {
                this.zza.zzh(i3, zzibVar.zze(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzibVar.size(); i8++) {
            zzibVar.zze(i8);
            i7 += 8;
        }
        this.zza.zzt(i7);
        while (i4 < zzibVar.size()) {
            this.zza.zzi(zzibVar.zze(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzo(int i3, float f3) throws IOException {
        this.zza.zzf(i3, Float.floatToRawIntBits(f3));
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzp(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzhd)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzf(i3, Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Float) list.get(i6)).floatValue();
                i5 += 4;
            }
            this.zza.zzt(i5);
            while (i4 < list.size()) {
                this.zza.zzg(Float.floatToRawIntBits(((Float) list.get(i4)).floatValue()));
                i4++;
            }
            return;
        }
        zzhd zzhdVar = (zzhd) list;
        if (!z2) {
            while (i4 < zzhdVar.size()) {
                this.zza.zzf(i3, Float.floatToRawIntBits(zzhdVar.zze(i4)));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzhdVar.size(); i8++) {
            zzhdVar.zze(i8);
            i7 += 4;
        }
        this.zza.zzt(i7);
        while (i4 < zzhdVar.size()) {
            this.zza.zzg(Float.floatToRawIntBits(zzhdVar.zze(i4)));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzq(int i3, Object obj, zzix zzixVar) throws IOException {
        zzgr zzgrVar = this.zza;
        zzgrVar.zzr(i3, 3);
        zzixVar.zzi((zzim) obj, zzgrVar.zza);
        zzgrVar.zzr(i3, 4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzr(int i3, int i4) throws IOException {
        this.zza.zzj(i3, i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzs(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzhl)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzj(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int iZzA = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzA += zzgr.zzA(((Integer) list.get(i5)).intValue());
            }
            this.zza.zzt(iZzA);
            while (i4 < list.size()) {
                this.zza.zzk(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z2) {
            while (i4 < zzhlVar.size()) {
                this.zza.zzj(i3, zzhlVar.zze(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int iZzA2 = 0;
        for (int i6 = 0; i6 < zzhlVar.size(); i6++) {
            iZzA2 += zzgr.zzA(zzhlVar.zze(i6));
        }
        this.zza.zzt(iZzA2);
        while (i4 < zzhlVar.size()) {
            this.zza.zzk(zzhlVar.zze(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzt(int i3, long j3) throws IOException {
        this.zza.zzu(i3, j3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzu(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzib)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzu(i3, ((Long) list.get(i4)).longValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int iZzA = 0;
            for (int i5 = 0; i5 < list.size(); i5++) {
                iZzA += zzgr.zzA(((Long) list.get(i5)).longValue());
            }
            this.zza.zzt(iZzA);
            while (i4 < list.size()) {
                this.zza.zzv(((Long) list.get(i4)).longValue());
                i4++;
            }
            return;
        }
        zzib zzibVar = (zzib) list;
        if (!z2) {
            while (i4 < zzibVar.size()) {
                this.zza.zzu(i3, zzibVar.zze(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int iZzA2 = 0;
        for (int i6 = 0; i6 < zzibVar.size(); i6++) {
            iZzA2 += zzgr.zzA(zzibVar.zze(i6));
        }
        this.zza.zzt(iZzA2);
        while (i4 < zzibVar.size()) {
            this.zza.zzv(zzibVar.zze(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzv(int i3, Object obj, zzix zzixVar) throws IOException {
        this.zza.zzm(i3, (zzim) obj, zzixVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzw(int i3, Object obj) throws IOException {
        if (obj instanceof zzgk) {
            this.zza.zzo(i3, (zzgk) obj);
        } else {
            this.zza.zzn(i3, (zzim) obj);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzx(int i3, int i4) throws IOException {
        this.zza.zzf(i3, i4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzy(int i3, List list, boolean z2) throws IOException {
        int i4 = 0;
        if (!(list instanceof zzhl)) {
            if (!z2) {
                while (i4 < list.size()) {
                    this.zza.zzf(i3, ((Integer) list.get(i4)).intValue());
                    i4++;
                }
                return;
            }
            this.zza.zzr(i3, 2);
            int i5 = 0;
            for (int i6 = 0; i6 < list.size(); i6++) {
                ((Integer) list.get(i6)).intValue();
                i5 += 4;
            }
            this.zza.zzt(i5);
            while (i4 < list.size()) {
                this.zza.zzg(((Integer) list.get(i4)).intValue());
                i4++;
            }
            return;
        }
        zzhl zzhlVar = (zzhl) list;
        if (!z2) {
            while (i4 < zzhlVar.size()) {
                this.zza.zzf(i3, zzhlVar.zze(i4));
                i4++;
            }
            return;
        }
        this.zza.zzr(i3, 2);
        int i7 = 0;
        for (int i8 = 0; i8 < zzhlVar.size(); i8++) {
            zzhlVar.zze(i8);
            i7 += 4;
        }
        this.zza.zzt(i7);
        while (i4 < zzhlVar.size()) {
            this.zza.zzg(zzhlVar.zze(i4));
            i4++;
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzjw
    public final void zzz(int i3, long j3) throws IOException {
        this.zza.zzh(i3, j3);
    }
}
