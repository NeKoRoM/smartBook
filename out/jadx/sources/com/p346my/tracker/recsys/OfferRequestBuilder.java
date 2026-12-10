package com.p346my.tracker.recsys;

import android.os.Handler;
import com.p346my.tracker.obfuscated.C18181g;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class OfferRequestBuilder {

    /* JADX INFO: renamed from: a */
    private final String f130391a;

    /* JADX INFO: renamed from: e */
    private OfferRequest.OnCompleteListener f130395e;

    /* JADX INFO: renamed from: b */
    private final List<String> f130392b = new ArrayList();

    /* JADX INFO: renamed from: c */
    private String f130393c = null;

    /* JADX INFO: renamed from: d */
    private Boolean f130394d = null;

    /* JADX INFO: renamed from: f */
    private Handler f130396f = C18181g.f129834a;

    private OfferRequestBuilder(String str) {
        this.f130391a = str;
    }

    public static OfferRequestBuilder newBuilder(String str) {
        return new OfferRequestBuilder(str);
    }

    public OfferRequest build() {
        return new OfferRequest(this.f130391a, this.f130392b, this.f130393c, this.f130394d, this.f130395e, this.f130396f);
    }

    public OfferRequestBuilder withData(String str) {
        this.f130393c = str;
        return this;
    }

    public OfferRequestBuilder withHandler(Handler handler) {
        this.f130396f = handler;
        return this;
    }

    public OfferRequestBuilder withPlacementIds(String... strArr) {
        if (!this.f130392b.isEmpty()) {
            this.f130392b.clear();
        }
        if (strArr == null) {
            return this;
        }
        for (String str : strArr) {
            if (str != null && !this.f130392b.contains(str)) {
                this.f130392b.add(str);
            }
        }
        return this;
    }

    public OfferRequestBuilder withRequestListener(OfferRequest.OnCompleteListener onCompleteListener) {
        this.f130395e = onCompleteListener;
        return this;
    }

    public OfferRequestBuilder withReset(boolean z2) {
        this.f130394d = Boolean.valueOf(z2);
        return this;
    }
}
