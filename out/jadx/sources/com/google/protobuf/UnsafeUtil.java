package com.google.protobuf;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedExceptionAction;
import java.util.logging.Level;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes9.dex */
final class UnsafeUtil {

    /* JADX INFO: renamed from: a */
    private static final Unsafe f94001a = m88727I();

    /* JADX INFO: renamed from: b */
    private static final Class f94002b = Android.m87994b();

    /* JADX INFO: renamed from: c */
    private static final boolean f94003c = m88763r(Long.TYPE);

    /* JADX INFO: renamed from: d */
    private static final boolean f94004d = m88763r(Integer.TYPE);

    /* JADX INFO: renamed from: e */
    private static final MemoryAccessor f94005e = m88725G();

    /* JADX INFO: renamed from: f */
    private static final boolean f94006f = m88746a0();

    /* JADX INFO: renamed from: g */
    private static final boolean f94007g = m88744Z();

    /* JADX INFO: renamed from: h */
    static final long f94008h;

    /* JADX INFO: renamed from: i */
    private static final long f94009i;

    /* JADX INFO: renamed from: j */
    private static final long f94010j;

    /* JADX INFO: renamed from: k */
    private static final long f94011k;

    /* JADX INFO: renamed from: l */
    private static final long f94012l;

    /* JADX INFO: renamed from: m */
    private static final long f94013m;

    /* JADX INFO: renamed from: n */
    private static final long f94014n;

    /* JADX INFO: renamed from: o */
    private static final long f94015o;

    /* JADX INFO: renamed from: p */
    private static final long f94016p;

    /* JADX INFO: renamed from: q */
    private static final long f94017q;

    /* JADX INFO: renamed from: r */
    private static final long f94018r;

    /* JADX INFO: renamed from: s */
    private static final long f94019s;

    /* JADX INFO: renamed from: t */
    private static final long f94020t;

    /* JADX INFO: renamed from: u */
    private static final long f94021u;

    /* JADX INFO: renamed from: v */
    private static final int f94022v;

    /* JADX INFO: renamed from: w */
    static final boolean f94023w;

