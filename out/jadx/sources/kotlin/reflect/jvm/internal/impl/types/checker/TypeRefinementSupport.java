package kotlin.reflect.jvm.internal.impl.types.checker;

/* JADX INFO: loaded from: classes2.dex */
public abstract class TypeRefinementSupport {

    /* JADX INFO: renamed from: a */
    private final boolean f179948a;

    public static final class Enabled extends TypeRefinementSupport {

        /* JADX INFO: renamed from: b */
        private final KotlinTypeRefiner f179949b;

        /* JADX INFO: renamed from: b */
        public final KotlinTypeRefiner m157552b() {
            return this.f179949b;
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m157551a() {
        return this.f179948a;
    }
}
