package com.davemorrissey.labs.subscaleview.decoder;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes13.dex */
public class CompatDecoderFactory<T> implements DecoderFactory<T> {

    /* JADX INFO: renamed from: a */
    private final Class f68325a;

    /* JADX INFO: renamed from: b */
    private final Bitmap.Config f68326b;

    public CompatDecoderFactory(Class cls) {
        this(cls, null);
    }

    public CompatDecoderFactory(Class cls, Bitmap.Config config) {
        this.f68325a = cls;
        this.f68326b = config;
    }

    @Override // com.davemorrissey.labs.subscaleview.decoder.DecoderFactory
    /* JADX INFO: renamed from: a */
    public Object mo60820a() {
        return this.f68326b == null ? this.f68325a.newInstance() : this.f68325a.getConstructor(Bitmap.Config.class).newInstance(this.f68326b);
    }
}
