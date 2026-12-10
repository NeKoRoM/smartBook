package com.mbridge.msdk.video.dynview.p332j;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.json.C14170v8;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBHeatLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBCusRoundImageView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBRotationView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeImageView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.same.p256c.C16404b;
import com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c;
import com.mbridge.msdk.foundation.same.p259f.C16416a;
import com.mbridge.msdk.foundation.same.report.p270d.C16453a;
import com.mbridge.msdk.foundation.same.report.p270d.C16458e;
import com.mbridge.msdk.foundation.tools.C16485ab;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16500aq;
import com.mbridge.msdk.foundation.tools.C16518p;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.ordercamp.p333a.C17290a;
import com.mbridge.msdk.video.dynview.p320b.C17250a;
import com.mbridge.msdk.video.dynview.p321c.EnumC17253a;
import com.mbridge.msdk.video.dynview.p322d.InterfaceC17254a;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17257c;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17258d;
import com.mbridge.msdk.video.dynview.p323e.InterfaceC17259e;
import com.mbridge.msdk.video.dynview.p326g.C17266a;
import com.mbridge.msdk.video.dynview.p327h.C17268b;
import com.mbridge.msdk.video.dynview.p328i.C17269a;
import com.mbridge.msdk.video.dynview.p328i.p329a.C17270a;
import com.mbridge.msdk.video.dynview.p328i.p331c.C17273b;
import com.mbridge.msdk.video.dynview.p328i.p331c.InterfaceC17272a;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.video.module.p336b.C17382a;
import com.mbridge.msdk.videocommon.view.RoundImageView;
import com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.j.a */
/* JADX INFO: loaded from: classes8.dex */
public final class C17274a {

    /* JADX INFO: renamed from: j */
    private static boolean f126140j;

    /* JADX INFO: renamed from: b */
    private C17273b f126142b;

    /* JADX INFO: renamed from: c */
    private Map<String, Bitmap> f126143c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f126144d;

    /* JADX INFO: renamed from: e */
    private String f126145e = "#FFFFFFFF";

    /* JADX INFO: renamed from: f */
    private String f126146f = "#60000000";

    /* JADX INFO: renamed from: g */
    private String f126147g = "#FF5F5F5F";

    /* JADX INFO: renamed from: h */
    private String f126148h = "#90ECECEC";

    /* JADX INFO: renamed from: i */
    private volatile long f126149i = 0;

    /* JADX INFO: renamed from: k */
    private InterfaceC17272a f126150k = null;

    /* JADX INFO: renamed from: l */
    private boolean f126151l = false;

    /* JADX INFO: renamed from: m */
    private int f126152m = 0;

    /* JADX INFO: renamed from: a */
    public InterfaceC17254a f126141a = new InterfaceC17254a() { // from class: com.mbridge.msdk.video.dynview.j.a.1
        @Override // com.mbridge.msdk.video.dynview.p322d.InterfaceC17254a
        /* JADX INFO: renamed from: a */
        public final void mo115169a() {
            if (!C17274a.this.f126151l || C17274a.this.f126142b == null) {
                return;
            }
            C17274a.this.f126142b.m115233a(C17274a.this.f126152m * 1000, C17274a.this.f126150k);
            C17274a.this.f126151l = false;
        }

        @Override // com.mbridge.msdk.video.dynview.p322d.InterfaceC17254a
        /* JADX INFO: renamed from: b */
        public final void mo115170b() {
            if (C17274a.this.f126142b != null) {
                C17274a.this.f126142b.m115235b();
                C17274a.this.f126151l = true;
            }
        }

        @Override // com.mbridge.msdk.video.dynview.p322d.InterfaceC17254a
        /* JADX INFO: renamed from: c */
        public final void mo115171c() {
            if (C17274a.this.f126142b != null) {
                C17274a.this.f126142b.m115235b();
                C17274a.this.f126151l = true;
            }
        }
    };

    /* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.j.a$9, reason: invalid class name */
    /* JADX INFO: loaded from: classes14.dex */
    final class AnonymousClass9 implements InterfaceC16405c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f126182a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ImageView f126183b;

