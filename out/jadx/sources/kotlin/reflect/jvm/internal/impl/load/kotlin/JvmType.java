package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;

/* JADX INFO: loaded from: classes6.dex */
public abstract class JvmType {

    /* JADX INFO: renamed from: a */
    public static final Companion f177907a = new Companion(null);

    /* JADX INFO: renamed from: b */
    private static final Primitive f177908b = new Primitive(JvmPrimitiveType.BOOLEAN);

    /* JADX INFO: renamed from: c */
    private static final Primitive f177909c = new Primitive(JvmPrimitiveType.CHAR);

    /* JADX INFO: renamed from: d */
    private static final Primitive f177910d = new Primitive(JvmPrimitiveType.BYTE);

    /* JADX INFO: renamed from: e */
    private static final Primitive f177911e = new Primitive(JvmPrimitiveType.SHORT);

    /* JADX INFO: renamed from: f */
    private static final Primitive f177912f = new Primitive(JvmPrimitiveType.INT);

    /* JADX INFO: renamed from: g */
    private static final Primitive f177913g = new Primitive(JvmPrimitiveType.FLOAT);

    /* JADX INFO: renamed from: h */
    private static final Primitive f177914h = new Primitive(JvmPrimitiveType.LONG);

    /* JADX INFO: renamed from: i */
    private static final Primitive f177915i = new Primitive(JvmPrimitiveType.DOUBLE);

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Array extends JvmType {

        /* JADX INFO: renamed from: j */
        private final JvmType f177916j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Array(JvmType elementType) {
            super(null);
            Intrinsics.m151744j(elementType, "elementType");
            this.f177916j = elementType;
        }

        /* JADX INFO: renamed from: i */
        public final JvmType m154162i() {
            return this.f177916j;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Primitive m154163a() {
            return JvmType.f177908b;
        }

        /* JADX INFO: renamed from: b */
        public final Primitive m154164b() {
            return JvmType.f177910d;
        }

        /* JADX INFO: renamed from: c */
        public final Primitive m154165c() {
            return JvmType.f177909c;
        }

        /* JADX INFO: renamed from: d */
        public final Primitive m154166d() {
            return JvmType.f177915i;
        }

        /* JADX INFO: renamed from: e */
        public final Primitive m154167e() {
            return JvmType.f177913g;
        }

        /* JADX INFO: renamed from: f */
        public final Primitive m154168f() {
            return JvmType.f177912f;
        }

        /* JADX INFO: renamed from: g */
        public final Primitive m154169g() {
            return JvmType.f177914h;
        }

        /* JADX INFO: renamed from: h */
        public final Primitive m154170h() {
            return JvmType.f177911e;
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Object extends JvmType {

        /* JADX INFO: renamed from: j */
        private final String f177917j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Object(String internalName) {
            super(null);
            Intrinsics.m151744j(internalName, "internalName");
            this.f177917j = internalName;
        }

        /* JADX INFO: renamed from: i */
        public final String m154171i() {
            return this.f177917j;
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static final class Primitive extends JvmType {

        /* JADX INFO: renamed from: j */
        private final JvmPrimitiveType f177918j;

        public Primitive(JvmPrimitiveType jvmPrimitiveType) {
            super(null);
            this.f177918j = jvmPrimitiveType;
        }

        /* JADX INFO: renamed from: i */
        public final JvmPrimitiveType m154172i() {
            return this.f177918j;
        }
    }

    private JvmType() {
    }

    public /* synthetic */ JvmType(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public String toString() {
        return JvmTypeFactoryImpl.f177919a.mo154177e(this);
    }
}
