package kotlinx.serialization.internal;

import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorKt;
import kotlinx.serialization.descriptors.SerialKind;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u001a!\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00000\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "typeParams", "", "a", "(Lkotlinx/serialization/descriptors/SerialDescriptor;[Lkotlinx/serialization/descriptors/SerialDescriptor;)I", "kotlinx-serialization-core"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class PluginGeneratedSerialDescriptorKt {
    /* JADX INFO: renamed from: a */
    public static final int m160245a(SerialDescriptor serialDescriptor, SerialDescriptor[] typeParams) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        Intrinsics.m151744j(typeParams, "typeParams");
        int iHashCode = (serialDescriptor.getSerialName().hashCode() * 31) + Arrays.hashCode(typeParams);
        Iterable iterableM159944a = SerialDescriptorKt.m159944a(serialDescriptor);
        Iterator it = iterableM159944a.iterator();
        int iHashCode2 = 1;
        int i3 = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i4 = i3 * 31;
            String serialName = ((SerialDescriptor) it.next()).getSerialName();
            if (serialName != null) {
                iHashCode3 = serialName.hashCode();
            }
            i3 = i4 + iHashCode3;
        }
        Iterator it2 = iterableM159944a.iterator();
        while (it2.hasNext()) {
            int i5 = iHashCode2 * 31;
            SerialKind kind = ((SerialDescriptor) it2.next()).getKind();
            iHashCode2 = i5 + (kind != null ? kind.hashCode() : 0);
        }
        return (((iHashCode * 31) + i3) * 31) + iHashCode2;
    }
}
