package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.model.TypeParameterMarker;

/* JADX INFO: loaded from: classes11.dex */
public interface TypeParameterDescriptor extends ClassifierDescriptor, TypeParameterMarker {
    /* JADX INFO: renamed from: D */
    boolean mo152674D();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* JADX INFO: renamed from: a */
    TypeParameterDescriptor mo152665a();

    /* JADX INFO: renamed from: c0 */
    StorageManager mo152676c0();

    int getIndex();

    List getUpperBounds();

    /* JADX INFO: renamed from: j */
    Variance mo152677j();

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    /* JADX INFO: renamed from: m */
    TypeConstructor mo152527m();

    /* JADX INFO: renamed from: v */
    boolean mo152679v();
}
