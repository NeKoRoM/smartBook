package com.mbridge.msdk.foundation.p250d.p251a;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.mbridge.msdk.click.C16191c;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p250d.C16320b;
import com.mbridge.msdk.foundation.p250d.InterfaceC16318a;
import com.mbridge.msdk.foundation.tools.C16489af;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.p229c.C16173b;
import com.mbridge.msdk.p229c.C16180g;
import com.mbridge.msdk.p229c.C16181h;
import com.mbridge.msdk.p229c.C16182i;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.mbridge.msdk.widget.FeedBackButton;
import com.mbridge.msdk.widget.FeedbackRadioGroup;
import com.mbridge.msdk.widget.dialog.InterfaceC17541a;
import com.mbridge.msdk.widget.dialog.MBFeedBackDialog;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.d.a.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C16319a {

    /* JADX INFO: renamed from: a */
    private static int f122782a = -1;

    /* JADX INFO: renamed from: b */
    private static String f122783b;

    /* JADX INFO: renamed from: d */
    private String f122787d;

    /* JADX INFO: renamed from: e */
    private CampaignEx f122788e;

    /* JADX INFO: renamed from: g */
    private FeedBackButton f122790g;

    /* JADX INFO: renamed from: h */
    private String f122791h;

    /* JADX INFO: renamed from: k */
    private String f122794k;

    /* JADX INFO: renamed from: l */
    private MBFeedBackDialog f122795l;

    /* JADX INFO: renamed from: m */
    private Dialog f122796m;

    /* JADX INFO: renamed from: n */
    private JSONArray f122797n;

    /* JADX INFO: renamed from: s */
    private int f122802s;

    /* JADX INFO: renamed from: t */
    private List<a> f122803t;

    /* JADX INFO: renamed from: w */
    private int f122806w;

    /* JADX INFO: renamed from: c */
    private float f122786c = 1.0f;

    /* JADX INFO: renamed from: f */
    private String f122789f = "";

    /* JADX INFO: renamed from: i */
    private float f122792i = -1.0f;

    /* JADX INFO: renamed from: j */
    private int f122793j = -1;

    /* JADX INFO: renamed from: o */
    private int f122798o = -1;

    /* JADX INFO: renamed from: p */
    private int f122799p = -1;

    /* JADX INFO: renamed from: q */
    private int f122800q = -1;

    /* JADX INFO: renamed from: r */
    private int f122801r = -1;

    /* JADX INFO: renamed from: u */
    private int f122804u = C16494ak.m113019a(C16315c.m112030m().m111984c(), 20.0f);

    /* JADX INFO: renamed from: v */
    private String f122805v = "";

    /* JADX INFO: renamed from: x */
    private InterfaceC17541a f122807x = new InterfaceC17541a() { // from class: com.mbridge.msdk.foundation.d.a.a.1
        @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
        /* JADX INFO: renamed from: a */
        public final void mo112080a() {
            C16319a.m112053a(C16319a.this);
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
        /* JADX INFO: renamed from: b */
        public final void mo112081b() {
            C16319a.m112056b(C16319a.this);
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
        /* JADX INFO: renamed from: c */
        public final void mo112082c() {
            C16319a.m112057c(C16319a.this);
        }
    };

    /* JADX INFO: renamed from: y */
    private int f122808y = f122782a;

    /* JADX INFO: renamed from: z */
    private int f122809z = -1;

    /* JADX INFO: renamed from: A */
    private int f122784A = -1;

    /* JADX INFO: renamed from: B */
    private int f122785B = -1;

    /* JADX INFO: renamed from: com.mbridge.msdk.foundation.d.a.a$a */
    /* JADX INFO: loaded from: classes.dex */
    public static class a implements InterfaceC17541a {

        /* JADX INFO: renamed from: a */
        private InterfaceC16318a f122816a;

        /* JADX INFO: renamed from: b */
        private String f122817b;

        public a(String str, InterfaceC16318a interfaceC16318a) {
            this.f122816a = interfaceC16318a;
            this.f122817b = str;
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
        /* JADX INFO: renamed from: a */
        public final void mo112080a() {
            C16320b.f122820c = false;
            InterfaceC16318a interfaceC16318a = this.f122816a;
            if (interfaceC16318a != null) {
                interfaceC16318a.summit(C16319a.f122783b);
            }
        }

        /* JADX INFO: renamed from: a */
        public final void m112083a(int i3) {
            C16320b.f122820c = true;
            InterfaceC16318a interfaceC16318a = this.f122816a;
            if (interfaceC16318a == null || i3 != 2) {
                return;
            }
            interfaceC16318a.showed();
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
        /* JADX INFO: renamed from: b */
        public final void mo112081b() {
            C16320b.f122820c = false;
            InterfaceC16318a interfaceC16318a = this.f122816a;
            if (interfaceC16318a != null) {
                interfaceC16318a.close();
            }
        }

        @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
        /* JADX INFO: renamed from: c */
        public final void mo112082c() {
            InterfaceC16318a interfaceC16318a = this.f122816a;
            if (interfaceC16318a != null) {
                interfaceC16318a.close();
            }
        }
    }

    public C16319a(String str) {
        this.f122803t = new ArrayList();
        this.f122794k = str;
        if (this.f122803t == null) {
            this.f122803t = new ArrayList();
        }
        m112063k();
        m112061i();
        m112062j();
    }

    /* JADX INFO: renamed from: a */
    private FeedbackRadioGroup m112050a(C16173b.b bVar) {
        JSONArray jSONArrayM111400b = bVar.m111400b();
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (jSONArrayM111400b == null || jSONArrayM111400b.length() <= 0 || contextM111984c == null) {
            return null;
        }
        FeedbackRadioGroup feedbackRadioGroup = new FeedbackRadioGroup(contextM111984c);
        feedbackRadioGroup.setOrientation(0);
        return feedbackRadioGroup;
    }

    /* JADX INFO: renamed from: a */
    private void m112051a(Context context) {
        if (context != null) {
            try {
                C16191c.m111611f(context, C16494ak.m113026a(this.f122788e));
            } catch (Exception unused) {
                C16191c.m111609d(context, C16494ak.m113026a(this.f122788e));
            }
        }
    }

    /* JADX INFO: renamed from: a */
    private void m112052a(RadioButton radioButton) {
        if (radioButton != null) {
            radioButton.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.mbridge.msdk.foundation.d.a.a.4
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) {
                    if (z2) {
                        String unused = C16319a.f122783b = (String) compoundButton.getText();
                    }
                    if (C16319a.this.f122795l != null) {
                        C16319a.this.f122795l.setCancelButtonClickable(!TextUtils.isEmpty(C16319a.f122783b));
                    }
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    static /* synthetic */ void m112053a(C16319a c16319a) {
        C16320b.m112084a().m112091a(c16319a.f122794k, 1, 4, f122783b, c16319a.f122789f);
        List<a> list = c16319a.f122803t;
        if (list != null) {
            for (a aVar : list) {
                if (aVar != null) {
                    aVar.mo112080a();
                }
            }
        }
        if (!TextUtils.isEmpty(c16319a.f122805v)) {
            try {
                Activity activityM112087a = C16320b.m112084a().m112087a(C16315c.m112030m().m111984c());
                if (activityM112087a != null) {
                    View viewInflate = LayoutInflater.from(activityM112087a).inflate(C16526x.m113181a(activityM112087a, "mbridge_cm_feedback_notice_layout", TtmlNode.TAG_LAYOUT), (ViewGroup) null);
                    Dialog dialog = new Dialog(activityM112087a, 3);
                    c16319a.f122796m = dialog;
                    dialog.requestWindowFeature(1);
                    WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                    Window window = c16319a.f122796m.getWindow();
                    layoutParams.copyFrom(window.getAttributes());
                    layoutParams.width = -2;
                    layoutParams.height = -2;
                    c16319a.f122796m.setContentView(viewInflate);
                    c16319a.f122796m.show();
                    window.setAttributes(layoutParams);
                    viewInflate.postDelayed(new Runnable() { // from class: com.mbridge.msdk.foundation.d.a.a.5
                        @Override // java.lang.Runnable
                        public final void run() {
                            try {
                                if (C16319a.this.f122796m == null || !C16319a.this.f122796m.isShowing()) {
                                    return;
                                }
                                C16319a.this.f122796m.dismiss();
                            } catch (Exception e3) {
                                e3.printStackTrace();
                            }
                        }
                    }, 2000L);
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
        f122783b = "";
    }

    /* JADX INFO: renamed from: a */
    private void m112054a(FeedbackRadioGroup feedbackRadioGroup, C16173b.b bVar) {
        ColorStateList colorStateList;
        JSONArray jSONArrayM111400b = bVar.m111400b();
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (jSONArrayM111400b == null || jSONArrayM111400b.length() <= 0 || contextM111984c == null) {
            return;
        }
        C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_choice_btn_bg", "drawable");
        Resources resourcesM113182a = C16526x.m113182a(contextM111984c);
        int iM113181a = C16526x.m113181a(contextM111984c, "mbridge_cm_feedback_rb_text_color_color_list", "color");
        if (resourcesM113182a != null) {
            try {
                colorStateList = resourcesM113182a.getColorStateList(iM113181a);
            } catch (Exception e3) {
                e3.printStackTrace();
                colorStateList = null;
            }
        } else {
            colorStateList = null;
        }
        int iM113019a = C16494ak.m113019a(contextM111984c, 1.0f);
        int iM113019a2 = C16494ak.m113019a(contextM111984c, 1.0f);
        int iM113019a3 = C16494ak.m113019a(contextM111984c, 1.0f);
        for (int i3 = 0; i3 < jSONArrayM111400b.length(); i3++) {
            String strOptString = jSONArrayM111400b.optString(i3);
            RadioButton radioButton = new RadioButton(contextM111984c);
            radioButton.setButtonTintList(colorStateList);
            radioButton.setText(strOptString);
            if (colorStateList != null) {
                radioButton.setTextColor(colorStateList);
            }
            radioButton.setCompoundDrawablePadding(iM113019a);
            radioButton.setPadding(iM113019a, iM113019a2, iM113019a, iM113019a2);
            radioButton.setEllipsize(TextUtils.TruncateAt.END);
            RadioGroup.LayoutParams layoutParams = new RadioGroup.LayoutParams(-1, -2);
            int i4 = iM113019a3 / 4;
            layoutParams.setMargins(iM113019a3, i4, iM113019a3, i4);
            m112052a(radioButton);
            feedbackRadioGroup.addView(radioButton, layoutParams);
        }
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ void m112056b(C16319a c16319a) {
        C16320b.m112084a().m112091a(c16319a.f122794k, 0, 4, f122783b, c16319a.f122789f);
        List<a> list = c16319a.f122803t;
        if (list != null) {
            for (a aVar : list) {
                if (aVar != null) {
                    aVar.mo112081b();
                }
            }
        }
        f122783b = "";
    }

    /* JADX INFO: renamed from: c */
    static /* synthetic */ void m112057c(C16319a c16319a) {
        C16320b.m112084a().m112091a(c16319a.f122794k, 0, 4, f122783b, c16319a.f122789f);
        Context contextM111989e = C16315c.m112030m().m111989e();
        if (contextM111989e == null) {
            contextM111989e = C16315c.m112030m().m111984c();
        }
        List<a> list = c16319a.f122803t;
        if (list != null) {
            for (a aVar : list) {
                if (aVar != null) {
                    aVar.mo112081b();
                }
            }
        }
        c16319a.m112051a(contextM111989e);
        f122783b = "";
    }

    /* JADX INFO: renamed from: i */
    private void m112061i() {
        Context contextM111984c = C16315c.m112030m().m111984c();
        if (contextM111984c != null) {
            try {
                FeedBackButton feedBackButton = new FeedBackButton(contextM111984c);
                this.f122790g = feedBackButton;
                int i3 = 8;
                if (this.f122808y != 8) {
                    i3 = 0;
                }
                feedBackButton.setVisibility(i3);
                this.f122790g.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.d.a.a.2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        C16319a.this.m112077e();
                    }
                });
            } catch (Exception e3) {
                e3.printStackTrace();
            }
        }
    }

    /* JADX INFO: renamed from: j */
    private void m112062j() {
        try {
            if (C16320b.m112084a().m112087a(C16315c.m112030m().m111984c()) != null) {
                C16180g c16180gM111490b = C16181h.m111482a().m111490b(C16315c.m112030m().m111997k());
                if (c16180gM111490b == null) {
                    C16181h.m111482a();
                    c16180gM111490b = C16182i.m111503a();
                }
                C16173b.b bVarM111267G = c16180gM111490b.m111267G();
                if (bVarM111267G == null) {
                    C16489af.m112969c("", "feedback fbk is null");
                    return;
                }
                m112063k();
                this.f122795l = new MBFeedBackDialog(C16320b.m112084a().m112087a(C16315c.m112030m().m111984c()), this.f122807x);
                FeedbackRadioGroup feedbackRadioGroupM112050a = m112050a(bVarM111267G);
                this.f122795l.setCancelText(bVarM111267G.m111402d());
                this.f122795l.setConfirmText(bVarM111267G.m111399a());
                this.f122795l.setPrivacyText(bVarM111267G.m111401c());
                this.f122805v = bVarM111267G.m111403e();
                this.f122795l.setTitle(bVarM111267G.m111404f());
                this.f122795l.setContent(feedbackRadioGroupM112050a);
                this.f122795l.setCancelButtonClickable(!TextUtils.isEmpty(f122783b));
                m112054a(feedbackRadioGroupM112050a, bVarM111267G);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: k */
    private void m112063k() {
        if (this.f122807x == null) {
            this.f122807x = new InterfaceC17541a() { // from class: com.mbridge.msdk.foundation.d.a.a.3
                @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
                /* JADX INFO: renamed from: a */
                public final void mo112080a() {
                    C16319a.m112053a(C16319a.this);
                }

                @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
                /* JADX INFO: renamed from: b */
                public final void mo112081b() {
                    C16319a.m112056b(C16319a.this);
                }

                @Override // com.mbridge.msdk.widget.dialog.InterfaceC17541a
                /* JADX INFO: renamed from: c */
                public final void mo112082c() {
                    C16319a.m112057c(C16319a.this);
                }
            };
        }
    }

    /* JADX INFO: renamed from: l */
    private void m112064l() {
        FeedBackButton feedBackButton = this.f122790g;
        if (feedBackButton != null) {
            int i3 = this.f122784A;
            if (i3 > -1) {
                feedBackButton.setX(i3);
            }
            int i4 = this.f122785B;
            if (i4 > -1) {
                this.f122790g.setY(i4);
            }
            float f3 = this.f122786c;
            if (f3 >= 0.0f) {
                this.f122790g.setAlpha(f3);
                this.f122790g.setEnabled(this.f122786c != 0.0f);
            }
            ViewGroup.LayoutParams layoutParams = this.f122790g.getLayoutParams();
            int i5 = this.f122809z;
            if (i5 > 0) {
                this.f122790g.setWidth(i5);
                if (layoutParams != null) {
                    layoutParams.width = this.f122809z;
                }
            }
            int i6 = this.f122793j;
            if (i6 > 0) {
                this.f122790g.setHeight(i6);
                if (layoutParams != null) {
                    layoutParams.height = this.f122793j;
                }
            }
            if (layoutParams != null) {
                this.f122790g.setLayoutParams(layoutParams);
            }
            try {
                if (!TextUtils.isEmpty(this.f122791h)) {
                    this.f122790g.setTextColor(Color.parseColor(this.f122791h));
                }
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            float f4 = this.f122792i;
            if (f4 > 0.0f) {
                this.f122790g.setTextSize(f4);
            }
            JSONArray jSONArray = this.f122797n;
            if (jSONArray != null && jSONArray.length() == 4) {
                Context contextM111984c = C16315c.m112030m().m111984c();
                this.f122790g.setPadding(C16494ak.m113019a(contextM111984c, (float) this.f122797n.optDouble(0)), C16494ak.m113019a(contextM111984c, (float) this.f122797n.optDouble(1)), C16494ak.m113019a(contextM111984c, (float) this.f122797n.optDouble(2)), C16494ak.m113019a(contextM111984c, (float) this.f122797n.optDouble(3)));
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i7 = this.f122804u;
            if (i7 > 0) {
                gradientDrawable.setCornerRadius(i7);
            }
            if (TextUtils.isEmpty(this.f122787d)) {
                gradientDrawable.setColor(Color.parseColor(FeedBackButton.FEEDBACK_BTN_BACKGROUND_COLOR_STR));
            } else {
                gradientDrawable.setColor(Color.parseColor(this.f122787d));
            }
            this.f122790g.setBackground(gradientDrawable);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112065a() {
        FeedBackButton feedBackButton = this.f122790g;
        if (feedBackButton != null) {
            feedBackButton.setOnClickListener(null);
            this.f122790g.setVisibility(8);
            ViewGroup viewGroup = (ViewGroup) this.f122790g.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f122790g);
            }
        }
        MBFeedBackDialog mBFeedBackDialog = this.f122795l;
        if (mBFeedBackDialog != null) {
            mBFeedBackDialog.cancel();
            this.f122795l.setListener(null);
        }
        this.f122795l = null;
        this.f122803t = null;
        this.f122790g = null;
        this.f122807x = null;
    }

    /* JADX INFO: renamed from: a */
    public final void m112066a(int i3) {
        this.f122802s = i3;
    }

    /* JADX INFO: renamed from: a */
    public final void m112067a(int i3, int i4, int i5, int i6, int i7, float f3, String str, String str2, float f4, JSONArray jSONArray) {
        if (i3 > -1) {
            this.f122784A = i3;
        }
        if (i4 > -1) {
            this.f122785B = i4;
        }
        if (i5 > -1) {
            this.f122809z = i5;
        }
        if (i6 > -1) {
            this.f122793j = i6;
        }
        if (f4 > -1.0f) {
            this.f122792i = f4;
        }
        if (jSONArray != null) {
            this.f122797n = jSONArray;
        }
        this.f122791h = str;
        this.f122787d = str2;
        this.f122786c = f3;
        this.f122804u = i7;
        m112064l();
    }

    /* JADX INFO: renamed from: a */
    public final void m112068a(a aVar) {
        if (this.f122803t == null) {
            this.f122803t = new ArrayList();
        }
        this.f122803t.add(aVar);
    }

    /* JADX INFO: renamed from: a */
    public final void m112069a(CampaignEx campaignEx) {
        this.f122788e = campaignEx;
    }

    /* JADX INFO: renamed from: a */
    public final void m112070a(FeedBackButton feedBackButton) {
        FeedBackButton feedBackButton2 = this.f122790g;
        if (feedBackButton2 != null) {
            feedBackButton2.setVisibility(8);
        }
        if (feedBackButton != null) {
            feedBackButton.setAlpha(this.f122786c);
            feedBackButton.setEnabled(this.f122786c != 0.0f);
            feedBackButton.setVisibility(this.f122808y != 8 ? 0 : 8);
            this.f122790g = feedBackButton;
            CampaignEx campaignEx = this.f122788e;
            if (campaignEx != null && !campaignEx.isDynamicView()) {
                m112064l();
            }
            feedBackButton.setOnClickListener(new View.OnClickListener() { // from class: com.mbridge.msdk.foundation.d.a.a.6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C16319a.this.m112077e();
                }
            });
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m112071a(String str) {
        this.f122789f = str;
    }

    /* JADX INFO: renamed from: b */
    public final void m112072b() {
        MBFeedBackDialog mBFeedBackDialog = this.f122795l;
        if (mBFeedBackDialog == null || !mBFeedBackDialog.isShowing()) {
            return;
        }
        this.f122795l.cancel();
    }

    /* JADX INFO: renamed from: b */
    public final void m112073b(int i3) {
        this.f122806w = i3;
    }

    /* JADX INFO: renamed from: c */
    public final CampaignEx m112074c() {
        return this.f122788e;
    }

    /* JADX INFO: renamed from: c */
    public final void m112075c(int i3) {
        this.f122808y = i3;
        FeedBackButton feedBackButton = this.f122790g;
        if (feedBackButton != null) {
            feedBackButton.setVisibility(i3);
        }
    }

    /* JADX INFO: renamed from: d */
    public final FeedBackButton m112076d() {
        if (this.f122790g == null) {
            m112061i();
        }
        return this.f122790g;
    }

    /* JADX INFO: renamed from: e */
    public final void m112077e() {
        try {
            C16320b.m112084a().m112091a(this.f122794k, 0, 1, f122783b, this.f122789f);
            Activity activityM112087a = C16320b.m112084a().m112087a(C16315c.m112030m().m111984c());
            MBFeedBackDialog mBFeedBackDialog = this.f122795l;
            if (mBFeedBackDialog == null || mBFeedBackDialog.getContext() != activityM112087a) {
                m112062j();
            }
            Context contextM111984c = C16315c.m112030m().m111984c();
            FeedBackButton feedBackButton = this.f122790g;
            if (feedBackButton != null) {
                contextM111984c = feedBackButton.getContext();
            }
            boolean zM112099a = C16320b.m112084a().m112099a(this.f122794k, contextM111984c, this.f122795l);
            int i3 = zM112099a ? 2 : 3;
            if (i3 == 2) {
                C16320b.m112084a().m112091a(this.f122794k, 0, 2, f122783b, this.f122789f);
            } else {
                C16320b.m112084a().m112091a(this.f122794k, 0, 3, f122783b, this.f122789f);
            }
            List<a> list = this.f122803t;
            if (list != null) {
                for (a aVar : list) {
                    if (aVar != null) {
                        aVar.m112083a(i3);
                    }
                }
            }
            if (zM112099a) {
                return;
            }
            m112051a(contextM111984c);
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }

    /* JADX INFO: renamed from: f */
    public final int m112078f() {
        return this.f122802s;
    }

    /* JADX INFO: renamed from: g */
    public final int m112079g() {
        return this.f122806w;
    }
}
