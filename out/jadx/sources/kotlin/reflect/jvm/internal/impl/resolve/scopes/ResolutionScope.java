package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes4.dex */
public interface ResolutionScope {

    /* JADX INFO: loaded from: classes.dex */
    @SourceDebugExtension
    public static final class DefaultImpls {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Collection m156711a(ResolutionScope resolutionScope, DescriptorKindFilter descriptorKindFilter, Function1 function1, int i3, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getContributedDescriptors");
            }
            if ((i3 & 1) != 0) {
                descriptorKindFilter = DescriptorKindFilter.f179321o;
            }
            if ((i3 & 2) != 0) {
                function1 = MemberScope.f179346a.m156708a();
            }
            return resolutionScope.mo152947g(descriptorKindFilter, function1);
        }
    }

    /* JADX INFO: renamed from: f */
    ClassifierDescriptor mo153651f(Name name, LookupLocation lookupLocation);

    /* JADX INFO: renamed from: g */
    Collection mo152947g(DescriptorKindFilter descriptorKindFilter, Function1 function1);
}
