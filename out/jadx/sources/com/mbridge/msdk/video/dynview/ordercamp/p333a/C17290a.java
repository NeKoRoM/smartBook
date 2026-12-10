package com.mbridge.msdk.video.dynview.ordercamp.p333a;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.dycreator.baseview.MBFrameLayout;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.dycreator.wrapper.DyAdType;
import com.mbridge.msdk.dycreator.wrapper.DyOption;
import com.mbridge.msdk.dycreator.wrapper.DynamicViewCreator;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16487ad;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16517o;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.video.dynview.p327h.C17268b;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.io.File;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.ordercamp.a.a */
/* JADX INFO: loaded from: classes.dex */
public final class C17290a extends BaseAdapter {

    /* JADX INFO: renamed from: a */
    private boolean f126241a = false;

    /* JADX INFO: renamed from: b */
    private a f126242b;

    /* JADX INFO: renamed from: c */
    private List<CampaignEx> f126243c;

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.ordercamp.a.a$a */
    /* JADX INFO: loaded from: classes11.dex */
    static class a {

        /* JADX INFO: renamed from: a */
        RelativeLayout f126247a;

        /* JADX INFO: renamed from: b */
        MBRotationView f126248b;

        /* JADX INFO: renamed from: c */
        MBridgeImageView f126249c;

        /* JADX INFO: renamed from: d */
        RoundImageView f126250d;

        /* JADX INFO: renamed from: e */
        TextView f126251e;

        /* JADX INFO: renamed from: f */
        TextView f126252f;

        /* JADX INFO: renamed from: g */
        TextView f126253g;

        /* JADX INFO: renamed from: h */
        TextView f126254h;

        /* JADX INFO: renamed from: i */
        MBridgeLevelLayoutView f126255i;

        /* JADX INFO: renamed from: j */
        ImageView f126256j;

        /* JADX INFO: renamed from: k */
        ImageView f126257k;

        /* JADX INFO: renamed from: l */
        MBCusRoundImageView f126258l;

        /* JADX INFO: renamed from: m */
        MBCusRoundImageView f126259m;

        /* JADX INFO: renamed from: n */
        MBStarLevelLayoutView f126260n;

        /* JADX INFO: renamed from: o */
        MBHeatLevelLayoutView f126261o;

        /* JADX INFO: renamed from: p */
        MBFrameLayout f126262p;

        a() {
        }
    }

    public C17290a(List<CampaignEx> list) {
        this.f126243c = list;
    }

    /* JADX INFO: renamed from: a */
    private int m115288a(String str) {
        return C16526x.m113181a(C16315c.m112030m().m111984c().getApplicationContext(), str, TtmlNode.TAG_LAYOUT);
    }

    /* JADX INFO: renamed from: a */
    private View m115289a() {
        View viewInflate = LayoutInflater.from(C16315c.m112030m().m111984c()).inflate(m115288a("mbridge_order_layout_item"), (ViewGroup) null);
        a aVar = new a();
        this.f126242b = aVar;
        aVar.f126249c = (MBridgeImageView) viewInflate.findViewById(m115292b("mbridge_lv_iv"));
        this.f126242b.f126257k = (ImageView) viewInflate.findViewById(m115292b("mbridge_lv_iv_burl"));
        this.f126242b.f126250d = (RoundImageView) viewInflate.findViewById(m115292b("mbridge_lv_icon_iv"));
        this.f126242b.f126255i = (MBridgeLevelLayoutView) viewInflate.findViewById(m115292b("mbridge_lv_sv_starlevel"));
        this.f126242b.f126248b = (MBRotationView) viewInflate.findViewById(m115292b("mbridge_lv_ration"));
        viewInflate.setTag(this.f126242b);
        return viewInflate;
    }

