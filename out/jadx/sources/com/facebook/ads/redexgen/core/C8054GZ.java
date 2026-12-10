package com.facebook.ads.redexgen.core;

import com.facebook.ads.internal.exoplayer2.thirdparty.Format;
import java.util.Comparator;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.GZ */
/* JADX INFO: loaded from: assets/audience_network.dex */
public final class C8054GZ implements Comparator<Format> {
    public C8054GZ() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Override // java.util.Comparator
    /* JADX INFO: renamed from: A00, reason: merged with bridge method [inline-methods] */
    public final int compare(Format format, Format format2) {
        return format2.A04 - format.A04;
    }
}
