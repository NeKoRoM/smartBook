package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;

/* JADX INFO: loaded from: classes.dex */
public final class MemberSignature {

    /* JADX INFO: renamed from: b */
    public static final Companion f177929b = new Companion(null);

    /* JADX INFO: renamed from: a */
    private final String f177930a;

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final MemberSignature m154192a(String name, String desc) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(desc, "desc");
            return new MemberSignature(name + '#' + desc, null);
        }

        /* JADX INFO: renamed from: b */
        public final MemberSignature m154193b(JvmMemberSignature signature) {
            Intrinsics.m151744j(signature, "signature");
            if (signature instanceof JvmMemberSignature.Method) {
                return m154195d(signature.mo155592c(), signature.mo155591b());
            }
            if (signature instanceof JvmMemberSignature.Field) {
                return m154192a(signature.mo155592c(), signature.mo155591b());
            }
            throw new NoWhenBranchMatchedException();
        }

        /* JADX INFO: renamed from: c */
        public final MemberSignature m154194c(NameResolver nameResolver, JvmProtoBuf.JvmMethodSignature signature) {
            Intrinsics.m151744j(nameResolver, "nameResolver");
            Intrinsics.m151744j(signature, "signature");
            return m154195d(nameResolver.getString(signature.m155459u()), nameResolver.getString(signature.m155458t()));
        }

        /* JADX INFO: renamed from: d */
        public final MemberSignature m154195d(String name, String desc) {
            Intrinsics.m151744j(name, "name");
            Intrinsics.m151744j(desc, "desc");
            return new MemberSignature(name + desc, null);
        }

        /* JADX INFO: renamed from: e */
        public final MemberSignature m154196e(MemberSignature signature, int i3) {
            Intrinsics.m151744j(signature, "signature");
            return new MemberSignature(signature.m154191a() + '@' + i3, null);
        }
    }

    private MemberSignature(String str) {
        this.f177930a = str;
    }

    public /* synthetic */ MemberSignature(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    /* JADX INFO: renamed from: a */
    public final String m154191a() {
        return this.f177930a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof MemberSignature) && Intrinsics.m151739e(this.f177930a, ((MemberSignature) obj).f177930a);
    }

    public int hashCode() {
        return this.f177930a.hashCode();
    }

    public String toString() {
        return "MemberSignature(signature=" + this.f177930a + ')';
    }
}
