package com.bytedance.sdk.openadsdk.utils;

import android.R;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RotateDrawable;
import android.graphics.drawable.ScaleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.util.Pair;
import com.applovin.exoplayer2.common.base.Ascii;
import com.bytedance.sdk.component.utils.C6133qO;
import com.bytedance.sdk.openadsdk.core.C6707lG;
import com.google.api.Service;
import com.google.protobuf.DescriptorProtos;
import com.json.C13864o6;
import com.json.mediationsdk.utils.IronSourceConstants;
import io.appmetrica.analytics.impl.C24020c9;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qsH {
    private static final Map<String, Pair<? extends Drawable, Integer>> YFl = new HashMap();

    /* JADX INFO: renamed from: Sg */
    private static Integer f67570Sg = null;

    public static Drawable YFl(Context context, int i3) {
        return YFl(context, Color.parseColor("#1A73E8"), i3);
    }

    public static Drawable YFl(Context context, int i3, int i4) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(i3);
        gradientDrawable.setCornerRadius(C6957GS.m60090tN(context, i4));
        return gradientDrawable;
    }

    public static Drawable YFl(Context context, String str) {
        return YFl(context, str, true);
    }

    public static Drawable YFl(Context context, String str, boolean z2) {
        Pair<? extends Drawable, Integer> pair;
        f67570Sg = Integer.valueOf(C6707lG.AlY().mo59670ni());
        "drawable name is: ".concat(String.valueOf(str));
        Map<String, Pair<? extends Drawable, Integer>> map = YFl;
        map.size();
        if (!map.containsKey(str) || (pair = map.get(str)) == null) {
            YFl();
            return YFl(str, context, z2);
        }
        Drawable drawable = (Drawable) pair.first;
        map.put(str, new Pair<>(drawable, Integer.valueOf(((Integer) pair.second).intValue() + 1)));
        return drawable;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:4:0x0031  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private static Drawable YFl(String str, Context context, boolean z2) {
        byte b3;
        Drawable layerDrawable;
        Drawable drawableYFl;
        str.hashCode();
        switch (str.hashCode()) {
            case -2137782317:
                if (!str.equals("tt_leftbackicon_selector_for_dark")) {
                    b3 = -1;
                } else {
                    b3 = 0;
                }
                break;
            case -2023672829:
                if (!str.equals("tt_dislike_dialog_bg")) {
                    b3 = -1;
                } else {
                    b3 = 1;
                }
                break;
            case -2010340681:
                if (!str.equals("tt_leftbackbutton_titlebar_photo_preview")) {
                    b3 = -1;
                } else {
                    b3 = 2;
                }
                break;
            case -1888785259:
                if (!str.equals("tt_seek_progress")) {
                    b3 = -1;
                } else {
                    b3 = 3;
                }
                break;
            case -1883903877:
                if (!str.equals("tt_dislike_middle_seletor")) {
                    b3 = -1;
                } else {
                    b3 = 4;
                }
                break;
            case -1881901373:
                if (!str.equals("tt_ad_cover_btn_begin_bg")) {
                    b3 = -1;
                } else {
                    b3 = 5;
                }
                break;
            case -1818605128:
                if (!str.equals("tt_leftbackicon_selector")) {
                    b3 = -1;
                } else {
                    b3 = 6;
                }
                break;
            case -1724866088:
                if (!str.equals("tt_seek_thumb_normal")) {
                    b3 = -1;
                } else {
                    b3 = 7;
                }
                break;
            case -1698792361:
                if (!str.equals("tt_stop_movebar_textpage")) {
                    b3 = -1;
                } else {
                    b3 = 8;
                }
                break;
            case -1500492368:
                if (!str.equals("tt_backup_btn_1")) {
                    b3 = -1;
                } else {
                    b3 = 9;
                }
                break;
            case -1308443384:
                if (!str.equals("tt_ad_report_info_bg")) {
                    b3 = -1;
                } else {
                    b3 = 10;
                }
                break;
            case -1222892514:
                if (!str.equals("tt_playable_btn_bk")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52493VT;
                }
                break;
            case -1163545839:
                if (!str.equals("tt_dislike_bottom_seletor")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52482FF;
                }
                break;
            case -1150582740:
                if (!str.equals("tt_seek_thumb_fullscreen")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52480CR;
                }
                break;
            case -1147412691:
                if (!str.equals("tt_custom_dialog_bg")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52490SO;
                }
                break;
            case -1107858393:
                if (!str.equals("tt_ad_loading_three_mid")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52489SI;
                }
                break;
            case -876774215:
                if (!str.equals("tt_close_move_detail")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DLE;
                }
                break;
            case -875200849:
                if (!str.equals("tt_mute_btn_bg")) {
                    b3 = -1;
                } else {
                    b3 = 17;
                }
                break;
            case -847552402:
                if (!str.equals("tt_seek_thumb")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC2;
                }
                break;
            case -561153052:
                if (!str.equals("tt_reward_countdown_bg")) {
                    b3 = -1;
                } else {
                    b3 = 19;
                }
                break;
            case -508263579:
                if (!str.equals("tt_play_movebar_textpage")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.DC4;
                }
                break;
            case -473198695:
                if (!str.equals("tt_refreshing_video_textpage")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.NAK;
                }
                break;
            case -404284879:
                if (!str.equals("tt_playable_progress_style")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SYN;
                }
                break;
            case -292612462:
                if (!str.equals("tt_seek_thumb_fullscreen_selector")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ETB;
                }
                break;
            case -226695937:
                if (!str.equals("tt_ad_landing_loading_three_mid")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.CAN;
                }
                break;
            case -154809169:
                if (!str.equals("tt_pangle_ad_mute_btn_bg")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52481EM;
                }
                break;
            case -97103333:
                if (!str.equals("tt_video_black_desc_gradient")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.SUB;
                }
                break;
            case 16094728:
                if (!str.equals("tt_ad_loading_three_left")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.ESC;
                }
                break;
            case 27541452:
                if (!str.equals("tt_mute_wrapper")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52483FS;
                }
                break;
            case 57270120:
                if (!str.equals("tt_dislike_top_bg")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52484GS;
                }
                break;
            case 106179457:
                if (!str.equals("tt_comment_tv")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52488RS;
                }
                break;
            case 242455215:
                if (!str.equals("tt_reward_full_new_bar_bg")) {
                    b3 = -1;
                } else {
                    b3 = Ascii.f52492US;
                }
                break;
            case 247520514:
                if (!str.equals("tt_reward_full_video_backup_btn_bg")) {
                    b3 = -1;
                } else {
                    b3 = 32;
                }
                break;
            case 310787585:
                if (!str.equals("tt_full_reward_loading_progress_style")) {
                    b3 = -1;
                } else {
                    b3 = 33;
                }
                break;
            case 314734139:
                if (!str.equals("tt_detail_video_btn_bg")) {
                    b3 = -1;
                } else {
                    b3 = 34;
                }
                break;
            case 410262782:
                if (!str.equals("tt_pangle_banner_btn_bg")) {
                    b3 = -1;
                } else {
                    b3 = 35;
                }
                break;
            case 484030064:
                if (!str.equals("tt_seek_thumb_fullscreen_press")) {
                    b3 = -1;
                } else {
                    b3 = 36;
                }
                break;
            case 494589792:
                if (!str.equals("tt_browser_download_selector")) {
                    b3 = -1;
                } else {
                    b3 = 37;
                }
                break;
            case 504597563:
                if (!str.equals("tt_ad_loading_three_right")) {
                    b3 = -1;
                } else {
                    b3 = 38;
                }
                break;
            case 507305701:
                if (!str.equals("tt_pangle_btn_bg")) {
                    b3 = -1;
                } else {
                    b3 = 39;
                }
                break;
            case 708409173:
                if (!str.equals("tt_privacy_progress_style")) {
                    b3 = -1;
                } else {
                    b3 = 40;
                }
                break;
            case 991946046:
                if (!str.equals("tt_privacy_btn_bg")) {
                    b3 = -1;
                } else {
                    b3 = 41;
                }
                break;
            case 1054661938:
                if (!str.equals("tt_seek_thumb_press")) {
                    b3 = -1;
                } else {
                    b3 = 42;
                }
                break;
            case 1094767909:
                if (!str.equals("tt_unmute_wrapper")) {
                    b3 = -1;
                } else {
                    b3 = 43;
                }
                break;
            case 1115144587:
                if (!str.equals("tt_titlebar_close_seletor_for_dark")) {
                    b3 = -1;
                } else {
                    b3 = 44;
                }
                break;
            case 1193160467:
                if (!str.equals("tt_ad_landing_loading_three_right")) {
                    b3 = -1;
                } else {
                    b3 = 45;
                }
                break;
            case 1234814491:
                if (!str.equals("tt_landingpage_loading_text_rect")) {
                    b3 = -1;
                } else {
                    b3 = 46;
                }
                break;
            case 1241312517:
                if (!str.equals("tt_shadow_btn_back_withoutnight")) {
                    b3 = -1;
                } else {
                    b3 = 47;
                }
                break;
            case 1360033453:
                if (!str.equals("tt_circle_solid_mian")) {
                    b3 = -1;
                } else {
                    b3 = 48;
                }
                break;
            case 1391934389:
                if (!str.equals("tt_browser_progress_style")) {
                    b3 = -1;
                } else {
                    b3 = 49;
                }
                break;
            case 1459143575:
                if (!str.equals("tt_download_corner_bg")) {
                    b3 = -1;
                } else {
                    b3 = 50;
                }
                break;
            case 1473061455:
                if (!str.equals("tt_ad_report_info_button_bg")) {
                    b3 = -1;
                } else {
                    b3 = 51;
                }
                break;
            case 1562327088:
                if (!str.equals("tt_ad_landing_loading_three_left")) {
                    b3 = -1;
                } else {
                    b3 = 52;
                }
                break;
            case 1635801742:
                if (!str.equals("tt_pangle_ad_close_btn_bg")) {
                    b3 = -1;
                } else {
                    b3 = 53;
                }
                break;
            case 1733712735:
                if (!str.equals("tt_lefterbackicon_titlebar_press_wrapper")) {
                    b3 = -1;
                } else {
                    b3 = 54;
                }
                break;
            case 1859118378:
                if (!str.equals("tt_reward_video_download_btn_bg")) {
                    b3 = -1;
                } else {
                    b3 = 55;
                }
                break;
            case 1908435428:
                if (!str.equals("tt_ad_loading_rect")) {
                    b3 = -1;
                } else {
                    b3 = 56;
                }
                break;
            case 1967077738:
                if (!str.equals("tt_shadow_btn_back")) {
                    b3 = -1;
                } else {
                    b3 = 57;
                }
                break;
            case 1986221289:
                if (!str.equals("tt_dislike_top_seletor")) {
                    b3 = -1;
                } else {
                    b3 = 58;
                }
                break;
            case 1987199879:
                if (!str.equals("tt_video_loading_progress_bar")) {
                    b3 = -1;
                } else {
                    b3 = 59;
                }
                break;
            case 1995246663:
                if (!str.equals("tt_ad_skip_btn_bg2")) {
                    b3 = -1;
                } else {
                    b3 = 60;
                }
                break;
            case 2051103617:
                if (!str.equals("tt_privacy_webview_bg")) {
                    b3 = -1;
                } else {
                    b3 = 61;
                }
                break;
            case 2091139328:
                if (!str.equals("tt_titlebar_close_seletor")) {
                    b3 = -1;
                } else {
                    b3 = 62;
                }
                break;
            default:
                b3 = -1;
                break;
        }
        switch (b3) {
            case 0:
                drawableYFl = YFl(C6133qO.m57505tN(context, "tt_lefterbackicon_titlebar_press_for_dark"), C6133qO.m57505tN(context, "tt_lefterbackicon_titlebar_for_dark"));
                break;
            case 1:
                drawableYFl = YFl(0, -1, new int[]{C6957GS.m60090tN(context, 8.0f)}, null, null, null);
                break;
            case 2:
                drawableYFl = YFl(C6133qO.m57505tN(context, "tt_white_lefterbackicon_titlebar_press"), C6133qO.m57505tN(context, "tt_white_lefterbackicon_titlebar"));
                break;
            case 3:
                layerDrawable = new LayerDrawable(new Drawable[]{YFl(0, Integer.valueOf(Color.parseColor("#A5FFFFFF")), new int[]{C6957GS.m60090tN(context, 1.5f)}, new int[]{-1, C6957GS.m60090tN(context, 1.0f)}, null, null), new ClipDrawable(YFl(0, -1, new int[]{C6957GS.m60090tN(context, 1.5f)}, new int[]{-1, C6957GS.m60090tN(context, 1.0f)}, null, null), 8388611, 1), new ClipDrawable(YFl(0, Integer.valueOf(Color.parseColor("#fff85959")), new int[]{C6957GS.m60090tN(context, 1.5f)}, new int[]{-1, C6957GS.m60090tN(context, 1.0f)}, null, null), 8388611, 1)});
                drawableYFl = layerDrawable;
                break;
            case 4:
                drawableYFl = YFl(YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_fde6e6e6")), null, null, null, null), YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_fdffffff")), null, null, null, null));
                break;
            case 5:
                drawableYFl = YFl(YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_2a90d7")), new int[]{C6957GS.m60090tN(context, 6.0f)}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), Integer.valueOf(C6133qO.DSW(context, "@color/tt_7f2a90d7"))), YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_2a90d7")), new int[]{C6957GS.m60090tN(context, 6.0f)}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), Integer.valueOf(C6133qO.DSW(context, "@color/tt_2a90d7"))));
                break;
            case 6:
                drawableYFl = C6133qO.m57505tN(context, "tt_lefterbackicon_titlebar");
                break;
            case 7:
                drawableYFl = YFl(1, -1, null, new int[]{C6957GS.m60090tN(context, 15.0f), C6957GS.m60090tN(context, 15.0f)}, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), 0);
                break;
            case 8:
                drawableYFl = YFl(C6133qO.m57505tN(context, "tt_new_pause_video_press"), C6133qO.m57505tN(context, "tt_new_pause_video"));
                break;
            case 9:
                drawableYFl = YFl(YFl(0, Integer.valueOf(Color.parseColor("#33f32830")), new int[]{C6957GS.m60090tN(context, 4.0f)}, null, null, null), YFl(0, Integer.valueOf(Color.parseColor("#f32830")), new int[]{C6957GS.m60090tN(context, 4.0f)}, null, null, null));
                break;
            case 10:
                drawableYFl = YFl(0, -1, new int[]{C6957GS.m60090tN(context, 12.0f), C6957GS.m60090tN(context, 12.0f), 0, 0}, null, null, null);
                break;
            case 11:
                drawableYFl = YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_00000000")), new int[]{C6957GS.m60090tN(context, 30.0f)}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), -1);
                break;
            case 12:
                drawableYFl = YFl(YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_fde6e6e6")), new int[]{0, 0, C6957GS.m60090tN(context, 5.0f), C6957GS.m60090tN(context, 5.0f)}, null, null, null), YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_fdffffff")), new int[]{0, 0, C6957GS.m60090tN(context, 5.0f), C6957GS.m60090tN(context, 5.0f)}, null, null, null));
                break;
            case 13:
                drawableYFl = YFl(1, -1, null, new int[]{C6957GS.m60090tN(context, 18.0f), C6957GS.m60090tN(context, 18.0f)}, null, null);
                break;
            case 14:
                drawableYFl = YFl(0, -1, new int[]{C6957GS.m60090tN(context, 6.0f)}, null, Integer.valueOf(C6957GS.m60090tN(context, 0.8f)), -1);
                break;
            case 15:
                drawableYFl = YFl(0, null, null, null, Integer.valueOf(C6957GS.m60090tN(context, 1.5f)), -1);
                break;
            case 16:
                drawableYFl = YFl(C6133qO.m57505tN(context, "tt_close_move_details_pressed"), C6133qO.m57505tN(context, "tt_close_move_details_normal"));
                break;
            case 17:
                drawableYFl = YFl(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{C6957GS.m60090tN(context, 28.0f), C6957GS.m60090tN(context, 28.0f)}, null, null);
                break;
            case 18:
                drawableYFl = YFl(YFl(1, -1, null, new int[]{C6957GS.m60090tN(context, 22.0f), C6957GS.m60090tN(context, 22.0f)}, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), 0), YFl(1, -1, null, new int[]{C6957GS.m60090tN(context, 15.0f), C6957GS.m60090tN(context, 15.0f)}, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), 0));
                break;
            case 19:
                drawableYFl = YFl(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{C6957GS.m60090tN(context, 28.0f), C6957GS.m60090tN(context, 28.0f)}, null, null);
                break;
            case 20:
                drawableYFl = YFl(C6133qO.m57505tN(context, "tt_new_play_video"), C6133qO.m57505tN(context, "tt_new_play_video"));
                break;
            case 21:
                drawableYFl = YFl(C6133qO.m57505tN(context, "tt_refreshing_video_textpage_pressed"), C6133qO.m57505tN(context, "tt_refreshing_video_textpage_normal"));
                break;
            case 22:
                layerDrawable = new LayerDrawable(new Drawable[]{YFl(0, Integer.valueOf(Color.parseColor("#4DFC625C")), new int[]{C6957GS.m60090tN(context, 3.0f)}, null, null, null), new ClipDrawable(YFl(0, Integer.valueOf(Color.parseColor("#FC625C")), new int[]{C6957GS.m60090tN(context, 3.0f)}, null, null, null), 8388611, 1)});
                drawableYFl = layerDrawable;
                break;
            case 23:
                drawableYFl = YFl(YFl(1, -1, null, new int[]{C6957GS.m60090tN(context, 18.0f), C6957GS.m60090tN(context, 18.0f)}, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), 0), YFl(1, -1, null, new int[]{C6957GS.m60090tN(context, 18.0f), C6957GS.m60090tN(context, 18.0f)}, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), 0));
                break;
            case 24:
                drawableYFl = YFl(0, null, null, null, Integer.valueOf(C6957GS.m60090tN(context, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
                break;
            case 25:
                drawableYFl = YFl(1, Integer.valueOf(Color.parseColor("#99333333")), null, new int[]{C6957GS.m60090tN(context, 28.0f), C6957GS.m60090tN(context, 28.0f)}, null, null);
                break;
            case 26:
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setShape(0);
                gradientDrawable.setGradientType(0);
                gradientDrawable.setColors(new int[]{C6133qO.DSW(context, "tt_ff1a1a1a"), C6133qO.DSW(context, "tt_00000000")});
                gradientDrawable.setOrientation(GradientDrawable.Orientation.TOP_BOTTOM);
                layerDrawable = gradientDrawable;
                drawableYFl = layerDrawable;
                break;
            case 27:
                drawableYFl = YFl(0, null, new int[]{C6957GS.m60090tN(context, 6.0f), 0, 0, C6957GS.m60090tN(context, 6.0f)}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.5f)), -1);
                break;
            case Service.MONITORING_FIELD_NUMBER /* 28 */:
                Drawable drawableM57505tN = C6133qO.m57505tN(context, "tt_mute");
                StateListDrawable stateListDrawable = new StateListDrawable();
                stateListDrawable.addState(new int[0], drawableM57505tN);
                stateListDrawable.setAutoMirrored(true);
                layerDrawable = stateListDrawable;
                drawableYFl = layerDrawable;
                break;
            case 29:
                drawableYFl = YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_fdffffff")), new int[]{C6957GS.m60090tN(context, 5.0f), C6957GS.m60090tN(context, 5.0f), 0, 0}, null, null, null);
                break;
            case 30:
                drawableYFl = YFl(0, -1, new int[]{C6957GS.m60090tN(context, 4.0f)}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), Integer.valueOf(Color.parseColor("#0F161823")));
                break;
            case DescriptorProtos.FileOptions.CC_ENABLE_ARENAS_FIELD_NUMBER /* 31 */:
                drawableYFl = YFl(0, Integer.valueOf(Color.parseColor("#ccffffff")), new int[]{C6957GS.m60090tN(context, 18.0f)}, null, null, null);
                break;
            case 32:
                drawableYFl = YFl(0, Integer.valueOf(Color.parseColor("#ff0088ff")), new int[]{C6957GS.m60090tN(context, 6.0f)}, null, null, null);
                break;
            case 33:
                GradientDrawable gradientDrawableYFl = YFl(0, Integer.valueOf(Color.parseColor("#EAEAEA")), new int[]{C6957GS.m60090tN(context, 50.0f)}, null, null, null);
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                gradientDrawable2.setShape(0);
                gradientDrawable2.setCornerRadius(C6957GS.m60090tN(context, 15.0f));
                gradientDrawable2.setColors(new int[]{Color.parseColor("#1A73E8"), Color.parseColor("#569FFF")});
                gradientDrawable2.setGradientType(0);
                gradientDrawable2.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
                drawableYFl = new LayerDrawable(new Drawable[]{gradientDrawableYFl, new ScaleDrawable(gradientDrawable2, 8388611, 1.0f, -1.0f)});
                break;
            case DescriptorProtos.MethodOptions.IDEMPOTENCY_LEVEL_FIELD_NUMBER /* 34 */:
                drawableYFl = YFl(0, Integer.valueOf(Color.parseColor("#26000000")), new int[]{C6957GS.m60090tN(context, 4.0f)}, null, null, null);
                break;
            case C24020c9.f164483J /* 35 */:
                drawableYFl = YFl(0, Integer.valueOf(Color.parseColor("#ff2f87f8")), new int[]{C6957GS.m60090tN(context, 2.0f)}, new int[]{C6957GS.m60090tN(context, 98.0f), C6957GS.m60090tN(context, 25.0f)}, null, null);
                break;
            case 36:
                drawableYFl = YFl(1, -1, null, new int[]{C6957GS.m60090tN(context, 18.0f), C6957GS.m60090tN(context, 18.0f)}, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), 0);
                break;
            case 37:
                drawableYFl = YFl(YFl(0, Integer.valueOf(Color.parseColor("#2582c3")), null, null, null, null), YFl(0, Integer.valueOf(Color.parseColor("#2a90d7")), null, null, null, null));
                break;
            case C24020c9.f164484K /* 38 */:
                drawableYFl = YFl(0, null, new int[]{0, C6957GS.m60090tN(context, 6.0f), C6957GS.m60090tN(context, 6.0f), 0}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.5f)), -1);
                break;
            case DescriptorProtos.FileOptions.SWIFT_PREFIX_FIELD_NUMBER /* 39 */:
                GradientDrawable gradientDrawable3 = new GradientDrawable();
                gradientDrawable3.setShape(0);
                gradientDrawable3.setSize(C6957GS.m60090tN(context, 280.0f), C6957GS.m60090tN(context, 38.0f));
                gradientDrawable3.setCornerRadius(C6957GS.m60090tN(context, 19.0f));
                gradientDrawable3.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
                gradientDrawable3.setColors(new int[]{Color.parseColor("#fff02d42"), Color.parseColor("#fffc4b3c")});
                gradientDrawable3.setGradientType(0);
                gradientDrawable3.setUseLevel(true);
                layerDrawable = gradientDrawable3;
                drawableYFl = layerDrawable;
                break;
            case 40:
                drawableYFl = new LayerDrawable(new Drawable[]{YFl(0, Integer.valueOf(Color.parseColor("#33007AFF")), null, null, null, null), new ClipDrawable(YFl(0, Integer.valueOf(Color.parseColor("#007AFF")), null, null, null, null), 8388611, 1)});
                break;
            case 41:
                GradientDrawable gradientDrawable4 = new GradientDrawable();
                gradientDrawable4.setShape(0);
                gradientDrawable4.setSize(C6957GS.m60090tN(context, 258.0f), C6957GS.m60090tN(context, 43.0f));
                gradientDrawable4.setCornerRadius(C6957GS.m60090tN(context, 22.0f));
                gradientDrawable4.setColors(new int[]{Color.parseColor("#73CBFC"), Color.parseColor("#3F9CF7")});
                gradientDrawable4.setGradientType(0);
                layerDrawable = gradientDrawable4;
                drawableYFl = layerDrawable;
                break;
            case 42:
                drawableYFl = YFl(1, -1, null, new int[]{C6957GS.m60090tN(context, 22.0f), C6957GS.m60090tN(context, 22.0f)}, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), 0);
                break;
            case 43:
                Drawable drawableM57505tN2 = C6133qO.m57505tN(context, "tt_unmute");
                StateListDrawable stateListDrawable2 = new StateListDrawable();
                stateListDrawable2.addState(new int[0], drawableM57505tN2);
                stateListDrawable2.setAutoMirrored(true);
                layerDrawable = stateListDrawable2;
                drawableYFl = layerDrawable;
                break;
            case 44:
                drawableYFl = YFl(C6133qO.m57505tN(context, "tt_titlebar_close_press_for_dark"), C6133qO.m57505tN(context, "tt_titlebar_close_for_dark"));
                break;
            case 45:
                drawableYFl = YFl(0, null, new int[]{0, C6957GS.m60090tN(context, 6.0f), C6957GS.m60090tN(context, 6.0f), 0}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
                break;
            case 46:
                drawableYFl = YFl(0, Integer.valueOf(Color.parseColor("#141A73E8")), new int[]{C6957GS.m60090tN(context, 5.0f)}, null, null, null);
                break;
            case 47:
                Drawable drawableM57505tN3 = C6133qO.m57505tN(context, "tt_shadow_lefterback_titlebar_press_withoutnight");
                StateListDrawable stateListDrawableYFl = YFl(drawableM57505tN3, C6133qO.m57505tN(context, "tt_shadow_lefterback_titlebar_withoutnight"));
                stateListDrawableYFl.addState(new int[]{-16842910}, drawableM57505tN3);
                drawableYFl = stateListDrawableYFl;
                break;
            case 48:
                drawableYFl = YFl(1, Integer.valueOf(C6133qO.DSW(context, "tt_e0e0e0")), null, null, null, null);
                break;
            case 49:
                drawableYFl = new LayerDrawable(new Drawable[]{YFl(0, -1, new int[]{0}, null, null, null), new ClipDrawable(YFl(0, Integer.valueOf(Color.parseColor("#1A73E8")), new int[]{0}, null, null, null), 3, 1)});
                break;
            case 50:
                drawableYFl = YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_4a90e2")), new int[]{C6957GS.m60090tN(context, 4.0f)}, null, null, null);
                break;
            case IronSourceConstants.SET_META_DATA_AFTER_INIT /* 51 */:
                drawableYFl = YFl(YFl(0, Integer.valueOf(Color.parseColor("#0D000000")), new int[]{C6957GS.m60090tN(context, 2.0f)}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), Integer.valueOf(Color.parseColor("#1F000000"))), YFl(0, -1, new int[]{C6957GS.m60090tN(context, 2.0f)}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.0f)), Integer.valueOf(Color.parseColor("#1618231F"))));
                break;
            case IronSourceConstants.SET_USER_ID /* 52 */:
                drawableYFl = YFl(0, null, new int[]{C6957GS.m60090tN(context, 6.0f), 0, 0, C6957GS.m60090tN(context, 6.0f)}, null, Integer.valueOf(C6957GS.m60090tN(context, 1.5f)), Integer.valueOf(Color.parseColor("#ABACB0")));
                break;
            case IronSourceConstants.SET_WATERFALL_CONFIGURATION /* 53 */:
                drawableYFl = YFl(1, Integer.valueOf(Color.parseColor("#30333333")), null, new int[]{C6957GS.m60090tN(context, 28.0f), C6957GS.m60090tN(context, 28.0f)}, null, null);
                break;
            case IronSourceConstants.REGISTER_TRIGGER /* 54 */:
                Drawable drawableM57505tN4 = C6133qO.m57505tN(context, "tt_lefterbackicon_titlebar_press");
                StateListDrawable stateListDrawable3 = new StateListDrawable();
                stateListDrawable3.addState(new int[0], drawableM57505tN4);
                stateListDrawable3.setAutoMirrored(true);
                layerDrawable = stateListDrawable3;
                drawableYFl = layerDrawable;
                break;
            case IronSourceConstants.REGISTER_TRIGGER_SUCCESS /* 55 */:
                drawableYFl = YFl(0, Integer.valueOf(Color.parseColor("#ff007aff")), new int[]{C6957GS.m60090tN(context, 18.0f)}, null, null, null);
                break;
            case IronSourceConstants.REGISTER_TRIGGER_FAIL /* 56 */:
                drawableYFl = YFl(0, Integer.valueOf(Color.parseColor("#33FFFFFF")), new int[]{C6957GS.m60090tN(context, 15.0f)}, null, null, null);
                break;
            case IronSourceConstants.SET_NETWORK_DATA /* 57 */:
                Drawable drawableM57505tN5 = C6133qO.m57505tN(context, "tt_shadow_lefterback_titlebar_press");
                StateListDrawable stateListDrawableYFl2 = YFl(drawableM57505tN5, C6133qO.m57505tN(context, "tt_shadow_lefterback_titlebar"));
                stateListDrawableYFl2.addState(new int[]{-16842910}, drawableM57505tN5);
                drawableYFl = stateListDrawableYFl2;
                break;
            case 58:
                drawableYFl = YFl(YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_fde6e6e6")), new int[]{C6957GS.m60090tN(context, 5.0f), C6957GS.m60090tN(context, 5.0f), 0, 0}, null, null, null), YFl(0, Integer.valueOf(C6133qO.DSW(context, "tt_fdffffff")), new int[]{C6957GS.m60090tN(context, 5.0f), C6957GS.m60090tN(context, 5.0f), 0, 0}, null, null, null));
                break;
            case 59:
                RotateDrawable rotateDrawable = new RotateDrawable();
                rotateDrawable.setDrawable(C6133qO.m57505tN(context, "tt_normalscreen_loading"));
                rotateDrawable.setFromDegrees(0.0f);
                rotateDrawable.setToDegrees(360.0f);
                rotateDrawable.setPivotX(0.5f);
                rotateDrawable.setPivotY(0.5f);
                layerDrawable = rotateDrawable;
                drawableYFl = layerDrawable;
                break;
            case C13864o6.f102389f /* 60 */:
                drawableYFl = YFl(0, Integer.valueOf(Color.parseColor("#66161823")), new int[]{C6957GS.m60090tN(context, 14.0f)}, null, null, null);
                break;
            case 61:
                drawableYFl = YFl(0, -1, new int[]{C6957GS.m60090tN(context, 14.5f)}, null, null, null);
                break;
            case IronSourceConstants.RETRY_LIMIT /* 62 */:
                drawableYFl = C6133qO.m57505tN(context, "tt_titlebar_close_drawable");
                break;
            default:
                drawableYFl = null;
                break;
        }
        if (z2) {
            YFl.put(str, new Pair<>(drawableYFl, 1));
        }
        return drawableYFl;
    }

    private static GradientDrawable YFl(int i3, Integer num, int[] iArr, int[] iArr2, Integer num2, Integer num3) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(i3);
        if (num != null) {
            gradientDrawable.setColor(num.intValue());
        }
        int length = iArr != null ? iArr.length : 0;
        if (length == 1) {
            gradientDrawable.setCornerRadius(iArr[0]);
        } else if (length == 4) {
            int i4 = iArr[0];
            int i5 = iArr[1];
            int i6 = iArr[2];
            int i7 = iArr[3];
            gradientDrawable.setCornerRadii(new float[]{i4, i4, i5, i5, i6, i6, i7, i7});
        }
        if (iArr2 != null && iArr2.length == 2) {
            gradientDrawable.setSize(iArr2[0], iArr2[1]);
        }
        if (num2 != null && num3 != null) {
            gradientDrawable.setStroke(num2.intValue(), num3.intValue());
        }
        return gradientDrawable;
    }

    private static StateListDrawable YFl(Drawable drawable, Drawable drawable2) {
        StateListDrawable stateListDrawable = new StateListDrawable();
        if (drawable != null) {
            stateListDrawable.addState(new int[]{R.attr.state_pressed}, drawable);
        }
        if (drawable2 != null) {
            stateListDrawable.addState(new int[0], drawable2);
        }
        return stateListDrawable;
    }

    private static void YFl() {
        Map<String, Pair<? extends Drawable, Integer>> map = YFl;
        if (map.size() < f67570Sg.intValue()) {
            return;
        }
        String key = null;
        int iIntValue = Integer.MAX_VALUE;
        for (Map.Entry<String, Pair<? extends Drawable, Integer>> entry : map.entrySet()) {
            if (((Integer) entry.getValue().second).intValue() < iIntValue) {
                key = entry.getKey();
                iIntValue = ((Integer) entry.getValue().second).intValue();
                if (iIntValue == 1) {
                    break;
                }
            }
        }
        YFl.remove(key);
    }
}
