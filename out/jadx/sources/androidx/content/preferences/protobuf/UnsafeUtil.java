package androidx.content.preferences.protobuf;

import java.lang.reflect.Field;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes10.dex */
final class UnsafeUtil {

    /* JADX INFO: renamed from: a */
    private static final Logger f37102a = Logger.getLogger(UnsafeUtil.class.getName());

    /* JADX INFO: renamed from: b */
    private static final Unsafe f37103b = m30127G();

    /* JADX INFO: renamed from: c */
    private static final Class f37104c = Android.m29146b();

    /* JADX INFO: renamed from: d */
    private static final boolean f37105d = m30160p(Long.TYPE);

    /* JADX INFO: renamed from: e */
    private static final boolean f37106e = m30160p(Integer.TYPE);

    /* JADX INFO: renamed from: f */
    private static final MemoryAccessor f37107f = m30125E();

    /* JADX INFO: renamed from: g */
    private static final boolean f37108g = m30144X();

    /* JADX INFO: renamed from: h */
    private static final boolean f37109h = m30143W();

    /* JADX INFO: renamed from: i */
    static final long f37110i;

    /* JADX INFO: renamed from: j */
    private static final long f37111j;

    /* JADX INFO: renamed from: k */
    private static final long f37112k;

    /* JADX INFO: renamed from: l */
    private static final long f37113l;

    /* JADX INFO: renamed from: m */
    private static final long f37114m;

    /* JADX INFO: renamed from: n */
    private static final long f37115n;

    /* JADX INFO: renamed from: o */
    private static final long f37116o;

    /* JADX INFO: renamed from: p */
    private static final long f37117p;

    /* JADX INFO: renamed from: q */
    private static final long f37118q;

    /* JADX INFO: renamed from: r */
    private static final long f37119r;

    /* JADX INFO: renamed from: s */
    private static final long f37120s;

    /* JADX INFO: renamed from: t */
    private static final long f37121t;

    /* JADX INFO: renamed from: u */
    private static final long f37122u;

    /* JADX INFO: renamed from: v */
    private static final long f37123v;

    /* JADX INFO: renamed from: w */
    private static final int f37124w;

    /* JADX INFO: renamed from: x */
    static final boolean f37125x;

