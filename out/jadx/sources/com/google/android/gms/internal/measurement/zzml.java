package com.google.android.gms.internal.measurement;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes14.dex */
final class zzml {
    static final boolean zza;
    private static final Unsafe zzb;
    private static final Class<?> zzc;
    private static final boolean zzd;
    private static final boolean zze;
    private static final zzb zzf;
    private static final boolean zzg;
    private static final boolean zzh;
    private static final long zzi;

    /* JADX INFO: loaded from: classes3.dex */
    private static final class zza extends zzb {
        zza(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final double zza(Object obj, long j3) {
            return Double.longBitsToDouble(zze(obj, j3));
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final void zza(Object obj, long j3, byte b3) {
            if (zzml.zza) {
                zzml.zzc(obj, j3, b3);
            } else {
                zzml.zzd(obj, j3, b3);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final void zza(Object obj, long j3, double d3) {
            zza(obj, j3, Double.doubleToLongBits(d3));
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final void zza(Object obj, long j3, float f3) {
            zza(obj, j3, Float.floatToIntBits(f3));
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final void zza(Object obj, long j3, boolean z2) {
            if (zzml.zza) {
                zzml.zza(obj, j3, z2);
            } else {
                zzml.zzb(obj, j3, z2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final float zzb(Object obj, long j3) {
            return Float.intBitsToFloat(zzd(obj, j3));
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final boolean zzc(Object obj, long j3) {
            return zzml.zza ? zzml.zzf(obj, j3) : zzml.zzg(obj, j3);
        }
    }

    private static abstract class zzb {
        Unsafe zza;

        zzb(Unsafe unsafe) {
            this.zza = unsafe;
        }

        public abstract double zza(Object obj, long j3);

        public abstract void zza(Object obj, long j3, byte b3);

        public abstract void zza(Object obj, long j3, double d3);

        public abstract void zza(Object obj, long j3, float f3);

        public final void zza(Object obj, long j3, int i3) {
            this.zza.putInt(obj, j3, i3);
        }

        public final void zza(Object obj, long j3, long j4) {
            this.zza.putLong(obj, j3, j4);
        }

        public abstract void zza(Object obj, long j3, boolean z2);

        public final boolean zza() {
            Unsafe unsafe = this.zza;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("arrayBaseOffset", Class.class);
                cls.getMethod("arrayIndexScale", Class.class);
                Class<?> cls2 = Long.TYPE;
                cls.getMethod("getInt", Object.class, cls2);
                cls.getMethod("putInt", Object.class, cls2, Integer.TYPE);
                cls.getMethod("getLong", Object.class, cls2);
                cls.getMethod("putLong", Object.class, cls2, cls2);
                cls.getMethod("getObject", Object.class, cls2);
                cls.getMethod("putObject", Object.class, cls2, Object.class);
                return true;
            } catch (Throwable th) {
                zzml.zza(th);
                return false;
            }
        }

        public abstract float zzb(Object obj, long j3);

        public final boolean zzb() {
            Unsafe unsafe = this.zza;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return zzml.zze() != null;
            } catch (Throwable th) {
                zzml.zza(th);
                return false;
            }
        }

        public abstract boolean zzc(Object obj, long j3);

        public final int zzd(Object obj, long j3) {
            return this.zza.getInt(obj, j3);
        }

        public final long zze(Object obj, long j3) {
            return this.zza.getLong(obj, j3);
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static final class zzc extends zzb {
        zzc(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final double zza(Object obj, long j3) {
            return Double.longBitsToDouble(zze(obj, j3));
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final void zza(Object obj, long j3, byte b3) {
            if (zzml.zza) {
                zzml.zzc(obj, j3, b3);
            } else {
                zzml.zzd(obj, j3, b3);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final void zza(Object obj, long j3, double d3) {
            zza(obj, j3, Double.doubleToLongBits(d3));
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final void zza(Object obj, long j3, float f3) {
            zza(obj, j3, Float.floatToIntBits(f3));
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final void zza(Object obj, long j3, boolean z2) {
            if (zzml.zza) {
                zzml.zza(obj, j3, z2);
            } else {
                zzml.zzb(obj, j3, z2);
            }
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final float zzb(Object obj, long j3) {
            return Float.intBitsToFloat(zzd(obj, j3));
        }

        @Override // com.google.android.gms.internal.measurement.zzml.zzb
        public final boolean zzc(Object obj, long j3) {
            return zzml.zza ? zzml.zzf(obj, j3) : zzml.zzg(obj, j3);
        }
    }

    /* JADX WARN: Code duplicated, block: B:8:0x002e  */
    static {
        zzb zzaVar;
        Unsafe unsafeZzb = zzb();
        zzb = unsafeZzb;
        zzc = zzih.zza();
        boolean zZzd = zzd(Long.TYPE);
        zzd = zZzd;
        boolean zZzd2 = zzd(Integer.TYPE);
        zze = zZzd2;
        if (unsafeZzb == null) {
            zzaVar = null;
        } else if (zZzd) {
            zzaVar = new zzc(unsafeZzb);
        } else if (zZzd2) {
            zzaVar = new zza(unsafeZzb);
        } else {
            zzaVar = null;
        }
        zzf = zzaVar;
        zzg = zzaVar == null ? false : zzaVar.zzb();
        zzh = zzaVar == null ? false : zzaVar.zza();
        zzi = zzb(byte[].class);
        zzb(boolean[].class);
        zzc(boolean[].class);
        zzb(int[].class);
        zzc(int[].class);
        zzb(long[].class);
        zzc(long[].class);
        zzb(float[].class);
        zzc(float[].class);
        zzb(double[].class);
        zzc(double[].class);
        zzb(Object[].class);
        zzc(Object[].class);
        Field fieldZze = zze();
        if (fieldZze != null && zzaVar != null) {
            zzaVar.zza.objectFieldOffset(fieldZze);
        }
        zza = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzml() {
    }

    static double zza(Object obj, long j3) {
        return zzf.zza(obj, j3);
    }

    static <T> T zza(Class<T> cls) {
        try {
            return (T) zzb.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    private static Field zza(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    static void zza(Object obj, long j3, double d3) {
        zzf.zza(obj, j3, d3);
    }

    static void zza(Object obj, long j3, float f3) {
        zzf.zza(obj, j3, f3);
    }

    static void zza(Object obj, long j3, int i3) {
        zzf.zza(obj, j3, i3);
    }

    static void zza(Object obj, long j3, long j4) {
        zzf.zza(obj, j3, j4);
    }

    static void zza(Object obj, long j3, Object obj2) {
        zzf.zza.putObject(obj, j3, obj2);
    }

    static /* synthetic */ void zza(Object obj, long j3, boolean z2) {
        zzc(obj, j3, z2 ? (byte) 1 : (byte) 0);
    }

    static /* synthetic */ void zza(Throwable th) {
        Logger.getLogger(zzml.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: " + String.valueOf(th));
    }

    static void zza(byte[] bArr, long j3, byte b3) {
        zzf.zza((Object) bArr, zzi + j3, b3);
    }

    static float zzb(Object obj, long j3) {
        return zzf.zzb(obj, j3);
    }

    private static int zzb(Class<?> cls) {
        if (zzh) {
            return zzf.zza.arrayBaseOffset(cls);
        }
        return -1;
    }

    static Unsafe zzb() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzmn());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* synthetic */ void zzb(Object obj, long j3, boolean z2) {
        zzd(obj, j3, z2 ? (byte) 1 : (byte) 0);
    }

    private static int zzc(Class<?> cls) {
        if (zzh) {
            return zzf.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    static int zzc(Object obj, long j3) {
        return zzf.zzd(obj, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzc(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int iZzc = zzc(obj, j4);
        int i3 = ((~((int) j3)) & 3) << 3;
        zza(obj, j4, ((255 & b3) << i3) | (iZzc & (~(255 << i3))));
    }

    static void zzc(Object obj, long j3, boolean z2) {
        zzf.zza(obj, j3, z2);
    }

    static boolean zzc() {
        return zzh;
    }

    static long zzd(Object obj, long j3) {
        return zzf.zze(obj, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzd(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        zza(obj, j4, ((255 & b3) << i3) | (zzc(obj, j4) & (~(255 << i3))));
    }

    static boolean zzd() {
        return zzg;
    }

    private static boolean zzd(Class<?> cls) {
        try {
            Class<?> cls2 = zzc;
            Class<?> cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class<?> cls4 = Integer.TYPE;
            cls2.getMethod("pokeInt", cls, cls4, cls3);
            cls2.getMethod("peekInt", cls, cls3);
            cls2.getMethod("pokeByte", cls, Byte.TYPE);
            cls2.getMethod("peekByte", cls);
            cls2.getMethod("pokeByteArray", cls, byte[].class, cls4, cls4);
            cls2.getMethod("peekByteArray", cls, byte[].class, cls4, cls4);
            return true;
        } catch (Throwable unused) {
            return false;
        }
    }

    static Object zze(Object obj, long j3) {
        return zzf.zza.getObject(obj, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Field zze() {
        Field fieldZza = zza((Class<?>) Buffer.class, "effectiveDirectAddress");
        if (fieldZza != null) {
            return fieldZza;
        }
        Field fieldZza2 = zza((Class<?>) Buffer.class, "address");
        if (fieldZza2 == null || fieldZza2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZza2;
    }

    static /* synthetic */ boolean zzf(Object obj, long j3) {
        return ((byte) (zzc(obj, (-4) & j3) >>> ((int) (((~j3) & 3) << 3)))) != 0;
    }

    static /* synthetic */ boolean zzg(Object obj, long j3) {
        return ((byte) (zzc(obj, (-4) & j3) >>> ((int) ((j3 & 3) << 3)))) != 0;
    }

    static boolean zzh(Object obj, long j3) {
        return zzf.zzc(obj, j3);
    }
}
