package kotlinx.serialization.descriptors;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.internal.SerialDescriptorForNullable;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001d\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\u0007\u001a\u00020\u0001*\u00020\u00012\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\"$\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0005*\u00020\u00018FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\u000e"}, m150671d2 = {"Lkotlinx/serialization/modules/SerializersModule;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/modules/SerializersModule;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/descriptors/SerialDescriptor;", "Lkotlin/reflect/KClass;", "context", "c", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/reflect/KClass;)Lkotlinx/serialization/descriptors/SerialDescriptor;", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlin/reflect/KClass;", "getCapturedKClass$annotations", "(Lkotlinx/serialization/descriptors/SerialDescriptor;)V", "capturedKClass", "kotlinx-serialization-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class ContextAwareKt {
    /* JADX INFO: renamed from: a */
    public static final KClass m159932a(SerialDescriptor serialDescriptor) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        if (serialDescriptor instanceof ContextDescriptor) {
            return ((ContextDescriptor) serialDescriptor).kClass;
        }
        if (serialDescriptor instanceof SerialDescriptorForNullable) {
            return m159932a(((SerialDescriptorForNullable) serialDescriptor).getOriginal());
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static final SerialDescriptor m159933b(SerializersModule serializersModule, SerialDescriptor descriptor) {
        KSerializer kSerializerM160766c;
        Intrinsics.m151744j(serializersModule, "<this>");
        Intrinsics.m151744j(descriptor, "descriptor");
        KClass kClassM159932a = m159932a(descriptor);
        if (kClassM159932a == null || (kSerializerM160766c = SerializersModule.m160766c(serializersModule, kClassM159932a, null, 2, null)) == null) {
            return null;
        }
        return kSerializerM160766c.getDescriptor();
    }

    /* JADX INFO: renamed from: c */
    public static final SerialDescriptor m159934c(SerialDescriptor serialDescriptor, KClass context) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        Intrinsics.m151744j(context, "context");
        return new ContextDescriptor(serialDescriptor, context);
    }
}
