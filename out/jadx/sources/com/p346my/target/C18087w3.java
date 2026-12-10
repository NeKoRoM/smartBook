package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: com.my.target.w3 */
/* JADX INFO: loaded from: classes2.dex */
public class C18087w3 extends AbstractC18005r3 {
    private boolean forceMediaPlayback;

    @Nullable
    private String source;
    private float timeToReward;

    private C18087w3() {
    }

    @NonNull
    public static C18087w3 fromCompanion(@NonNull C17770e1 c17770e1) {
        C18087w3 c18087w3NewBanner = newBanner();
        c18087w3NewBanner.setId(c17770e1.getId());
        c18087w3NewBanner.setSource(c17770e1.getHtmlResource());
        c18087w3NewBanner.getStatHolder().m116686a(c17770e1.getStatHolder(), 0.0f);
        c18087w3NewBanner.trackingLink = c17770e1.trackingLink;
        return c18087w3NewBanner;
    }

    @NonNull
    public static C18087w3 newBanner() {
        return new C18087w3();
    }

    public boolean getForceMediaPlayback() {
        return this.forceMediaPlayback;
    }

    @Nullable
    public String getSource() {
        return this.source;
    }

    public float getTimeToReward() {
        return this.timeToReward;
    }

    public void setForceMediaPlayback(boolean z2) {
        this.forceMediaPlayback = z2;
    }

    public void setSource(@Nullable String str) {
        this.source = str;
    }

    public void setTimeToReward(float f3) {
        this.timeToReward = f3;
    }
}
