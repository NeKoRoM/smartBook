package com.p346my.target;

import android.content.Context;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.u6 */
/* JADX INFO: loaded from: classes11.dex */
public class C18058u6 extends AbstractC17968p {
    /* JADX INFO: renamed from: a */
    public static C18058u6 m118030a() {
        return new C18058u6();
    }

    @Override // com.p346my.target.AbstractC17968p
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C18074v6 mo116489a(C18074v6 c18074v6, C17853j c17853j, C17921n c17921n, Context context) {
        List<C17843i6> listM118069c = c18074v6.m118069c();
        if (listM118069c.isEmpty()) {
            C17842i5 c17842i5M117614b = c18074v6.m117614b();
            if (c17842i5M117614b != null && c17842i5M117614b.m116993b()) {
                return c18074v6;
            }
            c17921n.m117358a(C17904m.f128507r);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int cachePolicy = c17853j.getCachePolicy();
        boolean z2 = cachePolicy == 0 || cachePolicy == 1;
        for (C17843i6 c17843i6 : listM118069c) {
            C17757d5 videoBanner = c17843i6.getVideoBanner();
            if (videoBanner != null) {
                VideoData videoData = (VideoData) videoBanner.getMediaData();
                boolean z3 = cachePolicy == 0 || cachePolicy == 2;
                if (videoData != null && z3 && videoData.isCacheable()) {
                    arrayList2.add(videoData);
                }
            }
            ImageData image = c17843i6.getImage();
            if (image != null) {
                image.useCache(true);
                if (z2) {
                    arrayList.add(image);
                }
            }
            ImageData icon = c17843i6.getIcon();
            if (icon != null) {
                icon.useCache(true);
                if (z2) {
                    arrayList.add(icon);
                }
            }
            Iterator<C17877k6> it = c17843i6.getNativeAdCards().iterator();
            while (it.hasNext()) {
                ImageData image2 = it.next().getImage();
                if (image2 != null) {
                    image2.useCache(true);
                    if (z2) {
                        arrayList.add(image2);
                    }
                }
            }
            C17732c adChoices = c17843i6.getAdChoices();
            if (adChoices != null) {
                ImageData imageDataM116544c = adChoices.m116544c();
                imageDataM116544c.useCache(true);
                if (z2) {
                    arrayList.add(imageDataM116544c);
                }
            }
            ImageData ctcIcon = c17843i6.getCtcIcon();
            if (ctcIcon != null) {
                arrayList.add(ctcIcon);
            }
        }
        if (arrayList.size() > 0) {
            C17954o2.m117508a(arrayList).m117515a(c17853j.getSlotId(), (String) null).m117518a(context);
        }
        if (arrayList2.size() > 0) {
            C18029sa.m117937a(arrayList2).m117938a(context);
        }
        return c18074v6;
    }
}
