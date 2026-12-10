package io.appmetrica.analytics.networktasks.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes12.dex */
public class ResponseDataHolder {

    /* JADX INFO: renamed from: a */
    private int f166284a;

    /* JADX INFO: renamed from: b */
    private byte[] f166285b;

    /* JADX INFO: renamed from: c */
    private Map f166286c;

    /* JADX INFO: renamed from: d */
    private final ResponseValidityChecker f166287d;

    public ResponseDataHolder(@NonNull ResponseValidityChecker responseValidityChecker) {
        this.f166287d = responseValidityChecker;
    }

    public int getResponseCode() {
        return this.f166284a;
    }

    @Nullable
    public byte[] getResponseData() {
        return this.f166285b;
    }

    @Nullable
    public Map<String, List<String>> getResponseHeaders() {
        return this.f166286c;
    }

    public boolean isValidResponse() {
        return this.f166287d.isResponseValid(this.f166284a);
    }

    public void setResponseCode(int i3) {
        this.f166284a = i3;
    }

    public void setResponseData(@Nullable byte[] bArr) {
        this.f166285b = bArr;
    }

    public void setResponseHeaders(@Nullable Map<String, List<String>> map) {
        this.f166286c = map;
    }
}
