package androidx.p507navigation;

import android.net.Uri;
import android.os.Bundle;
import androidx.core.os.BundleKt;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes14.dex */
@Metadata(m150670d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0018\u0002\n\u0002\b$\u0018\u0000 \u001c2\u00020\u0001:\u0004stuvB'\b\u0000\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\t2\n\u0010\r\u001a\u00060\u000bj\u0002`\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0017\u001a\u00020\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J5\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ5\u0010 \u001a\u00020\u001b2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0002¢\u0006\u0004\b \u0010!JC\u0010&\u001a\u00020\u001b2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020\"2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0002¢\u0006\u0004\b&\u0010'J1\u0010+\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\u0006\u0010)\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b+\u0010,J3\u0010-\u001a\u00020\u001b2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010(\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\u00022\b\u0010*\u001a\u0004\u0018\u00010\u0015H\u0002¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\u000eH\u0002¢\u0006\u0004\b/\u00100J\u001b\u00102\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020$01H\u0002¢\u0006\u0004\b2\u00103J#\u00105\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u000104H\u0002¢\u0006\u0004\b5\u00106J\u000f\u00107\u001a\u00020\u000eH\u0002¢\u0006\u0004\b7\u00100J\u0017\u00109\u001a\u0002082\u0006\u0010\u0005\u001a\u00020\u0002H\u0007¢\u0006\u0004\b9\u0010:J/\u0010;\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001f\u001a\u00020\u001e2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0007¢\u0006\u0004\b;\u0010<J/\u0010=\u001a\u00020\u00122\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0014\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00150\u0014H\u0000¢\u0006\u0004\b=\u0010<J\u0019\u0010?\u001a\u0002082\b\u0010>\u001a\u0004\u0018\u00010\u001eH\u0000¢\u0006\u0004\b?\u0010@J\u001a\u0010B\u001a\u00020\u001b2\b\u0010A\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bB\u0010CJ\u000f\u0010D\u001a\u000208H\u0016¢\u0006\u0004\bD\u0010ER\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\bH\u0010IR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bJ\u0010G\u001a\u0004\bK\u0010IR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bL\u0010G\u001a\u0004\bM\u0010IR\u001a\u0010P\u001a\b\u0012\u0004\u0012\u00020\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010OR\u0018\u0010R\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010GR\u001d\u0010X\u001a\u0004\u0018\u00010S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bT\u0010U\u001a\u0004\bV\u0010WR\u001b\u0010[\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010U\u001a\u0004\bY\u0010ZR'\u0010]\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020$018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u0010U\u001a\u0004\b\\\u00103R\u0016\u0010_\u001a\u00020\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010^R/\u0010b\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\t\u0012\u0004\u0012\u00020\u0002\u0018\u0001048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b`\u0010U\u001a\u0004\ba\u00106R!\u0010e\u001a\b\u0012\u0004\u0012\u00020\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bc\u0010U\u001a\u0004\bc\u0010dR\u001d\u0010g\u001a\u0004\u0018\u00010\u00028BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010U\u001a\u0004\bf\u0010IR\u001d\u0010i\u001a\u0004\u0018\u00010S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010U\u001a\u0004\bh\u0010WR\u0018\u0010j\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010GR\u001d\u0010l\u001a\u0004\u0018\u00010S8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010U\u001a\u0004\bk\u0010WR*\u0010q\u001a\u00020\u001b2\u0006\u0010m\u001a\u00020\u001b8G@@X\u0086\u000e¢\u0006\u0012\n\u0004\b=\u0010^\u001a\u0004\bn\u0010Z\"\u0004\bo\u0010pR\u001a\u0010r\u001a\b\u0012\u0004\u0012\u00020\u00020\"8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b`\u0010d¨\u0006w"}, m150671d2 = {"Landroidx/navigation/NavDeepLink;", "", "", "uriPattern", "action", "mimeType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "uri", "", "args", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "uriRegex", "", "g", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/StringBuilder;)V", "fragment", "Landroid/os/Bundle;", "bundle", "", "Landroidx/navigation/NavArgument;", "arguments", "s", "(Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Map;)V", "Ljava/util/regex/Matcher;", "matcher", "", CampaignEx.JSON_KEY_AD_Q, "(Ljava/util/regex/Matcher;Landroid/os/Bundle;Ljava/util/Map;)Z", "Landroid/net/Uri;", "deepLink", "r", "(Landroid/net/Uri;Landroid/os/Bundle;Ljava/util/Map;)Z", "", "inputParams", "Landroidx/navigation/NavDeepLink$ParamQuery;", "storedParam", "E", "(Ljava/util/List;Landroidx/navigation/NavDeepLink$ParamQuery;Landroid/os/Bundle;Ljava/util/Map;)Z", "name", "value", "argument", "B", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Landroidx/navigation/NavArgument;)V", "C", "(Landroid/os/Bundle;Ljava/lang/String;Ljava/lang/String;Landroidx/navigation/NavArgument;)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()V", "", "H", "()Ljava/util/Map;", "Lkotlin/Pair;", "D", "()Lkotlin/Pair;", "F", "", "u", "(Ljava/lang/String;)I", "o", "(Landroid/net/Uri;Ljava/util/Map;)Landroid/os/Bundle;", TtmlNode.TAG_P, "requestedLink", "h", "(Landroid/net/Uri;)I", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "a", "Ljava/lang/String;", "y", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "i", "c", "t", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "Ljava/util/List;", "pathArgs", "e", "pathRegex", "Ljava/util/regex/Pattern;", "f", "Lkotlin/Lazy;", "w", "()Ljava/util/regex/Pattern;", "pathPattern", "A", "()Z", "isParameterizedQuery", "x", "queryArgsMap", "Z", "isSingleQueryParamValueOnly", "j", "l", "fragArgsAndRegex", CampaignEx.JSON_KEY_AD_K, "()Ljava/util/List;", "fragArgs", C13832nb.f102296q, "fragRegex", "m", "fragPattern", "mimeTypeRegex", "v", "mimeTypePattern", "<set-?>", "z", "setExactDeepLink$navigation_common_release", "(Z)V", "isExactDeepLink", "argumentsNames", "Builder", "Companion", "MimeType", "ParamQuery", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public final class NavDeepLink {

    /* JADX INFO: renamed from: q */
    private static final Companion f45769q = new Companion(null);

    /* JADX INFO: renamed from: r */
    private static final Pattern f45770r = Pattern.compile("^[a-zA-Z]+[+\\w\\-.]*:");

    /* JADX INFO: renamed from: s */
    private static final Pattern f45771s = Pattern.compile("\\{(.+?)\\}");

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final String uriPattern;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String action;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final String mimeType;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private String pathRegex;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final Lazy queryArgsMap;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private boolean isSingleQueryParamValueOnly;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final Lazy fragArgsAndRegex;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Lazy fragArgs;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final Lazy fragRegex;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private final Lazy fragPattern;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private String mimeTypeRegex;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final Lazy mimeTypePattern;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private boolean isExactDeepLink;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final List pathArgs = new ArrayList();

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final Lazy pathPattern = LazyKt.m150666b(new Function0<Pattern>() { // from class: androidx.navigation.NavDeepLink$pathPattern$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Pattern invoke() {
            String str = this.f45803g.pathRegex;
            if (str != null) {
                return Pattern.compile(str, 2);
            }
            return null;
        }
    });

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final Lazy isParameterizedQuery = LazyKt.m150666b(new Function0<Boolean>() { // from class: androidx.navigation.NavDeepLink$isParameterizedQuery$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf((this.f45801g.getUriPattern() == null || Uri.parse(this.f45801g.getUriPattern()).getQuery() == null) ? false : true);
        }
    });

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00062\u00020\u0001:\u0001\u0010B\t\b\u0017¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\r\u0010\r\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0018\u0010\b\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u000fR\u0018\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u000f¨\u0006\u0011"}, m150671d2 = {"Landroidx/navigation/NavDeepLink$Builder;", "", "<init>", "()V", "", "uriPattern", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Ljava/lang/String;)Landroidx/navigation/NavDeepLink$Builder;", "action", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "mimeType", "c", "Landroidx/navigation/NavDeepLink;", "a", "()Landroidx/navigation/NavDeepLink;", "Ljava/lang/String;", "Companion", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private String uriPattern;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private String action;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private String mimeType;

        /* JADX INFO: renamed from: a */
        public final NavDeepLink m38715a() {
            return new NavDeepLink(this.uriPattern, this.action, this.mimeType);
        }

        /* JADX INFO: renamed from: b */
        public final Builder m38716b(String action) {
            Intrinsics.m151744j(action, "action");
            if (action.length() <= 0) {
                throw new IllegalArgumentException("The NavDeepLink cannot have an empty action.");
            }
            this.action = action;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public final Builder m38717c(String mimeType) {
            Intrinsics.m151744j(mimeType, "mimeType");
            this.mimeType = mimeType;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public final Builder m38718d(String uriPattern) {
            Intrinsics.m151744j(uriPattern, "uriPattern");
            this.uriPattern = uriPattern;
            return this;
        }
    }

    /* JADX INFO: loaded from: classes11.dex */
    @Metadata(m150670d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0016\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0006\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m150671d2 = {"Landroidx/navigation/NavDeepLink$Companion;", "", "()V", "FILL_IN_PATTERN", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "SCHEME_PATTERN", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    private static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX INFO: loaded from: classes9.dex */
    @Metadata(m150670d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u000b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\b\u0010\tR\"\u0010\u000f\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005R\"\u0010\u0011\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u000b\u001a\u0004\b\n\u0010\r\"\u0004\b\u0010\u0010\u0005¨\u0006\u0012"}, m150671d2 = {"Landroidx/navigation/NavDeepLink$MimeType;", "", "", "mimeType", "<init>", "(Ljava/lang/String;)V", "other", "", "a", "(Landroidx/navigation/NavDeepLink$MimeType;)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/lang/String;", "c", "()Ljava/lang/String;", "setType", "type", "setSubType", "subType", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @SourceDebugExtension
    private static final class MimeType implements Comparable<MimeType> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private String type;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private String subType;

        public MimeType(String mimeType) {
            List listN;
            Intrinsics.m151744j(mimeType, "mimeType");
            List listM157915n = new Regex(UnityAdsConstants.DefaultUrls.AD_ASSET_PATH).m157915n(mimeType, 0);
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
            this.type = (String) listN.get(0);
            this.subType = (String) listN.get(1);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(MimeType other) {
            Intrinsics.m151744j(other, "other");
            int i3 = Intrinsics.m151739e(this.type, other.type) ? 2 : 0;
            return Intrinsics.m151739e(this.subType, other.subType) ? i3 + 1 : i3;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final String getSubType() {
            return this.subType;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getType() {
            return this.type;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010!\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR$\u0010\r\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\t\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\bR\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000e8\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011¨\u0006\u0013"}, m150671d2 = {"Landroidx/navigation/NavDeepLink$ParamQuery;", "", "<init>", "()V", "", "name", "", "a", "(Ljava/lang/String;)V", "Ljava/lang/String;", "c", "()Ljava/lang/String;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "paramRegex", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/util/List;", "()Ljava/util/List;", "arguments", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    static final class ParamQuery {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        private String paramRegex;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final List arguments = new ArrayList();

        /* JADX INFO: renamed from: a */
        public final void m38722a(String name) {
            Intrinsics.m151744j(name, "name");
            this.arguments.add(name);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final List getArguments() {
            return this.arguments;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getParamRegex() {
            return this.paramRegex;
        }

        /* JADX INFO: renamed from: d */
        public final void m38725d(String str) {
            this.paramRegex = str;
        }
    }

    public NavDeepLink(String str, String str2, String str3) {
        this.uriPattern = str;
        this.action = str2;
        this.mimeType = str3;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.queryArgsMap = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<Map<String, ParamQuery>>() { // from class: androidx.navigation.NavDeepLink$queryArgsMap$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Map invoke() {
                return this.f45804g.m38688H();
            }
        });
        this.fragArgsAndRegex = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<Pair<? extends List<String>, ? extends String>>() { // from class: androidx.navigation.NavDeepLink$fragArgsAndRegex$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Pair invoke() {
                return this.f45797g.m38684D();
            }
        });
        this.fragArgs = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<List<String>>() { // from class: androidx.navigation.NavDeepLink$fragArgs$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public final List invoke() {
                List list;
                Pair pairM38697l = this.f45796g.m38697l();
                return (pairM38697l == null || (list = (List) pairM38697l.m150681e()) == null) ? new ArrayList() : list;
            }
        });
        this.fragRegex = LazyKt.m150665a(lazyThreadSafetyMode, new Function0<String>() { // from class: androidx.navigation.NavDeepLink$fragRegex$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final String invoke() {
                Pair pairM38697l = this.f45799g.m38697l();
                if (pairM38697l != null) {
                    return (String) pairM38697l.m150682f();
                }
                return null;
            }
        });
        this.fragPattern = LazyKt.m150666b(new Function0<Pattern>() { // from class: androidx.navigation.NavDeepLink$fragPattern$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Pattern invoke() {
                String strM38699n = this.f45798g.m38699n();
                if (strM38699n != null) {
                    return Pattern.compile(strM38699n, 2);
                }
                return null;
            }
        });
        this.mimeTypePattern = LazyKt.m150666b(new Function0<Pattern>() { // from class: androidx.navigation.NavDeepLink$mimeTypePattern$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Pattern invoke() {
                String str4 = this.f45802g.mimeTypeRegex;
                if (str4 != null) {
                    return Pattern.compile(str4);
                }
                return null;
            }
        });
        m38687G();
        m38686F();
    }

    /* JADX INFO: renamed from: A */
    private final boolean m38681A() {
        return ((Boolean) this.isParameterizedQuery.getValue()).booleanValue();
    }

    /* JADX INFO: renamed from: B */
    private final void m38682B(Bundle bundle, String name, String value, NavArgument argument) {
        if (argument != null) {
            argument.getType().m38858d(bundle, name, value);
        } else {
            bundle.putString(name, value);
        }
    }

    /* JADX INFO: renamed from: C */
    private final boolean m38683C(Bundle bundle, String name, String value, NavArgument argument) {
        if (!bundle.containsKey(name)) {
            return true;
        }
        if (argument == null) {
            return false;
        }
        NavType type = argument.getType();
        type.m38859e(bundle, name, value, type.mo38855a(bundle, name));
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D */
    public final Pair m38684D() {
        String str = this.uriPattern;
        if (str == null || Uri.parse(str).getFragment() == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String fragment = Uri.parse(this.uriPattern).getFragment();
        StringBuilder sb = new StringBuilder();
        Intrinsics.m151741g(fragment);
        m38695g(fragment, arrayList, sb);
        String string = sb.toString();
        Intrinsics.m151743i(string, "fragRegex.toString()");
        return TuplesKt.m150704a(arrayList, string);
    }

    /* JADX INFO: renamed from: E */
    private final boolean m38685E(List inputParams, ParamQuery storedParam, Bundle bundle, Map arguments) {
        Object objValueOf;
        Bundle bundleM27422b = BundleKt.m27422b(new Pair[0]);
        Iterator it = storedParam.getArguments().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            String str = (String) it.next();
            NavArgument navArgument = (NavArgument) arguments.get(str);
            NavType type = navArgument != null ? navArgument.getType() : null;
            if ((type instanceof CollectionNavType) && !navArgument.getIsDefaultValuePresent()) {
                type.mo38862h(bundleM27422b, str, ((CollectionNavType) type).mo38528k());
            }
        }
        Iterator it2 = inputParams.iterator();
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            String paramRegex = storedParam.getParamRegex();
            Matcher matcher = paramRegex != null ? Pattern.compile(paramRegex, 32).matcher(str2) : null;
            if (matcher == null || !matcher.matches()) {
                return false;
            }
            List arguments2 = storedParam.getArguments();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(arguments2, 10));
            int i3 = 0;
            for (Object obj : arguments2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                String str3 = (String) obj;
                String strGroup = matcher.group(i4);
                if (strGroup == null) {
                    strGroup = "";
                } else {
                    Intrinsics.m151743i(strGroup, "argMatcher.group(index + 1) ?: \"\"");
                }
                NavArgument navArgument2 = (NavArgument) arguments.get(str3);
                try {
                    if (bundleM27422b.containsKey(str3)) {
                        objValueOf = Boolean.valueOf(m38683C(bundleM27422b, str3, strGroup, navArgument2));
                    } else {
                        m38682B(bundleM27422b, str3, strGroup, navArgument2);
                        objValueOf = Unit.f175455a;
                    }
                } catch (IllegalArgumentException unused) {
                    objValueOf = Unit.f175455a;
                }
                arrayList.add(objValueOf);
                i3 = i4;
            }
        }
        bundle.putAll(bundleM27422b);
        return true;
    }

    /* JADX INFO: renamed from: F */
    private final void m38686F() {
        if (this.mimeType == null) {
            return;
        }
        if (!Pattern.compile("^[\\s\\S]+/[\\s\\S]+$").matcher(this.mimeType).matches()) {
            throw new IllegalArgumentException(("The given mimeType " + this.mimeType + " does not match to required \"type/subtype\" format").toString());
        }
        MimeType mimeType = new MimeType(this.mimeType);
        this.mimeTypeRegex = StringsKt.m157963J("^(" + mimeType.getType() + "|[*]+)/(" + mimeType.getSubType() + "|[*]+)$", "*|[*]", "[\\s\\S]", false, 4, null);
    }

    /* JADX INFO: renamed from: G */
    private final void m38687G() {
        if (this.uriPattern == null) {
            return;
        }
        StringBuilder sb = new StringBuilder("^");
        if (!f45770r.matcher(this.uriPattern).find()) {
            sb.append("http[s]?://");
        }
        Matcher matcher = Pattern.compile("(\\?|\\#|$)").matcher(this.uriPattern);
        matcher.find();
        boolean z2 = false;
        String strSubstring = this.uriPattern.substring(0, matcher.start());
        Intrinsics.m151743i(strSubstring, "substring(...)");
        m38695g(strSubstring, this.pathArgs, sb);
        if (!StringsKt.m158007W(sb, ".*", false, 2, null) && !StringsKt.m158007W(sb, "([^/]+?)", false, 2, null)) {
            z2 = true;
        }
        this.isExactDeepLink = z2;
        sb.append("($|(\\?(.)*)|(\\#(.)*))");
        String string = sb.toString();
        Intrinsics.m151743i(string, "uriRegex.toString()");
        this.pathRegex = StringsKt.m157963J(string, ".*", "\\E.*\\Q", false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final Map m38688H() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (!m38681A()) {
            return linkedHashMap;
        }
        Uri uri = Uri.parse(this.uriPattern);
        for (String paramName : uri.getQueryParameterNames()) {
            StringBuilder sb = new StringBuilder();
            List<String> queryParams = uri.getQueryParameters(paramName);
            if (queryParams.size() > 1) {
                throw new IllegalArgumentException(("Query parameter " + paramName + " must only be present once in " + this.uriPattern + ". To support repeated query parameters, use an array type for your argument and the pattern provided in your URI will be used to parse each query parameter instance.").toString());
            }
            Intrinsics.m151743i(queryParams, "queryParams");
            String queryParam = (String) CollectionsKt.m151152w0(queryParams);
            if (queryParam == null) {
                this.isSingleQueryParamValueOnly = true;
                queryParam = paramName;
            }
            Matcher matcher = f45771s.matcher(queryParam);
            ParamQuery paramQuery = new ParamQuery();
            int iEnd = 0;
            while (matcher.find()) {
                String strGroup = matcher.group(1);
                Intrinsics.m151742h(strGroup, "null cannot be cast to non-null type kotlin.String");
                paramQuery.m38722a(strGroup);
                Intrinsics.m151743i(queryParam, "queryParam");
                String strSubstring = queryParam.substring(iEnd, matcher.start());
                Intrinsics.m151743i(strSubstring, "substring(...)");
                sb.append(Pattern.quote(strSubstring));
                sb.append("(.+?)?");
                iEnd = matcher.end();
            }
            if (iEnd < queryParam.length()) {
                Intrinsics.m151743i(queryParam, "queryParam");
                String strSubstring2 = queryParam.substring(iEnd);
                Intrinsics.m151743i(strSubstring2, "substring(...)");
                sb.append(Pattern.quote(strSubstring2));
            }
            String string = sb.toString();
            Intrinsics.m151743i(string, "argRegex.toString()");
            paramQuery.m38725d(StringsKt.m157963J(string, ".*", "\\E.*\\Q", false, 4, null));
            Intrinsics.m151743i(paramName, "paramName");
            linkedHashMap.put(paramName, paramQuery);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: g */
    private final void m38695g(String uri, List args, StringBuilder uriRegex) {
        Matcher matcher = f45771s.matcher(uri);
        int iEnd = 0;
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            Intrinsics.m151742h(strGroup, "null cannot be cast to non-null type kotlin.String");
            args.add(strGroup);
            if (matcher.start() > iEnd) {
                String strSubstring = uri.substring(iEnd, matcher.start());
                Intrinsics.m151743i(strSubstring, "substring(...)");
                uriRegex.append(Pattern.quote(strSubstring));
            }
            uriRegex.append("([^/]*?|)");
            iEnd = matcher.end();
        }
        if (iEnd < uri.length()) {
            String strSubstring2 = uri.substring(iEnd);
            Intrinsics.m151743i(strSubstring2, "substring(...)");
            uriRegex.append(Pattern.quote(strSubstring2));
        }
    }

    /* JADX INFO: renamed from: k */
    private final List m38696k() {
        return (List) this.fragArgs.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public final Pair m38697l() {
        return (Pair) this.fragArgsAndRegex.getValue();
    }

    /* JADX INFO: renamed from: m */
    private final Pattern m38698m() {
        return (Pattern) this.fragPattern.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final String m38699n() {
        return (String) this.fragRegex.getValue();
    }

    /* JADX INFO: renamed from: q */
    private final boolean m38700q(Matcher matcher, Bundle bundle, Map arguments) {
        List list = this.pathArgs;
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(list, 10));
        int i3 = 0;
        for (Object obj : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt.m151052x();
            }
            String str = (String) obj;
            String value = Uri.decode(matcher.group(i4));
            NavArgument navArgument = (NavArgument) arguments.get(str);
            try {
                Intrinsics.m151743i(value, "value");
                m38682B(bundle, str, value, navArgument);
                arrayList.add(Unit.f175455a);
                i3 = i4;
            } catch (IllegalArgumentException unused) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: r */
    private final boolean m38701r(Uri deepLink, Bundle bundle, Map arguments) {
        String query;
        for (Map.Entry entry : m38705x().entrySet()) {
            String str = (String) entry.getKey();
            ParamQuery paramQuery = (ParamQuery) entry.getValue();
            List<String> inputParams = deepLink.getQueryParameters(str);
            if (this.isSingleQueryParamValueOnly && (query = deepLink.getQuery()) != null && !Intrinsics.m151739e(query, deepLink.toString())) {
                inputParams = CollectionsKt.m151033e(query);
            }
            Intrinsics.m151743i(inputParams, "inputParams");
            if (!m38685E(inputParams, paramQuery, bundle, arguments)) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: s */
    private final void m38702s(String fragment, Bundle bundle, Map arguments) {
        Pattern patternM38698m = m38698m();
        Matcher matcher = patternM38698m != null ? patternM38698m.matcher(String.valueOf(fragment)) : null;
        if (matcher != null && matcher.matches()) {
            List listM38696k = m38696k();
            ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listM38696k, 10));
            int i3 = 0;
            for (Object obj : listM38696k) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt.m151052x();
                }
                String str = (String) obj;
                String value = Uri.decode(matcher.group(i4));
                NavArgument navArgument = (NavArgument) arguments.get(str);
                try {
                    Intrinsics.m151743i(value, "value");
                    m38682B(bundle, str, value, navArgument);
                    arrayList.add(Unit.f175455a);
                    i3 = i4;
                } catch (IllegalArgumentException unused) {
                    return;
                }
            }
        }
    }

    /* JADX INFO: renamed from: v */
    private final Pattern m38703v() {
        return (Pattern) this.mimeTypePattern.getValue();
    }

    /* JADX INFO: renamed from: w */
    private final Pattern m38704w() {
        return (Pattern) this.pathPattern.getValue();
    }

    /* JADX INFO: renamed from: x */
    private final Map m38705x() {
        return (Map) this.queryArgsMap.getValue();
    }

    public boolean equals(Object other) {
        if (other == null || !(other instanceof NavDeepLink)) {
            return false;
        }
        NavDeepLink navDeepLink = (NavDeepLink) other;
        return Intrinsics.m151739e(this.uriPattern, navDeepLink.uriPattern) && Intrinsics.m151739e(this.action, navDeepLink.action) && Intrinsics.m151739e(this.mimeType, navDeepLink.mimeType);
    }

    /* JADX INFO: renamed from: h */
    public final int m38706h(Uri requestedLink) {
        if (requestedLink == null || this.uriPattern == null) {
            return 0;
        }
        List<String> requestedPathSegments = requestedLink.getPathSegments();
        List<String> uriPathSegments = Uri.parse(this.uriPattern).getPathSegments();
        Intrinsics.m151743i(requestedPathSegments, "requestedPathSegments");
        Intrinsics.m151743i(uriPathSegments, "uriPathSegments");
        return CollectionsKt.m151087A0(requestedPathSegments, uriPathSegments).size();
    }

    public int hashCode() {
        String str = this.uriPattern;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        String str2 = this.action;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.mimeType;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    /* JADX INFO: renamed from: i, reason: from getter */
    public final String getAction() {
        return this.action;
    }

    /* JADX INFO: renamed from: j */
    public final List m38708j() {
        List list = this.pathArgs;
        Collection collectionValues = m38705x().values();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            CollectionsKt.m151060E(arrayList, ((ParamQuery) it.next()).getArguments());
        }
        return CollectionsKt.m151106T0(CollectionsKt.m151106T0(list, arrayList), m38696k());
    }

    /* JADX INFO: renamed from: o */
    public final Bundle m38709o(Uri deepLink, Map arguments) {
        Intrinsics.m151744j(deepLink, "deepLink");
        Intrinsics.m151744j(arguments, "arguments");
        Pattern patternM38704w = m38704w();
        Matcher matcher = patternM38704w != null ? patternM38704w.matcher(deepLink.toString()) : null;
        if (matcher == null || !matcher.matches()) {
            return null;
        }
        final Bundle bundle = new Bundle();
        if (!m38700q(matcher, bundle, arguments)) {
            return null;
        }
        if (m38681A() && !m38701r(deepLink, bundle, arguments)) {
            return null;
        }
        m38702s(deepLink.getFragment(), bundle, arguments);
        if (NavArgumentKt.m38552a(arguments, new Function1<String, Boolean>() { // from class: androidx.navigation.NavDeepLink$getMatchingArguments$missingRequiredArguments$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(String argName) {
                Intrinsics.m151744j(argName, "argName");
                return Boolean.valueOf(!bundle.containsKey(argName));
            }
        }).isEmpty()) {
            return bundle;
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    public final Bundle m38710p(Uri deepLink, Map arguments) {
        Intrinsics.m151744j(arguments, "arguments");
        Bundle bundle = new Bundle();
        if (deepLink == null) {
            return bundle;
        }
        Pattern patternM38704w = m38704w();
        Matcher matcher = patternM38704w != null ? patternM38704w.matcher(deepLink.toString()) : null;
        if (matcher == null || !matcher.matches()) {
            return bundle;
        }
        m38700q(matcher, bundle, arguments);
        if (m38681A()) {
            m38701r(deepLink, bundle, arguments);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: t, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    /* JADX INFO: renamed from: u */
    public final int m38712u(String mimeType) {
        Intrinsics.m151744j(mimeType, "mimeType");
        if (this.mimeType != null) {
            Pattern patternM38703v = m38703v();
            Intrinsics.m151741g(patternM38703v);
            if (patternM38703v.matcher(mimeType).matches()) {
                return new MimeType(this.mimeType).compareTo(new MimeType(mimeType));
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: y, reason: from getter */
    public final String getUriPattern() {
        return this.uriPattern;
    }

    /* JADX INFO: renamed from: z, reason: from getter */
    public final boolean getIsExactDeepLink() {
        return this.isExactDeepLink;
    }
}
