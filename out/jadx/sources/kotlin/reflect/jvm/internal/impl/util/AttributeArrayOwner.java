package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* JADX INFO: loaded from: classes6.dex */
public abstract class AttributeArrayOwner<K, T> extends AbstractArrayMapOwner<K, T> {

    /* JADX INFO: renamed from: b */
    private ArrayMap f180115b;

    /* JADX WARN: Illegal instructions before constructor call */
    public AttributeArrayOwner() {
        EmptyArrayMap emptyArrayMap = EmptyArrayMap.f180128b;
        Intrinsics.m151742h(emptyArrayMap, "null cannot be cast to non-null type org.jetbrains.kotlin.util.ArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
        this(emptyArrayMap);
    }

    protected AttributeArrayOwner(ArrayMap arrayMap) {
        Intrinsics.m151744j(arrayMap, "arrayMap");
        this.f180115b = arrayMap;
    }

    @Override // kotlin.reflect.jvm.internal.impl.util.AbstractArrayMapOwner
    /* JADX INFO: renamed from: b */
    protected final ArrayMap mo157649b() {
        return this.f180115b;
    }

    /* JADX INFO: renamed from: f */
    protected final void m157657f(KClass tClass, Object value) {
        Intrinsics.m151744j(tClass, "tClass");
        Intrinsics.m151744j(value, "value");
        int iM157684d = mo157297d().m157684d(tClass);
        int iMo157653b = this.f180115b.mo157653b();
        if (iMo157653b == 0) {
            this.f180115b = new OneElementArrayMap(value, iM157684d);
            return;
        }
        if (iMo157653b == 1) {
            ArrayMap arrayMap = this.f180115b;
            Intrinsics.m151742h(arrayMap, "null cannot be cast to non-null type org.jetbrains.kotlin.util.OneElementArrayMap<T of org.jetbrains.kotlin.util.AttributeArrayOwner>");
            OneElementArrayMap oneElementArrayMap = (OneElementArrayMap) arrayMap;
            if (oneElementArrayMap.m157672f() == iM157684d) {
                this.f180115b = new OneElementArrayMap(value, iM157684d);
                return;
            } else {
                ArrayMapImpl arrayMapImpl = new ArrayMapImpl();
                this.f180115b = arrayMapImpl;
                arrayMapImpl.mo157654d(oneElementArrayMap.m157672f(), oneElementArrayMap.getValue());
            }
        }
        this.f180115b.mo157654d(iM157684d, value);
    }
}
