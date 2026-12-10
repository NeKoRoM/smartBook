package com.p346my.target;

import android.content.Context;
import android.graphics.Point;
import com.p346my.target.common.models.ImageData;
import com.p346my.target.common.models.VideoData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: com.my.target.f4 */
/* JADX INFO: loaded from: classes4.dex */
public class C17790f4 extends AbstractC17968p {
    /* JADX INFO: renamed from: a */
    public static C17790f4 m116755a() {
        return new C17790f4();
    }

    /* JADX INFO: renamed from: a */
    public final ImageData m116756a(List list, int i3, int i4) {
        float width;
        float f3;
        ImageData imageData = null;
        if (list.size() == 0) {
            return null;
        }
        if (i4 == 0 || i3 == 0) {
            AbstractC17864ja.m117087a("InterstitialAdResultProcessor: Display size is zero");
            return null;
        }
        float f4 = i3;
        float f5 = i4;
        float f6 = f4 / f5;
        Iterator it = list.iterator();
        float f7 = 0.0f;
        while (it.hasNext()) {
            ImageData imageData2 = (ImageData) it.next();
            if (imageData2.getWidth() > 0 && imageData2.getHeight() > 0) {
                float width2 = imageData2.getWidth() / imageData2.getHeight();
                if (f6 < width2) {
                    width = imageData2.getWidth();
                    if (width > f4) {
                        width = f4;
                    }
                    f3 = width / width2;
                } else {
                    float height = imageData2.getHeight();
                    if (height > f5) {
                        height = f5;
                    }
                    float f8 = height;
                    width = width2 * height;
                    f3 = f8;
                }
                float f9 = f3 * width;
                if (f9 <= f7) {
                    break;
                }
                imageData = imageData2;
                f7 = f9;
            }
        }
        return imageData;
    }

    @Override // com.p346my.target.AbstractC17968p
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C17807g4 mo116489a(C17807g4 c17807g4, C17853j c17853j, C17921n c17921n, Context context) {
        C17904m c17904m;
        AbstractC18005r3 abstractC18005r3M116832c = c17807g4.m116832c();
        if (abstractC18005r3M116832c == null) {
            C17842i5 c17842i5M117614b = c17807g4.m117614b();
            if (c17842i5M117614b != null && c17842i5M117614b.m116993b()) {
                return c17807g4;
            }
            c17904m = C17904m.f128507r;
        } else {
            if (m116759a(context, c17853j, abstractC18005r3M116832c)) {
                return c17807g4;
            }
            c17904m = C17904m.f128508s;
        }
        c17921n.m117358a(c17904m);
        return null;
    }

    /* JADX INFO: renamed from: a */
    public final void m116758a(C18087w3 c18087w3, C17853j c17853j, Context context) {
        ArrayList arrayList = new ArrayList();
        C17732c adChoices = c18087w3.getAdChoices();
        if (adChoices != null) {
            arrayList.add(adChoices.m116544c());
        }
        ImageData closeIcon = c18087w3.getCloseIcon();
        if (closeIcon != null) {
            arrayList.add(closeIcon);
        }
        C17954o2.m117508a(arrayList).m117515a(c17853j.getSlotId(), c18087w3.getId()).m117518a(context);
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116759a(Context context, C17853j c17853j, AbstractC18005r3 abstractC18005r3) {
        if (abstractC18005r3 instanceof C17720b4) {
            return m116760a((C17720b4) abstractC18005r3, c17853j, context);
        }
        if (abstractC18005r3 instanceof C18119y3) {
            return m116761a((C18119y3) abstractC18005r3, c17853j, context);
        }
        if (!(abstractC18005r3 instanceof C18087w3)) {
            return false;
        }
        m116758a((C18087w3) abstractC18005r3, c17853j, context);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116760a(C17720b4 c17720b4, C17853j c17853j, Context context) {
        ArrayList arrayList = new ArrayList();
        C17757d5 videoBanner = c17720b4.getVideoBanner();
        if (videoBanner != null) {
            if (videoBanner.getPreview() != null) {
                arrayList.add(videoBanner.getPreview());
            }
            VideoData videoData = (VideoData) videoBanner.getMediaData();
            if (videoData != null && videoData.isCacheable()) {
                C18029sa.m117936a(videoData).m117938a(context);
                if (videoData.getData() == null && c17720b4.isVideoRequired()) {
                    return false;
                }
            }
        }
        if (c17720b4.getImage() != null) {
            arrayList.add(c17720b4.getImage());
        }
        if (c17720b4.getIcon() != null) {
            arrayList.add(c17720b4.getIcon());
        }
        if (c17720b4.getCloseIcon() != null) {
            arrayList.add(c17720b4.getCloseIcon());
        }
        if (c17720b4.getAdIcon() != null) {
            arrayList.add(c17720b4.getAdIcon());
        }
        if (c17720b4.getAdChoices() != null) {
            arrayList.add(c17720b4.getAdChoices().m116544c());
        }
        ImageData imageDataM117784i = c17720b4.getPromoStyleSettings().m117784i();
        if (imageDataM117784i != null) {
            arrayList.add(imageDataM117784i);
        }
        List<C18039t3> interstitialAdCards = c17720b4.getInterstitialAdCards();
        if (!interstitialAdCards.isEmpty()) {
            Iterator<C18039t3> it = interstitialAdCards.iterator();
            while (it.hasNext()) {
                ImageData image = it.next().getImage();
                if (image != null) {
                    arrayList.add(image);
                }
            }
        }
        AbstractC18005r3 endCard = c17720b4.getEndCard();
        if (endCard != null && !m116759a(context, c17853j, endCard)) {
            c17720b4.setEndCard(null);
        }
        if (arrayList.size() <= 0) {
            return true;
        }
        C17954o2.m117508a(arrayList).m117515a(c17853j.getSlotId(), c17720b4.getId()).m117518a(context);
        return true;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m116761a(C18119y3 c18119y3, C17853j c17853j, Context context) {
        ImageData closeIcon;
        ArrayList arrayList = new ArrayList();
        Point pointM117169b = C17881ka.m117169b(context);
        ImageData imageDataM116756a = m116756a(c18119y3.getPortraitImages(), Math.min(pointM117169b.x, pointM117169b.y), Math.max(pointM117169b.x, pointM117169b.y));
        if (imageDataM116756a != null) {
            arrayList.add(imageDataM116756a);
            c18119y3.setOptimalPortraitImage(imageDataM116756a);
        }
        ImageData imageDataM116756a2 = m116756a(c18119y3.getLandscapeImages(), Math.max(pointM117169b.x, pointM117169b.y), Math.min(pointM117169b.x, pointM117169b.y));
        if (imageDataM116756a2 != null) {
            arrayList.add(imageDataM116756a2);
            c18119y3.setOptimalLandscapeImage(imageDataM116756a2);
        }
        if ((imageDataM116756a != null || imageDataM116756a2 != null) && (closeIcon = c18119y3.getCloseIcon()) != null) {
            arrayList.add(closeIcon);
        }
        C17732c adChoices = c18119y3.getAdChoices();
        if (adChoices != null) {
            arrayList.add(adChoices.m116544c());
        }
        if (arrayList.size() <= 0) {
            return false;
        }
        C17954o2.m117508a(arrayList).m117515a(c17853j.getSlotId(), c18119y3.getId()).m117518a(context);
        if (imageDataM116756a == null || imageDataM116756a.getBitmap() == null) {
            return (imageDataM116756a2 == null || imageDataM116756a2.getBitmap() == null) ? false : true;
        }
        return true;
    }
}
