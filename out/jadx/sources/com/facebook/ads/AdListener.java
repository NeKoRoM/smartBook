package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.ads.internal.bench.Benchmark;

/* JADX INFO: loaded from: classes11.dex */
@Keep
public interface AdListener {
    @Benchmark
    void onAdClicked(InterfaceC7041Ad interfaceC7041Ad);

    @Benchmark
    void onAdLoaded(InterfaceC7041Ad interfaceC7041Ad);

    @Benchmark
    void onError(InterfaceC7041Ad interfaceC7041Ad, AdError adError);

    @Benchmark
    void onLoggingImpression(InterfaceC7041Ad interfaceC7041Ad);
}
