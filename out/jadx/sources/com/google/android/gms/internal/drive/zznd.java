package com.google.android.gms.internal.drive;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes9.dex */
final class zznd {
    private static final Logger logger = Logger.getLogger(zznd.class.getName());
    private static final Class<?> zzni;
    private static final boolean zzog;
    private static final Unsafe zzuc;
    private static final boolean zzvy;
    private static final boolean zzvz;
    private static final zzd zzwa;
    private static final boolean zzwb;
    private static final long zzwc;
    private static final long zzwd;
    private static final long zzwe;
    private static final long zzwf;
    private static final long zzwg;
    private static final long zzwh;
    private static final long zzwi;
    private static final long zzwj;
    private static final long zzwk;
    private static final long zzwl;
    private static final long zzwm;
    private static final long zzwn;
    private static final long zzwo;
    private static final long zzwp;
    private static final int zzwq;
    static final boolean zzwr;

    /* JADX INFO: loaded from: classes4.dex */
    static final class zza extends zzd {
        zza(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zza(Object obj, long j3, double d3) {
            zza(obj, j3, Double.doubleToLongBits(d3));
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zza(Object obj, long j3, float f3) {
            zza(obj, j3, Float.floatToIntBits(f3));
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zza(Object obj, long j3, boolean z2) {
            if (zznd.zzwr) {
                zznd.zzb(obj, j3, z2);
            } else {
                zznd.zzc(obj, j3, z2);
            }
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zze(Object obj, long j3, byte b3) {
            if (zznd.zzwr) {
                zznd.zza(obj, j3, b3);
            } else {
                zznd.zzb(obj, j3, b3);
            }
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final boolean zzl(Object obj, long j3) {
            return zznd.zzwr ? zznd.zzr(obj, j3) : zznd.zzs(obj, j3);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final float zzm(Object obj, long j3) {
            return Float.intBitsToFloat(zzj(obj, j3));
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final double zzn(Object obj, long j3) {
            return Double.longBitsToDouble(zzk(obj, j3));
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final byte zzx(Object obj, long j3) {
            return zznd.zzwr ? zznd.zzp(obj, j3) : zznd.zzq(obj, j3);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    static final class zzb extends zzd {
        zzb(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zza(Object obj, long j3, double d3) {
            zza(obj, j3, Double.doubleToLongBits(d3));
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zza(Object obj, long j3, float f3) {
            zza(obj, j3, Float.floatToIntBits(f3));
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zza(Object obj, long j3, boolean z2) {
            if (zznd.zzwr) {
                zznd.zzb(obj, j3, z2);
            } else {
                zznd.zzc(obj, j3, z2);
            }
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zze(Object obj, long j3, byte b3) {
            if (zznd.zzwr) {
                zznd.zza(obj, j3, b3);
            } else {
                zznd.zzb(obj, j3, b3);
            }
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final boolean zzl(Object obj, long j3) {
            return zznd.zzwr ? zznd.zzr(obj, j3) : zznd.zzs(obj, j3);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final float zzm(Object obj, long j3) {
            return Float.intBitsToFloat(zzj(obj, j3));
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final double zzn(Object obj, long j3) {
            return Double.longBitsToDouble(zzk(obj, j3));
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final byte zzx(Object obj, long j3) {
            return zznd.zzwr ? zznd.zzp(obj, j3) : zznd.zzq(obj, j3);
        }
    }

    /* JADX INFO: loaded from: classes2.dex */
    static final class zzc extends zzd {
        zzc(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zza(Object obj, long j3, double d3) {
            this.zzws.putDouble(obj, j3, d3);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zza(Object obj, long j3, float f3) {
            this.zzws.putFloat(obj, j3, f3);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zza(Object obj, long j3, boolean z2) {
            this.zzws.putBoolean(obj, j3, z2);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final void zze(Object obj, long j3, byte b3) {
            this.zzws.putByte(obj, j3, b3);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final boolean zzl(Object obj, long j3) {
            return this.zzws.getBoolean(obj, j3);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final float zzm(Object obj, long j3) {
            return this.zzws.getFloat(obj, j3);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final double zzn(Object obj, long j3) {
            return this.zzws.getDouble(obj, j3);
        }

        @Override // com.google.android.gms.internal.drive.zznd.zzd
        public final byte zzx(Object obj, long j3) {
            return this.zzws.getByte(obj, j3);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    static abstract class zzd {
        Unsafe zzws;

        zzd(Unsafe unsafe) {
            this.zzws = unsafe;
        }

        public abstract void zza(Object obj, long j3, double d3);

        public abstract void zza(Object obj, long j3, float f3);

        public final void zza(Object obj, long j3, int i3) {
            this.zzws.putInt(obj, j3, i3);
        }

        public final void zza(Object obj, long j3, long j4) {
            this.zzws.putLong(obj, j3, j4);
        }

        public abstract void zza(Object obj, long j3, boolean z2);

        public abstract void zze(Object obj, long j3, byte b3);

        public final int zzj(Object obj, long j3) {
            return this.zzws.getInt(obj, j3);
        }

        public final long zzk(Object obj, long j3) {
            return this.zzws.getLong(obj, j3);
        }

        public abstract boolean zzl(Object obj, long j3);

        public abstract float zzm(Object obj, long j3);

        public abstract double zzn(Object obj, long j3);

        public abstract byte zzx(Object obj, long j3);
    }

    static {
        Unsafe unsafeZzff = zzff();
        zzuc = unsafeZzff;
        zzni = zzix.zzbs();
        boolean zZzk = zzk(Long.TYPE);
        zzvy = zZzk;
        boolean zZzk2 = zzk(Integer.TYPE);
        zzvz = zZzk2;
        zzd zzcVar = null;
        if (unsafeZzff != null) {
            if (!zzix.zzbr()) {
                zzcVar = new zzc(unsafeZzff);
            } else if (zZzk) {
                zzcVar = new zzb(unsafeZzff);
            } else if (zZzk2) {
                zzcVar = new zza(unsafeZzff);
            }
        }
        zzwa = zzcVar;
        zzwb = zzfh();
        zzog = zzfg();
        long jZzi = zzi(byte[].class);
        zzwc = jZzi;
        zzwd = zzi(boolean[].class);
        zzwe = zzj(boolean[].class);
        zzwf = zzi(int[].class);
        zzwg = zzj(int[].class);
        zzwh = zzi(long[].class);
        zzwi = zzj(long[].class);
        zzwj = zzi(float[].class);
        zzwk = zzj(float[].class);
        zzwl = zzi(double[].class);
        zzwm = zzj(double[].class);
        zzwn = zzi(Object[].class);
        zzwo = zzj(Object[].class);
        Field fieldZzfi = zzfi();
        zzwp = (fieldZzfi == null || zzcVar == null) ? -1L : zzcVar.zzws.objectFieldOffset(fieldZzfi);
        zzwq = (int) (jZzi & 7);
        zzwr = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zznd() {
    }

    static byte zza(byte[] bArr, long j3) {
        return zzwa.zzx(bArr, zzwc + j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zza(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int iZzj = zzj(obj, j4);
        int i3 = ((~((int) j3)) & 3) << 3;
        zza(obj, j4, ((255 & b3) << i3) | (iZzj & (~(255 << i3))));
    }

    static void zza(Object obj, long j3, double d3) {
        zzwa.zza(obj, j3, d3);
    }

    static void zza(Object obj, long j3, float f3) {
        zzwa.zza(obj, j3, f3);
    }

    static void zza(Object obj, long j3, int i3) {
        zzwa.zza(obj, j3, i3);
    }

    static void zza(Object obj, long j3, long j4) {
        zzwa.zza(obj, j3, j4);
    }

    static void zza(Object obj, long j3, Object obj2) {
        zzwa.zzws.putObject(obj, j3, obj2);
    }

    static void zza(Object obj, long j3, boolean z2) {
        zzwa.zza(obj, j3, z2);
    }

    static void zza(byte[] bArr, long j3, byte b3) {
        zzwa.zze(bArr, zzwc + j3, b3);
    }

    private static Field zzb(Class<?> cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        zza(obj, j4, ((255 & b3) << i3) | (zzj(obj, j4) & (~(255 << i3))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzb(Object obj, long j3, boolean z2) {
        zza(obj, j3, z2 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzc(Object obj, long j3, boolean z2) {
        zzb(obj, j3, z2 ? (byte) 1 : (byte) 0);
    }

    static boolean zzfd() {
        return zzog;
    }

    static boolean zzfe() {
        return zzwb;
    }

    static Unsafe zzff() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzne());
        } catch (Throwable unused) {
            return null;
        }
    }

    private static boolean zzfg() {
        Unsafe unsafe = zzuc;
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
            if (zzix.zzbr()) {
                return true;
            }
            cls.getMethod("getByte", Object.class, cls2);
            cls.getMethod("putByte", Object.class, cls2, Byte.TYPE);
            cls.getMethod("getBoolean", Object.class, cls2);
            cls.getMethod("putBoolean", Object.class, cls2, Boolean.TYPE);
            cls.getMethod("getFloat", Object.class, cls2);
            cls.getMethod("putFloat", Object.class, cls2, Float.TYPE);
            cls.getMethod("getDouble", Object.class, cls2);
            cls.getMethod("putDouble", Object.class, cls2, Double.TYPE);
            return true;
        } catch (Throwable th) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeArrayOperations", sb.toString());
            return false;
        }
    }

    private static boolean zzfh() {
        Unsafe unsafe = zzuc;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (zzfi() == null) {
                return false;
            }
            if (zzix.zzbr()) {
                return true;
            }
            cls.getMethod("getByte", cls2);
            cls.getMethod("putByte", cls2, Byte.TYPE);
            cls.getMethod("getInt", cls2);
            cls.getMethod("putInt", cls2, Integer.TYPE);
            cls.getMethod("getLong", cls2);
            cls.getMethod("putLong", cls2, cls2);
            cls.getMethod("copyMemory", cls2, cls2, cls2);
            cls.getMethod("copyMemory", Object.class, cls2, Object.class, cls2, cls2);
            return true;
        } catch (Throwable th) {
            Logger logger2 = logger;
            Level level = Level.WARNING;
            String strValueOf = String.valueOf(th);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 71);
            sb.append("platform method missing - proto runtime falling back to safer methods: ");
            sb.append(strValueOf);
            logger2.logp(level, "com.google.protobuf.UnsafeUtil", "supportsUnsafeByteBufferOperations", sb.toString());
            return false;
        }
    }

    private static Field zzfi() {
        Field fieldZzb;
        if (zzix.zzbr() && (fieldZzb = zzb(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldZzb;
        }
        Field fieldZzb2 = zzb(Buffer.class, "address");
        if (fieldZzb2 == null || fieldZzb2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzb2;
    }

    static <T> T zzh(Class<T> cls) {
        try {
            return (T) zzuc.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    private static int zzi(Class<?> cls) {
        if (zzog) {
            return zzwa.zzws.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int zzj(Class<?> cls) {
        if (zzog) {
            return zzwa.zzws.arrayIndexScale(cls);
        }
        return -1;
    }

    static int zzj(Object obj, long j3) {
        return zzwa.zzj(obj, j3);
    }

    static long zzk(Object obj, long j3) {
        return zzwa.zzk(obj, j3);
    }

    private static boolean zzk(Class<?> cls) {
        if (!zzix.zzbr()) {
            return false;
        }
        try {
            Class<?> cls2 = zzni;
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

    static boolean zzl(Object obj, long j3) {
        return zzwa.zzl(obj, j3);
    }

    static float zzm(Object obj, long j3) {
        return zzwa.zzm(obj, j3);
    }

    static double zzn(Object obj, long j3) {
        return zzwa.zzn(obj, j3);
    }

    static Object zzo(Object obj, long j3) {
        return zzwa.zzws.getObject(obj, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzp(Object obj, long j3) {
        return (byte) (zzj(obj, (-4) & j3) >>> ((int) (((~j3) & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static byte zzq(Object obj, long j3) {
        return (byte) (zzj(obj, (-4) & j3) >>> ((int) ((j3 & 3) << 3)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzr(Object obj, long j3) {
        return zzp(obj, j3) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean zzs(Object obj, long j3) {
        return zzq(obj, j3) != 0;
    }
}
