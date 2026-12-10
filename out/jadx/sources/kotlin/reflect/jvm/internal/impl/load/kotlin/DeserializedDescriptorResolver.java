package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.Collection;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmNameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ClassData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.IncompatibleVersionErrorData;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.utils.DeserializationHelpersKt;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class DeserializedDescriptorResolver {

    /* JADX INFO: renamed from: b */
    public static final Companion f177886b = new Companion(null);

    /* JADX INFO: renamed from: c */
    private static final Set f177887c = SetsKt.m151241d(KotlinClassHeader.Kind.CLASS);

    /* JADX INFO: renamed from: d */
    private static final Set f177888d = SetsKt.m151246i(KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART);

    /* JADX INFO: renamed from: e */
    private static final JvmMetadataVersion f177889e = new JvmMetadataVersion(1, 1, 2);

    /* JADX INFO: renamed from: f */
    private static final JvmMetadataVersion f177890f = new JvmMetadataVersion(1, 1, 11);

    /* JADX INFO: renamed from: g */
    private static final JvmMetadataVersion f177891g = new JvmMetadataVersion(1, 1, 13);

    /* JADX INFO: renamed from: a */
    public DeserializationComponents f177892a;

    /* JADX INFO: loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final JvmMetadataVersion m154139a() {
            return DeserializedDescriptorResolver.f177891g;
        }
    }

    /* JADX INFO: renamed from: c */
    private final DeserializedContainerAbiStability m154126c(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (m154134d().m156790g().mo156807b()) {
            return DeserializedContainerAbiStability.STABLE;
        }
        if (kotlinJvmBinaryClass.mo153170b().m154243j()) {
            return DeserializedContainerAbiStability.FIR_UNSTABLE;
        }
        return kotlinJvmBinaryClass.mo153170b().m154244k() ? DeserializedContainerAbiStability.IR_UNSTABLE : DeserializedContainerAbiStability.STABLE;
    }

    /* JADX INFO: renamed from: e */
    private final IncompatibleVersionErrorData m154127e(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        if (m154129g() || kotlinJvmBinaryClass.mo153170b().m154238d().m155597h(m154128f())) {
            return null;
        }
        return new IncompatibleVersionErrorData(kotlinJvmBinaryClass.mo153170b().m154238d(), JvmMetadataVersion.f178730i, m154128f(), m154128f().m155599k(kotlinJvmBinaryClass.mo153170b().m154238d().m155598j()), kotlinJvmBinaryClass.getLocation(), kotlinJvmBinaryClass.mo153173e());
    }

    /* JADX INFO: renamed from: f */
    private final JvmMetadataVersion m154128f() {
        return DeserializationHelpersKt.m157712a(m154134d().m156790g());
    }

    /* JADX INFO: renamed from: g */
    private final boolean m154129g() {
        return m154134d().m156790g().mo156812g();
    }

    /* JADX INFO: renamed from: h */
    private final boolean m154130h(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return !m154134d().m156790g().mo156810e() && kotlinJvmBinaryClass.mo153170b().m154242i() && Intrinsics.m151739e(kotlinJvmBinaryClass.mo153170b().m154238d(), f177890f);
    }

    /* JADX INFO: renamed from: i */
    private final boolean m154131i(KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        return (m154134d().m156790g().mo156808c() && (kotlinJvmBinaryClass.mo153170b().m154242i() || Intrinsics.m151739e(kotlinJvmBinaryClass.mo153170b().m154238d(), f177889e))) || m154130h(kotlinJvmBinaryClass);
    }

    /* JADX INFO: renamed from: k */
    private final String[] m154132k(KotlinJvmBinaryClass kotlinJvmBinaryClass, Set set) {
        KotlinClassHeader kotlinClassHeaderMo153170b = kotlinJvmBinaryClass.mo153170b();
        String[] strArrM154235a = kotlinClassHeaderMo153170b.m154235a();
        if (strArrM154235a == null) {
            strArrM154235a = kotlinClassHeaderMo153170b.m154236b();
        }
        if (strArrM154235a == null || !set.contains(kotlinClassHeaderMo153170b.m154237c())) {
            return null;
        }
        return strArrM154235a;
    }

    /* JADX INFO: renamed from: b */
    public final MemberScope m154133b(PackageFragmentDescriptor descriptor, KotlinJvmBinaryClass kotlinClass) {
        String[] strArrM154241g;
        Pair pairM155610m;
        Intrinsics.m151744j(descriptor, "descriptor");
        Intrinsics.m151744j(kotlinClass, "kotlinClass");
        String[] strArrM154132k = m154132k(kotlinClass, f177888d);
        if (strArrM154132k == null || (strArrM154241g = kotlinClass.mo153170b().m154241g()) == null) {
            return null;
        }
        try {
            try {
                pairM155610m = JvmProtoBufUtil.m155610m(strArrM154132k, strArrM154241g);
            } catch (InvalidProtocolBufferException e3) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e3);
            }
        } catch (Throwable th) {
            if (m154129g() || kotlinClass.mo153170b().m154238d().m155597h(m154128f())) {
                throw th;
            }
            pairM155610m = null;
        }
        if (pairM155610m == null) {
            return null;
        }
        JvmNameResolver jvmNameResolver = (JvmNameResolver) pairM155610m.getFirst();
        ProtoBuf.Package r2 = (ProtoBuf.Package) pairM155610m.getSecond();
        JvmPackagePartSource jvmPackagePartSource = new JvmPackagePartSource(kotlinClass, r2, jvmNameResolver, m154127e(kotlinClass), m154131i(kotlinClass), m154126c(kotlinClass));
        return new DeserializedPackageMemberScope(descriptor, r2, jvmNameResolver, kotlinClass.mo153170b().m154238d(), jvmPackagePartSource, m154134d(), "scope for " + jvmPackagePartSource + " in " + descriptor, new Function0<Collection<? extends Name>>() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver$createKotlinPackagePartScope$2
            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Collection invoke() {
                return CollectionsKt.m151042n();
            }
        });
    }

    /* JADX INFO: renamed from: d */
    public final DeserializationComponents m154134d() {
        DeserializationComponents deserializationComponents = this.f177892a;
        if (deserializationComponents != null) {
            return deserializationComponents;
        }
        Intrinsics.m151734B("components");
        return null;
    }

    /* JADX INFO: renamed from: j */
    public final ClassData m154135j(KotlinJvmBinaryClass kotlinClass) {
        String[] strArrM154241g;
        Pair pairM155606i;
        Intrinsics.m151744j(kotlinClass, "kotlinClass");
        String[] strArrM154132k = m154132k(kotlinClass, f177887c);
        if (strArrM154132k == null || (strArrM154241g = kotlinClass.mo153170b().m154241g()) == null) {
            return null;
        }
        try {
            try {
                pairM155606i = JvmProtoBufUtil.m155606i(strArrM154132k, strArrM154241g);
            } catch (InvalidProtocolBufferException e3) {
                throw new IllegalStateException("Could not read data from " + kotlinClass.getLocation(), e3);
            }
        } catch (Throwable th) {
            if (m154129g() || kotlinClass.mo153170b().m154238d().m155597h(m154128f())) {
                throw th;
            }
            pairM155606i = null;
        }
        if (pairM155606i == null) {
            return null;
        }
        return new ClassData((JvmNameResolver) pairM155606i.getFirst(), (ProtoBuf.Class) pairM155606i.getSecond(), kotlinClass.mo153170b().m154238d(), new KotlinJvmBinarySourceElement(kotlinClass, m154127e(kotlinClass), m154131i(kotlinClass), m154126c(kotlinClass)));
    }

    /* JADX INFO: renamed from: l */
    public final ClassDescriptor m154136l(KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.m151744j(kotlinClass, "kotlinClass");
        ClassData classDataM154135j = m154135j(kotlinClass);
        if (classDataM154135j == null) {
            return null;
        }
        return m154134d().m156789f().m156777d(kotlinClass.mo153173e(), classDataM154135j);
    }

    /* JADX INFO: renamed from: m */
    public final void m154137m(DeserializationComponentsForJava components) {
        Intrinsics.m151744j(components, "components");
        m154138n(components.m154118a());
    }

    /* JADX INFO: renamed from: n */
    public final void m154138n(DeserializationComponents deserializationComponents) {
        Intrinsics.m151744j(deserializationComponents, "<set-?>");
        this.f177892a = deserializationComponents;
    }
}
