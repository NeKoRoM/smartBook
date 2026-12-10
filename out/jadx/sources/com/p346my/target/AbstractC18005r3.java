package com.p346my.target;

import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;

/* JADX INFO: renamed from: com.my.target.r3 */
/* JADX INFO: loaded from: classes8.dex */
public abstract class AbstractC18005r3 extends AbstractC17715b {
    private float allowCloseDelay;

    @Nullable
    private ImageData closeIcon;
    private boolean allowClose = true;
    private boolean allowBackButton = true;

    public AbstractC18005r3() {
        this.clickArea = C18100x0.f129430q;
    }

    public float getAllowCloseDelay() {
        return this.allowCloseDelay;
    }

    @Nullable
    public ImageData getCloseIcon() {
        return this.closeIcon;
    }

    public boolean isAllowBackButton() {
        return this.allowBackButton;
    }

    public boolean isAllowClose() {
        return this.allowClose;
    }

    public void setAllowBackButton(boolean z2) {
        this.allowBackButton = z2;
    }

    public void setAllowClose(boolean z2) {
        this.allowClose = z2;
    }

    public void setAllowCloseDelay(float f3) {
        this.allowCloseDelay = f3;
    }

    public void setCloseIcon(@Nullable ImageData imageData) {
        this.closeIcon = imageData;
    }
}
