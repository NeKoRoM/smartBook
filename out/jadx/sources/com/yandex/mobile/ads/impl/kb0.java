package com.yandex.mobile.ads.impl;

import com.json.C13832nb;
import com.json.C14170v8;
import com.kursx.smartbook.p211db.model.Word;
import com.mbridge.msdk.playercommon.exoplayer2.C16907C;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.net.URLDecoder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes2.dex */
@SourceDebugExtension
public final class kb0 {

    /* JADX INFO: renamed from: a */
    @NotNull
    private static final Charset f154570a = Charsets.ISO_8859_1;

    /* JADX INFO: renamed from: b */
    public static final /* synthetic */ int f154571b = 0;

    /* JADX INFO: renamed from: com.yandex.mobile.ads.impl.kb0$a */
    /* JADX INFO: loaded from: classes4.dex */
    public interface InterfaceC21919a<T> {
        @Nullable
        /* JADX INFO: renamed from: a */
        T mo138117a(@NotNull String str);
    }

    @JvmStatic
    @Nullable
    /* JADX INFO: renamed from: a */
    public static final String m138112a(@Nullable Map<String, String> map, @NotNull rd0 httpHeader) {
        Intrinsics.m151744j(httpHeader, "httpHeader");
        if (map != null) {
            return map.get(httpHeader.m140294a());
        }
        return null;
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final Charset m138113a(@Nullable Map<String, String> map) {
        List listN;
        List listN2;
        if (map == null) {
            return f154570a;
        }
        String str = map.get("Content-Type");
        if (str != null) {
            List listM157915n = new Regex(Word.TAGS_SPLITTER).m157915n(str, 0);
            if (listM157915n.isEmpty()) {
                listN = CollectionsKt.m151042n();
                break;
            }
            ListIterator listIterator = listM157915n.listIterator(listM157915n.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listN = CollectionsKt.m151042n();
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    listN = CollectionsKt.m151119f1(listM157915n, listIterator.nextIndex() + 1);
                    break;
                }
            }
            String[] strArr = (String[]) listN.toArray(new String[0]);
            int length = strArr.length;
            for (int i3 = 1; i3 < length; i3++) {
                String str2 = strArr[i3];
                int length2 = str2.length() - 1;
                int i4 = 0;
                boolean z2 = false;
                while (i4 <= length2) {
                    boolean z3 = Intrinsics.m151746l(str2.charAt(!z2 ? i4 : length2), 32) <= 0;
                    if (z2) {
                        if (!z3) {
                            break;
                        }
                        length2--;
                    } else if (z3) {
                        i4++;
                    } else {
                        z2 = true;
                    }
                }
                List listM157915n2 = new Regex(C14170v8.i.f104242b).m157915n(str2.subSequence(i4, length2 + 1).toString(), 0);
                if (listM157915n2.isEmpty()) {
                    listN2 = CollectionsKt.m151042n();
                    break;
                }
                ListIterator listIterator2 = listM157915n2.listIterator(listM157915n2.size());
                while (true) {
                    if (!listIterator2.hasPrevious()) {
                        listN2 = CollectionsKt.m151042n();
                        break;
                    }
                    if (((String) listIterator2.previous()).length() != 0) {
                        listN2 = CollectionsKt.m151119f1(listM157915n2, listIterator2.nextIndex() + 1);
                        break;
                    }
                }
                String[] strArr2 = (String[]) listN2.toArray(new String[0]);
                if (strArr2.length == 2 && Intrinsics.m151739e(strArr2[0], C13832nb.f102271M)) {
                    Charset charsetForName = Charset.forName(strArr2[1]);
                    Intrinsics.m151743i(charsetForName, "forName(...)");
                    return charsetForName;
                }
            }
        }
        return f154570a;
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: a */
    public static final ArrayList m138114a(@NotNull Map responseHeaders, @NotNull rd0 header, @NotNull InterfaceC21919a parser) {
        List listN;
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(header, "header");
        Intrinsics.m151744j(parser, "parser");
        ArrayList arrayList = new ArrayList();
        String strM138112a = m138112a(responseHeaders, header);
        if (strM138112a != null && strM138112a.length() != 0) {
            List listM157915n = new Regex(StringUtils.COMMA).m157915n(strM138112a, 0);
            if (listM157915n.isEmpty()) {
                listN = CollectionsKt.m151042n();
                break;
            }
            ListIterator listIterator = listM157915n.listIterator(listM157915n.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    listN = CollectionsKt.m151042n();
                    break;
                }
                if (((String) listIterator.previous()).length() != 0) {
                    listN = CollectionsKt.m151119f1(listM157915n, listIterator.nextIndex() + 1);
                    break;
                }
            }
            for (String str : (String[]) listN.toArray(new String[0])) {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    int length = str.length() - 1;
                    int i3 = 0;
                    boolean z2 = false;
                    while (i3 <= length) {
                        boolean z3 = Intrinsics.m151746l(str.charAt(!z2 ? i3 : length), 32) <= 0;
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
                    String strDecode = URLDecoder.decode(str.subSequence(i3, length + 1).toString(), C16907C.UTF8_NAME);
                    Intrinsics.m151741g(strDecode);
                    Object objMo138117a = parser.mo138117a(strDecode);
                    if (objMo138117a != null) {
                        arrayList.add(objMo138117a);
                    } else {
                        objMo138117a = null;
                    }
                    Result.m150685b(objMo138117a);
                } catch (Throwable th) {
                    Result.Companion companion2 = Result.INSTANCE;
                    Result.m150685b(ResultKt.m150694a(th));
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: b */
    public static int m138115b(Map map, rd0 httpHeader) {
        Intrinsics.m151744j(httpHeader, "httpHeader");
        String strM138112a = m138112a(map, httpHeader);
        int i3 = C21850j9.f154107b;
        if (strM138112a != null) {
            try {
                return Integer.parseInt(strM138112a);
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    @JvmStatic
    @NotNull
    /* JADX INFO: renamed from: c */
    public static final ArrayList m138116c(@NotNull Map responseHeaders, @NotNull rd0 header) {
        Intrinsics.m151744j(responseHeaders, "responseHeaders");
        Intrinsics.m151744j(header, "header");
        return m138114a(responseHeaders, header, new lb0());
    }
}
