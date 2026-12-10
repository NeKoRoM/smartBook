package kotlin.reflect.jvm.internal.impl.types;

import com.google.android.gms.drive.MetadataChangeSet;
import com.json.C14170v8;
import java.io.IOException;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.types.model.SimpleTypeMarker;
import kotlin.reflect.jvm.internal.impl.types.model.TypeArgumentListMarker;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes12.dex */
public abstract class SimpleType extends UnwrappedType implements SimpleTypeMarker, TypeArgumentListMarker {
    public SimpleType() {
        super(null);
    }

    /* JADX INFO: renamed from: Q0 */
    public abstract SimpleType mo153953Q0(boolean z2);

    /* JADX INFO: renamed from: R0 */
    public abstract SimpleType mo153954R0(TypeAttributes typeAttributes);

    public String toString() throws IOException {
        StringBuilder sb = new StringBuilder();
        Iterator<AnnotationDescriptor> it = getAnnotations().iterator();
        while (it.hasNext()) {
            StringsKt.m157946j(sb, C14170v8.i.f104246d, DescriptorRenderer.m156046s(DescriptorRenderer.f179056j, it.next(), null, 2, null), "] ");
        }
        sb.append(mo156539J0());
        if (!mo156537H0().isEmpty()) {
            CollectionsKt___CollectionsKt.m151088B0(mo156537H0(), sb, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 2) != 0 ? ", " : ", ", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 4) != 0 ? "" : "<", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 8) == 0 ? ">" : "", (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 16) != 0 ? -1 : 0, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 32) != 0 ? "..." : null, (MetadataChangeSet.CUSTOM_PROPERTY_SIZE_LIMIT_BYTES & 64) != 0 ? null : null);
        }
        if (mo153952K0()) {
            sb.append("?");
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
