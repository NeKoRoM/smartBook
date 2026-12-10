package com.yandex.mobile.ads.impl;

import androidx.annotation.Nullable;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes8.dex */
public final class xd0 {

    /* JADX INFO: renamed from: a */
    private final int f160847a;

    /* JADX INFO: renamed from: b */
    private final List<hb0> f160848b;

    /* JADX INFO: renamed from: c */
    private final int f160849c;

    /* JADX INFO: renamed from: d */
    @Nullable
    private final InputStream f160850d;

    /* JADX INFO: renamed from: e */
    @Nullable
    private final byte[] f160851e;

    public xd0(int i3, ArrayList arrayList, int i4, InputStream inputStream) {
        this.f160847a = i3;
        this.f160848b = arrayList;
        this.f160849c = i4;
        this.f160850d = inputStream;
        this.f160851e = null;
    }

    public xd0(int i3, ArrayList arrayList, byte[] bArr) {
        this.f160847a = i3;
        this.f160848b = arrayList;
        this.f160849c = bArr.length;
        this.f160851e = bArr;
        this.f160850d = null;
    }

    @Nullable
    /* JADX INFO: renamed from: a */
    public final InputStream m142710a() {
        InputStream inputStream = this.f160850d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f160851e != null) {
            return new ByteArrayInputStream(this.f160851e);
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public final int m142711b() {
        return this.f160849c;
    }

    /* JADX INFO: renamed from: c */
    public final List<hb0> m142712c() {
        return Collections.unmodifiableList(this.f160848b);
    }

    /* JADX INFO: renamed from: d */
    public final int m142713d() {
        return this.f160847a;
    }
}
