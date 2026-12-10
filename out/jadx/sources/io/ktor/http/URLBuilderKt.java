package io.ktor.http;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.services.UnityAdsConstants;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes13.dex */
@Metadata(m150670d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a)\u0010\u0005\u001a\u00028\u0000\"\f\b\u0000\u0010\u0002*\u00060\u0000j\u0002`\u0001*\u00020\u00032\u0006\u0010\u0004\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\u000b\u001a\u00020\n*\u00060\u0000j\u0002`\u00012\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a'\u0010\u000e\u001a\u00020\n*\u00060\u0000j\u0002`\u00012\u0006\u0010\t\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\f\u001a\u0011\u0010\u000f\u001a\u00020\u0003*\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0019\u0010\u0012\u001a\u00020\u0007*\b\u0012\u0004\u0012\u00020\u00070\u0011H\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\\\u0010\u001b\u001a\u00020\n*\u00020\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00072\u0019\b\u0002\u0010\u001a\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u0018¢\u0006\u0002\b\u0019¢\u0006\u0004\b\u001b\u0010\u001c\"\u0018\u0010\u001f\u001a\u00020\u0007*\u00020\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0015\u0010!\u001a\u00020\u0007*\u00020\u00038F¢\u0006\u0006\u001a\u0004\b \u0010\u001e\"(\u0010\r\u001a\u00020\u0007*\u00020\u00032\u0006\u0010\"\u001a\u00020\u00078F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b#\u0010\u001e\"\u0004\b$\u0010%¨\u0006&"}, m150671d2 = {"Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "A", "Lio/ktor/http/URLBuilder;", "out", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Lio/ktor/http/URLBuilder;Ljava/lang/Appendable;)Ljava/lang/Appendable;", "", "encodedUser", "host", "", "c", "(Ljava/lang/Appendable;Ljava/lang/String;Ljava/lang/String;)V", "encodedPath", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "e", "(Lio/ktor/http/URLBuilder;)Lio/ktor/http/URLBuilder;", "", "i", "(Ljava/util/List;)Ljava/lang/String;", "scheme", "", "port", "path", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "block", "j", "(Lio/ktor/http/URLBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "h", "(Lio/ktor/http/URLBuilder;)Ljava/lang/String;", "encodedUserAndPassword", "f", "authority", "value", "g", CampaignEx.JSON_KEY_AD_K, "(Lio/ktor/http/URLBuilder;Ljava/lang/String;)V", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class URLBuilderKt {
    /* JADX INFO: renamed from: b */
    private static final void m147211b(Appendable appendable, String str, String str2) throws IOException {
        appendable.append("://");
        appendable.append(str);
        if (!StringsKt.m158002T0(str2, '/', false, 2, null)) {
            appendable.append('/');
        }
        appendable.append(str2);
    }

    /* JADX INFO: renamed from: c */
    private static final void m147212c(Appendable appendable, String str, String str2) throws IOException {
        appendable.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        appendable.append(str);
        appendable.append(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final Appendable m147213d(URLBuilder uRLBuilder, Appendable appendable) throws IOException {
        appendable.append(uRLBuilder.getProtocol().getName());
        String name = uRLBuilder.getProtocol().getName();
        if (Intrinsics.m151739e(name, C14170v8.h.f104164b)) {
            m147211b(appendable, uRLBuilder.getHost(), m147216g(uRLBuilder));
            return appendable;
        }
        if (Intrinsics.m151739e(name, "mailto")) {
            m147212c(appendable, m147217h(uRLBuilder), uRLBuilder.getHost());
            return appendable;
        }
        appendable.append("://");
        appendable.append(m147215f(uRLBuilder));
        URLUtilsKt.m147251e(appendable, m147216g(uRLBuilder), uRLBuilder.getEncodedParameters(), uRLBuilder.getTrailingQuery());
        if (uRLBuilder.getEncodedFragment().length() > 0) {
            appendable.append('#');
            appendable.append(uRLBuilder.getEncodedFragment());
        }
        return appendable;
    }

    /* JADX INFO: renamed from: e */
    public static final URLBuilder m147214e(URLBuilder uRLBuilder) {
        Intrinsics.m151744j(uRLBuilder, "<this>");
        return URLUtilsKt.m147256j(new URLBuilder(null, null, 0, null, null, null, null, null, false, 511, null), uRLBuilder);
    }

    /* JADX INFO: renamed from: f */
    public static final String m147215f(URLBuilder uRLBuilder) {
        Intrinsics.m151744j(uRLBuilder, "<this>");
        StringBuilder sb = new StringBuilder();
        sb.append(m147217h(uRLBuilder));
        sb.append(uRLBuilder.getHost());
        if (uRLBuilder.getPort() != 0 && uRLBuilder.getPort() != uRLBuilder.getProtocol().getDefaultPort()) {
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(String.valueOf(uRLBuilder.getPort()));
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: g */
    public static final String m147216g(URLBuilder uRLBuilder) {
        Intrinsics.m151744j(uRLBuilder, "<this>");
        return m147218i(uRLBuilder.getEncodedPathSegments());
    }

    /* JADX INFO: renamed from: h */
    public static final String m147217h(URLBuilder uRLBuilder) {
        Intrinsics.m151744j(uRLBuilder, "<this>");
        StringBuilder sb = new StringBuilder();
        URLUtilsKt.m147253g(sb, uRLBuilder.getEncodedUser(), uRLBuilder.getEncodedPassword());
        String string = sb.toString();
        Intrinsics.m151743i(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    /* JADX INFO: renamed from: i */
    private static final String m147218i(List list) {
        if (list.isEmpty()) {
            return "";
        }
        if (list.size() == 1) {
            return ((CharSequence) CollectionsKt.m151148u0(list)).length() == 0 ? UnityAdsConstants.DefaultUrls.AD_ASSET_PATH : (String) CollectionsKt.m151148u0(list);
        }
        return CollectionsKt.m151091E0(list, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH, null, null, 0, null, null, 62, null);
    }

    /* JADX INFO: renamed from: j */
    public static final void m147219j(URLBuilder uRLBuilder, String str, String str2, Integer num, String str3, Function1 block) {
        Intrinsics.m151744j(uRLBuilder, "<this>");
        Intrinsics.m151744j(block, "block");
        if (str != null) {
            uRLBuilder.m147207y(URLProtocol.INSTANCE.m147240a(str));
        }
        if (str2 != null) {
            uRLBuilder.m147205w(str2);
        }
        if (num != null) {
            uRLBuilder.m147206x(num.intValue());
        }
        if (str3 != null) {
            m147220k(uRLBuilder, str3);
        }
        block.invoke(uRLBuilder);
    }

    /* JADX INFO: renamed from: k */
    public static final void m147220k(URLBuilder uRLBuilder, String value) {
        List listM147225d;
        Intrinsics.m151744j(uRLBuilder, "<this>");
        Intrinsics.m151744j(value, "value");
        if (StringsKt.m158041n0(value)) {
            listM147225d = CollectionsKt.m151042n();
        } else {
            listM147225d = Intrinsics.m151739e(value, UnityAdsConstants.DefaultUrls.AD_ASSET_PATH) ? URLParserKt.m147225d() : CollectionsKt.m151143r1(StringsKt.m157994N0(value, new char[]{'/'}, false, 0, 6, null));
        }
        uRLBuilder.m147203u(listM147225d);
    }
}
