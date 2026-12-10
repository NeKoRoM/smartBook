package kotlin.reflect.jvm.internal.impl.descriptors;

import io.appmetrica.analytics.BuildConfig;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes12.dex */
public final class Visibilities {

    /* JADX INFO: renamed from: a */
    public static final Visibilities f176806a = new Visibilities();

    /* JADX INFO: renamed from: b */
    private static final Map f176807b;

    /* JADX INFO: renamed from: c */
    private static final Public f176808c;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Inherited extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final Inherited f176809c = new Inherited();

        private Inherited() {
            super("inherited", false);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Internal extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final Internal f176810c = new Internal();

        private Internal() {
            super("internal", false);
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class InvisibleFake extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final InvisibleFake f176811c = new InvisibleFake();

        private InvisibleFake() {
            super("invisible_fake", false);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Local extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final Local f176812c = new Local();

        private Local() {
            super("local", false);
        }
    }

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Private extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final Private f176813c = new Private();

        private Private() {
            super("private", false);
        }
    }

    /* JADX INFO: loaded from: classes10.dex */
    public static final class PrivateToThis extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final PrivateToThis f176814c = new PrivateToThis();

        private PrivateToThis() {
            super("private_to_this", false);
        }

        @Override // kotlin.reflect.jvm.internal.impl.descriptors.Visibility
        /* JADX INFO: renamed from: b */
        public String mo152844b() {
            return "private/*private to this*/";
        }
    }

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Protected extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final Protected f176815c = new Protected();

        private Protected() {
            super("protected", true);
        }
    }

    /* JADX INFO: loaded from: classes7.dex */
    public static final class Public extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final Public f176816c = new Public();

        private Public() {
            super(BuildConfig.SDK_BUILD_FLAVOR, true);
        }
    }

    /* JADX INFO: loaded from: classes8.dex */
    public static final class Unknown extends Visibility {

        /* JADX INFO: renamed from: c */
        public static final Unknown f176817c = new Unknown();

        private Unknown() {
            super("unknown", false);
        }
    }

    static {
        Map mapD = MapsKt.m151193d();
        mapD.put(PrivateToThis.f176814c, 0);
        mapD.put(Private.f176813c, 0);
        mapD.put(Internal.f176810c, 1);
        mapD.put(Protected.f176815c, 1);
        Public r2 = Public.f176816c;
        mapD.put(r2, 2);
        f176807b = MapsKt.m151192c(mapD);
        f176808c = r2;
    }

    private Visibilities() {
    }

    /* JADX INFO: renamed from: a */
    public final Integer m152842a(Visibility first, Visibility second) {
        Intrinsics.m151744j(first, "first");
        Intrinsics.m151744j(second, "second");
        if (first == second) {
            return 0;
        }
        Map map = f176807b;
        Integer num = (Integer) map.get(first);
        Integer num2 = (Integer) map.get(second);
        if (num == null || num2 == null || Intrinsics.m151739e(num, num2)) {
            return null;
        }
        return Integer.valueOf(num.intValue() - num2.intValue());
    }

    /* JADX INFO: renamed from: b */
    public final boolean m152843b(Visibility visibility) {
        Intrinsics.m151744j(visibility, "visibility");
        return visibility == Private.f176813c || visibility == PrivateToThis.f176814c;
    }
}
