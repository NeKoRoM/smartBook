package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes14.dex */
public class PropertyReference0Impl extends PropertyReference0 {
    public PropertyReference0Impl(Object obj, Class cls, String str, String str2, int i3) {
        super(obj, cls, str, str2, i3);
    }

    public Object get() {
        return getGetter().call(new Object[0]);
    }
}
