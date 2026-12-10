package com.google.android.datatransport.runtime.firebase.transport;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes14.dex */
public final class LogSourceMetrics {

    /* JADX INFO: renamed from: c */
    private static final LogSourceMetrics f73112c = new Builder().m66886a();

    /* JADX INFO: renamed from: a */
    private final String f73113a;

    /* JADX INFO: renamed from: b */
    private final List f73114b;

    /* JADX INFO: loaded from: classes6.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private String f73115a = "";

        /* JADX INFO: renamed from: b */
        private List f73116b = new ArrayList();

        Builder() {
        }

        /* JADX INFO: renamed from: a */
        public LogSourceMetrics m66886a() {
            return new LogSourceMetrics(this.f73115a, Collections.unmodifiableList(this.f73116b));
        }

        /* JADX INFO: renamed from: b */
        public Builder m66887b(List list) {
            this.f73116b = list;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public Builder m66888c(String str) {
            this.f73115a = str;
            return this;
        }
    }

    LogSourceMetrics(String str, List list) {
        this.f73113a = str;
        this.f73114b = list;
    }

    /* JADX INFO: renamed from: c */
    public static Builder m66883c() {
        return new Builder();
    }

    /* JADX INFO: renamed from: a */
    public List m66884a() {
        return this.f73114b;
    }

    /* JADX INFO: renamed from: b */
    public String m66885b() {
        return this.f73113a;
    }
}
