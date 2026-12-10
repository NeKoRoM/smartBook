package com.google.android.gms.internal.play_billing;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.util.logging.Level;
import java.util.logging.Logger;
import libcore.io.Memory;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes8.dex */
final class zzjq {
    static final long zza;
    static final boolean zzb;
    private static final Unsafe zzc;
    private static final Class zzd;
    private static final boolean zze;
    private static final zzjp zzf;
    private static final boolean zzg;
    private static final boolean zzh;

    /* JADX WARN: Code duplicated, block: B:11:0x003f  */
    static {
        boolean z2;
        boolean z3;
        zzjp zzjpVar;
        Unsafe unsafeZzg = zzg();
        zzc = unsafeZzg;
        int i3 = zzfy.zza;
        zzd = Memory.class;
        Class<?> cls = Long.TYPE;
        boolean zZzv = zzv(cls);
        zze = zZzv;
        boolean zZzv2 = zzv(Integer.TYPE);
        zzjp zzjnVar = null;
        if (unsafeZzg != null) {
            if (zZzv) {
                zzjnVar = new zzjo(unsafeZzg);
            } else if (zZzv2) {
                zzjnVar = new zzjn(unsafeZzg);
            }
        }
        zzf = zzjnVar;
        if (zzjnVar == null) {
            z2 = false;
        } else {
            try {
                Class<?> cls2 = zzjnVar.zza.getClass();
                cls2.getMethod("objectFieldOffset", Field.class);
                cls2.getMethod("getLong", Object.class, cls);
                if (zzB() == null) {
                    z2 = false;
                } else {
                    z2 = true;
                }
            } catch (Throwable th) {
                zzh(th);
            }
        }
        zzg = z2;
        zzjp zzjpVar2 = zzf;
        if (zzjpVar2 == null) {
            z3 = false;
        } else {
            try {
                Class<?> cls3 = zzjpVar2.zza.getClass();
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
                zzh(th2);
                z3 = false;
            }
        }
        zzh = z3;
        zza = zzz(byte[].class);
        zzz(boolean[].class);
        zzA(boolean[].class);
        zzz(int[].class);
        zzA(int[].class);
        zzz(long[].class);
        zzA(long[].class);
        zzz(float[].class);
        zzA(float[].class);
        zzz(double[].class);
        zzA(double[].class);
        zzz(Object[].class);
        zzA(Object[].class);
        Field fieldZzB = zzB();
        if (fieldZzB != null && (zzjpVar = zzf) != null) {
            zzjpVar.zza.objectFieldOffset(fieldZzB);
        }
        zzb = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    private zzjq() {
    }

    private static int zzA(Class cls) {
        if (zzh) {
            return zzf.zza.arrayIndexScale(cls);
        }
        return -1;
    }

    private static Field zzB() {
        int i3 = zzfy.zza;
        Field fieldZzC = zzC(Buffer.class, "effectiveDirectAddress");
        if (fieldZzC != null) {
            return fieldZzC;
        }
        Field fieldZzC2 = zzC(Buffer.class, "address");
        if (fieldZzC2 == null || fieldZzC2.getType() != Long.TYPE) {
            return null;
        }
        return fieldZzC2;
    }

    private static Field zzC(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzD(Object obj, long j3, byte b3) {
        zzjp zzjpVar = zzf;
        long j4 = (-4) & j3;
        int i3 = zzjpVar.zza.getInt(obj, j4);
        int i4 = ((~((int) j3)) & 3) << 3;
        zzjpVar.zza.putInt(obj, j4, ((255 & b3) << i4) | (i3 & (~(255 << i4))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzE(Object obj, long j3, byte b3) {
        zzjp zzjpVar = zzf;
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        zzjpVar.zza.putInt(obj, j4, ((255 & b3) << i3) | (zzjpVar.zza.getInt(obj, j4) & (~(255 << i3))));
    }

    static double zza(Object obj, long j3) {
        return zzf.zza(obj, j3);
    }

    static float zzb(Object obj, long j3) {
        return zzf.zzb(obj, j3);
    }

    static int zzc(Object obj, long j3) {
        return zzf.zza.getInt(obj, j3);
    }

    static long zzd(Object obj, long j3) {
        return zzf.zza.getLong(obj, j3);
    }

    static Object zze(Class cls) {
        try {
            return zzc.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    static Object zzf(Object obj, long j3) {
        return zzf.zza.getObject(obj, j3);
    }

    static Unsafe zzg() {
        try {
            return (Unsafe) AccessController.doPrivileged(new zzjm());
        } catch (Throwable unused) {
            return null;
        }
    }

    static /* bridge */ /* synthetic */ void zzh(Throwable th) {
        Logger.getLogger(zzjq.class.getName()).logp(Level.WARNING, "com.google.protobuf.UnsafeUtil", "logMissingMethod", "platform method missing - proto runtime falling back to safer methods: ".concat(th.toString()));
    }

    static void zzm(Object obj, long j3, boolean z2) {
        zzf.zzc(obj, j3, z2);
    }

    static void zzn(byte[] bArr, long j3, byte b3) {
        zzf.zzd(bArr, zza + j3, b3);
    }

    static void zzo(Object obj, long j3, double d3) {
        zzf.zze(obj, j3, d3);
    }

    static void zzp(Object obj, long j3, float f3) {
        zzf.zzf(obj, j3, f3);
    }

    static void zzq(Object obj, long j3, int i3) {
        zzf.zza.putInt(obj, j3, i3);
    }

    static void zzr(Object obj, long j3, long j4) {
        zzf.zza.putLong(obj, j3, j4);
    }

    static void zzs(Object obj, long j3, Object obj2) {
        zzf.zza.putObject(obj, j3, obj2);
    }

    static /* bridge */ /* synthetic */ boolean zzt(Object obj, long j3) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j3) >>> ((int) (((~j3) & 3) << 3))) & 255)) != 0;
    }

    static /* bridge */ /* synthetic */ boolean zzu(Object obj, long j3) {
        return ((byte) ((zzf.zza.getInt(obj, (-4) & j3) >>> ((int) ((j3 & 3) << 3))) & 255)) != 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static boolean zzv(Class cls) {
        int i3 = zzfy.zza;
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

    static boolean zzw(Object obj, long j3) {
        return zzf.zzg(obj, j3);
    }

    static boolean zzx() {
        return zzh;
    }

    static boolean zzy() {
        return zzg;
    }

    private static int zzz(Class cls) {
        if (zzh) {
            return zzf.zza.arrayBaseOffset(cls);
        }
        return -1;
    }
}
