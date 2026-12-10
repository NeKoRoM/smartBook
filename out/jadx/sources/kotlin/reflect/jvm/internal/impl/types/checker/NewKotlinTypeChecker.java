package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;

/* JADX INFO: loaded from: classes11.dex */
public interface NewKotlinTypeChecker extends KotlinTypeChecker {

    /* JADX INFO: renamed from: b */
    public static final Companion f179929b = Companion.f179930a;

    /* JADX INFO: loaded from: classes13.dex */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f179930a = new Companion();

        /* JADX INFO: renamed from: b */
        private static final NewKotlinTypeCheckerImpl f179931b = new NewKotlinTypeCheckerImpl(KotlinTypeRefiner.Default.f179911a, null, 2, 0 == true ? 1 : 0);

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final NewKotlinTypeCheckerImpl m157523a() {
            return f179931b;
        }
    }

    /* JADX INFO: renamed from: b */
    OverridingUtil mo157521b();

    /* JADX INFO: renamed from: c */
    KotlinTypeRefiner mo157522c();
}
