package com.bytedance.sdk.component.p114Sg.YFl;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes14.dex */
public final class NjR {

    /* JADX INFO: renamed from: Sg */
    private String f63975Sg;
    private String YFl;

    private NjR(String str) {
        this.YFl = str;
    }

    public static NjR YFl(String str) {
        return new NjR(str);
    }

    public String YFl() {
        return this.YFl;
    }

    public Charset YFl(Charset charset) {
        try {
            String str = this.f63975Sg;
            return str != null ? Charset.forName(str) : charset;
        } catch (IllegalArgumentException unused) {
            return charset;
        }
    }
}
