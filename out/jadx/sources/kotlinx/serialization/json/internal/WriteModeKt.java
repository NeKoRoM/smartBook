package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.ContextAwareKt;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* JADX INFO: loaded from: classes12.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001b\u0010\b\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m150671d2 = {"Lkotlinx/serialization/json/Json;", "Lkotlinx/serialization/descriptors/SerialDescriptor;", CampaignEx.JSON_KEY_DESC, "Lkotlinx/serialization/json/internal/WriteMode;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lkotlinx/serialization/json/Json;Lkotlinx/serialization/descriptors/SerialDescriptor;)Lkotlinx/serialization/json/internal/WriteMode;", "Lkotlinx/serialization/modules/SerializersModule;", "module", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;Lkotlinx/serialization/modules/SerializersModule;)Lkotlinx/serialization/descriptors/SerialDescriptor;", "kotlinx-serialization-json"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class WriteModeKt {
    /* JADX INFO: renamed from: a */
    public static final SerialDescriptor m160746a(SerialDescriptor serialDescriptor, SerializersModule module) {
        SerialDescriptor serialDescriptorM160746a;
        Intrinsics.m151744j(serialDescriptor, "<this>");
        Intrinsics.m151744j(module, "module");
        if (!Intrinsics.m151739e(serialDescriptor.getKind(), SerialKind.CONTEXTUAL.f182608a)) {
            return serialDescriptor.getIsInline() ? m160746a(serialDescriptor.mo55169d(0), module) : serialDescriptor;
        }
        SerialDescriptor serialDescriptorM159933b = ContextAwareKt.m159933b(module, serialDescriptor);
        return (serialDescriptorM159933b == null || (serialDescriptorM160746a = m160746a(serialDescriptorM159933b, module)) == null) ? serialDescriptor : serialDescriptorM160746a;
    }

    /* JADX INFO: renamed from: b */
    public static final WriteMode m160747b(Json json, SerialDescriptor desc) {
        Intrinsics.m151744j(json, "<this>");
        Intrinsics.m151744j(desc, "desc");
        SerialKind kind = desc.getKind();
        if (kind instanceof PolymorphicKind) {
            return WriteMode.POLY_OBJ;
        }
        if (Intrinsics.m151739e(kind, StructureKind.LIST.f182611a)) {
            return WriteMode.LIST;
        }
        if (!Intrinsics.m151739e(kind, StructureKind.MAP.f182612a)) {
            return WriteMode.OBJ;
        }
        SerialDescriptor serialDescriptorM160746a = m160746a(desc.mo55169d(0), json.getSerializersModule());
        SerialKind kind2 = serialDescriptorM160746a.getKind();
        if ((kind2 instanceof PrimitiveKind) || Intrinsics.m151739e(kind2, SerialKind.ENUM.f182609a)) {
            return WriteMode.MAP;
        }
        if (json.getConfiguration().getAllowStructuredMapKeys()) {
            return WriteMode.LIST;
        }
        throw JsonExceptionsKt.m160636d(serialDescriptorM160746a);
    }
}
