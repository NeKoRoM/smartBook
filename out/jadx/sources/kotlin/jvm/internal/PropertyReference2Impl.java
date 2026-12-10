package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes2.dex */
public class PropertyReference2Impl extends PropertyReference2 {
    public PropertyReference2Impl(Class cls, String str, String str2, int i3) {
        super(cls, str, str2, i3);
    }

    @Override // kotlin.reflect.KProperty2
    /* JADX INFO: renamed from: P */
    public Object mo151765P(Object obj, Object obj2) {
        return getGetter().call(obj, obj2);
    }
}
