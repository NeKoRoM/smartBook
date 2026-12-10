package androidx.p507navigation;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.annotation.RestrictTo;
import androidx.collection.SparseArrayCompat;
import androidx.collection.SparseArrayKt;
import androidx.p507navigation.common.R;
import com.google.android.gms.ads.RequestConfiguration;
import com.json.C13832nb;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(m150670d1 = {"\u0000¨\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0016\u0018\u0000 q2\u00020\u0001:\u0003stuB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u000e\u0010\u0007\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00000\u0006¢\u0006\u0004\b\u0004\u0010\bJ5\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\t¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001d\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\"\u001a\u00020!H\u0017¢\u0006\u0004\b#\u0010$J\u001b\u0010'\u001a\u00020&2\n\b\u0002\u0010%\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b'\u0010(J!\u0010*\u001a\u00020\u00102\u0006\u0010\u001d\u001a\u00020\u00022\b\u0010\u000f\u001a\u0004\u0018\u00010)H\u0007¢\u0006\u0004\b*\u0010+J\u000f\u0010,\u001a\u00020\u0010H\u0017¢\u0006\u0004\b,\u0010-J\u0019\u00101\u001a\u0004\u0018\u0001002\b\b\u0001\u0010/\u001a\u00020.¢\u0006\u0004\b1\u00102J\u001f\u00105\u001a\u00020\u00172\b\b\u0001\u00103\u001a\u00020.2\u0006\u00104\u001a\u000200¢\u0006\u0004\b5\u00106J\u001d\u00109\u001a\u00020\u00172\u0006\u00107\u001a\u00020\u00022\u0006\u00108\u001a\u00020\u000e¢\u0006\u0004\b9\u0010:J\u001b\u0010<\u001a\u0004\u0018\u00010)2\b\u0010;\u001a\u0004\u0018\u00010)H\u0007¢\u0006\u0004\b<\u0010=J!\u0010?\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010>\u001a\u0004\u0018\u00010)¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\u0002H\u0016¢\u0006\u0004\bA\u0010BJ\u001a\u0010D\u001a\u00020\u00102\b\u0010C\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\bD\u0010EJ\u000f\u0010F\u001a\u00020.H\u0016¢\u0006\u0004\bF\u0010GR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b9\u0010H\u001a\u0004\bI\u0010BR.\u0010R\u001a\u0004\u0018\u00010J2\b\u0010K\u001a\u0004\u0018\u00010J8\u0006@GX\u0086\u000e¢\u0006\u0012\n\u0004\bL\u0010M\u001a\u0004\bN\u0010O\"\u0004\bP\u0010QR\u0018\u0010S\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010HR$\u0010Z\u001a\u0004\u0018\u00010T8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b<\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010YR\u001a\u0010]\u001a\b\u0012\u0004\u0012\u00020\t0[8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010\\R\u001a\u0010a\u001a\b\u0012\u0004\u0012\u0002000^8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b_\u0010`R\"\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bc\u0010dR,\u0010/\u001a\u00020.2\b\b\u0001\u0010/\u001a\u00020.8G@FX\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010f\u001a\u0004\bg\u0010G\"\u0004\bh\u0010iR.\u0010\u001d\u001a\u0004\u0018\u00010\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u00028\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b1\u0010H\u001a\u0004\bj\u0010B\"\u0004\bk\u0010\u0005R\u001e\u0010o\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010l8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u001d\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u000e0\r8F¢\u0006\u0006\u001a\u0004\bm\u0010pR\u0014\u0010r\u001a\u00020\u00028WX\u0096\u0004¢\u0006\u0006\u001a\u0004\bq\u0010B¨\u0006v"}, m150671d2 = {"Landroidx/navigation/NavDestination;", "", "", "navigatorName", "<init>", "(Ljava/lang/String;)V", "Landroidx/navigation/Navigator;", "navigator", "(Landroidx/navigation/Navigator;)V", "Landroidx/navigation/NavDeepLink;", "deepLink", "Landroid/net/Uri;", "uri", "", "Landroidx/navigation/NavArgument;", "arguments", "", "x", "(Landroidx/navigation/NavDeepLink;Landroid/net/Uri;Ljava/util/Map;)Z", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "B", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "navDeepLink", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroidx/navigation/NavDeepLink;)V", "route", "Landroidx/navigation/NavDestination$DeepLinkMatch;", "A", "(Ljava/lang/String;)Landroidx/navigation/NavDestination$DeepLinkMatch;", "Landroidx/navigation/NavDeepLinkRequest;", "navDeepLinkRequest", "z", "(Landroidx/navigation/NavDeepLinkRequest;)Landroidx/navigation/NavDestination$DeepLinkMatch;", "previousDestination", "", "g", "(Landroidx/navigation/NavDestination;)[I", "Landroid/os/Bundle;", "y", "(Ljava/lang/String;Landroid/os/Bundle;)Z", RequestConfiguration.MAX_AD_CONTENT_RATING_G, "()Z", "", "id", "Landroidx/navigation/NavAction;", CampaignEx.JSON_KEY_AD_K, "(I)Landroidx/navigation/NavAction;", "actionId", "action", "C", "(ILandroidx/navigation/NavAction;)V", "argumentName", "argument", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Landroidx/navigation/NavArgument;)V", "args", "f", "(Landroid/os/Bundle;)Landroid/os/Bundle;", "bundle", "j", "(Landroid/content/Context;Landroid/os/Bundle;)Ljava/lang/String;", "toString", "()Ljava/lang/String;", "other", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "Ljava/lang/String;", TtmlNode.TAG_P, "Landroidx/navigation/NavGraph;", "<set-?>", "c", "Landroidx/navigation/NavGraph;", "u", "()Landroidx/navigation/NavGraph;", "E", "(Landroidx/navigation/NavGraph;)V", "parent", "idName", "", "Ljava/lang/CharSequence;", "o", "()Ljava/lang/CharSequence;", "setLabel", "(Ljava/lang/CharSequence;)V", "label", "", "Ljava/util/List;", "deepLinks", "Landroidx/collection/SparseArrayCompat;", "h", "Landroidx/collection/SparseArrayCompat;", "actions", "", "i", "Ljava/util/Map;", "_arguments", "I", C13832nb.f102296q, "D", "(I)V", "w", "F", "Lkotlin/Lazy;", "l", "Lkotlin/Lazy;", "routeDeepLink", "()Ljava/util/Map;", "m", "displayName", "ClassType", "Companion", "DeepLinkMatch", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
@SourceDebugExtension
public class NavDestination {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: n */
    private static final Map f45814n = new LinkedHashMap();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final String navigatorName;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private NavGraph parent;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private String idName;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private CharSequence label;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final List deepLinks;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final SparseArrayCompat actions;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private Map _arguments;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private int id;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private String route;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private Lazy routeDeepLink;

    /* JADX INFO: loaded from: classes5.dex */
    @Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
    @Metadata(m150670d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0013\u0012\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m150671d2 = {"Landroidx/navigation/NavDestination$ClassType;", "", "Lkotlin/reflect/KClass;", "value", "<init>", "(Lkotlin/reflect/KClass;)V", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @kotlin.annotation.Target
    @Retention(RetentionPolicy.CLASS)
    @kotlin.annotation.Retention
    public @interface ClassType {
    }

    /* JADX INFO: loaded from: classes10.dex */
    @Metadata(m150670d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\f\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\f\u0010\rR$\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000f*\u00020\u000e8FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011R$\u0010\u0017\u001a\u0012\u0012\u0004\u0012\u00020\b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00160\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m150671d2 = {"Landroidx/navigation/NavDestination$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "id", "", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Landroid/content/Context;I)Ljava/lang/String;", "route", "a", "(Ljava/lang/String;)Ljava/lang/String;", "Landroidx/navigation/NavDestination;", "Lkotlin/sequences/Sequence;", "c", "(Landroidx/navigation/NavDestination;)Lkotlin/sequences/Sequence;", "getHierarchy$annotations", "(Landroidx/navigation/NavDestination;)V", "hierarchy", "", "Ljava/lang/Class;", "classes", "Ljava/util/Map;", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m38763a(String route) {
            if (route == null) {
                return "";
            }
            return "android-app://androidx.navigation/" + route;
        }

        /* JADX INFO: renamed from: b */
        public final String m38764b(Context context, int id) {
            String strValueOf;
            Intrinsics.m151744j(context, "context");
            if (id <= 16777215) {
                return String.valueOf(id);
            }
            try {
                strValueOf = context.getResources().getResourceName(id);
            } catch (Resources.NotFoundException unused) {
                strValueOf = String.valueOf(id);
            }
            Intrinsics.m151743i(strValueOf, "try {\n                  …tring()\n                }");
            return strValueOf;
        }

        /* JADX INFO: renamed from: c */
        public final Sequence m38765c(NavDestination navDestination) {
            Intrinsics.m151744j(navDestination, "<this>");
            return SequencesKt.m157785i(navDestination, new Function1<NavDestination, NavDestination>() { // from class: androidx.navigation.NavDestination$Companion$hierarchy$1
                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final NavDestination invoke(NavDestination it) {
                    Intrinsics.m151744j(it, "it");
                    return it.getParent();
                }
            });
        }
    }

    /* JADX INFO: loaded from: classes3.dex */
    @Metadata(m150670d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0017\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B9\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0018\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00062\b\u0010\u0011\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\n\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001aR\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001c¨\u0006\u001f"}, m150671d2 = {"Landroidx/navigation/NavDestination$DeepLinkMatch;", "", "Landroidx/navigation/NavDestination;", "destination", "Landroid/os/Bundle;", "matchingArgs", "", "isExactDeepLink", "", "matchingPathSegments", "hasMatchingAction", "mimeTypeMatchLevel", "<init>", "(Landroidx/navigation/NavDestination;Landroid/os/Bundle;ZIZI)V", "other", "a", "(Landroidx/navigation/NavDestination$DeepLinkMatch;)I", "arguments", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_D, "(Landroid/os/Bundle;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Landroidx/navigation/NavDestination;", "()Landroidx/navigation/NavDestination;", "c", "Landroid/os/Bundle;", "()Landroid/os/Bundle;", "Z", "f", "I", "g", "h", "navigation-common_release"}, m150672k = 1, m150673mv = {1, 8, 0}, m150675xi = 48)
    @RestrictTo
    @SourceDebugExtension
    public static final class DeepLinkMatch implements Comparable<DeepLinkMatch> {

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        private final NavDestination destination;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        private final Bundle matchingArgs;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        private final boolean isExactDeepLink;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        private final int matchingPathSegments;

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        private final boolean hasMatchingAction;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        private final int mimeTypeMatchLevel;

        public DeepLinkMatch(NavDestination destination, Bundle bundle, boolean z2, int i3, boolean z3, int i4) {
            Intrinsics.m151744j(destination, "destination");
            this.destination = destination;
            this.matchingArgs = bundle;
            this.isExactDeepLink = z2;
            this.matchingPathSegments = i3;
            this.hasMatchingAction = z3;
            this.mimeTypeMatchLevel = i4;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(DeepLinkMatch other) {
            Intrinsics.m151744j(other, "other");
            boolean z2 = this.isExactDeepLink;
            if (z2 && !other.isExactDeepLink) {
                return 1;
            }
            if (!z2 && other.isExactDeepLink) {
                return -1;
            }
            int i3 = this.matchingPathSegments - other.matchingPathSegments;
            if (i3 > 0) {
                return 1;
            }
            if (i3 < 0) {
                return -1;
            }
            Bundle bundle = this.matchingArgs;
            if (bundle != null && other.matchingArgs == null) {
                return 1;
            }
            if (bundle == null && other.matchingArgs != null) {
                return -1;
            }
            if (bundle != null) {
                int size = bundle.size();
                Bundle bundle2 = other.matchingArgs;
                Intrinsics.m151741g(bundle2);
                int size2 = size - bundle2.size();
                if (size2 > 0) {
                    return 1;
                }
                if (size2 < 0) {
                    return -1;
                }
            }
            boolean z3 = this.hasMatchingAction;
            if (z3 && !other.hasMatchingAction) {
                return 1;
            }
            if (z3 || !other.hasMatchingAction) {
                return this.mimeTypeMatchLevel - other.mimeTypeMatchLevel;
            }
            return -1;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final NavDestination getDestination() {
            return this.destination;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final Bundle getMatchingArgs() {
            return this.matchingArgs;
        }

        /* JADX INFO: renamed from: d */
        public final boolean m38770d(Bundle arguments) {
            Bundle bundle;
            Object objMo38855a;
            if (arguments == null || (bundle = this.matchingArgs) == null) {
                return false;
            }
            Set<String> setKeySet = bundle.keySet();
            Intrinsics.m151743i(setKeySet, "matchingArgs.keySet()");
            for (String key : setKeySet) {
                if (!arguments.containsKey(key)) {
                    return false;
                }
                NavArgument navArgument = (NavArgument) this.destination._arguments.get(key);
                Object objMo38855a2 = null;
                NavType navTypeM38538a = navArgument != null ? navArgument.getType() : null;
                if (navTypeM38538a != null) {
                    Bundle bundle2 = this.matchingArgs;
                    Intrinsics.m151743i(key, "key");
                    objMo38855a = navTypeM38538a.mo38855a(bundle2, key);
                } else {
                    objMo38855a = null;
                }
                if (navTypeM38538a != null) {
                    Intrinsics.m151743i(key, "key");
                    objMo38855a2 = navTypeM38538a.mo38855a(arguments, key);
                }
                if (navTypeM38538a != null && !navTypeM38538a.mo38864j(objMo38855a, objMo38855a2)) {
                    return false;
                }
            }
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NavDestination(Navigator navigator) {
        this(NavigatorProvider.INSTANCE.m38991a(navigator.getClass()));
        Intrinsics.m151744j(navigator, "navigator");
    }

    public NavDestination(String navigatorName) {
        Intrinsics.m151744j(navigatorName, "navigatorName");
        this.navigatorName = navigatorName;
        this.deepLinks = new ArrayList();
        this.actions = new SparseArrayCompat(0, 1, null);
        this._arguments = new LinkedHashMap();
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ int[] m38741h(NavDestination navDestination, NavDestination navDestination2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: buildDeepLinkIds");
        }
        if ((i3 & 1) != 0) {
            navDestination2 = null;
        }
        return navDestination.m38751g(navDestination2);
    }

    /* JADX INFO: renamed from: x */
    private final boolean m38742x(NavDeepLink deepLink, Uri uri, Map arguments) {
        final Bundle bundleM38710p = deepLink.m38710p(uri, arguments);
        return NavArgumentKt.m38552a(arguments, new Function1<String, Boolean>() { // from class: androidx.navigation.NavDestination$hasRequiredArguments$missingRequiredArguments$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(String key) {
                Intrinsics.m151744j(key, "key");
                return Boolean.valueOf(!bundleM38710p.containsKey(key));
            }
        }).isEmpty();
    }

    /* JADX INFO: renamed from: A */
    public final DeepLinkMatch m38743A(String route) {
        NavDeepLink navDeepLink;
        Intrinsics.m151744j(route, "route");
        Lazy lazy = this.routeDeepLink;
        if (lazy == null || (navDeepLink = (NavDeepLink) lazy.getValue()) == null) {
            return null;
        }
        Uri uri = Uri.parse(INSTANCE.m38763a(route));
        Intrinsics.m151740f(uri, "Uri.parse(this)");
        Bundle bundleM38709o = navDeepLink.m38709o(uri, this._arguments);
        if (bundleM38709o == null) {
            return null;
        }
        return new DeepLinkMatch(this, bundleM38709o, navDeepLink.getIsExactDeepLink(), navDeepLink.m38706h(uri), false, -1);
    }

    /* JADX INFO: renamed from: B */
    public void mo38508B(Context context, AttributeSet attrs) {
        Intrinsics.m151744j(context, "context");
        Intrinsics.m151744j(attrs, "attrs");
        TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, R.styleable.f45994x);
        Intrinsics.m151743i(typedArrayObtainAttributes, "context.resources.obtain…s, R.styleable.Navigator)");
        m38747F(typedArrayObtainAttributes.getString(R.styleable.f45970A));
        if (typedArrayObtainAttributes.hasValue(R.styleable.f45996z)) {
            m38745D(typedArrayObtainAttributes.getResourceId(R.styleable.f45996z, 0));
            this.idName = INSTANCE.m38764b(context, this.id);
        }
        this.label = typedArrayObtainAttributes.getText(R.styleable.f45995y);
        Unit unit = Unit.f175455a;
        typedArrayObtainAttributes.recycle();
    }

    /* JADX INFO: renamed from: C */
    public final void m38744C(int actionId, NavAction action) {
        Intrinsics.m151744j(action, "action");
        if (mo38509G()) {
            if (actionId == 0) {
                throw new IllegalArgumentException("Cannot have an action with actionId 0");
            }
            this.actions.m2645o(actionId, action);
        } else {
            throw new UnsupportedOperationException("Cannot add action " + actionId + " to " + this + " as it does not support actions, indicating that it is a terminal destination in your navigation graph and will never trigger actions.");
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m38745D(int i3) {
        this.id = i3;
        this.idName = null;
    }

    /* JADX INFO: renamed from: E */
    public final void m38746E(NavGraph navGraph) {
        this.parent = navGraph;
    }

    /* JADX INFO: renamed from: F */
    public final void m38747F(String str) {
        if (str == null) {
            m38745D(0);
        } else {
            if (StringsKt.m158041n0(str)) {
                throw new IllegalArgumentException("Cannot have an empty route");
            }
            final String strM38763a = INSTANCE.m38763a(str);
            final NavDeepLink navDeepLinkM38715a = new NavDeepLink.Builder().m38718d(strM38763a).m38715a();
            List listM38552a = NavArgumentKt.m38552a(this._arguments, new Function1<String, Boolean>() { // from class: androidx.navigation.NavDestination$route$missingRequiredArguments$1
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(String key) {
                    Intrinsics.m151744j(key, "key");
                    return Boolean.valueOf(!navDeepLinkM38715a.m38708j().contains(key));
                }
            });
            if (!listM38552a.isEmpty()) {
                throw new IllegalArgumentException(("Cannot set route \"" + str + "\" for destination " + this + ". Following required arguments are missing: " + listM38552a).toString());
            }
            this.routeDeepLink = LazyKt.m150666b(new Function0<NavDeepLink>() { // from class: androidx.navigation.NavDestination$route$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public final NavDeepLink invoke() {
                    return new NavDeepLink.Builder().m38718d(strM38763a).m38715a();
                }
            });
            m38745D(strM38763a.hashCode());
        }
        this.route = str;
    }

    /* JADX INFO: renamed from: G */
    public boolean mo38509G() {
        return true;
    }

    /* JADX INFO: renamed from: b */
    public final void m38748b(String argumentName, NavArgument argument) {
        Intrinsics.m151744j(argumentName, "argumentName");
        Intrinsics.m151744j(argument, "argument");
        this._arguments.put(argumentName, argument);
    }

    /* JADX INFO: renamed from: d */
    public final void m38749d(final NavDeepLink navDeepLink) {
        Intrinsics.m151744j(navDeepLink, "navDeepLink");
        List listM38552a = NavArgumentKt.m38552a(this._arguments, new Function1<String, Boolean>() { // from class: androidx.navigation.NavDestination$addDeepLink$missingRequiredArguments$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(String key) {
                Intrinsics.m151744j(key, "key");
                return Boolean.valueOf(!navDeepLink.m38708j().contains(key));
            }
        });
        if (listM38552a.isEmpty()) {
            this.deepLinks.add(navDeepLink);
            return;
        }
        throw new IllegalArgumentException(("Deep link " + navDeepLink.getUriPattern() + " can't be used to open destination " + this + ".\nFollowing required arguments are missing: " + listM38552a).toString());
    }

    public boolean equals(Object other) {
        boolean z2;
        boolean z3;
        if (this == other) {
            return true;
        }
        if (other == null || !(other instanceof NavDestination)) {
            return false;
        }
        NavDestination navDestination = (NavDestination) other;
        boolean zM151739e = Intrinsics.m151739e(this.deepLinks, navDestination.deepLinks);
        if (this.actions.m2648r() != navDestination.actions.m2648r()) {
            z2 = false;
            break;
        }
        Iterator f182958a = SequencesKt.m157779c(SparseArrayKt.m2655a(this.actions)).getF180295a();
        while (true) {
            if (!f182958a.hasNext()) {
                z2 = true;
                break;
            }
            int iIntValue = ((Number) f182958a.next()).intValue();
            if (!Intrinsics.m151739e(this.actions.m2638e(iIntValue), navDestination.actions.m2638e(iIntValue))) {
                z2 = false;
                break;
            }
        }
        if (this._arguments.size() != navDestination._arguments.size()) {
            z3 = false;
            break;
        }
        Iterator f182958a2 = MapsKt.m151222G(this._arguments).getF180295a();
        while (true) {
            if (!f182958a2.hasNext()) {
                z3 = true;
                break;
            }
            Map.Entry entry = (Map.Entry) f182958a2.next();
            if (!navDestination._arguments.containsKey(entry.getKey()) || !Intrinsics.m151739e(navDestination._arguments.get(entry.getKey()), entry.getValue())) {
                z3 = false;
                break;
            }
        }
        return this.id == navDestination.id && Intrinsics.m151739e(this.route, navDestination.route) && zM151739e && z2 && z3;
    }

    /* JADX INFO: renamed from: f */
    public final Bundle m38750f(Bundle args) {
        if (args == null && this._arguments.isEmpty()) {
            return null;
        }
        Bundle bundle = new Bundle();
        for (Map.Entry entry : this._arguments.entrySet()) {
            ((NavArgument) entry.getValue()).m38542e((String) entry.getKey(), bundle);
        }
        if (args != null) {
            bundle.putAll(args);
            for (Map.Entry entry2 : this._arguments.entrySet()) {
                String str = (String) entry2.getKey();
                NavArgument navArgument = (NavArgument) entry2.getValue();
                if (!navArgument.getIsDefaultValueUnknown() && !navArgument.m38543f(str, bundle)) {
                    throw new IllegalArgumentException(("Wrong argument type for '" + str + "' in argument bundle. " + navArgument.getType().getName() + " expected.").toString());
                }
            }
        }
        return bundle;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0024  */
    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX INFO: renamed from: g */
    public final int[] m38751g(NavDestination previousDestination) {
        ArrayDeque arrayDeque = new ArrayDeque();
        NavDestination navDestination = this;
        while (true) {
            Intrinsics.m151741g(navDestination);
            NavGraph navGraph = navDestination.parent;
            if ((previousDestination != null ? previousDestination.parent : null) != null) {
                NavGraph navGraph2 = previousDestination.parent;
                Intrinsics.m151741g(navGraph2);
                if (navGraph2.m38779I(navDestination.id) != navDestination) {
                    if (navGraph != null || navGraph.getStartDestId() != navDestination.id) {
                        arrayDeque.addFirst(navDestination);
                    }
                    if (!Intrinsics.m151739e(navGraph, previousDestination) || navGraph == null) {
                        break;
                    }
                    navDestination = navGraph;
                } else {
                    arrayDeque.addFirst(navDestination);
                    break;
                }
            } else {
                if (navGraph != null) {
                    arrayDeque.addFirst(navDestination);
                } else {
                    arrayDeque.addFirst(navDestination);
                }
                if (!Intrinsics.m151739e(navGraph, previousDestination)) {
                    break;
                }
                navDestination = navGraph;
            }
        }
        List listO1 = CollectionsKt.m151137o1(arrayDeque);
        ArrayList arrayList = new ArrayList(CollectionsKt.m151055y(listO1, 10));
        Iterator it = listO1.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((NavDestination) it.next()).id));
        }
        return CollectionsKt.m151135n1(arrayList);
    }

    public int hashCode() {
        Set<String> setKeySet;
        int i3 = this.id * 31;
        String str = this.route;
        int iHashCode = i3 + (str != null ? str.hashCode() : 0);
        for (NavDeepLink navDeepLink : this.deepLinks) {
            int i4 = iHashCode * 31;
            String strM38713y = navDeepLink.getUriPattern();
            int iHashCode2 = (i4 + (strM38713y != null ? strM38713y.hashCode() : 0)) * 31;
            String strM38707i = navDeepLink.getAction();
            int iHashCode3 = (iHashCode2 + (strM38707i != null ? strM38707i.hashCode() : 0)) * 31;
            String strM38711t = navDeepLink.getMimeType();
            iHashCode = iHashCode3 + (strM38711t != null ? strM38711t.hashCode() : 0);
        }
        Iterator itM2656b = SparseArrayKt.m2656b(this.actions);
        while (itM2656b.hasNext()) {
            NavAction navAction = (NavAction) itM2656b.next();
            int iM38531b = ((iHashCode * 31) + navAction.getDestinationId()) * 31;
            NavOptions navOptionsM38532c = navAction.getNavOptions();
            iHashCode = iM38531b + (navOptionsM38532c != null ? navOptionsM38532c.hashCode() : 0);
            Bundle bundleM38530a = navAction.getDefaultArguments();
            if (bundleM38530a != null && (setKeySet = bundleM38530a.keySet()) != null) {
                Intrinsics.m151743i(setKeySet, "keySet()");
                for (String str2 : setKeySet) {
                    int i5 = iHashCode * 31;
                    Bundle bundleM38530a2 = navAction.getDefaultArguments();
                    Intrinsics.m151741g(bundleM38530a2);
                    Object obj = bundleM38530a2.get(str2);
                    iHashCode = i5 + (obj != null ? obj.hashCode() : 0);
                }
            }
        }
        for (String str3 : this._arguments.keySet()) {
            int iHashCode4 = ((iHashCode * 31) + str3.hashCode()) * 31;
            Object obj2 = this._arguments.get(str3);
            iHashCode = iHashCode4 + (obj2 != null ? obj2.hashCode() : 0);
        }
        return iHashCode;
    }

    /* JADX INFO: renamed from: j */
    public final String m38752j(Context context, Bundle bundle) {
        NavArgument navArgument;
        Intrinsics.m151744j(context, "context");
        CharSequence charSequence = this.label;
        if (charSequence == null) {
            return null;
        }
        Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(charSequence);
        StringBuffer stringBuffer = new StringBuffer();
        while (matcher.find()) {
            String strGroup = matcher.group(1);
            if (bundle == null || !bundle.containsKey(strGroup)) {
                throw new IllegalArgumentException("Could not find \"" + strGroup + "\" in " + bundle + " to fill label \"" + ((Object) charSequence) + '\"');
            }
            matcher.appendReplacement(stringBuffer, "");
            if (Intrinsics.m151739e((strGroup == null || (navArgument = (NavArgument) this._arguments.get(strGroup)) == null) ? null : navArgument.getType(), NavType.f45916e)) {
                String string = context.getString(bundle.getInt(strGroup));
                Intrinsics.m151743i(string, "context.getString(bundle.getInt(argName))");
                stringBuffer.append(string);
            } else {
                stringBuffer.append(String.valueOf(bundle.get(strGroup)));
            }
        }
        matcher.appendTail(stringBuffer);
        return stringBuffer.toString();
    }

    /* JADX INFO: renamed from: k */
    public final NavAction m38753k(int id) {
        NavAction navAction = this.actions.m2640h() ? null : (NavAction) this.actions.m2638e(id);
        if (navAction != null) {
            return navAction;
        }
        NavGraph navGraph = this.parent;
        if (navGraph != null) {
            return navGraph.m38753k(id);
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final Map m38754l() {
        return MapsKt.m151201B(this._arguments);
    }

    /* JADX INFO: renamed from: m */
    public String mo38755m() {
        String str = this.idName;
        return str == null ? String.valueOf(this.id) : str;
    }

    /* JADX INFO: renamed from: n, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: o, reason: from getter */
    public final CharSequence getLabel() {
        return this.label;
    }

    /* JADX INFO: renamed from: p, reason: from getter */
    public final String getNavigatorName() {
        return this.navigatorName;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        String str = this.idName;
        if (str == null) {
            sb.append("0x");
            sb.append(Integer.toHexString(this.id));
        } else {
            sb.append(str);
        }
        sb.append(")");
        String str2 = this.route;
        if (str2 != null && !StringsKt.m158041n0(str2)) {
            sb.append(" route=");
            sb.append(this.route);
        }
        if (this.label != null) {
            sb.append(" label=");
            sb.append(this.label);
        }
        String string = sb.toString();
        Intrinsics.m151743i(string, "sb.toString()");
        return string;
    }

    /* JADX INFO: renamed from: u, reason: from getter */
    public final NavGraph getParent() {
        return this.parent;
    }

    /* JADX INFO: renamed from: w, reason: from getter */
    public final String getRoute() {
        return this.route;
    }

    /* JADX INFO: renamed from: y */
    public final boolean m38761y(String route, Bundle arguments) {
        Intrinsics.m151744j(route, "route");
        if (Intrinsics.m151739e(this.route, route)) {
            return true;
        }
        DeepLinkMatch deepLinkMatchM38743A = m38743A(route);
        if (Intrinsics.m151739e(this, deepLinkMatchM38743A != null ? deepLinkMatchM38743A.getDestination() : null)) {
            return deepLinkMatchM38743A.m38770d(arguments);
        }
        return false;
    }

    /* JADX INFO: renamed from: z */
    public DeepLinkMatch mo38762z(NavDeepLinkRequest navDeepLinkRequest) {
        Intrinsics.m151744j(navDeepLinkRequest, "navDeepLinkRequest");
        if (this.deepLinks.isEmpty()) {
            return null;
        }
        DeepLinkMatch deepLinkMatch = null;
        for (NavDeepLink navDeepLink : this.deepLinks) {
            Uri uri = navDeepLinkRequest.getUri();
            Bundle bundleM38709o = uri != null ? navDeepLink.m38709o(uri, this._arguments) : null;
            int iM38706h = navDeepLink.m38706h(uri);
            String action = navDeepLinkRequest.getAction();
            boolean z2 = action != null && Intrinsics.m151739e(action, navDeepLink.getAction());
            String mimeType = navDeepLinkRequest.getMimeType();
            int iM38712u = mimeType != null ? navDeepLink.m38712u(mimeType) : -1;
            if (bundleM38709o == null) {
                if (z2 || iM38712u > -1) {
                    if (m38742x(navDeepLink, uri, this._arguments)) {
                    }
                }
            }
            DeepLinkMatch deepLinkMatch2 = new DeepLinkMatch(this, bundleM38709o, navDeepLink.getIsExactDeepLink(), iM38706h, z2, iM38712u);
            if (deepLinkMatch == null || deepLinkMatch2.compareTo(deepLinkMatch) > 0) {
                deepLinkMatch = deepLinkMatch2;
            }
        }
        return deepLinkMatch;
    }
}
