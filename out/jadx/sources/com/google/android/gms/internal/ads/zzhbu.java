package com.google.android.gms.internal.ads;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes9.dex */
final class zzhbu {
    static final long zza;
    static final boolean zzb;
    private static final Unsafe zzc;
    private static final Class zzd;
    private static final boolean zze;
    private static final zzhbt zzf;
    private static final boolean zzg;
    private static final boolean zzh;
    private static final long zzi;

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    static {
        boolean z2;
        boolean z3;
        zzhbt zzhbtVar;
        Unsafe unsafeZzi = zzi();
        zzc = unsafeZzi;
        int i3 = zzgxc.zza;
        zzd = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zZzy = zzy(cls);
        zze = zZzy;
        boolean zZzy2 = zzy(Integer.TYPE);
        zzhbt zzhbrVar = null;
        if (unsafeZzi != null) {
            if (zZzy) {
                zzhbrVar = new zzhbs(unsafeZzi);
            } else if (zZzy2) {
                zzhbrVar = new zzhbr(unsafeZzi);
            }
        }
        zzf = zzhbrVar;
        if (zzhbrVar == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls2 = zzhbrVar.zza.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                if (zzE() == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } catch (Throwable th) {
                zzj(th);
            }
        }
        zzg = z2;
        zzhbt zzhbtVar2 = zzf;
        if (zzhbtVar2 == null) {
            z3 = false;
        } else {
            try {
                Class<?> cls3 = zzhbtVar2.zza.getClass();
                cls3.getMethod("objectFieldOffset", Field.class);
                cls3.getMethod("arrayBaseOffset", Class.class);
                cls3.getMethod("arrayIndexScale", Class.class);
                Class<?> cls4 = Long.TYPE;
                cls3.getMethod("getInt", Object.class, cls4);
                cls3.getMethod("putInt", Object.class, cls4, Integer.TYPE);
                cls3.getMethod("getLong", Object.class, cls4);
                cls3.getMethod("putLong", Object.class, cls4, cls4);
                cls3.getMethod("getObject", Object.class, cls4);
                cls3.getMethod("putObject", Object.class, cls4, Object.class);
                z3 = true;
            } catch (Throwable th2) {
                zzj(th2);
                z3 = false;
            }
        }
        zzh = z3;
        zza = zzC(byte[].class);
        zzC(boolean[].class);
        zzD(boolean[].class);
        zzC(int[].class);
        zzD(int[].class);
        zzC(long[].class);
        zzD(long[].class);
        zzC(float[].class);
        zzD(float[].class);
        zzC(double[].class);
        zzD(double[].class);
        zzC(Object[].class);
        zzD(Object[].class);
        Field fieldZzE = zzE();
        long jObjectFieldOffset = -1;
        if (fieldZzE != null && (zzhbtVar = zzf) != null) {
            jObjectFieldOffset = zzhbtVar.zza.objectFieldOffset(fieldZzE);
        }
        zzi = jObjectFieldOffset;
        zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzhbu() {
    }

    static boolean zzA() {
        return zzh;
    }

    static boolean zzB() {
        return zzg;
    }

    private static int zzC(Class cls) {
        if (zzh) {
            return zzf.zza.arrayBaseOffset(cls);
        }
        return -1;
    }

    private static int zzD(Class cls) {
        if (zzh) {
            return zzf.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zzE() {
        int i3 = zzgxc.zza;
        Field fieldZzF = zzF(Buffer.class, "effectiveDirectAddress");
        if (fieldZzF != null) {
            return fieldZzF;
        }
        Field fieldZzF2 = zzF(Buffer.class, "address");
        if (fieldZzF2 == null || fieldZzF2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzF2;
    }

    private static Field zzF(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzG(Object obj, long j3, byte b3) {
        zzhbt zzhbtVar = zzf;
        long j4 = (-4) & j3;
        int i3 = zzhbtVar.zza.getInt(obj, j4);
        int i4 = ((~((int) j3)) & 3) << 3;
        zzhbtVar.zza.putInt(obj, j4, ((255 & b3) << i4) | (i3 & (~(255 << i4))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzH(Object obj, long j3, byte b3) {
        zzhbt zzhbtVar = zzf;
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        zzhbtVar.zza.putInt(obj, j4, ((255 & b3) << i3) | (zzhbtVar.zza.getInt(obj, j4) & (~(255 << i3))));
    }

    static byte zza(long j3) {
        return zzf.zza(j3);
    }

    static double zzb(Object obj, long j3) {
        return zzf.zzb(obj, j3);
    }

    static float zzc(Object obj, long j3) {
        return zzf.zzc(obj, j3);
    }

    static int zzd(Object obj, long j3) {
        return zzf.zza.getInt(obj, j3);
    }

    static long zze(ByteBuffer byteBuffer) {
        zzhbt zzhbtVar = zzf;
        return zzhbtVar.zza.getLong(byteBuffer, zzi);
    }

    static long zzf(Object obj, long j3) {
        return zzf.zza.getLong(obj, j3);
    }

    static Object zzg(Class cls) {
        try {
            return zzc.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    static Object zzh(Object obj, long j3) {
        return zzf.zza.getObject(obj, j3);
    }

    static Unsafe zzi() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzhbq());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void zzj(Throwable th) {
        Logger.getLogger(zzhbu.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void zzo(long j3, byte[] bArr, long j4, long j5) {
        zzf.zzd(j3, bArr, j4, j5);
    }

    static void zzp(Object obj, long j3, boolean z2) {
        zzf.zze(obj, j3, z2);
    }

    static void zzq(byte[] bArr, long j3, byte b3) {
        zzf.zzf(bArr, zza + j3, b3);
    }

    static void zzr(Object obj, long j3, double d3) {
        zzf.zzg(obj, j3, d3);
    }

    static void zzs(Object obj, long j3, float f3) {
        zzf.zzh(obj, j3, f3);
    }

    static void zzt(Object obj, long j3, int i3) {
        zzf.zza.putInt(obj, j3, i3);
    }

    static void zzu(Object obj, long j3, long j4) {
        zzf.zza.putLong(obj, j3, j4);
    }

    static void zzv(Object obj, long j3, Object obj2) {
        zzf.zza.putObject(obj, j3, obj2);
    }

    static /* bridge */ /* synthetic */ boolean zzw(Object obj, long j3) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j3) >>> ((int) (((~j3) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean zzx(Object obj, long j3) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j3) >>> ((int) ((j3 & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zzy(Class cls) {
        int i3 = zzgxc.zza;
        try {
            Class cls2 = zzd;
            Class cls3 = Boolean.TYPE;
            cls2.getMethod("peekLong", cls, cls3);
            cls2.getMethod("pokeLong", cls, Long.TYPE, cls3);
            Class cls4 = Integer.TYPE;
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

    static boolean zzz(Object obj, long j3) {
        return zzf.zzi(obj, j3);
    }
}
