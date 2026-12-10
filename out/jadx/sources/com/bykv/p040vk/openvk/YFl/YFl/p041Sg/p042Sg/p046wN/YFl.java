package com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.p046wN;

import com.bykv.p040vk.openvk.YFl.YFl.p041Sg.p042Sg.NjR;
import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.json.InterfaceC13347c3;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.unity3d.services.UnityAdsConstants;
import java.io.InputStream;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class YFl {

    /* JADX INFO: renamed from: a */
    List f62215a;

    /* JADX INFO: renamed from: b */
    C5485wN f62216b;

    /* JADX INFO: renamed from: a */
    public abstract InputStream mo55553a();

    /* JADX INFO: renamed from: b */
    public C5485wN m55554b() {
        return this.f62216b;
    }

    /* JADX INFO: renamed from: c */
    public abstract boolean mo55555c();

    /* JADX INFO: renamed from: d */
    public abstract int mo55556d();

    /* JADX INFO: renamed from: e */
    protected NjR.C5465Sg m55557e(String str) {
        List list;
        if (str != null && (list = this.f62215a) != null && list.size() > 0) {
            for (NjR.C5465Sg c5465Sg : this.f62215a) {
                if (str.equals(c5465Sg.f62075a)) {
                    return c5465Sg;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    protected String m55558f(int i3) {
        switch (i3) {
            case 200:
                return "OK";
            case InterfaceC13347c3.c.b.f99503b /* 201 */:
                return "Created";
            case InterfaceC13347c3.c.b.f99504c /* 202 */:
                return "Accepted";
            case InterfaceC13347c3.c.b.f99505d /* 203 */:
                return "Non-Authoritative";
            case 204:
                return "No Content";
            case InterfaceC13347c3.c.b.f99507f /* 205 */:
                return "Reset Content";
            case InterfaceC13347c3.c.b.f99508g /* 206 */:
                return "Partial Content";
            default:
                switch (i3) {
                    case 300:
                        return "Multiple Choices";
                    case 301:
                        return "Moved Permanently";
                    case 302:
                        return "Temporary Redirect";
                    case 303:
                        return "See Other";
                    case 304:
                        return "Not Modified";
                    case 305:
                        return "Use Proxy";
                    default:
                        switch (i3) {
                            case CommonGatewayClient.CODE_400 /* 400 */:
                                return "Bad Request";
                            case 401:
                                return "Unauthorized";
                            case 402:
                                return "Payment Required";
                            case 403:
                                return "Forbidden";
                            case 404:
                                return "Not Found";
                            case 405:
                                return "Method Not Allowed";
                            case 406:
                                return "Not Acceptable";
                            case 407:
                                return "Proxy Authentication Required";
                            case 408:
                                return "Request Time-Out";
                            case 409:
                                return "Conflict";
                            case 410:
                                return "Gone";
                            case 411:
                                return "Length Required";
                            case TTAdConstant.IMAGE_URL_CODE /* 412 */:
                                return "Precondition Failed";
                            case TTAdConstant.VIDEO_INFO_CODE /* 413 */:
                                return "Request Entity Too Large";
                            case TTAdConstant.VIDEO_URL_CODE /* 414 */:
                                return "Request-URI Too Large";
                            case TTAdConstant.VIDEO_COVER_URL_CODE /* 415 */:
                                return "Unsupported Media Type";
                            default:
                                switch (i3) {
                                    case UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE /* 500 */:
                                        return "Internal Server Error";
                                    case 501:
                                        return "Not Implemented";
                                    case 502:
                                        return "Bad Gateway";
                                    case PglCryptUtils.COMPRESS_FAILED /* 503 */:
                                        return "Service Unavailable";
                                    case PglCryptUtils.BASE64_FAILED /* 504 */:
                                        return "Gateway Timeout";
                                    case 505:
                                        return "HTTP Version Not Supported";
                                    default:
                                        return "";
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: g */
    public abstract String mo55559g(String str, String str2);

    /* JADX INFO: renamed from: h */
    public abstract List mo55560h();

    /* JADX INFO: renamed from: i */
    public abstract String mo55561i();

    /* JADX INFO: renamed from: j */
    public abstract String mo55562j();
}
