package kotlin.reflect.jvm.internal.impl.renderer;

import java.util.Set;
import kotlin.collections.SetsKt;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* JADX INFO: loaded from: classes7.dex */
public final class ExcludedTypeAnnotations {

    /* JADX INFO: renamed from: a */
    public static final ExcludedTypeAnnotations f179155a = new ExcludedTypeAnnotations();

    /* JADX INFO: renamed from: b */
    private static final Set f179156b = SetsKt.m151246i(new FqName("kotlin.internal.NoInfer"), new FqName("kotlin.internal.Exact"));

    private ExcludedTypeAnnotations() {
    }

    /* JADX INFO: renamed from: a */
    public final Set m156292a() {
        return f179156b;
    }
}
