package com.mbridge.msdk.tracker.network.toolbox;

import com.mbridge.msdk.tracker.network.C17152h;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.mbridge.msdk.tracker.network.toolbox.g */
/* JADX INFO: loaded from: classes4.dex */
public final class C17171g {

    /* JADX INFO: renamed from: a */
    private final int f125652a;

    /* JADX INFO: renamed from: b */
    private final List<C17152h> f125653b;

    /* JADX INFO: renamed from: c */
    private final int f125654c;

    /* JADX INFO: renamed from: d */
    private final InputStream f125655d;

    /* JADX INFO: renamed from: e */
    private final byte[] f125656e;

    public C17171g(int i3, List<C17152h> list) {
        this(i3, list, -1, null);
    }

    public C17171g(int i3, List<C17152h> list, int i4, InputStream inputStream) {
        this.f125652a = i3;
        this.f125653b = list;
        this.f125654c = i4;
        this.f125655d = inputStream;
        this.f125656e = null;
    }

    /* JADX INFO: renamed from: a */
    public final int m114742a() {
        return this.f125652a;
    }

    /* JADX INFO: renamed from: b */
    public final List<C17152h> m114743b() {
        return Collections.unmodifiableList(this.f125653b);
    }

    /* JADX INFO: renamed from: c */
    public final int m114744c() {
        return this.f125654c;
    }

    /* JADX INFO: renamed from: d */
    public final InputStream m114745d() {
        InputStream inputStream = this.f125655d;
        if (inputStream != null) {
            return inputStream;
        }
        if (this.f125656e != null) {
            return new ByteArrayInputStream(this.f125656e);
        }
        return null;
    }
}
