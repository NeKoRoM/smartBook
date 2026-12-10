package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.SpecialJvmAnnotations;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmProtoBufUtil;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotatedCallableKind;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes11.dex */
public abstract class AbstractBinaryClassAnnotationAndConstantLoader<A, C> extends AbstractBinaryClassAnnotationLoader<A, AnnotationsContainerWithConstants<? extends A, ? extends C>> implements AnnotationAndConstantLoader<A, C> {

    /* JADX INFO: renamed from: b */
    private final MemoizedFunctionToNotNull f177834b;

    public static final class AnnotationsContainerWithConstants<A, C> extends AbstractBinaryClassAnnotationLoader.AnnotationsContainer<A> {

        /* JADX INFO: renamed from: a */
        private final Map f177835a;

        /* JADX INFO: renamed from: b */
        private final Map f177836b;

        /* JADX INFO: renamed from: c */
        private final Map f177837c;

        public AnnotationsContainerWithConstants(Map memberAnnotations, Map propertyConstants, Map annotationParametersDefaultValues) {
            Intrinsics.m151744j(memberAnnotations, "memberAnnotations");
            Intrinsics.m151744j(propertyConstants, "propertyConstants");
            Intrinsics.m151744j(annotationParametersDefaultValues, "annotationParametersDefaultValues");
            this.f177835a = memberAnnotations;
            this.f177836b = propertyConstants;
            this.f177837c = annotationParametersDefaultValues;
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader.AnnotationsContainer
        /* JADX INFO: renamed from: a */
        public Map mo154054a() {
            return this.f177835a;
        }

        /* JADX INFO: renamed from: b */
        public final Map m154055b() {
            return this.f177837c;
        }

        /* JADX INFO: renamed from: c */
        public final Map m154056c() {
            return this.f177836b;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractBinaryClassAnnotationAndConstantLoader(StorageManager storageManager, KotlinClassFinder kotlinClassFinder) {
        super(kotlinClassFinder);
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(kotlinClassFinder, "kotlinClassFinder");
        this.f177834b = storageManager.mo157062i(new Function1<KotlinJvmBinaryClass, AnnotationsContainerWithConstants<? extends A, ? extends C>>() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$storage$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final AbstractBinaryClassAnnotationAndConstantLoader.AnnotationsContainerWithConstants invoke(KotlinJvmBinaryClass kotlinClass) {
                Intrinsics.m151744j(kotlinClass, "kotlinClass");
                return this.f177849g.m154045E(kotlinClass);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public final AnnotationsContainerWithConstants m154045E(final KotlinJvmBinaryClass kotlinJvmBinaryClass) {
        final HashMap map = new HashMap();
        final HashMap map2 = new HashMap();
        final HashMap map3 = new HashMap();
        kotlinJvmBinaryClass.mo153169a(new KotlinJvmBinaryClass.MemberVisitor() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers$1

            /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers$1$AnnotationVisitorForMethod */
            /* JADX INFO: loaded from: classes14.dex */
            public final class AnnotationVisitorForMethod extends MemberAnnotationVisitor implements KotlinJvmBinaryClass.MethodAnnotationVisitor {

                /* JADX INFO: renamed from: d */
                final /* synthetic */ C24972x2cf49cf1 f177844d;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnnotationVisitorForMethod(C24972x2cf49cf1 c24972x2cf49cf1, MemberSignature signature) {
                    super(c24972x2cf49cf1, signature);
                    Intrinsics.m151744j(signature, "signature");
                    this.f177844d = c24972x2cf49cf1;
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.MethodAnnotationVisitor
                /* JADX INFO: renamed from: b */
                public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154060b(int i3, ClassId classId, SourceElement source) {
                    Intrinsics.m151744j(classId, "classId");
                    Intrinsics.m151744j(source, "source");
                    MemberSignature memberSignatureM154196e = MemberSignature.f177929b.m154196e(m154061d(), i3);
                    List arrayList = (List) map.get(memberSignatureM154196e);
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        map.put(memberSignatureM154196e, arrayList);
                    }
                    return this.f177844d.f177839a.m154086x(classId, source, arrayList);
                }
            }

            /* JADX INFO: renamed from: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationsAndInitializers$1$MemberAnnotationVisitor */
            /* JADX INFO: loaded from: classes.dex */
            public class MemberAnnotationVisitor implements KotlinJvmBinaryClass.AnnotationVisitor {

                /* JADX INFO: renamed from: a */
                private final MemberSignature f177845a;

                /* JADX INFO: renamed from: b */
                private final ArrayList f177846b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ C24972x2cf49cf1 f177847c;

                public MemberAnnotationVisitor(C24972x2cf49cf1 c24972x2cf49cf1, MemberSignature signature) {
                    Intrinsics.m151744j(signature, "signature");
                    this.f177847c = c24972x2cf49cf1;
                    this.f177845a = signature;
                    this.f177846b = new ArrayList();
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                /* JADX INFO: renamed from: a */
                public void mo152346a() {
                    if (this.f177846b.isEmpty()) {
                        return;
                    }
                    map.put(this.f177845a, this.f177846b);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationVisitor
                /* JADX INFO: renamed from: c */
                public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo152347c(ClassId classId, SourceElement source) {
                    Intrinsics.m151744j(classId, "classId");
                    Intrinsics.m151744j(source, "source");
                    return this.f177847c.f177839a.m154086x(classId, source, this.f177846b);
                }

                /* JADX INFO: renamed from: d */
                protected final MemberSignature m154061d() {
                    return this.f177845a;
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.MemberVisitor
            /* JADX INFO: renamed from: a */
            public KotlinJvmBinaryClass.MethodAnnotationVisitor mo154058a(Name name, String desc) {
                Intrinsics.m151744j(name, "name");
                Intrinsics.m151744j(desc, "desc");
                MemberSignature.Companion companion = MemberSignature.f177929b;
                String strM155666b = name.m155666b();
                Intrinsics.m151743i(strM155666b, "name.asString()");
                return new AnnotationVisitorForMethod(this, companion.m154195d(strM155666b, desc));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.MemberVisitor
            /* JADX INFO: renamed from: b */
            public KotlinJvmBinaryClass.AnnotationVisitor mo154059b(Name name, String desc, Object obj) {
                Object objMo154049F;
                Intrinsics.m151744j(name, "name");
                Intrinsics.m151744j(desc, "desc");
                MemberSignature.Companion companion = MemberSignature.f177929b;
                String strM155666b = name.m155666b();
                Intrinsics.m151743i(strM155666b, "name.asString()");
                MemberSignature memberSignatureM154192a = companion.m154192a(strM155666b, desc);
                if (obj != null && (objMo154049F = this.f177839a.mo154049F(desc, obj)) != null) {
                    map2.put(memberSignatureM154192a, objMo154049F);
                }
                return new MemberAnnotationVisitor(this, memberSignatureM154192a);
            }
        }, m154080q(kotlinJvmBinaryClass));
        return new AnnotationsContainerWithConstants(map, map2, map3);
    }

    /* JADX INFO: renamed from: G */
    private final Object m154046G(ProtoContainer protoContainer, ProtoBuf.Property property, AnnotatedCallableKind annotatedCallableKind, KotlinType kotlinType, Function2 function2) {
        Object objInvoke;
        KotlinJvmBinaryClass kotlinJvmBinaryClassM154079o = m154079o(protoContainer, m154083u(protoContainer, true, true, Flags.f178575A.mo155380d(property.m154897X()), JvmProtoBufUtil.m155603f(property)));
        if (kotlinJvmBinaryClassM154079o == null) {
            return null;
        }
        MemberSignature memberSignatureM154081r = m154081r(property, protoContainer.m156856b(), protoContainer.m156858d(), annotatedCallableKind, kotlinJvmBinaryClassM154079o.mo153170b().m154238d().m155374d(DeserializedDescriptorResolver.f177886b.m154139a()));
        if (memberSignatureM154081r == null || (objInvoke = function2.invoke(this.f177834b.invoke(kotlinJvmBinaryClassM154079o), memberSignatureM154081r)) == null) {
            return null;
        }
        return UnsignedTypes.m152497d(kotlinType) ? mo154050H(objInvoke) : objInvoke;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public AnnotationsContainerWithConstants mo154053p(KotlinJvmBinaryClass binaryClass) {
        Intrinsics.m151744j(binaryClass, "binaryClass");
        return (AnnotationsContainerWithConstants) this.f177834b.invoke(binaryClass);
    }

    /* JADX INFO: renamed from: D */
    protected final boolean m154048D(ClassId annotationClassId, Map arguments) {
        Intrinsics.m151744j(annotationClassId, "annotationClassId");
        Intrinsics.m151744j(arguments, "arguments");
        if (!Intrinsics.m151739e(annotationClassId, SpecialJvmAnnotations.f176411a.m152343a())) {
            return false;
        }
        Object obj = arguments.get(Name.m155663g("value"));
        KClassValue kClassValue = obj instanceof KClassValue ? (KClassValue) obj : null;
        if (kClassValue == null) {
            return false;
        }
        Object objMo156566b = kClassValue.mo156566b();
        KClassValue.Value.NormalClass normalClass = objMo156566b instanceof KClassValue.Value.NormalClass ? (KClassValue.Value.NormalClass) objMo156566b : null;
        if (normalClass == null) {
            return false;
        }
        return m154084v(normalClass.m156599b());
    }

    /* JADX INFO: renamed from: F */
    protected abstract Object mo154049F(String str, Object obj);

    /* JADX INFO: renamed from: H */
    protected abstract Object mo154050H(Object obj);

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: e */
    public Object mo154051e(ProtoContainer container, ProtoBuf.Property proto, KotlinType expectedType) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(expectedType, "expectedType");
        return m154046G(container, proto, AnnotatedCallableKind.PROPERTY, expectedType, new Function2<AnnotationsContainerWithConstants<? extends A, ? extends C>, MemberSignature, C>() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadPropertyConstant$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AbstractBinaryClassAnnotationAndConstantLoader.AnnotationsContainerWithConstants loadConstantFromProperty, MemberSignature it) {
                Intrinsics.m151744j(loadConstantFromProperty, "$this$loadConstantFromProperty");
                Intrinsics.m151744j(it, "it");
                return loadConstantFromProperty.m154056c().get(it);
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: j */
    public Object mo154052j(ProtoContainer container, ProtoBuf.Property proto, KotlinType expectedType) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(expectedType, "expectedType");
        return m154046G(container, proto, AnnotatedCallableKind.PROPERTY_GETTER, expectedType, new Function2<AnnotationsContainerWithConstants<? extends A, ? extends C>, MemberSignature, C>() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader$loadAnnotationDefaultValue$1
            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AbstractBinaryClassAnnotationAndConstantLoader.AnnotationsContainerWithConstants loadConstantFromProperty, MemberSignature it) {
                Intrinsics.m151744j(loadConstantFromProperty, "$this$loadConstantFromProperty");
                Intrinsics.m151744j(it, "it");
                return loadConstantFromProperty.m154055b().get(it);
            }
        });
    }
}
