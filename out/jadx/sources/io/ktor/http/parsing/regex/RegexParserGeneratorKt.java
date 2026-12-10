package io.ktor.http.parsing.regex;

import com.json.C14170v8;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.http.parsing.AnyOfGrammar;
import io.ktor.http.parsing.AtLeastOne;
import io.ktor.http.parsing.ComplexGrammar;
import io.ktor.http.parsing.Grammar;
import io.ktor.http.parsing.ManyGrammar;
import io.ktor.http.parsing.MaybeGrammar;
import io.ktor.http.parsing.NamedGrammar;
import io.ktor.http.parsing.OrGrammar;
import io.ktor.http.parsing.Parser;
import io.ktor.http.parsing.RangeGrammar;
import io.ktor.http.parsing.RawGrammar;
import io.ktor.http.parsing.SimpleGrammar;
import io.ktor.http.parsing.StringGrammar;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes.dex */
@Metadata(m150670d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010!\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001aA\u0010\r\u001a\u00020\f*\u00020\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a5\u0010\u0012\u001a\u00020\u0011*\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00042\u0006\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m150671d2 = {"Lio/ktor/http/parsing/Grammar;", "Lio/ktor/http/parsing/Parser;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lio/ktor/http/parsing/Grammar;)Lio/ktor/http/parsing/Parser;", "", "", "", "", "groups", "offset", "", "shouldGroup", "Lio/ktor/http/parsing/regex/GrammarRegex;", "c", "(Lio/ktor/http/parsing/Grammar;Ljava/util/Map;IZ)Lio/ktor/http/parsing/regex/GrammarRegex;", C14170v8.h.f104159W, "value", "", "a", "(Ljava/util/Map;Ljava/lang/String;I)V", "ktor-http"}, m150672k = 2, m150673mv = {1, 7, 1}, m150675xi = 48)
public final class RegexParserGeneratorKt {
    /* JADX INFO: renamed from: a */
    private static final void m147517a(Map map, String str, int i3) {
        if (!map.containsKey(str)) {
            map.put(str, new ArrayList());
        }
        Integer numValueOf = Integer.valueOf(i3);
        Object obj = map.get(str);
        Intrinsics.m151741g(obj);
        ((Collection) obj).add(numValueOf);
    }

    /* JADX INFO: renamed from: b */
    public static final Parser m147518b(Grammar grammar) {
        Intrinsics.m151744j(grammar, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        return new RegexParser(new Regex(m147520d(grammar, linkedHashMap, 0, false, 6, null).getRegex()), linkedHashMap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: c */
    private static final GrammarRegex m147519c(Grammar grammar, Map map, int i3, boolean z2) {
        char c3;
        if (grammar instanceof StringGrammar) {
            return new GrammarRegex(Regex.INSTANCE.m157918c(((StringGrammar) grammar).getValue()), 0, false, 6, null);
        }
        if (grammar instanceof RawGrammar) {
            return new GrammarRegex(((RawGrammar) grammar).getValue(), 0, false, 6, null);
        }
        if (grammar instanceof NamedGrammar) {
            NamedGrammar namedGrammar = (NamedGrammar) grammar;
            GrammarRegex grammarRegexM147520d = m147520d(namedGrammar.getGrammar(), map, i3 + 1, false, 4, null);
            m147517a(map, namedGrammar.getName(), i3);
            return new GrammarRegex(grammarRegexM147520d.getRegex(), grammarRegexM147520d.getGroupsCount(), true);
        }
        if (grammar instanceof ComplexGrammar) {
            StringBuilder sb = new StringBuilder();
            int groupsCount = z2 ? i3 + 1 : i3;
            int i4 = 0;
            for (Object obj : ((ComplexGrammar) grammar).getGrammars()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.m151052x();
                }
                GrammarRegex grammarRegexM147519c = m147519c((Grammar) obj, map, groupsCount, true);
                if (i4 != 0 && (grammar instanceof OrGrammar)) {
                    sb.append("|");
                }
                sb.append(grammarRegexM147519c.getRegex());
                groupsCount += grammarRegexM147519c.getGroupsCount();
                i4 = i5;
            }
            int i6 = groupsCount - i3;
            if (z2) {
                i6--;
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "expression.toString()");
            return new GrammarRegex(string, i6, z2);
        }
        if (grammar instanceof SimpleGrammar) {
            if (grammar instanceof MaybeGrammar) {
                c3 = '?';
            } else if (grammar instanceof ManyGrammar) {
                c3 = '*';
            } else {
                if (!(grammar instanceof AtLeastOne)) {
                    throw new IllegalStateException(("Unsupported simple grammar element: " + grammar).toString());
                }
                c3 = '+';
            }
            GrammarRegex grammarRegexM147519c2 = m147519c(((SimpleGrammar) grammar).getGrammar(), map, i3, true);
            return new GrammarRegex(grammarRegexM147519c2.getRegex() + c3, grammarRegexM147519c2.getGroupsCount(), false, 4, null);
        }
        if (grammar instanceof AnyOfGrammar) {
            return new GrammarRegex('[' + Regex.INSTANCE.m157918c(((AnyOfGrammar) grammar).getValue()) + ']', 0, false, 6, null);
        }
        if (!(grammar instanceof RangeGrammar)) {
            throw new IllegalStateException(("Unsupported grammar element: " + grammar).toString());
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append('[');
        RangeGrammar rangeGrammar = (RangeGrammar) grammar;
        sb2.append(rangeGrammar.getFrom());
        sb2.append('-');
        sb2.append(rangeGrammar.getTo());
        sb2.append(']');
        return new GrammarRegex(sb2.toString(), 0, false, 6, null);
    }

    /* JADX INFO: renamed from: d */
    static /* synthetic */ GrammarRegex m147520d(Grammar grammar, Map map, int i3, boolean z2, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 1;
        }
        if ((i4 & 4) != 0) {
            z2 = false;
        }
        return m147519c(grammar, map, i3, z2);
    }
}
