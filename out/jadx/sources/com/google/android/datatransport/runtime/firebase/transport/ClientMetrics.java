package com.google.android.datatransport.runtime.firebase.transport;

import com.google.android.datatransport.runtime.ProtoEncoderDoNotUse;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes11.dex */
public final class ClientMetrics {

    /* JADX INFO: renamed from: e */
    private static final ClientMetrics f73086e = new Builder().m66869b();

    /* JADX INFO: renamed from: a */
    private final TimeWindow f73087a;

    /* JADX INFO: renamed from: b */
    private final List f73088b;

    /* JADX INFO: renamed from: c */
    private final GlobalMetrics f73089c;

    /* JADX INFO: renamed from: d */
    private final String f73090d;

    /* JADX INFO: loaded from: classes4.dex */
    public static final class Builder {

        /* JADX INFO: renamed from: a */
        private TimeWindow f73091a = null;

        /* JADX INFO: renamed from: b */
        private List f73092b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private GlobalMetrics f73093c = null;

        /* JADX INFO: renamed from: d */
        private String f73094d = "";

        Builder() {
        }

        /* JADX INFO: renamed from: a */
        public Builder m66868a(LogSourceMetrics logSourceMetrics) {
            this.f73092b.add(logSourceMetrics);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public ClientMetrics m66869b() {
            return new ClientMetrics(this.f73091a, Collections.unmodifiableList(this.f73092b), this.f73093c, this.f73094d);
        }

        /* JADX INFO: renamed from: c */
        public Builder m66870c(String str) {
            this.f73094d = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public Builder m66871d(GlobalMetrics globalMetrics) {
            this.f73093c = globalMetrics;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public Builder m66872e(TimeWindow timeWindow) {
            this.f73091a = timeWindow;
            return this;
        }
    }

    ClientMetrics(TimeWindow timeWindow, List list, GlobalMetrics globalMetrics, String str) {
        this.f73087a = timeWindow;
        this.f73088b = list;
        this.f73089c = globalMetrics;
        this.f73090d = str;
    }

    /* JADX INFO: renamed from: e */
    public static Builder m66862e() {
        return new Builder();
    }

    /* JADX INFO: renamed from: a */
    public String m66863a() {
        return this.f73090d;
    }

    /* JADX INFO: renamed from: b */
    public GlobalMetrics m66864b() {
        return this.f73089c;
    }

    /* JADX INFO: renamed from: c */
    public List m66865c() {
        return this.f73088b;
    }

    /* JADX INFO: renamed from: d */
    public TimeWindow m66866d() {
        return this.f73087a;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m66867f() {
        return ProtoEncoderDoNotUse.m66807a(this);
    }
}
