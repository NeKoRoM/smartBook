package com.p346my.target;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.p346my.target.common.models.ImageData;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.y3 */
/* JADX INFO: loaded from: classes13.dex */
public class C18119y3 extends AbstractC18005r3 {

    @Nullable
    private ImageData optimalLandscapeImage;

    @Nullable
    private ImageData optimalPortraitImage;

    @NonNull
    private final List<ImageData> portraitImages = new ArrayList();

    @NonNull
    private final List<ImageData> landscapeImages = new ArrayList();

    private C18119y3() {
    }

    @NonNull
    public static C18119y3 fromCompanion(@NonNull C17770e1 c17770e1) {
        C18119y3 c18119y3NewBanner = newBanner();
        c18119y3NewBanner.setId(c17770e1.getId());
        String staticResource = c17770e1.getStaticResource();
        if (staticResource != null) {
            c18119y3NewBanner.addPortraitImage(ImageData.newImageData(staticResource, c17770e1.getWidth(), c17770e1.getHeight()));
            c18119y3NewBanner.getStatHolder().m116686a(c17770e1.getStatHolder(), 0.0f);
            c18119y3NewBanner.trackingLink = c17770e1.trackingLink;
        }
        return c18119y3NewBanner;
    }

    @NonNull
    public static C18119y3 newBanner() {
        return new C18119y3();
    }

    public void addLandscapeImage(@NonNull ImageData imageData) {
        this.landscapeImages.add(imageData);
    }

    public void addPortraitImage(@NonNull ImageData imageData) {
        this.portraitImages.add(imageData);
    }

    @NonNull
    public List<ImageData> getLandscapeImages() {
        return new ArrayList(this.landscapeImages);
    }

    @Nullable
    public ImageData getOptimalLandscapeImage() {
        return this.optimalLandscapeImage;
    }

    @Nullable
    public ImageData getOptimalPortraitImage() {
        return this.optimalPortraitImage;
    }

    @NonNull
    public List<ImageData> getPortraitImages() {
        return new ArrayList(this.portraitImages);
    }

    public void setOptimalLandscapeImage(@Nullable ImageData imageData) {
        this.optimalLandscapeImage = imageData;
    }

    public void setOptimalPortraitImage(@Nullable ImageData imageData) {
        this.optimalPortraitImage = imageData;
    }
}
