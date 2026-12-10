package com.airbnb.lottie.network;

import java.io.Closeable;
import java.io.InputStream;

/* JADX INFO: loaded from: classes3.dex */
public interface LottieFetchResult extends Closeable {
    /* JADX INFO: renamed from: A */
    String mo44134A();

    /* JADX INFO: renamed from: d1 */
    String mo44135d1();

    /* JADX INFO: renamed from: g1 */
    InputStream mo44136g1();

    boolean isSuccessful();
}
