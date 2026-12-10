package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.r9 */
/* JADX INFO: loaded from: classes2.dex */
public class C18011r9 extends AbstractC17715b {

    @Nullable
    private String mraidJs;

    @Nullable
    private String source;
    private int timeout = 60;

    private C18011r9() {
    }

    @NonNull
    public static C18011r9 newBanner() {
        return new C18011r9();
    }

    @Nullable
    public String getMraidJs() {
        return this.mraidJs;
    }

    @Nullable
    public String getSource() {
        return this.source;
    }

    public int getTimeout() {
        return this.timeout;
    }

    public void setMraidJs(@Nullable String str) {
        this.mraidJs = str;
    }

    public void setSource(@Nullable String str) {
        this.source = str;
    }

    public void setTimeout(int i3) {
        this.timeout = i3;
    }
}
