package kotlin.reflect.jvm.internal;

import com.json.C14170v8;
import java.lang.ref.SoftReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(m150670d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J\u001b\u0010\u0005\u001a\u00028\u00002\n\u0010\u0004\u001a\u0006\u0012\u0002\b\u00030\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0005\u0010\b¨\u0006\n"}, m150671d2 = {"Lkotlin/reflect/jvm/internal/ClassValueCache;", "V", "Lkotlin/reflect/jvm/internal/CacheByClass;", "Ljava/lang/Class;", C14170v8.h.f104159W, "a", "(Ljava/lang/Class;)Ljava/lang/Object;", "Lkotlin/reflect/jvm/internal/ComputableClassValue;", "Lkotlin/reflect/jvm/internal/ComputableClassValue;", "classValue", "kotlin-reflection"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
final class ClassValueCache<V> extends CacheByClass<V> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private volatile ComputableClassValue classValue;

    @Override // kotlin.reflect.jvm.internal.CacheByClass
    /* JADX INFO: renamed from: a */
    public Object mo152002a(Class key) {
        Intrinsics.m151744j(key, "key");
        ComputableClassValue computableClassValue = this.classValue;
        Object obj = ((SoftReference) computableClassValue.get(key)).get();
        if (obj != null) {
            return obj;
        }
        computableClassValue.remove(key);
        Object obj2 = ((SoftReference) computableClassValue.get(key)).get();
        return obj2 != null ? obj2 : computableClassValue.compute.invoke(key);
    }
}
