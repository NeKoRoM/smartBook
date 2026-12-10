package kotlinx.serialization;

import com.google.android.gms.ads.RequestConfiguration;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BI\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00060\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0\b¢\u0006\u0004\b\f\u0010\rBY\b\u0011\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\u0012\u0014\u0010\t\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u00060\b\u0012\u0014\u0010\u000b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0\b\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\b¢\u0006\u0004\b\f\u0010\u0010J)\u0010\u0015\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00142\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u001b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u001a2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00028\u0000H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001c\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000e0!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u001b\u0010)\u001a\u00020%8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010&\u001a\u0004\b'\u0010(R0\u0010,\u001a\u001e\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\u0006\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010+R(\u0010-\u001a\u0016\u0012\u0004\u0012\u00020\u0004\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000\n0*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010+¨\u0006."}, m150671d2 = {"Lkotlinx/serialization/SealedClassSerializer;", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "Lkotlinx/serialization/internal/AbstractPolymorphicSerializer;", "", "serialName", "Lkotlin/reflect/KClass;", "baseClass", "", "subclasses", "Lkotlinx/serialization/KSerializer;", "subclassSerializers", "<init>", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/reflect/KClass;[Lkotlinx/serialization/KSerializer;)V", "", "classAnnotations", "(Ljava/lang/String;Lkotlin/reflect/KClass;[Lkotlin/reflect/KClass;[Lkotlinx/serialization/KSerializer;[Ljava/lang/annotation/Annotation;)V", "Lkotlinx/serialization/encoding/CompositeDecoder;", "decoder", "klassName", "Lkotlinx/serialization/DeserializationStrategy;", "c", "(Lkotlinx/serialization/encoding/CompositeDecoder;Ljava/lang/String;)Lkotlinx/serialization/DeserializationStrategy;", "Lkotlinx/serialization/encoding/Encoder;", "encoder", "value", "Lkotlinx/serialization/SerializationStrategy;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lkotlinx/serialization/encoding/Encoder;Ljava/lang/Object;)Lkotlinx/serialization/SerializationStrategy;", "a", "Lkotlin/reflect/KClass;", "e", "()Lkotlin/reflect/KClass;", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "_annotations", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlin/Lazy;", "getDescriptor", "()Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "", "Ljava/util/Map;", "class2Serializer", "serialName2Serializer", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@InternalSerializationApi
@SourceDebugExtension
public final class SealedClassSerializer<T> extends AbstractPolymorphicSerializer<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final KClass baseClass;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private List _annotations;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final Lazy descriptor;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Map class2Serializer;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Map serialName2Serializer;

    public SealedClassSerializer(final String serialName, KClass baseClass, KClass[] subclasses, KSerializer[] subclassSerializers) {
        Intrinsics.m151744j(serialName, "serialName");
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(subclasses, "subclasses");
        Intrinsics.m151744j(subclassSerializers, "subclassSerializers");
        this.baseClass = baseClass;
        this._annotations = CollectionsKt.m151042n();
        this.descriptor = LazyKt.m150665a(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: kotlinx.serialization.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SealedClassSerializer.m159834i(serialName, this);
            }
        });
        if (subclasses.length != subclassSerializers.length) {
            throw new IllegalArgumentException("All subclasses of sealed class " + getBaseClass().mo151714I() + " should be marked @Serializable");
        }
        Map mapZ = MapsKt.m151221z(ArraysKt.m150947M1(subclasses, subclassSerializers));
        this.class2Serializer = mapZ;
        final Set setEntrySet = mapZ.entrySet();
        Grouping<Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>, String> grouping = new Grouping<Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>, String>() { // from class: kotlinx.serialization.SealedClassSerializer$special$$inlined$groupingBy$1
            @Override // kotlin.collections.Grouping
            /* JADX INFO: renamed from: a */
            public Object mo151016a(Object element) {
                return ((KSerializer) ((Map.Entry) element).getValue()).getDescriptor().getSerialName();
            }

            @Override // kotlin.collections.Grouping
            /* JADX INFO: renamed from: b */
            public Iterator mo151017b() {
                return setEntrySet.iterator();
            }
        };
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator itMo151017b = grouping.mo151017b();
        while (itMo151017b.hasNext()) {
            Object next = itMo151017b.next();
            Object objMo151016a = grouping.mo151016a(next);
            Object obj = linkedHashMap.get(objMo151016a);
            if (obj == null) {
                linkedHashMap.containsKey(objMo151016a);
            }
            Map.Entry entry = (Map.Entry) next;
            Map.Entry entry2 = (Map.Entry) obj;
            String str = (String) objMo151016a;
            if (entry2 != null) {
                throw new IllegalStateException(("Multiple sealed subclasses of '" + getBaseClass() + "' have the same serial name '" + str + "': '" + entry2.getKey() + "', '" + entry.getKey() + '\'').toString());
            }
            linkedHashMap.put(objMo151016a, entry);
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt.m151195f(linkedHashMap.size()));
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry3.getKey(), (KSerializer) ((Map.Entry) entry3.getValue()).getValue());
        }
        this.serialName2Serializer = linkedHashMap2;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SealedClassSerializer(String serialName, KClass baseClass, KClass[] subclasses, KSerializer[] subclassSerializers, Annotation[] classAnnotations) {
        this(serialName, baseClass, subclasses, subclassSerializers);
        Intrinsics.m151744j(serialName, "serialName");
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(subclasses, "subclasses");
        Intrinsics.m151744j(subclassSerializers, "subclassSerializers");
        Intrinsics.m151744j(classAnnotations, "classAnnotations");
        this._annotations = ArraysKt.m150870g(classAnnotations);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final SerialDescriptor m159834i(String serialName, final SealedClassSerializer this$0) {
        Intrinsics.m151744j(serialName, "$serialName");
        Intrinsics.m151744j(this$0, "this$0");
        return SerialDescriptorsKt.m159951d(serialName, PolymorphicKind.SEALED.f182580a, new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SealedClassSerializer.m159835j(this.f182568b, (ClassSerialDescriptorBuilder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final Unit m159835j(final SealedClassSerializer this$0, ClassSerialDescriptorBuilder buildSerialDescriptor) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(buildSerialDescriptor, "$this$buildSerialDescriptor");
        ClassSerialDescriptorBuilder.m159924b(buildSerialDescriptor, "type", BuiltinSerializersKt.m159894I(StringCompanionObject.f175975a).getDescriptor(), null, false, 12, null);
        ClassSerialDescriptorBuilder.m159924b(buildSerialDescriptor, "value", SerialDescriptorsKt.m159951d("kotlinx.serialization.Sealed<" + this$0.getBaseClass().mo151714I() + '>', SerialKind.CONTEXTUAL.f182608a, new SerialDescriptor[0], new Function1() { // from class: kotlinx.serialization.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SealedClassSerializer.m159836k(this.f182618b, (ClassSerialDescriptorBuilder) obj);
            }
        }), null, false, 12, null);
        buildSerialDescriptor.m159931h(this$0._annotations);
        return Unit.f175455a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final Unit m159836k(SealedClassSerializer this$0, ClassSerialDescriptorBuilder buildSerialDescriptor) {
        Intrinsics.m151744j(this$0, "this$0");
        Intrinsics.m151744j(buildSerialDescriptor, "$this$buildSerialDescriptor");
        for (Map.Entry entry : this$0.serialName2Serializer.entrySet()) {
            ClassSerialDescriptorBuilder.m159924b(buildSerialDescriptor, (String) entry.getKey(), ((KSerializer) entry.getValue()).getDescriptor(), null, false, 12, null);
        }
        return Unit.f175455a;
    }

    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
    /* JADX INFO: renamed from: c */
    public DeserializationStrategy mo159837c(CompositeDecoder decoder, String klassName) {
        Intrinsics.m151744j(decoder, "decoder");
        KSerializer kSerializer = (KSerializer) this.serialName2Serializer.get(klassName);
        return kSerializer != null ? kSerializer : super.mo159837c(decoder, klassName);
    }

    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
    /* JADX INFO: renamed from: d */
    public SerializationStrategy mo159838d(Encoder encoder, Object value) {
        Intrinsics.m151744j(encoder, "encoder");
        Intrinsics.m151744j(value, "value");
        SerializationStrategy serializationStrategyMo159838d = (KSerializer) this.class2Serializer.get(Reflection.m151767b(value.getClass()));
        if (serializationStrategyMo159838d == null) {
            serializationStrategyMo159838d = super.mo159838d(encoder, value);
        }
        if (serializationStrategyMo159838d != null) {
            return serializationStrategyMo159838d;
        }
        return null;
    }

    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
    /* JADX INFO: renamed from: e, reason: from getter */
    public KClass getBaseClass() {
        return this.baseClass;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.descriptor.getValue();
    }
}
