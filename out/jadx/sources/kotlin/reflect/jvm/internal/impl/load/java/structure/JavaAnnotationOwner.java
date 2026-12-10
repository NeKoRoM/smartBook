package kotlin.reflect.jvm.internal.impl.load.java.structure;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes2.dex */
public interface JavaAnnotationOwner extends JavaElement {
    /* JADX INFO: renamed from: c */
    JavaAnnotation mo153234c(FqName fqName);

    Collection getAnnotations();

    /* JADX INFO: renamed from: w */
    boolean mo153241w();
}
