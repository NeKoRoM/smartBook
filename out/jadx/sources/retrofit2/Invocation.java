package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class Invocation {

    /* JADX INFO: renamed from: a */
    private final Class f187630a;

    /* JADX INFO: renamed from: b */
    private final Object f187631b;

    /* JADX INFO: renamed from: c */
    private final Method f187632c;

    /* JADX INFO: renamed from: d */
    private final List f187633d;

    Invocation(Class cls, Object obj, Method method, List list) {
        this.f187630a = cls;
        this.f187631b = obj;
        this.f187632c = method;
        this.f187633d = Collections.unmodifiableList(list);
    }

    /* JADX INFO: renamed from: a */
    public Method m165463a() {
        return this.f187632c;
    }

    /* JADX INFO: renamed from: b */
    public Class m165464b() {
        return this.f187630a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f187630a.getName(), this.f187632c.getName(), this.f187633d);
    }
}
