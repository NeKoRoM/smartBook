package com.google.android.exoplayer2;

import android.os.Bundle;

/* JADX INFO: loaded from: classes5.dex */
@Deprecated
public interface Bundleable {

    /* JADX INFO: loaded from: classes9.dex */
    public interface Creator<T extends Bundleable> {
        Bundleable fromBundle(Bundle bundle);
    }

    Bundle toBundle();
}
