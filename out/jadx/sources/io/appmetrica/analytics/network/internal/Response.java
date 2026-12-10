package io.appmetrica.analytics.network.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.network.impl.AbstractC24681e;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class Response {

    /* JADX INFO: renamed from: a */
    private final boolean f166225a;

    /* JADX INFO: renamed from: b */
    private final int f166226b;

    /* JADX INFO: renamed from: c */
    private final byte[] f166227c;

    /* JADX INFO: renamed from: d */
    private final byte[] f166228d;

    /* JADX INFO: renamed from: e */
    private final Map f166229e;

    /* JADX INFO: renamed from: f */
    private final Throwable f166230f;

    public Response(@Nullable Throwable th) {
        this(false, 0, new byte[0], new byte[0], new HashMap(), th);
    }

    public Response(boolean z2, int i3, @NonNull byte[] bArr, @NonNull byte[] bArr2, @Nullable Map<String, List<String>> map, @Nullable Throwable th) {
        this.f166225a = z2;
        this.f166226b = i3;
        this.f166227c = bArr;
        this.f166228d = bArr2;
        this.f166229e = map == null ? Collections.emptyMap() : AbstractC24681e.m146044a(map);
        this.f166230f = th;
    }

    public int getCode() {
        return this.f166226b;
    }

    @NonNull
    public byte[] getErrorData() {
        return this.f166228d;
    }

    @Nullable
    public Throwable getException() {
        return this.f166230f;
    }

    @NonNull
    public Map<String, List<String>> getHeaders() {
        return this.f166229e;
    }

    @NonNull
    public byte[] getResponseData() {
        return this.f166227c;
    }

    public boolean isCompleted() {
        return this.f166225a;
    }

    public String toString() {
        return "Response{completed=" + this.f166225a + ", code=" + this.f166226b + ", responseDataLength=" + this.f166227c.length + ", errorDataLength=" + this.f166228d.length + ", headers=" + this.f166229e + ", exception=" + this.f166230f + '}';
    }
}
