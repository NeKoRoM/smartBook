package kotlin.text;

import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(m150670d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\b\u0018\u0000 \u00172\u00060\u0001j\u0002`\u0002:\u0002-.B\u0011\b\u0001\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006B\u0011\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\u0005\u0010\tB\u001f\b\u0016\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\u0005\u0010\rJ\u0018\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0086\u0004¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0013\u0010\u0012J!\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0017\u0010\u0018J%\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00160\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001c\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b\u001f\u0010 J)\u0010#\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u000e0!¢\u0006\u0004\b#\u0010$J\u001d\u0010%\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u0007¢\u0006\u0004\b%\u0010 J%\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00070'2\u0006\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010&\u001a\u00020\u0014¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\u0007H\u0016¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010,¨\u0006/"}, m150671d2 = {"Lkotlin/text/Regex;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", "Ljava/util/regex/Pattern;", "nativePattern", "<init>", "(Ljava/util/regex/Pattern;)V", "", "pattern", "(Ljava/lang/String;)V", "", "Lkotlin/text/RegexOption;", "options", "(Ljava/lang/String;Ljava/util/Set;)V", "", "input", "", "i", "(Ljava/lang/CharSequence;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "", "startIndex", "Lkotlin/text/MatchResult;", "c", "(Ljava/lang/CharSequence;I)Lkotlin/text/MatchResult;", "Lkotlin/sequences/Sequence;", "e", "(Ljava/lang/CharSequence;I)Lkotlin/sequences/Sequence;", "g", "(Ljava/lang/CharSequence;)Lkotlin/text/MatchResult;", "replacement", "j", "(Ljava/lang/CharSequence;Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/Function1;", "transform", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "m", "limit", "", C13832nb.f102296q, "(Ljava/lang/CharSequence;I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "Ljava/util/regex/Pattern;", "Companion", "Serialized", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
@SourceDebugExtension
public final class Regex implements Serializable {

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final Pattern nativePattern;

    /* JADX INFO: loaded from: classes7.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m150671d2 = {"Lkotlin/text/Regex$Companion;", "", "<init>", "()V", "", "flags", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(I)I", "", "literal", "c", "(Ljava/lang/String;)Ljava/lang/String;", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final int m157917b(int flags) {
            return (flags & 2) != 0 ? flags | 64 : flags;
        }

        /* JADX INFO: renamed from: c */
        public final String m157918c(String literal) {
            Intrinsics.m151744j(literal, "literal");
            String strQuote = Pattern.quote(literal);
            Intrinsics.m151743i(strQuote, "quote(...)");
            return strQuote;
        }
    }

    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u0000 \u00032\u00060\u0001j\u0002`\u0002:\u0001\u0004¨\u0006\u0005"}, m150671d2 = {"Lkotlin/text/Regex$Serialized;", "Ljava/io/Serializable;", "Lkotlin/io/Serializable;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Companion", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
    private static final class Serialized implements Serializable {
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String pattern) {
        Intrinsics.m151744j(pattern, "pattern");
        Pattern patternCompile = Pattern.compile(pattern);
        Intrinsics.m151743i(patternCompile, "compile(...)");
        this(patternCompile);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Regex(String pattern, Set options) {
        Intrinsics.m151744j(pattern, "pattern");
        Intrinsics.m151744j(options, "options");
        Pattern patternCompile = Pattern.compile(pattern, INSTANCE.m157917b(RegexKt.m157931j(options)));
        Intrinsics.m151743i(patternCompile, "compile(...)");
        this(patternCompile);
    }

    public Regex(Pattern nativePattern) {
        Intrinsics.m151744j(nativePattern, "nativePattern");
        this.nativePattern = nativePattern;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ MatchResult m157905d(Regex regex, CharSequence charSequence, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return regex.m157908c(charSequence, i3);
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ Sequence m157906f(Regex regex, CharSequence charSequence, int i3, int i4, Object obj) {
        if ((i4 & 2) != 0) {
            i3 = 0;
        }
        return regex.m157909e(charSequence, i3);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m157907b(CharSequence input) {
        Intrinsics.m151744j(input, "input");
        return this.nativePattern.matcher(input).find();
    }

    /* JADX INFO: renamed from: c */
    public final MatchResult m157908c(CharSequence input, int startIndex) {
        Intrinsics.m151744j(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        Intrinsics.m151743i(matcher, "matcher(...)");
        return RegexKt.m157927f(matcher, startIndex, input);
    }

    /* JADX INFO: renamed from: e */
    public final Sequence m157909e(final CharSequence input, final int startIndex) {
        Intrinsics.m151744j(input, "input");
        if (startIndex >= 0 && startIndex <= input.length()) {
            return SequencesKt.m157787k(new Function0<MatchResult>() { // from class: kotlin.text.Regex$findAll$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final MatchResult invoke() {
                    return this.f180538g.m157908c(input, startIndex);
                }
            }, Regex$findAll$2.f180541b);
        }
        throw new IndexOutOfBoundsException("Start index out of bounds: " + startIndex + ", input length: " + input.length());
    }

    /* JADX INFO: renamed from: g */
    public final MatchResult m157910g(CharSequence input) {
        Intrinsics.m151744j(input, "input");
        Matcher matcher = this.nativePattern.matcher(input);
        Intrinsics.m151743i(matcher, "matcher(...)");
        return RegexKt.m157928g(matcher, input);
    }

    /* JADX INFO: renamed from: i */
    public final boolean m157911i(CharSequence input) {
        Intrinsics.m151744j(input, "input");
        return this.nativePattern.matcher(input).matches();
    }

    /* JADX INFO: renamed from: j */
    public final String m157912j(CharSequence input, String replacement) {
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(replacement, "replacement");
        String strReplaceAll = this.nativePattern.matcher(input).replaceAll(replacement);
        Intrinsics.m151743i(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    /* JADX INFO: renamed from: k */
    public final String m157913k(CharSequence input, Function1 transform) {
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(transform, "transform");
        int iIntValue = 0;
        MatchResult matchResultM157905d = m157905d(this, input, 0, 2, null);
        if (matchResultM157905d == null) {
            return input.toString();
        }
        int length = input.length();
        StringBuilder sb = new StringBuilder(length);
        do {
            sb.append(input, iIntValue, matchResultM157905d.mo157893d().getStart().intValue());
            sb.append((CharSequence) transform.invoke(matchResultM157905d));
            iIntValue = matchResultM157905d.mo157893d().mo27675d().intValue() + 1;
            matchResultM157905d = matchResultM157905d.next();
            if (iIntValue >= length) {
                break;
            }
        } while (matchResultM157905d != null);
        if (iIntValue < length) {
            sb.append(input, iIntValue, length);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: m */
    public final String m157914m(CharSequence input, String replacement) {
        Intrinsics.m151744j(input, "input");
        Intrinsics.m151744j(replacement, "replacement");
        String strReplaceFirst = this.nativePattern.matcher(input).replaceFirst(replacement);
        Intrinsics.m151743i(strReplaceFirst, "replaceFirst(...)");
        return strReplaceFirst;
    }

    /* JADX INFO: renamed from: n */
    public final List m157915n(CharSequence input, int limit) {
        Intrinsics.m151744j(input, "input");
        StringsKt__StringsKt.m157990J0(limit);
        Matcher matcher = this.nativePattern.matcher(input);
        if (limit == 1 || !matcher.find()) {
            return CollectionsKt.m151033e(input.toString());
        }
        ArrayList arrayList = new ArrayList(limit > 0 ? RangesKt.m151907h(limit, 10) : 10);
        int i3 = limit - 1;
        int iEnd = 0;
        do {
            arrayList.add(input.subSequence(iEnd, matcher.start()).toString());
            iEnd = matcher.end();
            if (i3 >= 0 && arrayList.size() == i3) {
                break;
            }
        } while (matcher.find());
        arrayList.add(input.subSequence(iEnd, input.length()).toString());
        return arrayList;
    }

    public String toString() {
        String string = this.nativePattern.toString();
        Intrinsics.m151743i(string, "toString(...)");
        return string;
    }
}
