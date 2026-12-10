package com.mbridge.msdk.video.dynview.moffer;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.CampaignUnit;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17261g;
import com.mbridge.msdk.video.dynview.p327h.C17268b;
import com.mbridge.msdk.video.module.MBridgeNativeEndCardView;
import com.mbridge.msdk.video.module.p334a.InterfaceC17366a;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.moffer.a */
/* JADX INFO: loaded from: classes9.dex */
public class C17286a {

    /* JADX INFO: renamed from: a */
    private static volatile C17286a f126230a;

    /* JADX INFO: renamed from: b */
    private Map<String, SoftReference<MOfferModel>> f126231b = new ConcurrentHashMap();

    /* JADX INFO: renamed from: c */
    private int f126232c = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;

    private C17286a() {
    }

    /* JADX INFO: renamed from: a */
    public static C17286a m115280a() {
        C17286a c17286a;
        if (f126230a != null) {
            return f126230a;
        }
        synchronized (C17286a.class) {
            try {
                if (f126230a == null) {
                    f126230a = new C17286a();
                }
                c17286a = f126230a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c17286a;
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115281a(C17286a c17286a, final MOfferModel mOfferModel, ViewGroup viewGroup, ViewGroup viewGroup2, CampaignUnit campaignUnit) {
        View viewFindViewById;
        int iM112251b;
        RelativeLayout relativeLayout;
        ImageView imageView;
        TextView textView;
        if (mOfferModel == null || viewGroup == null || viewGroup2 == null || campaignUnit == null) {
            return;
        }
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewGroup2.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        }
        RelativeLayout.LayoutParams layoutParams2 = layoutParams;
        layoutParams2.addRule(12, -1);
        int iM113019a = C16494ak.m113019a(C16315c.m112030m().m111984c(), 5.0f);
        layoutParams2.setMargins(iM113019a, iM113019a, iM113019a, iM113019a);
        if (viewGroup2.getBackground() == null) {
            try {
                Drawable drawable = C16315c.m112030m().m111984c().getResources().getDrawable(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_more_offer_default_bg", "drawable"));
                if (drawable != null && (viewFindViewById = viewGroup2.findViewById(c17286a.m115282b("mbridge_moreoffer_hls"))) != null) {
                    viewFindViewById.setBackground(drawable);
                }
            } catch (Exception e3) {
                C16489af.m112967b("MOfferEnergize", e3.getMessage());
            }
        }
        viewGroup2.setLayoutParams(layoutParams2);
        ViewGroup viewGroup3 = (ViewGroup) viewGroup2.getParent();
        if (viewGroup3 != null) {
            viewGroup3.removeAllViews();
        }
        if (mOfferModel.getECParentTemplateCode() == 1302) {
            try {
                if (mOfferModel.getmMainOfferCampaignEx() == null || mOfferModel.getmMainOfferCampaignEx().getRewardTemplateMode() == null) {
                    iM112251b = 1;
                } else {
                    iM112251b = mOfferModel.getmMainOfferCampaignEx().getRewardTemplateMode().m112251b();
                    if (iM112251b == 0) {
                        iM112251b = C16485ab.m112927s(C16315c.m112030m().m111984c());
                    }
                }
                if (iM112251b != 1 && (viewGroup instanceof MBridgeNativeEndCardView)) {
                    ImageView imageView2 = ((MBridgeNativeEndCardView) viewGroup).isDyXmlSuccess() ? (ImageView) viewGroup.findViewById(-1803557032) : (ImageView) viewGroup.findViewById(c17286a.m115282b("mbridge_iv_adbanner"));
                    int iM113069g = C16494ak.m113069g(C16315c.m112030m().m111984c()) - C16494ak.m113019a(C16315c.m112030m().m111984c(), 220.0f);
                    RelativeLayout.LayoutParams layoutParams3 = (RelativeLayout.LayoutParams) imageView2.getLayoutParams();
                    layoutParams3.height = iM113069g;
                    layoutParams3.width = (iM113069g * 16) / 9;
                    imageView2.setLayoutParams(layoutParams3);
                }
                if (viewGroup instanceof MBridgeNativeEndCardView) {
                    if (((MBridgeNativeEndCardView) viewGroup).isDyXmlSuccess()) {
                        relativeLayout = (RelativeLayout) viewGroup.findViewById(-1642631508);
                        imageView = (ImageView) viewGroup.findViewById(389008949);
                        textView = (TextView) viewGroup.findViewById(1561614848);
                    } else {
                        relativeLayout = (RelativeLayout) viewGroup.findViewById(c17286a.m115282b("mbridge_native_ec_layout"));
                        imageView = (ImageView) viewGroup.findViewById(c17286a.m115282b("mbridge_iv_flag"));
                        textView = (TextView) viewGroup.findViewById(c17286a.m115282b("mbridge_tv_flag"));
                    }
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(imageView);
                    arrayList.add(textView);
                    new C17268b().m115212a(arrayList, 0, C16494ak.m113019a(C16315c.m112030m().m111984c(), 100.0f), c17286a.f126232c);
                } else {
                    relativeLayout = null;
                }
                RelativeLayout.LayoutParams layoutParams4 = (RelativeLayout.LayoutParams) viewGroup2.getLayoutParams();
                layoutParams4.setMargins(0, 0, 0, 0);
                viewGroup2.setLayoutParams(layoutParams4);
                if (relativeLayout != null) {
                    relativeLayout.addView(viewGroup2);
                }
            } catch (Exception e4) {
                if (MBridgeConstans.DEBUG) {
                    e4.printStackTrace();
                }
            }
        } else {
            try {
                if (viewGroup instanceof MBridgeNativeEndCardView) {
                    RelativeLayout relativeLayout2 = ((MBridgeNativeEndCardView) viewGroup).isDyXmlSuccess() ? (RelativeLayout) viewGroup.findViewById(-1642631508) : (RelativeLayout) viewGroup.findViewById(c17286a.m115282b("mbridge_native_ec_layout"));
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(relativeLayout2);
                    new C17268b().m115212a(arrayList2, 0, C16494ak.m113019a(C16315c.m112030m().m111984c(), 100.0f), c17286a.f126232c);
                }
                RelativeLayout relativeLayout3 = (RelativeLayout) viewGroup.findViewById(c17286a.m115282b("mbridge_reward_moreoffer_layout"));
                if (relativeLayout3 == null) {
                    relativeLayout3 = (RelativeLayout) viewGroup.findViewById(-82036151);
                }
                if (relativeLayout3 == null) {
                    viewGroup.addView(viewGroup2);
                } else if (viewGroup.isShown()) {
                    relativeLayout3.setVisibility(0);
                    relativeLayout3.addView(viewGroup2);
                }
            } catch (Exception e5) {
                C16489af.m112967b("MOfferEnergize", e5.getMessage());
            }
        }
        new C17268b().m115210a(viewGroup2, 0, C16494ak.m113066f(C16315c.m112030m().m111984c()), 0, C16494ak.m113019a(C16315c.m112030m().m111984c(), 100.0f), 0L);
        if (viewGroup instanceof MBridgeNativeEndCardView) {
            ((MBridgeNativeEndCardView) viewGroup).setMoreOfferCampaignUnit(campaignUnit);
        }
        viewGroup.postDelayed(new Runnable() { // from class: com.mbridge.msdk.video.dynview.moffer.a.2
            @Override // java.lang.Runnable
            public final void run() {
                MOfferModel mOfferModel2 = mOfferModel;
                if (mOfferModel2 != null) {
                    mOfferModel2.checkViewVisiableState();
                }
            }
        }, c17286a.f126232c + UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE);
    }

    /* JADX INFO: renamed from: b */
    private int m115282b(String str) {
        return C16526x.m113181a(C16315c.m112030m().m111984c(), str, "id");
    }

    /* JADX INFO: renamed from: a */
    public final void m115283a(final ViewGroup viewGroup, String str, InterfaceC17366a interfaceC17366a) {
        if (viewGroup == null || interfaceC17366a == null || this.f126231b == null || TextUtils.isEmpty(str) || !this.f126231b.containsKey(str)) {
            return;
        }
        SoftReference<MOfferModel> softReference = this.f126231b.get(str);
        final MOfferModel mOfferModel = (softReference == null || softReference.get() == null) ? null : softReference.get();
        if (mOfferModel == null) {
            return;
        }
        mOfferModel.setMoreOfferListener(new InterfaceC17261g() { // from class: com.mbridge.msdk.video.dynview.moffer.a.1
            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17261g
            /* JADX INFO: renamed from: a */
            public final void mo115178a(int i3, String str2) {
                C16489af.m112967b("MOfferEnergize", str2);
            }

            @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17261g
            /* JADX INFO: renamed from: a */
            public final void mo115179a(ViewGroup viewGroup2, CampaignUnit campaignUnit) {
                ViewGroup viewGroup3;
                if (viewGroup2 == null || (viewGroup3 = viewGroup) == null) {
                    return;
                }
                try {
                    C17286a.m115281a(C17286a.this, mOfferModel, viewGroup3, viewGroup2, campaignUnit);
                } catch (Exception e3) {
                    C16489af.m112967b("MOfferEnergize", e3.getMessage());
                }
            }
        }, interfaceC17366a);
        mOfferModel.showView();
    }

    /* JADX INFO: renamed from: a */
    public final void m115284a(CampaignEx campaignEx, int i3) {
        if (campaignEx == null) {
            return;
        }
        String str = campaignEx.getRequestId() + "_" + campaignEx.getId();
        if (this.f126231b == null) {
            this.f126231b = new ConcurrentHashMap();
        }
        if (this.f126231b.containsKey(str)) {
            return;
        }
        try {
            MOfferModel mOfferModel = new MOfferModel();
            mOfferModel.setFromType(i3);
            SoftReference<MOfferModel> softReference = new SoftReference<>(mOfferModel);
            if (softReference.get() != null) {
                this.f126231b.put(str, softReference);
                softReference.get().buildMofferAd(campaignEx);
            }
        } catch (Exception e3) {
            C16489af.m112967b("MOfferEnergize", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115285a(CampaignEx campaignEx, final ViewGroup viewGroup, InterfaceC17366a interfaceC17366a, int i3) {
        if (campaignEx == null) {
            return;
        }
        String str = campaignEx.getRequestId() + "_" + campaignEx.getId();
        if (this.f126231b == null) {
            this.f126231b = new ConcurrentHashMap();
        }
        try {
            MOfferModel mOfferModel = new MOfferModel();
            mOfferModel.setFromType(i3);
            SoftReference<MOfferModel> softReference = new SoftReference<>(mOfferModel);
            if (softReference.get() != null) {
                this.f126231b.put(str, softReference);
                final MOfferModel mOfferModel2 = softReference.get();
                mOfferModel2.setMoreOfferListener(new InterfaceC17261g() { // from class: com.mbridge.msdk.video.dynview.moffer.a.3
                    @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17261g
                    /* JADX INFO: renamed from: a */
                    public final void mo115178a(int i4, String str2) {
                    }

                    @Override // com.mbridge.msdk.video.dynview.p323e.InterfaceC17261g
                    /* JADX INFO: renamed from: a */
                    public final void mo115179a(ViewGroup viewGroup2, CampaignUnit campaignUnit) {
                        if (viewGroup2 == null || campaignUnit == null) {
                            return;
                        }
                        try {
                            C17286a.m115281a(C17286a.this, mOfferModel2, viewGroup, viewGroup2, campaignUnit);
                        } catch (Exception e3) {
                            C16489af.m112967b("MOfferEnergize", e3.getMessage());
                        }
                    }
                }, interfaceC17366a);
                mOfferModel2.setIsRetry(true);
                mOfferModel2.buildMofferAd(campaignEx);
            }
        } catch (Exception e3) {
            C16489af.m112967b("MOfferEnergize", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: a */
    public final boolean m115286a(String str) {
        if (this.f126231b == null || TextUtils.isEmpty(str)) {
            return false;
        }
        return this.f126231b.containsKey(str);
    }

    /* JADX INFO: renamed from: b */
    public final void m115287b() {
        MOfferModel mOfferModel;
        try {
            Map<String, SoftReference<MOfferModel>> map = this.f126231b;
            if (map != null) {
                for (SoftReference<MOfferModel> softReference : map.values()) {
                    if (softReference != null && (mOfferModel = softReference.get()) != null) {
                        mOfferModel.mofDestroy();
                    }
                }
                this.f126231b.clear();
            }
        } catch (Exception e3) {
            C16489af.m112967b("MOfferEnergize", e3.getMessage());
        }
    }
}
