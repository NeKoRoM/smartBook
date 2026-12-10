package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes4.dex */
public class MutablePropertyReference2Impl extends MutablePropertyReference2 {
    @Override // kotlin.reflect.KProperty2
    /* JADX INFO: renamed from: P */
    public Object mo151765P(Object obj, Object obj2) {
        return getGetter().call(obj, obj2);
    }
}
