package com.kursx.smartbook.server.exception;

import com.json.C13832nb;
import com.kursx.smartbook.common.RemoteConfig;
import com.kursx.smartbook.shared.NetworkManager;
import com.kursx.smartbook.shared.R;
import com.kursx.smartbook.shared.StringResource;
import com.kursx.smartbook.shared.extensions.ExceptionExtensionsKt;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.security.cert.CertPathValidatorException;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes10.dex */
@Metadata(m150670d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0003\n\u0002\b\u0011\u001a)\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u0011\u0010\r\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\r\u0010\f\u001a\u0011\u0010\u000e\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\f\u001a\u0011\u0010\u000f\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000f\u0010\f\u001a\u0011\u0010\u0010\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\f\u001a\u0011\u0010\u0011\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u0011\u0010\f\u001a\u0015\u0010\u0013\u001a\u00020\n*\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u0015\u0010\f\u001a\u0011\u0010\u0016\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u0016\u0010\f\u001a\u0011\u0010\u0017\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u0017\u0010\f\u001a\u0011\u0010\u0018\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u0018\u0010\f\u001a\u0011\u0010\u0019\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u0019\u0010\f\u001a\u0011\u0010\u001a\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u001a\u0010\f\u001a\u0011\u0010\u001b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u001b\u0010\f\u001a\u0011\u0010\u001c\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u001c\u0010\f\u001a\u0011\u0010\u001d\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u001d\u0010\f\u001a\u0011\u0010\u001e\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u001e\u0010\f\u001a\u0011\u0010\u001f\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u001f\u0010\f\u001a\u0011\u0010 \u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b \u0010\f\u001a\u0011\u0010!\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b!\u0010\f\u001a\u0011\u0010\"\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\"\u0010\f¨\u0006#"}, m150671d2 = {"Ljava/io/IOException;", "Lcom/kursx/smartbook/shared/StringResource;", "stringResource", "Lcom/kursx/smartbook/shared/NetworkManager;", "manager", "Lcom/kursx/smartbook/common/RemoteConfig;", "remoteConfig", "", "u", "(Ljava/io/IOException;Lcom/kursx/smartbook/shared/StringResource;Lcom/kursx/smartbook/shared/NetworkManager;Lcom/kursx/smartbook/common/RemoteConfig;)Ljava/lang/String;", "", "c", "(Ljava/io/IOException;)Z", "t", C13832nb.f102296q, TtmlNode.TAG_P, "r", "m", "", "o", "(Ljava/lang/Throwable;)Z", "f", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, CampaignEx.JSON_KEY_AD_K, "l", "s", "v", "h", "i", "j", "g", "e", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, CampaignEx.JSON_KEY_AD_Q, "server_release"}, m150672k = 2, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class IOExtensionsKt {
    /* JADX INFO: renamed from: a */
    public static final boolean m106278a(IOException iOException) {
        String message;
        Intrinsics.m151744j(iOException, "<this>");
        if ((iOException instanceof SSLPeerUnverifiedException) || (iOException instanceof SSLHandshakeException)) {
            return true;
        }
        Throwable cause = iOException.getCause();
        Throwable cause2 = cause != null ? cause.getCause() : null;
        CertPathValidatorException certPathValidatorException = cause2 instanceof CertPathValidatorException ? (CertPathValidatorException) cause2 : null;
        if (Intrinsics.m151739e(certPathValidatorException != null ? certPathValidatorException.getMessage() : null, "Trust anchor for certification path not found.")) {
            return true;
        }
        SSLException sSLException = iOException instanceof SSLException ? (SSLException) iOException : null;
        return (sSLException == null || (message = sSLException.getMessage()) == null || !StringsKt.m157980z(message, "I/O error during system call, Software caused connection abort", false, 2, null)) ? false : true;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m106279b(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        return m106278a(iOException) || m106282e(iOException) || m106283f(iOException) || m106281d(iOException) || m106284g(iOException) || m106286i(iOException) || m106288k(iOException) || m106289l(iOException) || m106296s(iOException);
    }

    /* JADX INFO: renamed from: c */
    public static final boolean m106280c(IOException iOException) {
        Throwable cause;
        Intrinsics.m151744j(iOException, "<this>");
        if (Intrinsics.m151739e(iOException.getMessage(), "SSL handshake timed out") || Intrinsics.m151739e(iOException.getMessage(), "connect timed out")) {
            return true;
        }
        Throwable cause2 = iOException.getCause();
        if (Intrinsics.m151739e(cause2 != null ? cause2.getMessage() : null, "isConnected failed: ETIMEDOUT (Connection timed out)")) {
            return true;
        }
        Throwable cause3 = iOException.getCause();
        if (Intrinsics.m151739e((cause3 == null || (cause = cause3.getCause()) == null) ? null : cause.getMessage(), "isConnected failed: ETIMEDOUT (Connection timed out)")) {
            return true;
        }
        List listM108728c = ExceptionExtensionsKt.m108728c(iOException, null, 1, null);
        if ((listM108728c instanceof Collection) && listM108728c.isEmpty()) {
            return true;
        }
        Iterator it = listM108728c.iterator();
        while (it.hasNext()) {
            if (!StringsKt.m157971R((String) it.next(), "failed to connect to", false, 2, null)) {
                String message = iOException.getMessage();
                return message != null && StringsKt.m157980z(message, "I/O error during system call, Connection timed out", false, 2, null);
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m106281d(IOException iOException) {
        Throwable cause;
        Intrinsics.m151744j(iOException, "<this>");
        Throwable cause2 = iOException.getCause();
        return Intrinsics.m151739e((cause2 == null || (cause = cause2.getCause()) == null) ? null : cause.getMessage(), "isConnected failed: ECONNABORTED (Software caused connection abort)") || Intrinsics.m151739e(iOException.getMessage(), "Software caused connection abort");
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m106282e(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        Throwable cause = iOException.getCause();
        SocketException socketException = cause instanceof SocketException ? (SocketException) cause : null;
        return Intrinsics.m151739e(socketException != null ? socketException.getMessage() : null, "Socket closed");
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m106283f(IOException iOException) {
        Throwable cause;
        Intrinsics.m151744j(iOException, "<this>");
        Throwable cause2 = iOException.getCause();
        return Intrinsics.m151739e((cause2 == null || (cause = cause2.getCause()) == null) ? null : cause.getMessage(), "isConnected failed: ECONNREFUSED (Connection refused)");
    }

    /* JADX INFO: renamed from: g */
    public static final boolean m106284g(IOException iOException) {
        Throwable cause;
        String message;
        Intrinsics.m151744j(iOException, "<this>");
        if (Intrinsics.m151739e(iOException.getMessage(), "Connection reset")) {
            return true;
        }
        String message2 = null;
        if ((iOException instanceof SSLException) && (message = iOException.getMessage()) != null && StringsKt.m157980z(message, "I/O error during system call, Connection reset by peer", false, 2, null)) {
            return true;
        }
        Throwable cause2 = iOException.getCause();
        if (cause2 != null && (cause = cause2.getCause()) != null) {
            message2 = cause.getMessage();
        }
        return Intrinsics.m151739e(message2, "isConnected failed: ECONNRESET (Connection reset by peer)");
    }

    /* JADX INFO: renamed from: h */
    public static final boolean m106285h(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        return (iOException instanceof UnknownHostException) || m106287j(iOException) || m106286i(iOException);
    }

    /* JADX INFO: renamed from: i */
    public static final boolean m106286i(IOException iOException) {
        Throwable cause;
        Throwable cause2;
        Intrinsics.m151744j(iOException, "<this>");
        Throwable cause3 = iOException.getCause();
        if (!Intrinsics.m151739e((cause3 == null || (cause2 = cause3.getCause()) == null) ? null : cause2.getMessage(), "connect failed: ENETUNREACH (Network is unreachable)")) {
            Throwable cause4 = iOException.getCause();
            if (!Intrinsics.m151739e((cause4 == null || (cause = cause4.getCause()) == null) ? null : cause.getMessage(), "isConnected failed: ENETUNREACH (Network is unreachable)")) {
                Throwable cause5 = iOException.getCause();
                if (!Intrinsics.m151739e(cause5 != null ? cause5.getMessage() : null, "Network is unreachable") && !Intrinsics.m151739e(iOException.getMessage(), "Network is unreachable")) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: j */
    public static final boolean m106287j(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        Throwable cause = iOException.getCause();
        return Intrinsics.m151739e(cause != null ? cause.getMessage() : null, "android_getaddrinfo failed: EAI_NODATA (No address associated with hostname)");
    }

    /* JADX INFO: renamed from: k */
    public static final boolean m106288k(IOException iOException) {
        Throwable cause;
        Intrinsics.m151744j(iOException, "<this>");
        if (!(iOException instanceof NoRouteToHostException)) {
            Throwable cause2 = iOException.getCause();
            if (!Intrinsics.m151739e((cause2 == null || (cause = cause2.getCause()) == null) ? null : cause.getMessage(), "isConnected failed: EHOSTUNREACH (No route to host)")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    public static final boolean m106289l(IOException iOException) {
        Throwable cause;
        Intrinsics.m151744j(iOException, "<this>");
        Throwable cause2 = iOException.getCause();
        return Intrinsics.m151739e((cause2 == null || (cause = cause2.getCause()) == null) ? null : cause.getMessage(), "connect failed: EACCES (Permission denied)");
    }

    /* JADX INFO: renamed from: m */
    public static final boolean m106290m(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        if (!ArraysKt.m150978h0(new String[]{"Read timed out"}, ExceptionExtensionsKt.m108726a(iOException)) && !m106295r(iOException)) {
            Throwable cause = iOException.getCause();
            if ((!Intrinsics.m151739e(cause != null ? ExceptionExtensionsKt.m108726a(cause) : null, "timeout") || !m106292o(iOException.getCause())) && ((!Intrinsics.m151739e(iOException.getMessage(), "Software caused connection abort") || !m106292o(iOException)) && !m106291n(iOException) && !m106293p(iOException) && (!Intrinsics.m151739e(iOException.getMessage(), "timeout") || !StringsKt.m158007W(ExceptionsKt.m150663b(iOException), "okhttp3.internal.http2.Http2ExchangeCodec.readResponseHeaders", false, 2, null)))) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: n */
    public static final boolean m106291n(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        return Intrinsics.m151739e(iOException.getMessage(), "interrupted") && iOException.getCause() == null && m106292o(iOException);
    }

    /* JADX INFO: renamed from: o */
    private static final boolean m106292o(Throwable th) {
        String strB;
        return (th == null || (strB = ExceptionsKt.m150663b(th)) == null || !StringsKt.m158007W(strB, "okio.AsyncTimeout$source$1.read", false, 2, null)) ? false : true;
    }

    /* JADX INFO: renamed from: p */
    public static final boolean m106293p(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        if (Intrinsics.m151739e(iOException.getMessage(), "timeout")) {
            String[] strArr = {"Socket closed", "socket is closed"};
            Throwable cause = iOException.getCause();
            if (ArraysKt.m150978h0(strArr, cause != null ? cause.getMessage() : null)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    public static final boolean m106294q(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        InterruptedIOException interruptedIOException = iOException instanceof InterruptedIOException ? (InterruptedIOException) iOException : null;
        if (interruptedIOException != null) {
            return m106290m(interruptedIOException) || m106280c(interruptedIOException) || m106297t(interruptedIOException);
        }
        return false;
    }

    /* JADX INFO: renamed from: r */
    public static final boolean m106295r(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        return Intrinsics.m151739e(iOException.getMessage(), "timeout") && iOException.getCause() == null && m106292o(iOException);
    }

    /* JADX INFO: renamed from: s */
    public static final boolean m106296s(IOException iOException) {
        Throwable cause;
        Intrinsics.m151744j(iOException, "<this>");
        if (!Intrinsics.m151739e(iOException.getMessage(), "Unexpected response code for CONNECT: 502")) {
            Throwable cause2 = iOException.getCause();
            if (!Intrinsics.m151739e((cause2 == null || (cause = cause2.getCause()) == null) ? null : cause.getMessage(), "Unexpected response code for CONNECT: 502")) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public static final boolean m106297t(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        return Intrinsics.m151739e(iOException.getMessage(), "interrupted") && iOException.getCause() == null && StringsKt.m158007W(ExceptionsKt.m150663b(iOException), "okio.AsyncTimeout$sink$1.write", false, 2, null);
    }

    /* JADX INFO: renamed from: u */
    public static final String m106298u(IOException iOException, StringResource stringResource, NetworkManager manager, RemoteConfig remoteConfig) {
        String str;
        Intrinsics.m151744j(iOException, "<this>");
        Intrinsics.m151744j(stringResource, "stringResource");
        Intrinsics.m151744j(manager, "manager");
        Intrinsics.m151744j(remoteConfig, "remoteConfig");
        if (!manager.m108359b()) {
            return stringResource.invoke(R.string.f117657W, new Object[0]);
        }
        if (m106281d(iOException)) {
            str = "Software caused connection abort\n";
        } else if (m106283f(iOException)) {
            str = "Connection refused\n";
        } else if (m106280c(iOException)) {
            str = "Connection timed out\n";
        } else if (m106296s(iOException)) {
            str = "Connection error";
        } else if (iOException instanceof SSLHandshakeException) {
            str = "SSL Handshake Error\n" + iOException.getMessage() + "\nSend a screenshot on: " + remoteConfig.mo101051a("mail");
        } else if (m106286i(iOException)) {
            str = "Network is unreachable\n";
        } else {
            str = m106285h(iOException) ? "" : null;
        }
        if (str != null) {
            String str2 = str + "\n" + stringResource.invoke(R.string.f117657W, new Object[0]);
            if (str2 != null) {
                return str2;
            }
        }
        if (m106279b(iOException)) {
            return stringResource.invoke(R.string.f117548J7, new Object[0]) + " " + stringResource.invoke(R.string.f117494D7, new Object[0]);
        }
        if (m106294q(iOException)) {
            return stringResource.invoke(R.string.f117795k7, new Object[0]) + stringResource.invoke(R.string.f117494D7, new Object[0]);
        }
        if (!(iOException instanceof EOFException)) {
            return iOException.getClass().getSimpleName() + ": " + iOException.getMessage();
        }
        String message = iOException.getMessage();
        if (message != null && StringsKt.m157971R(message, " End of input at line 1 column 1 path $", false, 2, null)) {
            String str3 = String.format(stringResource.invoke(R.string.f117761h0, new Object[0]), Arrays.copyOf(new Object[]{remoteConfig.mo101051a("mail")}, 1));
            Intrinsics.m151743i(str3, "format(...)");
            return str3;
        }
        return iOException.getClass().getSimpleName() + ": " + iOException.getMessage();
    }

    /* JADX INFO: renamed from: v */
    public static final boolean m106299v(IOException iOException) {
        Intrinsics.m151744j(iOException, "<this>");
        String message = iOException.getMessage();
        return message != null && StringsKt.m157971R(message, "unexpected end of stream on ", false, 2, null);
    }
}
