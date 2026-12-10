package kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class JvmMemberSignature {

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Field extends JvmMemberSignature {

        /* JADX INFO: renamed from: a */
        private final String f178725a;

        /* JADX INFO: renamed from: b */
        private final String f178726b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Field(String name, String desc) {
            super(null);
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(desc, "desc");
            this.f178725a = name;
            this.f178726b = desc;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        /* JADX INFO: renamed from: a */
        public String mo155590a() {
            return mo155592c() + ':' + mo155591b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        /* JADX INFO: renamed from: b */
        public String mo155591b() {
            return this.f178726b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        /* JADX INFO: renamed from: c */
        public String mo155592c() {
            return this.f178725a;
        }

        /* JADX INFO: renamed from: d */
        public final String m155593d() {
            return this.f178725a;
        }

        /* JADX INFO: renamed from: e */
        public final String m155594e() {
            return this.f178726b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Field)) {
                return false;
            }
            Field field = (Field) obj;
            return Intrinsics.m151739e(this.f178725a, field.f178725a) && Intrinsics.m151739e(this.f178726b, field.f178726b);
        }

        public int hashCode() {
            return (this.f178725a.hashCode() * 31) + this.f178726b.hashCode();
        }
    }

    public static final class Method extends JvmMemberSignature {

        /* JADX INFO: renamed from: a */
        private final String f178727a;

        /* JADX INFO: renamed from: b */
        private final String f178728b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Method(String name, String desc) {
            super(null);
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(desc, "desc");
            this.f178727a = name;
            this.f178728b = desc;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        /* JADX INFO: renamed from: a */
        public String mo155590a() {
            return mo155592c() + mo155591b();
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        /* JADX INFO: renamed from: b */
        public String mo155591b() {
            return this.f178728b;
        }

        @Override // kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature
        /* JADX INFO: renamed from: c */
        public String mo155592c() {
            return this.f178727a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Method)) {
                return false;
            }
            Method method = (Method) obj;
            return Intrinsics.m151739e(this.f178727a, method.f178727a) && Intrinsics.m151739e(this.f178728b, method.f178728b);
        }

        public int hashCode() {
            return (this.f178727a.hashCode() * 31) + this.f178728b.hashCode();
        }
    }

    private JvmMemberSignature() {
    }

    public /* synthetic */ JvmMemberSignature(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo155590a();

    /* JADX INFO: renamed from: b */
    public abstract String mo155591b();

    /* JADX INFO: renamed from: c */
    public abstract String mo155592c();

    public final String toString() {
        return mo155590a();
    }
}
