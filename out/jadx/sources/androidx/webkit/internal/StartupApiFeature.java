package androidx.webkit.internal;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes13.dex */
public abstract class StartupApiFeature {

    /* JADX INFO: renamed from: c */
    private static final Set f48356c = new HashSet();

    /* JADX INFO: renamed from: a */
    private final String f48357a;

    /* JADX INFO: renamed from: b */
    private final String f48358b;

    public static class NoFramework extends StartupApiFeature {
        NoFramework(String str, String str2) {
            super(str, str2);
        }
    }

    /* JADX INFO: renamed from: androidx.webkit.internal.StartupApiFeature$P */
    /* JADX INFO: loaded from: classes14.dex */
    public static class C3512P extends StartupApiFeature {
        C3512P(String str, String str2) {
            super(str, str2);
        }
    }

    StartupApiFeature(String str, String str2) {
        this.f48357a = str;
        this.f48358b = str2;
        f48356c.add(this);
    }
}
