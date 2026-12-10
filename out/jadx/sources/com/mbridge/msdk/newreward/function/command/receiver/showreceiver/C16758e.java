package com.mbridge.msdk.newreward.function.command.receiver.showreceiver;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p249c.C16309b;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.newreward.function.command.C16726b;
import com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a;
import com.mbridge.msdk.newreward.function.p296c.p297a.C16686b;
import com.mbridge.msdk.newreward.p288a.p290b.InterfaceC16657b;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.newreward.function.command.receiver.showreceiver.e */
/* JADX INFO: loaded from: classes12.dex */
public final class C16758e implements InterfaceC16731a {

    /* JADX INFO: renamed from: a */
    List<CampaignEx> f124799a;

    /* JADX INFO: renamed from: b */
    CampaignEx f124800b;

    /* JADX INFO: renamed from: c */
    String f124801c;

    @Override // com.mbridge.msdk.newreward.function.command.receiver.InterfaceC16731a
    /* JADX INFO: renamed from: a */
    public final void mo114030a(C16726b c16726b, InterfaceC16657b interfaceC16657b) {
        Map map = (Map) c16726b.m113993b();
        this.f124799a = ((C16686b) map.get("more_offer_campaign")).m113856E();
        CampaignEx campaignEx = (CampaignEx) map.get("campaign");
        this.f124800b = campaignEx;
        if (campaignEx != null) {
            this.f124801c = C16500aq.m113098a(campaignEx.getendcard_url(), "mof_textmod");
        }
        List<CampaignEx> list = this.f124799a;
        if (list == null || list.isEmpty()) {
            interfaceC16657b.reqFailed(new C16309b(-1, ""));
            return;
        }
        List<CampaignEx> list2 = this.f124799a;
        LinearLayout linearLayout = new LinearLayout(C16315c.m112030m().m111984c());
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        linearLayout.setOrientation(0);
        linearLayout.setGravity(17);
        for (CampaignEx campaignEx2 : list2) {
            View view = null;
            View viewInflate = LayoutInflater.from(C16315c.m112030m().m111984c()).inflate(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_end_card_more_offer_item", TtmlNode.TAG_LAYOUT), (ViewGroup) null, false);
            int iM113181a = C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_end_card_item_iv", "id");
            if (viewInflate != null) {
                RoundImageView roundImageView = (RoundImageView) viewInflate.findViewById(iM113181a);
                if (roundImageView != null) {
                    roundImageView.setImageDrawable(null);
                }
                TextView textView = (TextView) viewInflate.findViewById(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_reward_end_card_item_title_tv", "id"));
                if (!TextUtils.isEmpty(campaignEx2.getAppName())) {
                    if (TextUtils.isEmpty(this.f124801c) || !this.f124801c.equals("1")) {
                        textView.setVisibility(8);
                    } else {
                        textView.setText(campaignEx2.getAppName());
                    }
                }
                view = viewInflate;
            }
            if (view != null) {
                linearLayout.addView(view);
            }
        }
        interfaceC16657b.reqSuccessful(linearLayout);
    }
}