    /* JADX INFO: renamed from: a */
    private View m115290a(int i3) throws Throwable {
        View viewCreateDynamicView;
        String str;
        try {
            List<CampaignEx> list = this.f126243c;
            String cMPTEntryUrl = "";
            if (list == null || list.get(i3) == null) {
                str = "501";
            } else {
                str = this.f126243c.get(i3).getMof_tplid() + "";
                cMPTEntryUrl = this.f126243c.get(i3).getCMPTEntryUrl();
            }
            if (TextUtils.isEmpty(cMPTEntryUrl)) {
                return m115289a();
            }
            int iM112927s = C16485ab.m112927s(C16315c.m112030m().m111984c());
            String strM113144a = C16517o.m113144a(0, str, cMPTEntryUrl);
            if (TextUtils.isEmpty(strM113144a)) {
                return m115289a();
            }
            File file = new File(strM113144a + File.separator + "template_config.json");
            if (file.isFile() && file.exists()) {
                List<String> listM112945a = C16487ad.m112945a(strM113144a, "template_" + str + "_" + iM112927s + "_item");
                if (listM112945a == null) {
                    return m115289a();
                }
                int iM112927s2 = C16485ab.m112927s(C16315c.m112030m().m111984c());
                C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                viewCreateDynamicView = DynamicViewCreator.getInstance().createDynamicView(new DyOption.Builder().campaignEx(this.f126243c.get(i3)).fileDirs(listM112945a).dyAdType(DyAdType.REWARD).orientation(iM112927s2).adChoiceLink(C16494ak.m113026a(this.f126243c.get(i3))).build());
                if (viewCreateDynamicView != null) {
                    this.f126241a = true;
                    a aVar = new a();
                    this.f126242b = aVar;
                    aVar.f126258l = (MBCusRoundImageView) viewCreateDynamicView.findViewById(m115293c("mbridge_lv_iv"));
                    this.f126242b.f126257k = (ImageView) viewCreateDynamicView.findViewById(m115293c("mbridge_lv_iv_burl"));
                    this.f126242b.f126259m = (MBCusRoundImageView) viewCreateDynamicView.findViewById(m115293c("mbridge_lv_icon_iv"));
                    this.f126242b.f126260n = (MBStarLevelLayoutView) viewCreateDynamicView.findViewById(m115293c("mbridge_lv_sv_starlevel"));
                    this.f126242b.f126262p = (MBFrameLayout) viewCreateDynamicView.findViewById(m115293c("mbridge_lv_ration"));
                    viewCreateDynamicView.setTag(this.f126242b);
                }
                return this.f126241a ? viewCreateDynamicView : m115289a();
            }
            return m115289a();
        } catch (Exception e3) {
            C16489af.m112967b("OrderCampAdapter", e3.getMessage());
            viewCreateDynamicView = null;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m115291a(final ImageView imageView, String str, final boolean z2) {
        if (imageView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            C16404b.m112516a(imageView.getContext()).m112518a(str, new InterfaceC16405c() { // from class: com.mbridge.msdk.video.dynview.ordercamp.a.a.1
                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public final void onFailedLoad(String str2, String str3) {
                    if (z2) {
                        imageView.setVisibility(8);
                    }
                }

                @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
                public final void onSuccessLoad(Bitmap bitmap, String str2) {
                    try {
                        if (bitmap.isRecycled()) {
                            return;
                        }
                        imageView.setImageBitmap(bitmap);
                    } catch (Throwable th) {
                        C16489af.m112967b("OrderCampAdapter", th.getMessage());
                    }
                }
            });
        } else if (z2) {
            imageView.setVisibility(8);
        }
    }

    /* JADX INFO: renamed from: b */
    private int m115292b(String str) {
        return C16526x.m113181a(C16315c.m112030m().m111984c().getApplicationContext(), str, "id");
    }

    /* JADX INFO: renamed from: c */
    private int m115293c(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    /* JADX INFO: renamed from: d */
    private int m115294d(String str) {
        return this.f126241a ? m115293c(str) : m115292b(str);
    }

    @Override // android.widget.Adapter
    public final int getCount() {
        List<CampaignEx> list = this.f126243c;
        if (list == null || list.size() <= 0) {
            return 0;
        }
        return this.f126243c.size();
    }

    @Override // android.widget.Adapter
    public final Object getItem(int i3) {
        List<CampaignEx> list = this.f126243c;
        if (list != null) {
            return list.get(i3);
        }
        return null;
    }

    @Override // android.widget.Adapter
    public final long getItemId(int i3) {
        return i3;
    }

    /* JADX WARN: Code duplicated, block: B:113:0x0305 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // android.widget.Adapter
    public final View getView(int i3, View view, ViewGroup viewGroup) throws Throwable {
        View viewM115290a;
        try {
            if (view == null) {
                viewM115290a = m115290a(i3);
            } else {
                this.f126242b = (a) view.getTag();
                viewM115290a = view;
            }
            try {
                this.f126242b.f126247a = (RelativeLayout) viewM115290a.findViewById(m115294d("mbridge_lv_item_rl"));
                this.f126242b.f126251e = (TextView) viewM115290a.findViewById(m115294d("mbridge_lv_title_tv"));
                this.f126242b.f126253g = (TextView) viewM115290a.findViewById(m115294d("mbridge_lv_tv_install"));
                this.f126242b.f126261o = (MBHeatLevelLayoutView) viewM115290a.findViewById(m115294d("mbridge_lv_sv_heat_level"));
                this.f126242b.f126252f = (TextView) viewM115290a.findViewById(m115294d("mbridge_lv_desc_tv"));
                this.f126242b.f126256j = (ImageView) viewM115290a.findViewById(m115294d("mbridge_iv_flag"));
                this.f126242b.f126254h = (TextView) viewM115290a.findViewById(m115294d("mbridge_order_viewed_tv"));
                double d3 = 5.0d;
                if (this.f126241a) {
                    List<CampaignEx> list = this.f126243c;
                    if (list != null && this.f126242b != null && list.size() != 0) {
                        MBCusRoundImageView mBCusRoundImageView = this.f126242b.f126258l;
                        if (mBCusRoundImageView != null && (mBCusRoundImageView instanceof MBCusRoundImageView)) {
                            mBCusRoundImageView.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
                            m115291a(this.f126242b.f126258l, this.f126243c.get(i3).getImageUrl(), false);
                        }
                        ImageView imageView = this.f126242b.f126257k;
                        if (imageView != null) {
                            m115291a(imageView, this.f126243c.get(i3).getImageUrl(), false);
                        }
                        MBCusRoundImageView mBCusRoundImageView2 = this.f126242b.f126259m;
                        if (mBCusRoundImageView2 != null && (mBCusRoundImageView2 instanceof MBCusRoundImageView)) {
                            mBCusRoundImageView2.setBorder(50, 20, -1);
                            m115291a(this.f126242b.f126259m, this.f126243c.get(i3).getIconUrl(), true);
                        }
                        double rating = this.f126243c.get(i3).getRating();
                        if (rating > 0.0d) {
                            d3 = rating;
                        }
                        MBStarLevelLayoutView mBStarLevelLayoutView = this.f126242b.f126260n;
                        if (mBStarLevelLayoutView != null) {
                            mBStarLevelLayoutView.setRating((int) d3);
                            this.f126242b.f126260n.setOrientation(0);
                        }
                        MBHeatLevelLayoutView mBHeatLevelLayoutView = this.f126242b.f126261o;
                        if (mBHeatLevelLayoutView != null) {
                            mBHeatLevelLayoutView.setHeatCount(this.f126243c.get(i3).getNumberRating());
                        }
                    }
                } else {
                    List<CampaignEx> list2 = this.f126243c;
                    if (list2 != null && this.f126242b != null && list2.size() != 0) {
                        MBridgeImageView mBridgeImageView = this.f126242b.f126249c;
                        if (mBridgeImageView != null) {
                            m115291a(mBridgeImageView, this.f126243c.get(i3).getImageUrl(), false);
                        }
                        ImageView imageView2 = this.f126242b.f126257k;
                        if (imageView2 != null) {
                            m115291a(imageView2, this.f126243c.get(i3).getImageUrl(), false);
                        }
                        RoundImageView roundImageView = this.f126242b.f126250d;
                        if (roundImageView != null) {
                            roundImageView.setBorderRadius(25);
                            m115291a(this.f126242b.f126250d, this.f126243c.get(i3).getIconUrl(), true);
                        }
                        double rating2 = this.f126243c.get(i3).getRating();
                        if (rating2 > 0.0d) {
                            d3 = rating2;
                        }
                        MBridgeLevelLayoutView mBridgeLevelLayoutView = this.f126242b.f126255i;
                        if (mBridgeLevelLayoutView != null) {
                            mBridgeLevelLayoutView.setRatingAndUser(d3, this.f126243c.get(i3).getNumberRating());
                            this.f126242b.f126255i.setOrientation(0);
                        }
                        MBRotationView mBRotationView = this.f126242b.f126248b;
                        if (mBRotationView != null) {
                            mBRotationView.setWidthRatio(1.0f);
                            this.f126242b.f126248b.setHeightRatio(1.0f);
                            this.f126242b.f126248b.setAutoscroll(false);
                        }
                        MBridgeImageView mBridgeImageView2 = this.f126242b.f126249c;
                        if (mBridgeImageView2 != null) {
                            mBridgeImageView2.setCustomBorder(30, 30, 30, 30, 10, -1728053248);
                        }
                    }
                }
                a aVar = this.f126242b;
                if (aVar != null) {
                    if (aVar.f126251e != null) {
                        this.f126242b.f126251e.setText(this.f126243c.get(i3).getAppName());
                    }
                    if (this.f126242b.f126252f != null) {
                        this.f126242b.f126252f.setText(this.f126243c.get(i3).getAppDesc());
                    }
                    if (this.f126242b.f126253g != null) {
                        String adCall = this.f126243c.get(i3).getAdCall();
                        if (this.f126242b.f126253g instanceof MBridgeTextView) {
                            ((MBridgeTextView) this.f126242b.f126253g).setObjectAnimator(new C17268b().m115215c(this.f126242b.f126253g));
                        }
                        this.f126242b.f126253g.setText(adCall);
                    }
                    if (this.f126242b.f126256j != null) {
                        try {
                            String language = Locale.getDefault().getLanguage();
                            Context contextM111984c = C16315c.m112030m().m111984c();
                            if (contextM111984c != null) {
                                if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                                    this.f126242b.f126256j.setImageDrawable(contextM111984c.getResources().getDrawable(contextM111984c.getResources().getIdentifier("mbridge_reward_flag_en", "drawable", C16315c.m112030m().m111993g())));
                                } else {
                                    this.f126242b.f126256j.setImageDrawable(contextM111984c.getResources().getDrawable(contextM111984c.getResources().getIdentifier("mbridge_reward_flag_cn", "drawable", C16315c.m112030m().m111993g())));
                                }
                            }
                        } catch (Exception e3) {
                            C16489af.m112967b("OrderCampAdapter", e3.getMessage());
                        }
                        C16494ak.m113033a(2, this.f126242b.f126256j, this.f126243c.get(i3), C16315c.m112030m().m111984c(), false, null);
                        if (this.f126242b.f126254h != null) {
                            try {
                                this.f126242b.f126254h.setText(C16315c.m112030m().m111984c().getResources().getString(C16315c.m112030m().m111984c().getResources().getIdentifier("mbridge_reward_viewed_text_str", "string", C16315c.m112030m().m111993g())));
                                this.f126242b.f126254h.setVisibility(0);
                            } catch (Exception e4) {
                                C16489af.m112967b("OrderCampAdapter", e4.getMessage());
                            }
                        }
                    } else if (this.f126242b.f126254h != null) {
                        this.f126242b.f126254h.setText(C16315c.m112030m().m111984c().getResources().getString(C16315c.m112030m().m111984c().getResources().getIdentifier("mbridge_reward_viewed_text_str", "string", C16315c.m112030m().m111993g())));
                        this.f126242b.f126254h.setVisibility(0);
                    }
                }
            } catch (Exception e5) {
                e = e5;
                C16489af.m112967b("OrderCampAdapter", e.getMessage());
            }
        } catch (Exception e6) {
            e = e6;
            viewM115290a = view;
        }
        return viewM115290a;
    }
}
