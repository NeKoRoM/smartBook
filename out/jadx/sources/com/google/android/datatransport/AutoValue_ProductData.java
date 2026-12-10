package com.google.android.datatransport;

/* JADX INFO: loaded from: classes8.dex */
final class AutoValue_ProductData extends ProductData {

    /* JADX INFO: renamed from: a */
    private final Integer f72736a;

    AutoValue_ProductData(Integer num) {
        this.f72736a = num;
    }

    @Override // com.google.android.datatransport.ProductData
    /* JADX INFO: renamed from: a */
    public Integer mo66584a() {
        return this.f72736a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductData)) {
            return false;
        }
        Integer num = this.f72736a;
        Integer numMo66584a = ((ProductData) obj).mo66584a();
        if (num == null) {
            return numMo66584a == null;
        }
        return num.equals(numMo66584a);
    }

    public int hashCode() {
        Integer num = this.f72736a;
        return (num == null ? 0 : num.hashCode()) ^ 1000003;
    }

    public String toString() {
        return "ProductData{productId=" + this.f72736a + "}";
    }
}
