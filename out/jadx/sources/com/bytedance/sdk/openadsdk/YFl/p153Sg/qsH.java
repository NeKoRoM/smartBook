package com.bytedance.sdk.openadsdk.YFl.p153Sg;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.YoT;
import com.bytedance.sdk.openadsdk.VOe.YFl.C6287wN;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGMediaView;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdData;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionCallback;
import com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAdInteractionListener;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.bytedance.sdk.openadsdk.core.NjR;
import com.bytedance.sdk.openadsdk.core.model.Wwa;
import com.bytedance.sdk.openadsdk.core.p174tN.AlY;
import com.bytedance.sdk.openadsdk.core.rkt;
import com.bytedance.sdk.openadsdk.utils.C6958Ne;
import com.bytedance.sdk.openadsdk.utils.Sco;
import com.bytedance.sdk.openadsdk.utils.dXO;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class qsH extends PAGNativeAd {
    protected YFl AlY;
    protected String DSW;
    private boolean NjR;

    /* JADX INFO: renamed from: Sg */
    protected final Wwa f65297Sg;
    protected rkt YFl;
    private boolean qsH;

    /* JADX INFO: renamed from: tN */
    protected final Context f65298tN;

    /* JADX INFO: renamed from: vc */
    protected int f65299vc;

    /* JADX INFO: renamed from: wN */
    protected int f65300wN;

    public qsH(@NonNull Context context, @NonNull Wwa wwa, int i3, boolean z2) {
        if (wwa == null) {
            YoT.m57490Sg("materialMeta can't been null");
        }
        this.f65297Sg = wwa;
        this.f65298tN = context;
        this.f65300wN = i3;
        this.f65299vc = wwa.mo59319kU();
        String strM60123tN = Sco.m60123tN(i3);
        this.DSW = strM60123tN;
        if (z2) {
            this.AlY = new YFl(context, wwa, strM60123tN);
            this.YFl = new rkt(context, this, wwa, YFl(i3), this.AlY);
        }
    }

    private String YFl(int i3) {
        if (i3 != 1) {
            return i3 != 2 ? "embeded_ad" : "interaction";
        }
        return "banner_ad";
    }

    private List<View> YFl(List<View> list, List<View> list2) {
        LinkedList linkedList = new LinkedList();
        if (list != null && !list.isEmpty()) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                linkedList.add(list.get(i3));
            }
        }
        if (list2 != null && !list2.isEmpty()) {
            int size2 = list2.size();
            for (int i4 = 0; i4 < size2; i4++) {
                linkedList.add(list2.get(i4));
            }
        }
        return linkedList;
    }

    protected boolean DSW() {
        Wwa wwa = this.f65297Sg;
        return (wwa == null || wwa.mo59320ko() == 5 || C6707lG.AlY().mo59676tN(this.f65299vc) != 1) ? false : true;
    }

    public void YFl(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @NonNull List<View> list2, @Nullable List<View> list3, @Nullable View view, final InterfaceC6309vc interfaceC6309vc) {
        if (viewGroup == null) {
            YoT.m57490Sg("container can't been null");
            return;
        }
        if (list2 == null) {
            YoT.m57490Sg("clickView can't been null");
            return;
        }
        if (list2.size() <= 0) {
            YoT.m57490Sg("clickViews size must been more than 1");
            return;
        }
        if (DSW()) {
            list3 = YFl(list2, list3);
        }
        List<View> list4 = list3;
        if (view != null && interfaceC6309vc != null && interfaceC6309vc.mo58017Sg()) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.qsH.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    final String strYFl = C6958Ne.YFl();
                    TTDelegateActivity.YFl(qsH.this.f65297Sg, strYFl, new AlY.YFl() { // from class: com.bytedance.sdk.openadsdk.YFl.Sg.qsH.1.1
                        @Override // com.bytedance.sdk.openadsdk.core.tN.AlY.YFl
                        public void YFl() {
                            interfaceC6309vc.YFl();
                            NjR.m58904Sg().m58925vc(strYFl);
                            PAGMediaView pAGMediaViewYFl = qsH.this.qsH().YFl();
                            if (pAGMediaViewYFl != null) {
                                pAGMediaViewYFl.close();
                            }
                        }
                    });
                }
            });
        }
        this.YFl.YFl(viewGroup, list, list2, list4, view, interfaceC6309vc);
        Wwa wwa = this.f65297Sg;
        C6287wN.YFl(viewGroup, this.f65297Sg, (wwa == null || wwa.mo59266Ne() != 2) ? null : new C6287wN.YFl(this.f65297Sg.UZM()));
    }

    protected void YFl(String str) {
        this.DSW = str;
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Object getExtraInfo(String str) {
        Wwa wwa = this.f65297Sg;
        if (wwa == null || wwa.AfY() == null) {
            return null;
        }
        try {
            return this.f65297Sg.AfY().get(str);
        } catch (Throwable th) {
            YoT.YFl("TTNativeAdImpl", th.getMessage());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.PangleAd
    public Map<String, Object> getMediaExtraInfo() {
        Wwa wwa = this.f65297Sg;
        if (wwa != null) {
            return wwa.AfY();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public PAGNativeAdData getNativeAdData() {
        return new AlY(qsH());
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void loss(Double d3, String str, String str2) {
        if (this.NjR) {
            return;
        }
        dXO.YFl(this.f65297Sg, d3, str, str2);
        this.NjR = true;
    }

    public YFl qsH() {
        return this.AlY;
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionCallback pAGNativeAdInteractionCallback) {
        registerViewForInteraction(viewGroup, list, list2, view, (PAGNativeAdInteractionListener) pAGNativeAdInteractionCallback);
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void registerViewForInteraction(@NonNull ViewGroup viewGroup, @NonNull List<View> list, @Nullable List<View> list2, @Nullable View view, PAGNativeAdInteractionListener pAGNativeAdInteractionListener) {
        if (viewGroup == null) {
            YoT.m57490Sg("container can't been null");
            return;
        }
        if (list == null) {
            YoT.m57490Sg("clickView can't been null");
        } else if (list.size() <= 0) {
            YoT.m57490Sg("clickViews size must been more than 1");
        } else {
            YFl(viewGroup, null, list, list2, view, new DSW(pAGNativeAdInteractionListener));
        }
    }

    @Override // com.bytedance.sdk.openadsdk.api.nativeAd.PAGNativeAd
    public void showPrivacyActivity() {
    }

    @Override // com.bytedance.sdk.openadsdk.api.PAGClientBidding
    public void win(Double d3) {
        if (this.qsH) {
            return;
        }
        dXO.YFl(this.f65297Sg, d3);
        this.qsH = true;
    }
}
