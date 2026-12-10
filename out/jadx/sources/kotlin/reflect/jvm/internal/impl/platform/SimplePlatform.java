package kotlin.reflect.jvm.internal.impl.platform;

/* JADX INFO: loaded from: classes2.dex */
public abstract class SimplePlatform {

    /* JADX INFO: renamed from: a */
    private final String f178875a;

    /* JADX INFO: renamed from: b */
    private final TargetPlatformVersion f178876b;

    /* JADX INFO: renamed from: a */
    public String m155710a() {
        return m155711b().getDescription();
    }

    /* JADX INFO: renamed from: b */
    public TargetPlatformVersion m155711b() {
        return this.f178876b;
    }

    public String toString() {
        String strM155710a = m155710a();
        if (strM155710a.length() <= 0) {
            return this.f178875a;
        }
        return this.f178875a + " (" + strM155710a + ')';
    }
}
