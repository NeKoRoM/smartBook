package androidx.emoji2.text.flatbuffer;

import com.json.C14170v8;

/* JADX INFO: loaded from: classes5.dex */
public class FlexBuffers {

    /* JADX INFO: renamed from: a */
    private static final ReadBuf f37435a = new ArrayReadWriteBuf(new byte[]{0}, 1);

    /* JADX INFO: loaded from: classes10.dex */
    public static class Blob extends Sized {

        /* JADX INFO: renamed from: e */
        static final Blob f37436e = new Blob(FlexBuffers.f37435a, 1, 1);

        Blob(ReadBuf readBuf, int i3, int i4) {
            super(readBuf, i3, i4);
        }

        /* JADX INFO: renamed from: c */
        public static Blob m30568c() {
            return f37436e;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        /* JADX INFO: renamed from: a */
        public StringBuilder mo30569a(StringBuilder sb) {
            sb.append('\"');
            sb.append(this.f37440a.mo30554a(this.f37441b, mo30570b()));
            sb.append('\"');
            return sb;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ int mo30570b() {
            return super.mo30570b();
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            return this.f37440a.mo30554a(this.f37441b, mo30570b());
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class FlexBufferException extends RuntimeException {
        FlexBufferException(String str) {
            super(str);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static class Key extends Object {

        /* JADX INFO: renamed from: d */
        private static final Key f37437d = new Key(FlexBuffers.f37435a, 0, 0);

        Key(ReadBuf readBuf, int i3, int i4) {
            super(readBuf, i3, i4);
        }

        /* JADX INFO: renamed from: c */
        public static Key m30572c() {
            return f37437d;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        /* JADX INFO: renamed from: a */
        public StringBuilder mo30569a(StringBuilder sb) {
            sb.append(toString());
            return sb;
        }

        public boolean equals(java.lang.Object obj) {
            if (!(obj instanceof Key)) {
                return false;
            }
            Key key = (Key) obj;
            return key.f37441b == this.f37441b && key.f37442c == this.f37442c;
        }

        public int hashCode() {
            return this.f37441b ^ this.f37442c;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public String toString() {
            int i3 = this.f37441b;
            while (this.f37440a.get(i3) != 0) {
                i3++;
            }
            int i4 = this.f37441b;
            return this.f37440a.mo30554a(i4, i3 - i4);
        }
    }

    /* JADX INFO: loaded from: classes.dex */
    public static class KeyVector {

        /* JADX INFO: renamed from: a */
        private final TypedVector f37438a;

        KeyVector(TypedVector typedVector) {
            this.f37438a = typedVector;
        }

        /* JADX INFO: renamed from: a */
        public Key m30573a(int i3) {
            if (i3 >= m30574b()) {
                return Key.f37437d;
            }
            TypedVector typedVector = this.f37438a;
            int i4 = typedVector.f37441b + (i3 * typedVector.f37442c);
            TypedVector typedVector2 = this.f37438a;
            ReadBuf readBuf = typedVector2.f37440a;
            return new Key(readBuf, FlexBuffers.m30561g(readBuf, i4, typedVector2.f37442c), 1);
        }

        /* JADX INFO: renamed from: b */
        public int m30574b() {
            return this.f37438a.mo30570b();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append('[');
            for (int i3 = 0; i3 < this.f37438a.mo30570b(); i3++) {
                this.f37438a.mo30595d(i3).m30594q(sb);
                if (i3 != this.f37438a.mo30570b() - 1) {
                    sb.append(", ");
                }
            }
            sb.append(C14170v8.i.f104248e);
            return sb.toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    public static class Map extends Vector {

        /* JADX INFO: renamed from: f */
        private static final Map f37439f = new Map(FlexBuffers.f37435a, 1, 1);

        Map(ReadBuf readBuf, int i3, int i4) {
            super(readBuf, i3, i4);
        }

        /* JADX INFO: renamed from: e */
        public static Map m30575e() {
            return f37439f;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector, androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        /* JADX INFO: renamed from: a */
        public StringBuilder mo30569a(StringBuilder sb) {
            sb.append("{ ");
            KeyVector keyVectorM30576f = m30576f();
            int iMo30570b = mo30570b();
            Vector vectorM30577g = m30577g();
            for (int i3 = 0; i3 < iMo30570b; i3++) {
                sb.append('\"');
                sb.append(keyVectorM30576f.m30573a(i3).toString());
                sb.append("\" : ");
                sb.append(vectorM30577g.mo30595d(i3).toString());
                if (i3 != iMo30570b - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" }");
            return sb;
        }

        /* JADX INFO: renamed from: f */
        public KeyVector m30576f() {
            int i3 = this.f37441b - (this.f37442c * 3);
            ReadBuf readBuf = this.f37440a;
            int iM30561g = FlexBuffers.m30561g(readBuf, i3, this.f37442c);
            ReadBuf readBuf2 = this.f37440a;
            int i4 = this.f37442c;
            return new KeyVector(new TypedVector(readBuf, iM30561g, FlexBuffers.m30564j(readBuf2, i3 + i4, i4), 4));
        }

        /* JADX INFO: renamed from: g */
        public Vector m30577g() {
            return new Vector(this.f37440a, this.f37441b, this.f37442c);
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    private static abstract class Object {

        /* JADX INFO: renamed from: a */
        ReadBuf f37440a;

        /* JADX INFO: renamed from: b */
        int f37441b;

        /* JADX INFO: renamed from: c */
        int f37442c;

        Object(ReadBuf readBuf, int i3, int i4) {
            this.f37440a = readBuf;
            this.f37441b = i3;
            this.f37442c = i4;
        }

        /* JADX INFO: renamed from: a */
        public abstract StringBuilder mo30569a(StringBuilder sb);

        public String toString() {
            return mo30569a(new StringBuilder(128)).toString();
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static class Reference {

        /* JADX INFO: renamed from: f */
        private static final Reference f37443f = new Reference(FlexBuffers.f37435a, 0, 1, 0);

        /* JADX INFO: renamed from: a */
        private ReadBuf f37444a;

        /* JADX INFO: renamed from: b */
        private int f37445b;

        /* JADX INFO: renamed from: c */
        private int f37446c;

        /* JADX INFO: renamed from: d */
        private int f37447d;

        /* JADX INFO: renamed from: e */
        private int f37448e;

        Reference(ReadBuf readBuf, int i3, int i4, int i5) {
            this(readBuf, i3, i4, 1 << (i5 & 3), i5 >> 2);
        }

        Reference(ReadBuf readBuf, int i3, int i4, int i5, int i6) {
            this.f37444a = readBuf;
            this.f37445b = i3;
            this.f37446c = i4;
            this.f37447d = i5;
            this.f37448e = i6;
        }

        /* JADX INFO: renamed from: b */
        public Blob m30579b() {
            if (!m30588k() && !m30592o()) {
                return Blob.m30568c();
            }
            ReadBuf readBuf = this.f37444a;
            return new Blob(readBuf, FlexBuffers.m30561g(readBuf, this.f37445b, this.f37446c), this.f37447d);
        }

        /* JADX INFO: renamed from: c */
        public boolean m30580c() {
            if (m30589l()) {
                return this.f37444a.get(this.f37445b) != 0;
            }
            return m30586i() != 0;
        }

        /* JADX INFO: renamed from: d */
        public double m30581d() {
            int i3 = this.f37448e;
            if (i3 == 3) {
                return FlexBuffers.m30563i(this.f37444a, this.f37445b, this.f37446c);
            }
            if (i3 == 1) {
                return FlexBuffers.m30564j(this.f37444a, this.f37445b, this.f37446c);
            }
            if (i3 != 2) {
                if (i3 == 5) {
                    return Double.parseDouble(m30585h());
                }
                if (i3 == 6) {
                    ReadBuf readBuf = this.f37444a;
                    return FlexBuffers.m30564j(readBuf, FlexBuffers.m30561g(readBuf, this.f37445b, this.f37446c), this.f37447d);
                }
                if (i3 == 7) {
                    ReadBuf readBuf2 = this.f37444a;
                    return FlexBuffers.m30566l(readBuf2, FlexBuffers.m30561g(readBuf2, this.f37445b, this.f37446c), this.f37447d);
                }
                if (i3 == 8) {
                    ReadBuf readBuf3 = this.f37444a;
                    return FlexBuffers.m30563i(readBuf3, FlexBuffers.m30561g(readBuf3, this.f37445b, this.f37446c), this.f37447d);
                }
                if (i3 == 10) {
                    return m30587j().mo30570b();
                }
                if (i3 != 26) {
                    return 0.0d;
                }
            }
            return FlexBuffers.m30566l(this.f37444a, this.f37445b, this.f37446c);
        }

        /* JADX INFO: renamed from: e */
        public Key m30582e() {
            if (!m30590m()) {
                return Key.m30572c();
            }
            ReadBuf readBuf = this.f37444a;
            return new Key(readBuf, FlexBuffers.m30561g(readBuf, this.f37445b, this.f37446c), this.f37447d);
        }

        /* JADX INFO: renamed from: f */
        public long m30583f() {
            int i3 = this.f37448e;
            if (i3 == 1) {
                return FlexBuffers.m30565k(this.f37444a, this.f37445b, this.f37446c);
            }
            if (i3 == 2) {
                return FlexBuffers.m30566l(this.f37444a, this.f37445b, this.f37446c);
            }
            if (i3 == 3) {
                return (long) FlexBuffers.m30563i(this.f37444a, this.f37445b, this.f37446c);
            }
            if (i3 == 5) {
                try {
                    return Long.parseLong(m30585h());
                } catch (NumberFormatException unused) {
                    return 0L;
                }
            }
            if (i3 == 6) {
                ReadBuf readBuf = this.f37444a;
                return FlexBuffers.m30565k(readBuf, FlexBuffers.m30561g(readBuf, this.f37445b, this.f37446c), this.f37447d);
            }
            if (i3 == 7) {
                ReadBuf readBuf2 = this.f37444a;
                return FlexBuffers.m30566l(readBuf2, FlexBuffers.m30561g(readBuf2, this.f37445b, this.f37446c), this.f37446c);
            }
            if (i3 == 8) {
                ReadBuf readBuf3 = this.f37444a;
                return (long) FlexBuffers.m30563i(readBuf3, FlexBuffers.m30561g(readBuf3, this.f37445b, this.f37446c), this.f37447d);
            }
            if (i3 == 10) {
                return m30587j().mo30570b();
            }
            if (i3 != 26) {
                return 0L;
            }
            return FlexBuffers.m30564j(this.f37444a, this.f37445b, this.f37446c);
        }

        /* JADX INFO: renamed from: g */
        public Map m30584g() {
            if (!m30591n()) {
                return Map.m30575e();
            }
            ReadBuf readBuf = this.f37444a;
            return new Map(readBuf, FlexBuffers.m30561g(readBuf, this.f37445b, this.f37446c), this.f37447d);
        }

        /* JADX INFO: renamed from: h */
        public String m30585h() {
            if (m30592o()) {
                int iM30561g = FlexBuffers.m30561g(this.f37444a, this.f37445b, this.f37446c);
                ReadBuf readBuf = this.f37444a;
                int i3 = this.f37447d;
                return this.f37444a.mo30554a(iM30561g, (int) FlexBuffers.m30566l(readBuf, iM30561g - i3, i3));
            }
            if (!m30590m()) {
                return "";
            }
            int iM30561g2 = FlexBuffers.m30561g(this.f37444a, this.f37445b, this.f37447d);
            int i4 = iM30561g2;
            while (this.f37444a.get(i4) != 0) {
                i4++;
            }
            return this.f37444a.mo30554a(iM30561g2, i4 - iM30561g2);
        }

        /* JADX INFO: renamed from: i */
        public long m30586i() {
            int i3 = this.f37448e;
            if (i3 == 2) {
                return FlexBuffers.m30566l(this.f37444a, this.f37445b, this.f37446c);
            }
            if (i3 == 1) {
                return FlexBuffers.m30565k(this.f37444a, this.f37445b, this.f37446c);
            }
            if (i3 == 3) {
                return (long) FlexBuffers.m30563i(this.f37444a, this.f37445b, this.f37446c);
            }
            if (i3 == 10) {
                return m30587j().mo30570b();
            }
            if (i3 == 26) {
                return FlexBuffers.m30564j(this.f37444a, this.f37445b, this.f37446c);
            }
            if (i3 == 5) {
                return Long.parseLong(m30585h());
            }
            if (i3 == 6) {
                ReadBuf readBuf = this.f37444a;
                return FlexBuffers.m30565k(readBuf, FlexBuffers.m30561g(readBuf, this.f37445b, this.f37446c), this.f37447d);
            }
            if (i3 == 7) {
                ReadBuf readBuf2 = this.f37444a;
                return FlexBuffers.m30566l(readBuf2, FlexBuffers.m30561g(readBuf2, this.f37445b, this.f37446c), this.f37447d);
            }
            if (i3 != 8) {
                return 0L;
            }
            ReadBuf readBuf3 = this.f37444a;
            return (long) FlexBuffers.m30563i(readBuf3, FlexBuffers.m30561g(readBuf3, this.f37445b, this.f37446c), this.f37446c);
        }

        /* JADX INFO: renamed from: j */
        public Vector m30587j() {
            if (m30593p()) {
                ReadBuf readBuf = this.f37444a;
                return new Vector(readBuf, FlexBuffers.m30561g(readBuf, this.f37445b, this.f37446c), this.f37447d);
            }
            int i3 = this.f37448e;
            if (i3 == 15) {
                ReadBuf readBuf2 = this.f37444a;
                return new TypedVector(readBuf2, FlexBuffers.m30561g(readBuf2, this.f37445b, this.f37446c), this.f37447d, 4);
            }
            if (!FlexBuffers.m30562h(i3)) {
                return Vector.m30599c();
            }
            ReadBuf readBuf3 = this.f37444a;
            return new TypedVector(readBuf3, FlexBuffers.m30561g(readBuf3, this.f37445b, this.f37446c), this.f37447d, FlexBuffers.m30567m(this.f37448e));
        }

        /* JADX INFO: renamed from: k */
        public boolean m30588k() {
            return this.f37448e == 25;
        }

        /* JADX INFO: renamed from: l */
        public boolean m30589l() {
            return this.f37448e == 26;
        }

        /* JADX INFO: renamed from: m */
        public boolean m30590m() {
            return this.f37448e == 4;
        }

        /* JADX INFO: renamed from: n */
        public boolean m30591n() {
            return this.f37448e == 9;
        }

        /* JADX INFO: renamed from: o */
        public boolean m30592o() {
            return this.f37448e == 5;
        }

        /* JADX INFO: renamed from: p */
        public boolean m30593p() {
            int i3 = this.f37448e;
            return i3 == 10 || i3 == 9;
        }

        /* JADX INFO: renamed from: q */
        StringBuilder m30594q(StringBuilder sb) {
            int i3 = this.f37448e;
            if (i3 != 36) {
                switch (i3) {
                    case 0:
                        sb.append("null");
                        return sb;
                    case 1:
                    case 6:
                        sb.append(m30583f());
                        return sb;
                    case 2:
                    case 7:
                        sb.append(m30586i());
                        return sb;
                    case 3:
                    case 8:
                        sb.append(m30581d());
                        return sb;
                    case 4:
                        Key keyM30582e = m30582e();
                        sb.append('\"');
                        StringBuilder sbMo30569a = keyM30582e.mo30569a(sb);
                        sbMo30569a.append('\"');
                        return sbMo30569a;
                    case 5:
                        sb.append('\"');
                        sb.append(m30585h());
                        sb.append('\"');
                        return sb;
                    case 9:
                        return m30584g().mo30569a(sb);
                    case 10:
                        return m30587j().mo30569a(sb);
                    case 11:
                    case 12:
                    case 13:
                    case 14:
                    case 15:
                        break;
                    case 16:
                    case 17:
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                        throw new FlexBufferException("not_implemented:" + this.f37448e);
                    case 25:
                        return m30579b().mo30569a(sb);
                    case 26:
                        sb.append(m30580c());
                        return sb;
                    default:
                        return sb;
                }
            }
            sb.append(m30587j());
            return sb;
        }

        public String toString() {
            return m30594q(new StringBuilder(128)).toString();
        }
    }

    /* JADX INFO: loaded from: classes13.dex */
    private static abstract class Sized extends Object {

        /* JADX INFO: renamed from: d */
        protected final int f37449d;

        Sized(ReadBuf readBuf, int i3, int i4) {
            super(readBuf, i3, i4);
            this.f37449d = FlexBuffers.m30564j(this.f37440a, i3 - i4, i4);
        }

        /* JADX INFO: renamed from: b */
        public int mo30570b() {
            return this.f37449d;
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    public static class TypedVector extends Vector {

        /* JADX INFO: renamed from: g */
        private static final TypedVector f37450g = new TypedVector(FlexBuffers.f37435a, 1, 1, 1);

        /* JADX INFO: renamed from: f */
        private final int f37451f;

        TypedVector(ReadBuf readBuf, int i3, int i4, int i5) {
            super(readBuf, i3, i4);
            this.f37451f = i5;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Vector
        /* JADX INFO: renamed from: d */
        public Reference mo30595d(int i3) {
            if (i3 >= mo30570b()) {
                return Reference.f37443f;
            }
            return new Reference(this.f37440a, this.f37441b + (i3 * this.f37442c), this.f37442c, 1, this.f37451f);
        }
    }

    static class Unsigned {
        /* JADX INFO: renamed from: a */
        static int m30596a(byte b3) {
            return b3 & 255;
        }

        /* JADX INFO: renamed from: b */
        static long m30597b(int i3) {
            return ((long) i3) & 4294967295L;
        }

        /* JADX INFO: renamed from: c */
        static int m30598c(short s2) {
            return s2 & 65535;
        }
    }

    /* JADX INFO: loaded from: classes12.dex */
    public static class Vector extends Sized {

        /* JADX INFO: renamed from: e */
        private static final Vector f37452e = new Vector(FlexBuffers.f37435a, 1, 1);

        Vector(ReadBuf readBuf, int i3, int i4) {
            super(readBuf, i3, i4);
        }

        /* JADX INFO: renamed from: c */
        public static Vector m30599c() {
            return f37452e;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        /* JADX INFO: renamed from: a */
        public StringBuilder mo30569a(StringBuilder sb) {
            sb.append("[ ");
            int iMo30570b = mo30570b();
            for (int i3 = 0; i3 < iMo30570b; i3++) {
                mo30595d(i3).m30594q(sb);
                if (i3 != iMo30570b - 1) {
                    sb.append(", ");
                }
            }
            sb.append(" ]");
            return sb;
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Sized
        /* JADX INFO: renamed from: b */
        public /* bridge */ /* synthetic */ int mo30570b() {
            return super.mo30570b();
        }

        /* JADX INFO: renamed from: d */
        public Reference mo30595d(int i3) {
            long jMo30570b = mo30570b();
            long j3 = i3;
            if (j3 >= jMo30570b) {
                return Reference.f37443f;
            }
            return new Reference(this.f37440a, this.f37441b + (i3 * this.f37442c), this.f37442c, Unsigned.m30596a(this.f37440a.get((int) (((long) this.f37441b) + (jMo30570b * ((long) this.f37442c)) + j3))));
        }

        @Override // androidx.emoji2.text.flatbuffer.FlexBuffers.Object
        public /* bridge */ /* synthetic */ String toString() {
            return super.toString();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static int m30561g(ReadBuf readBuf, int i3, int i4) {
        return (int) (((long) i3) - m30566l(readBuf, i3, i4));
    }

    /* JADX INFO: renamed from: h */
    static boolean m30562h(int i3) {
        return (i3 >= 11 && i3 <= 15) || i3 == 36;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static double m30563i(ReadBuf readBuf, int i3, int i4) {
        if (i4 == 4) {
            return readBuf.getFloat(i3);
        }
        if (i4 != 8) {
            return -1.0d;
        }
        return readBuf.getDouble(i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static int m30564j(ReadBuf readBuf, int i3, int i4) {
        return (int) m30565k(readBuf, i3, i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static long m30565k(ReadBuf readBuf, int i3, int i4) {
        int i5;
        if (i4 == 1) {
            i5 = readBuf.get(i3);
        } else if (i4 == 2) {
            i5 = readBuf.getShort(i3);
        } else {
            if (i4 != 4) {
                if (i4 != 8) {
                    return -1L;
                }
                return readBuf.getLong(i3);
            }
            i5 = readBuf.getInt(i3);
        }
        return i5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static long m30566l(ReadBuf readBuf, int i3, int i4) {
        if (i4 == 1) {
            return Unsigned.m30596a(readBuf.get(i3));
        }
        if (i4 == 2) {
            return Unsigned.m30598c(readBuf.getShort(i3));
        }
        if (i4 == 4) {
            return Unsigned.m30597b(readBuf.getInt(i3));
        }
        if (i4 != 8) {
            return -1L;
        }
        return readBuf.getLong(i3);
    }

    /* JADX INFO: renamed from: m */
    static int m30567m(int i3) {
        return i3 - 10;
    }
}
