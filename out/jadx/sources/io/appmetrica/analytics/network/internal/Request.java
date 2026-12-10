package io.appmetrica.analytics.network.internal;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.json.C13293am;
import io.appmetrica.analytics.network.impl.AbstractC24681e;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public class Request {

    /* JADX INFO: renamed from: a */
    private final String f166217a;

    /* JADX INFO: renamed from: b */
    private final String f166218b;

    /* JADX INFO: renamed from: c */
    private final byte[] f166219c;

    /* JADX INFO: renamed from: d */
    private final Map f166220d;

    /* JADX INFO: loaded from: classes5.dex */
    public static class Builder {

        /* JADX INFO: renamed from: a */
        private final String f166221a;

        /* JADX INFO: renamed from: b */
        private String f166222b;

        /* JADX INFO: renamed from: c */
        private byte[] f166223c = new byte[0];

        /* JADX INFO: renamed from: d */
        private final HashMap f166224d = new HashMap();

        public Builder(@NonNull String str) {
            this.f166221a = str;
        }

        @NonNull
        public Builder addHeader(@NonNull String str, @Nullable String str2) {
            this.f166224d.put(str, str2);
            return this;
        }

        public Request build() {
            return new Request(this.f166221a, this.f166222b, this.f166223c, this.f166224d, 0);
        }

        @NonNull
        public Builder post(@NonNull byte[] bArr) {
            this.f166223c = bArr;
            return withMethod(C13293am.f99295b);
        }

        @NonNull
        public Builder withMethod(@NonNull String str) {
            this.f166222b = str;
            return this;
        }
    }

    private Request(String str, String str2, byte[] bArr, HashMap map) {
        this.f166217a = str;
        this.f166218b = TextUtils.isEmpty(str2) ? C13293am.f99294a : str2;
        this.f166219c = bArr;
        this.f166220d = AbstractC24681e.m146044a(map);
    }

    /* synthetic */ Request(String str, String str2, byte[] bArr, HashMap map, int i3) {
        this(str, str2, bArr, map);
    }

    @NonNull
    public byte[] getBody() {
        return this.f166219c;
    }

    @NonNull
    public Map<String, String> getHeaders() {
        return this.f166220d;
    }

    @NonNull
    public String getMethod() {
        return this.f166218b;
    }

    @NonNull
    public String getUrl() {
        return this.f166217a;
    }

    public String toString() {
        return "Request{url=" + this.f166217a + ", method='" + this.f166218b + "', bodyLength=" + this.f166219c.length + ", headers=" + this.f166220d + '}';
    }
}
