package com.mbridge.msdk.p244e;

import android.text.TextUtils;
import com.json.adapters.mintegral.MintegralAdapter;
import com.json.mediationsdk.logger.IronSourceError;

/* JADX INFO: renamed from: com.mbridge.msdk.e.a */
/* JADX INFO: loaded from: classes2.dex */
public final class C16296a {
    /* JADX INFO: renamed from: a */
    public static int m111865a(int i3, String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return i3;
            }
            if (str.startsWith("errorCode: ") && str.length() > 16) {
                return Integer.parseInt(str.substring(11, 15));
            }
            if (str.equals("do not have sorceList")) {
                return i3 + IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION;
            }
            if (str.equals("Network error,UnknownHostException")) {
                return i3 + IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD;
            }
            if (str.equals("v3 is timeout")) {
                return i3 + IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION;
            }
            if (!str.equals("Current unit is loading!") && !str.equals("current unit is loading")) {
                if (str.equals("Network error,I/O exception response null")) {
                    return i3 + IronSourceError.ERROR_BN_LOAD_EXCEPTION;
                }
                if (str.equals("Network error,ConnectException")) {
                    return i3 + 606;
                }
                if (str.equals("Network error,socket timeout exception")) {
                    return i3 + IronSourceError.ERROR_BN_INSTANCE_INIT_TIMEOUT;
                }
                if (str.equals("Network error,disconnected network exception")) {
                    return i3 + 608;
                }
                if (str.equals("Network error,timeout exception")) {
                    return i3 + IronSourceError.ERROR_BN_INSTANCE_RELOAD_TIMEOUT;
                }
                if (str.startsWith("Network error,please check state code")) {
                    return i3 + 610;
                }
                if (str.equals("Network error,I/O exception contents null")) {
                    return i3 + IronSourceError.ERROR_BN_INSTANCE_LOAD_EMPTY_ADAPTER;
                }
                if (str.equals("Network unknown error")) {
                    return i3 + IronSourceError.ERROR_BN_INSTANCE_INIT_EXCEPTION;
                }
                if (str.equals("Network error,I/O exception")) {
                    return i3 + IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE;
                }
                if (str.equals("web env is not support")) {
                    return i3 + IronSourceError.ERROR_BN_RELOAD_SKIP_BACKGROUND;
                }
                if (str.equals("Network error,unknown")) {
                    return i3 + IronSourceError.ERROR_BN_LOAD_NO_CONFIG;
                }
                if (str.equals("Network error，sslp exception")) {
                    return i3 + IronSourceError.ERROR_BN_UNSUPPORTED_SIZE;
                }
                if (str.startsWith("Cast exception, return data")) {
                    return i3 + IronSourceError.ERROR_BN_BANNER_CONTAINER_IS_NULL;
                }
                if (str.equals("REQUEST_TIMEOUT")) {
                    return i3 + IronSourceError.ERROR_NT_LOAD_AFTER_LONG_INITIATION;
                }
                if (str.startsWith("The server returns an exception")) {
                    return i3 + IronSourceError.ERROR_NT_INIT_FAILED_AFTER_LOAD;
                }
                if (!str.equals("APP ALREADY INSTALLED") && !str.equals("Need show campaign list is NULL!")) {
                    if (str.startsWith("load no ad")) {
                        return i3 + IronSourceError.ERROR_NT_LOAD_PLACEMENT_CAPPED;
                    }
                    if (str.equals("EXCEPTION_UNIT_NOT_FOUND_IN_APP")) {
                        return i3 + IronSourceError.ERROR_NT_LOAD_EXCEPTION;
                    }
                    if (str.equals("EXCEPTION_UNIT_BIDDING_TYPE_ERROR")) {
                        return i3 + IronSourceError.ERROR_NT_LOAD_NO_FILL;
                    }
                    if (str.equals("No video campaign")) {
                        return i3 + IronSourceError.ERROR_NT_INSTANCE_INIT_TIMEOUT;
                    }
                    if (str.equals(MintegralAdapter.MINTERGRAL_NO_FILL_EXCEPTION_RETURN_EMPTY)) {
                        return i3 + IronSourceError.ERROR_NT_INSTANCE_LOAD_TIMEOUT;
                    }
                    if (str.equals("EXCEPTION_APP_PLATFORM_ERROR")) {
                        return i3 + 709;
                    }
                    if (str.equals("EXCEPTION_SERVICE_REQUEST_OS_VERSION_REQUIRED")) {
                        return i3 + 710;
                    }
                    if (str.equals("banner res load failed")) {
                        return i3 + 801;
                    }
                    if (str.equals("resource load timeout is tpl: false")) {
                        return i3 + 802;
                    }
                    if (str.startsWith("resource download failed")) {
                        return i3 + 803;
                    }
                    if (str.equals("temp preload success but isReady false")) {
                        return i3 + 804;
                    }
                    if (str.equals("temp resource download failed")) {
                        return i3 + 805;
                    }
                    if (str.equals("tpl temp resource download failed")) {
                        return i3 + 806;
                    }
                    if (str.equals("resource load timeout is tpl: true")) {
                        return i3 + 807;
                    }
                    if (!str.startsWith("https://") && !str.startsWith("http://")) {
                        if (str.equals("mraid resource write fail")) {
                            return i3 + 809;
                        }
                        if (str.startsWith("data save failed:")) {
                            return i3 + 810;
                        }
                        if (str.equals("resource load timeout")) {
                            return i3 + 811;
                        }
                        return str.startsWith("tpl temp preload failed") ? i3 + 812 : i3;
                    }
                    return i3 + 808;
                }
                return i3 + IronSourceError.ERROR_NT_LOAD_WHILE_LONG_INITIATION;
            }
            return i3 + IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED;
        } catch (Exception e3) {
            e3.printStackTrace();
            return i3;
        }
    }
}
