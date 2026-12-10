package com.apm.insight.p033k;

import androidx.annotation.Nullable;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.apm.insight.k.l */
/* JADX INFO: loaded from: classes10.dex */
public class C3964l {

    /* JADX INFO: renamed from: a */
    private final int f52232a;

    /* JADX INFO: renamed from: b */
    private String f52233b;

    /* JADX INFO: renamed from: c */
    private JSONObject f52234c;

    /* JADX INFO: renamed from: d */
    private byte[] f52235d;

    public C3964l(int i3) {
        this.f52232a = i3;
    }

    public C3964l(int i3, String str) {
        this.f52232a = i3;
        this.f52233b = str;
    }

    public C3964l(int i3, Throwable th) {
        this.f52232a = i3;
        if (th != null) {
            this.f52233b = th.getMessage();
        }
    }

    public C3964l(int i3, JSONObject jSONObject) {
        this.f52232a = i3;
        this.f52234c = jSONObject;
    }

    public C3964l(int i3, byte[] bArr) {
        this.f52232a = i3;
        this.f52235d = bArr;
    }

    /* JADX INFO: renamed from: a */
    public boolean m44888a() {
        return this.f52232a != 207;
    }

    @Nullable
    /* JADX INFO: renamed from: b */
    public byte[] m44889b() {
        return this.f52235d;
    }
}
