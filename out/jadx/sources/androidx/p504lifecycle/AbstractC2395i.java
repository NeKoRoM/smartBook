package androidx.p504lifecycle;

import androidx.p504lifecycle.viewmodel.CreationExtras;
import androidx.p504lifecycle.viewmodel.internal.ViewModelProviders;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: renamed from: androidx.lifecycle.i */
/* JADX INFO: loaded from: classes10.dex */
public abstract /* synthetic */ class AbstractC2395i {
    /* JADX INFO: renamed from: a */
    public static ViewModel m31550a(ViewModelProvider.Factory factory, Class modelClass) {
        Intrinsics.m151744j(modelClass, "modelClass");
        return ViewModelProviders.f38547a.m31577e();
    }

    /* JADX INFO: renamed from: b */
    public static ViewModel m31551b(ViewModelProvider.Factory factory, Class modelClass, CreationExtras extras) {
        Intrinsics.m151744j(modelClass, "modelClass");
        Intrinsics.m151744j(extras, "extras");
        return factory.create(modelClass);
    }

    /* JADX INFO: renamed from: c */
    public static ViewModel m31552c(ViewModelProvider.Factory factory, KClass modelClass, CreationExtras extras) {
        Intrinsics.m151744j(modelClass, "modelClass");
        Intrinsics.m151744j(extras, "extras");
        return factory.create(JvmClassMappingKt.m151690b(modelClass), extras);
    }
}