    /* JADX INFO: loaded from: classes.dex */
    private static final class Android32MemoryAccessor extends MemoryAccessor {
        Android32MemoryAccessor(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: c */
        public void mo88773c(long j3, byte[] bArr, long j4, long j5) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: d */
        public void mo88774d(byte[] bArr, long j3, long j4, long j5) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: e */
        public boolean mo88775e(Object obj, long j3) {
            return UnsafeUtil.f94023w ? UnsafeUtil.m88767v(obj, j3) : UnsafeUtil.m88768w(obj, j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: f */
        public byte mo88776f(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: g */
        public byte mo88777g(Object obj, long j3) {
            return UnsafeUtil.f94023w ? UnsafeUtil.m88771z(obj, j3) : UnsafeUtil.m88719A(obj, j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: h */
        public double mo88778h(Object obj, long j3) {
            return Double.longBitsToDouble(m88791l(obj, j3));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: i */
        public float mo88779i(Object obj, long j3) {
            return Float.intBitsToFloat(m88790j(obj, j3));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: k */
        public long mo88780k(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: o */
        public void mo88781o(Object obj, long j3, boolean z2) {
            if (UnsafeUtil.f94023w) {
                UnsafeUtil.m88733O(obj, j3, z2);
            } else {
                UnsafeUtil.m88734P(obj, j3, z2);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: p */
        public void mo88782p(long j3, byte b3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: q */
        public void mo88783q(Object obj, long j3, byte b3) {
            if (UnsafeUtil.f94023w) {
                UnsafeUtil.m88737S(obj, j3, b3);
            } else {
                UnsafeUtil.m88738T(obj, j3, b3);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: r */
        public void mo88784r(Object obj, long j3, double d3) {
            m88795u(obj, j3, Double.doubleToLongBits(d3));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: s */
        public void mo88785s(Object obj, long j3, float f3) {
            m88794t(obj, j3, Float.floatToIntBits(f3));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: x */
        public boolean mo88786x() {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    private static final class Android64MemoryAccessor extends MemoryAccessor {
        Android64MemoryAccessor(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: c */
        public void mo88773c(long j3, byte[] bArr, long j4, long j5) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: d */
        public void mo88774d(byte[] bArr, long j3, long j4, long j5) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: e */
        public boolean mo88775e(Object obj, long j3) {
            return UnsafeUtil.f94023w ? UnsafeUtil.m88767v(obj, j3) : UnsafeUtil.m88768w(obj, j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: f */
        public byte mo88776f(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: g */
        public byte mo88777g(Object obj, long j3) {
            return UnsafeUtil.f94023w ? UnsafeUtil.m88771z(obj, j3) : UnsafeUtil.m88719A(obj, j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: h */
        public double mo88778h(Object obj, long j3) {
            return Double.longBitsToDouble(m88791l(obj, j3));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: i */
        public float mo88779i(Object obj, long j3) {
            return Float.intBitsToFloat(m88790j(obj, j3));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: k */
        public long mo88780k(long j3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: o */
        public void mo88781o(Object obj, long j3, boolean z2) {
            if (UnsafeUtil.f94023w) {
                UnsafeUtil.m88733O(obj, j3, z2);
            } else {
                UnsafeUtil.m88734P(obj, j3, z2);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: p */
        public void mo88782p(long j3, byte b3) {
            throw new UnsupportedOperationException();
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: q */
        public void mo88783q(Object obj, long j3, byte b3) {
            if (UnsafeUtil.f94023w) {
                UnsafeUtil.m88737S(obj, j3, b3);
            } else {
                UnsafeUtil.m88738T(obj, j3, b3);
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: r */
        public void mo88784r(Object obj, long j3, double d3) {
            m88795u(obj, j3, Double.doubleToLongBits(d3));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: s */
        public void mo88785s(Object obj, long j3, float f3) {
            m88794t(obj, j3, Float.floatToIntBits(f3));
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: x */
        public boolean mo88786x() {
            return false;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    private static final class JvmMemoryAccessor extends MemoryAccessor {
        JvmMemoryAccessor(Unsafe unsafe) {
            super(unsafe);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: c */
        public void mo88773c(long j3, byte[] bArr, long j4, long j5) {
            this.f94024a.copyMemory((Object) null, j3, bArr, UnsafeUtil.f94008h + j4, j5);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: d */
        public void mo88774d(byte[] bArr, long j3, long j4, long j5) {
            this.f94024a.copyMemory(bArr, UnsafeUtil.f94008h + j3, (Object) null, j4, j5);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: e */
        public boolean mo88775e(Object obj, long j3) {
            return this.f94024a.getBoolean(obj, j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: f */
        public byte mo88776f(long j3) {
            return this.f94024a.getByte(j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: g */
        public byte mo88777g(Object obj, long j3) {
            return this.f94024a.getByte(obj, j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: h */
        public double mo88778h(Object obj, long j3) {
            return this.f94024a.getDouble(obj, j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: i */
        public float mo88779i(Object obj, long j3) {
            return this.f94024a.getFloat(obj, j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: k */
        public long mo88780k(long j3) {
            return this.f94024a.getLong(j3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: o */
        public void mo88781o(Object obj, long j3, boolean z2) {
            this.f94024a.putBoolean(obj, j3, z2);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: p */
        public void mo88782p(long j3, byte b3) {
            this.f94024a.putByte(j3, b3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: q */
        public void mo88783q(Object obj, long j3, byte b3) {
            this.f94024a.putByte(obj, j3, b3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: r */
        public void mo88784r(Object obj, long j3, double d3) {
            this.f94024a.putDouble(obj, j3, d3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: s */
        public void mo88785s(Object obj, long j3, float f3) {
            this.f94024a.putFloat(obj, j3, f3);
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: w */
        public boolean mo88787w() {
            if (!super.mo88787w()) {
                return false;
            }
            try {
                Class<?> cls = this.f94024a.getClass();
                Class<?> cls2 = Long.TYPE;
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
                UnsafeUtil.m88730L(th);
                return false;
            }
        }

        @Override // com.google.protobuf.UnsafeUtil.MemoryAccessor
        /* JADX INFO: renamed from: x */
        public boolean mo88786x() {
            if (!super.mo88786x()) {
                return false;
            }
            try {
                Class<?> cls = this.f94024a.getClass();
                Class<?> cls2 = Long.TYPE;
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
                UnsafeUtil.m88730L(th);
                return false;
            }
        }
    }

    private static abstract class MemoryAccessor {

        /* JADX INFO: renamed from: a */
        Unsafe f94024a;

        MemoryAccessor(Unsafe unsafe) {
            this.f94024a = unsafe;
        }

        /* JADX INFO: renamed from: a */
        public final int m88788a(Class cls) {
            return this.f94024a.arrayBaseOffset(cls);
        }

        /* JADX INFO: renamed from: b */
        public final int m88789b(Class cls) {
            return this.f94024a.arrayIndexScale(cls);
        }

        /* JADX INFO: renamed from: c */
        public abstract void mo88773c(long j3, byte[] bArr, long j4, long j5);

        /* JADX INFO: renamed from: d */
        public abstract void mo88774d(byte[] bArr, long j3, long j4, long j5);

        /* JADX INFO: renamed from: e */
        public abstract boolean mo88775e(Object obj, long j3);

        /* JADX INFO: renamed from: f */
        public abstract byte mo88776f(long j3);

        /* JADX INFO: renamed from: g */
        public abstract byte mo88777g(Object obj, long j3);

        /* JADX INFO: renamed from: h */
        public abstract double mo88778h(Object obj, long j3);

        /* JADX INFO: renamed from: i */
        public abstract float mo88779i(Object obj, long j3);

        /* JADX INFO: renamed from: j */
        public final int m88790j(Object obj, long j3) {
            return this.f94024a.getInt(obj, j3);
        }

        /* JADX INFO: renamed from: k */
        public abstract long mo88780k(long j3);

        /* JADX INFO: renamed from: l */
        public final long m88791l(Object obj, long j3) {
            return this.f94024a.getLong(obj, j3);
        }

        /* JADX INFO: renamed from: m */
        public final Object m88792m(Object obj, long j3) {
            return this.f94024a.getObject(obj, j3);
        }

        /* JADX INFO: renamed from: n */
        public final long m88793n(java.lang.reflect.Field field) {
            return this.f94024a.objectFieldOffset(field);
        }

        /* JADX INFO: renamed from: o */
        public abstract void mo88781o(Object obj, long j3, boolean z2);

        /* JADX INFO: renamed from: p */
        public abstract void mo88782p(long j3, byte b3);

        /* JADX INFO: renamed from: q */
        public abstract void mo88783q(Object obj, long j3, byte b3);

        /* JADX INFO: renamed from: r */
        public abstract void mo88784r(Object obj, long j3, double d3);

        /* JADX INFO: renamed from: s */
        public abstract void mo88785s(Object obj, long j3, float f3);

        /* JADX INFO: renamed from: t */
        public final void m88794t(Object obj, long j3, int i3) {
            this.f94024a.putInt(obj, j3, i3);
        }

        /* JADX INFO: renamed from: u */
        public final void m88795u(Object obj, long j3, long j4) {
            this.f94024a.putLong(obj, j3, j4);
        }

        /* JADX INFO: renamed from: v */
        public final void m88796v(Object obj, long j3, Object obj2) {
            this.f94024a.putObject(obj, j3, obj2);
        }

        /* JADX INFO: renamed from: w */
        public boolean mo88787w() {
            Unsafe unsafe = this.f94024a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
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
                UnsafeUtil.m88730L(th);
                return false;
            }
        }

        /* JADX INFO: renamed from: x */
        public boolean mo88786x() {
            Unsafe unsafe = this.f94024a;
            if (unsafe == null) {
                return false;
            }
            try {
                Class<?> cls = unsafe.getClass();
                cls.getMethod("objectFieldOffset", java.lang.reflect.Field.class);
                cls.getMethod("getLong", Object.class, Long.TYPE);
                return UnsafeUtil.m88760o() != null;
            } catch (Throwable th) {
                UnsafeUtil.m88730L(th);
                return false;
            }
        }
    }

    static {
        long jM88758m = m88758m(byte[].class);
        f94008h = jM88758m;
        f94009i = m88758m(boolean[].class);
        f94010j = m88759n(boolean[].class);
        f94011k = m88758m(int[].class);
        f94012l = m88759n(int[].class);
        f94013m = m88758m(long[].class);
        f94014n = m88759n(long[].class);
        f94015o = m88758m(float[].class);
        f94016p = m88759n(float[].class);
        f94017q = m88758m(double[].class);
        f94018r = m88759n(double[].class);
        f94019s = m88758m(Object[].class);
        f94020t = m88759n(Object[].class);
        f94021u = m88765t(m88760o());
        f94022v = (int) (jM88758m & 7);
        f94023w = ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static byte m88719A(Object obj, long j3) {
        return (byte) ((m88722D(obj, (-4) & j3) >>> ((int) ((j3 & 3) << 3))) & 255);
    }

    /* JADX INFO: renamed from: B */
    static double m88720B(Object obj, long j3) {
        return f94005e.mo88778h(obj, j3);
    }

    /* JADX INFO: renamed from: C */
    static float m88721C(Object obj, long j3) {
        return f94005e.mo88779i(obj, j3);
    }

    /* JADX INFO: renamed from: D */
    static int m88722D(Object obj, long j3) {
        return f94005e.m88790j(obj, j3);
    }

    /* JADX INFO: renamed from: E */
    static long m88723E(long j3) {
        return f94005e.mo88780k(j3);
    }

    /* JADX INFO: renamed from: F */
    static long m88724F(Object obj, long j3) {
        return f94005e.m88791l(obj, j3);
    }

    /* JADX INFO: renamed from: G */
    private static MemoryAccessor m88725G() {
        Unsafe unsafe = f94001a;
        if (unsafe == null) {
            return null;
        }
        if (!Android.m87995c()) {
            return new JvmMemoryAccessor(unsafe);
        }
        if (f94003c) {
            return new Android64MemoryAccessor(unsafe);
        }
        if (f94004d) {
            return new Android32MemoryAccessor(unsafe);
        }
        return null;
    }

    /* JADX INFO: renamed from: H */
    static Object m88726H(Object obj, long j3) {
        return f94005e.m88792m(obj, j3);
    }

    /* JADX INFO: renamed from: I */
    static Unsafe m88727I() {
        try {
            return (Unsafe) AccessController.doPrivileged(new PrivilegedExceptionAction<Unsafe>() { // from class: com.google.protobuf.UnsafeUtil.1
                @Override // java.security.PrivilegedExceptionAction
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public Unsafe run() throws IllegalAccessException {
                    for (java.lang.reflect.Field field : Unsafe.class.getDeclaredFields()) {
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

    /* JADX INFO: renamed from: J */
    static boolean m88728J() {
        return f94007g;
    }

    /* JADX INFO: renamed from: K */
    static boolean m88729K() {
        return f94006f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public static void m88730L(Throwable th) {
        Logger.getLogger(UnsafeUtil.class.getName()).log(Level.WARNING, "platform method missing - proto runtime falling back to safer methods: " + th);
    }

    /* JADX INFO: renamed from: M */
    static long m88731M(java.lang.reflect.Field field) {
        return f94005e.m88793n(field);
    }

    /* JADX INFO: renamed from: N */
    static void m88732N(Object obj, long j3, boolean z2) {
        f94005e.mo88781o(obj, j3, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: O */
    public static void m88733O(Object obj, long j3, boolean z2) {
        m88737S(obj, j3, z2 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public static void m88734P(Object obj, long j3, boolean z2) {
        m88738T(obj, j3, z2 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: Q */
    static void m88735Q(long j3, byte b3) {
        f94005e.mo88782p(j3, b3);
    }

    /* JADX INFO: renamed from: R */
    static void m88736R(byte[] bArr, long j3, byte b3) {
        f94005e.mo88783q(bArr, f94008h + j3, b3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public static void m88737S(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int iM88722D = m88722D(obj, j4);
        int i3 = ((~((int) j3)) & 3) << 3;
        m88741W(obj, j4, ((255 & b3) << i3) | (iM88722D & (~(255 << i3))));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static void m88738T(Object obj, long j3, byte b3) {
        long j4 = (-4) & j3;
        int i3 = (((int) j3) & 3) << 3;
        m88741W(obj, j4, ((255 & b3) << i3) | (m88722D(obj, j4) & (~(255 << i3))));
    }

    /* JADX INFO: renamed from: U */
    static void m88739U(Object obj, long j3, double d3) {
        f94005e.mo88784r(obj, j3, d3);
    }

    /* JADX INFO: renamed from: V */
    static void m88740V(Object obj, long j3, float f3) {
        f94005e.mo88785s(obj, j3, f3);
    }

    /* JADX INFO: renamed from: W */
    static void m88741W(Object obj, long j3, int i3) {
        f94005e.m88794t(obj, j3, i3);
    }

    /* JADX INFO: renamed from: X */
    static void m88742X(Object obj, long j3, long j4) {
        f94005e.m88795u(obj, j3, j4);
    }

    /* JADX INFO: renamed from: Y */
    static void m88743Y(Object obj, long j3, Object obj2) {
        f94005e.m88796v(obj, j3, obj2);
    }

    /* JADX INFO: renamed from: Z */
    private static boolean m88744Z() {
        MemoryAccessor memoryAccessor = f94005e;
        if (memoryAccessor == null) {
            return false;
        }
        return memoryAccessor.mo88787w();
    }

    /* JADX INFO: renamed from: a0 */
    private static boolean m88746a0() {
        MemoryAccessor memoryAccessor = f94005e;
        if (memoryAccessor == null) {
            return false;
        }
        return memoryAccessor.mo88786x();
    }

    /* JADX INFO: renamed from: k */
    static long m88756k(ByteBuffer byteBuffer) {
        return f94005e.m88791l(byteBuffer, f94021u);
    }

    /* JADX INFO: renamed from: l */
    static Object m88757l(Class cls) {
        try {
            return f94001a.allocateInstance(cls);
        } catch (InstantiationException e3) {
            throw new IllegalStateException(e3);
        }
    }

    /* JADX INFO: renamed from: m */
    private static int m88758m(Class cls) {
        if (f94007g) {
            return f94005e.m88788a(cls);
        }
        return -1;
    }

    /* JADX INFO: renamed from: n */
    private static int m88759n(Class cls) {
        if (f94007g) {
            return f94005e.m88789b(cls);
        }
        return -1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static java.lang.reflect.Field m88760o() {
        java.lang.reflect.Field fieldM88764s;
        if (Android.m87995c() && (fieldM88764s = m88764s(Buffer.class, "effectiveDirectAddress")) != null) {
            return fieldM88764s;
        }
        java.lang.reflect.Field fieldM88764s2 = m88764s(Buffer.class, "address");
        if (fieldM88764s2 == null || fieldM88764s2.getType() != Long.TYPE) {
            return null;
        }
        return fieldM88764s2;
    }

    /* JADX INFO: renamed from: p */
    static void m88761p(long j3, byte[] bArr, long j4, long j5) {
        f94005e.mo88773c(j3, bArr, j4, j5);
    }

    /* JADX INFO: renamed from: q */
    static void m88762q(byte[] bArr, long j3, long j4, long j5) {
        f94005e.mo88774d(bArr, j3, j4, j5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: r */
    static boolean m88763r(Class cls) {
        if (!Android.m87995c()) {
            return false;
        }
        try {
            Class cls2 = f94002b;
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

    /* JADX INFO: renamed from: s */
    private static java.lang.reflect.Field m88764s(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private static long m88765t(java.lang.reflect.Field field) {
        MemoryAccessor memoryAccessor;
        if (field == null || (memoryAccessor = f94005e) == null) {
            return -1L;
        }
        return memoryAccessor.m88793n(field);
    }

    /* JADX INFO: renamed from: u */
    static boolean m88766u(Object obj, long j3) {
        return f94005e.mo88775e(obj, j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static boolean m88767v(Object obj, long j3) {
        return m88771z(obj, j3) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static boolean m88768w(Object obj, long j3) {
        return m88719A(obj, j3) != 0;
    }

    /* JADX INFO: renamed from: x */
    static byte m88769x(long j3) {
        return f94005e.mo88776f(j3);
    }

    /* JADX INFO: renamed from: y */
    static byte m88770y(byte[] bArr, long j3) {
        return f94005e.mo88777g(bArr, f94008h + j3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static byte m88771z(Object obj, long j3) {
        return (byte) ((m88722D(obj, (-4) & j3) >>> ((int) (((~j3) & 3) << 3))) & 255);
    }
}
