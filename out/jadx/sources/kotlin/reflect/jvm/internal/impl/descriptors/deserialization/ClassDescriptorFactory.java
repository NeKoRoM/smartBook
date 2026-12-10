package kotlin.reflect.jvm.internal.impl.descriptors.deserialization;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;

/* JADX INFO: loaded from: classes14.dex */
public interface ClassDescriptorFactory {
    /* JADX INFO: renamed from: a */
    boolean mo152501a(FqName fqName, Name name);

    /* JADX INFO: renamed from: b */
    ClassDescriptor mo152502b(ClassId classId);

    /* JADX INFO: renamed from: c */
    Collection mo152503c(FqName fqName);
}
