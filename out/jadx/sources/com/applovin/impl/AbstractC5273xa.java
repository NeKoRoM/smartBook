package com.applovin.impl;

/* JADX INFO: renamed from: com.applovin.impl.xa */
/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractC5273xa implements C4175af.b {

    /* JADX INFO: renamed from: a */
    public final String f60293a;

    public AbstractC5273xa(String str) {
        this.f60293a = str;
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ void mo46064a(C5165ud.b bVar) {
        AbstractC4850ps.m50748a(this, bVar);
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: a */
    public /* synthetic */ byte[] mo46065a() {
        return AbstractC4850ps.m50749b(this);
    }

    @Override // com.applovin.impl.C4175af.b
    /* JADX INFO: renamed from: b */
    public /* synthetic */ C4318e9 mo46066b() {
        return AbstractC4850ps.m50750c(this);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        return this.f60293a;
    }
}
