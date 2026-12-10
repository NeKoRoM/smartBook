package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: loaded from: classes14.dex */
public enum ReportLevel {
    IGNORE("ignore"),
    WARN("warn"),
    STRICT("strict");


    /* JADX INFO: renamed from: c */
    public static final Companion f177409c = new Companion(null);

    /* JADX INFO: renamed from: b */
    private final String f177414b;

    /* JADX INFO: loaded from: classes.dex */
    @SourceDebugExtension
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    ReportLevel(String str) {
        this.f177414b = str;
    }

    /* JADX INFO: renamed from: b */
    public final String m153472b() {
        return this.f177414b;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m153473c() {
        return this == IGNORE;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m153474d() {
        return this == WARN;
    }
}
