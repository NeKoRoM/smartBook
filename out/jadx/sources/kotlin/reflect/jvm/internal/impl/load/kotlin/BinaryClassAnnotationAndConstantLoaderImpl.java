package kotlin.reflect.jvm.internal.impl.load.kotlin;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.deserialization.JvmMetadataVersion;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.AnnotationValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ErrorValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.KClassValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.LongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ShortValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UByteValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UIntValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ULongValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.UShortValue;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
public final class BinaryClassAnnotationAndConstantLoaderImpl extends AbstractBinaryClassAnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> {

    /* JADX INFO: renamed from: c */
    private final ModuleDescriptor f177858c;

    /* JADX INFO: renamed from: d */
    private final NotFoundClasses f177859d;

    /* JADX INFO: renamed from: e */
    private final AnnotationDeserializer f177860e;

    /* JADX INFO: renamed from: f */
    private JvmMetadataVersion f177861f;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: loaded from: classes.dex */
    abstract class AbstractAnnotationArgumentVisitor implements KotlinJvmBinaryClass.AnnotationArgumentVisitor {
        public AbstractAnnotationArgumentVisitor() {
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: b */
        public void mo154098b(Name name, ClassId enumClassId, Name enumEntryName) {
            Intrinsics.m151744j(enumClassId, "enumClassId");
            Intrinsics.m151744j(enumEntryName, "enumEntryName");
            mo154104h(name, new EnumValue(enumClassId, enumEntryName));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: c */
        public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154099c(final Name name, ClassId classId) {
            Intrinsics.m151744j(classId, "classId");
            final ArrayList arrayList = new ArrayList();
            BinaryClassAnnotationAndConstantLoaderImpl binaryClassAnnotationAndConstantLoaderImpl = BinaryClassAnnotationAndConstantLoaderImpl.this;
            SourceElement NO_SOURCE = SourceElement.f176800a;
            Intrinsics.m151743i(NO_SOURCE, "NO_SOURCE");
            final KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo154085w = binaryClassAnnotationAndConstantLoaderImpl.mo154085w(classId, NO_SOURCE, arrayList);
            Intrinsics.m151741g(annotationArgumentVisitorMo154085w);
            return new KotlinJvmBinaryClass.AnnotationArgumentVisitor(this, name, arrayList) { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl$AbstractAnnotationArgumentVisitor$visitAnnotation$1

                /* JADX INFO: renamed from: a */
                private final /* synthetic */ KotlinJvmBinaryClass.AnnotationArgumentVisitor f177863a;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ BinaryClassAnnotationAndConstantLoaderImpl.AbstractAnnotationArgumentVisitor f177865c;

                /* JADX INFO: renamed from: d */
                final /* synthetic */ Name f177866d;

                /* JADX INFO: renamed from: e */
                final /* synthetic */ ArrayList f177867e;

                {
                    this.f177865c = this;
                    this.f177866d = name;
                    this.f177867e = arrayList;
                    this.f177863a = this.f177864b;
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
                /* JADX INFO: renamed from: a */
                public void mo154105a() {
                    this.f177864b.mo154105a();
                    this.f177865c.mo154104h(this.f177866d, new AnnotationValue((AnnotationDescriptor) CollectionsKt.m151111Y0(this.f177867e)));
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
                /* JADX INFO: renamed from: b */
                public void mo154098b(Name name2, ClassId enumClassId, Name enumEntryName) {
                    Intrinsics.m151744j(enumClassId, "enumClassId");
                    Intrinsics.m151744j(enumEntryName, "enumEntryName");
                    this.f177863a.mo154098b(name2, enumClassId, enumEntryName);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
                /* JADX INFO: renamed from: c */
                public KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154099c(Name name2, ClassId classId2) {
                    Intrinsics.m151744j(classId2, "classId");
                    return this.f177863a.mo154099c(name2, classId2);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
                /* JADX INFO: renamed from: d */
                public void mo154100d(Name name2, ClassLiteralValue value) {
                    Intrinsics.m151744j(value, "value");
                    this.f177863a.mo154100d(name2, value);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
                /* JADX INFO: renamed from: e */
                public void mo154101e(Name name2, Object obj) {
                    this.f177863a.mo154101e(name2, obj);
                }

                @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
                /* JADX INFO: renamed from: f */
                public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo154102f(Name name2) {
                    return this.f177863a.mo154102f(name2);
                }
            };
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: d */
        public void mo154100d(Name name, ClassLiteralValue value) {
            Intrinsics.m151744j(value, "value");
            mo154104h(name, new KClassValue(value));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: e */
        public void mo154101e(Name name, Object obj) {
            mo154104h(name, BinaryClassAnnotationAndConstantLoaderImpl.this.m154092J(name, obj));
        }

        @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
        /* JADX INFO: renamed from: f */
        public KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor mo154102f(Name name) {
            return new C24975x4262547b(BinaryClassAnnotationAndConstantLoaderImpl.this, name, this);
        }

        /* JADX INFO: renamed from: g */
        public abstract void mo154103g(Name name, ArrayList arrayList);

        /* JADX INFO: renamed from: h */
        public abstract void mo154104h(Name name, ConstantValue constantValue);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BinaryClassAnnotationAndConstantLoaderImpl(ModuleDescriptor module, NotFoundClasses notFoundClasses, StorageManager storageManager, KotlinClassFinder kotlinClassFinder) {
        super(storageManager, kotlinClassFinder);
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(notFoundClasses, "notFoundClasses");
        Intrinsics.m151744j(storageManager, "storageManager");
        Intrinsics.m151744j(kotlinClassFinder, "kotlinClassFinder");
        this.f177858c = module;
        this.f177859d = notFoundClasses;
        this.f177860e = new AnnotationDeserializer(module, notFoundClasses);
        this.f177861f = JvmMetadataVersion.f178730i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final ConstantValue m154092J(Name name, Object obj) {
        ConstantValue constantValueM156570c = ConstantValueFactory.f179238a.m156570c(obj, this.f177858c);
        if (constantValueM156570c != null) {
            return constantValueM156570c;
        }
        return ErrorValue.f179242b.m156575a("Unsupported annotation argument: " + name);
    }

    /* JADX INFO: renamed from: M */
    private final ClassDescriptor m154093M(ClassId classId) {
        return FindClassInModuleKt.m152735c(this.f177858c, classId, this.f177859d);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public ConstantValue mo154049F(String desc, Object initializer) {
        Intrinsics.m151744j(desc, "desc");
        Intrinsics.m151744j(initializer, "initializer");
        if (StringsKt.m158007W("ZBCS", desc, false, 2, null)) {
            int iIntValue = ((Integer) initializer).intValue();
            int iHashCode = desc.hashCode();
            if (iHashCode == 66) {
                if (desc.equals("B")) {
                    initializer = Byte.valueOf((byte) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 67) {
                if (desc.equals("C")) {
                    initializer = Character.valueOf((char) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 83) {
                if (desc.equals("S")) {
                    initializer = Short.valueOf((short) iIntValue);
                }
                throw new AssertionError(desc);
            }
            if (iHashCode == 90 && desc.equals("Z")) {
                initializer = Boolean.valueOf(iIntValue != 0);
            }
            throw new AssertionError(desc);
        }
        return ConstantValueFactory.f179238a.m156570c(initializer, this.f177858c);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public AnnotationDescriptor mo154087z(ProtoBuf.Annotation proto, NameResolver nameResolver) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        return this.f177860e.m156767a(proto, nameResolver);
    }

    /* JADX INFO: renamed from: N */
    public void m154096N(JvmMetadataVersion jvmMetadataVersion) {
        Intrinsics.m151744j(jvmMetadataVersion, "<set-?>");
        this.f177861f = jvmMetadataVersion;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationAndConstantLoader
    /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
    public ConstantValue mo154050H(ConstantValue constant) {
        ConstantValue uLongValue;
        Intrinsics.m151744j(constant, "constant");
        if (constant instanceof ByteValue) {
            uLongValue = new UByteValue(((Number) ((ByteValue) constant).mo156566b()).byteValue());
        } else if (constant instanceof ShortValue) {
            uLongValue = new UShortValue(((Number) ((ShortValue) constant).mo156566b()).shortValue());
        } else if (constant instanceof IntValue) {
            uLongValue = new UIntValue(((Number) ((IntValue) constant).mo156566b()).intValue());
        } else {
            if (!(constant instanceof LongValue)) {
                return constant;
            }
            uLongValue = new ULongValue(((Number) ((LongValue) constant).mo156566b()).longValue());
        }
        return uLongValue;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: t */
    public JvmMetadataVersion mo154082t() {
        return this.f177861f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.AbstractBinaryClassAnnotationLoader
    /* JADX INFO: renamed from: w */
    protected KotlinJvmBinaryClass.AnnotationArgumentVisitor mo154085w(final ClassId annotationClassId, final SourceElement source, final List result) {
        Intrinsics.m151744j(annotationClassId, "annotationClassId");
        Intrinsics.m151744j(source, "source");
        Intrinsics.m151744j(result, "result");
        final ClassDescriptor classDescriptorM154093M = m154093M(annotationClassId);
        return new AbstractAnnotationArgumentVisitor() { // from class: kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl$loadAnnotation$1

            /* JADX INFO: renamed from: b */
            private final HashMap f177876b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super();
                this.f177876b = new HashMap();
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass.AnnotationArgumentVisitor
            /* JADX INFO: renamed from: a */
            public void mo154105a() {
                if (this.f177877c.m154048D(annotationClassId, this.f177876b) || this.f177877c.m154084v(annotationClassId)) {
                    return;
                }
                result.add(new AnnotationDescriptorImpl(classDescriptorM154093M.mo152678r(), this.f177876b, source));
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl.AbstractAnnotationArgumentVisitor
            /* JADX INFO: renamed from: g */
            public void mo154103g(Name name, ArrayList elements) {
                Intrinsics.m151744j(elements, "elements");
                if (name == null) {
                    return;
                }
                ValueParameterDescriptor valueParameterDescriptorM153516b = DescriptorResolverUtils.m153516b(name, classDescriptorM154093M);
                if (valueParameterDescriptorM153516b != null) {
                    HashMap map = this.f177876b;
                    ConstantValueFactory constantValueFactory = ConstantValueFactory.f179238a;
                    List listM157697c = kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m157697c(elements);
                    KotlinType type = valueParameterDescriptorM153516b.getType();
                    Intrinsics.m151743i(type, "parameter.type");
                    map.put(name, constantValueFactory.m156569b(listM157697c, type));
                    return;
                }
                if (this.f177877c.m154084v(annotationClassId) && Intrinsics.m151739e(name.m155666b(), "value")) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : elements) {
                        if (obj instanceof AnnotationValue) {
                            arrayList.add(obj);
                        }
                    }
                    List list = result;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        list.add((AnnotationDescriptor) ((AnnotationValue) it.next()).mo156566b());
                    }
                }
            }

            @Override // kotlin.reflect.jvm.internal.impl.load.kotlin.BinaryClassAnnotationAndConstantLoaderImpl.AbstractAnnotationArgumentVisitor
            /* JADX INFO: renamed from: h */
            public void mo154104h(Name name, ConstantValue value) {
                Intrinsics.m151744j(value, "value");
                if (name != null) {
                    this.f177876b.put(name, value);
                }
            }
        };
    }
}
