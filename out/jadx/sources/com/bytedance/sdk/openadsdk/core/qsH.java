package com.bytedance.sdk.openadsdk.core;

import com.applovin.sdk.AppLovinErrorCodes;
import com.bytedance.sdk.component.utils.C6133qO;
import com.json.InterfaceC13347c3;
import com.json.adapters.pangle.PangleAdapter;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;

/* JADX INFO: loaded from: classes3.dex */
public class qsH {
    public static String YFl(int i3) {
        try {
            if (i3 == -16) {
                return C6133qO.YFl(C6707lG.YFl(), "tt_error_ad_able_false_msg");
            }
            if (i3 == -15) {
                return C6133qO.YFl(C6707lG.YFl(), "tt_lack_android_manifest_configuration");
            }
            if (i3 == 117) {
                return "dynamic1 render time_out";
            }
            if (i3 == 118) {
                return "dynamic1 render error";
            }
            if (i3 == 127) {
                return "dynamic2 render time_out";
            }
            if (i3 == 128) {
                return "dynamic2 render error";
            }
            if (i3 == 137) {
                return "ugen render time_out";
            }
            if (i3 == 138) {
                return "ugen render error";
            }
            if (i3 == 201) {
                return C6133qO.YFl(C6707lG.YFl(), "tt_load_creative_icon_response_error");
            }
            if (i3 == 202) {
                return C6133qO.YFl(C6707lG.YFl(), "tt_load_creative_icon_error");
            }
            if (i3 == 10002) {
                return "load time out";
            }
            if (i3 == 10003) {
                return "resource error";
            }
            switch (i3) {
                case -100:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_init_setting_config_not_complete");
                case 113:
                    return "dynamic1 parse error";
                case 123:
                    return "dynamic2 parse error";
                case 133:
                    return "ugen parse error";
                case PangleAdapter.PANGLE_NO_FILL_ERROR_CODE /* 20001 */:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_no_ad");
                case 40000:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_content_type");
                case 40001:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_request_pb_error");
                case 40002:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_app_empty");
                case 40003:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_wap_empty");
                case 40004:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_adslot_empty");
                case 40005:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_adslot_size_empty");
                case 40006:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_adslot_id_error");
                case 40007:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_code_adcount_error");
                case 40008:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_image_size");
                case 40009:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_media_id");
                case 40010:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_media_type");
                case 40011:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_ad_type");
                case 40012:
                case 40017:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_access_method_pass");
                case 40013:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_splash_ad_type");
                case 40014:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_redirect");
                case 40015:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_request_invalid");
                case 40016:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_slot_id_app_id_differ");
                case 40018:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_package_name");
                case 40019:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_adtype_differ");
                case 40020:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_new_register_limit");
                case 40021:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_apk_sign_check_error");
                case 40022:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_origin_ad_error");
                case 40023:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_union_os_error");
                case 40024:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_union_sdk_too_old");
                case 40026:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_device_ip");
                case 40028:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_update_version");
                case 40034:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_bidding_type");
                case 40042:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_interstitial_version");
                case 40052:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_empty_content");
                case 50001:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_sys_error");
                case 60007:
                    return C6133qO.YFl(C6707lG.YFl(), "tt_error_verify_reward");
                default:
                    switch (i3) {
                        case -12:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_splash_not_have_cache_error");
                        case -11:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_splash_cache_expired_error");
                        case -10:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_splash_cache_parse_error");
                        case -9:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_request_body_error");
                        case AppLovinErrorCodes.INVALID_AD_TOKEN /* -8 */:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_frequent_call_erroe");
                        case AppLovinErrorCodes.INVALID_ZONE /* -7 */:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_splash_ad_load_image_error");
                        case AppLovinErrorCodes.UNABLE_TO_RENDER_AD /* -6 */:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_insert_ad_load_image_error");
                        case C16907C.RESULT_FORMAT_READ /* -5 */:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_banner_ad_load_image_error");
                        case C16907C.RESULT_BUFFER_READ /* -4 */:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_ad_data_error");
                        case -3:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_no_ad_parse");
                        case -2:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_net_error");
                        case -1:
                            return C6133qO.YFl(C6707lG.YFl(), "tt_parse_fail");
                        default:
                            switch (i3) {
                                case 101:
                                    return C6133qO.YFl(C6707lG.YFl(), "tt_render_render_parse_error");
                                case 102:
                                    return C6133qO.YFl(C6707lG.YFl(), "tt_render_main_template_invalid");
                                case InterfaceC13347c3.d.b.f99513d /* 103 */:
                                    return C6133qO.YFl(C6707lG.YFl(), "tt_render_diff_template_invalid");
                                case 104:
                                    return C6133qO.YFl(C6707lG.YFl(), "tt_render_fail_meta_invalid");
                                case 105:
                                    return C6133qO.YFl(C6707lG.YFl(), "tt_render_fail_template_parse_error");
                                case 106:
                                    return C6133qO.YFl(C6707lG.YFl(), "tt_render_fail_unknown");
                                case 107:
                                    return C6133qO.YFl(C6707lG.YFl(), "tt_render_fail_timeout");
                                case 108:
                                    return C6133qO.YFl(C6707lG.YFl(), "tt_reder_ad_load_timeout");
                                case InterfaceC13347c3.d.b.f99516g /* 109 */:
                                    return C6133qO.YFl(C6707lG.YFl(), "tt_template_load_fail");
                                default:
                                    switch (i3) {
                                        case 60001:
                                            return C6133qO.YFl(C6707lG.YFl(), "tt_ror_code_show_event_error");
                                        case 60002:
                                            return C6133qO.YFl(C6707lG.YFl(), "tt_error_code_click_event_error");
                                        default:
                                            return C6133qO.YFl(C6707lG.YFl(), "tt_error_unknow");
                                    }
                            }
                    }
            }
        } catch (Throwable unused) {
            return "";
        }
    }
}
