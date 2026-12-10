package com.ichi2.anki.api;

import android.text.Html;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import java.math.BigInteger;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes8.dex */
@Metadata(m150670d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\n\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0010\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\t\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\u00052\u0010\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\r\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0010\u0010\u000bJ\u0017\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00052\u0006\u0010\u0019\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001a\u0010\u0017R\u001c\u0010\u001e\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u001c\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001dR\u001c\u0010 \u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR\u001c\u0010!\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u001dR\u001c\u0010\"\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u001c\u0010$\u001a\n \u001c*\u0004\u0018\u00010\u00050\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010#¨\u0006%"}, m150671d2 = {"Lcom/ichi2/anki/api/Utils;", "", "<init>", "()V", "", "", "list", "c", "([Ljava/lang/String;)Ljava/lang/String;", "fields", "e", "(Ljava/lang/String;)[Ljava/lang/String;", "", "tags", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/util/Set;)Ljava/lang/String;", "f", "data", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;)J", "s", "h", "(Ljava/lang/String;)Ljava/lang/String;", "g", "html", "a", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "stylePattern", "scriptPattern", "tagPattern", "imgPattern", "htmlEntitiesPattern", "Ljava/lang/String;", "FIELD_SEPARATOR", "anki_release"}, m150672k = 1, m150673mv = {2, 0, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Utils {

    /* JADX INFO: renamed from: a */
    public static final Utils f95322a = new Utils();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private static final Pattern stylePattern = Pattern.compile("(?s)<style.*?>.*?</style>");

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private static final Pattern scriptPattern = Pattern.compile("(?s)<script.*?>.*?</script>");

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private static final Pattern tagPattern = Pattern.compile("<.*?>");

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private static final Pattern imgPattern = Pattern.compile("<img src=[\"']?([^\"'>]+)[\"']? ?/?>");

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private static final Pattern htmlEntitiesPattern = Pattern.compile("&#?\\w+;");

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private static final String FIELD_SEPARATOR = Character.toString(31);

    private Utils() {
    }

    /* JADX INFO: renamed from: a */
    private final String m90631a(String html) {
        Matcher matcher = htmlEntitiesPattern.matcher(StringsKt.m157963J(html, "&nbsp;", " ", false, 4, null));
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            matcher.appendReplacement(stringBuffer, Html.fromHtml(matcher.group()).toString());
        }
        matcher.appendTail(stringBuffer);
        String string = stringBuffer.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public static final long m90632b(String data) {
        Intrinsics.m151744j(data, "data");
        String strM90638h = f95322a.m90638h(data);
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA1");
            Charset charsetForName = Charset.forName(C16907C.UTF8_NAME);
            Intrinsics.m151743i(charsetForName, "forName(...)");
            byte[] bytes = strM90638h.getBytes(charsetForName);
            Intrinsics.m151743i(bytes, "getBytes(...)");
            String string = new BigInteger(1, messageDigest.digest(bytes)).toString(16);
            if (string.length() < 40) {
                String strSubstring = "0000000000000000000000000000000000000000".substring(0, 40 - string.length());
                Intrinsics.m151743i(strSubstring, "substring(...)");
                string = strSubstring + string;
            }
            Intrinsics.m151741g(string);
            String strSubstring2 = string.substring(0, 8);
            Intrinsics.m151743i(strSubstring2, "substring(...)");
            return Long.valueOf(strSubstring2, 16).longValue();
        } catch (Exception e3) {
            throw new IllegalStateException("Error making field checksum with SHA1 algorithm and UTF-8 encoding", e3);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m90633c(String[] list) {
        if (list != null) {
            return TextUtils.join("\u001f", list);
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    public static final String m90634d(Set tags) {
        if (tags == null || tags.isEmpty()) {
            return "";
        }
        Iterator it = tags.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Intrinsics.m151741g(str);
            new Regex(" ").m157912j(str, "_");
        }
        String strJoin = TextUtils.join(" ", tags);
        Intrinsics.m151743i(strJoin, "join(...)");
        return strJoin;
    }

    /* JADX INFO: renamed from: e */
    public static final String[] m90635e(String fields) {
        List listN;
        Intrinsics.m151744j(fields, "fields");
        String FIELD_SEPARATOR2 = FIELD_SEPARATOR;
        Intrinsics.m151743i(FIELD_SEPARATOR2, "FIELD_SEPARATOR");
        List listM157915n = new Regex(FIELD_SEPARATOR2).m157915n(fields, 0);
        if (listM157915n.isEmpty()) {
            listN = CollectionsKt.m151042n();
        } else {
            ListIterator listIterator = listM157915n.listIterator(listM157915n.size());
            while (listIterator.hasPrevious()) {
                if (((String) listIterator.previous()).length() != 0) {
                    listN = CollectionsKt.m151119f1(listM157915n, listIterator.nextIndex() + 1);
                }
            }
            listN = CollectionsKt.m151042n();
        }
        return (String[]) listN.toArray(new String[0]);
    }

    /* JADX INFO: renamed from: f */
    public static final String[] m90636f(String tags) {
        Intrinsics.m151744j(tags, "tags");
        int length = tags.length() - 1;
        int i3 = 0;
        boolean z2 = false;
        while (i3 <= length) {
            boolean z3 = Intrinsics.m151746l(tags.charAt(!z2 ? i3 : length), 32) <= 0;
            if (z2) {
                if (!z3) {
                    break;
                }
                length--;
            } else if (z3) {
                i3++;
            } else {
                z2 = true;
            }
        }
        return (String[]) new Regex("\\s+").m157915n(tags.subSequence(i3, length + 1).toString(), 0).toArray(new String[0]);
    }

    /* JADX INFO: renamed from: g */
    private final String m90637g(String s2) {
        String strReplaceAll = tagPattern.matcher(scriptPattern.matcher(stylePattern.matcher(s2).replaceAll("")).replaceAll("")).replaceAll("");
        Intrinsics.m151741g(strReplaceAll);
        return m90631a(strReplaceAll);
    }

    /* JADX INFO: renamed from: h */
    private final String m90638h(String s2) {
        String strReplaceAll = imgPattern.matcher(s2).replaceAll(" $1 ");
        Intrinsics.m151743i(strReplaceAll, "replaceAll(...)");
        return m90637g(strReplaceAll);
    }
}
