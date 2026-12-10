package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes11.dex */
public abstract class ProtoContainer {

    /* JADX INFO: renamed from: a */
    private final NameResolver f179511a;

    /* JADX INFO: renamed from: b */
    private final TypeTable f179512b;

    /* JADX INFO: renamed from: c */
    private final SourceElement f179513c;

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Class extends ProtoContainer {

        /* JADX INFO: renamed from: d */
        private final ProtoBuf.Class f179514d;

        /* JADX INFO: renamed from: e */
        private final Class f179515e;

        /* JADX INFO: renamed from: f */
        private final ClassId f179516f;

        /* JADX INFO: renamed from: g */
        private final ProtoBuf.Class.Kind f179517g;

        /* JADX INFO: renamed from: h */
        private final boolean f179518h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Class(ProtoBuf.Class classProto, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, Class r6) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.m151744j(classProto, "classProto");
            Intrinsics.m151744j(nameResolver, "nameResolver");
            Intrinsics.m151744j(typeTable, "typeTable");
            this.f179514d = classProto;
            this.f179515e = r6;
            this.f179516f = NameResolverUtilKt.m156852a(nameResolver, classProto.m154449C0());
            ProtoBuf.Class.Kind kind = (ProtoBuf.Class.Kind) Flags.f178595f.mo155380d(classProto.m154448B0());
            this.f179517g = kind == null ? ProtoBuf.Class.Kind.CLASS : kind;
            Boolean boolMo155380d = Flags.f178596g.mo155380d(classProto.m154448B0());
            Intrinsics.m151743i(boolMo155380d, "IS_INNER.get(classProto.flags)");
            this.f179518h = boolMo155380d.booleanValue();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        /* JADX INFO: renamed from: a */
        public FqName mo156855a() {
            FqName fqNameM155620b = this.f179516f.m155620b();
            Intrinsics.m151743i(fqNameM155620b, "classId.asSingleFqName()");
            return fqNameM155620b;
        }

        /* JADX INFO: renamed from: e */
        public final ClassId m156859e() {
            return this.f179516f;
        }

        /* JADX INFO: renamed from: f */
        public final ProtoBuf.Class m156860f() {
            return this.f179514d;
        }

        /* JADX INFO: renamed from: g */
        public final ProtoBuf.Class.Kind m156861g() {
            return this.f179517g;
        }

        /* JADX INFO: renamed from: h */
        public final Class m156862h() {
            return this.f179515e;
        }

        /* JADX INFO: renamed from: i */
        public final boolean m156863i() {
            return this.f179518h;
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class Package extends ProtoContainer {

        /* JADX INFO: renamed from: d */
        private final FqName f179519d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Package(FqName fqName, NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
            super(nameResolver, typeTable, sourceElement, null);
            Intrinsics.m151744j(fqName, "fqName");
            Intrinsics.m151744j(nameResolver, "nameResolver");
            Intrinsics.m151744j(typeTable, "typeTable");
            this.f179519d = fqName;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer
        /* JADX INFO: renamed from: a */
        public FqName mo156855a() {
            return this.f179519d;
        }
    }

    private ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement) {
        this.f179511a = nameResolver;
        this.f179512b = typeTable;
        this.f179513c = sourceElement;
    }

    public /* synthetic */ ProtoContainer(NameResolver nameResolver, TypeTable typeTable, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(nameResolver, typeTable, sourceElement);
    }

    /* JADX INFO: renamed from: a */
    public abstract FqName mo156855a();

    /* JADX INFO: renamed from: b */
    public final NameResolver m156856b() {
        return this.f179511a;
    }

    /* JADX INFO: renamed from: c */
    public final SourceElement m156857c() {
        return this.f179513c;
    }

    /* JADX INFO: renamed from: d */
    public final TypeTable m156858d() {
        return this.f179512b;
    }

    public String toString() {
        return getClass().getSimpleName() + ": " + mo156855a();
    }
}
