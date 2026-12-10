package com.monetization.ads.exo.metadata.id3;

import com.monetization.ads.exo.metadata.AbstractC17608b;
import com.monetization.ads.exo.metadata.Metadata;
import com.yandex.mobile.ads.impl.k80;
import com.yandex.mobile.ads.impl.ur0;

/* JADX INFO: loaded from: classes13.dex */
public abstract class Id3Frame implements Metadata.Entry {

    /* JADX INFO: renamed from: b */
    public final String f127545b;

    public Id3Frame(String str) {
        this.f127545b = str;
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ k80 mo116247a() {
        return AbstractC17608b.m116258a(this);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo116248a(ur0.C22579a c22579a) {
        AbstractC17608b.m116259b(this, c22579a);
    }

    @Override // com.monetization.ads.exo.metadata.Metadata.Entry
    /* JADX INFO: renamed from: b */
    public /* synthetic */ byte[] mo116249b() {
        return AbstractC17608b.m116260c(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f127545b;
    }
}
