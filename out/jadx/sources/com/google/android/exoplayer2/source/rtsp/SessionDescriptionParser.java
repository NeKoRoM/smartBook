package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.applovin.exoplayer2.common.base.Ascii;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Strings;
import com.json.InterfaceC13347c3;
import com.json.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes8.dex */
@Deprecated
final class SessionDescriptionParser {

    /* JADX INFO: renamed from: a */
    private static final Pattern f78487a = Pattern.compile("([a-z])=\\s?(.+)");

    /* JADX INFO: renamed from: b */
    private static final Pattern f78488b = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::(.*))?");

    /* JADX INFO: renamed from: c */
    private static final Pattern f78489c = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");

    /* JADX INFO: renamed from: a */
    private static void m72113a(SessionDescription.Builder builder, MediaDescription.Builder builder2) throws ParserException {
        try {
            builder.m72101n(builder2.m71815j());
        } catch (IllegalArgumentException | IllegalStateException e3) {
            throw ParserException.m67976c(null, e3);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:57:0x00e9  */
    /* JADX INFO: renamed from: b */
    public static SessionDescription m72114b(String str) throws ParserException {
        byte b3;
        SessionDescription.Builder builder = new SessionDescription.Builder();
        MediaDescription.Builder builderM72115c = null;
        for (String str2 : RtspMessageUtil.m72080s(str)) {
            if (!"".equals(str2)) {
                Matcher matcher = f78487a.matcher(str2);
                if (!matcher.matches()) {
                    throw ParserException.m67976c("Malformed SDP line: " + str2, null);
                }
                String str3 = (String) Assertions.m73586e(matcher.group(1));
                String str4 = (String) Assertions.m73586e(matcher.group(2));
                switch (str3.hashCode()) {
                    case 97:
                        if (str3.equals("a")) {
                            b3 = Ascii.f52493VT;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 98:
                        if (str3.equals(DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B)) {
                            b3 = 8;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 99:
                        if (str3.equals("c")) {
                            b3 = 7;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 100:
                    case 102:
                    case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_SUCCESS /* 103 */:
                    case 104:
                    case 106:
                    case 108:
                    case InterfaceC13347c3.d.b.INSTANCE_LOAD_FAILED_INIT_IN_PROGRESS /* 110 */:
                    case 113:
                    case 119:
                    case 120:
                    case 121:
                    default:
                        b3 = -1;
                        break;
                    case 101:
                        if (str3.equals("e")) {
                            b3 = 5;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 105:
                        if (str3.equals("i")) {
                            b3 = 3;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 107:
                        if (str3.equals(CampaignEx.JSON_KEY_AD_K)) {
                            b3 = 10;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case InterfaceC13347c3.d.b.INSTANCE_SUCCESSFUL_RECOVERY_ERROR /* 109 */:
                        if (str3.equals("m")) {
                            b3 = Ascii.f52482FF;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case InterfaceC13347c3.d.b.INSTANCE_AUCTION_RESPONSE_WATERFALL /* 111 */:
                        if (str3.equals("o")) {
                            b3 = 1;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case InterfaceC13347c3.d.b.INSTANCE_DESTROYED /* 112 */:
                        if (str3.equals(TtmlNode.TAG_P)) {
                            b3 = 6;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case IronSourceConstants.FIRST_INSTANCE_RESULT /* 114 */:
                        if (str3.equals("r")) {
                            b3 = Ascii.f52480CR;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case io.appmetrica.analytics.BuildConfig.API_LEVEL /* 115 */:
                        if (str3.equals("s")) {
                            b3 = 2;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 116:
                        if (str3.equals("t")) {
                            b3 = 9;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 117:
                        if (str3.equals("u")) {
                            b3 = 4;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 118:
                        if (str3.equals("v")) {
                            b3 = 0;
                        } else {
                            b3 = -1;
                        }
                        break;
                    case 122:
                        if (str3.equals("z")) {
                            b3 = Ascii.f52490SO;
                        } else {
                            b3 = -1;
                        }
                        break;
                }
                switch (b3) {
                    case 0:
                        if (!"0".equals(str4)) {
                            throw ParserException.m67976c(String.format("SDP version %s is not supported.", str4), null);
                        }
                        break;
                        break;
                    case 1:
                        builder.m72107t(str4);
                        break;
                    case 2:
                        builder.m72110w(str4);
                        break;
                    case 3:
                        if (builderM72115c == null) {
                            builder.m72109v(str4);
                        } else {
                            builderM72115c.m71819p(str4);
                        }
                        break;
                    case 4:
                        builder.m72112y(Uri.parse(str4));
                        break;
                    case 5:
                        builder.m72105r(str4);
                        break;
                    case 6:
                        builder.m72108u(str4);
                        break;
                    case 7:
                        if (builderM72115c == null) {
                            builder.m72104q(str4);
                        } else {
                            builderM72115c.m71817n(str4);
                        }
                        break;
                    case 8:
                        String[] strArrM73998U0 = Util.m73998U0(str4, ":\\s?");
                        Assertions.m73582a(strArrM73998U0.length == 2);
                        int i3 = Integer.parseInt(strArrM73998U0[1]);
                        if (builderM72115c == null) {
                            builder.m72103p(i3 * 1000);
                        } else {
                            builderM72115c.m71816m(i3 * 1000);
                        }
                        break;
                    case 9:
                        builder.m72111x(str4);
                        break;
                    case 10:
                        if (builderM72115c == null) {
                            builder.m72106s(str4);
                        } else {
                            builderM72115c.m71818o(str4);
                        }
                        break;
                    case 11:
                        Matcher matcher2 = f78488b.matcher(str4);
                        if (!matcher2.matches()) {
                            throw ParserException.m67976c("Malformed Attribute line: " + str2, null);
                        }
                        String str5 = (String) Assertions.m73586e(matcher2.group(1));
                        String strM79368d = Strings.m79368d(matcher2.group(2));
                        if (builderM72115c == null) {
                            builder.m72100m(str5, strM79368d);
                        } else {
                            builderM72115c.m71814i(str5, strM79368d);
                        }
                        break;
                        break;
                    case 12:
                        if (builderM72115c != null) {
                            m72113a(builder, builderM72115c);
                        }
                        builderM72115c = m72115c(str4);
                        break;
                }
            }
        }
        if (builderM72115c != null) {
            m72113a(builder, builderM72115c);
        }
        try {
            return builder.m72102o();
        } catch (IllegalArgumentException | IllegalStateException e3) {
            throw ParserException.m67976c(null, e3);
        }
    }

    /* JADX INFO: renamed from: c */
    private static MediaDescription.Builder m72115c(String str) throws ParserException {
        Matcher matcher = f78489c.matcher(str);
        if (!matcher.matches()) {
            throw ParserException.m67976c("Malformed SDP media description line: " + str, null);
        }
        try {
            return new MediaDescription.Builder((String) Assertions.m73586e(matcher.group(1)), Integer.parseInt((String) Assertions.m73586e(matcher.group(2))), (String) Assertions.m73586e(matcher.group(3)), Integer.parseInt((String) Assertions.m73586e(matcher.group(4))));
        } catch (NumberFormatException e3) {
            throw ParserException.m67976c("Malformed SDP media description line: " + str, e3);
        }
    }
}
