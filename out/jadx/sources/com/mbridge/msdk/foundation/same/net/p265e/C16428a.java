package com.mbridge.msdk.foundation.same.net.p265e;

import com.mbridge.msdk.foundation.same.net.p261a.C16420a;
import com.mbridge.msdk.foundation.same.net.p264d.C16426a;

/* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.net.e.a */
/* JADX INFO: loaded from: classes7.dex */
public final class C16428a {
    /* JADX INFO: renamed from: a */
    public static String m112577a(C16420a c16420a) {
        if (c16420a == null) {
            return "Network error,Load failed";
        }
        try {
            int i3 = c16420a.f123200a;
            C16426a c16426a = c16420a.f123202c;
            int i4 = c16426a != null ? c16426a.f123211d : 0;
            if (i3 == -2) {
                return "Network is canceled";
            }
            if (i3 == 15) {
                return "Network error,I/O exception contents null";
            }
            if (i3 == 880023) {
                return "timeout";
            }
            if (i3 == 880041) {
                return "Network error,UnknownHostException";
            }
            switch (i3) {
                case 1:
                    return "Network error,Load failed";
                case 2:
                    return "Network error,I/O exception";
                case 3:
                    return "Network error,timeout exception";
                case 4:
                    return "Network unknown error";
                case 5:
                    return "Network error，https is not work,please check your phone time";
                case 6:
                    if (i4 == 0) {
                        return "Network error,please check ";
                    }
                    return "Network error,please check state code " + i4;
                case 7:
                    if (i4 == 0) {
                        return "The server returns an exception ";
                    }
                    return "The server returns an exception state code " + i4;
                case 8:
                    return "Cast exception, return data can not be casted correctly";
                default:
                    switch (i3) {
                        case 10:
                            return "Network error,socket timeout exception";
                        case 11:
                            return "Network error，sslp exception";
                        case 12:
                            return "Network error,ConnectException";
                        case 13:
                            if (c16426a == null) {
                                return "Unknown socket exception";
                            }
                            byte[] bArr = c16426a.f123208a;
                            return bArr != null ? new String(bArr) : "Socket exception message is NULL";
                        default:
                            return "Network error,unknown";
                    }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
            return "Network error,Load failed";
        }
    }
}
