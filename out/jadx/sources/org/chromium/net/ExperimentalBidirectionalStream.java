package org.chromium.net;

/* JADX INFO: loaded from: classes9.dex */
public abstract class ExperimentalBidirectionalStream extends BidirectionalStream {

    /* JADX INFO: loaded from: classes14.dex */
    public static abstract class Builder extends BidirectionalStream.Builder {
        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder addHeader(String str, String str2);

        public Builder addRequestAnnotation(Object obj) {
            return this;
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract ExperimentalBidirectionalStream build();

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder delayRequestHeadersUntilFirstFlush(boolean z2);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setHttpMethod(String str);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setPriority(int i3);

        public Builder setTrafficStatsTag(int i3) {
            return this;
        }

        public Builder setTrafficStatsUid(int i3) {
            return this;
        }
    }
}
