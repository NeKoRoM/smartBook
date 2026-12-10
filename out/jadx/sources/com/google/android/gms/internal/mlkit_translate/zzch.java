package com.google.android.gms.internal.mlkit_translate;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Objects;

/* JADX INFO: loaded from: classes12.dex */
public final class zzch extends zzcb {
    private final Object zza;

    public zzch(Boolean bool) {
        Objects.requireNonNull(bool);
        this.zza = bool;
    }

    public zzch(Number number) {
        Objects.requireNonNull(number);
        this.zza = number;
    }

    public zzch(String str) {
        Objects.requireNonNull(str);
        this.zza = str;
    }

    private static boolean zzk(zzch zzchVar) {
        Object obj = zzchVar.zza;
        if (!(obj instanceof Number)) {
            return false;
        }
        Number number = (Number) obj;
        return (number instanceof BigInteger) || (number instanceof Long) || (number instanceof Integer) || (number instanceof Short) || (number instanceof Byte);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && zzch.class == obj.getClass()) {
            zzch zzchVar = (zzch) obj;
            if (this.zza == null) {
                return zzchVar.zza == null;
            }
            if (zzk(this) && zzk(zzchVar)) {
                if ((this.zza instanceof BigInteger) || (zzchVar.zza instanceof BigInteger)) {
                    return zzg().equals(zzchVar.zzg());
                }
                return zzd().longValue() == zzchVar.zzd().longValue();
            }
            Object obj2 = this.zza;
            if (obj2 instanceof Number) {
                Object obj3 = zzchVar.zza;
                if (obj3 instanceof Number) {
                    if ((obj2 instanceof BigDecimal) && (obj3 instanceof BigDecimal)) {
                        return zzf().compareTo(zzchVar.zzf()) == 0;
                    }
                    double dZza = zza();
                    double dZza2 = zzchVar.zza();
                    if (dZza == dZza2) {
                        return true;
                    }
                    if (Double.isNaN(dZza) && Double.isNaN(dZza2)) {
                        return true;
                    }
                }
            }
            return obj2.equals(zzchVar.zza);
        }
        return false;
    }

    public final int hashCode() {
        long jDoubleToLongBits;
        if (this.zza == null) {
            return 31;
        }
        if (zzk(this)) {
            jDoubleToLongBits = zzd().longValue();
        } else {
            Object obj = this.zza;
            if (!(obj instanceof Number)) {
                return obj.hashCode();
            }
            jDoubleToLongBits = Double.doubleToLongBits(zzd().doubleValue());
        }
        return (int) ((jDoubleToLongBits >>> 32) ^ jDoubleToLongBits);
    }

    public final double zza() {
        return this.zza instanceof Number ? zzd().doubleValue() : Double.parseDouble(zze());
    }

    public final long zzc() {
        return this.zza instanceof Number ? zzd().longValue() : Long.parseLong(zze());
    }

    public final Number zzd() {
        Object obj = this.zza;
        if (obj instanceof Number) {
            return (Number) obj;
        }
        if (obj instanceof String) {
            return new zzcm((String) obj);
        }
        throw new UnsupportedOperationException("Primitive is neither a number nor a string");
    }

    public final String zze() {
        Object obj = this.zza;
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Number) {
            return zzd().toString();
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).toString();
        }
        throw new AssertionError("Unexpected value type: ".concat(String.valueOf(obj.getClass())));
    }

    public final BigDecimal zzf() {
        Object obj = this.zza;
        return obj instanceof BigDecimal ? (BigDecimal) obj : zzcv.zza(zze());
    }

    public final BigInteger zzg() {
        Object obj = this.zza;
        if (obj instanceof BigInteger) {
            return (BigInteger) obj;
        }
        return zzk(this) ? BigInteger.valueOf(zzd().longValue()) : zzcv.zzb(zze());
    }

    public final boolean zzh() {
        Object obj = this.zza;
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : Boolean.parseBoolean(zze());
    }

    public final boolean zzi() {
        return this.zza instanceof Boolean;
    }

    public final boolean zzj() {
        return this.zza instanceof Number;
    }
}
