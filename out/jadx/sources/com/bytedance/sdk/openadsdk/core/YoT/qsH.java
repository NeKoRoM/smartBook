package com.bytedance.sdk.openadsdk.core.YoT;

import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.YoT;
import com.iab.omid.library.bytedance2.adsession.AdEvents;
import com.iab.omid.library.bytedance2.adsession.AdSession;
import com.iab.omid.library.bytedance2.adsession.AdSessionConfiguration;
import com.iab.omid.library.bytedance2.adsession.AdSessionContext;
import com.iab.omid.library.bytedance2.adsession.CreativeType;
import com.iab.omid.library.bytedance2.adsession.ImpressionType;
import com.iab.omid.library.bytedance2.adsession.Owner;
import com.iab.omid.library.bytedance2.adsession.Partner;
import com.iab.omid.library.bytedance2.adsession.VerificationScriptResource;
import com.iab.omid.library.bytedance2.adsession.media.MediaEvents;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes12.dex */
public class qsH {
    @NonNull
    public static DSW YFl(@NonNull View view, @NonNull Set<C6654nc> set) {
        AdSession adSessionYFl = YFl(CreativeType.VIDEO, set, Owner.NATIVE);
        return new NjR(adSessionYFl, AdEvents.createAdEvents(adSessionYFl), view, MediaEvents.createMediaEvents(adSessionYFl));
    }

    public static DSW YFl(WebView webView) {
        Partner partnerYFl = C6662wN.YFl();
        if (partnerYFl == null) {
            throw new IllegalArgumentException("Parameter 'partner' may not be null.");
        }
        AdSession adSessionCreateAdSession = AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(CreativeType.HTML_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false), AdSessionContext.createHtmlAdSessionContext(partnerYFl, webView, "", ""));
        return new DSW(adSessionCreateAdSession, AdEvents.createAdEvents(adSessionCreateAdSession), webView);
    }

    private static AdSession YFl(CreativeType creativeType, Set<C6654nc> set, Owner owner) {
        List<VerificationScriptResource> listYFl = YFl(set);
        if (listYFl.isEmpty()) {
            YoT.m57490Sg("verificationScriptResources is empty");
        }
        Partner partnerYFl = C6662wN.YFl();
        if (partnerYFl == null) {
            return null;
        }
        return AdSession.createAdSession(AdSessionConfiguration.createAdSessionConfiguration(creativeType, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, owner, false), AdSessionContext.createNativeAdSessionContext(partnerYFl, C6662wN.m59052Sg(), listYFl, "", ""));
    }

    private static List<VerificationScriptResource> YFl(Set<C6654nc> set) {
        ArrayList arrayList = new ArrayList();
        for (C6654nc c6654nc : set) {
            try {
                if (TextUtils.isEmpty(c6654nc.YFl()) || TextUtils.isEmpty(c6654nc.m59029Sg())) {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithoutParameters(c6654nc.m59030tN()));
                } else {
                    arrayList.add(VerificationScriptResource.createVerificationScriptResourceWithParameters(c6654nc.YFl(), c6654nc.m59030tN(), c6654nc.m59029Sg()));
                }
            } catch (Throwable unused) {
            }
        }
        return arrayList;
    }
}
