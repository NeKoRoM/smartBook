package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractLazyTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* JADX INFO: loaded from: classes10.dex */
@SourceDebugExtension
public final class DeserializedTypeParameterDescriptor extends AbstractLazyTypeParameterDescriptor {

    /* JADX INFO: renamed from: m */
    private final DeserializationContext f179688m;

    /* JADX INFO: renamed from: n */
    private final ProtoBuf.TypeParameter f179689n;

    /* JADX INFO: renamed from: o */
    private final DeserializedAnnotations f179690o;

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedTypeParameterDescriptor(DeserializationContext c3, ProtoBuf.TypeParameter proto, int i3) {
        Intrinsics.m151744j(c3, "c");
        Intrinsics.m151744j(proto, "proto");
        StorageManager storageManagerM156820h = c3.m156820h();
        DeclarationDescriptor declarationDescriptorM156817e = c3.m156817e();
        Annotations annotationsM152862b = Annotations.f176841A8.m152862b();
        Name nameM156853b = NameResolverUtilKt.m156853b(c3.m156819g(), proto.m155200K());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f179520a;
        ProtoBuf.TypeParameter.Variance varianceM155206Q = proto.m155206Q();
        Intrinsics.m151743i(varianceM155206Q, "proto.variance");
        super(storageManagerM156820h, declarationDescriptorM156817e, annotationsM152862b, nameM156853b, protoEnumFlags.m156867d(varianceM155206Q), proto.m155201L(), i3, SourceElement.f176800a, SupertypeLoopChecker.EMPTY.f176802a);
        this.f179688m = c3;
        this.f179689n = proto;
        this.f179690o = new DeserializedAnnotations(c3.m156820h(), new Function0<List<? extends AnnotationDescriptor>>() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor$annotations$1
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                return CollectionsKt.m151137o1(this.f179691g.f179688m.m156815c().m156787d().mo154073d(this.f179691g.m157045K0(), this.f179691g.f179688m.m156819g()));
            }
        });
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: H0 */
    protected List mo152902H0() {
        List listM155414s = ProtoTypeTableUtilKt.m155414s(this.f179689n, this.f179688m.m156822j());
        if (listM155414s.isEmpty()) {
            return CollectionsKt.m151033e(DescriptorUtilsKt.m156621j(this).m152457y());
        }
        List list = listM155414s;
        TypeDeserializer typeDeserializerM156821i = this.f179688m.m156821i();
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(typeDeserializerM156821i.m156889q((ProtoBuf.Type) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotatedImpl, kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    /* JADX INFO: renamed from: J0, reason: merged with bridge method [inline-methods] */
    public DeserializedAnnotations getAnnotations() {
        return this.f179690o;
    }

    /* JADX INFO: renamed from: K0 */
    public final ProtoBuf.TypeParameter m157045K0() {
        return this.f179689n;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeParameterDescriptor
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public Void mo152901G0(KotlinType type) {
        Intrinsics.m151744j(type, "type");
        throw new IllegalStateException("There should be no cycles for deserialized type parameters, but found for: " + this);
    }
}
