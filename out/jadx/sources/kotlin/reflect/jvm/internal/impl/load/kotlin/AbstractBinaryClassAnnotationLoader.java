package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.AnnotationsContainer;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.ClassMapperLite;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMemberSignature;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmClassName;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@SourceDebugExtension
public abstract class AbstractBinaryClassAnnotationLoader<A, S extends AnnotationsContainer<? extends A>> implements AnnotationLoader<A> {

    /* JADX INFO: renamed from: a */
    private final KotlinClassFinder f177850a;

    /* JADX INFO: loaded from: classes.dex */
    public static abstract class AnnotationsContainer<A> {
        /* JADX INFO: renamed from: a */
        public abstract Map mo154054a();
    }

    /* JADX INFO: loaded from: classes6.dex */
    private enum PropertyRelatedElement {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD
    }

    /* JADX INFO: loaded from: classes.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f177855a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f177855a = iArr;
        }
    }

    public AbstractBinaryClassAnnotationLoader(KotlinClassFinder kotlinClassFinder) {
        Intrinsics.m151744j(kotlinClassFinder, "kotlinClassFinder");
        this.f177850a = kotlinClassFinder;
    }

    /* JADX INFO: renamed from: A */
    private final KotlinJvmBinaryClass m154064A(ProtoContainer.Class r3) {
        SourceElement sourceElementM156857c = r3.m156857c();
        KotlinJvmBinarySourceElement kotlinJvmBinarySourceElement = sourceElementM156857c instanceof KotlinJvmBinarySourceElement ? (KotlinJvmBinarySourceElement) sourceElementM156857c : null;
        if (kotlinJvmBinarySourceElement != null) {
            return kotlinJvmBinarySourceElement.m154190d();
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    private final int m154065l(ProtoContainer protoContainer, MessageLite messageLite) {
        if (messageLite instanceof ProtoBuf.Function) {
            if (!ProtoTypeTableUtilKt.m155402g((ProtoBuf.Function) messageLite)) {
                return 0;
            }
        } else if (messageLite instanceof ProtoBuf.Property) {
            if (!ProtoTypeTableUtilKt.m155403h((ProtoBuf.Property) messageLite)) {
                return 0;
            }
        } else {
            if (!(messageLite instanceof ProtoBuf.Constructor)) {
                throw new UnsupportedOperationException("Unsupported message: " + messageLite.getClass());
            }
            Intrinsics.m151742h(protoContainer, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
            ProtoContainer.Class r4 = (ProtoContainer.Class) protoContainer;
            if (r4.m156861g() == ProtoBuf.Class.Kind.ENUM_CLASS) {
                return 2;
            }
            if (!r4.m156863i()) {
                return 0;
            }
        }
        return 1;
    }

    /* JADX INFO: renamed from: m */
    private final List m154066m(ProtoContainer protoContainer, MemberSignature memberSignature, boolean z2, boolean z3, Boolean bool, boolean z4) {
        List list;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM154079o = m154079o(protoContainer, m154083u(protoContainer, z2, z3, bool, z4));
        return (kotlinJvmBinaryClassM154079o == null || (list = (List) mo154053p(kotlinJvmBinaryClassM154079o).mo154054a().get(memberSignature)) == null) ? CollectionsKt.m151042n() : list;
    }

    /* JADX INFO: renamed from: n */
    static /* synthetic */ List m154067n(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, ProtoContainer protoContainer, MemberSignature memberSignature, boolean z2, boolean z3, Boolean bool, boolean z4, int i3, Object obj) {
        if (obj == null) {
            return abstractBinaryClassAnnotationLoader.m154066m(protoContainer, memberSignature, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? false : z3, (i3 & 16) != 0 ? null : bool, (i3 & 32) != 0 ? false : z4);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
    }

    /* JADX INFO: renamed from: s */
    public static /* synthetic */ MemberSignature m154068s(AbstractBinaryClassAnnotationLoader abstractBinaryClassAnnotationLoader, MessageLite messageLite, NameResolver nameResolver, TypeTable typeTable, AnnotatedCallableKind annotatedCallableKind, boolean z2, int i3, Object obj) {
        if (obj == null) {
            return abstractBinaryClassAnnotationLoader.m154081r(messageLite, nameResolver, typeTable, annotatedCallableKind, (i3 & 16) != 0 ? false : z2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
    }

    /* JADX INFO: renamed from: y */
    private final List m154069y(ProtoContainer protoContainer, ProtoBuf.Property property, PropertyRelatedElement propertyRelatedElement) {
        Boolean boolMo155380d = Flags.f178575A.mo155380d(property.m154897X());
        Intrinsics.m151743i(boolMo155380d, "IS_CONST.get(proto.flags)");
        boolMo155380d.booleanValue();
        boolean zM155603f = JvmProtoBufUtil.m155603f(property);
        if (propertyRelatedElement == PropertyRelatedElement.PROPERTY) {
            MemberSignature memberSignatureM154089a = AbstractBinaryClassAnnotationLoaderKt.m154089a(property, protoContainer.m156856b(), protoContainer.m156858d(), (40 & 8) != 0 ? false : false, (40 & 16) != 0 ? false : true, (40 & 32) != 0);
            return memberSignatureM154089a == null ? CollectionsKt.m151042n() : m154067n(this, protoContainer, memberSignatureM154089a, true, false, boolMo155380d, zM155603f, 8, null);
        }
        MemberSignature memberSignatureM154089a2 = AbstractBinaryClassAnnotationLoaderKt.m154089a(property, protoContainer.m156856b(), protoContainer.m156858d(), (40 & 8) != 0 ? false : true, (40 & 16) != 0 ? false : false, (40 & 32) != 0);
        if (memberSignatureM154089a2 == null) {
            return CollectionsKt.m151042n();
        }
        return StringsKt.m158007W(memberSignatureM154089a2.m154191a(), "$delegate", false, 2, null) != (propertyRelatedElement == PropertyRelatedElement.DELEGATE_FIELD) ? CollectionsKt.m151042n() : m154066m(protoContainer, memberSignatureM154089a2, true, true, boolMo155380d, zM155603f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: a */
    public List mo154070a(ProtoContainer container, MessageLite callableProto, AnnotatedCallableKind kind, int i3, ProtoBuf.ValueParameter proto) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(callableProto, "callableProto");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(proto, "proto");
        MemberSignature memberSignatureM154068s = m154068s(this, callableProto, container.m156856b(), container.m156858d(), kind, false, 16, null);
        if (memberSignatureM154068s == null) {
            return CollectionsKt.m151042n();
        }
        return m154067n(this, container, MemberSignature.f177929b.m154196e(memberSignatureM154068s, i3 + m154065l(container, callableProto)), false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: b */
    public List mo154071b(ProtoContainer.Class container) {
        Intrinsics.m151744j(container, "container");
        KotlinJvmBinaryClass kotlinJvmBinaryClassM154064A = m154064A(container);
        if (kotlinJvmBinaryClassM154064A != null) {
            final ArrayList arrayList = new ArrayList(1);
            kotlinJvmBinaryClassM154064A.mo153171c(new KotlinJvmBinaryClass.AnnotationVisitor() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader$loadClassAnnotations$1
                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                /* JADX INFO: renamed from: a */
                public void mo152346a() {
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                /* JADX INFO: renamed from: c */
                public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo152347c(ClassId classId, SourceElement source) {
                    Intrinsics.m151744j(classId, "classId");
                    Intrinsics.m151744j(source, "source");
                    return this.f177856a.m154086x(classId, source, arrayList);
                }
            }, m154080q(kotlinJvmBinaryClassM154064A));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.mo156855a()).toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: c */
    public List mo154072c(ProtoContainer container, ProtoBuf.EnumEntry proto) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        MemberSignature.Companion companion = MemberSignature.f177929b;
        String string = container.m156856b().getString(proto.m154637C());
        String strM155621c = ((ProtoContainer.Class) container).m156859e().m155621c();
        Intrinsics.m151743i(strM155621c, "container as ProtoContai…Class).classId.asString()");
        return m154067n(this, container, companion.m154192a(string, ClassMapperLite.m155588b(strM155621c)), false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: d */
    public List mo154073d(ProtoBuf.TypeParameter proto, NameResolver nameResolver) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Object objM155932r = proto.m155932r(JvmProtoBuf.f178633h);
        Intrinsics.m151743i(objM155932r, "proto.getExtension(JvmPr….typeParameterAnnotation)");
        Iterable<ProtoBuf.Annotation> iterable = (Iterable) objM155932r;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        for (ProtoBuf.Annotation it : iterable) {
            Intrinsics.m151743i(it, "it");
            arrayList.add(mo154087z(it, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: f */
    public List mo154074f(ProtoContainer container, ProtoBuf.Property proto) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        return m154069y(container, proto, PropertyRelatedElement.BACKING_FIELD);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: g */
    public List mo154075g(ProtoContainer container, MessageLite proto, AnnotatedCallableKind kind) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(kind, "kind");
        MemberSignature memberSignatureM154068s = m154068s(this, proto, container.m156856b(), container.m156858d(), kind, false, 16, null);
        return memberSignatureM154068s != null ? m154067n(this, container, MemberSignature.f177929b.m154196e(memberSignatureM154068s, 0), false, false, null, false, 60, null) : CollectionsKt.m151042n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: h */
    public List mo154076h(ProtoBuf.Type proto, NameResolver nameResolver) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Object objM155932r = proto.m155932r(JvmProtoBuf.f178631f);
        Intrinsics.m151743i(objM155932r, "proto.getExtension(JvmProtoBuf.typeAnnotation)");
        Iterable<ProtoBuf.Annotation> iterable = (Iterable) objM155932r;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(iterable, 10));
        for (ProtoBuf.Annotation it : iterable) {
            Intrinsics.m151743i(it, "it");
            arrayList.add(mo154087z(it, nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: i */
    public List mo154077i(ProtoContainer container, MessageLite proto, AnnotatedCallableKind kind) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(kind, "kind");
        if (kind == AnnotatedCallableKind.PROPERTY) {
            return m154069y(container, (ProtoBuf.Property) proto, PropertyRelatedElement.PROPERTY);
        }
        MemberSignature memberSignatureM154068s = m154068s(this, proto, container.m156856b(), container.m156858d(), kind, false, 16, null);
        return memberSignatureM154068s == null ? CollectionsKt.m151042n() : m154067n(this, container, memberSignatureM154068s, false, false, null, false, 60, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: k */
    public List mo154078k(ProtoContainer container, ProtoBuf.Property proto) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        return m154069y(container, proto, PropertyRelatedElement.DELEGATE_FIELD);
    }

    /* JADX INFO: renamed from: o */
    protected final KotlinJvmBinaryClass m154079o(ProtoContainer container, KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        Intrinsics.m151744j(container, "container");
        if (kotlinJvmBinaryClass != null) {
            return kotlinJvmBinaryClass;
        }
        if (container instanceof ProtoContainer.Class) {
            return m154064A((ProtoContainer.Class) container);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    protected abstract AnnotationsContainer mo154053p(KotlinJvmBinaryClass kotlinJvmBinaryClass);

    /* JADX INFO: renamed from: q */
    protected byte[] m154080q(KotlinJvmBinaryClass kotlinClass) {
        Intrinsics.m151744j(kotlinClass, "kotlinClass");
        return null;
    }

    /* JADX INFO: renamed from: r */
    protected final MemberSignature m154081r(MessageLite proto, NameResolver nameResolver, TypeTable typeTable, AnnotatedCallableKind kind, boolean z2) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        Intrinsics.m151744j(typeTable, "typeTable");
        Intrinsics.m151744j(kind, "kind");
        if (proto instanceof ProtoBuf.Constructor) {
            MemberSignature.Companion companion = MemberSignature.f177929b;
            JvmMemberSignature.Method methodM155612b = JvmProtoBufUtil.f178743a.m155612b((ProtoBuf.Constructor) proto, nameResolver, typeTable);
            if (methodM155612b == null) {
                return null;
            }
            return companion.m154193b(methodM155612b);
        }
        if (proto instanceof ProtoBuf.Function) {
            MemberSignature.Companion companion2 = MemberSignature.f177929b;
            JvmMemberSignature.Method methodM155614e = JvmProtoBufUtil.f178743a.m155614e((ProtoBuf.Function) proto, nameResolver, typeTable);
            if (methodM155614e == null) {
                return null;
            }
            return companion2.m154193b(methodM155614e);
        }
        if (!(proto instanceof ProtoBuf.Property)) {
            return null;
        }
        GeneratedMessageLite.GeneratedExtension propertySignature = JvmProtoBuf.f178629d;
        Intrinsics.m151743i(propertySignature, "propertySignature");
        JvmProtoBuf.JvmPropertySignature jvmPropertySignature = (JvmProtoBuf.JvmPropertySignature) ProtoBufUtilKt.m155394a((GeneratedMessageLite.ExtendableMessage) proto, propertySignature);
        if (jvmPropertySignature == null) {
            return null;
        }
        int i3 = WhenMappings.f177855a[kind.ordinal()];
        if (i3 == 1) {
            if (!jvmPropertySignature.m155487D()) {
                return null;
            }
            MemberSignature.Companion companion3 = MemberSignature.f177929b;
            JvmProtoBuf.JvmMethodSignature jvmMethodSignatureM155494y = jvmPropertySignature.m155494y();
            Intrinsics.m151743i(jvmMethodSignatureM155494y, "signature.getter");
            return companion3.m154194c(nameResolver, jvmMethodSignatureM155494y);
        }
        if (i3 != 2) {
            if (i3 != 3) {
                return null;
            }
            return AbstractBinaryClassAnnotationLoaderKt.m154089a((ProtoBuf.Property) proto, nameResolver, typeTable, true, true, z2);
        }
        if (!jvmPropertySignature.m155488E()) {
            return null;
        }
        MemberSignature.Companion companion4 = MemberSignature.f177929b;
        JvmProtoBuf.JvmMethodSignature jvmMethodSignatureM155495z = jvmPropertySignature.m155495z();
        Intrinsics.m151743i(jvmMethodSignatureM155495z, "signature.setter");
        return companion4.m154194c(nameResolver, jvmMethodSignatureM155495z);
    }

    /* JADX INFO: renamed from: t */
    public abstract JvmMetadataVersion mo154082t();

    /* JADX INFO: renamed from: u */
    protected final KotlinJvmBinaryClass m154083u(ProtoContainer container, boolean z2, boolean z3, Boolean bool, boolean z4) {
        ProtoContainer.Class classM156862h;
        Intrinsics.m151744j(container, "container");
        if (z2) {
            if (bool == null) {
                throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
            }
            if (container instanceof ProtoContainer.Class) {
                ProtoContainer.Class r8 = (ProtoContainer.Class) container;
                if (r8.m156861g() == ProtoBuf.Class.Kind.INTERFACE) {
                    KotlinClassFinder kotlinClassFinder = this.f177850a;
                    ClassId classIdM155622d = r8.m156859e().m155622d(Name.m155663g("DefaultImpls"));
                    Intrinsics.m151743i(classIdM155622d, "container.classId.create…EFAULT_IMPLS_CLASS_NAME))");
                    return KotlinClassFinderKt.m154189b(kotlinClassFinder, classIdM155622d, mo154082t());
                }
            }
            if (bool.booleanValue() && (container instanceof ProtoContainer.Package)) {
                SourceElement sourceElementM156857c = container.m156857c();
                JvmPackagePartSource jvmPackagePartSource = sourceElementM156857c instanceof JvmPackagePartSource ? (JvmPackagePartSource) sourceElementM156857c : null;
                JvmClassName jvmClassNameM154151f = jvmPackagePartSource != null ? jvmPackagePartSource.m154151f() : null;
                if (jvmClassNameM154151f != null) {
                    KotlinClassFinder kotlinClassFinder2 = this.f177850a;
                    String strM156660f = jvmClassNameM154151f.m156660f();
                    Intrinsics.m151743i(strM156660f, "facadeClassName.internalName");
                    ClassId classIdM155619m = ClassId.m155619m(new FqName(StringsKt.m157962I(strM156660f, '/', '.', false, 4, null)));
                    Intrinsics.m151743i(classIdM155619m, "topLevel(FqName(facadeCl…lName.replace('/', '.')))");
                    return KotlinClassFinderKt.m154189b(kotlinClassFinder2, classIdM155619m, mo154082t());
                }
            }
        }
        if (z3 && (container instanceof ProtoContainer.Class)) {
            ProtoContainer.Class r9 = (ProtoContainer.Class) container;
            if (r9.m156861g() == ProtoBuf.Class.Kind.COMPANION_OBJECT && (classM156862h = r9.m156862h()) != null && (classM156862h.m156861g() == ProtoBuf.Class.Kind.CLASS || classM156862h.m156861g() == ProtoBuf.Class.Kind.ENUM_CLASS || (z4 && (classM156862h.m156861g() == ProtoBuf.Class.Kind.INTERFACE || classM156862h.m156861g() == ProtoBuf.Class.Kind.ANNOTATION_CLASS)))) {
                return m154064A(classM156862h);
            }
        }
        if (!(container instanceof ProtoContainer.Package) || !(container.m156857c() instanceof JvmPackagePartSource)) {
            return null;
        }
        SourceElement sourceElementM156857c2 = container.m156857c();
        Intrinsics.m151742h(sourceElementM156857c2, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
        JvmPackagePartSource jvmPackagePartSource2 = (JvmPackagePartSource) sourceElementM156857c2;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM154152g = jvmPackagePartSource2.m154152g();
        return kotlinJvmBinaryClassM154152g == null ? KotlinClassFinderKt.m154189b(this.f177850a, jvmPackagePartSource2.m154149d(), mo154082t()) : kotlinJvmBinaryClassM154152g;
    }

    /* JADX INFO: renamed from: v */
    protected final boolean m154084v(ClassId classId) {
        KotlinJvmBinaryClass kotlinJvmBinaryClassM154189b;
        Intrinsics.m151744j(classId, "classId");
        return classId.m155623g() != null && Intrinsics.m151739e(classId.m155626j().m155666b(), "Container") && (kotlinJvmBinaryClassM154189b = KotlinClassFinderKt.m154189b(this.f177850a, classId, mo154082t())) != null && SpecialJvmAnnotations.f176411a.m152345c(kotlinJvmBinaryClassM154189b);
    }

    /* JADX INFO: renamed from: w */
    protected abstract KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154085w(ClassId classId, SourceElement sourceElement, List list);

    /* JADX INFO: renamed from: x */
    protected final KotlinJvmBinaryClass.AnnotationArgumentVisitor m154086x(ClassId annotationClassId, SourceElement source, List result) {
        Intrinsics.m151744j(annotationClassId, "annotationClassId");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(result, "result");
        if (SpecialJvmAnnotations.f176411a.m152344b().contains(annotationClassId)) {
            return null;
        }
        return mo154085w(annotationClassId, source, result);
    }

    /* JADX INFO: renamed from: z */
    protected abstract Object mo154087z(ProtoBuf.Annotation annotation, NameResolver nameResolver);
}
