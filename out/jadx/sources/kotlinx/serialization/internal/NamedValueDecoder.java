package kotlinx.serialization.internal;

import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.InternalSerializationApi;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u000f\b'\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u0002*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\tJ\u001f\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0002H\u0004¢\u0006\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m150671d2 = {"Lkotlinx/serialization/internal/NamedValueDecoder;", "Lkotlinx/serialization/internal/TaggedDecoder;", "", "<init>", "()V", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "", "index", "i0", "(Lkotlinx/serialization/descriptors/SerialDescriptor;I)Ljava/lang/String;", "nestedName", "j0", "(Ljava/lang/String;)Ljava/lang/String;", "descriptor", "h0", "parentName", "childName", "g0", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "k0", "()Ljava/lang/String;", "kotlinx-serialization-core"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@InternalSerializationApi
public abstract class NamedValueDecoder extends TaggedDecoder<String> {
    /* JADX INFO: renamed from: g0 */
    protected String mo160181g0(String parentName, String childName) {
        Intrinsics.m151744j(parentName, "parentName");
        Intrinsics.m151744j(childName, "childName");
        if (parentName.length() == 0) {
            return childName;
        }
        return parentName + '.' + childName;
    }

    /* JADX INFO: renamed from: h0 */
    protected String mo160182h0(SerialDescriptor descriptor, int index) {
        Intrinsics.m151744j(descriptor, "descriptor");
        return descriptor.mo55171f(index);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // kotlinx.serialization.internal.TaggedDecoder
    /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
    public final String mo160180b0(SerialDescriptor serialDescriptor, int i3) {
        Intrinsics.m151744j(serialDescriptor, "<this>");
        return m160184j0(mo160182h0(serialDescriptor, i3));
    }

    /* JADX INFO: renamed from: j0 */
    protected final String m160184j0(String nestedName) {
        Intrinsics.m151744j(nestedName, "nestedName");
        String str = (String) m160297a0();
        if (str == null) {
            str = "";
        }
        return mo160181g0(str, nestedName);
    }

    /* JADX INFO: renamed from: k0 */
    protected final String m160185k0() {
        return getTagStack().isEmpty() ? "$" : CollectionsKt.m151091E0(getTagStack(), ".", "$.", null, 0, null, null, 60, null);
    }
}
