package com.google.android.exoplayer2.metadata.id3;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaMetadata;
import com.google.android.exoplayer2.metadata.AbstractC9953a;
import com.google.android.exoplayer2.metadata.Metadata;

/* JADX INFO: loaded from: classes12.dex */
@Deprecated
public abstract class Id3Frame implements Metadata.Entry {

    /* JADX INFO: renamed from: b */
    public final String f76620b;

    public Id3Frame(String str) {
        this.f76620b = str;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: p */
    public /* synthetic */ void mo69028p(MediaMetadata.Builder builder) {
        AbstractC9953a.m70287c(this, builder);
    }

    public String toString() {
        return this.f76620b;
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: u */
    public /* synthetic */ byte[] mo69029u() {
        return AbstractC9953a.m70285a(this);
    }

    @Override // com.google.android.exoplayer2.metadata.Metadata.Entry
    /* JADX INFO: renamed from: v */
    public /* synthetic */ Format mo69030v() {
        return AbstractC9953a.m70286b(this);
    }
}
