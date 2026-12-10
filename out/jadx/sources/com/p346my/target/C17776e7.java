package com.p346my.target;

import android.content.Context;
import com.p346my.target.common.models.ImageData;
import java.util.ArrayList;

/* JADX INFO: renamed from: com.my.target.e7 */
/* JADX INFO: loaded from: classes11.dex */
public class C17776e7 extends AbstractC17968p {
    /* JADX INFO: renamed from: a */
    public static C17776e7 m116722a() {
        return new C17776e7();
    }

    @Override // com.p346my.target.AbstractC17968p
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public C17793f7 mo116489a(C17793f7 c17793f7, C17853j c17853j, C17921n c17921n, Context context) {
        if (c17853j.getCachePeriod() > 0 && !c17793f7.m116787m() && c17793f7.m116784j() != null) {
            C17906m1 c17906m1M117291b = C17906m1.m117291b(context);
            int slotId = c17853j.getSlotId();
            if (c17906m1M117291b != null) {
                c17906m1M117291b.m117295a(slotId, c17793f7.m116784j().toString(), false);
            } else {
                AbstractC17864ja.m117087a("NativeAppwallAdResultProcessor: Unable to open disk cache and save data for slotId " + slotId);
            }
        }
        int cachePolicy = c17853j.getCachePolicy();
        if (cachePolicy == 0 || cachePolicy == 1) {
            ArrayList arrayList = new ArrayList();
            for (C18138z6 c18138z6 : c17793f7.m116771c()) {
                ImageData statusIcon = c18138z6.getStatusIcon();
                ImageData coinsIcon = c18138z6.getCoinsIcon();
                ImageData gotoAppIcon = c18138z6.getGotoAppIcon();
                ImageData icon = c18138z6.getIcon();
                ImageData labelIcon = c18138z6.getLabelIcon();
                ImageData bubbleIcon = c18138z6.getBubbleIcon();
                ImageData itemHighlightIcon = c18138z6.getItemHighlightIcon();
                ImageData crossNotifIcon = c18138z6.getCrossNotifIcon();
                if (statusIcon != null) {
                    arrayList.add(statusIcon);
                }
                if (coinsIcon != null) {
                    arrayList.add(coinsIcon);
                }
                if (gotoAppIcon != null) {
                    arrayList.add(gotoAppIcon);
                }
                if (icon != null) {
                    arrayList.add(icon);
                }
                if (labelIcon != null) {
                    arrayList.add(labelIcon);
                }
                if (bubbleIcon != null) {
                    arrayList.add(bubbleIcon);
                }
                if (itemHighlightIcon != null) {
                    arrayList.add(itemHighlightIcon);
                }
                if (crossNotifIcon != null) {
                    arrayList.add(crossNotifIcon);
                }
            }
            if (arrayList.size() > 0) {
                C17954o2.m117508a(arrayList).m117515a(c17853j.getSlotId(), (String) null).m117518a(context);
            }
        }
        return c17793f7;
    }
}
