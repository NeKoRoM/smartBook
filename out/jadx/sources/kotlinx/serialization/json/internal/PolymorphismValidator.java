package kotlinx.serialization.json.internal;

import com.google.android.gms.ads.RequestConfiguration;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.modules.SerializersModuleCollector;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\nH\u0002¢\u0006\u0004\b\u000f\u0010\u000eJX\u0010\u001a\u001a\u00020\f\"\b\b\u0000\u0010\u0011*\u00020\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\n2/\u0010\u0019\u001a+\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0014¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00150\u0013H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJM\u0010 \u001a\u00020\f\"\b\b\u0000\u0010\u001c*\u00020\u0010\"\b\b\u0001\u0010\u001d*\u00028\u00002\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\n2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00028\u00010\u0015H\u0016¢\u0006\u0004\b \u0010!JR\u0010%\u001a\u00020\f\"\b\b\u0000\u0010\u001c*\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\n2)\u0010$\u001a%\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\"\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010#0\u0013H\u0016¢\u0006\u0004\b%\u0010\u001bJT\u0010)\u001a\u00020\f\"\b\b\u0000\u0010\u001c*\u00020\u00102\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\n2+\u0010(\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(&\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010'0\u0013H\u0016¢\u0006\u0004\b)\u0010\u001bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010+¨\u0006,"}, m150671d2 = {"Lkotlinx/serialization/json/internal/PolymorphismValidator;", "Lkotlinx/serialization/modules/SerializersModuleCollector;", "", "useArrayPolymorphism", "", "discriminator", "<init>", "(ZLjava/lang/String;)V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "descriptor", "Lkotlin/reflect/KClass;", "actualClass", "", "g", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlin/reflect/KClass;)V", "f", "", RequestConfiguration.MAX_AD_CONTENT_RATING_T, "kClass", "Lkotlin/Function1;", "", "Lkotlinx/serialization/KSerializer;", "Lkotlin/ParameterName;", "name", "typeArgumentsSerializers", IronSourceConstants.EVENTS_PROVIDER, "e", "(Lkotlin/reflect/KClass;Lkotlin/jvm/functions/Function1;)V", "Base", "Sub", "baseClass", "actualSerializer", "c", "(Lkotlin/reflect/KClass;Lkotlin/reflect/KClass;Lkotlinx/serialization/KSerializer;)V", "value", "Lkotlinx/serialization/SerializationStrategy;", "defaultSerializerProvider", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "className", "Lkotlinx/serialization/DeserializationStrategy;", "defaultDeserializerProvider", "a", "Z", "Ljava/lang/String;", "kotlinx-serialization-json"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
public final class PolymorphismValidator implements SerializersModuleCollector {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final boolean useArrayPolymorphism;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String discriminator;

    public PolymorphismValidator(boolean z2, String discriminator) {
        Intrinsics.m151744j(discriminator, "discriminator");
        this.useArrayPolymorphism = z2;
        this.discriminator = discriminator;
    }

    /* JADX INFO: renamed from: f */
    private final void m160703f(SerialDescriptor descriptor, KClass actualClass) {
        int elementsCount = descriptor.getElementsCount();
        for (int i3 = 0; i3 < elementsCount; i3++) {
            String strMo55171f = descriptor.mo55171f(i3);
            if (Intrinsics.m151739e(strMo55171f, this.discriminator)) {
                throw new IllegalArgumentException("Polymorphic serializer for " + actualClass + " has property '" + strMo55171f + "' that conflicts with JSON class discriminator. You can either change class discriminator in JsonConfiguration, rename property with @SerialName annotation or fall back to array polymorphism");
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m160704g(SerialDescriptor descriptor, KClass actualClass) {
        SerialKind kind = descriptor.getKind();
        if ((kind instanceof PolymorphicKind) || Intrinsics.m151739e(kind, SerialKind.CONTEXTUAL.f182608a)) {
            throw new IllegalArgumentException("Serializer for " + actualClass.mo151714I() + " can't be registered as a subclass for polymorphic serialization because its kind " + kind + " is not concrete. To work with multiple hierarchies, register it as a base class.");
        }
        if (this.useArrayPolymorphism) {
            return;
        }
        if (Intrinsics.m151739e(kind, StructureKind.LIST.f182611a) || Intrinsics.m151739e(kind, StructureKind.MAP.f182612a) || (kind instanceof PrimitiveKind) || (kind instanceof SerialKind.ENUM)) {
            throw new IllegalArgumentException("Serializer for " + actualClass.mo151714I() + " of kind " + kind + " cannot be serialized polymorphically with class discriminator.");
        }
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: a */
    public void mo160705a(KClass baseClass, Function1 defaultDeserializerProvider) {
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(defaultDeserializerProvider, "defaultDeserializerProvider");
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: b */
    public void mo160706b(KClass baseClass, Function1 defaultSerializerProvider) {
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(defaultSerializerProvider, "defaultSerializerProvider");
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: c */
    public void mo160707c(KClass baseClass, KClass actualClass, KSerializer actualSerializer) {
        Intrinsics.m151744j(baseClass, "baseClass");
        Intrinsics.m151744j(actualClass, "actualClass");
        Intrinsics.m151744j(actualSerializer, "actualSerializer");
        SerialDescriptor descriptor = actualSerializer.getDescriptor();
        m160704g(descriptor, actualClass);
        if (this.useArrayPolymorphism) {
            return;
        }
        m160703f(descriptor, actualClass);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: d */
    public void mo160708d(KClass kClass, KSerializer kSerializer) {
        SerializersModuleCollector.DefaultImpls.m160776b(this, kClass, kSerializer);
    }

    @Override // kotlinx.serialization.modules.SerializersModuleCollector
    /* JADX INFO: renamed from: e */
    public void mo160709e(KClass kClass, Function1 provider) {
        Intrinsics.m151744j(kClass, "kClass");
        Intrinsics.m151744j(provider, "provider");
    }
}
