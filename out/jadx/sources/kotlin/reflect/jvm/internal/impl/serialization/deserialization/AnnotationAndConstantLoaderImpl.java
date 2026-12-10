package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.serialization.SerializerExtensionProtocol;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes7.dex */
@SourceDebugExtension
public final class AnnotationAndConstantLoaderImpl implements AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> {

    /* JADX INFO: renamed from: a */
    private final SerializerExtensionProtocol f179408a;

    /* JADX INFO: renamed from: b */
    private final AnnotationDeserializer f179409b;

    /* JADX INFO: loaded from: classes10.dex */
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f179410a;

        static {
            int[] iArr = new int[AnnotatedCallableKind.values().length];
            try {
                iArr[AnnotatedCallableKind.PROPERTY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_GETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AnnotatedCallableKind.PROPERTY_SETTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f179410a = iArr;
        }
    }

    public AnnotationAndConstantLoaderImpl(ModuleDescriptor module, NotFoundClasses notFoundClasses, SerializerExtensionProtocol protocol) {
        Intrinsics.m151744j(module, "module");
        Intrinsics.m151744j(notFoundClasses, "notFoundClasses");
        Intrinsics.m151744j(protocol, "protocol");
        this.f179408a = protocol;
        this.f179409b = new AnnotationDeserializer(module, notFoundClasses);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: a */
    public List mo154070a(ProtoContainer container, MessageLite callableProto, AnnotatedCallableKind kind, int i3, ProtoBuf.ValueParameter proto) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(callableProto, "callableProto");
        Intrinsics.m151744j(kind, "kind");
        Intrinsics.m151744j(proto, "proto");
        List listN = (List) proto.m155932r(this.f179408a.m156745h());
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f179409b.m156767a((ProtoBuf.Annotation) it.next(), container.m156856b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: b */
    public List mo154071b(ProtoContainer.Class container) {
        Intrinsics.m151744j(container, "container");
        List listN = (List) container.m156860f().m155932r(this.f179408a.m156738a());
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f179409b.m156767a((ProtoBuf.Annotation) it.next(), container.m156856b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: c */
    public List mo154072c(ProtoContainer container, ProtoBuf.EnumEntry proto) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        List listN = (List) proto.m155932r(this.f179408a.m156741d());
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f179409b.m156767a((ProtoBuf.Annotation) it.next(), container.m156856b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: d */
    public List mo154073d(ProtoBuf.TypeParameter proto, NameResolver nameResolver) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        List listN = (List) proto.m155932r(this.f179408a.m156753p());
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f179409b.m156767a((ProtoBuf.Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: f */
    public List mo154074f(ProtoContainer container, ProtoBuf.Property proto) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        GeneratedMessageLite.GeneratedExtension generatedExtensionM156747j = this.f179408a.m156747j();
        List listN = generatedExtensionM156747j != null ? (List) proto.m155932r(generatedExtensionM156747j) : null;
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f179409b.m156767a((ProtoBuf.Annotation) it.next(), container.m156856b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: g */
    public List mo154075g(ProtoContainer container, MessageLite proto, AnnotatedCallableKind kind) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(kind, "kind");
        List listN = null;
        if (proto instanceof ProtoBuf.Function) {
            GeneratedMessageLite.GeneratedExtension generatedExtensionM156744g = this.f179408a.m156744g();
            if (generatedExtensionM156744g != null) {
                listN = (List) ((ProtoBuf.Function) proto).m155932r(generatedExtensionM156744g);
            }
        } else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i3 = WhenMappings.f179410a[kind.ordinal()];
            if (i3 != 1 && i3 != 2 && i3 != 3) {
                throw new IllegalStateException(("Unsupported callable kind with property proto for receiver annotations: " + kind).toString());
            }
            GeneratedMessageLite.GeneratedExtension generatedExtensionM156749l = this.f179408a.m156749l();
            if (generatedExtensionM156749l != null) {
                listN = (List) ((ProtoBuf.Property) proto).m155932r(generatedExtensionM156749l);
            }
        }
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f179409b.m156767a((ProtoBuf.Annotation) it.next(), container.m156856b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: h */
    public List mo154076h(ProtoBuf.Type proto, NameResolver nameResolver) {
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(nameResolver, "nameResolver");
        List listN = (List) proto.m155932r(this.f179408a.m156752o());
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f179409b.m156767a((ProtoBuf.Annotation) it.next(), nameResolver));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: i */
    public List mo154077i(ProtoContainer container, MessageLite proto, AnnotatedCallableKind kind) {
        List listN;
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(kind, "kind");
        if (proto instanceof ProtoBuf.Constructor) {
            listN = (List) ((ProtoBuf.Constructor) proto).m155932r(this.f179408a.m156740c());
        } else if (proto instanceof ProtoBuf.Function) {
            listN = (List) ((ProtoBuf.Function) proto).m155932r(this.f179408a.m156743f());
        } else {
            if (!(proto instanceof ProtoBuf.Property)) {
                throw new IllegalStateException(("Unknown message: " + proto).toString());
            }
            int i3 = WhenMappings.f179410a[kind.ordinal()];
            if (i3 == 1) {
                listN = (List) ((ProtoBuf.Property) proto).m155932r(this.f179408a.m156746i());
            } else if (i3 == 2) {
                listN = (List) ((ProtoBuf.Property) proto).m155932r(this.f179408a.m156750m());
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("Unsupported callable kind with property proto");
                }
                listN = (List) ((ProtoBuf.Property) proto).m155932r(this.f179408a.m156751n());
            }
        }
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f179409b.m156767a((ProtoBuf.Annotation) it.next(), container.m156856b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationLoader
    /* JADX INFO: renamed from: k */
    public List mo154078k(ProtoContainer container, ProtoBuf.Property proto) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        GeneratedMessageLite.GeneratedExtension generatedExtensionM156748k = this.f179408a.m156748k();
        List listN = generatedExtensionM156748k != null ? (List) proto.m155932r(generatedExtensionM156748k) : null;
        if (listN == null) {
            listN = CollectionsKt.m151042n();
        }
        List list = listN;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(this.f179409b.m156767a((ProtoBuf.Annotation) it.next(), container.m156856b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public ConstantValue mo154052j(ProtoContainer container, ProtoBuf.Property proto, KotlinType expectedType) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(expectedType, "expectedType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AnnotationAndConstantLoader
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public ConstantValue mo154051e(ProtoContainer container, ProtoBuf.Property proto, KotlinType expectedType) {
        Intrinsics.m151744j(container, "container");
        Intrinsics.m151744j(proto, "proto");
        Intrinsics.m151744j(expectedType, "expectedType");
        ProtoBuf.Annotation.Argument.Value value = (ProtoBuf.Annotation.Argument.Value) ProtoBufUtilKt.m155394a(proto, this.f179408a.m156739b());
        if (value == null) {
            return null;
        }
        return this.f179409b.m156768f(expectedType, value, container.m156856b());
    }
}
