package kotlin.text;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.util.List;
import java.util.regex.Matcher;
import kotlin.Metadata;
import kotlin.collections.AbstractList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(m150670d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u001a\u0010\u0012\u001a\u00020\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\f\u0010\u0011R\u001e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u001b\u001a\u00020\u00188BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001e\u001a\u00020\u001c8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u001dR\u0014\u0010!\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 R\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00140\u00138VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000f\u0010\"¨\u0006$"}, m150671d2 = {"Lkotlin/text/MatcherMatchResult;", "Lkotlin/text/MatchResult;", "Ljava/util/regex/Matcher;", "matcher", "", "input", "<init>", "(Ljava/util/regex/Matcher;Ljava/lang/CharSequence;)V", "next", "()Lkotlin/text/MatchResult;", "a", "Ljava/util/regex/Matcher;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/CharSequence;", "Lkotlin/text/MatchGroupCollection;", "c", "Lkotlin/text/MatchGroupCollection;", "()Lkotlin/text/MatchGroupCollection;", "groups", "", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "groupValues_", "Ljava/util/regex/MatchResult;", "f", "()Ljava/util/regex/MatchResult;", "matchResult", "Lkotlin/ranges/IntRange;", "()Lkotlin/ranges/IntRange;", "range", "getValue", "()Ljava/lang/String;", "value", "()Ljava/util/List;", "groupValues", "kotlin-stdlib"}, m150672k = 1, m150673mv = {1, 9, 0}, m150675xi = 48)
final class MatcherMatchResult implements MatchResult {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Matcher matcher;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final CharSequence input;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final MatchGroupCollection groups;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private List groupValues_;

    public MatcherMatchResult(Matcher matcher, CharSequence input) {
        Intrinsics.m151744j(matcher, "matcher");
        Intrinsics.m151744j(input, "input");
        this.matcher = matcher;
        this.input = input;
        this.groups = new MatcherMatchResult$groups$1(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public final java.util.regex.MatchResult m157897f() {
        return this.matcher;
    }

    @Override // kotlin.text.MatchResult
    /* JADX INFO: renamed from: a */
    public MatchResult.Destructured mo157890a() {
        return MatchResult.DefaultImpls.m157894a(this);
    }

    @Override // kotlin.text.MatchResult
    /* JADX INFO: renamed from: b, reason: from getter */
    public MatchGroupCollection getGroups() {
        return this.groups;
    }

    @Override // kotlin.text.MatchResult
    /* JADX INFO: renamed from: c */
    public List mo157892c() {
        if (this.groupValues_ == null) {
            this.groupValues_ = new AbstractList<String>() { // from class: kotlin.text.MatcherMatchResult$groupValues$1
                /* JADX INFO: renamed from: a */
                public /* bridge */ boolean m157898a(String str) {
                    return super.contains(str);
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public String get(int index) {
                    String strGroup = this.f180532b.m157897f().group(index);
                    return strGroup == null ? "" : strGroup;
                }

                @Override // kotlin.collections.AbstractCollection, java.util.Collection, java.util.List
                public final /* bridge */ boolean contains(Object obj) {
                    if (obj instanceof String) {
                        return m157898a((String) obj);
                    }
                    return false;
                }

                /* JADX INFO: renamed from: d */
                public /* bridge */ int m157900d(String str) {
                    return super.indexOf(str);
                }

                /* JADX INFO: renamed from: f */
                public /* bridge */ int m157901f(String str) {
                    return super.lastIndexOf(str);
                }

                @Override // kotlin.collections.AbstractCollection
                public int getSize() {
                    return this.f180532b.m157897f().groupCount() + 1;
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                public final /* bridge */ int indexOf(Object obj) {
                    if (obj instanceof String) {
                        return m157900d((String) obj);
                    }
                    return -1;
                }

                @Override // kotlin.collections.AbstractList, java.util.List
                public final /* bridge */ int lastIndexOf(Object obj) {
                    if (obj instanceof String) {
                        return m157901f((String) obj);
                    }
                    return -1;
                }
            };
        }
        List list = this.groupValues_;
        Intrinsics.m151741g(list);
        return list;
    }

    @Override // kotlin.text.MatchResult
    /* JADX INFO: renamed from: d */
    public IntRange mo157893d() {
        return RegexKt.m157929h(m157897f());
    }

    @Override // kotlin.text.MatchResult
    public String getValue() {
        String strGroup = m157897f().group();
        Intrinsics.m151743i(strGroup, "group(...)");
        return strGroup;
    }

    @Override // kotlin.text.MatchResult
    public MatchResult next() {
        int iEnd = m157897f().end() + (m157897f().end() == m157897f().start() ? 1 : 0);
        if (iEnd > this.input.length()) {
            return null;
        }
        Matcher matcher = this.matcher.pattern().matcher(this.input);
        Intrinsics.m151743i(matcher, "matcher(...)");
        return RegexKt.m157927f(matcher, iEnd, this.input);
    }
}
