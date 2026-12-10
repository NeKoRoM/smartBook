package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;

/* JADX INFO: loaded from: classes8.dex */
public final class DefaultBuiltIns extends KotlinBuiltIns {

    /* JADX INFO: renamed from: h */
    public static final Companion f176421h;

    /* JADX INFO: renamed from: i */
    private static final DefaultBuiltIns f176422i;

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final DefaultBuiltIns m152355a() {
            return DefaultBuiltIns.f176422i;
        }
    }

    static {
        DefaultConstructorMarker defaultConstructorMarker = null;
        f176421h = new Companion(defaultConstructorMarker);
        f176422i = new DefaultBuiltIns(false, 1, defaultConstructorMarker);
    }

    public DefaultBuiltIns(boolean z2) {
        super(new LockBasedStorageManager("DefaultBuiltIns"));
        if (z2) {
            m152440f(false);
        }
    }

    public /* synthetic */ DefaultBuiltIns(boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? true : z2);
    }
}
