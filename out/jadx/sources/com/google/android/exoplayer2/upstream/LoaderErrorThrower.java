package com.google.android.exoplayer2.upstream;

/* JADX INFO: loaded from: classes14.dex */
@Deprecated
public interface LoaderErrorThrower {

    /* JADX INFO: loaded from: classes9.dex */
    public static final class Placeholder implements LoaderErrorThrower {
        @Override // com.google.android.exoplayer2.upstream.LoaderErrorThrower
        public void maybeThrowError() {
        }
    }

    void maybeThrowError();
}
