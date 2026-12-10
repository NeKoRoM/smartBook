package com.mbridge.msdk.video.dynview.p332j;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.dycreator.baseview.MBFrameLayout;
import com.mbridge.msdk.dycreator.baseview.MBStarLevelLayoutView;
import com.mbridge.msdk.dycreator.baseview.MBTextView;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeFramLayout;
import com.mbridge.msdk.dycreator.baseview.cusview.MBridgeTextView;
import com.mbridge.msdk.foundation.controller.C16315c;
import com.mbridge.msdk.foundation.tools.C16494ak;
import com.mbridge.msdk.foundation.tools.C16526x;
import com.mbridge.msdk.video.dynview.C17252c;
import com.mbridge.msdk.video.dynview.p319a.C17248a;
import com.mbridge.msdk.video.dynview.p327h.C17268b;
import com.mbridge.msdk.video.dynview.p328i.p330b.C17271a;
import com.mbridge.msdk.video.dynview.widget.MBridgeLevelLayoutView;
import com.mbridge.msdk.video.dynview.widget.MBridgeRelativeLayout;
import com.mbridge.msdk.video.module.MBridgeClickCTAView;
import java.util.Map;

/* JADX INFO: renamed from: com.mbridge.msdk.video.dynview.j.b */
/* JADX INFO: loaded from: classes9.dex */
public final class C17275b {

    /* JADX INFO: renamed from: a */
    private String f126189a = "mbridge_top_play_bg";

    /* JADX INFO: renamed from: b */
    private String f126190b = "mbridge_top_finger_bg";

    /* JADX INFO: renamed from: c */
    private String f126191c = "mbridge_bottom_play_bg";

    /* JADX INFO: renamed from: d */
    private String f126192d = "mbridge_bottom_finger_bg";

    /* JADX INFO: renamed from: e */
    private String f126193e = "mbridge_tv_count";

    /* JADX INFO: renamed from: f */
    private String f126194f = "mbridge_sound_switch";

    /* JADX INFO: renamed from: g */
    private String f126195g = "mbridge_top_control";

    /* JADX INFO: renamed from: h */
    private String f126196h = "mbridge_tv_title";

    /* JADX INFO: renamed from: i */
    private String f126197i = "mbridge_tv_desc";

    /* JADX INFO: renamed from: j */
    private String f126198j = "mbridge_tv_install";

    /* JADX INFO: renamed from: k */
    private String f126199k = "mbridge_sv_starlevel";

    /* JADX INFO: renamed from: l */
    private String f126200l = "mbridge_sv_heat_count_level";

    /* JADX INFO: renamed from: m */
    private String f126201m = "mbridge_tv_cta";

    /* JADX INFO: renamed from: n */
    private String f126202n = "mbridge_native_ec_controller";

    /* JADX INFO: renamed from: o */
    private String f126203o = "mbridge_reward_shape_choice_rl";

    /* JADX INFO: renamed from: p */
    private String f126204p = "#FFFFFF";

    /* JADX INFO: renamed from: q */
    private String f126205q = "#FF000000";

    /* JADX INFO: renamed from: r */
    private String f126206r = "#40000000";

    /* JADX INFO: renamed from: s */
    private String f126207s = "#CAEF79";

    /* JADX INFO: renamed from: t */
    private String f126208t = "#2196F3";

    /* JADX INFO: renamed from: u */
    private String f126209u = "#402196F3";

    /* JADX INFO: renamed from: v */
    private String f126210v = "#8FC31F";

    /* JADX INFO: renamed from: w */
    private String f126211w = "#03A9F4";

    /* JADX INFO: renamed from: x */
    private String f126212x = "#FF89C120";

    /* JADX INFO: renamed from: y */
    private String f126213y = "#FF2BAE5D";

    /* JADX INFO: renamed from: z */
    private boolean f126214z = false;

    /* JADX INFO: renamed from: a */
    private int m115264a(String str) {
        return C16526x.m113181a(C16315c.m112030m().m111984c(), str, "id");
    }

