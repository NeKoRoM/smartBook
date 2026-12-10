package com.p346my.target;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.my.target.j9 */
/* JADX INFO: loaded from: classes5.dex */
public class C17863j9 extends AbstractC17715b {
    private final long interactionTimeoutMillis;

    @NonNull
    private final String source;

    private C17863j9(@NonNull String str, long j3) {
        this.interactionTimeoutMillis = j3;
        this.type = "shoppable";
        this.source = str;
    }

    @NonNull
    public static C17863j9 newBanner(@NonNull String str, long j3) {
        return new C17863j9(str, j3);
    }

    public long getInteractionTimeoutMillis() {
        return this.interactionTimeoutMillis;
    }

    @NonNull
    public String getSource() {
        return this.source;
    }
}
