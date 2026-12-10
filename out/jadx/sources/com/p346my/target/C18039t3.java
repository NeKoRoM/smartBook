package com.p346my.target;

import androidx.annotation.NonNull;

/* JADX INFO: renamed from: com.my.target.t3 */
/* JADX INFO: loaded from: classes8.dex */
public class C18039t3 extends AbstractC17715b {
    private boolean imageOnly;

    private C18039t3() {
        this.clickArea = C18100x0.f129430q;
    }

    @NonNull
    public static C18039t3 newCard(@NonNull AbstractC18005r3 abstractC18005r3) {
        C18039t3 c18039t3 = new C18039t3();
        c18039t3.f127871id = abstractC18005r3.f127871id;
        c18039t3.ctaText = abstractC18005r3.ctaText;
        c18039t3.navigationType = abstractC18005r3.navigationType;
        c18039t3.urlscheme = abstractC18005r3.urlscheme;
        c18039t3.bundleId = abstractC18005r3.bundleId;
        c18039t3.directLink = abstractC18005r3.directLink;
        c18039t3.openInBrowser = abstractC18005r3.openInBrowser;
        c18039t3.deeplink = abstractC18005r3.deeplink;
        c18039t3.clickArea = abstractC18005r3.clickArea;
        c18039t3.rating = abstractC18005r3.rating;
        c18039t3.votes = abstractC18005r3.votes;
        c18039t3.domain = abstractC18005r3.domain;
        c18039t3.category = abstractC18005r3.category;
        c18039t3.subCategory = abstractC18005r3.subCategory;
        return c18039t3;
    }

    public boolean isImageOnly() {
        return this.imageOnly;
    }

    public void setImageOnly(boolean z2) {
        this.imageOnly = z2;
    }
}
