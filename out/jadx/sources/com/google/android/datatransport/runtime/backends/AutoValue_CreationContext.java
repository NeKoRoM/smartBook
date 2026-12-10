package com.google.android.datatransport.runtime.backends;

import android.content.Context;
import com.google.android.datatransport.runtime.time.Clock;

/* JADX INFO: loaded from: classes7.dex */
final class AutoValue_CreationContext extends CreationContext {

    /* JADX INFO: renamed from: a */
    private final Context f73059a;

    /* JADX INFO: renamed from: b */
    private final Clock f73060b;

    /* JADX INFO: renamed from: c */
    private final Clock f73061c;

    /* JADX INFO: renamed from: d */
    private final String f73062d;

    AutoValue_CreationContext(Context context, Clock clock, Clock clock2, String str) {
        if (context == null) {
            throw new NullPointerException("Null applicationContext");
        }
        this.f73059a = context;
        if (clock == null) {
            throw new NullPointerException("Null wallClock");
        }
        this.f73060b = clock;
        if (clock2 == null) {
            throw new NullPointerException("Null monotonicClock");
        }
        this.f73061c = clock2;
        if (str == null) {
            throw new NullPointerException("Null backendName");
        }
        this.f73062d = str;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    /* JADX INFO: renamed from: b */
    public Context mo66834b() {
        return this.f73059a;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    /* JADX INFO: renamed from: c */
    public String mo66835c() {
        return this.f73062d;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    /* JADX INFO: renamed from: d */
    public Clock mo66836d() {
        return this.f73061c;
    }

    @Override // com.google.android.datatransport.runtime.backends.CreationContext
    /* JADX INFO: renamed from: e */
    public Clock mo66837e() {
        return this.f73060b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CreationContext)) {
            return false;
        }
        CreationContext creationContext = (CreationContext) obj;
        return this.f73059a.equals(creationContext.mo66834b()) && this.f73060b.equals(creationContext.mo66837e()) && this.f73061c.equals(creationContext.mo66836d()) && this.f73062d.equals(creationContext.mo66835c());
    }

    public int hashCode() {
        return ((((((this.f73059a.hashCode() ^ 1000003) * 1000003) ^ this.f73060b.hashCode()) * 1000003) ^ this.f73061c.hashCode()) * 1000003) ^ this.f73062d.hashCode();
    }

    public String toString() {
        return "CreationContext{applicationContext=" + this.f73059a + ", wallClock=" + this.f73060b + ", monotonicClock=" + this.f73061c + ", backendName=" + this.f73062d + "}";
    }
}
