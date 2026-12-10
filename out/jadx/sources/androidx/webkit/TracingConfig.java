package androidx.webkit;

import androidx.annotation.RestrictTo;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;

/* JADX INFO: loaded from: classes12.dex */
public class TracingConfig {

    /* JADX INFO: renamed from: a */
    private int f48301a;

    /* JADX INFO: renamed from: b */
    private final List f48302b;

    /* JADX INFO: renamed from: c */
    private int f48303c;

    public static class Builder {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface PredefinedCategories {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface TracingMode {
    }

    /* JADX INFO: renamed from: a */
    public List m41438a() {
        return this.f48302b;
    }

    /* JADX INFO: renamed from: b */
    public int m41439b() {
        return this.f48301a;
    }

    /* JADX INFO: renamed from: c */
    public int m41440c() {
        return this.f48303c;
    }
}