    /* JADX INFO: renamed from: b */
    private int m115265b(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1;
        }
        return str.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public final void m115266a(View view, C17252c c17252c) {
        Context context;
        int iM113019a;
        if (view == null || c17252c == null || (context = view.getContext()) == null) {
            return;
        }
        if (c17252c.m115121e() == 1) {
            view.setBackground(context.getResources().getDrawable(C16526x.m113181a(context, this.f126203o, "drawable")));
            TextView textView = (TextView) view.findViewById(m115264a(this.f126196h));
            if (textView != null) {
                textView.setTextColor(Color.parseColor(this.f126205q));
            }
            TextView textView2 = (TextView) view.findViewById(m115264a(this.f126197i));
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor(this.f126205q));
            }
            iM113019a = C16494ak.m113019a(context, 2.0f);
        } else {
            iM113019a = C16494ak.m113019a(context, 10.0f);
            view.getBackground().setAlpha(100);
        }
        int iM113019a2 = C16494ak.m113019a(context, 8.0f);
        View viewFindViewById = view.findViewById(m115264a(this.f126198j));
        if (viewFindViewById != null) {
            if (c17252c.m115122f() != null && (c17252c.m115122f() instanceof MBridgeClickCTAView)) {
                ((MBridgeClickCTAView) c17252c.m115122f()).setObjectAnimator(new C17268b().m115215c(viewFindViewById));
            }
            if (viewFindViewById instanceof TextView) {
                TextView textView3 = (TextView) viewFindViewById;
                textView3.setTextColor(Color.parseColor(this.f126204p));
                textView3.setTextSize(15.0f);
                String str = this.f126210v;
                String str2 = this.f126207s;
                C17271a.m115226a(textView3, 1.0f, 5.0f, str2, new String[]{str, str2}, GradientDrawable.Orientation.LEFT_RIGHT);
            }
        }
        if (view.getLayoutParams() == null) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.setMargins(iM113019a, iM113019a, iM113019a, iM113019a2);
            layoutParams.height = C16494ak.m113019a(context, 60.0f);
            view.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115267a(View view, C17252c c17252c, Map<String, Object> map) {
        TextView textView;
        TextView textView2;
        String str;
        String str2;
        RelativeLayout.LayoutParams layoutParams;
        Context context = view != null ? view.getContext() : null;
        if (context == null || c17252c == null) {
            return;
        }
        if (map == null || !map.containsKey("is_dy_success")) {
            textView = (TextView) view.findViewById(m115264a(this.f126193e));
            textView2 = (TextView) view.findViewById(m115264a("mbridge_reward_click_tv"));
        } else {
            boolean zBooleanValue = ((Boolean) map.get("is_dy_success")).booleanValue();
            this.f126214z = zBooleanValue;
            if (zBooleanValue) {
                textView = (TextView) view.findViewById(m115265b(this.f126193e));
                textView2 = (TextView) view.findViewById(m115265b("mbridge_reward_click_tv"));
            } else {
                textView = (TextView) view.findViewById(m115264a(this.f126193e));
                textView2 = (TextView) view.findViewById(m115264a("mbridge_reward_click_tv"));
            }
        }
        if (textView != null) {
            textView.setBackgroundResource(C16526x.m113181a(context, "mbridge_reward_shape_progress", "drawable"));
            textView.setTextColor(Color.parseColor(this.f126204p));
            textView.setTextSize(11.0f);
        }
        if (textView2 != null) {
            textView2.setTextSize(20.0f);
            if (textView2 instanceof MBridgeTextView) {
                ((MBridgeTextView) textView2).setObjectAnimator(new C17268b().m115215c(textView2));
            }
            if (textView2 instanceof MBTextView) {
                ((MBTextView) textView2).setAnimator(new C17268b().m115215c(textView2));
            }
        }
        String str3 = this.f126205q;
        String str4 = this.f126207s;
        int iM115125i = c17252c.m115125i();
        float f3 = 10.0f;
        float f4 = 1.0f;
        if (iM115125i == 302) {
            str = this.f126208t;
            str2 = this.f126211w;
            str3 = this.f126204p;
            str4 = this.f126209u;
        } else if (iM115125i == 802) {
            str = this.f126204p;
            str3 = this.f126205q;
            str4 = this.f126206r;
            f3 = 25.0f;
            str2 = str;
            f4 = 0.5f;
        } else if (iM115125i != 5002010) {
            str = this.f126210v;
            str2 = this.f126207s;
            f3 = 5.0f;
        } else {
            str = this.f126210v;
            str3 = this.f126204p;
            str4 = str;
            str2 = str4;
        }
        if (textView2 != null) {
            textView2.setTextColor(Color.parseColor(str3));
            C17271a.m115226a(textView2, f4, f3, str4, new String[]{str, str2}, GradientDrawable.Orientation.LEFT_RIGHT);
        }
        if (c17252c.m115122f() != null && (layoutParams = (RelativeLayout.LayoutParams) c17252c.m115122f().getLayoutParams()) != null) {
            layoutParams.setMargins(0, 0, 0, 0);
            c17252c.m115122f().setLayoutParams(layoutParams);
        }
        RelativeLayout relativeLayout = this.f126214z ? (RelativeLayout) view.findViewById(m115265b(this.f126195g)) : (RelativeLayout) view.findViewById(m115264a(this.f126195g));
        if (relativeLayout != null) {
            if (C17248a.f126033a == 0 && C17248a.f126034b == 0 && C17248a.f126035c == 0 && C17248a.f126036d == 0) {
                return;
            }
            relativeLayout.setVisibility(4);
            AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 100.0f);
            alphaAnimation.setDuration(200L);
            relativeLayout.startAnimation(alphaAnimation);
            relativeLayout.setVisibility(0);
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m115268a(View view, Map<String, Object> map) {
        ImageView imageView;
        ImageView imageView2;
        ImageView imageView3;
        ImageView imageView4;
        if (view == null || !(view instanceof MBridgeFramLayout)) {
            return;
        }
        MBridgeFramLayout mBridgeFramLayout = (MBridgeFramLayout) view;
        AnimatorSet animatorSet = new AnimatorSet();
        if (view.getContext() != null) {
            if (map != null && map.containsKey("is_dy_success")) {
                this.f126214z = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            if (this.f126214z) {
                imageView = (ImageView) view.findViewById(m115265b(this.f126189a));
                imageView2 = (ImageView) view.findViewById(m115265b(this.f126190b));
                imageView3 = (ImageView) view.findViewById(m115265b(this.f126191c));
                imageView4 = (ImageView) view.findViewById(m115265b(this.f126192d));
            } else {
                imageView = (ImageView) view.findViewById(m115264a(this.f126189a));
                imageView2 = (ImageView) view.findViewById(m115264a(this.f126190b));
                imageView3 = (ImageView) view.findViewById(m115264a(this.f126191c));
                imageView4 = (ImageView) view.findViewById(m115264a(this.f126192d));
            }
            ObjectAnimator objectAnimatorM115209a = imageView != null ? new C17268b().m115209a(imageView) : null;
            ObjectAnimator objectAnimatorM115213b = imageView2 != null ? new C17268b().m115213b(imageView2) : null;
            ObjectAnimator objectAnimatorM115209a2 = imageView3 != null ? new C17268b().m115209a(imageView3) : null;
            ObjectAnimator objectAnimatorM115213b2 = imageView4 != null ? new C17268b().m115213b(imageView4) : null;
            if (objectAnimatorM115209a == null || objectAnimatorM115209a2 == null || objectAnimatorM115213b == null || objectAnimatorM115213b2 == null) {
                return;
            }
            animatorSet.playTogether(objectAnimatorM115209a, objectAnimatorM115209a2, objectAnimatorM115213b, objectAnimatorM115213b2);
            mBridgeFramLayout.setAnimatorSet(animatorSet);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m115269b(View view, C17252c c17252c, Map<String, Object> map) {
        LinearLayout linearLayout;
        View viewFindViewById;
        if (view == null || c17252c == null) {
            return;
        }
        if (view.getContext() != null) {
            if (map != null && map.containsKey("is_dy_success")) {
                this.f126214z = ((Boolean) map.get("is_dy_success")).booleanValue();
            }
            if (this.f126214z) {
                linearLayout = (LinearLayout) view.findViewById(m115265b(this.f126199k));
                viewFindViewById = view.findViewById(m115265b(this.f126201m));
            } else {
                linearLayout = (LinearLayout) view.findViewById(m115264a(this.f126199k));
                viewFindViewById = view.findViewById(m115264a(this.f126201m));
            }
            View view2 = viewFindViewById;
            if (linearLayout != null && (linearLayout instanceof MBridgeLevelLayoutView)) {
                if (c17252c.m115121e() == 1) {
                    linearLayout.setOrientation(1);
                } else {
                    linearLayout.setOrientation(0);
                }
            }
            if (linearLayout != null && (linearLayout instanceof MBStarLevelLayoutView)) {
                linearLayout.setOrientation(0);
            }
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(m115264a(this.f126202n));
            if (relativeLayout != null) {
                if (relativeLayout.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
                    RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) relativeLayout.getLayoutParams();
                    layoutParams.setMargins(layoutParams.leftMargin + C17248a.f126033a, layoutParams.topMargin + C17248a.f126035c, layoutParams.rightMargin + C17248a.f126034b, layoutParams.bottomMargin + C17248a.f126036d);
                    relativeLayout.setLayoutParams(layoutParams);
                }
                if (relativeLayout.getLayoutParams() instanceof FrameLayout.LayoutParams) {
                    FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) relativeLayout.getLayoutParams();
                    layoutParams2.setMargins(layoutParams2.leftMargin + C17248a.f126033a, layoutParams2.topMargin + C17248a.f126035c, layoutParams2.rightMargin + C17248a.f126034b, layoutParams2.bottomMargin + C17248a.f126036d);
                    relativeLayout.setLayoutParams(layoutParams2);
                }
            }
            if (view2 != null) {
                if (view2 instanceof TextView) {
                    TextView textView = (TextView) view2;
                    textView.setTextColor(Color.parseColor(this.f126204p));
                    textView.setTextSize(22.0f);
                    C17271a.m115226a(view2, 1.0f, c17252c.m115125i() == 1302 ? 25 : 5, this.f126207s, new String[]{this.f126212x, this.f126213y}, GradientDrawable.Orientation.LEFT_RIGHT);
                }
                try {
                    AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(new C17268b().m115215c(view2));
                    animatorSet.addListener(new Animator.AnimatorListener() { // from class: com.mbridge.msdk.video.dynview.j.b.1
                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                        }
                    });
                    if (view instanceof MBFrameLayout) {
                        ((MBFrameLayout) view).setAnimator(animatorSet);
                    }
                    if (view instanceof MBridgeFramLayout) {
                        ((MBridgeFramLayout) view).setAnimatorSet(animatorSet);
                    }
                    if (view instanceof MBridgeRelativeLayout) {
                        ((MBridgeRelativeLayout) view).setAnimatorSet(animatorSet);
                    }
                } catch (Exception e3) {
                    if (MBridgeConstans.DEBUG) {
                        e3.printStackTrace();
                    }
                }
            }
        }
        new C17268b().m115216c(view, 500L);
    }
}