        AnonymousClass9(int i3, ImageView imageView) {
            this.f126182a = i3;
            this.f126183b = imageView;
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onFailedLoad(String str, String str2) {
            try {
                int iM113181a = C16526x.m113181a(this.f126183b.getContext(), "mbridge_icon_play_bg", "drawable");
                this.f126183b.setBackgroundColor(Color.parseColor(C17274a.this.f126147g));
                this.f126183b.setImageResource(iM113181a);
                this.f126183b.setScaleType(ImageView.ScaleType.CENTER);
            } catch (Exception e3) {
                C16489af.m112964a("DataEnergizeWrapper", e3.getMessage());
            }
        }

        @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
        public final void onSuccessLoad(final Bitmap bitmap, String str) {
            if (bitmap == null || bitmap.isRecycled()) {
                int iM113181a = C16526x.m113181a(this.f126183b.getContext(), "mbridge_icon_play_bg", "drawable");
                this.f126183b.setBackgroundColor(Color.parseColor(C17274a.this.f126147g));
                this.f126183b.setImageResource(iM113181a);
                this.f126183b.setScaleType(ImageView.ScaleType.CENTER);
                return;
            }
            int i3 = this.f126182a;
            if (i3 != 501 && i3 != 802) {
                this.f126183b.setImageBitmap(bitmap);
            } else {
                C16416a.m112552a().execute(new Runnable() { // from class: com.mbridge.msdk.video.dynview.j.a.9.1
                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            final Bitmap bitmapM113151a = C16518p.m113151a(bitmap, 10);
                            AnonymousClass9.this.f126183b.post(new Runnable() { // from class: com.mbridge.msdk.video.dynview.j.a.9.1.1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    AnonymousClass9.this.f126183b.setImageBitmap(bitmapM113151a);
                                }
                            });
                        } catch (Exception e3) {
                            C16489af.m112967b("DataEnergizeWrapper", e3.getMessage());
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private int m115238a(boolean z2, String str) {
        try {
            if (!z2) {
                return C16526x.m113181a(C16315c.m112030m().m111984c(), str, "id");
            }
            if (TextUtils.isEmpty(str)) {
                return -1;
            }
            return str.hashCode();
        } catch (Exception e3) {
            C16489af.m112967b("DataEnergizeWrapper", e3.getMessage());
            return -1;
        }
    }

    /* JADX INFO: renamed from: a */
    private Bitmap m115240a() {
        Bitmap bitmapCreateBitmap = null;
        try {
            bitmapCreateBitmap = Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_4444);
            bitmapCreateBitmap.eraseColor(Color.parseColor(this.f126148h));
            return bitmapCreateBitmap;
        } catch (Exception e3) {
            if (!MBridgeConstans.DEBUG) {
                return bitmapCreateBitmap;
            }
            e3.printStackTrace();
            return bitmapCreateBitmap;
        }
    }

    /* JADX INFO: renamed from: a */
    private void m115241a(ImageView imageView, String str, int i3) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        C16404b.m112516a(imageView.getContext()).m112518a(str, new AnonymousClass9(i3, imageView));
    }

    /* JADX INFO: renamed from: a */
    private void m115242a(C17252c c17252c, View view) {
        C17266a.a aVarM115185a = C17266a.m115185a();
        aVarM115185a.m115198a(c17252c.m115121e()).mo115200a(true);
        if (c17252c.m115121e() != 2 || c17252c.m115120d() > c17252c.m115119c()) {
            aVarM115185a.m115197a(c17252c.m115120d()).mo115202b(c17252c.m115119c());
        } else {
            aVarM115185a.m115197a(c17252c.m115119c()).mo115202b(c17252c.m115120d());
        }
        if (view.getBackground() == null) {
            view.setBackground(aVarM115185a.m115201a());
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115243a(C17274a c17274a, C17252c c17252c, View view) {
        Map<String, Bitmap> map = c17274a.f126143c;
        if (map == null || map.size() <= 1) {
            return;
        }
        new C17268b();
        Map<String, Bitmap> map2 = c17274a.f126143c;
        if (view != null) {
            C17270a.m115222a().m115224a(map2, c17252c, view);
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115244a(C17274a c17274a, Map map) {
        if (map != null) {
            try {
                if (map.containsKey("order_view_callback") && (map.get("order_view_callback") instanceof InterfaceC17257c)) {
                    ((InterfaceC17257c) map.get("order_view_callback")).mo115174a();
                    c17274a.m115251b();
                }
            } catch (Exception e3) {
                C16489af.m112967b("DataEnergizeWrapper", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m115245a(C17274a c17274a, Map map, List list, int i3) {
        if (map == null || list == null || list.size() <= 1) {
            return;
        }
        if (!map.containsKey("choice_one_callback") || !(map.get("choice_one_callback") instanceof InterfaceC17258d)) {
            if (map.containsKey("order_view_callback") && (map.get("order_view_callback") instanceof InterfaceC17257c)) {
                InterfaceC17257c interfaceC17257c = (InterfaceC17257c) map.get("order_view_callback");
                if (interfaceC17257c != null) {
                    interfaceC17257c.mo115175a((CampaignEx) list.get(i3), i3);
                }
                c17274a.m115251b();
                return;
            }
            return;
        }
        InterfaceC17258d interfaceC17258d = (InterfaceC17258d) map.get("choice_one_callback");
        if (interfaceC17258d != null) {
            interfaceC17258d.itemClick((CampaignEx) list.get(i3));
            try {
                CampaignEx campaignEx = (CampaignEx) list.get(i3);
                C16458e c16458e = new C16458e();
                c16458e.m112758a("click", "0");
                c16458e.m112758a("time", Long.valueOf(c17274a.f126149i));
                c16458e.m112758a("choose_cid", campaignEx.getId());
                c16458e.m112758a(C14170v8.h.f104147L, Integer.valueOf(i3));
                c16458e.m112758a("type", "choseFromTwoSelect");
                C17382a.m115501a("2000103", campaignEx, c16458e);
            } catch (Exception e3) {
                if (MBridgeConstans.DEBUG) {
                    e3.printStackTrace();
                }
            }
        }
        c17274a.m115251b();
    }

    /* JADX INFO: renamed from: a */
    private void m115246a(String str, ImageView imageView) {
        if (TextUtils.isEmpty(str) || imageView == null) {
            return;
        }
        m115241a(imageView, str, -1);
    }

    /* JADX INFO: renamed from: a */
    private void m115247a(final String str, final ImageView imageView, final C17252c c17252c, final View view) {
        C16404b.m112516a(imageView.getContext()).m112518a(str, new InterfaceC16405c() { // from class: com.mbridge.msdk.video.dynview.j.a.10
            @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
            public final void onFailedLoad(String str2, String str3) {
            }

            @Override // com.mbridge.msdk.foundation.same.p256c.InterfaceC16405c
            public final void onSuccessLoad(Bitmap bitmap, String str2) {
                ImageView imageView2;
                if (bitmap == null || bitmap.isRecycled() || (imageView2 = imageView) == null) {
                    return;
                }
                imageView2.setImageBitmap(bitmap);
                if (C17274a.this.f126143c != null) {
                    C17274a.this.f126143c.put(SameMD5.getMD5(str), bitmap);
                    C17274a.m115243a(C17274a.this, c17252c, view);
                }
            }
        });
        try {
            Bitmap bitmapM115240a = m115240a();
            if (bitmapM115240a == null || bitmapM115240a.isRecycled()) {
                return;
            }
            m115242a(c17252c, view);
        } catch (Exception e3) {
            C16489af.m112967b("DataEnergizeWrapper", e3.getMessage());
        }
    }

    /* JADX INFO: renamed from: b */
    private void m115251b() {
        C17270a.m115222a().m115225b();
        C17273b c17273b = this.f126142b;
        if (c17273b != null) {
            c17273b.m115235b();
            this.f126142b = null;
        }
        C17250a.m115112a().f126041a = null;
        if (this.f126141a != null) {
            this.f126141a = null;
        }
        Map<String, Bitmap> map = this.f126143c;
        if (map != null) {
            if (map.entrySet() != null) {
                try {
                    Iterator<Map.Entry<String, Bitmap>> it = this.f126143c.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry<String, Bitmap> next = it.next();
                        if (next != null && next.getValue() != null && !next.getValue().isRecycled()) {
                            next.getValue().recycle();
                        }
                        it.remove();
                    }
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
            this.f126143c.clear();
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m115252b(C17274a c17274a, Map map) {
        if (map != null) {
            try {
                if (map.containsKey("choice_one_callback") && (map.get("choice_one_callback") instanceof InterfaceC17258d)) {
                    ((InterfaceC17258d) map.get("choice_one_callback")).countDownClick();
                    c17274a.m115251b();
                }
            } catch (Exception e3) {
                C16489af.m112967b("DataEnergizeWrapper", e3.getMessage());
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115260a(C17252c c17252c, View view, InterfaceC17259e interfaceC17259e) {
        if (interfaceC17259e == null) {
            return;
        }
        if (c17252c == null) {
            interfaceC17259e.mo115177a(EnumC17253a.NOT_FOUND_VIEWOPTION);
            return;
        }
        try {
            ImageView imageView = (ImageView) view.findViewById(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_iv_adbanner_bg", "id"));
            if (imageView != null) {
                imageView.setBackgroundColor(Color.parseColor(this.f126148h));
            }
            ImageView imageView2 = (ImageView) view.findViewById(C16526x.m113181a(C16315c.m112030m().m111984c(), "mbridge_iv_adbanner", "id"));
            if (imageView2 != null) {
                imageView2.setBackgroundColor(Color.parseColor(this.f126148h));
            }
            interfaceC17259e.mo115176a(view, new ArrayList());
        } catch (Exception e3) {
            C16489af.m112964a("DataEnergizeWrapper", e3.getMessage());
            interfaceC17259e.mo115177a(EnumC17253a.NOT_FOUND_VIEWOPTION);
        }
    }

    /* JADX WARN: Code duplicated, block: B:51:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:71:0x027b  */
    /* JADX INFO: renamed from: a */
    public final void m115261a(C17252c c17252c, View view, final Map map, InterfaceC17259e interfaceC17259e) {
        CampaignEx campaignEx;
        final CampaignEx campaignEx2;
        RoundImageView roundImageView;
        RoundImageView roundImageView2;
        ImageView imageView;
        ImageView imageView2;
        int i3;
        int i4;
        if (this.f126143c == null) {
            this.f126143c = new HashMap();
        }
        final List<CampaignEx> listM115123g = c17252c.m115123g();
        if (view == null) {
            interfaceC17259e.mo115177a(EnumC17253a.NOT_FOUND_ROOTVIEW);
            return;
        }
        Context context = view.getContext();
        if (context == null) {
            interfaceC17259e.mo115177a(EnumC17253a.NOT_FOUND_CONTEXT);
            return;
        }
        if (listM115123g == null || listM115123g.size() <= 1) {
            campaignEx = null;
            campaignEx2 = null;
        } else {
            CampaignEx campaignEx3 = listM115123g.get(0);
            campaignEx3.setShowIndex(C16453a.f123346a);
            campaignEx = listM115123g.get(1);
            campaignEx.setShowIndex(C16453a.f123347b);
            campaignEx2 = campaignEx3;
        }
        if (campaignEx2 == null && interfaceC17259e != null) {
            interfaceC17259e.mo115177a(EnumC17253a.CAMPAIGNEX_IS_NULL);
            return;
        }
        if (campaignEx == null && interfaceC17259e != null) {
            interfaceC17259e.mo115177a(EnumC17253a.CAMPAIGNEX_IS_NULL);
            return;
        }
        if (map != null && map.containsKey("is_dy_success")) {
            f126140j = ((Boolean) map.get("is_dy_success")).booleanValue();
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(m115238a(f126140j, "mbridge_top_item_rl"));
        MBridgeImageView mBridgeImageView = (MBridgeImageView) view.findViewById(m115238a(f126140j, "mbridge_top_iv"));
        MBRotationView mBRotationView = (MBRotationView) view.findViewById(m115238a(f126140j, "mbridge_top_ration"));
        TextView textView = (TextView) view.findViewById(m115238a(f126140j, "mbridge_top_title_tv"));
        RelativeLayout relativeLayout2 = (RelativeLayout) view.findViewById(m115238a(f126140j, "mbridge_bottom_item_rl"));
        MBRotationView mBRotationView2 = (MBRotationView) view.findViewById(m115238a(f126140j, "mbridge_bottom_ration"));
        MBridgeImageView mBridgeImageView2 = (MBridgeImageView) view.findViewById(m115238a(f126140j, "mbridge_bottom_iv"));
        boolean z2 = f126140j;
        if (z2) {
            imageView = (MBCusRoundImageView) view.findViewById(m115238a(z2, "mbridge_top_icon_iv"));
            imageView2 = (MBCusRoundImageView) view.findViewById(m115238a(f126140j, "mbridge_bottom_icon_iv"));
            roundImageView2 = null;
            roundImageView = null;
        } else {
            RoundImageView roundImageView3 = (RoundImageView) view.findViewById(m115238a(z2, "mbridge_top_icon_iv"));
            roundImageView = (RoundImageView) view.findViewById(m115238a(f126140j, "mbridge_bottom_icon_iv"));
            roundImageView2 = roundImageView3;
            imageView = null;
            imageView2 = null;
        }
        CampaignEx campaignEx4 = campaignEx;
        TextView textView2 = (TextView) view.findViewById(m115238a(f126140j, "mbridge_bottom_title_tv"));
        ImageView imageView3 = (ImageView) view.findViewById(m115238a(f126140j, "mbridge_reward_choice_one_like_iv"));
        if (relativeLayout != null) {
            relativeLayout.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.dynview.j.a.4
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                protected final void onNoDoubleClick(View view2) {
                    if (C17274a.this.f126144d) {
                        return;
                    }
                    C17274a.this.f126144d = true;
                    C17274a.m115245a(C17274a.this, map, listM115123g, 0);
                }
            });
        }
        if (mBridgeImageView != null) {
            mBridgeImageView.setCustomBorder(20, 20, 0, 0, 10, -16777216);
            m115247a(campaignEx2.getImageUrl(), mBridgeImageView, c17252c, view);
            if (mBRotationView != null) {
                if (!campaignEx2.getCanStart2C1Anim()) {
                    imageView3 = imageView3;
                    i3 = 0;
                    mBRotationView.setWidthRatio(1.0f);
                    mBRotationView.setHeightRatio(1.0f);
                    mBRotationView.setAutoscroll(false);
                } else if (TextUtils.isEmpty(campaignEx2.getIconUrl())) {
                    imageView3 = imageView3;
                    mBRotationView.setWidthRatio(1.0f);
                    mBRotationView.setHeightRatio(1.0f);
                    i3 = 0;
                    mBRotationView.setAutoscroll(false);
                } else {
                    ImageView imageView4 = new ImageView(c17252c.m115117a());
                    imageView4.setLayoutParams(new FrameLayout.LayoutParams(-1, C16494ak.m113019a(c17252c.m115117a(), 200.0f)));
                    imageView4.setScaleType(ImageView.ScaleType.CENTER_CROP);
                    mBRotationView.addView(imageView4);
                    m115246a(campaignEx2.getIconUrl(), imageView4);
                    mBRotationView.setWidthRatio(0.45f);
                    mBRotationView.setHeightRatio(0.9f);
                    mBRotationView.setAutoscroll(true);
                }
            }
            i3 = 0;
        } else {
            i3 = 0;
        }
        if (roundImageView2 != null) {
            roundImageView2.setType(i3);
            m115246a(campaignEx2.getIconUrl(), roundImageView2);
        }
        if (imageView != null) {
            m115246a(campaignEx2.getIconUrl(), imageView);
        }
        if (textView != null) {
            if (TextUtils.isEmpty(campaignEx2.getAppName())) {
                textView.setVisibility(8);
            } else {
                textView.setText(campaignEx2.getAppName());
            }
        }
        if (relativeLayout2 != null) {
            relativeLayout2.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.dynview.j.a.5
                @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                protected final void onNoDoubleClick(View view2) {
                    if (C17274a.this.f126144d) {
                        return;
                    }
                    C17274a.this.f126144d = true;
                    C17274a.m115245a(C17274a.this, map, listM115123g, 1);
                }
            });
        }
        if (mBridgeImageView2 != null) {
            mBridgeImageView2.setCustomBorder(20, 20, 0, 0, 10, -16777216);
            m115247a(campaignEx4.getImageUrl(), mBridgeImageView2, c17252c, view);
            if (mBRotationView2 == null) {
                i4 = 0;
            } else if (!campaignEx4.getCanStart2C1Anim()) {
                i4 = 0;
                mBRotationView2.setWidthRatio(1.0f);
                mBRotationView2.setHeightRatio(1.0f);
                mBRotationView2.setAutoscroll(false);
            } else if (TextUtils.isEmpty(campaignEx4.getIconUrl())) {
                mBRotationView2.setWidthRatio(1.0f);
                mBRotationView2.setHeightRatio(1.0f);
                i4 = 0;
                mBRotationView2.setAutoscroll(false);
            } else {
                ImageView imageView5 = new ImageView(c17252c.m115117a());
                imageView5.setLayoutParams(new FrameLayout.LayoutParams(-1, C16494ak.m113019a(c17252c.m115117a(), 200.0f)));
                imageView5.setScaleType(ImageView.ScaleType.CENTER_CROP);
                mBRotationView2.addView(imageView5);
                m115246a(campaignEx4.getIconUrl(), imageView5);
                mBRotationView2.setWidthRatio(0.45f);
                mBRotationView2.setHeightRatio(0.9f);
                mBRotationView2.setAutoscroll(true);
                i4 = 0;
            }
        } else {
            i4 = 0;
        }
        if (roundImageView != null) {
            RoundImageView roundImageView4 = roundImageView;
            roundImageView4.setType(i4);
            m115246a(campaignEx4.getIconUrl(), roundImageView4);
        }
        if (imageView2 != null) {
            m115246a(campaignEx4.getIconUrl(), imageView2);
        }
        if (textView2 != null) {
            textView2.setText(campaignEx4.getAppName());
        }
        String cMPTEntryUrl = campaignEx2.getCMPTEntryUrl();
        c17252c.m115121e();
        String strM113098a = C16500aq.m113098a(cMPTEntryUrl, "cltp");
        final String strM113098a2 = C16500aq.m113098a(cMPTEntryUrl, "xt");
        long j3 = !TextUtils.isEmpty(strM113098a) ? Long.parseLong(strM113098a) : 0L;
        if (j3 != 0) {
            if (map != null && map.containsKey("is_dy_success")) {
                f126140j = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            final TextView textView3 = (TextView) view.findViewById(m115238a(f126140j, "mbridge_choice_one_countdown_tv"));
            if (textView3 != null) {
                textView3.setTextSize(11.0f);
                textView3.setTextColor(Color.parseColor(this.f126145e));
                String str = this.f126146f;
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(Color.parseColor(str));
                gradientDrawable.setCornerRadius(C16494ak.m113019a(textView3.getContext(), 12));
                gradientDrawable.setStroke(C16494ak.m113019a(textView3.getContext(), 1), Color.parseColor(str));
                textView3.setBackground(gradientDrawable);
                textView3.setVisibility(0);
                textView3.setOnClickListener(new AbstractViewOnClickListenerC17534a() { // from class: com.mbridge.msdk.video.dynview.j.a.11
                    @Override // com.mbridge.msdk.widget.AbstractViewOnClickListenerC17534a
                    protected final void onNoDoubleClick(View view2) {
                        if (C17274a.this.f126144d) {
                            return;
                        }
                        C17274a.this.f126144d = true;
                        campaignEx2.setShowType(C16453a.f123349d);
                        C17274a.m115252b(C17274a.this, map);
                    }
                });
                final CampaignEx campaignEx5 = campaignEx2;
                this.f126150k = new InterfaceC17272a() { // from class: com.mbridge.msdk.video.dynview.j.a.2
                    @Override // com.mbridge.msdk.video.dynview.p328i.p331c.InterfaceC17272a
                    /* JADX INFO: renamed from: a */
                    public final void mo115227a() {
                        campaignEx5.setShowType(C16453a.f123348c);
                        C17274a.m115252b(C17274a.this, map);
                    }

                    @Override // com.mbridge.msdk.video.dynview.p328i.p331c.InterfaceC17272a
                    /* JADX INFO: renamed from: a */
                    public final void mo115228a(long j4) {
                        String str2;
                        C17274a.this.f126152m = (int) (j4 / 1000);
                        long j5 = C17274a.this.f126152m;
                        String strM112929t = C16485ab.m112929t(textView3.getContext());
                        if (strM112929t.startsWith("zh")) {
                            if (strM112929t.contains("TW") || strM112929t.contains("HK")) {
                                str2 = j5 + " 秒後自動播放";
                            } else {
                                str2 = j5 + " 秒后自动播放";
                            }
                        } else if (strM112929t.startsWith("ja")) {
                            str2 = j5 + " 秒後自動的に再生 ";
                        } else if (strM112929t.startsWith(DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR)) {
                            str2 = "Automatische Wiedergabe nach " + j5 + " Sekunden";
                        } else if (strM112929t.startsWith("ko")) {
                            str2 = j5 + " 초 후 자동 재생 ";
                        } else if (strM112929t.startsWith("fr")) {
                            str2 = "Lecture de vidéo dans " + j5 + " secondes";
                        } else if (strM112929t.startsWith("ar")) {
                            str2 = " ثوان" + j5 + "لعب تلقائيا بعد ";
                        } else if (strM112929t.startsWith("ru")) {
                            str2 = "Автовоспроизведение через " + j5 + " секунд";
                        } else {
                            str2 = "Auto play after " + j5 + " s";
                        }
                        textView3.setText(str2);
                        C17274a.this.f126149i++;
                        if (TextUtils.isEmpty(strM113098a2) || !strM113098a2.equals("1")) {
                            return;
                        }
                        C16458e c16458e = new C16458e();
                        c16458e.m112758a("type", "choseFromTwoHeartbeat");
                        c16458e.m112758a("xtSecond", "countTimeForReport");
                        c16458e.m112758a("autoPlayCountDownTime", "mLeftOverCountTime");
                        C17382a.m115501a("2000103", campaignEx5, c16458e);
                    }
                };
                C17273b c17273bM115231a = new C17273b().m115234b(j3 * 1000).m115230a(1000L).m115231a(this.f126150k);
                this.f126142b = c17273bM115231a;
                c17273bM115231a.m115232a();
            }
            ImageView imageView6 = (ImageView) view.findViewById(m115238a(f126140j, "mbridge_iv_link"));
            if (campaignEx2.getAdchoice() != null) {
                campaignEx2.getAdchoice().m112242b("");
            }
            C16494ak.m113033a(4, imageView6, campaignEx2, C16315c.m112030m().m111984c(), false, new InterfaceC16318a() { // from class: com.mbridge.msdk.video.dynview.j.a.3
                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void close() {
                    if (!C17274a.this.f126151l || C17274a.this.f126142b == null) {
                        return;
                    }
                    C17274a.this.f126142b.m115233a(C17274a.this.f126152m * 1000, C17274a.this.f126150k);
                    C17274a.this.f126151l = false;
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void showed() {
                    if (C17274a.this.f126142b != null) {
                        C17274a.this.f126142b.m115235b();
                        C17274a.this.f126151l = true;
                    }
                }

                @Override // com.mbridge.msdk.foundation.p250d.InterfaceC16318a
                public final void summit(String str2) {
                    if (!C17274a.this.f126151l || C17274a.this.f126142b == null) {
                        return;
                    }
                    C17274a.this.f126142b.m115233a(C17274a.this.f126152m * 1000, C17274a.this.f126150k);
                    C17274a.this.f126151l = false;
                }
            });
        } else {
            imageView3 = imageView3;
        }
        if (imageView3 != null) {
            if (c17252c.m115121e() == 1) {
                imageView3.setImageResource(C16526x.m113181a(context.getApplicationContext(), C17269a.m115218a(context, 1), "drawable"));
            } else {
                imageView3.setImageResource(C16526x.m113181a(context.getApplicationContext(), C17269a.m115218a(context, 2), "drawable"));
            }
        }
        if (interfaceC17259e != null) {
            interfaceC17259e.mo115176a(view, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m115262b(C17252c c17252c, View view, Map map, InterfaceC17259e interfaceC17259e) {
        if (interfaceC17259e == null) {
            return;
        }
        if (c17252c == null) {
            interfaceC17259e.mo115177a(EnumC17253a.NOT_FOUND_VIEWOPTION);
            return;
        }
        if (map != null && map.containsKey("is_dy_success")) {
            f126140j = ((Boolean) map.get("is_dy_success")).booleanValue();
        }
        boolean z2 = f126140j;
        LinearLayout linearLayout = z2 ? (LinearLayout) view.findViewById(m115238a(z2, "mbridge_reward_heat_mllv")) : null;
        ImageView imageView = (ImageView) view.findViewById(m115238a(f126140j, "mbridge_reward_icon_riv"));
        TextView textView = (TextView) view.findViewById(m115238a(f126140j, "mbridge_reward_title_tv"));
        LinearLayout linearLayout2 = (LinearLayout) view.findViewById(m115238a(f126140j, "mbridge_reward_stars_mllv"));
        TextView textView2 = (TextView) view.findViewById(m115238a(f126140j, "mbridge_reward_click_tv"));
        ImageView imageView2 = (ImageView) view.findViewById(m115238a(f126140j, "mbridge_videoview_bg"));
        TextView textView3 = (TextView) view.findViewById(m115238a(f126140j, "mbridge_reward_desc_tv"));
        View view2 = (RelativeLayout) view.findViewById(m115238a(f126140j, "mbridge_reward_bottom_layout"));
        List<View> arrayList = new ArrayList<>();
        List<CampaignEx> listM115123g = c17252c.m115123g();
        if (listM115123g == null || listM115123g.size() <= 0) {
            interfaceC17259e.mo115177a(EnumC17253a.CAMPAIGNEX_IS_NULL);
            return;
        }
        CampaignEx campaignEx = listM115123g.get(0);
        if (campaignEx == null) {
            interfaceC17259e.mo115177a(EnumC17253a.CAMPAIGNEX_IS_NULL);
            return;
        }
        if (imageView != null) {
            if (!f126140j) {
                ((RoundImageView) imageView).setBorderRadius(10);
            } else if (imageView instanceof MBCusRoundImageView) {
                ((MBCusRoundImageView) imageView).setCustomBorder(30, 30, 30, 30, 10, -1);
            }
            m115246a(campaignEx.getIconUrl(), imageView);
        }
        if (textView != null) {
            textView.setText(campaignEx.getAppName());
        }
        if (textView3 != null) {
            textView3.setText(campaignEx.getAppDesc());
        }
        if (linearLayout2 != null) {
            double rating = campaignEx.getRating();
            if (rating <= 0.0d) {
                rating = 5.0d;
            }
            if (f126140j) {
                if (linearLayout2 instanceof MBStarLevelLayoutView) {
                    MBStarLevelLayoutView mBStarLevelLayoutView = (MBStarLevelLayoutView) linearLayout2;
                    mBStarLevelLayoutView.setRating((int) rating);
                    mBStarLevelLayoutView.setOrientation(0);
                }
                if (linearLayout instanceof MBHeatLevelLayoutView) {
                    ((MBHeatLevelLayoutView) linearLayout).setHeatCount(campaignEx.getNumberRating());
                }
            } else {
                ((MBridgeLevelLayoutView) linearLayout2).setRatingAndUser(rating, campaignEx.getNumberRating());
            }
        }
        if (textView2 != null) {
            textView2.setText(campaignEx.getAdCall());
        }
        int iM115125i = c17252c.m115125i();
        if (iM115125i == 102 || iM115125i == 202 || iM115125i == 302) {
            if (textView2 != null) {
                arrayList.add(textView2);
            }
        } else if (iM115125i == 802) {
            if (imageView != null) {
                arrayList.add(imageView);
            }
            if (textView2 != null) {
                arrayList.add(textView2);
            }
            m115241a(imageView2, campaignEx.getImageUrl(), iM115125i);
        } else if (iM115125i != 902) {
            if (iM115125i != 904) {
                if (iM115125i == 5002010) {
                    if (c17252c.m115127k() && view2 != null && view2.getVisibility() == 0) {
                        arrayList.add(view2);
                    } else {
                        if (imageView != null) {
                            arrayList.add(imageView);
                        }
                        if (textView2 != null) {
                            arrayList.add(textView2);
                        }
                    }
                }
            } else if (c17252c.m115127k()) {
                arrayList.add(view);
            }
        } else if (TextUtils.isEmpty(c17252c.m115131o()) || !c17252c.m115131o().equals("dsp") || !TextUtils.isEmpty(campaignEx.getClickURL())) {
            arrayList.add(view);
        }
        interfaceC17259e.mo115176a(view, arrayList);
    }

    /* JADX INFO: renamed from: c */
    public final void m115263c(C17252c c17252c, View view, final Map map, InterfaceC17259e interfaceC17259e) {
        try {
            if (this.f126143c == null) {
                this.f126143c = new HashMap();
            }
            final List<CampaignEx> listM115123g = c17252c.m115123g();
            if (view.getContext() == null) {
                interfaceC17259e.mo115177a(EnumC17253a.NOT_FOUND_CONTEXT);
                return;
            }
            if (map != null && map.containsKey("is_dy_success")) {
                f126140j = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            for (CampaignEx campaignEx : listM115123g) {
                if (campaignEx != null) {
                    campaignEx.setECTemplateRenderSucc(f126140j);
                }
            }
            ListView listView = (ListView) view.findViewById(m115238a(f126140j, "mbridge_order_view_lv"));
            GridView gridView = (GridView) view.findViewById(m115238a(f126140j, "mbridge_order_view_h_lv"));
            ImageView imageView = (ImageView) view.findViewById(m115238a(f126140j, "mbridge_order_view_iv_close"));
            C17290a c17290a = new C17290a(listM115123g);
            if (c17252c.m115121e() == 1) {
                if (listView != null) {
                    try {
                        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) listView.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = -1;
                            float fM115119c = (c17252c.m115119c() - C16494ak.m113019a(C16315c.m112030m().m111984c(), 720.0f)) / 2.0f;
                            int iM113019a = C16494ak.m113019a(C16315c.m112030m().m111984c(), 10.0f);
                            int i3 = (int) fM115119c;
                            layoutParams.setMargins(iM113019a, i3, iM113019a, i3);
                            listView.setLayoutParams(layoutParams);
                        }
                    } catch (Exception e3) {
                        C16489af.m112967b("DataEnergizeWrapper", e3.getMessage());
                    }
                    listView.setAdapter((ListAdapter) c17290a);
                    listView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mbridge.msdk.video.dynview.j.a.6
                        @Override // android.widget.AdapterView.OnItemClickListener
                        public final void onItemClick(AdapterView<?> adapterView, View view2, int i4, long j3) {
                            C17274a.m115245a(C17274a.this, map, listM115123g, i4);
                        }
                    });
                }
            } else if (gridView != null) {
                int iM115120d = (int) c17252c.m115120d();
                int size = iM115120d / listM115123g.size();
                int i4 = size / 9;
                int i5 = i4 / 2;
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) gridView.getLayoutParams();
                layoutParams2.width = iM115120d - (i4 * 2);
                gridView.setLayoutParams(layoutParams2);
                gridView.setColumnWidth((size - i4) - (i5 / 2));
                gridView.setHorizontalSpacing(i5);
                gridView.setStretchMode(0);
                gridView.setNumColumns(listM115123g.size());
                gridView.setAdapter((ListAdapter) c17290a);
                gridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mbridge.msdk.video.dynview.j.a.7
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public final void onItemClick(AdapterView<?> adapterView, View view2, int i6, long j3) {
                        C17274a.m115245a(C17274a.this, map, listM115123g, i6);
                    }
                });
            }
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.video.dynview.j.a.8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        C17274a.m115244a(C17274a.this, map);
                    }
                });
            }
            if (interfaceC17259e != null) {
                interfaceC17259e.mo115176a(view, null);
            }
        } catch (Exception unused) {
            if (interfaceC17259e != null) {
                interfaceC17259e.mo115177a(EnumC17253a.NOT_FOUND_VIEWOPTION);
            }
        }
    }
}