    /* JADX INFO: loaded from: classes5.dex */
    private static final class Android32MemoryAccessor extends MemoryAccessor {
        Android32MemoryAccessor(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: c */
        public void mo30172c(long j3, byte[] bArr, long j4, long j5) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: d */
        public void mo30173d(byte[] bArr, long j3, long j4, long j5) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: e */
        public boolean mo30174e(Object obj, long j3) {
            return UnsafeUtil.f37125x ? UnsafeUtil.m30164t(obj, j3) : UnsafeUtil.m30165u(obj, j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: f */
        public byte mo30175f(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: g */
        public byte mo30176g(Object obj, long j3) {
            return UnsafeUtil.f37125x ? UnsafeUtil.m30168x(obj, j3) : UnsafeUtil.m30169y(obj, j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: h */
        public double mo30177h(Object obj, long j3) {
            return Double.longBitsToDouble(m30188l(obj, j3));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: i */
        public float mo30178i(Object obj, long j3) {
            return Float.intBitsToFloat(m30187j(obj, j3));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: k */
        public long mo30179k(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: o */
        public void mo30180o(Object obj, long j3, boolean z2) {
            if (UnsafeUtil.f37125x) {
                UnsafeUtil.m30132L(obj, j3, z2);
            } else {
                UnsafeUtil.m30133M(obj, j3, z2);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: p */
        public void mo30181p(long j3, byte b3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: q */
        public void mo30182q(Object obj, long j3, byte b3) {
            if (UnsafeUtil.f37125x) {
                UnsafeUtil.m30136P(obj, j3, b3);
            } else {
                UnsafeUtil.m30137Q(obj, j3, b3);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: r */
        public void mo30183r(Object obj, long j3, double d3) {
            m30192u(obj, j3, Double.doubleToLongBits(d3));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: s */
        public void mo30184s(Object obj, long j3, float f3) {
            m30191t(obj, j3, Float.floatToIntBits(f3));
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    private static final class Android64MemoryAccessor extends MemoryAccessor {
        Android64MemoryAccessor(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: c */
        public void mo30172c(long j3, byte[] bArr, long j4, long j5) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: d */
        public void mo30173d(byte[] bArr, long j3, long j4, long j5) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: e */
        public boolean mo30174e(Object obj, long j3) {
            return UnsafeUtil.f37125x ? UnsafeUtil.m30164t(obj, j3) : UnsafeUtil.m30165u(obj, j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: f */
        public byte mo30175f(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: g */
        public byte mo30176g(Object obj, long j3) {
            return UnsafeUtil.f37125x ? UnsafeUtil.m30168x(obj, j3) : UnsafeUtil.m30169y(obj, j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: h */
        public double mo30177h(Object obj, long j3) {
            return Double.longBitsToDouble(m30188l(obj, j3));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: i */
        public float mo30178i(Object obj, long j3) {
            return Float.intBitsToFloat(m30187j(obj, j3));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: k */
        public long mo30179k(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: o */
        public void mo30180o(Object obj, long j3, boolean z2) {
            if (UnsafeUtil.f37125x) {
                UnsafeUtil.m30132L(obj, j3, z2);
            } else {
                UnsafeUtil.m30133M(obj, j3, z2);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: p */
        public void mo30181p(long j3, byte b3) {
            throw new UnsupportedOperationException();
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: q */
        public void mo30182q(Object obj, long j3, byte b3) {
            if (UnsafeUtil.f37125x) {
                UnsafeUtil.m30136P(obj, j3, b3);
            } else {
                UnsafeUtil.m30137Q(obj, j3, b3);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: r */
        public void mo30183r(Object obj, long j3, double d3) {
            m30192u(obj, j3, Double.doubleToLongBits(d3));
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: s */
        public void mo30184s(Object obj, long j3, float f3) {
            m30191t(obj, j3, Float.floatToIntBits(f3));
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    private static final class JvmMemoryAccessor extends MemoryAccessor {
        JvmMemoryAccessor(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: c */
        public void mo30172c(long j3, byte[] bArr, long j4, long j5) {
            this.f37126a.copyMemory((Object) null, j3, bArr, UnsafeUtil.f37110i + j4, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: d */
        public void mo30173d(byte[] bArr, long j3, long j4, long j5) {
            this.f37126a.copyMemory(bArr, UnsafeUtil.f37110i + j3, (Object) null, j4, j5);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: e */
        public boolean mo30174e(Object obj, long j3) {
            return this.f37126a.getBoolean(obj, j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: f */
        public byte mo30175f(long j3) {
            return this.f37126a.getByte(j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: g */
        public byte mo30176g(Object obj, long j3) {
            return this.f37126a.getByte(obj, j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: h */
        public double mo30177h(Object obj, long j3) {
            return this.f37126a.getDouble(obj, j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: i */
        public float mo30178i(Object obj, long j3) {
            return this.f37126a.getFloat(obj, j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: k */
        public long mo30179k(long j3) {
            return this.f37126a.getLong(j3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: o */
        public void mo30180o(Object obj, long j3, boolean z2) {
            this.f37126a.putBoolean(obj, j3, z2);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: p */
        public void mo30181p(long j3, byte b3) {
            this.f37126a.putByte(j3, b3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: q */
        public void mo30182q(Object obj, long j3, byte b3) {
            this.f37126a.putByte(obj, j3, b3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: r */
        public void mo30183r(Object obj, long j3, double d3) {
            this.f37126a.putDouble(obj, j3, d3);
        }

        @Override // androidx.datastore.preferences.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: s */
        public void mo30184s(Object obj, long j3, float f3) {
            this.f37126a.putFloat(obj, j3, f3);
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    private static abstract class MemoryAccessor {

        /* JADX INFO: renamed from: a */
        Unsafe f37126a;

        MemoryAccessor(Unsafe unsafe) {
            this.f37126a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m30185a(Class cls) {
            return this.f37126a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m30186b(Class cls) {
            return this.f37126a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo30172c(long j3, byte[] bArr, long j4, long j5);

        /* JADX INFO: renamed from: d */
        public abstract void mo30173d(byte[] bArr, long j3, long j4, long j5);

        /* JADX INFO: renamed from: e */
        public abstract boolean mo30174e(Object obj, long j3);

        /* JADX INFO: renamed from: f */
        public abstract byte mo30175f(long j3);

        /* JADX INFO: renamed from: g */
        public abstract byte mo30176g(Object obj, long j3);

        /* JADX INFO: renamed from: h */
        public abstract double mo30177h(Object obj, long j3);

        /* JADX INFO: renamed from: i */
        public abstract float mo30178i(Object obj, long j3);

        /* JADX INFO: renamed from: j */
        public final int m30187j(Object obj, long j3) {
            return this.f37126a.getInt(obj, j3);
        }

        /* JADX INFO: renamed from: k */
        public abstract long mo30179k(long j3);

        /* JADX INFO: renamed from: l */
        public final long m30188l(Object obj, long j3) {
            return this.f37126a.getLong(obj, j3);
        }

        /* JADX INFO: renamed from: m */
        public final Object m30189m(Object obj, long j3) {
            return this.f37126a.getObject(obj, j3);
        }

        /* JADX INFO: renamed from: n */
        public final long m30190n(Field field) {
            return this.f37126a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: o */
        public abstract void mo30180o(Object obj, long j3, boolean z2);

        /* JADX INFO: renamed from: p */
        public abstract void mo30181p(long j3, byte b3);

        /* JADX INFO: renamed from: q */
        public abstract void mo30182q(Object obj, long j3, byte b3);

        /* JADX INFO: renamed from: r */
        public abstract void mo30183r(Object obj, long j3, double d3);

        /* JADX INFO: renamed from: s */
        public abstract void mo30184s(Object obj, long j3, float f3);

        /* JADX INFO: renamed from: t */
        public final void m30191t(Object obj, long j3, int i3) {
            this.f37126a.putInt(obj, j3, i3);
        }

        /* JADX INFO: renamed from: u */
        public final void m30192u(Object obj, long j3, long j4) {
            this.f37126a.putLong(obj, j3, j4);
        }

        /* JADX INFO: renamed from: v */
        public final void m30193v(Object obj, long j3, Object obj2) {
            this.f37126a.putObject(obj, j3, obj2);
        }
    }

    static {
        long jM30155k = m30155k(byte[].class);
        f37110i = jM30155k;
        f37111j = m30155k(boolean[].class);
        f37112k = m30156l(boolean[].class);
        f37113l = m30155k(int[].class);
        f37114m = m30156l(int[].class);
        f37115n = m30155k(long[].class);
        f37116o = m30156l(long[].class);
        f37117p = m30155k(float[].class);
        f37118q = m30156l(float[].class);
        f37119r = m30155k(double[].class);
        f37120s = m30156l(double[].class);
        f37121t = m30155k(Object[].class);
        f37122u = m30156l(Object[].class);
        f37123v = m30162r(m30157m());
        f37124w = (int) (jM30155k & 7);
        f37125x = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: renamed from: A */
    static float m30121A(Object obj, long j3) {
        return f37107f.mo30178i(obj, j3);
    }

    /* JADX INFO: renamed from: B */
    static int m30122B(Object obj, long j3) {
        return f37107f.m30187j(obj, j3);
    }

    /* JADX INFO: renamed from: C */
    static long m30123C(long j3) {
        return f37107f.mo30179k(j3);
    }

    /* JADX INFO: renamed from: D */
    static long m30124D(Object obj, long j3) {
        return f37107f.m30188l(obj, j3);
    }

    /* JADX INFO: renamed from: E */
    private static MemoryAccessor m30125E() {
        Unsafe unsafe = f37103b;
        if (unsafe == null) {
            return null;
        }
        if (!Android.m29147c()) {
            return new JvmMemoryAccessor(unsafe);
        }
        if (f37105d) {
            return new Android64MemoryAccessor(unsafe);
        }
        if (f37106e) {
            return new Android32MemoryAccessor(unsafe);
        }
        return null;
    }

    /* JADX INFO: renamed from: F */
    static Object m30126F(Object obj, long j3) {
        return f37107f.m30189m(obj, j3);
    }

    /* JADX INFO: renamed from: G */
    static Unsafe m30127G() {
        try {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: androidx.datastore.preferences.protobuf.UnsafeUtil.1
                @Override // java.security.PrivilegedExceptionAction
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Unsafe run() throws IllegalAccessException {
                    for (Field field : Unsafe.class.getDeclaredFields()) {
                        field.setAccessible(true);
                        Object obj = field.get(null);
                        if (Unsafe.class.isInstance(obj)) {
                            return (Unsafe) Unsafe.class.cast(obj);
                        }
                    }
                    return null;
                }
            });
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: H */
    static boolean m30128H() {
        return f37109h;
    }

    /* JADX INFO: renamed from: I */
    static boolean m30129I() {
        return f37108g;
    }

    /* JADX INFO: renamed from: J */
    static long m30130J(Field field) {
        return f37107f.m30190n(field);
    }

    /* JADX INFO: renamed from: K */
    static void m30131K(Object obj, long j3, boolean z2) {
        f37107f.mo30180o(obj, j3, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static void m30132L(Object obj, long j3, boolean z2) {
        m30136P(obj, j3, z2 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public static void m30133M(Object obj, long j3, boolean z2) {
        m30137Q(obj, j3, z2 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: N */
    static void m30134N(long j3, byte b3) {
        f37107f.mo30181p(j3, b3);
    }

    /* JADX INFO: renamed from: O */
    static void m30135O(byte[] bArr, long j3, byte b3) {
        f37107f.mo30182q(bArr, f37110i + j3, b3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static void m30136P(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int iM30122B = m30122B(obj, j4);
        int i3 = ((~((int) j3)) & 3) << 3;
        m30140T(obj, j4, ((255 & b3) << i3) | (iM30122B & (~(255 << i3))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public static void m30137Q(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        m30140T(obj, j4, ((255 & b3) << i3) | (m30122B(obj, j4) & (~(255 << i3))));
    }

    /* JADX INFO: renamed from: R */
    static void m30138R(Object obj, long j3, double d3) {
        f37107f.mo30183r(obj, j3, d3);
    }

    /* JADX INFO: renamed from: S */
    static void m30139S(Object obj, long j3, float f3) {
        f37107f.mo30184s(obj, j3, f3);
    }

    /* JADX INFO: renamed from: T */
    static void m30140T(Object obj, long j3, int i3) {
        f37107f.m30191t(obj, j3, i3);
    }

    /* JADX INFO: renamed from: U */
    static void m30141U(Object obj, long j3, long j4) {
        f37107f.m30192u(obj, j3, j4);
    }

    /* JADX INFO: renamed from: V */
    static void m30142V(Object obj, long j3, Object obj2) {
        f37107f.m30193v(obj, j3, obj2);
    }

    /* JADX INFO: renamed from: W */
    private static boolean m30143W() {
        Unsafe unsafe = f37103b;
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
            if (Android.m29147c()) {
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
            f37102a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    /* JADX INFO: renamed from: X */
    private static boolean m30144X() {
        Unsafe unsafe = f37103b;
        if (unsafe == null) {
            return false;
        }
        try {
            Class<?> cls = unsafe.getClass();
            cls.getMethod("objectFieldOffset", Field.class);
            Class<?> cls2 = Long.TYPE;
            cls.getMethod("getLong", Object.class, cls2);
            if (m30157m() == null) {
                return false;
            }
            if (Android.m29147c()) {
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
            f37102a.log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
            return false;
        }
    }

    /* JADX INFO: renamed from: i */
    static long m30153i(ByteBuffer byteBuffer) {
        return f37107f.m30188l(byteBuffer, f37123v);
    }

    /* JADX INFO: renamed from: j */
    static Object m30154j(Class cls) {
        try {
            return f37103b.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* JADX INFO: renamed from: k */
    private static int m30155k(Class cls) {
        if (f37109h) {
            return f37107f.m30185a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    private static int m30156l(Class cls) {
        if (f37109h) {
            return f37107f.m30186b(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: m */
    private static Field m30157m() {
        Field fieldM30161q;
        if (Android.m29147c() && (fieldM30161q = m30161q(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM30161q;
        }
        Field fieldM30161q2 = m30161q(Buffer.class, "address");
        if (fieldM30161q2 == null || fieldM30161q2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM30161q2;
    }

    /* JADX INFO: renamed from: n */
    static void m30158n(long j3, byte[] bArr, long j4, long j5) {
        f37107f.mo30172c(j3, bArr, j4, j5);
    }

    /* JADX INFO: renamed from: o */
    static void m30159o(byte[] bArr, long j3, long j4, long j5) {
        f37107f.mo30173d(bArr, j3, j4, j5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p */
    private static boolean m30160p(Class cls) {
        if (!Android.m29147c()) {
            return false;
        }
        try {
            Class cls2 = f37104c;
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

    /* JADX INFO: renamed from: q */
    private static Field m30161q(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    private static long m30162r(Field field) {
        MemoryAccessor memoryAccessor;
        if (field == null || (memoryAccessor = f37107f) == null) {
            return -1L;
        }
        return memoryAccessor.m30190n(field);
    }

    /* JADX INFO: renamed from: s */
    static boolean m30163s(Object obj, long j3) {
        return f37107f.mo30174e(obj, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static boolean m30164t(Object obj, long j3) {
        return m30168x(obj, j3) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static boolean m30165u(Object obj, long j3) {
        return m30169y(obj, j3) != 0;
    }

    /* JADX INFO: renamed from: v */
    static byte m30166v(long j3) {
        return f37107f.mo30175f(j3);
    }

    /* JADX INFO: renamed from: w */
    static byte m30167w(byte[] bArr, long j3) {
        return f37107f.mo30176g(bArr, f37110i + j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static byte m30168x(Object obj, long j3) {
        return (byte) ((m30122B(obj, (-4) & j3) >>> ((int) (((~j3) & 3) << 3))) & 255);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static byte m30169y(Object obj, long j3) {
        return (byte) ((m30122B(obj, (-4) & j3) >>> ((int) ((j3 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: z */
    static double m30170z(Object obj, long j3) {
        return f37107f.mo30177h(obj, j3);
    }
}
